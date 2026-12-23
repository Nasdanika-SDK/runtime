package org.nasdanika.sdk.runtime.tests.accounting;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion;
import org.nasdanika.sdk.runtime.models.core.accounting.Entry;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.Statement;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;

/**
 * The demo ledger: that it is a ledger, and that the model computes what an owner checks.
 */
class DemoLedgerTests {

	static Ledger ledger;
	static LedgerVolume volume;

	@BeforeAll
	static void generate() {
		long start = System.currentTimeMillis();
		ledger = DemoLedger.generate();
		volume = new LedgerVolume(ledger);
		System.out.println("Generated the demo ledger in " + (System.currentTimeMillis() - start) + " ms");
	}

	static Account account(String path) {
		return (Account) volume.content(path);
	}

	static List<Transaction> transactions() {
		List<Transaction> ret = new ArrayList<>();
		for (Account account: DemoLedger.accounts(ledger)) {
			ret.addAll(AccountingSupport.booked(account));
		}
		return ret;
	}

	@Test
	void everyMovementBalancesInEachCommodityOrHasOneLeg() {
		int balanced = 0;
		int single = 0;
		for (Transaction transaction: transactions()) {
			if (transaction.getLegs().size() == 1) {
				++single;
			} else {
				assertThat(AccountingSupport.held(AccountingSupport.imbalance(transaction))).as("%s %s", transaction.getEffectiveDate(), transaction.getName()).isEmpty();
				++balanced;
			}
		}
		System.out.println(balanced + " legs of balanced movements, " + single + " single legs");
		assertThat(balanced).isGreaterThan(2000);
		assertThat(single).isGreaterThan(36); // Massage credits granted and used, and the forecast
	}

	@Test
	void aTradeBalancesThroughTheTradingAccountWhoseValueIsTheUnrealizedGain() {
		Account trading = account("Equity/Trading");
		Commodity usd = ledger.getCurrency();
		Account brokerage = account("Investments/My Brokerage");
		BigDecimal paid = trading.balance(usd, DemoLedger.AS_OF);
		assertThat(paid).isGreaterThan(new BigDecimal("80000"));
		BigDecimal unrealized = AccountingSupport.value(trading, usd, DemoLedger.AS_OF).negate();
		BigDecimal bought = BigDecimal.ZERO;
		for (Commodity security: brokerage.getCommodities().subList(1, 3)) {
			bought = bought.add(security.convert(trading.balance(security, DemoLedger.AS_OF).negate(), usd, DemoLedger.AS_OF));
		}
		assertThat(unrealized).isEqualByComparingTo(bought.subtract(paid));
	}

	@Test
	void aPaycheckIsSplitByItsEvaluators() {
		Transaction gross = (Transaction) volume.content("Income/My Employer/2026/Q2/June/2026-06-05 Gross pay");
		assertThat(gross.getLegs()).hasSize(9);

		Map<String, BigDecimal> legs = new HashMap<>();
		for (Transaction leg: gross.getLegs()) {
			legs.put(leg.getAccount().getName() + ": " + leg.getName(), leg.getEffectiveAmount());
		}
		BigDecimal pay = gross.getEffectiveAmount().negate();
		assertThat(legs.get("Retirement (401K): 401(k) contribution")).isEqualByComparingTo(money(pay.multiply(new BigDecimal("0.06"))));
		assertThat(legs.get("Retirement (401K): Employer match")).isEqualByComparingTo(money(pay.multiply(new BigDecimal("0.04"))));
		assertThat(legs.get("My Employer: Employer match")).isEqualByComparingTo(legs.get("Retirement (401K): Employer match").negate());

		BigDecimal net = pay
				.subtract(legs.get("Taxes: Withholding"))
				.subtract(legs.get("Retirement (401K): 401(k) contribution"))
				.subtract(legs.get("Insurance: Health insurance"))
				.subtract(legs.get("HSA: HSA contribution"));
		assertThat(legs.get("Checking: Direct deposit")).isEqualByComparingTo(money(net.multiply(new BigDecimal("0.85"))));
		assertThat(legs.get("Checking: Direct deposit").add(legs.get("Savings: Direct deposit"))).isEqualByComparingTo(net);
		assertThat(AccountingSupport.held(AccountingSupport.imbalance(gross))).isEmpty();
	}

