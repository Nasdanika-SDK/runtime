package org.nasdanika.sdk.runtime.tui;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.widget.Badge;
import org.nasdanika.sdk.runtime.widget.ItemList;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.Link;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Text;
import org.nasdanika.sdk.runtime.widget.Variant;
import org.nasdanika.sdk.runtime.widget.Widget;
import org.nasdanika.sdk.runtime.widget.terminal.TerminalContext;
import org.nasdanika.sdk.runtime.widget.terminal.TextStyle;

import dev.tamboui.buffer.Buffer;
import dev.tamboui.style.Color;
import dev.tamboui.style.Modifier;

/**
 * TamboUI as a provider of the terminal context. The widget module's Zephyr Book, Widgets,
 * includes its listings from here, and its figures are copies of the screenshots these tests take.
 */
class TamboUITests {

	/** Where the tests write their screenshots. */
	static final Path SCREENSHOTS = Path.of("target", "screenshots");

	/** Where the tests write the screenshots as figures of a book. */
	static final Path FIGURES = Path.of("target", "figures");

	/** The figures of the widget module's Zephyr Book: copies of the figures written here. */
	static final Path BOOK = Path.of("..", "widget", "src", "docs", "asciidoc", "images");

	/**
	 * Writes a screenshot and its figure, and checks the book's copy of the figure, where there is
	 * one.
	 */
	// tag::figure-helper[]
	static void figure(Buffer buffer, String title, String name) throws IOException {
		Path screenshot = Screenshots.write(buffer, title, SCREENSHOTS.resolve(name)); // <1>
		Files.createDirectories(FIGURES);
		Path figure = Files.writeString(
				FIGURES.resolve(name),
				Files.readString(screenshot).replace( // <2>
						"font-family: Fira Code, monospace",
						"font-family: \"M+ 1mn\", \"Fira Code\", monospace"));
		Path copy = BOOK.resolve(name);
		if (Files.exists(copy)) {
			assertThat(Files.readString(copy).replace("\r\n", "\n")) // <3>
					.as("The figure %s is out of date: copy %s over it", copy, figure)
					.isEqualTo(Files.readString(figure));
		}
	}
	// end::figure-helper[]

	@Test
	void neutralKindsServeTamboUIAndASpecificOneWins() {
		// tag::kinds[]
		Kinds<TamboUIContext> tamboui = Kinds.of(TamboUIContext.class);
		Kinds<TerminalContext> terminal = Kinds.of(TerminalContext.class);

		Text<TamboUIContext> text = tamboui.require(Text.class);
		Text<TerminalContext> neutralText = terminal.require(Text.class);
		assertThat((Object) text).isSameAs(neutralText); // <1>

		Section<TamboUIContext> section = tamboui.require(Section.class);
		Section<TerminalContext> neutralSection = terminal.require(Section.class);
		assertThat((Object) section).isNotSameAs(neutralSection); // <2>
		// end::kinds[]
	}

	@Test
	void aSectionIsABlockWithItsTitleOnTheBorder() throws IOException {
		// tag::block[]
		Kinds<TamboUIContext> kinds = Kinds.of(TamboUIContext.class);
		Text<TamboUIContext> text = kinds.require(Text.class);
		Section<TamboUIContext> section = kinds.require(Section.class);
		ItemList<TamboUIContext> list = kinds.require(ItemList.class);

		Widget<?, TamboUIContext> accounts = section.section(
				text.text("Accounts"),
				List.of(list.list(false, List.of(text.text("Checking"), text.text("Savings")))));
		Buffer buffer = Screenshots.draw(30, 6, accounts::render);

		assertThat(Screenshots.text(buffer).stripTrailing()).isEqualTo("""
				┌─Accounts───────────────────┐
				│ - Checking                 │
				│ - Savings                  │
				└────────────────────────────┘""");
		// end::block[]
		figure(buffer, "Accounts", "tamboui-section.svg");
	}

	record Account(String name, String balance, String status, Variant variant) {

	}

	static final List<Account> ACCOUNTS = List.of(
			new Account("Checking", "1,200.00", "open", Variant.SUCCESS),
			new Account("Savings", "15,000.00", "open", Variant.SUCCESS),
			new Account("Card", "-320.00", "overdue", Variant.DANGER));

