package org.nasdanika.sdk.runtime.tests.accounting;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.ZoneOffset;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

import org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingFactory;
import org.nasdanika.sdk.runtime.models.core.accounting.Assertion;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityGroup;
import org.nasdanika.sdk.runtime.models.core.accounting.Conversion;
import org.nasdanika.sdk.runtime.models.core.accounting.Entry;
import org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance;
import org.nasdanika.sdk.runtime.models.core.accounting.Source;
import org.nasdanika.sdk.runtime.models.core.accounting.SourceGroup;
import org.nasdanika.sdk.runtime.models.core.accounting.Statement;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.base.BaseFactory;
import org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecycleFactory;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;

/**
 * A synthetic household ledger: three years of a software developer's finances, simplified and
 * generalized so that anybody can follow them. Everything in it is made up, prices of securities
 * included, and the same seed makes the same ledger.
 *
 * <ul>
 * <li>A salary paid every other Friday, with merit increases in April and a bonus in March. A
 * paycheck is one movement with nine legs: gross pay, withholding, 401(k) contribution and employer
 * match, health insurance, an HSA contribution, and direct deposits split 85/15 between checking and
 * savings. The contribution, the match and the deposits are formulas.</li>
 * <li>Groceries at Costco on Thursdays and Fridays and at Walmart, more in summer, when the kids
 * visit, and around the holidays. Gas, more in summer. A gym, and a massage membership whose credits
 * are a commodity of their own.</li>
 * <li>Power that costs more in winter and summer, and water that costs more in summer.</li>
 * <li>Trips at spring break, in the summer, at Thanksgiving and at Christmas.</li>
 * <li>A credit card paid in full from checking on the 15th, savings that earn interest, a quarterly
 * transfer to a brokerage account that buys an S&amp;P 500 ETF and Costco shares, and a 401(k) with
 * quarterly statements.</li>
 * </ul>
 *
 * Statements and periods are closed up to the end of November 2026; December is current. A
 * statement is a composite assertion: it states the closing balance and contains the opening
 * balance and the transactions. One statement does not reconcile, on purpose: the bank charged a
 * fee that is not in the ledger. A forecast to the end of March 2027 on checking has scheduled
 * entries, which are known, and estimated ones, with dates relative to the start of the forecast.
 *
 * <p>
 * The dates are constants, so that a release can move the data forward.
 */
public final class DemoLedger {

	/** The first day of the data. */
	public static final LocalDate START = LocalDate.of(2024, 1, 1);

	/** Today, for the demo: what happened up to this day is recorded. */
	public static final LocalDate AS_OF = LocalDate.of(2026, 12, 23);

	/** The last day of the last statement and the last closed period. */
	public static final LocalDate LAST_STATEMENT = LocalDate.of(2026, 11, 30);

	/** The last day of the last reconciled statement: the ones after it are reviewed, not reconciled yet. */
	public static final LocalDate LAST_RECONCILED = LocalDate.of(2026, 10, 31);

	/** The last day of the forecast. */
	public static final LocalDate FORECAST_END = LocalDate.of(2027, 3, 31);

	public static final long SEED = 2026;

	/** The fee the bank charged in November 2026 that nobody recorded: the checking statement is off by it. */
	public static final BigDecimal UNRECORDED_FEE = new BigDecimal("12.00");

	// Evaluators of the paycheck legs: what a payroll department computes, as cells of a spreadsheet
	static final String CONTRIBUTION = "0.06 * -others.find { it.name in ['Gross pay', 'Bonus'] }.effectiveAmount";
	static final String MATCH = "0.04 * -others.find { it.name in ['Gross pay', 'Bonus'] }.effectiveAmount";
	static final String MATCH_INCOME = "-others.find { it.name == 'Employer match' }.effectiveAmount";
	static final String TO_CHECKING = "0.85 * -others.findAll { it.account.name != 'Savings' }*.effectiveAmount.sum()";
	static final String TO_SAVINGS = "-others*.effectiveAmount.sum()";

	private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

	private final Random random = new Random(SEED);
	private final AccountingFactory factory = AccountingFactory.eINSTANCE;

	private Ledger ledger;
	private Dimension calendar;

	private Stage scheduled;
	private Stage estimated;
	private Stage imported;
	private Stage reviewed;
	private Stage reconciled;
	private Stage open;
	private Stage closed;

	private Commodity usd;
	private Commodity voo;
	private Commodity cost;
	private Commodity credit;

	private Actor me;
	private Actor employerActor;
	private Actor bankActor;
	private Actor brokerActor;
	private Actor planActor;
	private Actor hsaActor;
	private final Map<String, Actor> merchants = new HashMap<>();

	private SourceGroup bankSources;
	private SourceGroup brokerSources;
	private SourceGroup planSources;
	private SourceGroup hsaSources;

	private Account employer;
	private Account interest;
	private Account gains;
	private Account retirement;
	private Account brokerage;
	private Account checking;
	private Account savings;
	private Account card;
	private Account hsa;
	private Account groceries;
	private Account rent;
	private Account gas;
	private Account gym;
	private Account massage;
	private Account power;
	private Account water;
	private Account travel;
	private Account taxes;
	private Account insurance;
	private Account care;
	private Account openingBalances;
	private Account trading;

	/** Balances as the generator tracks them, in the order of the days, without reading formulas. */
	private final Map<Account, BigDecimal> running = new HashMap<>();
	private final Map<YearMonth, BigDecimal> cardClosing = new HashMap<>();
	private final List<BigDecimal> cardPayments = new ArrayList<>();
	private BigDecimal lastDeposit;
	private int credits;
	private LocalDate nextMassage;
	private LocalDate nextGas;
	private LocalDate nextCare;

	private DemoLedger() {
	}

	/** The demo ledger, made in memory. */
	public static Ledger generate() {
		return new DemoLedger().build();
	}

