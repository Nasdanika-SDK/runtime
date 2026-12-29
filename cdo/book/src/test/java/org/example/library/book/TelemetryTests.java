package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.eclipse.emf.cdo.net4j.CDONet4jSessionConfiguration;
import org.eclipse.emf.cdo.net4j.CDONet4jUtil;
import org.eclipse.emf.cdo.server.CDOServerUtil;
import org.eclipse.emf.cdo.server.mem.MEMStoreUtil;
import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.net4j.Net4jUtil;
import org.eclipse.net4j.acceptor.IAcceptor;
import org.eclipse.net4j.tcp.ITCPAcceptor;
import org.eclipse.net4j.util.container.ContainerUtil;
import org.eclipse.net4j.util.container.IManagedContainer;
import org.example.library.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.telemetry.CDOTelemetry;
import org.nasdanika.sdk.runtime.cdo.client.telemetry.ProgressMonitors;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.Database;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;
import org.nasdanika.sdk.runtime.common.NasdanikaException;
import org.nasdanika.sdk.runtime.common.telemetry.Telemetry;

import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.trace.SpanKind;
import io.opentelemetry.api.trace.propagation.W3CTraceContextPropagator;
import io.opentelemetry.context.propagation.ContextPropagators;
import io.opentelemetry.sdk.OpenTelemetrySdk;
import io.opentelemetry.sdk.testing.exporter.InMemorySpanExporter;
import io.opentelemetry.sdk.trace.SdkTracerProvider;
import io.opentelemetry.sdk.trace.data.SpanData;
import io.opentelemetry.sdk.trace.export.SimpleSpanProcessor;

/**
 * One trace across the client and the server.
 */
class TelemetryTests {

	private final InMemorySpanExporter spans = InMemorySpanExporter.create();

	// tag::sdk[]
	private final OpenTelemetrySdk openTelemetry = OpenTelemetrySdk.builder()
			.setTracerProvider(SdkTracerProvider.builder()
					.addSpanProcessor(SimpleSpanProcessor.create(spans))
					.build())
			.setPropagators(ContextPropagators.create( // <1>
					W3CTraceContextPropagator.getInstance()))
			.build();
	// end::sdk[]

	private String path(SpanData span, Map<String, SpanData> byId) {
		SpanData parent = byId.get(span.getParentSpanId());
		return parent == null ? span.getName() : path(parent, byId) + " > " + span.getName();
	}

	@Test
	void aCommitIsInTheTraceOfWhoeverAskedForIt() {
		// tag::trace[]
		try (CDOServer server = CDOServer.builder()
				.repository("library", H2Databases.memory())
				.listen("tcp://localhost:0")
				.openTelemetry(openTelemetry) // <1>
				.start();
				CDOClient client = CDOClient.builder(server.getAddresses().getFirst() + "/library")
						.openTelemetry(openTelemetry)
						.build()) {
			client.inTransaction(Shelf::fill);
			spans.reset();

			Telemetry.inSpan(Telemetry.tracer(openTelemetry), "Lend", null, span -> // <2>
				client.inTransaction(transaction -> {
					Shelf.book(transaction, "Bridges").setCopies(0);
					return null;
				}));
		}
		// end::trace[]

		List<SpanData> all = spans.getFinishedSpanItems();
		Map<String, SpanData> byId = all.stream().collect(Collectors.toMap(SpanData::getSpanId, Function.identity()));
		SpanData commit = all.stream()
				.filter(span -> span.getKind() == SpanKind.SERVER && span.getName().equals("cdo/CommitTransaction"))
				.findFirst()
				.orElseThrow();
		// tag::path[]
		assertThat(path(commit, byId)).isEqualTo(
				"Lend > CDORealm.inTransaction"
				+ " > cdo/CommitTransaction > cdo/CommitTransaction"); // <1>
		assertThat(commit.getAttributes().get(CDOTelemetry.COMMIT_CHANGED)).isEqualTo(1); // <2>
		// end::path[]
		SpanData realm = all.stream().filter(span -> span.getName().equals("CDORealm.inTransaction")).findFirst().orElseThrow();
		for (AttributeKey<?> key : List.of(
				CDOTelemetry.REPOSITORY, CDOTelemetry.REPOSITORY_UUID, CDOTelemetry.REPOSITORY_CREATED,
				CDOTelemetry.BRANCH, CDOTelemetry.COMMIT_TIMESTAMP)) {
			assertThat(realm.getAttributes().get(key)).as(key.getKey()).isNotNull()
					.isEqualTo(commit.getAttributes().get(key));
		}
		assertThat(realm.getAttributes().get(CDOTelemetry.REPOSITORY)).isEqualTo("library");
		assertThat(realm.getAttributes().get(CDOTelemetry.BRANCH)).isEqualTo("MAIN");
		assertThat(all.stream().map(SpanData::getTraceId).distinct().count()).as(all.toString()).isGreaterThan(0);
	}

