package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.eclipse.emf.cdo.common.id.CDOID;
import org.eclipse.emf.cdo.util.CDOUtil;
import org.eclipse.emf.cdo.util.ReadOnlyException;
import org.example.library.Book;
import org.example.library.LibraryPackage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.CDORealm;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;

/**
 * Views and transactions, and what identifies an object.
 */
class TransactionTests {

	private CDOServer server;
	private CDOClient client;

	@BeforeEach
	void open() {
		// tag::memory[]
		server = CDOServer.builder().repository("library", H2Databases.memory()).start();
		client = server.client("library").build();
		client.inTransaction(Shelf::fill);
		// end::memory[]
	}

	@AfterEach
	void close() {
		client.close();
		server.close();
	}

	@Test
	void changesAreCommittedTogetherOrNotAtAll() {
		// tag::change[]
		client.inTransaction(transaction -> {
			Book book = Shelf.book(transaction, "Bridges");
			book.setCopies(book.getCopies() - 1); // <1>
			return null;
		});
		int copies = client.inView(view -> Shelf.book(view, "Bridges").getCopies());
		assertThat(copies).isZero();
		// end::change[]

		// tag::failure[]
		assertThatThrownBy(() -> client.inTransaction(transaction -> {
			Shelf.book(transaction, "Tunnels").setCopies(100);
			throw new IllegalStateException("Changed my mind"); // <1>
		})).hasMessage("Changed my mind");

		copies = client.inView(view -> Shelf.book(view, "Tunnels").getCopies());
		assertThat(copies).isEqualTo(3); // <2>
		// end::failure[]
	}

	@Test
	void aViewIsForReading() {
		// tag::readonly[]
		assertThatThrownBy(() -> client.inView(view -> {
			Shelf.book(view, "Bridges").setCopies(100);
			return null;
		})).isInstanceOf(ReadOnlyException.class);
		// end::readonly[]
	}

	@Test
	void anObjectKeepsItsId() {
		// tag::id[]
		CDOID id = client.inView(
				view -> CDOUtil.getCDOObject(Shelf.book(view, "Bridges")).cdoID()); // <1>

		String title = client.inView(view -> ((Book) view.getObject(id)).getTitle()); // <2>
		assertThat(title).isEqualTo("Bridges");
		// end::id[]
	}

	@Test
	void manyViewsOfOneSession() {
		// tag::session[]
		client.inSession(session -> {
			CDORealm realm = new CDORealm(session); // <1>
			for (String title: new String[] { "Bridges", "Tunnels" }) {
				realm.inTransaction(transaction -> {
					Shelf.book(transaction, title).setCopies(5);
					return null;
				});
			}
			int copies = realm.inView(view -> Shelf.library(view).getBooks().stream()
					.mapToInt(Book::getCopies)
					.sum());
			assertThat(copies).isEqualTo(10);
			return null;
		});
		// end::session[]
	}

	@Test
	void theInstancesOfAClass() {
		// tag::instances[]
		int copies = client.inView(view -> view
				.queryInstances(LibraryPackage.eINSTANCE.getBook()) // <1>
				.stream()
				.mapToInt(book -> ((Book) book).getCopies())
				.sum());
		assertThat(copies).isEqualTo(4);
		// end::instances[]
	}

	@Test
	void whoReferencesAnObject() {
		// tag::xrefs[]
		client.inView(view -> {
			var author = Shelf.library(view).getAuthors().getFirst();
			var references = view.queryXRefs(CDOUtil.getCDOObject(author)); // <1>
			assertThat(references)
					.extracting(reference -> ((Book) reference.getSourceObject()).getTitle())
					.containsExactlyInAnyOrder("Bridges", "Tunnels");
			return null;
		});
		// end::xrefs[]
	}

}
