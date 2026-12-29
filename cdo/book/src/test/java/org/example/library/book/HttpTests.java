package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.cdo.view.CDOView;
import org.example.library.Book;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.CDORealm;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;
import org.nasdanika.sdk.runtime.harness.Harness;
import org.nasdanika.sdk.runtime.harness.Server;
import org.nasdanika.sdk.runtime.volume.http.RealmHttpHandler;
import org.nasdanika.sdk.runtime.volume.http.RealmHttpHandler.RefusedException;
import org.nasdanika.sdk.runtime.volume.http.RealmHttpHandler.Request;
import org.nasdanika.sdk.runtime.volume.http.RealmHttpHandler.Response;

/**
 * A view for a request that reads, and a transaction for one that writes.
 */
class HttpTests {

	private CDOServer server;
	private CDOClient client;
	private CDOSession session;

	@BeforeEach
	void open() {
		server = CDOServer.builder().repository("library", H2Databases.memory()).start();
		client = server.client("library").build();
		client.inTransaction(Shelf::fill);
		session = client.openSession();
	}

	@AfterEach
	void close() {
		client.close();
		server.close();
	}

	// tag::endpoints[]
	static Response copies(CDOView view, Request request) {
		return Response.text(200, String.valueOf(Shelf.book(view, request.path()).getCopies()));
	}

	static Response lend(CDOTransaction transaction, Request request) {
		Book book = Shelf.book(transaction, request.path());
		book.setCopies(book.getCopies() - 1);
		if (book.getCopies() < 0) {
			throw new RefusedException(Response.text(422, "Not on the shelf")); // <1>
		}
		return Response.text(200, "Yours");
	}
	// end::endpoints[]

	@Test
	void requestsAreCommands() throws Exception {
		// tag::http[]
		CDORealm realm = new CDORealm(session);
		Harness.inServer("Library",
				routes -> routes.createContext("/copies/", // <1>
						new RealmHttpHandler<>(realm, HttpTests::copies, HttpTests::lend)),
				http -> {
					assertThat(http.get("/copies/Bridges").body()).isEqualTo("1");
					assertThat(post(http, "/copies/Bridges").body()).isEqualTo("Yours");
					assertThat(post(http, "/copies/Bridges").statusCode()).isEqualTo(422); // <2>
					assertThat(http.get("/copies/Bridges").body()).isEqualTo("0");
					return null;
				});
		// end::http[]
	}

	private static HttpResponse<String> post(Server http, String path) throws IOException {
		return http.send(
				HttpRequest.newBuilder(http.uri(path)).POST(HttpRequest.BodyPublishers.noBody()).build(),
				HttpResponse.BodyHandlers.ofString());
	}

}
