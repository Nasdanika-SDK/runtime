package org.nasdanika.sdk.runtime.models.html.bootstrap.widgets;

import java.util.List;
import java.util.function.Supplier;

import org.nasdanika.sdk.runtime.models.html.HtmlFactory;
import org.nasdanika.sdk.runtime.models.html.Node;
import org.nasdanika.sdk.runtime.models.html.bootstrap.components.content.ContentFactory;
import org.nasdanika.sdk.runtime.models.html.widgets.HtmlContext.Mode;
import org.nasdanika.sdk.runtime.models.html.widgets.HtmlKinds;
import org.nasdanika.sdk.runtime.widget.Badge;
import org.nasdanika.sdk.runtime.widget.KindFactory;
import org.nasdanika.sdk.runtime.widget.KindProvider;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Variant;
import org.nasdanika.sdk.runtime.widget.Widget;

/**
 * The kinds Bootstrap does better than plain HTML, for {@link BootstrapContext}: a badge in its
 * logical color, a section as a card with its title in the card's header, and a table styled by
 * Bootstrap. Text, links and lists are HTML's.
 */
// tag::kinds[]
public class BootstrapKinds extends KindFactory {

	public BootstrapKinds() {
		super(
			new KindProvider<>(Badge.class, BootstrapContext.class, new BootstrapBadge()),
			new KindProvider<>(Section.class, BootstrapContext.class, new BootstrapSection()),
			new KindProvider<>(Table.class, BootstrapContext.class, new BootstrapTable()));
	}
	// end::kinds[]

	private static final ContentFactory CONTENT = ContentFactory.eINSTANCE;

	// tag::badge[]
	private static final class BootstrapBadge implements Badge<BootstrapContext> {

		@Override
		public Widget<Node, BootstrapContext> badge(Supplier<String> label, Variant variant) {
			return context -> {
				var badge = CONTENT.createBadge();
				badge.setBg(BootstrapContext.variant(variant)); // <1>
				badge.setContent(String.valueOf(label.get())); // <2>
				return context.addInline(badge);
			};
		}

	}
	// end::badge[]

	// tag::section[]
	private static final class BootstrapSection implements Section<BootstrapContext> {

		@Override
		public Widget<Node, BootstrapContext> section(
				Widget<?, ? super BootstrapContext> title,
				List<? extends Widget<?, ? super BootstrapContext>> body) {
			return context -> {
				var card = context.add(CONTENT.createCard());
				card.getClasses().add("mb-3");
				var header = HtmlFactory.eINSTANCE.createHeading(); // <1>
				header.setLevel(Math.min(context.getLevel(), 6));
				header.getClasses().addAll(List.of("card-header", "h5"));
				var cardBody = CONTENT.createCardBody();
				card.getContents().addAll(List.of(header, cardBody));
				title.render(context.into(header, Mode.INLINE));
				BootstrapContext content = context.nested(cardBody); // <2>
				for (Widget<?, ? super BootstrapContext> widget: body) {
					widget.render(content);
				}
				return card;
			};
		}

	}
	// end::section[]

	// tag::table[]
	private static final class BootstrapTable implements Table<BootstrapContext> {

		@Override
		public <T> Widget<Node, BootstrapContext> table(
				List<Column<T, BootstrapContext>> columns,
				Rows<T> rows) {
			return context -> {
				var table = context.add(CONTENT.createTable()); // <1>
				table.setHead(HtmlKinds.head(columns, context)); // <2>
				table.getBodies().add(HtmlKinds.body(columns, rows, context));
				return table;
			};
		}

	}
	// end::table[]

}
