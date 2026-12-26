package org.nasdanika.sdk.runtime.models.document.asciidoc;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.eclipse.emf.common.util.EMap;
import org.nasdanika.sdk.runtime.models.core.base.Attributed;
import org.nasdanika.sdk.runtime.models.core.chart.Chart;
import org.nasdanika.sdk.runtime.models.core.document.AbstractFrame;
import org.nasdanika.sdk.runtime.models.core.document.Column;
import org.nasdanika.sdk.runtime.models.core.document.Document;
import org.nasdanika.sdk.runtime.models.core.document.Figure;
import org.nasdanika.sdk.runtime.models.core.document.Frame;
import org.nasdanika.sdk.runtime.models.core.document.FrameReference;
import org.nasdanika.sdk.runtime.models.core.document.Include;
import org.nasdanika.sdk.runtime.models.core.document.ItemList;
import org.nasdanika.sdk.runtime.models.core.document.Link;
import org.nasdanika.sdk.runtime.models.core.document.Listing;
import org.nasdanika.sdk.runtime.models.core.document.Row;
import org.nasdanika.sdk.runtime.models.core.document.Section;
import org.nasdanika.sdk.runtime.models.core.document.Table;
import org.nasdanika.sdk.runtime.models.core.document.Text;
import org.nasdanika.sdk.runtime.models.core.enterprise.Representation;
import org.nasdanika.sdk.runtime.models.core.enterprise.RepresentationElement;
import org.nasdanika.sdk.runtime.models.svg.chart.ChartSvgWriter;
import org.nasdanika.sdk.runtime.models.svg.resource.SvgFormat;

/**
 * Writes documents of the document model as AsciiDoc.
 *
 * <p>
 * A document is written with its name as the title, so it can be rendered by itself, and it can be
 * included in a book with {@code leveloffset}. Sections are nested under the title, and the id of a
 * document or a section is its anchor. The documentation of an element describes the element and is
 * not a part of what is shown, so it is not written.
 *
 * <p>
 * Text in Markdown, which is also the format of text that does not name one, is converted by
 * {@link MarkdownToAsciiDoc}. Headings in a text are below the section it is in and are not sections,
 * so what follows the text stays in the same section. Text in {@value #ASCIIDOC} is written as it is,
 * and text in {@value #PLAIN} is shown exactly.
 *
 * <p>
 * Attributes of a section or a block whose names start with {@value #ATTRIBUTE_PREFIX} are written as
 * its AsciiDoc attributes, without the prefix: {@code asciidoc.cols} for the columns of a table.
 *
 * <p>
 * A chart is drawn as SVG in a file beside the document, so a document with charts is written to a
 * file: {@link #write(Document, Path)}. The name of the drawing is the name of the document's file
 * with the id of the chart, or with its number if it has no id: {@code report-boxes.svg},
 * {@code report-chart-1.svg}. AsciiDoc looks for images in the {@code imagesdir} of the document that
 * is rendered, so a book that includes the document from another directory sets it.
 *
 * <p>
 * What the writer does not know is an error and is not left out.
 */
public class AsciiDocWriter {

	public static final String MARKDOWN = "markdown";
	public static final String ASCIIDOC = "asciidoc";
	public static final String PLAIN = "plain";

	public static final String ATTRIBUTE_PREFIX = "asciidoc.";

	private static final int TITLE_LEVEL = 1;

	/**
	 * Writes a document to a file in UTF-8, and its charts to files beside it, creating the directory
	 * if needed. Nothing is written if a part of the document cannot be.
	 */
	public void write(Document document, Path file) throws IOException {
		String name = file.getFileName().toString();
		int extension = name.lastIndexOf('.');
		Drawings drawings = new Drawings(extension > 0 ? name.substring(0, extension) : name, new LinkedHashMap<>());
		String text = text(document, drawings);
		Path directory = file.toAbsolutePath().getParent();
		if (directory != null) {
			Files.createDirectories(directory);
		}
		for (Map.Entry<String, String> drawing: drawings.files().entrySet()) {
			Files.writeString(file.resolveSibling(drawing.getKey()), drawing.getValue());
		}
		Files.writeString(file, text);
	}

