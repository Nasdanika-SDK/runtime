package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingFactory;
import org.nasdanika.sdk.runtime.models.core.accounting.Assertion;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion;
import org.nasdanika.sdk.runtime.models.core.accounting.CompositeTransaction;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance;
import org.nasdanika.sdk.runtime.models.core.accounting.Statement;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.base.BaseFactory;
import org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecycleFactory;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;

/**
 * The accounting chapter: a household's money, and the tokens of an AI system, in one model.
 */
class AccountingTests {

	static final AccountingFactory ACCOUNTING = AccountingFactory.eINSTANCE;

	/** Where the files of the ledger are saved, for the book to show one. */
	static final Path FILES = Path.of("target", "accounting");

	final Ledger ledger;
	final Dimension calendar;
	final Commodity usd;
	final Account salary;
	final Account checking;
	final Account groceries;
	final Stage scheduled;
	final Stage estimated;

	AccountingTests() {
		// tag::ledger[]
		Ledger ledger = ACCOUNTING.createLedger();
		ledger.setName("Household");
		Dimension calendar = OccupancyFactory.eINSTANCE.createDimension();
		calendar.setName("Calendar");
		calendar.setComparator("iso8601"); // <1>
		ledger.getDimensions().add(calendar);

		Commodity usd = ACCOUNTING.createCommodity();
		usd.setName("US Dollar");
		usd.setCode("USD");
		usd.setSymbol("$");
		usd.setFractionDigits(2);
		ledger.getCommodities().add(usd);
		ledger.setCurrency(usd); // <2>

		Account income = account(ledger, "Income");
		income.setNormalBalance(NormalBalance.CREDIT); // <3>
		Account salary = account(income, "Salary");
		Account checking = account(account(ledger, "Assets"), "Checking");
		Account groceries = account(account(ledger, "Expenses"), "Groceries");
		// end::ledger[]
		this.ledger = ledger;
		this.calendar = calendar;
		this.usd = usd;
		this.salary = salary;
		this.checking = checking;
		this.groceries = groceries;

		Lifecycle lifecycle = LifecycleFactory.eINSTANCE.createLifecycle();
		lifecycle.setName("Entry");
		scheduled = LifecycleFactory.eINSTANCE.createStage();
		scheduled.setName("Scheduled");
		estimated = LifecycleFactory.eINSTANCE.createStage();
		estimated.setName("Estimated");
		lifecycle.getStages().addAll(List.of(scheduled, estimated));
		ledger.getEntryLifecycles().add(lifecycle);
	}

	static Account account(AccountCatalog catalog, String name) {
		Account account = ACCOUNTING.createAccount();
		account.setName(name);
		catalog.getAccounts().add(account);
		return account;
	}

	// tag::move[]
	/** A movement from one account to another: two legs that add up to zero. */
	static Transaction[] move(Account to, Account from, String date, String name, String amount) {
		Transaction debit = leg(to, date, name, new BigDecimal(amount));
		Transaction credit = leg(from, date, name, new BigDecimal(amount).negate());
		AccountingSupport.correspond(debit, credit); // <1>
		return new Transaction[] { debit, credit };
	}

	static Transaction leg(Account account, String date, String name, BigDecimal amount) {
		Transaction leg = ACCOUNTING.createTransaction();
		leg.setName(name);
		leg.setDate(LocalDate.parse(date)); // <2>
		leg.setAmount(amount);
		account.getEntries().add(leg);
		return leg;
	}
	// end::move[]

	static void stage(Staged element, Stage stage) {
		Sojourn sojourn = LifecycleFactory.eINSTANCE.createSojourn();
		sojourn.setStage(stage);
		element.getSojourns().add(sojourn);
	}

	@Test
	void balances() {
		// tag::balances[]
		move(checking, salary, "2026-11-06", "Paycheck", "2900.00");
		move(groceries, checking, "2026-11-12", "Costco", "187.43");

		assertThat(checking.balance(usd, null)).isEqualByComparingTo("2712.57");
		assertThat(salary.balance(usd, null)).isEqualByComparingTo("-2900.00"); // <1>
		BigDecimal shown = AccountingSupport.display(salary, salary.balance(usd, null));
		assertThat(shown).isEqualByComparingTo("2900.00"); // <2>

		BigDecimal total = BigDecimal.ZERO;
		for (AbstractAccount account: ledger.getAccounts()) {
			total = total.add(((Account) account).balance(usd, null));
		}
		assertThat(total).isEqualByComparingTo("0"); // <3>
		// end::balances[]
	}

