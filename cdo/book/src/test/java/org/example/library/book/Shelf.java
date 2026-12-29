package org.example.library.book;

import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.cdo.view.CDOView;
import org.example.library.Author;
import org.example.library.Book;
import org.example.library.Condition;
import org.example.library.Library;
import org.example.library.LibraryFactory;

/**
 * What the examples begin with: a library with two books, in the resource {@code /library}.
 */
final class Shelf {

	static final String PATH = "/library";

	private Shelf() {

	}

	// tag::shelf[]
	static Library create() {
		Library library = LibraryFactory.eINSTANCE.createLibrary();
		library.setName("City Library");
		Author author = LibraryFactory.eINSTANCE.createAuthor();
		author.setName("Ada Reed");
		library.getAuthors().add(author);
		library.getBooks().add(book(author, "Bridges", 1));
		library.getBooks().add(book(author, "Tunnels", 3));
		return library;
	}

	static Book book(Author author, String title, int copies) {
		Book book = LibraryFactory.eINSTANCE.createBook();
		book.setTitle(title);
		book.setAuthor(author);
		book.setCopies(copies);
		book.setCondition(Condition.USED);
		return book;
	}

	static Library fill(CDOTransaction transaction) {
		Library library = create();
		transaction.createResource(PATH).getContents().add(library);
		return library;
	}
	// end::shelf[]

	// tag::find[]
	static Library library(CDOView view) {
		return (Library) view.getResource(PATH).getContents().getFirst();
	}

	static Book book(CDOView view, String title) {
		return library(view).getBooks().stream()
				.filter(book -> title.equals(book.getTitle()))
				.findFirst()
				.orElseThrow();
	}
	// end::find[]

}