	/**
	 * @throws UnsupportedOperationException if the document has a chart, which needs a file:
	 * {@link #write(Document, Path)}
	 */
	public String write(Document document) {
		return text(document, null);
	}

	private String text(Document document, Drawings drawings) {
		List<String> parts = new ArrayList<>();
		if (document.getName() != null && !document.getName().isBlank()) {
			parts.add(anchor(document.getId()) + "= " + MarkdownToAsciiDoc.plain(document.getName().strip()));
		}
		for (Representation representation: document.getRepresentations()) {
			parts.add(element(representation, new Place(TITLE_LEVEL, 0, 0, drawings)));
		}
		return join(parts) + "\n";
	}

	/**
	 * Where an element is written.
	 *
	 * @param level Of the section it is in, as the number of equal signs in its title
	 * @param lists The number of lists it is in
	 * @param tables The number of tables it is in
	 * @param drawings Of the document, or null if there is no place for them
	 */
	private record Place(int level, int lists, int tables, Drawings drawings) { }

	/**
	 * The charts of a document, drawn.
	 *
	 * @param prefix Of the names of the files
	 * @param files Their content by name
	 */
	private record Drawings(String prefix, Map<String, String> files) {

		/**
		 * @return The name of the file
		 */
		String add(String id, String content) {
			String suffix = id == null || id.isBlank() ? "chart-" + (files.size() + 1) : id.strip().replaceAll("[^\\p{L}\\p{N}._-]+", "-");
			String name = prefix + "-" + suffix + ".svg";
			for (int i = 2; files.containsKey(name); ++i) {
				name = prefix + "-" + suffix + "-" + i + ".svg";
			}
			files.put(name, content);
			return name;
		}

	}

	/**
	 * Converts Markdown text. To be overridden to change how, such as where links go.
	 *
	 * @param level Of the section the text is in, as the number of equal signs in its title
	 */
	protected MarkdownToAsciiDoc markdown(int level) {
		return new MarkdownToAsciiDoc(level, true);
	}

	/**
	 * Draws charts. To be overridden to change how they look.
	 */
	protected ChartSvgWriter charts() {
		return new ChartSvgWriter();
	}

	private String element(RepresentationElement element, Place place) {
		return switch (element) {
			case Section section -> section(section, place);
			case Representation group -> elements(group, place);
			case Text text -> attributes(text) + text(text, place);
			case Table table -> table(table, place);
			case ItemList list -> attributes(list) + list(list, place);
			case Listing listing -> attributes(listing) + MarkdownToAsciiDoc.listing(listing.getLanguage(), nonNull(listing.getText()));
			case Figure figure -> attributes(figure) + MarkdownToAsciiDoc.image(figure.getLocation(), figure.getTitle(), figure.getAlternativeText());
			case Chart<?> chart -> chart(chart, place);
			case Link link -> attributes(link) + markdown(place.level()).link(link.getTarget(), link.getLabel() == null ? "" : MarkdownToAsciiDoc.plain(link.getLabel()));
			case Include include -> attributes(include) + include(include, place);
			default -> throw new UnsupportedOperationException("Not written as AsciiDoc: " + element.eClass().getName());
		};
	}

	private String elements(Representation representation, Place place) {
		return join(representation.getElements().stream().map(element -> element(element, place)).toList());
	}

	private String section(Section section, Place place) {
		if (place.tables() > 0 || place.lists() > 0) {
			throw new IllegalArgumentException("A section cannot be in a table or a list: " + section.getTitle());
		}
		String title = "=".repeat(place.level() + 1) + " " + MarkdownToAsciiDoc.plain(nonNull(section.getTitle()).strip());
		return join(List.of(attributes(section) + anchor(section.getId()) + title, elements(section, new Place(place.level() + 1, 0, 0, place.drawings()))));
	}

