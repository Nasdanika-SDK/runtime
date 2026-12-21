package org.nasdanika.sdk.runtime.models.markdown.tests.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.nasdanika.sdk.runtime.models.markdown.tests.book.Pages.all;
import static org.nasdanika.sdk.runtime.models.markdown.tests.book.Pages.attribute;
import static org.nasdanika.sdk.runtime.models.markdown.tests.book.Pages.code;
import static org.nasdanika.sdk.runtime.models.markdown.tests.book.Pages.rows;
import static org.nasdanika.sdk.runtime.models.markdown.tests.book.Pages.title;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.common.NasdanikaResourceSet;
import org.nasdanika.sdk.runtime.models.markdown.Attributable;
import org.nasdanika.sdk.runtime.models.markdown.Document;
import org.nasdanika.sdk.runtime.models.markdown.FencedCodeBlock;
import org.nasdanika.sdk.runtime.models.markdown.FencedDiv;
import org.nasdanika.sdk.runtime.models.markdown.Heading;
import org.nasdanika.sdk.runtime.models.markdown.Link;
import org.nasdanika.sdk.runtime.models.markdown.Node;
import org.nasdanika.sdk.runtime.models.markdown.Paragraph;
import org.nasdanika.sdk.runtime.models.markdown.TableBlock;
import org.nasdanika.sdk.runtime.models.markdown.TableCell;
import org.nasdanika.sdk.runtime.models.markdown.resource.MarkdownResourceContentsHandler;

/**
 * Listings of the Markdown Model Zephyr Book: a page loaded and read.
 */
public class ReadingTests {

	static final Path BOOK = Path.of("src/test/resources/org/nasdanika/sdk/runtime/models/markdown/tests/book");

	private static final Path PAGE = BOOK.resolve("library.md");

	private static Document page() throws IOException {
		// tag::load[]
		ResourceSet resourceSet = NasdanikaResourceSet.createAndConfigure(); // <1>
		URI uri = URI.createFileURI(PAGE.toAbsolutePath().toString());
		Resource resource = resourceSet.getResource(uri, true); // <2>
		Document page = (Document) resource.getContents().getFirst(); // <3>
		// end::load[]
		return page;
	}