	private Ledger build() {
		ledger = factory.createLedger();
		ledger.setName("Household");
		ledger.setDocumentation("""
				A household's finances from January 2024 to December 2026, made up for the demo of the \
				accounting model. Amounts are signed: debits are positive, credits negative, and the \
				legs of each movement add up to zero.""");

		calendar = OccupancyFactory.eINSTANCE.createDimension();
		calendar.setName("Calendar");
		calendar.setId("calendar");
		calendar.setComparator(AccountingSupport.ISO8601);
		calendar.setUnit("d");
		ledger.getDimensions().add(calendar);

		lifecycles();
		commodities();
		actors();
		sources();
		accounts();
		openingBalances();
		for (LocalDate day = START; !day.isAfter(AS_OF); day = day.plusDays(1)) {
			day(day);
		}
		file();
		forecast();
		// Ids for what has none yet, accounts and entries among them, so that references are by id
		AccountingSupport.identify(ledger);
		return ledger;
	}

	// --- Definitions ---------------------------------------------------------------------------

	private void lifecycles() {
		Lifecycle entries = lifecycle("Entry");
		entries.setDocumentation("""
				Where an entry is: scheduled for the future, as a rent payment is, estimated for the \
				future, as a power bill is, imported from an institution, reviewed by the owner, \
				reconciled with a statement.""");
		scheduled = stage(entries, "Scheduled");
		estimated = stage(entries, "Estimated");
		imported = stage(entries, "Imported");
		reviewed = stage(entries, "Reviewed");
		reconciled = stage(entries, "Reconciled");
		entries.getInitial().addAll(List.of(scheduled, estimated, imported));
		transition(entries, "Post", imported, scheduled);
		transition(entries, "Post estimated", imported, estimated);
		transition(entries, "Review", reviewed, imported);
		transition(entries, "Reconcile", reconciled, reviewed);

		Lifecycle periods = lifecycle("Period"); // Of years, quarters and months, which state no balance
		open = stage(periods, "Open");
		closed = stage(periods, "Closed");
		periods.getInitial().add(open);
		transition(periods, "Close", closed, open);
		transition(periods, "Reopen", open, closed);
	}

	private Lifecycle lifecycle(String name) {
		Lifecycle lifecycle = LifecycleFactory.eINSTANCE.createLifecycle();
		lifecycle.setName(name);
		lifecycle.setId(slug(name));
		ledger.getEntryLifecycles().add(lifecycle);
		return lifecycle;
	}

	private static Stage stage(Lifecycle lifecycle, String name) {
		Stage stage = LifecycleFactory.eINSTANCE.createStage();
		stage.setName(name);
		stage.setId(slug(name));
		lifecycle.getStages().add(stage);
		return stage;
	}

	private static void transition(Lifecycle lifecycle, String name, Stage to, Stage from) {
		org.nasdanika.sdk.runtime.models.core.lifecycle.Transition transition = LifecycleFactory.eINSTANCE.createTransition();
		transition.setName(name);
		transition.setTo(to);
		transition.getFrom().add(from);
		lifecycle.getTransitions().add(transition);
	}

	private void commodities() {
		usd = commodity("US Dollar", "USD", "$", 2);
		voo = commodity("S&P 500 ETF", "VOO", null, 4);
		cost = commodity("Costco Wholesale", "COST", null, 4);
		credit = commodity("Massage credit", "MASSAGE-60", null, 0);
		credit.setDocumentation("A 60-minute massage. The membership buys one a month; unused credits roll over.");
		ledger.setCurrency(usd);
		ledger.getCommodities().add(group("Currencies", usd));
		ledger.getCommodities().add(group("Securities", voo, cost));
		ledger.getCommodities().add(group("Memberships", credit));

		// Synthetic prices at the end of each month: a random walk with a drift, not market data
		prices(voo, new BigDecimal("436.80"), 0.010, 0.035);
		prices(cost, new BigDecimal("660.08"), 0.014, 0.050);
		Conversion membership = factory.createConversion();
		membership.setTarget(usd);
		membership.setBuy(new BigDecimal("79.00"));
		membership.setDate(START);
		credit.getConversions().add(membership);
	}

	private Commodity commodity(String name, String code, String symbol, int digits) {
		Commodity commodity = factory.createCommodity();
		commodity.setName(name);
		commodity.setCode(code);
		commodity.setId(slug(code));
		commodity.setSymbol(symbol);
		commodity.setFractionDigits(digits);
		return commodity;
	}

	private CommodityGroup group(String name, Commodity... commodities) {
		CommodityGroup group = factory.createCommodityGroup();
		group.setName(name);
		group.getCommodities().addAll(List.of(commodities));
		return group;
	}

	private void prices(Commodity security, BigDecimal start, double drift, double volatility) {
		BigDecimal price = start;
		for (YearMonth month = YearMonth.from(START).minusMonths(1); !month.isAfter(YearMonth.from(AS_OF)); month = month.plusMonths(1)) {
			LocalDate date = month.equals(YearMonth.from(AS_OF)) ? AS_OF.minusDays(1) : month.atEndOfMonth();
			if (!month.equals(YearMonth.from(START).minusMonths(1))) {
				price = price.multiply(BigDecimal.valueOf(Math.exp(drift + volatility * gaussian()))).setScale(2, RoundingMode.HALF_EVEN);
			}
			Conversion conversion = factory.createConversion();
			conversion.setTarget(usd);
			conversion.setBuy(price);
			conversion.setSell(price.subtract(new BigDecimal("0.02")));
			conversion.setDate(date);
			security.getConversions().add(conversion);
		}
	}

	private void actors() {
		me = actor("Me");
		employerActor = actor("My Employer");
		bankActor = actor("My Bank");
		brokerActor = actor("My Brokerage");
		planActor = actor("Retirement plan");
		hsaActor = actor("HSA provider");
		for (String merchant: List.of("Landlord", "Costco", "Walmart", "Costco Gas", "Shell", "The Gym", "Massage studio", "City Power", "City Water",
				"Airline", "Hotel", "Restaurant", "Pharmacy", "Clinic", "Tax authorities")) {
			merchants.put(merchant, actor(merchant));
		}
		owner(ledger, me);
	}