	@Test
	void dates() {
		// tag::dates[]
		Transaction paycheck = move(checking, salary, "2026-11-06", "Paycheck", "2900.00")[0];
		assertThat(paycheck.getOccupancies()).isEmpty(); // <1>

		Occupancy effective = paycheck.getEffectiveOccupancy(); // <2>
		Extent day = effective.getExtents().getFirst();
		assertThat(day.getDimension()).isSameAs(calendar);
		assertThat(day.getStart().getValue()).isEqualTo("2026-11-06");
		assertThat(effective.eContainer()).isNull();
		// end::dates[]
	}

	@Test
	void statement() {
		// tag::statement[]
		Statement november = ACCOUNTING.createStatement();
		november.setName("November");
		november.setNumber("CHK-2026-11");
		november.setDate(LocalDate.parse("2026-11-30")); // <1>
		november.setBalance(new BigDecimal("4712.57"));
		checking.getEntries().add(november);

		Assertion opening = ACCOUNTING.createAssertion();
		opening.setName("Opening balance");
		opening.setDate(LocalDate.parse("2026-10-31")); // <2>
		opening.setBalance(new BigDecimal("2000.00"));
		november.getEntries().add(opening);

		Transaction paycheck = move(checking, salary, "2026-11-06", "Paycheck", "2900.00")[0];
		Transaction costco = move(groceries, checking, "2026-11-12", "Costco", "187.43")[1];
		november.getEntries().addAll(List.of(paycheck, costco)); // <3>

		assertThat(november.getOpening()).isSameAs(opening);
		assertThat(november.getStart()).isEqualTo(LocalDate.parse("2026-11-01"));
		assertThat(november.getDiscrepancy()).isEqualByComparingTo("0"); // <4>
		assertThat(costco.getAccount()).isSameAs(checking);
		// end::statement[]

		// tag::discrepancy[]
		november.setBalance(new BigDecimal("4700.57")); // <1>
		assertThat(november.getDiscrepancy()).isEqualByComparingTo("-12.00");
		// end::discrepancy[]
	}

	static ScriptEvaluator groovy(String script) {
		ScriptEvaluator evaluator = BaseFactory.eINSTANCE.createScriptEvaluator();
		evaluator.setLanguage("groovy");
		evaluator.setScript(script);
		return evaluator;
	}

	@Test
	void evaluators() {
		Account retirement = account(ledger, "Retirement");
		// tag::evaluators[]
		Transaction gross = leg(salary, "2026-11-06", "Gross pay", new BigDecimal("-5000.00"));
		Transaction contribution = leg(retirement, "2026-11-06", "401(k) contribution", null);
		String sixPercent = "-0.06 * others.find { it.name == 'Gross pay' }.effectiveAmount";
		contribution.setAmountEvaluator(groovy(sixPercent)); // <1>
		Transaction deposit = leg(checking, "2026-11-06", "Direct deposit", null);
		deposit.setAmountEvaluator(groovy("-others*.effectiveAmount.sum()")); // <2>
		AccountingSupport.correspond(gross, contribution);
		AccountingSupport.correspond(gross, deposit);

		assertThat(contribution.getEffectiveAmount()).isEqualByComparingTo("300.00");
		assertThat(deposit.getEffectiveAmount()).isEqualByComparingTo("4700.00"); // <3>
		// end::evaluators[]
	}

	@Test
	void forecast() {
		move(checking, salary, "2026-12-19", "Paycheck", "2900.00");
		// tag::forecast[]
		CompositeAssertion forecast = ACCOUNTING.createCompositeAssertion();
		forecast.setName("Forecast");
		AccountingSupport.span(forecast, calendar, LocalDate.parse("2026-12-24"), null); // <1>
		forecast.setDate(LocalDate.parse("2027-03-31"));
		checking.getEntries().add(forecast);

		Transaction rent = ACCOUNTING.createTransaction();
		rent.setName("Rent");
		rent.setAmount(new BigDecimal("-2575.00"));
		AccountingSupport.date(rent, calendar, "P8D"); // <2>
		forecast.getEntries().add(rent);
		stage(rent, scheduled); // <3>

		Transaction power = ACCOUNTING.createTransaction();
		power.setName("City Power");
		power.setAmount(new BigDecimal("-171.65"));
		AccountingSupport.date(power, calendar, "P25D");
		forecast.getEntries().add(power);
		stage(power, estimated);

		assertThat(rent.getDate()).isNull();
		assertThat(rent.getEffectiveDate()).isEqualTo(LocalDate.parse("2027-01-01"));
		LocalDate end = forecast.getEffectiveDate();
		assertThat(checking.balance(usd, end)).isEqualByComparingTo("153.35"); // <4>
		// end::forecast[]
	}

