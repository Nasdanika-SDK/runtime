package org.nasdanika.sdk.runtime.models.markdown.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.common.NasdanikaResourceSet;
import org.nasdanika.sdk.runtime.common.TypeToken;
import org.nasdanika.sdk.runtime.common.capability.CapabilityLoader;
import org.nasdanika.sdk.runtime.common.capability.Requirement;
import org.nasdanika.sdk.runtime.common.capability.emf.ContentsHandlingResource;
import org.nasdanika.sdk.runtime.common.capability.emf.ResourceContentsHandler;
import org.nasdanika.sdk.runtime.models.markdown.Attributable;
import org.nasdanika.sdk.runtime.models.markdown.BulletListItem;
import org.nasdanika.sdk.runtime.models.markdown.Document;
import org.nasdanika.sdk.runtime.models.markdown.FencedCodeBlock;
import org.nasdanika.sdk.runtime.models.markdown.FencedDiv;
import org.nasdanika.sdk.runtime.models.markdown.Heading;
import org.nasdanika.sdk.runtime.models.markdown.HeadingLevel;
import org.nasdanika.sdk.runtime.models.markdown.Link;
import org.nasdanika.sdk.runtime.models.markdown.MarkdownFactory;
import org.nasdanika.sdk.runtime.models.markdown.Node;
import org.nasdanika.sdk.runtime.models.markdown.TableCell;

/**
 * Markdown files loaded as models, by the resource set and by handlers that build on Markdown.
 */
public class MarkdownTests {

	private static final Path PRODUCT_DOMAIN = Path.of("src/test/resources/product-domain.md");

	@Test
	public void testHeadings() throws Exception {
		Document document = load("headings.md", """
				# Heading {id="intro" class="title"}

				A paragraph with **bold** text. {lang="en"}

				- item one {.highlight}
				- item two

				## Heading 2

				My important info

				### Heading 3  {id="intro 3" class="title 3"}

				Even more important info

				## Heading 2 again

				purum param {#id .class key=value}

				# Heading 1 again

				zusu

				########## Heading 10 {#id .class key=value}
				""");

		// Seven or more # are not a heading but text
		assertThat(outline(document)).isEqualTo("""
				Document
				  Heading H1
				    Paragraph
				    BulletList
				      BulletListItem
				        Paragraph
				      BulletListItem
				        Paragraph
				    Heading H2
				      Paragraph
				      Heading H3
				        Paragraph
				    Heading H2
				      Paragraph
				  Heading H1
				    Paragraph
				    Paragraph
				""");

		Heading heading = (Heading) document.getChildren().getFirst();
		assertThat(heading.getLevel()).isEqualTo(HeadingLevel.H1);
		assertThat(attributes(heading)).containsExactly("id=intro", "class=title");
		assertThat(heading.getContent()).startsWith("# Heading {").endsWith("purum param {#id .class key=value}\n\n");

		BulletListItem item = all(document, BulletListItem.class).getFirst();
		assertThat(item.getContent()).isEqualTo("- item one {.highlight}\n");
	}

	@Test
	public void testResource() throws Exception {
		Resource resource = NasdanikaResourceSet.createAndConfigure().getResource(fileURI(PRODUCT_DOMAIN), true);
		assertThat(resource).isInstanceOf(ContentsHandlingResource.class);
		Document document = (Document) resource.getContents().getFirst();

		assertThat(all(document, Heading.class)).extracting(h -> h.getLevel().getValue()).containsExactly(1, 2, 3, 4, 4, 5);
		assertThat(all(document, TableCell.class)).extracting(TableCell::getText).contains("Header 1", "Data A", "Info Y");

		Link link = all(document, Link.class).getFirst();
		assertThat(link.getText()).isEqualTo("linking");
		assertThat(link.getUrl()).isEqualTo("to_somewhere");

		FencedCodeBlock code = all(document, FencedCodeBlock.class).getFirst();
		assertThat(code.getInfo()).startsWith("yaml");
		assertThat(code.getContent()).contains("authority: org.nasdanika");

		// The inner fence is closed before the outer one
		List<FencedDiv> fencedDivs = all(document, FencedDiv.class);
		assertThat(fencedDivs).hasSize(2);
		assertThat(fencedDivs.get(1).eContainer()).isSameAs(fencedDivs.get(0));
		assertThat(fencedDivs.get(0).getContent()).contains("Level 2 footer").doesNotContain("Level 2 footer\n\n::::\n\n");
		assertThat(fencedDivs.get(1).getContent()).contains("Nested paragraph text").doesNotContain("Level 2 footer");

		Resource xmi = NasdanikaResourceSet.createAndConfigure().createResource(fileURI(Path.of("target/product-domain.xml")));
		xmi.getContents().add(EcoreUtil.copy(document));
		xmi.save(null);
		Resource read = NasdanikaResourceSet.createAndConfigure().getResource(xmi.getURI(), true);
		assertThat(outline((Document) read.getContents().getFirst())).isEqualTo(outline(document));
	}