	private Actor actor(String name) {
		Actor actor = RoleFactory.eINSTANCE.createActor();
		actor.setName(name);
		actor.setId(slug(name));
		ledger.getActors().add(actor);
		return actor;
	}

	private static void owner(Undergoer element, Actor actor) {
		ActorReference reference = RoleFactory.eINSTANCE.createActorReference();
		reference.setTarget(actor);
		RoleAssignment assignment = RoleFactory.eINSTANCE.createRoleAssignment();
		assignment.getActors().add(reference);
		Role role = RoleFactory.eINSTANCE.createRole();
		role.setName("Owner");
		role.getAssignments().add(assignment);
		element.getRoles().add(role);
	}

	private void sources() {
		bankSources = sourceGroup("My Bank");
		brokerSources = sourceGroup("My Brokerage");
		planSources = sourceGroup("Retirement plan");
		hsaSources = sourceGroup("HSA provider");
	}

	private SourceGroup sourceGroup(String name) {
		SourceGroup group = factory.createSourceGroup();
		group.setName(name);
		ledger.getSources().add(group);
		return group;
	}

	private void accounts() {
		Account income = account(ledger, "Income");
		income.setNormalBalance(NormalBalance.CREDIT);
		kind(income, "Income");
		employer = account(income, "My Employer");
		interest = account(income, "Interest");
		gains = account(income, "Investment gains");

		Account investments = account(ledger, "Investments");
		retirement = account(investments, "Retirement (401K)");
		brokerage = account(investments, "My Brokerage");
		brokerage.getCommodities().addAll(List.of(usd, voo, cost));
		brokerage.setDocumentation("Cash comes from savings about once a quarter and buys shares to hold: about 60% S&P 500 ETF, 40% Costco.");

		Account assets = account(ledger, "Assets");
		Kind asset = kind(assets, "Asset");
		KindReference alsoAsset = KindFactory.eINSTANCE.createKindReference(); // One definition, used twice
		alsoAsset.setTarget(asset);
		investments.getKinds().add(alsoAsset);
		Account bank = account(assets, "My Bank");
		checking = account(bank, "Checking");
		savings = account(bank, "Savings");
		card = account(bank, "Credit card");
		card.setNormalBalance(NormalBalance.CREDIT);
		kind(card, "Liability");
		card.setDocumentation("Paid in full from checking on the 15th. A liability: its balance is what is owed.");
		owner(checking, me);
		owner(savings, me);
		hsa = account(assets, "HSA");
		hsa.setDocumentation("A health savings account with a card. Deposits come from paychecks.");

		Account expenses = account(ledger, "Expenses");
		kind(expenses, "Expense");
		Account housing = account(expenses, "Housing");
		rent = account(housing, "Rent");
		groceries = account(expenses, "Groceries");
		gas = account(expenses, "Gas");
		gym = account(expenses, "Gym membership");
		massage = account(expenses, "Massage membership");
		massage.getCommodities().addAll(List.of(usd, credit));
		massage.setDocumentation("$79 a month buys a 60-minute credit. The account holds the dollars spent and the credits: granted monthly, used at each visit.");
		Account utilities = account(expenses, "Utilities");
		power = account(utilities, "Power");
		water = account(utilities, "Water");
		travel = account(expenses, "Travel");
		taxes = account(expenses, "Taxes");
		Account health = account(expenses, "Health");
		insurance = account(health, "Insurance");
		care = account(health, "Care");

		Account equity = account(ledger, "Equity");
		equity.setNormalBalance(NormalBalance.CREDIT);
		kind(equity, "Equity");
		openingBalances = account(equity, "Opening balances");
		trading = account(equity, "Trading");
		trading.getCommodities().addAll(List.of(usd, voo, cost));
		trading.setDocumentation("""
				The other side of exchanges between commodities, so that each movement balances in each \
				commodity: dollars come in here when shares go out. Its value at market prices is the \
				unrealized gain on what was bought.""");

		for (Account account: List.of(checking, savings, card, hsa, brokerage, retirement)) {
			AccountingSupport.span(account, calendar, LocalDate.of(2019, 6, 1), null); // Open since
		}
	}

	/** Classifies an account: the kinds of accounting, asset, liability, income, expense and equity, defined in place. */
	private static Kind kind(Account account, String name) {
		Kind kind = KindFactory.eINSTANCE.createKind();
		kind.setName(name);
		account.getKinds().add(kind);
		return kind;
	}

	private Account account(org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog catalog, String name) {
		Account account = factory.createAccount();
		account.setName(name);
		catalog.getAccounts().add(account);
		return account;
	}

	// --- Legs ----------------------------------------------------------------------------------

	private Transaction leg(Account account, LocalDate date, String name, BigDecimal amount, Actor counterparty) {
		Transaction transaction = factory.createTransaction();
		transaction.setName(name);
		transaction.setAmount(amount);
		transaction.setCounterparty(counterparty);
		transaction.setDate(date);
		account.getEntries().add(transaction);
		stage(transaction, date);
		track(account, amount);
		return transaction;
	}

	/** A leg whose amount is computed by an evaluator. The generator knows the value too, for the balances it tracks. */
	private Transaction formula(Account account, LocalDate date, String name, String script, BigDecimal expected, Actor counterparty) {
		Transaction transaction = leg(account, date, name, null, counterparty);
		ScriptEvaluator evaluator = BaseFactory.eINSTANCE.createScriptEvaluator();
		evaluator.setLanguage("groovy");
		evaluator.setScript(script);
		transaction.setAmountEvaluator(evaluator);
		track(account, expected);
		return transaction;
	}

