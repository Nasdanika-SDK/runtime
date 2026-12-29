package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Path;

import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.example.library.Author;
import org.example.library.Book;
import org.example.library.LibraryFactory;
import org.h2.tools.Server;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.CDOSessionProvider;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.Database;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;

/**
 * One program, and four ways to put client, server and database together.
 */
@Timeout(60)
class AssemblyTests {

	// tag::program[]
	/** Knows nothing about where the repository is. */
	static int lendAll(CDOSessionProvider sessions) {
		sessions.inTransaction(Shelf::fill);
		return sessions.inTransaction(transaction -> {
			int lent = 0;
			for (Book book: Shelf.library(transaction).getBooks()) {
				lent += book.getCopies();
				book.setCopies(0);
			}
			return lent;
		});
	}
	// end::program[]

	@Test
	void everythingInOneProcess(@TempDir Path directory) {
		// tag::local[]
		Database database = H2Databases.file(directory.resolve("library"));
		try (CDOServer server = CDOServer.builder().repository("library", database).start();
				CDOClient client = server.client("library").build()) {
			assertThat(lendAll(client)).isEqualTo(4);
		}
		// end::local[]
	}

	@Test
	void theDatabaseElsewhere(@TempDir Path directory) throws Exception {
		Server h2 = databaseServer(directory);
		try {
			String url = "jdbc:h2:" + h2.getURL() + "/library";
			// tag::database[]
			Database database = Database.of(url, "sa", "secret".toCharArray()); // <1>
			try (CDOServer server = CDOServer.builder().repository("library", database).start();
					CDOClient client = server.client("library").build()) {
				assertThat(lendAll(client)).isEqualTo(4);
			}
			// end::database[]
		} finally {
			h2.stop();
		}
	}

	// tag::h2server[]
	private static Server databaseServer(Path directory) throws Exception {
		return Server.createTcpServer(
				"-tcpPort", "0", "-ifNotExists", "-baseDir", directory.toString()).start();
	}
	// end::h2server[]

	@Test
	void theClientElsewhere(@TempDir Path directory) {
		// tag::server[]
		Database database = H2Databases.file(directory.resolve("library"));
		try (CDOServer server = CDOServer.builder()
				.repository("library", database)
				.listen("tcp://localhost:0") // <1>
				.start()) {
			String address = server.getAddresses().getFirst() + "/library"; // <2>
			// end::server[]
			// tag::client[]
			try (CDOClient client = CDOClient.of(address)) { // <1>
				assertThat(lendAll(client)).isEqualTo(4);
			}
			// end::client[]
		}
	}

	@Test
	void allApart(@TempDir Path directory) throws Exception {
		Server h2 = databaseServer(directory);
		// tag::apart[]
		Database database = Database.of("jdbc:h2:" + h2.getURL() + "/library", null, null);
		try (CDOServer server = CDOServer.builder()
				.repository("library", database)
				.listen("tcp://localhost:0")
				.start();
				CDOClient client = CDOClient.of(server.getAddresses().getFirst() + "/library")) {
			assertThat(lendAll(client)).isEqualTo(4);
		} finally {
			h2.stop();
		}
		// end::apart[]
	}

	@Test
	void oneClientOfTwoServers() throws Exception {
		try (CDOServer authorsServer = CDOServer.builder().repository("authors", H2Databases.memory()).listen("tcp://localhost:0").start();
				CDOServer libraryServer = CDOServer.builder().repository("library", H2Databases.memory()).listen("tcp://localhost:0").start();
				CDOClient authors = CDOClient.of(authorsServer.getAddresses().getFirst() + "/authors");
				CDOClient library = CDOClient.of(libraryServer.getAddresses().getFirst() + "/library")) {

			authors.inTransaction(transaction -> {
				Author author = LibraryFactory.eINSTANCE.createAuthor();
				author.setName("Ada Reed");
				return transaction.createResource("/authors").getContents().add(author);
			});

			// tag::two[]
			ResourceSet resourceSet = new ResourceSetImpl(); // <1>
			CDOSession authorsSession = authors.openSession();
			CDOSession librarySession = library.openSession();
			CDOTransaction inAuthors = authorsSession.openTransaction(resourceSet);
			CDOTransaction inLibrary = librarySession.openTransaction(resourceSet);

			Author author = (Author) inAuthors.getResource("/authors").getContents().getFirst();
			Book book = LibraryFactory.eINSTANCE.createBook();
			book.setTitle("Bridges");
			inLibrary.createResource("/books").getContents().add(book);
			// end::two[]
			author.setName("Ada B. Reed");
			book.setCopies(1);
			inAuthors.commit();
			inLibrary.commit();
			assertThat(author.eResource().getResourceSet()).isSameAs(book.eResource().getResourceSet());
			librarySession.close();
			authorsSession.close();
			String name = authors.inView(view -> ((Author) view.getResource("/authors").getContents().getFirst()).getName());
			assertThat(name).isEqualTo("Ada B. Reed");
		}
	}

}
