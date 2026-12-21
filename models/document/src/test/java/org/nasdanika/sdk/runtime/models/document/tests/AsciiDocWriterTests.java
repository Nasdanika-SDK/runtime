package org.nasdanika.sdk.runtime.models.document.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Document;
import org.nasdanika.sdk.runtime.models.core.Section;
import org.nasdanika.sdk.runtime.models.core.chart.ChartFactory;
import org.nasdanika.sdk.runtime.models.core.document.Column;
import org.nasdanika.sdk.runtime.models.core.document.DocumentFactory;
import org.nasdanika.sdk.runtime.models.core.document.Figure;
import org.nasdanika.sdk.runtime.models.core.document.Frame;
import org.nasdanika.sdk.runtime.models.core.document.FrameReference;
import org.nasdanika.sdk.runtime.models.core.document.Include;
import org.nasdanika.sdk.runtime.models.core.document.ItemList;
import org.nasdanika.sdk.runtime.models.core.document.Link;
import org.nasdanika.sdk.runtime.models.core.document.Listing;
import org.nasdanika.sdk.runtime.models.core.document.Row;
import org.nasdanika.sdk.runtime.models.core.document.Table;
import org.nasdanika.sdk.runtime.models.core.document.Text;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterpriseFactory;
import org.nasdanika.sdk.runtime.models.core.enterprise.Representation;
import org.nasdanika.sdk.runtime.models.core.enterprise.RepresentationElement;
import org.nasdanika.sdk.runtime.models.document.asciidoc.AsciiDocWriter;

class AsciiDocWriterTests {

	private static final DocumentFactory FACTORY = DocumentFactory.eINSTANCE;

	private final AsciiDocWriter writer = new AsciiDocWriter();

	@Test
	void aDocumentIsATitleAndNestedSections() {
		Document document = CoreFactory.eINSTANCE.createDocument();
		document.setId("doc");
		document.setName("A *document*");
		Section section = section("one", "One", text("# Heading\n\ntext"), section("two", "Two", text("**deeper**")));
		document.getRepresentations().addAll(List.of(group(text("Introduction")), section));

		assertThat(writer.write(document)).isEqualTo("""
				[#doc]
				= A &#42;document&#42;

				Introduction

				[#one]
				== One

				[discrete]
				=== Heading

				text

				[#two]
				=== Two

				**deeper**
				""");
	}

	@Test
	void textIsWrittenByItsFormat() {
		assertThat(write(text("*a* {b}"))).isEqualTo("__a__ &#123;b&#125;\n");
		assertThat(write(text("*a* {b}", "markdown"))).isEqualTo("__a__ &#123;b&#125;\n");
		assertThat(write(text("*a* {b}", "asciidoc"))).isEqualTo("*a* {b}\n");
		assertThat(write(text("*a* {b}", "plain"))).isEqualTo("&#42;a&#42; &#123;b&#125;\n");
		assertThatThrownBy(() -> write(text("a", "html"))).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("html");
	}

	@Test
	void blocks() {
		Listing listing = FACTORY.createListing();
		listing.setLanguage("java");
		listing.setText("code();\n");
		Figure figure = FACTORY.createFigure();
		figure.setLocation("diagram.svg");
		figure.setTitle("A diagram");
		figure.setAlternativeText("Two boxes");
		Link link = FACTORY.createLink();
		link.setTarget("https://example.com");
		link.setLabel("An example");
		Include include = FACTORY.createInclude();
		include.setLocation("other.adoc");
		include.setFormat("asciidoc");

		assertThat(write(listing, figure, link, include)).isEqualTo("""
				[source,java]
				----
				code();
				----

				.A diagram
				image::diagram.svg["Two boxes"]

				link:++https://example.com++[An example]

				include::other.adoc[leveloffset=+1]
				""");
	}