	private String text(Text text, Place place) {
		String content = nonNull(text.getText());
		return switch (format(text)) {
			case MARKDOWN -> place.tables() > 0 ? markdown(place.level()).convertInCell(content) : markdown(place.level()).convert(content);
			case ASCIIDOC -> content.strip();
			case PLAIN -> MarkdownToAsciiDoc.plain(content.strip());
			default -> throw new IllegalArgumentException("Text in a format that is not converted to AsciiDoc: " + text.getFormat());
		};
	}

	private static String format(Text text) {
		return text.getFormat() == null || text.getFormat().isBlank() ? MARKDOWN : text.getFormat();
	}

	private static String include(Include include, Place place) {
		if (!ASCIIDOC.equals(include.getFormat())) {
			throw new IllegalArgumentException("Only AsciiDoc is included in AsciiDoc: " + include.getLocation() + " is in " + include.getFormat());
		}
		return "include::" + include.getLocation() + "[leveloffset=+" + place.level() + "]";
	}

	// Charts

	/**
	 * An image of the drawing. The title of the chart is the caption. With a tooltip, the drawing is made
	 * a part of an HTML page, since a browser shows no tooltips of an image.
	 */
	private String chart(Chart<?> chart, Place place) {
		if (place.drawings() == null) {
			throw new UnsupportedOperationException("A chart is drawn in a file beside the document, so write the document to a file: " + chart.eClass().getName());
		}
		String name = place.drawings().add(chart.getId(), SvgFormat.toString(charts().write(chart)));
		boolean options = chart.getAttributes().containsKey(ATTRIBUTE_PREFIX + "opts") || chart.getAttributes().containsKey(ATTRIBUTE_PREFIX + "options");
		String alternativeText = nonNull(chart.getAlternativeText()).isBlank() ? chart.getTitle() : chart.getAlternativeText();
		return (chart.getTooltip() == null || options ? "" : "[opts=\"inline\"]\n") + attributes(chart) + MarkdownToAsciiDoc.image(name, chart.getTitle(), alternativeText);
	}

	// Lists

	private String list(ItemList list, Place place) {
		String marker = (list.isOrdered() ? "." : "*").repeat(place.lists() + 1);
		return list.getItems().stream().map(item -> marker + " " + item(item, new Place(place.level(), place.lists() + 1, place.tables(), place.drawings()))).collect(Collectors.joining("\n"));
	}

	/**
	 * Text of one paragraph goes to the line of the marker. Anything else is in an open block that is
	 * attached to the item, apart from a list, which is nested.
	 */
	private String item(Representation item, Place place) {
		StringBuilder out = new StringBuilder();
		List<RepresentationElement> attached = new ArrayList<>();
		for (RepresentationElement element: item.getElements()) {
			if (out.isEmpty() && attached.isEmpty() && isParagraph(element)) {
				out.append(element(element, place));
			} else {
				attached.add(element);
			}
		}
		if (out.isEmpty()) {
			out.append("{empty}");
		}
		if (attached.size() == 1 && attached.getFirst() instanceof ItemList nested) {
			return out.append("\n").append(element(nested, place)).toString();
		}
		if (!attached.isEmpty()) {
			out.append("\n+\n--\n").append(join(attached.stream().map(element -> element(element, new Place(place.level(), 0, place.tables(), place.drawings()))).toList())).append("\n--");
		}
		return out.toString();
	}

	private static boolean isParagraph(RepresentationElement element) {
		return element instanceof Text text && text.getAttributes().isEmpty() && switch (format(text)) {
			case MARKDOWN -> MarkdownToAsciiDoc.isParagraph(text.getText());
			case PLAIN -> !nonNull(text.getText()).strip().contains("\n\n");
			default -> false;
		};
	}

	// Tables

