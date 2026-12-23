package org.nasdanika.sdk.runtime.tests.accounting;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.explorer.Explorer;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.tui.Screenshots;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.markdown.GfmContext;

import dev.tamboui.buffer.Buffer;
import dev.tamboui.terminal.Frame;
import dev.tamboui.tui.event.KeyCode;
import dev.tamboui.tui.event.KeyEvent;

/**
 * Nasdanika Explorer over the demo ledger, driven by keys and read from a buffer. The screenshots
 * are written to {@code target/screenshots}, with the screen as text beside each, and the views of
 * the ledger and of checking as Markdown to {@code target/report}.
 */
class LedgerExplorerTests {

	static final Path SCREENSHOTS = Path.of("target", "screenshots");

	static Ledger ledger;
	Explorer<Object> explorer;

	@BeforeAll
	static void generate() {
		ledger = DemoLedger.generate();
	}

	Explorer<Object> explorer() {
		if (explorer == null) {
			explorer = LedgerExplorerMain.explorer(ledger);
		}
		return explorer;
	}

	/** Selects a path, takes a screenshot of it, and returns the screen as text. */
	String screenshot(String path, String name, int columns, int rows) throws IOException {
		assertThat(explorer().select(path)).as(path).isTrue();
		Buffer buffer = Screenshots.buffer(columns, rows);
		explorer().render(Frame.forTesting(buffer));
		Files.createDirectories(SCREENSHOTS);
		Screenshots.write(buffer, "Nasdanika Explorer: " + ledger.getName(), SCREENSHOTS.resolve(name + ".svg"));
		String text = Screenshots.text(buffer);
		Files.writeString(SCREENSHOTS.resolve(name + ".txt"), text);
		return text;
	}

	@Test
	void theLedgerShowsNetWorthCashFlowAndPrices() throws IOException {
		String screen = screenshot(".", "ledger", 140, 50);
		assertThat(screen).contains("- Household").contains("+ Assets").contains("+ Expenses").contains("+ Commodities");
		assertThat(screen).contains("Net worth: $").contains("Cash flow, the last 12 months").contains("2026-12 to date");
		assertThat(explorer().getStatus()).doesNotStartWith("Error");
	}

	@Test
	void checkingHasBalancesMonthsAndAForecast() throws IOException {
		String screen = screenshot("Assets/My Bank/Checking", "checking", 140, 60);
		assertThat(screen).contains("Owner: Me").contains("Balance on 2026-12-23").contains("Projected on 2027-03-");
		assertThat(screen).contains("By month").contains("2027-01 forecast");
	}

	@Test
	void aStatementThatDoesNotReconcileSaysByHowMuch() throws IOException {
		String screen = screenshot("Assets/My Bank/Checking/2026/November", "statement", 140, 50);
		assertThat(screen).contains("Statement CHK-2026-11").contains("Does not reconcile").contains("-$12.00");
		String reconciled = screenshot("Assets/My Bank/Checking/2026/October", "statement-reconciled", 140, 20);
		assertThat(reconciled).contains("Reconciles");
	}

	@Test
	void aDepositShowsItsFormulaAndTheLegsOfThePaycheck() throws IOException {
		String screen = screenshot("Assets/My Bank/Checking/2026/June/2026-06-05 Direct deposit", "deposit", 140, 36);
		assertThat(screen).contains("Formula, groovy: 0.85 * -others.findAll");
		assertThat(screen).contains("Income / My Employer").contains("Expenses / Taxes").contains("Balanced");
	}

	@Test
	void groceriesShowTheSeasons() throws IOException {
		String screen = screenshot("Expenses/Groceries", "groceries", 140, 70);
		assertThat(screen).contains("By month").contains("2025-07").contains("\u2588");
	}

	@Test
	void theBrokerageHoldsThreeCommodities() throws IOException {
		String screen = screenshot("Investments/My Brokerage", "brokerage", 140, 40);
		assertThat(screen).contains("USD").contains("VOO").contains("COST");
		String trade = screenshot("Investments/My Brokerage/2026/October/2026-10-14 Buy VOO [VOO]", "trade", 140, 30);
		assertThat(trade).contains("Equity / Trading").contains("Balanced");
	}

	@Test
	void theForecastIsScheduledAndRelative() throws IOException {
		String screen = screenshot("Assets/My Bank/Checking/Forecast", "forecast", 140, 40);
		assertThat(screen).contains("Scheduled").contains("Estimated").contains("2027-03-15");
		String entry = screenshot("Assets/My Bank/Checking/Forecast/2027-02-15 Credit card payment", "forecast-entry", 140, 24);
		assertThat(entry).contains("written as P1M22D").contains("A single leg");
	}

	@Test
	void theKeysOpenAccounts() throws IOException {
		explorer().select(".");
		explorer().handle(KeyEvent.ofKey(KeyCode.DOWN)); // Income
		explorer().handle(KeyEvent.ofKey(KeyCode.RIGHT));
		explorer().handle(KeyEvent.ofKey(KeyCode.RIGHT)); // My Employer
		assertThat(explorer().getSelected().path()).isEqualTo("Income/My Employer");
	}

	@Test
	void theViewsAreAReportInMarkdown() throws IOException {
		LedgerViews<GfmContext> views = new LedgerViews<>(Kinds.of(GfmContext.class), DemoLedger.AS_OF);
		LedgerVolume volume = new LedgerVolume(ledger);
		Path report = Path.of("target", "report");
		Files.createDirectories(report);
		for (String[] page: new String[][] { { ".", "ledger.md" }, { "Assets/My Bank/Checking", "checking.md" }, { "Assets/My Bank/Checking/2026/November", "november.md" } }) {
			StringBuilder out = new StringBuilder();
			views.view(volume.content(page[0])).render(new GfmContext(out));
			Files.writeString(report.resolve(page[1]), out);
			assertThat(out).contains("| ");
		}
		assertThat(Files.readString(report.resolve("november.md"))).contains("Does not reconcile");
	}

}