	private Transaction leg(Account account, LocalDate date, String name, BigDecimal amount, Commodity commodity, Actor counterparty) {
		Transaction transaction = factory.createTransaction();
		transaction.setName(name);
		transaction.setAmount(amount);
		transaction.setCommodity(commodity);
		transaction.setCounterparty(counterparty);
		transaction.setDate(date);
		account.getEntries().add(transaction);
		stage(transaction, date);
		return transaction;
	}

	/** Two legs of a movement: a debit and a credit of the same amount. */
	private Transaction[] move(Account debit, Account credit, LocalDate date, String name, BigDecimal amount, Actor counterparty) {
		Transaction to = leg(debit, date, name, amount, counterparty);
		Transaction from = leg(credit, date, name, amount.negate(), counterparty);
		AccountingSupport.correspond(to, from);
		return new Transaction[] { to, from };
	}

	private void track(Account account, BigDecimal amount) {
		if (amount != null) {
			running.merge(account, amount, BigDecimal::add);
		}
	}

	private BigDecimal balance(Account account) {
		return running.getOrDefault(account, BigDecimal.ZERO);
	}

	private void stage(Staged element, LocalDate date) {
		Stage stage;
		LocalDate since;
		if (date.isAfter(AS_OF)) {
			stage = scheduled;
			since = AS_OF;
		} else if (date.isAfter(LAST_STATEMENT)) {
			stage = imported;
			since = date.plusDays(2).isAfter(AS_OF) ? AS_OF : date.plusDays(2);
		} else if (date.isAfter(LAST_RECONCILED)) {
			stage = reviewed;
			since = LAST_STATEMENT.plusDays(4);
		} else {
			stage = reconciled;
			since = YearMonth.from(date).atEndOfMonth().plusDays(7);
		}
		enter(element, stage, since);
	}

	private static void enter(Staged element, Stage stage, LocalDate since) {
		Sojourn sojourn = LifecycleFactory.eINSTANCE.createSojourn();
		sojourn.setStage(stage);
		sojourn.setStart(Date.from(since.atStartOfDay(ZoneOffset.UTC).toInstant()));
		element.getSojourns().add(sojourn);
	}

	// --- Opening balances ----------------------------------------------------------------------

	private void openingBalances() {
		opening(checking, "4200.00");
		opening(savings, "12500.00");
		opening(retirement, "48000.00");
		opening(brokerage, "650.00");
		opening(hsa, "2300.00");
		opening(card, "-1180.00");
		cardClosing.put(YearMonth.from(START).minusMonths(1), new BigDecimal("-1180.00"));
		openingShares(voo, "21.0000");
		openingShares(cost, "7.0000");
		Transaction credits = leg(massage, START, "Opening balance", BigDecimal.valueOf(2), credit, me);
		Transaction equity = leg(openingBalances, START, "Massage credits", BigDecimal.valueOf(-2), credit, me);
		AccountingSupport.correspond(credits, equity);
		this.credits = 2;
	}

	private void opening(Account account, String amount) {
		move(account, openingBalances, START, "Opening balance", new BigDecimal(amount), me);
	}

	private void openingShares(Commodity security, String shares) {
		Transaction held = leg(brokerage, START, "Opening balance", new BigDecimal(shares), security, me);
		Transaction equity = leg(openingBalances, START, "Opening " + security.getCode(), new BigDecimal(shares).negate(), security, me);
		AccountingSupport.correspond(held, equity);
	}

	// --- Days ----------------------------------------------------------------------------------

	private void day(LocalDate day) {
		if (isPayday(day)) {
			paycheck(day, "Gross pay", annualSalary(day).divide(BigDecimal.valueOf(26), 2, RoundingMode.HALF_EVEN), true);
		}
		if (day.getMonth() == Month.MARCH && day.equals(day.with(TemporalAdjusters.firstInMonth(DayOfWeek.FRIDAY)))) {
			BigDecimal bonus = annualSalary(day).multiply(BigDecimal.valueOf(0.10 + 0.015 * gaussian()));
			paycheck(day, "Bonus", money(bonus), false);
		}
		groceries(day);
		gas(day);
		memberships(day);
		utilities(day);
		travel(day);
		health(day);
		banking(day);
		investing(day);
		if (day.equals(YearMonth.from(day).atEndOfMonth())) {
			cardClosing.put(YearMonth.from(day), balance(card));
		}
	}

	private static boolean isPayday(LocalDate day) {
		return ChronoUnit.DAYS.between(LocalDate.of(2024, 1, 5), day) % 14 == 0 && !day.isBefore(LocalDate.of(2024, 1, 5));
	}

	/** An average software developer's salary, with a merit increase every April. */
	private static BigDecimal annualSalary(LocalDate day) {
		int raises = day.getYear() - 2024 - (day.getMonthValue() < 4 ? 1 : 0);
		return new BigDecimal("130000").multiply(BigDecimal.valueOf(Math.pow(1.035, Math.max(0, raises))));
	}

	private void paycheck(LocalDate day, String grossName, BigDecimal gross, boolean regular) {
		BigDecimal withholding = money(gross.multiply(regular ? new BigDecimal("0.24") : new BigDecimal("0.32")));
		BigDecimal contribution = money(gross.multiply(new BigDecimal("0.06")));
		BigDecimal match = money(gross.multiply(new BigDecimal("0.04")));
		BigDecimal premium = regular ? new BigDecimal(switch (day.getYear()) { case 2024 -> "185.00"; case 2025 -> "196.00"; default -> "212.00"; }) : BigDecimal.ZERO;
		BigDecimal hsaContribution = regular ? new BigDecimal("125.00") : BigDecimal.ZERO;
		BigDecimal net = gross.subtract(withholding).subtract(contribution).subtract(premium).subtract(hsaContribution);
		BigDecimal toChecking = money(net.multiply(new BigDecimal("0.85")));
		BigDecimal toSavings = net.subtract(toChecking);

		Transaction hub = leg(employer, day, grossName, gross.negate(), employerActor);
		List<Transaction> legs = new ArrayList<>();
		legs.add(leg(taxes, day, "Withholding", withholding, merchants.get("Tax authorities")));
		legs.add(formula(retirement, day, "401(k) contribution", CONTRIBUTION, contribution, planActor));
		legs.add(formula(retirement, day, "Employer match", MATCH, match, employerActor));
		legs.add(formula(employer, day, "Employer match", MATCH_INCOME, match.negate(), employerActor));
		if (regular) {
			legs.add(leg(insurance, day, "Health insurance", premium, employerActor));
			legs.add(leg(hsa, day, "HSA contribution", hsaContribution, hsaActor));
		}
		legs.add(formula(checking, day, "Direct deposit", TO_CHECKING, toChecking, employerActor));
		legs.add(formula(savings, day, "Direct deposit", TO_SAVINGS, toSavings, employerActor));
		for (Transaction leg: legs) {
			AccountingSupport.correspond(hub, leg);
		}
		if (regular) {
			lastDeposit = toChecking;
		}
	}