	/** When the repository of the database was created, as the spans of a view say. */
	private long created(Database database) {
		spans.reset();
		try (CDOServer server = CDOServer.builder().repository("library", database).start();
				CDOClient client = server.client("library").openTelemetry(openTelemetry).build()) {
			client.<Void, RuntimeException>inView(_ -> null);
		}
		return spans.getFinishedSpanItems().stream()
				.filter(span -> span.getName().equals("CDORealm.inView"))
				.map(span -> span.getAttributes().get(CDOTelemetry.REPOSITORY_CREATED))
				.findFirst()
				.orElseThrow();
	}

	@Test
	void whichRepository(@TempDir Path directory) {
		// tag::created[]
		long library = created(H2Databases.file(directory.resolve("library")));
		long another = created(H2Databases.file(directory.resolve("another")));
		assertThat(another).isNotEqualTo(library); // <1>

		long restarted = created(H2Databases.file(directory.resolve("library")));
		assertThat(restarted).isEqualTo(library); // <2>
		// end::created[]
	}

	@Test
	void anOrdinaryClient() throws Exception {
		IManagedContainer container = ContainerUtil.createInitializedContainer();
		try (CDOServer server = CDOServer.builder()
				.repository("library", H2Databases.memory())
				.listen("tcp://localhost:0")
				.openTelemetry(openTelemetry)
				.start()) {
			CDONet4jSessionConfiguration configuration = CDONet4jUtil.createNet4jSessionConfiguration();
			configuration.setConnector(Net4jUtil.getConnector(container, server.getAddresses().getFirst()));
			configuration.setRepositoryName("library");
			CDOSession session = configuration.openNet4jSession();
			try (CDOClient client = server.client("library").openTelemetry(openTelemetry).build()) {
				client.inTransaction(Shelf::fill);
				Book bridges = Shelf.book(session.openView(), "Bridges");
				assertThat(bridges.getCopies()).isEqualTo(1);
				client.inTransaction(transaction -> {
					Shelf.book(transaction, "Bridges").setCopies(0);
					return null;
				});
				for (int i = 0; i < 1000 && bridges.getCopies() == 1; i++) { // Until the server's news arrive
					Thread.sleep(10);
				}
				assertThat(bridges.getCopies()).isZero();
			}
			session.close();
		} finally {
			container.deactivate();
		}
	}

	@Test
	void anOrdinaryServer() {
		IManagedContainer container = ContainerUtil.createInitializedContainer();
		try {
			CDOServerUtil.addRepository(container, CDOServerUtil.createRepository(
					"library", MEMStoreUtil.createMEMStore(), new HashMap<>()));
			IAcceptor acceptor = Net4jUtil.getAcceptor(container, "tcp", "localhost:0");
			String address = "tcp://localhost:" + ((ITCPAcceptor) acceptor).getBoundPort() + "/library";

			// tag::propagation[]
			CDOClient.Builder builder = CDOClient.builder(address).propagation(false);
			// end::propagation[]
			try (CDOClient client = builder.openTelemetry(openTelemetry).build()) {
				client.inTransaction(Shelf::fill);
				int copies = client.<Integer, RuntimeException>inView(
						view -> Shelf.book(view, "Bridges").getCopies());
				assertThat(copies).isPositive();
			}
			assertThat(spans.getFinishedSpanItems()).anyMatch(span -> span.getName().equals("cdo/CommitTransaction"));

			try (CDOClient client = CDOClient.builder(address).openTelemetry(openTelemetry).build()) {
				assertThatThrownBy(client::openSession)
						.isInstanceOf(NasdanikaException.class)
						.hasMessageContaining("turn propagation off");
			}
		} finally {
			container.deactivate();
		}
	}

	@Test
	void progress() throws Exception {
		try (CDOServer server = CDOServer.builder().repository("library", H2Databases.memory()).start();
				CDOClient client = server.client("library").build()) {
			CDOSession session = client.openSession();
			var transaction = session.openTransaction();
			Shelf.fill(transaction);
			// tag::progress[]
			transaction.commit(ProgressMonitors.telemetry(openTelemetry, "Commit", null)); // <1>
			// end::progress[]
			session.close();
		}
		assertThat(spans.getFinishedSpanItems())
				.filteredOn(span -> span.getName().equals("Commit"))
				.singleElement()
				.satisfies(span -> assertThat(span.getAttributes().get(Telemetry.PROGRESS_WORKED)).isEqualTo(100));
	}

}
