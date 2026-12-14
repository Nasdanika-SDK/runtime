package org.nasdanika.sdk.runtime.models.html.widgets;

import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

import org.nasdanika.sdk.runtime.models.html.Heading;
import org.nasdanika.sdk.runtime.models.html.HtmlFactory;
import org.nasdanika.sdk.runtime.models.html.Markup;
import org.nasdanika.sdk.runtime.models.html.Node;
import org.nasdanika.sdk.runtime.models.html.TableBody;
import org.nasdanika.sdk.runtime.models.html.TableCell;
import org.nasdanika.sdk.runtime.models.html.TableHead;
import org.nasdanika.sdk.runtime.models.html.TableRow;
import org.nasdanika.sdk.runtime.models.html.widgets.HtmlContext.Mode;
import org.nasdanika.sdk.runtime.widget.Badge;
import org.nasdanika.sdk.runtime.widget.ItemList;
import org.nasdanika.sdk.runtime.widget.KindFactory;
import org.nasdanika.sdk.runtime.widget.KindProvider;
import org.nasdanika.sdk.runtime.widget.Link;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Table.Column;
import org.nasdanika.sdk.runtime.widget.Table.Rows;
import org.nasdanika.sdk.runtime.widget.Text;
import org.nasdanika.sdk.runtime.widget.Variant;
import org.nasdanika.sdk.runtime.widget.Widget;

import io.opentelemetry.api.logs.Severity;

/**
 * The kinds of HTML, for {@link HtmlContext}: text, links, badges, sections, lists and tables,
 * each built from elements of the HTML model. Every widget gives back the node it built.
 *
 * <p>
 * Plain HTML has no palette, so a badge is strong text with its variant in a
 * {@code data-variant} attribute, for a stylesheet to color. A format with a palette, such as
 * Bootstrap, provides its own.
 *
 * <p>
 * {@link #head(List, HtmlContext)} and {@link #body(List, Rows, HtmlContext)} build the sections
 * of a table for any format whose tables are made of HTML rows and cells.
 */
// tag::kinds[]
public class HtmlKinds extends KindFactory {

	public HtmlKinds() {
		super(
			new KindProvider<>(Text.class, HtmlContext.class, new HtmlText()),
			new KindProvider<>(Link.class, HtmlContext.class, new HtmlLink()),
			new KindProvider<>(Badge.class, HtmlContext.class, new HtmlBadge()),
			new KindProvider<>(Section.class, HtmlContext.class, new HtmlSection()),
			new KindProvider<>(ItemList.class, HtmlContext.class, new HtmlItemList()),
			new KindProvider<>(Table.class, HtmlContext.class, new HtmlTable()));
	}
	// end::kinds[]

	private static final HtmlFactory FACTORY = HtmlFactory.eINSTANCE;

	// tag::text[]
	private static final class HtmlText implements Text<HtmlContext> {

		@Override
		public Widget<Node, HtmlContext> text(Supplier<String> value, String format) {
			return context -> {
				String text = String.valueOf(value.get());
				if (HTML.equals(format)) {
					Markup markup = FACTORY.createMarkup(); // <1>
					markup.setContent(text);
					return context.add(markup);
				}
				if (!PLAIN.equals(format)) {
					context.diagnostic( // <2>
							Severity.WARN,
							"No conversion from " + format + " to HTML, rendered as plain text");
				}
				var node = FACTORY.createText(); // <3>
				node.setContent(text);
				return context.addInline(node);
			};
		}

	}
	// end::text[]

	// tag::link[]
	private static final class HtmlLink implements Link<HtmlContext> {

		@Override
		public Widget<Node, HtmlContext> link(
				Widget<?, ? super HtmlContext> label,
				Supplier<String> target) {
			return context -> {
				String href = String.valueOf(target.get());
				if (!context.isSafe(href)) {
					context.diagnostic( // <1>
							Severity.WARN,
							"A link to a target that is not safe, rendered as its label");
					var span = context.addInline(FACTORY.createSpan());
					label.render(context.into(span, Mode.INLINE));
					return span;
				}
				var anchor = context.addInline(FACTORY.createAnchor());
				anchor.setHref(href); // <2>
				label.render(context.into(anchor, Mode.INLINE));
				return anchor;
			};
		}

	}
	// end::link[]

