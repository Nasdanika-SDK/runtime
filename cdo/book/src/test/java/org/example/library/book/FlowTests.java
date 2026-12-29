package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Flow;
import java.util.concurrent.TimeUnit;

import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.eclipse.emf.cdo.session.CDOSession;
import org.example.library.Book;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.CDOCommits;
import org.nasdanika.sdk.runtime.cdo.client.CDORealm;
import org.nasdanika.sdk.runtime.cdo.client.CDOTaskSubscriber;
import org.nasdanika.sdk.runtime.cdo.client.CDOTasks;
import org.nasdanika.sdk.runtime.cdo.client.CDOTransactionBody;
import org.nasdanika.sdk.runtime.cdo.client.CDOViewBody;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;
import org.nasdanika.sdk.runtime.common.flow.Flows;
import org.nasdanika.sdk.runtime.common.flow.Pump;

/**
 * Bodies as a flow, and commits as a flow.
 */
@Timeout(60)
class FlowTests {

	private CDOServer server;
	private CDOClient client;

	@BeforeEach
	void open() {
		server = CDOServer.builder().repository("library", H2Databases.memory()).start();
		client = server.client("library").build();
		client.inTransaction(Shelf::fill);
	}

	@AfterEach
	void close() {
		client.close();
		server.close();
	}

	// tag::bodies[]
	private static final CDOTransactionBody<Integer, RuntimeException> LEND = transaction -> {
		Book book = Shelf.book(transaction, "Tunnels");
		book.setCopies(book.getCopies() - 1);
		return book.getCopies();
	};

	private static final CDOViewBody<Integer, RuntimeException> COUNT =
			view -> Shelf.book(view, "Tunnels").getCopies();
	// end::bodies[]

	@Test
	void bodiesAreRunBySomebodyElse() throws Exception {
		// tag::tasks[]
		CDOTasks tasks = new CDOTasks(); // <1>
		CDORealm.Options options = CDORealm.Options.DEFAULT.withAttempts(5);
		CDOTaskSubscriber worker = new CDOTaskSubscriber(client, options);
		tasks.subscribe(worker); // <2>

		CompletableFuture<Integer> first = tasks.submit(LEND); // <3>
		CompletableFuture<Integer> second = tasks.submit(LEND);
		assertThat(List.of(first.get(), second.get())).containsExactlyInAnyOrder(2, 1);
		assertThat(tasks.submit(COUNT).get()).isEqualTo(1);

		tasks.close(); // <4>
		worker.done().get(10, TimeUnit.SECONDS); // <5>
		// end::tasks[]

		assertThatThrownBy(() -> tasks.submit(COUNT).join()).hasCauseInstanceOf(IllegalStateException.class);
	}

	@Test
	void aFailureGoesToWhoHasAsked() {
		CDOTasks tasks = new CDOTasks();
		CDOTaskSubscriber worker = new CDOTaskSubscriber(client, CDORealm.Options.DEFAULT);
		tasks.subscribe(worker);
		CDOViewBody<Integer, RuntimeException> body = view -> Shelf.book(view, "Dams").getCopies();
		assertThatThrownBy(() -> tasks.submit(body).join()).isInstanceOf(CompletionException.class);
		int copies = tasks.getReadRealm().apply(view -> Shelf.book(view, "Tunnels").getCopies());
		assertThat(copies).isEqualTo(3);
		tasks.close();
		worker.done().join();
	}

	@Test
	void aSessionThatCannotBeOpened() {
		CDOTaskSubscriber worker = new CDOTaskSubscriber(CDOClient.of("jvm://nowhere/library"), CDORealm.Options.DEFAULT);
		new CDOTasks().subscribe(worker);
		assertThat(worker.done()).isCompletedExceptionally();
	}