	/**
	 * What is saved is the text that was loaded, to the byte, not only what the elements cover.
	 */
	@Test
	public void testSave() throws Exception {
		assertRoundTrip("crlf.md", Files.readString(PRODUCT_DOMAIN).replace("\r\n", "\n").replace("\n", "\r\n"));
		assertRoundTrip("no-trailing-line.md", "\n\n# M\u01EB\u017E \u201Cman\u201D\n\ntext");
		assertRoundTrip("trailing-lines.md", "# Title\n\ntext  \n\n\n");
		assertRoundTrip("empty.md", "");
	}

	private void assertRoundTrip(String name, String text) throws Exception {
		Document document = load(name, text);
		Resource resource = document.eResource();
		resource.setURI(fileURI(Path.of("target/saved", name)));
		resource.save(null);
		assertThat(Files.readString(Path.of("target/saved", name))).isEqualTo(text);
	}

	@Test
	public void testSaveNeedsLoadedDocument() {
		Resource resource = NasdanikaResourceSet.createAndConfigure().createResource(fileURI(Path.of("target/saved/created.md")));
		assertThatThrownBy(() -> resource.save(null)).hasMessageContaining("one Document");
		resource.getContents().add(MarkdownFactory.eINSTANCE.createDocument());
		assertThatThrownBy(() -> resource.save(null)).hasMessageContaining("no content to save");
	}

	/**
	 * A line of colons with nothing to close is an element like any other.
	 */
	@Test
	public void testClosingFenceWithoutOpening() throws Exception {
		assertThat(outline(load("fence.md", "# Title\n\n:::\n\ntext\n"))).isEqualTo("""
				Document
				  Heading H1
				    FencedDiv
				    Paragraph
				""");
	}

	/**
	 * Qualifiers nobody handles leave a Markdown document.
	 */
	@Test
	public void testUnknownQualifier() throws Exception {
		assertThat(load("library.glossary.md", "# Library\n").getChildren()).singleElement().isInstanceOf(Heading.class);
	}

	/**
	 * How a handler of a qualifier to the left of md gets the document it builds on.
	 */
	@Test
	public void testDocumentHandler() throws Exception {
		Resource resource = NasdanikaResourceSet.createAndConfigure().createResource(URI.createURI("memory:/library.glossary.md"));
		ResourceContentsHandler<Document> handler = CapabilityLoader.getInstance().loadOne(Requirement.of(
				new TypeToken<ResourceContentsHandler<Document>>() {},
				ResourceContentsHandler.createRequirement(resource, Document.class, new String[] { "md", "glossary", "library" }, 0)));

		Document document = handler.load(Files.newInputStream(PRODUCT_DOMAIN), null);
		assertThat(document.getChildren()).singleElement().isInstanceOf(Heading.class);
	}

	// --- Helpers ---

	private static URI fileURI(Path path) {
		return URI.createFileURI(new File(path.toString()).getAbsolutePath());
	}

	private static Document load(String name, String text) throws Exception {
		Path file = Path.of("target/loaded", name);
		Files.createDirectories(file.getParent());
		Files.write(file, text.getBytes(StandardCharsets.UTF_8));
		return (Document) NasdanikaResourceSet.createAndConfigure().getResource(fileURI(file), true).getContents().getFirst();
	}

	private static <T extends EObject> List<T> all(Document document, Class<T> type) {
		List<T> ret = new java.util.ArrayList<>();
		document.eAllContents().forEachRemaining(e -> {
			if (type.isInstance(e)) {
				ret.add(type.cast(e));
			}
		});
		return ret;
	}

	private static List<String> attributes(Attributable attributable) {
		return attributable.getAttributes().stream().map(a -> a.getKey() + "=" + a.getValue()).toList();
	}

	private static String outline(Node node) {
		String name = node.eClass().getName() + (node instanceof Heading heading ? " " + heading.getLevel() : "");
		return name + "\n" + node.getChildren().stream().map(MarkdownTests::outline).collect(Collectors.joining()).indent(2);
	}

}