	/** Plain HTML has no palette: a badge is strong text, with its variant for a stylesheet. */
	// tag::badge[]
	private static final class HtmlBadge implements Badge<HtmlContext> {

		@Override
		public Widget<Node, HtmlContext> badge(Supplier<String> label, Variant variant) {
			return context -> {
				var strong = context.addInline(FACTORY.createStrong());
				String name = variant.name().toLowerCase(Locale.ROOT);
				strong.getAttributes().put("data-variant", name);
				var text = FACTORY.createText();
				text.setContent(String.valueOf(label.get()));
				strong.getContents().add(text);
				return strong;
			};
		}

	}
	// end::badge[]

	// tag::section[]
	private static final class HtmlSection implements Section<HtmlContext> {

		@Override
		public Widget<Node, HtmlContext> section(
				Widget<?, ? super HtmlContext> title,
				List<? extends Widget<?, ? super HtmlContext>> body) {
			return context -> {
				var section = context.add(FACTORY.createSection());
				HtmlContext content = context.nested(section); // <1>
				Heading heading = content.add(FACTORY.createHeading());
				heading.setLevel(Math.min(context.getLevel(), 6)); // <2>
				title.render(context.into(heading, Mode.INLINE));
				for (Widget<?, ? super HtmlContext> widget: body) {
					widget.render(content);
				}
				return section;
			};
		}

	}
	// end::section[]

	private static final class HtmlItemList implements ItemList<HtmlContext> {

		@Override
		public Widget<Node, HtmlContext> list(
				boolean ordered,
				List<? extends Widget<?, ? super HtmlContext>> items) {
			return context -> {
				var list = ordered ? FACTORY.createOrderedList() : FACTORY.createUnorderedList();
				context.add(list);
				for (Widget<?, ? super HtmlContext> item: items) {
					var listItem = FACTORY.createListItem();
					list.getItems().add(listItem);
					item.render(context.into(listItem, Mode.INLINE));
				}
				return list;
			};
		}

	}

	// tag::table[]
	private static final class HtmlTable implements Table<HtmlContext> {

		@Override
		public <T> Widget<Node, HtmlContext> table(
				List<Column<T, HtmlContext>> columns,
				Rows<T> rows) {
			return context -> {
				var table = context.add(FACTORY.createTable());
				table.setHead(head(columns, context));
				table.getBodies().add(body(columns, rows, context));
				return table;
			};
		}

	}
	// end::table[]

	/**
	 * The head of a table: a row of header cells. When the columns' weights differ, each header
	 * cell has its column's share of the width.
	 *
	 * @param context The context of the table. Each header renders into a context derived from it
	 */
	// tag::head[]
	public static <T, C extends HtmlContext> TableHead head(
			List<Column<T, C>> columns,
			C context) {
		int total = columns.stream().mapToInt(Column::weight).sum();
		boolean widths = columns.stream().mapToInt(Column::weight).distinct().count() > 1;
		TableRow row = FACTORY.createTableRow();
		for (Column<T, C> column: columns) {
			TableCell cell = FACTORY.createTableCell();
			cell.setHeader(true);
			cell.setScope("col");
			if (widths) {
				long share = Math.round(100.0 * column.weight() / total);
				cell.getStyle().put("width", share + "%"); // <1>
			}
			row.getCells().add(cell);
			column.header().render(cell(context, cell));
		}
		TableHead head = FACTORY.createTableHead();
		head.getRows().add(row);
		return head;
	}
	// end::head[]

	/**
	 * The body of a table: a row of cells for each row, read in order.
	 *
	 * @param context The context of the table. Each cell renders into a context derived from it
	 */
	public static <T, C extends HtmlContext> TableBody body(
			List<Column<T, C>> columns,
			Rows<T> rows,
			C context) {
		TableBody body = FACTORY.createTableBody();
		for (int i = 0; i < rows.size(); ++i) {
			T item = rows.get(i);
			TableRow row = FACTORY.createTableRow();
			for (Column<T, C> column: columns) {
				TableCell cell = FACTORY.createTableCell();
				row.getCells().add(cell);
				column.cell().apply(item).render(cell(context, cell));
			}
			body.getRows().add(row);
		}
		return body;
	}

	/** A context for a cell, of the class of the table's context. */
	@SuppressWarnings("unchecked")
	private static <C extends HtmlContext> C cell(C context, TableCell cell) {
		return (C) context.into(cell, Mode.INLINE);
	}

}