	@Test
	void onAPump() {
		// tag::pump[]
		Pump pump = new Pump();
		CDOTasks tasks = new CDOTasks();
		CDOTaskSubscriber worker = new CDOTaskSubscriber(
				client, CDORealm.Options.DEFAULT, 1, pump); // <1>
		tasks.subscribe(worker);

		CompletableFuture<Integer> lent = tasks.submit(LEND);
		assertThat(lent).isNotDone(); // <2>
		pump.settle();
		assertThat(lent).isCompletedWithValue(2);
		// end::pump[]
		tasks.close();
		pump.settle();
		assertThat(worker.done()).isCompleted();
	}

	@Test
	void whatHasChangedAndWhatChangesNow() throws Exception {
		// tag::commits[]
		CDOSession session = client.openSession();
		long position = session.getLastUpdateTime(); // <1>
		client.inTransaction(LEND); // <2>

		CDOCommits commits = new CDOCommits(session, position);
		CompletableFuture<List<CDOCommitInfo>> two = Flows.toList(Flows.take(commits, 2)); // <3>
		assertThat(two).isNotDone();
		client.inTransaction(LEND); // <4>

		List<CDOCommitInfo> seen = two.get(10, TimeUnit.SECONDS);
		assertThat(seen).allSatisfy(commit -> assertThat(commit.getChangedObjects()).hasSize(1));
		position = seen.getLast().getTimeStamp(); // <5>
		commits.close();
		// end::commits[]
		assertThat(seen.getFirst().getTimeStamp()).isLessThan(position);
		assertThat(commits.getSubscriberCount()).isZero();
	}

	@Test
	void aSlowReaderMissesNothing() throws Exception {
		CDOSession session = client.openSession();
		long position = session.getLastUpdateTime();
		CDOCommits commits = new CDOCommits(session, position);
		List<Long> timeStamps = new ArrayList<>();
		CompletableFuture<Void> done = new CompletableFuture<>();
		CompletableFuture<Flow.Subscription> subscription = new CompletableFuture<>();
		commits.subscribe(new Flow.Subscriber<>() {

			@Override
			public void onSubscribe(Flow.Subscription newSubscription) {
				subscription.complete(newSubscription);
			}

			@Override
			public void onNext(CDOCommitInfo commit) {
				timeStamps.add(commit.getTimeStamp());
				if (timeStamps.size() == 250) {
					done.complete(null);
				}
				subscription.join().request(1);
			}

			@Override
			public void onError(Throwable throwable) {
				done.completeExceptionally(throwable);
			}

			@Override
			public void onComplete() {
				done.completeExceptionally(new IllegalStateException("Completed after " + timeStamps.size()));
			}

		});
		client.inSession(writer -> {
			CDORealm realm = new CDORealm(writer);
			for (int i = 0; i < 250; ++i) { // More than a page, and before the reader asks for the first one
				realm.inTransaction(LEND);
			}
			return null;
		});
		assertThat(timeStamps).isEmpty();
		subscription.join().request(1);
		done.get(30, TimeUnit.SECONDS);
		assertThat(timeStamps).hasSize(250).isSorted().doesNotHaveDuplicates();
	}

	@Test
	void theCommitsEndWithTheSession() throws Exception {
		CDOSession session = client.openSession();
		CDOCommits commits = new CDOCommits(session, session.getLastUpdateTime());
		CompletableFuture<List<CDOCommitInfo>> all = Flows.toList(commits);
		session.close();
		assertThat(all.get(10, TimeUnit.SECONDS)).isEmpty();
	}

	/** The session is open when the publisher looks, and closed when it asks for commits. */
	@Test
	void theCommitsEndWithASessionThatClosesMeanwhile() throws Exception {
		CDOSession session = client.openSession();
		CDOSession closing = (CDOSession) Proxy.newProxyInstance(
				CDOSession.class.getClassLoader(),
				new Class<?>[] {CDOSession.class},
				(_, method, arguments) -> {
					if (method.getName().equals("getCommitInfoManager")) {
						session.close();
					}
					return method.invoke(session, arguments);
				});
		CompletableFuture<List<CDOCommitInfo>> all = Flows.toList(new CDOCommits(closing, session.getLastUpdateTime()));
		assertThat(all.get(10, TimeUnit.SECONDS)).isEmpty();
	}

}