	private String table(Table table, Place place) {
		if (place.tables() > 1) {
			throw new IllegalArgumentException("AsciiDoc has no tables in a table that is in a table");
		}
		char separator = place.tables() > 0 ? '!' : '|';
		List<String> header = new ArrayList<>();
		List<List<String>> rows = new ArrayList<>();
		if (table.getRows().isEmpty() && table.getData() != null) {
			Frame frame = frame(table.getData());
			for (Column column: frame.getColumns()) {
				header.add(separator + MarkdownToAsciiDoc.cell(MarkdownToAsciiDoc.plain(column.getLabel() == null ? nonNull(column.getName()) : column.getLabel()), separator));
			}
			int size = frame.getColumns().stream().mapToInt(column -> column.getValues().size()).max().orElse(0);
			for (int i = 0; i < size; ++i) {
				int index = i;
				rows.add(frame.getColumns().stream()
						.map(column -> index < column.getValues().size() ? nonNull(column.getValues().get(index)) : "")
						.map(value -> separator + MarkdownToAsciiDoc.cell(MarkdownToAsciiDoc.plain(value), separator))
						.toList());
			}
		} else {
			table.getHeader().forEach(cell -> header.add(cell(cell, separator, place)));
			for (Row row: table.getRows()) {
				rows.add(row.getCells().stream().map(cell -> cell(cell, separator, place)).toList());
			}
		}
		List<String> lines = new ArrayList<>();
		if (!header.isEmpty()) {
			lines.add(String.join("\n", header));
		}
		rows.forEach(row -> lines.add(String.join("\n", row)));

		int columns = header.isEmpty() ? rows.isEmpty() ? 1 : rows.getFirst().size() : header.size();
		String title = table.getTitle() == null || table.getTitle().isBlank() ? "" : "." + MarkdownToAsciiDoc.plain(table.getTitle().strip()) + "\n";
		String widths = table.getAttributes().containsKey(ATTRIBUTE_PREFIX + "cols") ? "" : "cols=\"" + "1,".repeat(columns - 1) + "1\"";
		String options = (header.isEmpty() ? "" : "%header") + (header.isEmpty() || widths.isEmpty() ? "" : ",") + widths;
		return title + (options.isEmpty() ? "" : "[" + options + "]\n") + attributes(table) + separator + "===\n" + String.join("\n\n", lines) + "\n" + separator + "===";
	}

	private static Frame frame(AbstractFrame data) {
		Frame frame = switch (data) {
			case Frame own -> own;
			case FrameReference reference when reference.getTarget() != null -> reference.getTarget();
			default -> throw new IllegalArgumentException("No data in " + data);
		};
		if (frame.getLocation() != null && frame.getColumns().stream().allMatch(column -> column.getValues().isEmpty())) {
			throw new UnsupportedOperationException("Data is not read from " + frame.getLocation());
		}
		return frame;
	}

	private String cell(Representation cell, char separator, Place place) {
		boolean simple = cell.getElements().isEmpty() || cell.getElements().size() == 1 && isParagraph(cell.getElements().getFirst());
		String content = elements(cell, new Place(place.level(), 0, place.tables() + 1, place.drawings()));
		return (simple ? separator : "a" + separator + "\n") + MarkdownToAsciiDoc.cell(content, separator);
	}

	// Attributes

	private static String anchor(String id) {
		return id == null || id.isBlank() ? "" : "[#" + id + "]\n";
	}

	private static String attributes(Attributed element) {
		EMap<String, String> attributes = element.getAttributes();
		String list = attributes.stream()
				.filter(entry -> entry.getKey().startsWith(ATTRIBUTE_PREFIX))
				.map(entry -> entry.getKey().substring(ATTRIBUTE_PREFIX.length()) + "=\"" + nonNull(entry.getValue()).replace("\"", "\\\"") + "\"")
				.collect(Collectors.joining(","));
		return list.isEmpty() ? "" : "[" + list + "]\n";
	}

	private static String nonNull(String text) {
		return text == null ? "" : text;
	}

	private static String join(List<String> parts) {
		return parts.stream().filter(part -> !part.isBlank()).collect(Collectors.joining("\n\n"));
	}

}