	private void groceries(LocalDate day) {
		double season = season(day);
		DayOfWeek costcoDay = switch (Math.floorMod(day.get(java.time.temporal.IsoFields.WEEK_OF_WEEK_BASED_YEAR) * 7 + day.getYear(), 20)) {
			case 0, 1 -> DayOfWeek.SATURDAY;
			case 2, 3, 4, 5, 6, 7, 8 -> DayOfWeek.FRIDAY;
			default -> DayOfWeek.THURSDAY;
		};
		if (day.getDayOfWeek() == costcoDay) {
			purchase(groceries, day, "Costco", money(BigDecimal.valueOf(172 * season * noise(0.22))));
		}
		if (day.getDayOfWeek() == DayOfWeek.TUESDAY && random.nextDouble() < 0.6) {
			purchase(groceries, day, "Walmart", money(BigDecimal.valueOf(64 * season * noise(0.30))));
		}
	}

	/** More food when the kids visit in the summer, and around the holidays. */
	private static double season(LocalDate day) {
		LocalDate thanksgiving = LocalDate.of(day.getYear(), 11, 1).with(TemporalAdjusters.dayOfWeekInMonth(4, DayOfWeek.THURSDAY));
		if (!day.isBefore(thanksgiving.minusDays(6)) && !day.isAfter(thanksgiving)) {
			return 1.8;
		}
		if (day.getMonth() == Month.DECEMBER && day.getDayOfMonth() >= 15 && day.getDayOfMonth() <= 24) {
			return 1.9;
		}
		LocalDate summerStart = LocalDate.of(day.getYear(), 6, 15);
		LocalDate summerEnd = LocalDate.of(day.getYear(), 8, 20);
		return !day.isBefore(summerStart) && !day.isAfter(summerEnd) ? 1.35 : 1.0;
	}

	private void gas(LocalDate day) {
		if (nextGas == null) {
			nextGas = day.plusDays(3);
		}
		if (!day.isBefore(nextGas)) {
			boolean summer = day.getMonthValue() >= 6 && day.getMonthValue() <= 8;
			purchase(gas, day, "Costco Gas", money(BigDecimal.valueOf((day.getYear() == 2024 ? 46 : 49) * noise(0.15))));
			nextGas = day.plusDays(summer ? 5 + random.nextInt(3) : 8 + random.nextInt(4));
		}
	}

	private void memberships(LocalDate day) {
		if (day.getDayOfMonth() == 1) {
			purchase(gym, day, "The Gym", new BigDecimal(day.getYear() == 2024 ? "45.00" : "49.00"));
		}
		if (day.getDayOfMonth() == 5) {
			purchase(massage, day, "Massage studio", new BigDecimal("79.00"));
			leg(massage, day, "Credit granted", BigDecimal.ONE, credit, merchants.get("Massage studio"));
			++credits;
		}
		if (nextMassage == null) {
			nextMassage = day.plusDays(12);
		}
		if (!day.isBefore(nextMassage) && credits > 0) {
			leg(massage, day, "Massage, 60 minutes", BigDecimal.ONE.negate(), credit, merchants.get("Massage studio"));
			--credits;
			nextMassage = day.plusDays(30 + random.nextInt(18));
		}
	}

	private static final int[] POWER = { 185, 170, 120, 95, 105, 165, 215, 220, 160, 100, 125, 175 };
	private static final int[] WATER = { 38, 36, 40, 55, 80, 115, 135, 130, 95, 60, 42, 39 };

	private void utilities(LocalDate day) {
		if (day.getDayOfMonth() == 18) {
			move(power, checking, day, "City Power", money(BigDecimal.valueOf(POWER[day.getMonthValue() - 1] * noise(0.08))), merchants.get("City Power"));
		}
		if (day.getDayOfMonth() == 22) {
			move(water, checking, day, "City Water", money(BigDecimal.valueOf(WATER[day.getMonthValue() - 1] * noise(0.10))), merchants.get("City Water"));
		}
	}

	private void travel(LocalDate day) {
		int year = day.getYear();
		LocalDate springBreak = LocalDate.of(year, 3, 1).with(TemporalAdjusters.dayOfWeekInMonth(2, DayOfWeek.SATURDAY));
		LocalDate summer = LocalDate.of(year, 7, 10);
		LocalDate thanksgiving = LocalDate.of(year, 11, 1).with(TemporalAdjusters.dayOfWeekInMonth(4, DayOfWeek.THURSDAY)).minusDays(1);
		LocalDate christmas = LocalDate.of(year, 12, 26);
		trip(day, springBreak, 7, 42, true, 150, 190);
		trip(day, summer, 10, 0, false, 120, 170);
		trip(day, thanksgiving, 4, 56, true, 0, 0);
		trip(day, christmas, 6, 70, true, 160, 220);
	}