	// tag::call[]
	/** A call to a model: the tokens it took, at its point of the design space. */
	static Transaction call(Dimension model, String which, String tokens) {
		Coordinate point = OccupancyFactory.eINSTANCE.createCoordinate();
		point.setValue(which);
		Extent extent = OccupancyFactory.eINSTANCE.createExtent();
		extent.setDimension(model);
		extent.setStart(point);
		Occupancy at = OccupancyFactory.eINSTANCE.createOccupancy();
		at.getExtents().add(extent);

		Transaction call = ACCOUNTING.createTransaction();
		call.setName("Call");
		call.setAmount(new BigDecimal(tokens));
		call.getOccupancies().add(at); // <1>
		return call;
	}
	// end::call[]

	static CompositeTransaction run(Account account, String name, String date, Transaction... calls) {
		CompositeTransaction run = ACCOUNTING.createCompositeTransaction();
		run.setName(name);
		run.setDate(LocalDate.parse(date));
		run.getEntries().addAll(List.of(calls));
		account.getEntries().add(run);
		return run;
	}

	@Test
	void evaluation() {
		// tag::evaluation[]
		Ledger evaluation = ACCOUNTING.createLedger();
		evaluation.setName("Support agent evaluation");
		Dimension model = OccupancyFactory.eINSTANCE.createDimension();
		model.setName("Model"); // <1>
		evaluation.getDimensions().add(model);

		Commodity tokens = ACCOUNTING.createCommodity();
		tokens.setCode("TOKEN");
		evaluation.getCommodities().add(tokens);
		evaluation.setCurrency(tokens);
		Account refunds = account(evaluation, "Refund requests");

		CompositeTransaction large = run(refunds, "Run 1", "2026-12-01", // <2>
				call(model, "large", "3100"),
				call(model, "large", "2900"));
		CompositeTransaction small = run(refunds, "Run 2", "2026-12-01",
				call(model, "small", "1200"),
				call(model, "small", "1300"),
				call(model, "small", "1100"));

		assertThat(large.getEffectiveAmount()).isEqualByComparingTo("6000"); // <3>
		assertThat(small.getEntries().getLast().getEffectiveDate()).hasToString("2026-12-01");
		assertThat(AccountingSupport.breakdown(refunds, tokens, model)).containsExactly( // <4>
				entry("large", new BigDecimal("6000")),
				entry("small", new BigDecimal("3600")));
		// end::evaluation[]
	}

	@Test
	void files() throws IOException {
		Statement november = ACCOUNTING.createStatement();
		november.setName("November");
		november.setDate(LocalDate.parse("2026-11-30"));
		november.setBalance(new BigDecimal("2712.57"));
		checking.getEntries().add(november);
		november.getEntries().add(move(checking, salary, "2026-11-06", "Paycheck", "2900.00")[0]);
		november.getEntries().add(move(groceries, checking, "2026-11-12", "Costco", "187.43")[1]);

		// tag::files[]
		AccountingSupport.identify(ledger); // <1>
		assertThat(KeySupport.check(ledger)).isEmpty();

		ResourceSet resourceSet = resourceSet();
		resourceSet.createResource(uri("ledger.xmi")).getContents().add(ledger);
		resourceSet.createResource(uri("checking/account.xmi")).getContents().add(checking);
		resourceSet.createResource(uri("checking/2026-11.xmi")).getContents().add(november); // <2>
		for (Resource resource: resourceSet.getResources()) {
			resource.save(OPTIONS);
		}

		ResourceSet another = resourceSet();
		Resource file = another.getResource(uri("checking/2026-11.xmi"), true); // <3>
		Statement loaded = (Statement) file.getContents().getFirst();
		assertThat(another.getResources()).hasSize(1);
		assertThat(loaded.getAccount().getName()).isEqualTo("Checking"); // <4>
		assertThat(another.getResources()).hasSize(2);
		// end::files[]
	}

	/** Short lines, for the book to show a file. */
	static final Map<Object, Object> OPTIONS = Map.of(XMLResource.OPTION_ENCODING, "UTF-8", XMLResource.OPTION_LINE_WIDTH, 60);

	static ResourceSet resourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		return resourceSet;
	}

	static URI uri(String path) {
		return URI.createFileURI(FILES.resolve(path).toAbsolutePath().toString());
	}

}
