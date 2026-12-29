package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Path;

import org.example.library.Book;
import org.example.library.Library;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;

/**
 * The first program: a repository in a file.
 */
class FirstRepositoryTests {

	@Test
	void aRepositoryInAFile(@TempDir Path directory) {
		// tag::first[]
		Path file = directory.resolve("library");
		try (CDOServer server = CDOServer.builder()
				.repository("library", H2Databases.file(file)) // <1>
				.start();
				CDOClient client = server.client("library").build()) { // <2>

			client.inTransaction(transaction -> { // <3>
				Library library = Shelf.create();
				transaction.createResource("/library").getContents().add(library);
				return null;
			}); // <4>
		}
		// end::first[]

		// tag::second[]
		try (CDOServer server = CDOServer.builder()
				.repository("library", H2Databases.file(file))
				.start();
				CDOClient client = server.client("library").build()) {

			String author = client.inView(view -> {
				Library library = (Library) view.getResource("/library") // <1>
						.getContents().getFirst();
				Book book = library.getBooks().getFirst();
				return book.getAuthor().getName(); // <2>
			});
			assertThat(author).isEqualTo("Ada Reed");
		}
		// end::second[]
		assertThat(directory.resolve("library.mv.db")).exists();
	}

}