	@Test
	void anEvaluatorThatReadsItselfIsAnErrorThatNamesTheEntries() {
		Transaction checking = (Transaction) volume.content("Assets/My Bank/Checking/2026/June/2026-06-05 Direct deposit");
		ScriptEvaluator evaluator = (ScriptEvaluator) checking.getAmountEvaluator();
		String script = evaluator.getScript();
		try {
			evaluator.setScript("0.85 * -others*.effectiveAmount.sum()"); // The savings leg reads this one, and now this one reads it
			assertThatThrownBy(checking::getEffectiveAmount)
					.rootCause()
					.hasMessageContaining("Circular evaluation")
					.hasMessageContaining("Checking: 2026-06-05 Direct deposit -> Savings: 2026-06-05 Direct deposit -> Checking: 2026-06-05 Direct deposit");
		} finally {
			evaluator.setScript(script);
		}
		assertThat(checking.getEffectiveAmount()).isPositive();
	}

	@Test
	void statementsReconcileExceptTheOneWithTheFeeNobodyRecorded() {
		List<String> off = new ArrayList<>();
		int statements = 0;
		for (Account account: DemoLedger.accounts(ledger)) {
			for (Entry entry: account.getAllEntries()) {
				if (entry instanceof Statement statement) {
					++statements;
					if (statement.getDiscrepancy().signum() != 0) {
						off.add(account.getName() + " " + statement.getNumber() + ": " + statement.getDiscrepancy());
					}
				}
			}
		}
		assertThat(statements).isEqualTo(5 * 35 + 11); // Five monthly accounts, and quarterly retirement
		assertThat(off).containsExactly("Checking CHK-2026-11: " + DemoLedger.UNRECORDED_FEE.negate());
	}

	@Test
	void aStatementStatesTheClosingBalanceAndContainsTheOpeningOne() {
		Statement november = (Statement) volume.content("Assets/My Bank/Checking/2026/November");
		assertThat(november.getEffectiveDate()).isEqualTo(LocalDate.of(2026, 11, 30));
		assertThat(november.getOpening().getEffectiveDate()).isEqualTo(LocalDate.of(2026, 10, 31)); // The balance at the end of the day before
		assertThat(november.getStart()).isEqualTo(LocalDate.of(2026, 11, 1));
		assertThat(november.getOpening().getEffectiveBalance()).isEqualByComparingTo(((Statement) volume.content("Assets/My Bank/Checking/2026/October")).getEffectiveBalance());

		CompositeAssertion year = (CompositeAssertion) november.getContainer();
		assertThat(year.getName()).isEqualTo("2026");
		assertThat(year.getEffectiveBalance()).isNull(); // A year states nothing, so it neither reconciles nor fails to
		assertThat(year.getDiscrepancy()).isNull();
		assertThat(year.getStart()).isEqualTo(LocalDate.of(2026, 1, 1));
	}

	@Test
	void theForecastIsDatedRelativeToItsStart() {
		CompositeAssertion forecast = (CompositeAssertion) volume.content("Assets/My Bank/Checking/Forecast");
		assertThat(forecast.getStart()).isEqualTo(DemoLedger.AS_OF.plusDays(1));
		assertThat(forecast.getEffectiveDate()).isEqualTo(DemoLedger.FORECAST_END);
		Transaction february = (Transaction) volume.content("Assets/My Bank/Checking/Forecast/2027-02-15 Credit card payment");
		assertThat(february.getDate()).isNull(); // No date: an occupancy relative to the start of the forecast
		assertThat(february.getOccupancies().getFirst().getExtents().getFirst().getStart().getValue()).isEqualTo("P1M22D");
		assertThat(february.getEffectiveDate()).isEqualTo(LocalDate.of(2027, 2, 15));
		assertThat(february.getStage().getName()).isEqualTo("Estimated");
		Transaction rent = (Transaction) volume.content("Assets/My Bank/Checking/Forecast/2027-02-01 Rent");
		assertThat(rent.getStage().getName()).isEqualTo("Scheduled");

		Account checking = account("Assets/My Bank/Checking");
		assertThat(checking.balance(null, DemoLedger.FORECAST_END)).isNotEqualByComparingTo(checking.balance(null, DemoLedger.AS_OF));
	}