	@Test
	void lists() {
		ItemList nested = FACTORY.createItemList();
		nested.setOrdered(true);
		nested.getItems().add(group(text("first")));
		ItemList list = FACTORY.createItemList();
		list.getItems().add(group(text("one")));
		list.getItems().add(group(text("two"), text("with a list\n\n- a\n- b")));
		list.getItems().add(group(text("three"), nested));

		String asciiDoc = write(list);
		assertThat(asciiDoc).isEqualTo("""
				* one
				* two
				+
				--
				with a list

				* a
				* b
				--
				* three
				.. first
				""");
	}

	@Test
	void aCellHasATextOrBlocks() {
		Table inner = table(row(text("a!b")));
		Table table = table(row(text("a|b"), text("two\n\nparagraphs, `x|y`")), row(inner, text("| c |\n|---|\n| d! |")));
		table.getAttributes().put("asciidoc.cols", "1,2");
		table.getAttributes().put("other", "not written");
		table.getHeader().addAll(List.of(group(text("One")), group(text("Two"))));

		String asciiDoc = write(table);
		assertThat(asciiDoc).startsWith("""
				[%header]
				[cols="1,2"]
				|===
				|One
				|Two

				|a\\|b
				a|
				two
				""");
		try (Rendering rendering = new Rendering()) {
			assertThat(Rendering.seen(rendering.asciiDoc(asciiDoc))).isEqualTo("<table><tr><th>One</th><th>Two</th></tr>"
					+ "<tr><td>a|b</td><td>twoparagraphs,<code>x|y</code></td></tr>"
					+ "<tr><td><table><tr><td>a!b</td></tr></table></td><td><table><tr><th>c</th></tr><tr><td>d!</td></tr></table></td></tr></table>");
		}
	}

	@Test
	void aTableIsMadeFromAFrame() {
		Frame frame = FACTORY.createFrame();
		frame.getColumns().add(column("version", "Version", "v1", "v2"));
		frame.getColumns().add(column("rate", null, "0.7"));
		FrameReference reference = FACTORY.createFrameReference();
		reference.setTarget(frame);
		Table table = FACTORY.createTable();
		table.setTitle("Rates");
		table.setData(reference);

		assertThat(write(table)).isEqualTo("""
				.Rates
				[%header,cols="1,1"]
				|===
				|Version
				|rate

				|v1
				|0.7

				|v2
				|
				|===
				""");
	}

	@Test
	void whatCannotBeWrittenIsAnError() {
		assertThatThrownBy(() -> write(ChartFactory.eINSTANCE.createBarChart())).isInstanceOf(UnsupportedOperationException.class).hasMessageContaining("BarChart");
		assertThatThrownBy(() -> write(table(row(section("s", "In a cell"))))).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("In a cell");
	}

	private String write(RepresentationElement... elements) {
		Document document = CoreFactory.eINSTANCE.createDocument();
		document.getRepresentations().add(group(elements));
		return writer.write(document);
	}

	private static Representation group(RepresentationElement... elements) {
		Representation group = EnterpriseFactory.eINSTANCE.createRepresentation();
		group.getElements().addAll(List.of(elements));
		return group;
	}

	private static Section section(String id, String title, RepresentationElement... elements) {
		Section section = CoreFactory.eINSTANCE.createSection();
		section.setId(id);
		section.setTitle(title);
		section.getElements().addAll(List.of(elements));
		return section;
	}

	private static Text text(String text) {
		return text(text, null);
	}

	private static Text text(String text, String format) {
		Text element = FACTORY.createText();
		element.setText(text);
		element.setFormat(format);
		return element;
	}

	private static Table table(Row... rows) {
		Table table = FACTORY.createTable();
		table.getRows().addAll(List.of(rows));
		return table;
	}

	private static Row row(RepresentationElement... cells) {
		Row row = FACTORY.createRow();
		List.of(cells).forEach(cell -> row.getCells().add(group(cell)));
		return row;
	}

	private static Column column(String name, String label, String... values) {
		Column column = FACTORY.createColumn();
		column.setName(name);
		column.setLabel(label);
		column.getValues().addAll(List.of(values));
		return column;
	}

}