	@Test
	public void text() throws IOException {
		// tag::text[]
		String text = "# Answer\n\nIt is in the [catalog](catalog.md).\n";
		Document answer = new MarkdownResourceContentsHandler()
			.load(new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)), null);
		// end::text[]
		assertThat(all(answer, Link.class)).extracting(Link::getUrl).containsExactly("catalog.md");
	}

	@Test
	public void outline() throws IOException {
		assertThat(outline(page(), "")).isEqualToNormalizingNewlines(Files.readString(BOOK.resolve("library-outline.txt")));
	}

	// tag::outline[]
	static String outline(Node node, String indent) {
		String name = node.eClass().getName(); // <1>
		String text = node instanceof Heading heading ? " " + title(heading) : "";
		String line = "%3d  %s%s%s%n"
			.formatted(node.getStartLineNumber() + 1, indent, name, text); // <2>
		return node instanceof TableBlock
			? line // <3>
			: line + node.getChildren().stream()
				.map(child -> outline(child, indent + "  "))
				.collect(Collectors.joining());
	}
	// end::outline[]

	@Test
	public void sections() throws IOException {
		Document page = page();
		// tag::sections[]
		List<String> sections = all(page, Heading.class)
			.map(section -> path(section) + ": "
				+ section.getContent().lines().count() + " lines") // <1>
			.toList();
		// end::sections[]
		assertThat(sections).containsExactlyElementsOf(Files.readAllLines(BOOK.resolve("library-sections.txt")));

		Heading example = all(page, Heading.class).filter(h -> "An example".equals(title(h))).findFirst().orElseThrow();
		assertThat(example.getContent()).startsWith("### An example").contains("title: Dune").doesNotContain("Author");
	}

	// tag::path[]
	static String path(Heading section) {
		return section.eContainer() instanceof Heading parent // <1>
			? path(parent) + " / " + title(section)
			: title(section);
	}
	// end::path[]

	@Test
	public void tables() throws IOException {
		Document page = page();
		// tag::tables[]
		List<String> properties = rows(page).stream()
			.map(row -> (TableCell) row.getChildren().getFirst()) // <1>
			.map(TableCell::getText) // <2>
			.toList();
		// end::tables[]
		assertThat(properties).containsExactly("title", "pages", "author", "name", "born");
	}

	@Test
	public void codeBlocks() throws IOException {
		Document page = page();
		// tag::code[]
		FencedCodeBlock example = all(page, FencedCodeBlock.class)
			.filter(block -> "yaml".equals(block.getInfo())) // <1>
			.findFirst()
			.orElseThrow();
		String yaml = code(example); // <2>
		// end::code[]
		assertThat(yaml).isEqualTo("title: Dune\npages: 412");
	}

	@Test
	public void links() throws IOException {
		Document page = page();
		// tag::links[]
		List<String> problems = new ArrayList<>();
		for (Link link : all(page, Link.class).toList()) {
			String target = link.getPageRef(); // <1>
			boolean isPage = !target.isEmpty() && URI.createURI(target).isRelative(); // <2>
			if (isPage && !Files.exists(PAGE.resolveSibling(target))) {
				int line = link.getStartLineNumber() + 1; // <3>
				problems.add("library.md:" + line + ": there is no " + target);
			}
		}
		// end::links[]
		// tag::link-problem[]
		assertThat(problems).containsExactly("library.md:4: there is no rules.md");
		// end::link-problem[]
		assertThat(all(page, Link.class)).extracting(Link::getAnchorRef).containsExactly("", "author");
		assertThat(all(page, Link.class)).extracting(Link::getPageRef).containsExactly("rules.md", "");
	}

	@Test
	public void openQuestions() throws IOException {
		Document page = page();
		// tag::questions[]
		List<String> questions = all(page, FencedDiv.class)
			.filter(div -> attribute(div, ".").filter("open-question"::equals).isPresent()) // <1>
			.map(div -> attribute(div, "owner").orElse("anyone") // <2>
				+ ": "
				+ all(div, Paragraph.class).findFirst().orElseThrow().getChars().strip()) // <3>
			.toList();
		// end::questions[]
		assertThat(questions).containsExactly("librarian: Is an audio book a book? It has minutes, and no pages.");
	}

	/**
	 * What the book says about where attributes go and how they are spelled.
	 */
	@Test
	public void attributes() throws IOException {
		Document page = load("""
				# Title {#top .main lang="en"}

				A [link](a.md){.external} and more. {.note}

				- item {#first}

				| A {x=1} |
				|---------|
				| b       |

				```yaml {.example}
				a: 1
				```
				""");
		assertThat(describe(all(page, Heading.class).findFirst().orElseThrow())).containsExactly("#=top", ".=main", "lang=en");
		List<Paragraph> paragraphs = all(page, Paragraph.class).toList();
		assertThat(describe(paragraphs.get(0))).containsExactly(".=external", ".=note");
		assertThat(describe(paragraphs.get(1))).containsExactly("#=first");
		assertThat(paragraphs.get(1).eContainer().eClass().getName()).isEqualTo("BulletListItem");
		assertThat(all(page, TableCell.class).findFirst().orElseThrow().getText()).isEqualTo("A {x=1}");
		FencedCodeBlock block = all(page, FencedCodeBlock.class).findFirst().orElseThrow();
		assertThat(block.getAttributes()).isEmpty();
		assertThat(block.getInfo()).isEqualTo("yaml {.example}");
	}

	private static List<String> describe(Attributable element) {
		return element.getAttributes().stream().map(a -> a.getKey() + "=" + a.getValue()).toList();
	}

	static Document load(String text) throws IOException {
		return new MarkdownResourceContentsHandler().load(new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)), null);
	}

	/**
	 * Divs inside divs may have more colons, fewer, or as many, if each is closed with its own number.
	 */
	@Test
	public void nestedDivs() throws IOException {
		for (String[] colons : new String[][] { { "::::", ":::" }, { ":::", "::::" }, { ":::", ":::" } }) {
			String outer = colons[0];
			String inner = colons[1];
			String text = outer + " outer\n\n" + inner + " inner\n\nA\n\n" + inner + "\n\nB\n\n" + outer + "\n\nC\n";
			assertThat(outline(load(text), "")).isEqualToNormalizingNewlines("""
					  1  Document
					  1    FencedDiv
					  3      FencedDiv
					  5        Paragraph
					  9      Paragraph
					 13    Paragraph
					""");
		}
	}

	/**
	 * What the book says about divs that are not closed.
	 */
	@Test
	public void unclosedDivs() throws IOException {
		Document page = load("# Title\n\n::: note\nText\n:::\n\n::: tip\nMore\n");
		assertThat(outline(page, "")).isEqualToNormalizingNewlines("""
				  1  Document
				  1    Heading Title
				  3      FencedDiv
				  4        Paragraph
				  7      FencedDiv
				  8      Paragraph
				""");
		// tag::unclosed[]
		List<String> unclosed = all(page, FencedDiv.class)
			.filter(div -> div.getClosingEndOffset() == 0) // <1>
			.map(div -> "Line " + (div.getStartLineNumber() + 1) + ": not closed")
			.toList();
		// end::unclosed[]
		assertThat(unclosed).containsExactly("Line 7: not closed");
	}

	/**
	 * What the book says the model leaves out: these tests fail when the model starts to have it.
	 */
	@Test
	public void leftOut() throws IOException {
		// The paragraphs of a quote are where the quote is
		assertThat(outline(load("# Title\n\n> A quote\n"), "")).isEqualToNormalizingNewlines("""
				  1  Document
				  1    Heading Title
				  3      Paragraph
				""");
		// A rule is in the content of the paragraph before it
		Paragraph paragraph = all(load("Text\n\n***\n\n# Title\n"), Paragraph.class).findFirst().orElseThrow();
		assertThat(paragraph.getChars().strip()).isEqualTo("Text");
		assertThat(paragraph.getContent().strip()).isEqualTo("Text\n\n***");
		// Front matter is in the content of the document
		Document page = load("---\ntitle: Library\n---\n\n# Title\n");
		assertThat(outline(page, "")).isEqualToNormalizingNewlines("""
				  1  Document
				  5    Heading Title
				""");
		assertThat(page.getContent()).startsWith("---\ntitle: Library\n---\n");
		// Task lists are bullet lists, definition lists are paragraphs, and there are no images
		assertThat(outline(load("- [x] Done\n\nTerm\n: Definition\n\n![Cover](cover.png)\n"), "")).isEqualToNormalizingNewlines("""
				  1  Document
				  1    BulletList
				  1      BulletListItem
				  1        Paragraph
				  3    Paragraph
				  6    Paragraph
				""");
	}

}
