package org.nasdanika.sdk.runtime.models.react.bootstrap.widgets.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.html.widgets.HtmlContext;
import org.nasdanika.sdk.runtime.models.react.ComponentDeclaration;
import org.nasdanika.sdk.runtime.models.react.JsxFragment;
import org.nasdanika.sdk.runtime.models.react.ReactFactory;
import org.nasdanika.sdk.runtime.models.react.TsxModule;
import org.nasdanika.sdk.runtime.models.react.bootstrap.widgets.ReactBootstrapContext;
import org.nasdanika.sdk.runtime.models.react.generator.ReactGenerator;
import org.nasdanika.sdk.runtime.widget.Badge;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.Link;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Text;
import org.nasdanika.sdk.runtime.widget.Variant;
import org.nasdanika.sdk.runtime.widget.Widget;

/**
 * Views built into the JSX of components that use React Bootstrap. The Zephyr Book of the
 * TypeScript and React models includes its listings from here.
 */
class ReactBootstrapWidgetsTests {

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

	static JsxFragment component(TsxModule module, String name) {
		ComponentDeclaration component = REACT.createComponentDeclaration();
		component.setName(name);
		component.setExported(true);
		JsxFragment fragment = REACT.createJsxFragment();
		component.setRender(fragment);
		module.getDeclarations().add(component);
		return fragment;
	}

	@Test
	void htmlKindsServeReactBootstrapAndReactBootstrapDoesBetter() {
		Kinds<HtmlContext> html = Kinds.of(HtmlContext.class);
		Kinds<ReactBootstrapContext> reactBootstrap = Kinds.of(ReactBootstrapContext.class);

		assertThat(reactBootstrap.require(Link.class).getClass())
				.isSameAs(html.require(Link.class).getClass());
		assertThat(reactBootstrap.require(Badge.class).getClass())
				.isNotSameAs(html.require(Badge.class).getClass());
	}

	@Test
	void theSameViewIsACardOfReactBootstrap() {
		// tag::accounts[]
		TsxModule module = REACT.createTsxModule();
		module.setPath("accounts");
		JsxFragment fragment = component(module, "Accounts");

		Kinds<ReactBootstrapContext> kinds = Kinds.of(ReactBootstrapContext.class);
		accounts(kinds, ACCOUNTS).render(new ReactBootstrapContext(fragment));
		String tsx = new ReactGenerator().generate(module);
		// end::accounts[]

		Expected.assertMatches("accounts.tsx", tsx);
	}

}
