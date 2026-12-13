package org.example.widget;

import java.util.List;
import java.util.Optional;

import org.example.library.Book;
import org.example.library.Library;
import org.nasdanika.sdk.runtime.widget.ItemList;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Text;
import org.nasdanika.sdk.runtime.widget.Widget;

/**
 * A view of a library's older books, written once for every format that has the kinds it asks for.
 */
public final class Shelf {

	private Shelf() {
	}

	// tag::view[]
	public static <C> Widget<?, C> books(Kinds<C> kinds, Library library, int before) {
		Text<C> text = kinds.require(Text.class);
		Section<C> section = kinds.require(Section.class);
		ItemList<C> list = kinds.require(ItemList.class);
		Optional<Table<C>> table = kinds.find(Table.class); // <1>

		Table.Column<Book, C> title = new Table.Column<>(
				text.text("Title"), book -> text.text(book.getName()), 3);
		Table.Column<Book, C> year = new Table.Column<>(
				text.text("Year"), book -> text.text(String.valueOf(book.getYear())), 1);

		List<Book> books = library.publishedBefore(before); // <2>
		Widget<?, C> body = table
				.<Widget<?, C>>map(kind -> kind.table(List.of(title, year), Table.Rows.of(books)))
				.orElseGet(() -> list.list(false, books.stream() // <3>
						.map(book -> text.text(book.getName() + ", " + book.getYear()))
						.toList()));

		return section.section( // <4>
				text.text(library.getName()),
				List.of(text.text("Published before " + before + "."), body));
	}
	// end::view[]

}
