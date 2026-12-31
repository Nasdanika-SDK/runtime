package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.atomic.AtomicBoolean;

import javax.sql.DataSource;

import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.cdo.transaction.CDOXATransaction;
import org.eclipse.emf.cdo.util.CDOUtil;
import org.eclipse.emf.cdo.util.CommitException;
import org.eclipse.emf.cdo.view.CDOView;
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

	/**
	 * A server of authors and a server of books, a client of each, and a transaction of each in one
	 * resource set. The tables are there already, so that a commit has nothing to do but to write.
	 */
	private static final class TwoServers implements AutoCloseable {

		private final CDOServer authorsServer;
		private final CDOServer libraryServer;
		final CDOClient authors;
		final CDOClient library;
		final ResourceSet resourceSet = new ResourceSetImpl();
		final CDOTransaction inAuthors;
		final CDOTransaction inLibrary;

		TwoServers(Database authorsDatabase, Database libraryDatabase) {
			authorsServer = CDOServer.builder().repository("authors", authorsDatabase).listen("tcp://localhost:0").start();
			libraryServer = CDOServer.builder().repository("library", libraryDatabase).listen("tcp://localhost:0").start();
			authors = CDOClient.of(authorsServer.getAddresses().getFirst() + "/authors");
			library = CDOClient.of(libraryServer.getAddresses().getFirst() + "/library");
			authors.inTransaction(Shelf::fill);
			library.inTransaction(Shelf::fill);
			inAuthors = authors.openSession().openTransaction(resourceSet);
			inLibrary = library.openSession().openTransaction(resourceSet);
		}

		/** A new book by a new author, which is a reference in both directions. */
		void add() {
			Author author = LibraryFactory.eINSTANCE.createAuthor();
			author.setName("Ben Cole");
			inAuthors.createResource("/authors").getContents().add(author);
			inLibrary.createResource("/books").getContents().add(Shelf.book(author, "Dams", 1));
		}

		boolean hasAuthor() {
			return authors.inView(view -> view.hasResource("/authors"));
		}

		boolean hasBook() {
			return library.inView(view -> view.hasResource("/books"));
		}

		@Override
		public void close() {
			library.close();
			authors.close();
			libraryServer.close();
			authorsServer.close();
		}

	}

	@Test
	void oneCommitForTwoServers() throws Exception {
		try (TwoServers servers = new TwoServers(H2Databases.memory(), H2Databases.memory())) {
			ResourceSet resourceSet = servers.resourceSet;
			CDOTransaction inAuthors = servers.inAuthors;
			CDOTransaction inLibrary = servers.inLibrary;
			// tag::xa[]
			CDOXATransaction both = CDOUtil.createXATransaction();
			both.add(CDOUtil.getViewSet(resourceSet)); // <1>
			try {
				Author author = LibraryFactory.eINSTANCE.createAuthor();
				Book book = LibraryFactory.eINSTANCE.createBook();
				book.setAuthor(author); // <2>
				inAuthors.createResource("/authors").getContents().add(author);
				inLibrary.createResource("/books").getContents().add(book);
				both.commit();
			} catch (CommitException e) {
				both.rollback(); // <3>
				throw e;
			} finally {
				both.remove(CDOUtil.getViewSet(resourceSet)); // <4>
			}
			// end::xa[]

			ResourceSet readers = new ResourceSetImpl();
			CDOView ofAuthors = servers.authors.openSession().openView(readers);
			CDOView ofLibrary = servers.library.openSession().openView(readers);
			Author author = (Author) ofAuthors.getResource("/authors").getContents().getFirst();
			Book book = (Book) ofLibrary.getResource("/books").getContents().getFirst();
			assertThat(book.getAuthor()).isSameAs(author);
			assertThat(author.getBooks()).containsExactly(book);

			// Whoever opens only one of the repositories does not get to the other end
			boolean alone = servers.library.inView(view ->
					((Book) view.getResource("/books").getContents().getFirst()).getAuthor() == null);
			assertThat(alone).isTrue();
		}
	}

	@Test
	void neitherOfTwoServersCanBeFirst() throws Exception {
		try (TwoServers servers = new TwoServers(H2Databases.memory(), H2Databases.memory())) {
			servers.add();
			assertThatThrownBy(servers.inAuthors::commit).isInstanceOf(CommitException.class);
			assertThatThrownBy(servers.inLibrary::commit).isInstanceOf(CommitException.class);
			assertThat(servers.hasAuthor()).isFalse();
			assertThat(servers.hasBook()).isFalse();

			CDOUtil.createXATransaction(servers.resourceSet);
			servers.inAuthors.commit(); // Now it is a commit of both
			assertThat(servers.hasAuthor()).isTrue();
			assertThat(servers.hasBook()).isTrue();
		}
	}

	@Test
	void oneOfTwoServersRefuses() {
		try (TwoServers servers = new TwoServers(H2Databases.memory(), H2Databases.memory())) {
			servers.add();
			servers.library.inTransaction(transaction -> transaction.createResource("/books"));
			CDOXATransaction both = CDOUtil.createXATransaction(servers.resourceSet);
			assertThatThrownBy(both::commit).isInstanceOf(CommitException.class);
			assertThat(servers.hasAuthor()).isFalse();
		}
	}

	@Test
	void oneOfTwoDatabasesFailsAtTheEnd() {
		AtomicBoolean full = new AtomicBoolean();
		try (TwoServers servers = new TwoServers(H2Databases.memory(), failing(H2Databases.memory(), full))) {
			servers.add();
			CDOXATransaction both = CDOUtil.createXATransaction(servers.resourceSet);
			// tag::half[]
			full.set(true); // <1>
			assertThatThrownBy(both::commit).isInstanceOf(CommitException.class);
			both.rollback();
			full.set(false);

			assertThat(servers.hasAuthor()).isTrue(); // <2>
			assertThat(servers.hasBook()).isFalse();
			// end::half[]
		}
	}

	/** A database that takes everything, and then cannot commit it. */
	private static Database failing(Database database, AtomicBoolean fails) {
		DataSource dataSource = proxy(DataSource.class, (_, getConnection, arguments) -> {
			Object result = invoke(database.dataSource(), getConnection, arguments);
			if (!(result instanceof Connection connection)) {
				return result;
			}
			return proxy(Connection.class, (_, method, connectionArguments) -> {
				if (fails.get() && "commit".equals(method.getName())) {
					throw new SQLException("The disk is full");
				}
				return invoke(connection, method, connectionArguments);
			});
		});
		return new Database(database.adapter(), dataSource, database.onClose());
	}

	private static <T> T proxy(Class<T> type, InvocationHandler handler) {
		return type.cast(Proxy.newProxyInstance(AssemblyTests.class.getClassLoader(), new Class<?>[] { type }, handler));
	}

	private static Object invoke(Object target, Method method, Object[] arguments) throws Throwable {
		try {
			return method.invoke(target, arguments);
		} catch (InvocationTargetException e) {
			throw e.getCause();
		}
	}

}
