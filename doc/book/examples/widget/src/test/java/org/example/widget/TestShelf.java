package org.example.widget;

import static org.assertj.core.api.Assertions.assertThat;

import org.example.library.Library;
import org.example.library.services.Samples;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.html.Div;
import org.nasdanika.sdk.runtime.models.html.HtmlFactory;
import org.nasdanika.sdk.runtime.models.html.bootstrap.generator.BootstrapStructure;
import org.nasdanika.sdk.runtime.models.html.bootstrap.widgets.BootstrapContext;
import org.nasdanika.sdk.runtime.models.html.generator.Generator;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.markdown.GfmContext;
import org.nasdanika.sdk.runtime.widget.markdown.MarkdownContext;
import org.nasdanika.sdk.runtime.widget.terminal.GridContext;
import org.nasdanika.sdk.runtime.widget.terminal.TerminalContext;

/**
 * One view of the sample library in four formats.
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

	@Test
	void inBootstrap() {
		// tag::bootstrap[]
		Div page = HtmlFactory.eINSTANCE.createDiv();
		Kinds<BootstrapContext> kinds = Kinds.of(BootstrapContext.class);
		Shelf.books(kinds, library, 1970).render(new BootstrapContext(page));
		String html = new Generator(new BootstrapStructure()).generate(page);

		assertThat(html).isEqualTo("""
				<div>
				  <div class="card mb-3">
				    <h1 class="card-header h5">A Modeler's Shelf</h1>
				    <div class="card-body">
				      <p>Published before 1970.</p>
				      <table class="table">
				        <thead>
				          <tr>
				            <th scope="col" style="width: 75%;">Title</th>
				            <th scope="col" style="width: 25%;">Year</th>
				          </tr>
				        </thead>
				        <tbody>
				          <tr>
				            <td>The Art of Computer Programming</td>
				            <td>1968</td>
				          </tr>
				          <tr>
				            <td>On the Origin of Species</td>
				            <td>1859</td>
				          </tr>
				          <tr>
				            <td>War and Peace</td>
				            <td>1869</td>
				          </tr>
				        </tbody>
				      </table>
				    </div>
				  </div>
				</div>""");
		// end::bootstrap[]
	}

}