	/**
	 * A view with a table and badges. It names no format, and in a TamboUI context its section is
	 * a box and its badges have colors.
	 */
	// tag::screen[]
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
								account -> badge.badge(account.status(), account.variant()), // <1>
								2)),
				Table.Rows.of(accounts))));
	}
	// end::screen[]

	@Test
	void aScreenOfAccounts() throws IOException {
		// tag::figure[]
		Widget<?, TamboUIContext> view = accounts(Kinds.of(TamboUIContext.class), ACCOUNTS); // <1>
		Buffer buffer = Screenshots.draw(48, 7, view::render); // <2>
		figure(buffer, "Accounts", "tamboui-accounts.svg"); // <3>
		// end::figure[]

		assertThat(Screenshots.text(buffer)).contains("Accounts").contains("Card").contains("overdue");
	}

	@Test
	void logicalStylesBecomeTheTerminalsOwn() {
		// tag::styles[]
		Buffer buffer = Screenshots.buffer(20, 1);
		TamboUIContext context = new TamboUIContext(buffer);

		TextStyle danger = TextStyle.PLAIN.withVariant(Variant.DANGER).withBold();
		context.put(0, 0, "overdue", danger); // <1>

		assertThat(buffer.get(0, 0).symbol()).isEqualTo("o");
		assertThat(buffer.get(0, 0).style().fg()).contains(Color.RED);
		assertThat(buffer.get(0, 0).style().effectiveModifiers()).contains(Modifier.BOLD);
		// end::styles[]
	}

	@Test
	void aLinkIsAHyperlinkAndAnUnsafeTargetIsNot() {
		// tag::link[]
		Kinds<TamboUIContext> kinds = Kinds.of(TamboUIContext.class);
		Text<TamboUIContext> text = kinds.require(Text.class);
		Link<TamboUIContext> link = kinds.require(Link.class);

		Buffer buffer = Screenshots.buffer(20, 2);
		TamboUIContext context = new TamboUIContext(buffer);
		link.link(text.text("Statements"), "https://example.org/statements")
				.render(context.area(0, 0, 20, 1));
		link.link(text.text("Evil"), "https://example.org/\u001b]8;;x") // <1>
				.render(context.area(0, 1, 20, 1));

		assertThat(buffer.get(0, 0).style().hyperlink()).isPresent();
		assertThat(buffer.get(0, 0).style().effectiveModifiers()).contains(Modifier.UNDERLINED);
		assertThat(buffer.get(0, 1).style().hyperlink()).isEmpty();
		// end::link[]
	}

	@Test
	void textIsClippedToTheArea() {
		Buffer buffer = Screenshots.buffer(10, 2);
		TamboUIContext area = new TamboUIContext(buffer).area(2, 0, 5, 1);

		area.put(-2, 0, "0123456789", TextStyle.PLAIN);
		area.put(0, 1, "below", TextStyle.PLAIN);

		assertThat(Screenshots.text(buffer).stripTrailing()).isEqualTo("  23456");
	}

	@Test
	void aScreenshotIsSvgThatLoadsNothing() {
		// tag::screenshot[]
		TextStyle bold = TextStyle.PLAIN.withBold();
		Buffer buffer = Screenshots.draw(30, 3, screen -> screen.put(1, 1, "Balance  1,200.00", bold));

		String svg = Screenshots.svg(buffer, "Accounts"); // <1>
		String selfContained = Screenshots.selfContained(svg); // <2>

		assertThat(svg).startsWith("<svg").contains("Accounts").contains("@font-face");
		assertThat(selfContained).startsWith("<svg").doesNotContain("@font-face");
		assertThat(selfContained).doesNotContain("https://cdnjs");
		assertThat(Screenshots.svg(buffer, "Accounts")).isEqualTo(svg); // <3>
		// end::screenshot[]
	}

	/** A font may draw a border wider than a letter, as the code font of the books' PDFs does. */
	@Test
	void aBorderDoesNotPushAwayWhatComesAfterIt() {
		Buffer buffer = Screenshots.draw(15, 1, screen -> screen.put(0, 0, "\u2502 a<b \u251c\u2500\u2500\u2524 \u672c c", TextStyle.PLAIN));

		String svg = Screenshots.svg(buffer, "Grid");

		assertThat(Pattern.compile("<text[^>]* x=\"([\\d.]+)\"[^>]* textLength=\"([\\d.]+)\"[^>]*>([^<]*)</text>")
				.matcher(svg).results()
				.map(text -> Math.round(Double.parseDouble(text.group(1)) / 12.2)
						+ " " + Math.round(Double.parseDouble(text.group(2)) / 12.2)
						+ " " + text.group(3).replace("&#160;", "_")))
				.containsExactly("0 1 \u2502", "1 5 _a&lt;b_", "6 1 \u251c", "7 2 \u2500\u2500", "9 1 \u2524", "10 1 _", "11 2 \u672c", "13 2 _c");
	}

}
