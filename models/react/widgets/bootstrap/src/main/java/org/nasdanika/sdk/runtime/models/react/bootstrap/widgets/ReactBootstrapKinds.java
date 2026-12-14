package org.nasdanika.sdk.runtime.models.react.bootstrap.widgets;

import java.util.List;
import java.util.function.Supplier;

import org.nasdanika.sdk.runtime.models.html.widgets.HtmlContext.Mode;
import org.nasdanika.sdk.runtime.models.html.widgets.HtmlKinds;
import org.nasdanika.sdk.runtime.models.react.JsxNode;
import org.nasdanika.sdk.runtime.models.react.bootstrap.components.content.ContentFactory;
import org.nasdanika.sdk.runtime.widget.Badge;
import org.nasdanika.sdk.runtime.widget.KindFactory;
import org.nasdanika.sdk.runtime.widget.KindProvider;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Variant;
import org.nasdanika.sdk.runtime.widget.Widget;

/**
 * The kinds React Bootstrap does better than plain HTML, for {@link ReactBootstrapContext}: a badge
 * in its logical color, a section as a card with its title in the card's header, and a table, each
 * a component of React Bootstrap. Text, links and lists are HTML's, as intrinsic elements. Every
 * widget gives back the component it built.
 */
// tag::kinds[]
public class ReactBootstrapKinds extends KindFactory {

	public ReactBootstrapKinds() {
		super(
			new KindProvider<>(Badge.class, ReactBootstrapContext.class, new Badges()),
			new KindProvider<>(Section.class, ReactBootstrapContext.class, new Sections()),
			new KindProvider<>(Table.class, ReactBootstrapContext.class, new Tables()));
	}
	// end::kinds[]

	private static final ContentFactory CONTENT = ContentFactory.eINSTANCE;

	private static final class Badges implements Badge<ReactBootstrapContext> {

		@Override
		public Widget<JsxNode, ReactBootstrapContext> badge(
				Supplier<String> label,
				Variant variant) {
			return context -> {
				var badge = CONTENT.createBadge();
				badge.setBg(ReactBootstrapContext.variant(variant));
				badge.setContent(String.valueOf(label.get()));
				return context.addJsxInline(badge);
			};
		}

	}

	// tag::section[]
	private static final class Sections implements Section<ReactBootstrapContext> {

		@Override
		public Widget<JsxNode, ReactBootstrapContext> section(
				Widget<?, ? super ReactBootstrapContext> title,
				List<? extends Widget<?, ? super ReactBootstrapContext>> body) {
			return context -> {
				var card = context.addJsx(CONTENT.createCard()); // <1>
				card.getClasses().add("mb-3");
				var header = CONTENT.createCardHeader();
				header.setAs("h" + Math.min(context.getLevel(), 6)); // <2>
				header.getClasses().add("h5");
				card.setHeader(header);
				var cardBody = CONTENT.createCardBody();
				card.getBodies().add(cardBody);
				title.render(context.into(header, Mode.INLINE)); // <3>
				ReactBootstrapContext content = context.nested(cardBody);
				for (Widget<?, ? super ReactBootstrapContext> widget: body) {
					widget.render(content);
				}
				return card;
			};
		}

	}
	// end::section[]

	private static final class Tables implements Table<ReactBootstrapContext> {

		@Override
		public <T> Widget<JsxNode, ReactBootstrapContext> table(
				List<Column<T, ReactBootstrapContext>> columns,
				Rows<T> rows) {
			return context -> {
				var table = context.addJsx(CONTENT.createTable());
				table.setHead(HtmlKinds.head(columns, context));
				table.getBodies().add(HtmlKinds.body(columns, rows, context));
				return table;
			};
		}

	}

}