	@Test
	void theDateWinsOverTheOccupanciesOnTheCalendar() {
		Transaction february = (Transaction) volume.content("Assets/My Bank/Checking/Forecast/2027-02-15 Credit card payment");
		Occupancy effective = february.getEffectiveOccupancy();
		assertThat(effective.eContainer()).isNull(); // Computed, not contained
		assertThat(effective.getExtents().getFirst().getStart().getValue()).isEqualTo("2027-02-15"); // Resolved

		february.setDate(LocalDate.of(2027, 2, 12)); // Paid early
		try {
			assertThat(february.getEffectiveDate()).isEqualTo(LocalDate.of(2027, 2, 12));
			assertThat(february.getEffectiveOccupancy().getExtents()).hasSize(1);
			assertThat(february.getEffectiveOccupancy().getExtents().getFirst().getStart().getValue()).isEqualTo("2027-02-12");
		} finally {
			february.setDate(null);
		}

		Transaction deposit = (Transaction) volume.content("Assets/My Bank/Checking/2026/June/2026-06-05 Direct deposit");
		assertThat(deposit.getOccupancies()).isEmpty(); // A date and nothing else
		assertThat(deposit.getEffectiveOccupancy().getExtents().getFirst().getStart().getValue()).isEqualTo("2026-06-05");
		assertThat(deposit.getEffectiveOccupancy().getExtents().getFirst().getDimension().getName()).isEqualTo("Calendar");
	}

	@Test
	void costcoIsAboutEightyPercentOfGroceries() {
		Map<String, BigDecimal> byStore = new HashMap<>();
		for (Transaction transaction: AccountingSupport.booked(account("Expenses/Groceries"))) {
			byStore.merge(((Actor) transaction.getCounterparty()).getName(), transaction.getEffectiveAmount(), BigDecimal::add);
		}
		BigDecimal share = DemoLedger.percent(byStore.get("Costco"), byStore.get("Costco").add(byStore.get("Walmart")));
		assertThat(share.doubleValue()).isBetween(75.0, 85.0);
	}

	@Test
	void aBrokerageAccountHoldsCashAndSharesWorthTheirPrice() {
		Account brokerage = account("Investments/My Brokerage");
		Map<Commodity, BigDecimal> balances = AccountingSupport.balances(brokerage, DemoLedger.AS_OF);
		assertThat(balances.keySet()).extracting(Commodity::getCode).containsExactly("USD", "VOO", "COST");
		Commodity voo = brokerage.getCommodities().get(1);
		BigDecimal shares = balances.get(voo);
		assertThat(shares).isGreaterThan(new BigDecimal("40"));
		BigDecimal price = voo.getConversion(ledger.getCurrency(), DemoLedger.AS_OF).getSell();
		assertThat(voo.convert(shares, ledger.getCurrency(), DemoLedger.AS_OF)).isEqualByComparingTo(money(shares.multiply(price)));
		assertThat(AccountingSupport.value(brokerage, ledger.getCurrency(), DemoLedger.AS_OF)).isGreaterThan(balances.get(ledger.getCurrency()));
	}

	@Test
	void massageCreditsAreACommodityOfTheirOwn() {
		Account massage = account("Expenses/Massage membership");
		Commodity credit = massage.getCommodities().get(1);
		BigDecimal unused = massage.balance(credit, DemoLedger.AS_OF);
		assertThat(unused).isNotNegative();
		assertThat(credit.convert(unused, ledger.getCurrency(), DemoLedger.AS_OF)).isEqualByComparingTo(unused.multiply(new BigDecimal("79")));
		assertThat(massage.balance(null, DemoLedger.AS_OF)).isEqualByComparingTo(new BigDecimal("79").multiply(BigDecimal.valueOf(36)));
	}

	@Test
	void balancesRollUpAndTheLedgerAddsUpToZeroInDollars() {
		BigDecimal total = BigDecimal.ZERO;
		for (var account: ledger.getAccounts()) {
			total = total.add(((Account) account).balance(ledger.getCurrency(), DemoLedger.AS_OF));
		}
		assertThat(total).isEqualByComparingTo(BigDecimal.ZERO);

		Account bank = account("Assets/My Bank");
		BigDecimal parts = BigDecimal.ZERO;
		for (String name: List.of("Checking", "Savings", "Credit card")) {
			parts = parts.add(account("Assets/My Bank/" + name).balance(null, DemoLedger.AS_OF));
		}
		assertThat(bank.balance(null, DemoLedger.AS_OF)).isEqualByComparingTo(parts);
	}

	static BigDecimal money(BigDecimal amount) {
		return amount.setScale(2, java.math.RoundingMode.HALF_EVEN);
	}

}