	/**
	 * A trip: flights for two booked weeks ahead, a hotel paid at checkout, restaurants on the way,
	 * and gas on a road trip.
	 */
	private void trip(LocalDate day, LocalDate start, int nights, int bookedAhead, boolean flying, int hotelLow, int hotelHigh) {
		LocalDate end = start.plusDays(nights);
		if (flying && day.equals(start.minusDays(bookedAhead))) {
			purchase(travel, day, "Airline", money(BigDecimal.valueOf(2 * (380 + random.nextInt(220)))));
		}
		if (!day.isBefore(start) && day.isBefore(end)) {
			purchase(travel, day, "Restaurant", money(BigDecimal.valueOf(45 + random.nextInt(55))));
			if (!flying && (day.equals(start) || day.equals(start.plusDays(4)) || day.equals(end.minusDays(1)))) {
				purchase(gas, day, "Shell", money(BigDecimal.valueOf(58 * noise(0.12))));
			}
		}
		if (hotelHigh > 0 && day.equals(end)) {
			purchase(travel, day, "Hotel", money(BigDecimal.valueOf(nights * (hotelLow + random.nextInt(hotelHigh - hotelLow)))));
		}
	}

	private void health(LocalDate day) {
		if (nextCare == null) {
			nextCare = day.plusDays(20);
		}
		if (!day.isBefore(nextCare)) {
			boolean visit = random.nextDouble() < 0.3;
			String merchant = visit ? "Clinic" : "Pharmacy";
			BigDecimal amount = money(BigDecimal.valueOf(visit ? 120 + random.nextInt(140) : 15 + random.nextInt(45)));
			move(care, hsa, day, merchant, amount, merchants.get(merchant));
			nextCare = day.plusDays(30 + random.nextInt(40));
		}
	}

	private void purchase(Account expense, LocalDate day, String merchant, BigDecimal amount) {
		move(expense, card, day, merchant, amount, merchants.get(merchant));
	}

	private static BigDecimal rent(LocalDate day) {
		return new BigDecimal(switch (day.getYear()) { case 2024 -> "2350.00"; case 2025 -> "2450.00"; default -> "2575.00"; });
	}

	private void banking(LocalDate day) {
		if (day.getDayOfMonth() == 1) {
			move(rent, checking, day, "Rent", rent(day), merchants.get("Landlord"));
		}
		if (day.getDayOfMonth() == 28 && balance(checking).compareTo(new BigDecimal("9000")) > 0) {
			BigDecimal excess = balance(checking).subtract(new BigDecimal("6000")).setScale(-2, RoundingMode.DOWN).setScale(2);
			move(savings, checking, day, "Transfer to savings", excess, bankActor);
		}
		if (day.getDayOfMonth() == 15) {
			BigDecimal owed = cardClosing.get(YearMonth.from(day).minusMonths(1)).negate();
			if (owed.signum() > 0) {
				move(card, checking, day, "Credit card payment", owed, bankActor);
				cardPayments.add(owed);
			}
		}
		if (day.equals(YearMonth.from(day).atEndOfMonth())) {
			BigDecimal rate = new BigDecimal(switch (day.getYear()) { case 2024 -> "0.045"; case 2025 -> "0.040"; default -> "0.036"; });
			BigDecimal earned = money(balance(savings).multiply(rate).divide(BigDecimal.valueOf(12), 6, RoundingMode.HALF_EVEN));
			move(savings, interest, day, "Interest", earned, bankActor);
		}
	}

	private void investing(LocalDate day) {
		if (day.getDayOfMonth() == 10 && day.getMonthValue() % 3 == 1) {
			BigDecimal amount = new BigDecimal(switch (day.getYear()) { case 2024 -> "6000.00"; case 2025 -> "7000.00"; default -> "8000.00"; });
			LocalDate transfer = businessDay(day);
			move(brokerage, savings, transfer, "Transfer from savings", amount, brokerActor);
			LocalDate trade = businessDay(transfer.plusDays(2));
			buy(trade, voo, amount.multiply(new BigDecimal("0.60")));
			buy(trade, cost, amount.multiply(new BigDecimal("0.40")));
		}
		if (day.equals(YearMonth.from(day).atEndOfMonth()) && day.getMonthValue() % 3 == 0) {
			BigDecimal change = money(balance(retirement).multiply(BigDecimal.valueOf(0.022 + 0.06 * gaussian())));
			move(retirement, gains, day, "Market change", change, planActor);
		}
	}

	private void buy(LocalDate day, Commodity security, BigDecimal budget) {
		BigDecimal price = security.getConversion(usd, day).getBuy().multiply(BigDecimal.valueOf(1 + 0.012 * gaussian())).setScale(2, RoundingMode.HALF_EVEN);
		BigDecimal shares = budget.divide(price, 4, RoundingMode.DOWN);
		BigDecimal paid = money(shares.multiply(price));
		String name = "Buy " + security.getCode();
		Transaction cash = leg(brokerage, day, name, paid.negate(), brokerActor);
		Transaction bought = leg(brokerage, day, name, shares, security, brokerActor);
		bought.setDocumentation(shares.toPlainString() + " shares at $" + price.toPlainString());
		AccountingSupport.correspond(cash, bought);
		AccountingSupport.correspond(cash, leg(trading, day, name, paid, brokerActor));
		AccountingSupport.correspond(cash, leg(trading, day, name, shares.negate(), security, brokerActor));
	}

	private static LocalDate businessDay(LocalDate day) {
		LocalDate ret = day;
		while (ret.getDayOfWeek() == DayOfWeek.SATURDAY || ret.getDayOfWeek() == DayOfWeek.SUNDAY) {
			ret = ret.plusDays(1);
		}
		return ret;
	}

	// --- Forecast ------------------------------------------------------------------------------

