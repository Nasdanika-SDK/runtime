package org.nasdanika.sdk.runtime.models.html.widgets.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.html.Div;
import org.nasdanika.sdk.runtime.models.html.Element;
import org.nasdanika.sdk.runtime.models.html.HtmlFactory;
import org.nasdanika.sdk.runtime.models.html.generator.Generator;
import org.nasdanika.sdk.runtime.models.html.widgets.HtmlContext;
import org.nasdanika.sdk.runtime.models.html.widgets.HtmlContext.Mode;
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
 * Views built into the HTML model and written as HTML. The Zephyr Book of the HTML and Bootstrap
 * models includes its listings from here.
 */
class HtmlWidgetsTests {

	static final HtmlFactory HTML = HtmlFactory.eINSTANCE;

	record Account(String name, String balance, String status, Variant variant) {

	}

	static final List<Account> ACCOUNTS = List.of(
			new Account("Checking", "1,200.00", "open", Variant.SUCCESS),
			new Account("Savings", "15,000.00", "open", Variant.SUCCESS),
			new Account("Card", "-320.00", "overdue", Variant.DANGER));

	/**
	 * The view of the Widgets book's TamboUI chapter, unchanged: it names no format.
	 */
	// tag::view[]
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
	// end::view[]

	@Test
	void aViewIsBuiltIntoTheModelAndWrittenAsHtml() {
		// tag::accounts[]
		Div page = HTML.createDiv(); // <1>
		Kinds<HtmlContext> kinds = Kinds.of(HtmlContext.class);
		accounts(kinds, ACCOUNTS).render(new HtmlContext(page)); // <2>
		String html = new Generator().generate(page); // <3>
		// end::accounts[]

		Expected.assertMatches("accounts.html", html);
	}

	@Test
	void sectionsNestAndTextInABlockIsAParagraph() {
		Kinds<HtmlContext> kinds = Kinds.of(HtmlContext.class);
		Text<HtmlContext> text = kinds.require(Text.class);
		Section<HtmlContext> section = kinds.require(Section.class);
		ItemList<HtmlContext> list = kinds.require(ItemList.class);

		// tag::nested[]
		Widget<?, HtmlContext> view = section.section(text.text("Ledger"), List.of(
				text.text("Two accounts and a card."), // <1>
				section.section(text.text("Accounts"), List.of( // <2>
						list.list(true, List.of(text.text("Checking"), text.text("Savings")))))));
		// end::nested[]

		Div page = HTML.createDiv();
		view.render(new HtmlContext(page));
		Expected.assertMatches("nested.html", new Generator().generate(page));
	}

	@Test
	void aPlainStringIsNeverMarkup() {
		Div page = HTML.createDiv();
		List<String> diagnostics = new ArrayList<>();
		HtmlContext context = new HtmlContext(page, 1, Mode.INLINE, (s, message) -> diagnostics.add(message));
		Text<HtmlContext> text = Kinds.of(HtmlContext.class).require(Text.class);

		// tag::plain[]
		text.text("<script>alert('x')</script> & <b>bold</b>").render(context); // <1>
		text.text(() -> " <b>bold</b>", Text.HTML).render(context); // <2>
		text.text(() -> " **strong**", Text.MARKDOWN).render(context); // <3>

		assertThat(new Generator().generate(page)).isEqualTo(
				"<div>&lt;script&gt;alert('x')&lt;/script&gt; &amp; &lt;b&gt;bold&lt;/b&gt;"
				+ " <b>bold</b> **strong**</div>");
		assertThat(diagnostics).containsExactly(
				"No conversion from markdown to HTML, rendered as plain text");
		// end::plain[]
	}

	@Test
	void aLinkLeadsOnlyWhereItIsSafeToGo() {
		Div page = HTML.createDiv();
		List<String> diagnostics = new ArrayList<>();
		HtmlContext context = new HtmlContext(page, 1, Mode.INLINE, (s, message) -> diagnostics.add(message));
		Kinds<HtmlContext> kinds = Kinds.of(HtmlContext.class);
		Text<HtmlContext> text = kinds.require(Text.class);
		Link<HtmlContext> link = kinds.require(Link.class);

		// tag::safe-links[]
		link.link(text.text("Statements"), "statements/2026.html#december").render(context);
		link.link(text.text("Bank"), "https://bank.example").render(context);
		link.link(text.text("Pay"), " JavaScript:pay()").render(context); // <1>

		assertThat(new Generator().generate(page)).isEqualTo(
				"<div><a href=\"statements/2026.html#december\">Statements</a>"
				+ "<a href=\"https://bank.example\">Bank</a><span>Pay</span></div>");
		assertThat(diagnostics).containsExactly(
				"A link to a target that is not safe, rendered as its label");
		// end::safe-links[]

		assertThat(context.isSafe("mailto:help@bank.example")).isTrue();
		assertThat(context.isSafe("data:text/html,<script>")).isFalse();
		assertThat(context.isSafe("java\tscript:pay()")).isFalse();
		assertThat(context.isSafe("search?q=a:b")).isTrue();
	}

	@Test
	void aWidgetGivesBackWhatItBuilt() {
		Div page = HTML.createDiv();
		Widget<?, HtmlContext> view = accounts(Kinds.of(HtmlContext.class), ACCOUNTS.subList(0, 1));

		// tag::refine[]
		Element section = (Element) view.render(new HtmlContext(page)); // <1>
		section.setId("accounts");
		section.getClasses().add("summary"); // <2>
		// end::refine[]

		assertThat(new Generator().generate(page)).startsWith("""
				<div>
				  <section id="accounts" class="summary">
				    <h1>Accounts</h1>""");
	}

}
