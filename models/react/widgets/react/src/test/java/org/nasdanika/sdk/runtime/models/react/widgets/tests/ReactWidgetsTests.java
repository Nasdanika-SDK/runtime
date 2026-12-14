package org.nasdanika.sdk.runtime.models.react.widgets.tests;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.react.ComponentDeclaration;
import org.nasdanika.sdk.runtime.models.react.JsxFragment;
import org.nasdanika.sdk.runtime.models.react.ReactFactory;
import org.nasdanika.sdk.runtime.models.react.TsxModule;
import org.nasdanika.sdk.runtime.models.react.generator.ReactGenerator;
import org.nasdanika.sdk.runtime.models.react.widgets.ReactContext;
import org.nasdanika.sdk.runtime.widget.Badge;
import org.nasdanika.sdk.runtime.widget.ItemList;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.Link;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Text;
import org.nasdanika.sdk.runtime.widget.Variant;
import org.nasdanika.sdk.runtime.widget.Widget;

/**
 * Views built into the JSX of React components. The Zephyr Book of the TypeScript and React models
 * includes its listings from here.
 */
class ReactWidgetsTests {

	static final ReactFactory REACT = ReactFactory.eINSTANCE;

	record Account(String name, String balance, String status, Variant variant) {

	}

	static final List<Account> ACCOUNTS = List.of(
			new Account("Checking", "1,200.00", "open", Variant.SUCCESS),
			new Account("Savings", "15,000.00", "open", Variant.SUCCESS),
			new Account("Card", "-320.00", "overdue", Variant.DANGER));

	static <C> Widget<?, C> accounts(Kinds<C> kinds, List<Account> accounts) {
		Text<C> text = kinds.require(Text.class);
		Badge<C> badge = kinds.require(Badge.class);
		Section<C> section = kinds.require(Section.class);
		Table<C> table = kinds.require(Table.class);

		return section.section(text.text("Accounts"), List.of(table.table(
				List.of(
						new Table.Column<Account, C>(
								text.text("Account"),
								account -> text.text(account.name()),
								3),
						new Table.Column<Account, C>(
								text.text("Balance"),
								account -> text.text(account.balance()),
								2),
						new Table.Column<Account, C>(
								text.text("Status"),
								account -> badge.badge(account.status(), account.variant()),
								2)),
				Table.Rows.of(accounts))));
	}

	/**
	 * A module with an exported component that renders a fragment, for a view to fill.
	 */
	// tag::component[]
	static JsxFragment component(TsxModule module, String name) {
		ComponentDeclaration component = REACT.createComponentDeclaration();
		component.setName(name);
		component.setExported(true);
		JsxFragment fragment = REACT.createJsxFragment();
		component.setRender(fragment); // <1>
		module.getDeclarations().add(component);
		return fragment;
	}
	// end::component[]

	@Test
	void aViewIsTheJsxOfAComponent() {
		// tag::accounts[]
		TsxModule module = REACT.createTsxModule();
		module.setPath("accounts");
		JsxFragment fragment = component(module, "Accounts");

		Kinds<ReactContext> kinds = Kinds.of(ReactContext.class); // <1>
		accounts(kinds, ACCOUNTS).render(new ReactContext(fragment)); // <2>
		String tsx = new ReactGenerator().generate(module); // <3>
		// end::accounts[]

		Expected.assertMatches("accounts.tsx", tsx);
	}

	@Test
	void textStaysTextAndHtmlIsInnerHtml() {
		Kinds<ReactContext> kinds = Kinds.of(ReactContext.class);
		Text<ReactContext> text = kinds.require(Text.class);
		Link<ReactContext> link = kinds.require(Link.class);
		ItemList<ReactContext> list = kinds.require(ItemList.class);

		// tag::values[]
		Widget<?, ReactContext> view = list.list(false, List.of(
				text.text("{balance} < 0 & <b>overdue</b>"), // <1>
				text.text(() -> "<b>bold</b>", Text.HTML), // <2>
				link.link(text.text("Statements"), "statements.html"),
				link.link(text.text("Pay"), "javascript:pay()"))); // <3>
		// end::values[]

		TsxModule module = REACT.createTsxModule();
		module.setPath("values");
		view.render(new ReactContext(component(module, "Values")));
		Expected.assertMatches("values.tsx", new ReactGenerator().generate(module));
	}

}