	/**
	 * Entries at future dates on checking, single-legged, dated relative to the start of the
	 * forecast: paychecks and the rent are scheduled, since they are known; card payments and
	 * utilities are estimated from what happened before. The forecast is a composite assertion that
	 * states no balance: its occupancy says when it starts, and its date when it ends.
	 */
	private void forecast() {
		LocalDate start = AS_OF.plusDays(1);
		CompositeAssertion forecast = factory.createCompositeAssertion();
		forecast.setName("Forecast");
		forecast.setDocumentation("""
				What checking expects until the end of March 2027: paychecks as the last one and the \
				rent are scheduled; card payments as the average of the last six, and utilities as a \
				year ago, are estimated.""");
		AccountingSupport.span(forecast, calendar, start, null);
		forecast.setDate(FORECAST_END);
		enter(forecast, open, AS_OF);
		checking.getEntries().add(forecast);

		BigDecimal cardEstimate = money(AccountingSupport.sum(cardPayments.subList(cardPayments.size() - 6, cardPayments.size())).divide(BigDecimal.valueOf(6), 2, RoundingMode.HALF_EVEN));
		for (LocalDate day = start; !day.isAfter(FORECAST_END); day = day.plusDays(1)) {
			if (isPayday(day)) {
				future(forecast, start, day, "Direct deposit", lastDeposit, employerActor, scheduled);
			}
			if (day.getDayOfMonth() == 1) {
				future(forecast, start, day, "Rent", rent(day).negate(), merchants.get("Landlord"), scheduled);
			}
			if (day.getDayOfMonth() == 15) {
				future(forecast, start, day, "Credit card payment", cardEstimate.negate(), bankActor, estimated);
			}
			if (day.getDayOfMonth() == 18) {
				future(forecast, start, day, "City Power", lastYear(power, day).negate(), merchants.get("City Power"), estimated);
			}
			if (day.getDayOfMonth() == 22) {
				future(forecast, start, day, "City Water", lastYear(water, day).negate(), merchants.get("City Water"), estimated);
			}
		}
	}

	private void future(CompositeAssertion forecast, LocalDate start, LocalDate day, String name, BigDecimal amount, Actor counterparty, Stage stage) {
		Transaction transaction = factory.createTransaction();
		transaction.setName(name);
		transaction.setAmount(amount);
		transaction.setCounterparty(counterparty);
		AccountingSupport.date(transaction, calendar, java.time.Period.between(start, day).toString()); // An occupancy relative to the start of the forecast, not a date
		forecast.getEntries().add(transaction);
		enter(transaction, stage, AS_OF);
	}

	private BigDecimal lastYear(Account account, LocalDate day) {
		YearMonth month = YearMonth.from(day).minusYears(1);
		for (Entry entry: account.getAllEntries()) {
			if (entry instanceof Transaction transaction && YearMonth.from(transaction.getEffectiveDate()).equals(month)) {
				return transaction.getAmount();
			}
		}
		return BigDecimal.ZERO;
	}

	// --- Statements and periods ----------------------------------------------------------------

	/**
	 * Moves entries from the accounts into statements and periods, up to the last statement, as
	 * the owner does when a statement arrives or a month is over. A statement states its closing
	 * balance and contains its opening balance, and it names the source it came from. Years,
	 * quarters and months state nothing.
	 */
	private void file() {
		statements(checking, bankSources, "CHK", false);
		statements(savings, bankSources, "SAV", false);
		statements(card, bankSources, "CC", false);
		statements(hsa, hsaSources, "HSA", false);
		statements(brokerage, brokerSources, "BRK", false);
		statements(retirement, planSources, "401K", true);
		for (Account account: List.of(employer, interest, gains, rent, groceries, gas, gym, massage, power, water, travel, taxes, insurance, care, openingBalances, trading)) {
			periods(account);
		}
		downloads();
	}

	private void statements(Account account, SourceGroup sources, String prefix, boolean quarterly) {
		Map<Commodity, BigDecimal> balances = new LinkedHashMap<>();
		Map<Integer, CompositeAssertion> years = new LinkedHashMap<>();
		for (YearMonth month = YearMonth.from(START); !month.atEndOfMonth().isAfter(LAST_STATEMENT); month = month.plusMonths(quarterly ? 3 : 1)) {
			LocalDate start = month.atDay(1);
			LocalDate end = (quarterly ? month.plusMonths(2) : month).atEndOfMonth();
			if (end.isAfter(LAST_STATEMENT)) {
				break;
			}
			CompositeAssertion year = years.computeIfAbsent(start.getYear(), y -> year(account, y));
			Statement statement = factory.createStatement();
			statement.setName(quarterly ? "Q" + ((start.getMonthValue() - 1) / 3 + 1) : monthName(month));
			statement.setNumber(prefix + "-" + (quarterly ? start.getYear() + "-Q" + ((start.getMonthValue() - 1) / 3 + 1) : month));
			statement.setDate(end);
			stage(statement, end);
			year.getEntries().add(statement);

			Source source = factory.createSource();
			source.setName(account.getName() + " statement " + statement.getNumber());
			source.setId(slug(statement.getNumber()));
			source.setFormat("PDF");
			source.setLocation(slug(sources.getName()) + "/" + slug(account.getName()) + "/" + statement.getNumber() + ".pdf");
			source.setImportedAt(Date.from(end.plusDays(3).atStartOfDay(ZoneOffset.UTC).toInstant()));
			sources.getSources().add(source);
			statement.setSource(source);

			Commodity commodity = account.getDefaultCommodity();
			statement.getEntries().add(assertion("Opening balance", start.minusDays(1), balances.getOrDefault(commodity, BigDecimal.ZERO), source, end));
			for (Entry entry: take(account, start, end)) {
				statement.getEntries().add(entry);
				entry.setSource(source);
				if (entry instanceof Transaction transaction) {
					for (Transaction leg: transaction.getLegs()) {
						if (leg.getSource() == null) {
							leg.setSource(source);
						}
					}
					balances.merge(transaction.getEffectiveCommodity(), transaction.getEffectiveAmount(), BigDecimal::add);
				}
			}
			BigDecimal closing = balances.getOrDefault(commodity, BigDecimal.ZERO);
			if (account == checking && month.equals(YearMonth.from(LAST_STATEMENT))) {
				closing = closing.subtract(UNRECORDED_FEE); // What the bank says, and the ledger does not know why
			}
			statement.setBalance(closing);
		}
	}

