package org.nasdanika.sdk.runtime.models.html.bootstrap.widgets.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.html.Div;
import org.nasdanika.sdk.runtime.models.html.HtmlFactory;
import org.nasdanika.sdk.runtime.models.html.bootstrap.BootstrapDocument;
import org.nasdanika.sdk.runtime.models.html.bootstrap.BootstrapFactory;
import org.nasdanika.sdk.runtime.models.html.bootstrap.Theme;
import org.nasdanika.sdk.runtime.models.html.bootstrap.generator.BootstrapStructure;
import org.nasdanika.sdk.runtime.models.html.bootstrap.widgets.BootstrapContext;
import org.nasdanika.sdk.runtime.models.html.generator.Generator;
import org.nasdanika.sdk.runtime.models.html.widgets.HtmlContext;
import org.nasdanika.sdk.runtime.widget.Badge;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.Link;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Text;
import org.nasdanika.sdk.runtime.widget.Variant;
import org.nasdanika.sdk.runtime.widget.Widget;

/**
 * Views built into the Bootstrap model. The Zephyr Book of the HTML and Bootstrap models includes
 * its listings from here.
 */
class BootstrapWidgetsTests {

	static final HtmlFactory HTML = HtmlFactory.eINSTANCE;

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

	@Test
	void htmlKindsServeBootstrapAndBootstrapDoesBetter() {
		// tag::kinds[]
		Kinds<HtmlContext> html = Kinds.of(HtmlContext.class);
		Kinds<BootstrapContext> bootstrap = Kinds.of(BootstrapContext.class);

		assertThat(bootstrap.require(Link.class).getClass())
				.isSameAs(html.require(Link.class).getClass()); // <1>
		assertThat(bootstrap.require(Badge.class).getClass())
				.isNotSameAs(html.require(Badge.class).getClass()); // <2>
		// end::kinds[]
	}

	@Test
	void theSameViewIsACard() {
		// tag::accounts[]
		Div page = HTML.createDiv();
		Kinds<BootstrapContext> kinds = Kinds.of(BootstrapContext.class); // <1>
		accounts(kinds, ACCOUNTS).render(new BootstrapContext(page));
		String html = new Generator(new BootstrapStructure()).generate(page); // <2>
		// end::accounts[]
		Expected.assertMatches("accounts.html", html);
	}

	@Test
	void aPageWithATheme() {
		// tag::page[]
		BootstrapDocument document = BootstrapFactory.eINSTANCE.createBootstrapDocument();
		document.setTheme(Theme.ZEPHYR); // <1>
		document.setLang("en");
		document.setHead(HTML.createHead());
		document.getHead().setTitle("Accounts");
		document.setBody(HTML.createBody());
		document.getBody().getClasses().add("container");

		Kinds<BootstrapContext> kinds = Kinds.of(BootstrapContext.class);
		accounts(kinds, ACCOUNTS).render(new BootstrapContext(document.getBody())); // <2>
		String html = new Generator(new BootstrapStructure()).generate(document);
		// end::page[]
		Expected.assertMatches("page.html", html);
	}


}
