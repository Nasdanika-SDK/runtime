package org.example.widget;

import static org.assertj.core.api.Assertions.assertThat;

import org.example.library.Library;
import org.example.library.services.Samples;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.markdown.GfmContext;
import org.nasdanika.sdk.runtime.widget.markdown.MarkdownContext;
import org.nasdanika.sdk.runtime.widget.terminal.GridContext;
import org.nasdanika.sdk.runtime.widget.terminal.TerminalContext;

/**
 * One view of the sample library in three formats.
 */
class TestShelf {

	private final Library library = Samples.library();

	@Test
	void inGitHubFlavoredMarkdown() {
		// tag::gfm[]
		StringBuilder out = new StringBuilder();
		Shelf.books(Kinds.of(GfmContext.class), library, 1970).render(new GfmContext(out));

		assertThat(out.toString()).isEqualTo("""
				# A Modeler's Shelf

				Published before 1970.

				| Title | Year |
				| --- | --- |
				| The Art of Computer Programming | 1968 |
				| On the Origin of Species | 1859 |
				| War and Peace | 1869 |

				""");
		// end::gfm[]
	}

	@Test
	void inCommonMarkWhichHasNoTables() {
		// tag::commonmark[]
		StringBuilder out = new StringBuilder();
		Shelf.books(Kinds.of(MarkdownContext.class), library, 1970).render(new MarkdownContext(out));

		assertThat(out.toString()).isEqualTo("""
				# A Modeler's Shelf

				Published before 1970.

				- The Art of Computer Programming, 1968
				- On the Origin of Species, 1859
				- War and Peace, 1869

				""");
		// end::commonmark[]
	}

	@Test
	void onATerminal() {
		// tag::terminal[]
		GridContext screen = new GridContext(48, 8);
		Shelf.books(Kinds.of(TerminalContext.class), library, 1970).render(screen);

		assertThat(screen.toString()).isEqualTo("""
				A Modeler's Shelf
				  Published before 1970.
				  Title                             Year
				  --------------------------------- ------------
				  The Art of Computer Programming   1968
				  On the Origin of Species          1859
				  War and Peace                     1869
				""");
		// end::terminal[]
	}

}