	private CompositeAssertion year(Account account, int year) {
		CompositeAssertion period = period(String.valueOf(year), LocalDate.of(year, 1, 1), LocalDate.of(year, 12, 31));
		boolean over = !LocalDate.of(year, 12, 31).isAfter(LAST_STATEMENT);
		enter(period, over ? closed : open, over ? LocalDate.of(year + 1, 1, 10) : LocalDate.of(year, 1, 1));
		account.getEntries().add(period);
		return period;
	}

	/** A period that states no balance: its occupancy says when it starts, and its date when it ends. */
	private CompositeAssertion period(String name, LocalDate start, LocalDate end) {
		CompositeAssertion period = factory.createCompositeAssertion();
		period.setName(name);
		AccountingSupport.span(period, calendar, start, null);
		period.setDate(end);
		return period;
	}

	/** An assertion of a balance at the end of a day, staged as the statement it is in. */
	private Assertion assertion(String name, LocalDate date, BigDecimal balance, Source source, LocalDate statementEnd) {
		Assertion assertion = factory.createAssertion();
		assertion.setName(name);
		assertion.setBalance(balance);
		assertion.setSource(source);
		assertion.setDate(date);
		stage(assertion, statementEnd);
		return assertion;
	}

	/** Years, quarters and months of an account without statements, up to the last closed month. */
	private void periods(Account account) {
		Map<Integer, CompositeAssertion> years = new LinkedHashMap<>();
		Map<String, CompositeAssertion> quarters = new LinkedHashMap<>();
		for (YearMonth month = YearMonth.from(START); !month.atEndOfMonth().isAfter(LAST_STATEMENT); month = month.plusMonths(1)) {
			List<Entry> entries = take(account, month.atDay(1), month.atEndOfMonth());
			if (entries.isEmpty()) {
				continue;
			}
			CompositeAssertion year = years.computeIfAbsent(month.getYear(), y -> year(account, y));
			int q = (month.getMonthValue() - 1) / 3 + 1;
			YearMonth qStart = YearMonth.of(month.getYear(), (q - 1) * 3 + 1);
			CompositeAssertion quarter = quarters.computeIfAbsent(month.getYear() + "-Q" + q, key -> {
				LocalDate end = qStart.plusMonths(2).atEndOfMonth();
				CompositeAssertion period = period("Q" + q, qStart.atDay(1), end);
				enter(period, end.isAfter(LAST_STATEMENT) ? open : closed, end.isAfter(LAST_STATEMENT) ? AS_OF : end.plusDays(7));
				year.getEntries().add(period);
				return period;
			});
			CompositeAssertion period = period(monthName(month), month.atDay(1), month.atEndOfMonth());
			enter(period, closed, month.atEndOfMonth().plusDays(7));
			period.getEntries().addAll(entries);
			quarter.getEntries().add(period);
		}
	}

	/** Current entries get the download they came from. */
	private void downloads() {
		Map<SourceGroup, Source> downloads = new HashMap<>();
		for (Account account: List.of(checking, savings, card, hsa, brokerage, retirement)) {
			SourceGroup group = account == brokerage ? brokerSources : account == retirement ? planSources : account == hsa ? hsaSources : bankSources;
			Source download = downloads.computeIfAbsent(group, g -> {
				Source source = factory.createSource();
				source.setName(g.getName() + " download " + AS_OF);
				source.setId(slug(source.getName()));
				source.setFormat("OFX");
				source.setLocation(slug(g.getName()) + "/download-" + AS_OF + ".ofx");
				source.setImportedAt(Date.from(AS_OF.atStartOfDay(ZoneOffset.UTC).toInstant()));
				g.getSources().add(source);
				return source;
			});
			for (Entry entry: account.getEntries()) {
				if (entry instanceof EntryContainer) {
					continue; // Years and statements
				}
				entry.setSource(download);
				if (entry instanceof Transaction transaction) {
					for (Transaction leg: transaction.getLegs()) {
						if (leg.getSource() == null) {
							leg.setSource(download);
						}
					}
				}
			}
		}
	}

	/** Takes the current entries of an account dated within a span out of it, by date. Not the years and statements in it. */
	private static List<Entry> take(Account account, LocalDate start, LocalDate end) {
		List<Entry> ret = new ArrayList<>();
		for (Entry entry: account.getEntries()) {
			LocalDate date = entry.getDate();
			if (!(entry instanceof EntryContainer) && date != null && !date.isBefore(start) && !date.isAfter(end)) {
				ret.add(entry);
			}
		}
		ret.sort(Comparator.comparing(Entry::getDate));
		account.getEntries().removeAll(ret);
		return ret;
	}

	// --- Numbers -------------------------------------------------------------------------------

	private double gaussian() {
		return Math.clamp(random.nextGaussian(), -2.5, 2.5);
	}

	private double noise(double spread) {
		return Math.max(0.2, 1 + spread * gaussian());
	}

	private static BigDecimal money(BigDecimal amount) {
		return amount.setScale(2, RoundingMode.HALF_EVEN);
	}

	static String monthName(YearMonth month) {
		return month.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
	}

	/** A name as a segment of a path or a file name: lower case, letters and digits, dashes between. */
	public static String slug(String name) {
		return KeySupport.slug(name);
	}

	/** Accounts of a catalog and below it, depth first. */
	static List<Account> accounts(org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog catalog) {
		List<Account> ret = new ArrayList<>();
		for (AbstractAccount account: catalog.getAccounts()) {
			if (account instanceof Account a) {
				ret.add(a);
				ret.addAll(accounts(a));
			}
		}
		return ret;
	}

	static BigDecimal percent(BigDecimal part, BigDecimal whole) {
		return whole.signum() == 0 ? BigDecimal.ZERO : part.multiply(HUNDRED).divide(whole, 1, RoundingMode.HALF_EVEN);
	}

}
