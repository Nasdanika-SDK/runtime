package org.nasdanika.sdk.runtime.tests.accounting;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountReference;
import org.nasdanika.sdk.runtime.models.core.accounting.Assertion;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityGroup;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityReference;
import org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion;
import org.nasdanika.sdk.runtime.models.core.accounting.CompositeTransaction;
import org.nasdanika.sdk.runtime.models.core.accounting.Conversion;
import org.nasdanika.sdk.runtime.models.core.accounting.Entry;
import org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance;
import org.nasdanika.sdk.runtime.models.core.accounting.Statement;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator;
import org.nasdanika.sdk.runtime.models.core.kind.AbstractKind;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.widget.Badge;
import org.nasdanika.sdk.runtime.widget.ItemList;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Text;
import org.nasdanika.sdk.runtime.widget.Variant;
import org.nasdanika.sdk.runtime.widget.Widget;

/**
 * The views of a ledger in the explorer: the ledger with its net worth and cash flow, an account
 * with its balances, months, periods and current entries, a statement that reconciles or does
 * not, a transaction with its legs and formula, and a commodity with its prices. They name no
 * format: they ask for kinds, so the view in the terminal is also a page of Markdown, a report.
 *
 * @param <C> The type of the context the views render into
 */
public final class LedgerViews<C> {

	/** The widest bar of a chart, in characters. */
	private static final int BAR = 28;

	private final Text<C> text;
	private final Section<C> section;
	private final ItemList<C> list;
	private final Table<C> table;
	private final Badge<C> badge;
	private final LocalDate asOf;

	/**
	 * @param asOf Today: balances are as of this day, and later entries are a forecast
	 */
	public LedgerViews(Kinds<C> kinds, LocalDate asOf) {
		text = kinds.require(Text.class);
		section = kinds.require(Section.class);
		list = kinds.require(ItemList.class);
		table = kinds.require(Table.class);
		badge = kinds.require(Badge.class);
		this.asOf = asOf;
	}

	/** The view of what is at a path of a {@link LedgerVolume}. */
	public Widget<?, C> view(Object content) {
		return switch (content) {
			case Ledger ledger -> ledger(ledger);
			case Account account -> account(account);
			case AccountReference reference -> section.section(text.text(reference.getName()), List.of(
					text.text("Refers to " + path(reference.getTarget())),
					account(reference.getTarget())));
			case CompositeAssertion period -> period(period);
			case Transaction transaction -> transaction(transaction);
			case Assertion assertion -> assertion(assertion);
			case Commodity commodity -> commodity(commodity);
			case CommodityReference reference -> commodity(reference.getTarget());
			case CommodityGroup group -> commodities(group.getName(), group.getCommodities());
			case LedgerVolume.Folder folder -> commodities(folder.name(), folder.elements());
			default -> text.text("No view for " + content);
		};
	}

	// --- Ledger --------------------------------------------------------------------------------

	private Widget<?, C> ledger(Ledger ledger) {
		Commodity currency = ledger.getCurrency();
		Amounts amounts = new Amounts();
		List<Widget<?, C>> body = new ArrayList<>();
		documentation(ledger, body);
		BigDecimal netWorth = BigDecimal.ZERO;
		List<Account> top = new ArrayList<>();
		for (AbstractAccount account: ledger.getAccounts()) {
			Account a = AccountingSupport.resolve(account);
			top.add(a);
			if (isKind(a, "Asset")) {
				BigDecimal value = amounts.value(a, currency, asOf);
				netWorth = netWorth.add(value == null ? BigDecimal.ZERO : value);
			}
		}
		body.add(list.list(false, List.of(
				text.text("As of " + asOf),
				text.text("Net worth: " + money(netWorth, currency) + " (assets and investments, at market value)"))));

		body.add(section.section(text.text("Accounts"), List.of(table(top, List.of(
				column("Account", Account::getName, 3),
				amount("Value", account -> money(AccountingSupport.display(account, amounts.value(account, currency, asOf)), currency), 2),
				column("Kind", LedgerViews::kinds, 2))))));

		Account income = find(top, "Income");
		Account expenses = find(top, "Expense");
		if (income != null && expenses != null) {
			body.add(section.section(text.text("Cash flow, the last 12 months"), List.of(cashFlow(amounts, income, expenses, currency))));
		}

		List<Commodity> commodities = new ArrayList<>();
		collect(ledger.getCommodities(), commodities);
		body.add(section.section(text.text("Commodities"), List.of(prices(commodities, currency))));
		return section.section(text.text(ledger.getName()), body);
	}

	private Widget<?, C> cashFlow(Amounts amounts, Account income, Account expenses, Commodity currency) {
		YearMonth last = YearMonth.from(asOf);
		Map<YearMonth, BigDecimal> in = amounts.monthly(income, currency);
		Map<YearMonth, BigDecimal> out = amounts.monthly(expenses, currency);
		List<YearMonth> months = new ArrayList<>();
		for (YearMonth month = last.minusMonths(11); !month.isAfter(last); month = month.plusMonths(1)) {
			months.add(month);
		}
		BigDecimal max = BigDecimal.ONE;
		for (YearMonth month: months) {
			max = max.max(in.getOrDefault(month, BigDecimal.ZERO).negate().abs()).max(out.getOrDefault(month, BigDecimal.ZERO).abs());
		}
		BigDecimal scale = max;
		return table(months, List.of(
				column("Month", month -> month + (month.equals(last) ? " to date" : ""), 3),
				amount("Income", month -> money(in.getOrDefault(month, BigDecimal.ZERO).negate(), currency), 2),
				amount("Expenses", month -> money(out.getOrDefault(month, BigDecimal.ZERO), currency), 2),
				amount("Saved", month -> money(in.getOrDefault(month, BigDecimal.ZERO).negate().subtract(out.getOrDefault(month, BigDecimal.ZERO)), currency), 2),
				column("", month -> bar(out.getOrDefault(month, BigDecimal.ZERO), scale), 4)));
	}

	// --- Accounts ------------------------------------------------------------------------------

	private Widget<?, C> account(Account account) {
		Ledger ledger = account.getLedger();
		Commodity currency = ledger == null ? account.getDefaultCommodity() : ledger.getCurrency();
		Amounts amounts = new Amounts();
		List<Widget<?, C>> body = new ArrayList<>();
		documentation(account, body);

		List<Widget<?, C>> facts = new ArrayList<>();
		String kinds = kinds(account);
		if (!kinds.isEmpty()) {
			facts.add(text.text("Kind: " + kinds));
		}
		facts.add(text.text("Normal balance: " + account.getEffectiveNormalBalance().getName().toLowerCase(Locale.ROOT)
				+ (account.getEffectiveNormalBalance() == NormalBalance.CREDIT ? ", shown with the sign reversed" : "")));
		String owners = owners(account);
		if (!owners.isEmpty()) {
			facts.add(text.text("Owner: " + owners));
		}
		LocalDate since = AccountingSupport.getOccupancyStart(account);
		if (since != null) {
			facts.add(text.text("Open since " + since));
		}
		file(account, facts);
		body.add(list.list(false, facts));

		Map<Commodity, BigDecimal> balances = amounts.balances(account, asOf);
		List<Commodity> held = AccountingSupport.held(balances);
		if (!held.isEmpty()) {
			body.add(section.section(text.text("Balance on " + asOf), List.of(table(held, List.of(
					column("Commodity", commodity -> commodity.getCode(), 2),
					amount("Balance", commodity -> money(AccountingSupport.display(account, balances.get(commodity)), commodity), 2),
					amount("Value", commodity -> money(AccountingSupport.display(account, commodity.convert(balances.get(commodity), currency, asOf)), currency), 2))))));
		}
		LocalDate horizon = amounts.last(account);
		if (horizon != null && horizon.isAfter(asOf)) {
			body.add(text.text("Projected on " + horizon + ": " + money(AccountingSupport.display(account, amounts.value(account, currency, horizon)), currency)
					+ ", with the scheduled and estimated entries"));
		}

		List<Account> children = new ArrayList<>();
		for (AbstractAccount child: account.getAccounts()) {
			children.add(AccountingSupport.resolve(child));
		}
		if (!children.isEmpty()) {
			BigDecimal total = AccountingSupport.display(account, amounts.value(account, currency, asOf));
			body.add(section.section(text.text("Accounts"), List.of(table(children, List.of(
					column("Account", Account::getName, 3),
					amount("Value", child -> money(AccountingSupport.display(account, amounts.value(child, currency, asOf)), currency), 2),
					amount("Share", child -> share(AccountingSupport.display(account, amounts.value(child, currency, asOf)), total), 1))))));
		}

		body.add(section.section(text.text("By month"), List.of(months(account, amounts, currency))));

		List<CompositeAssertion> periods = periods(account);
		if (!periods.isEmpty()) {
			body.add(section.section(text.text("Periods"), List.of(periods(periods, amounts))));
		}
		List<Entry> current = others(account);
		if (!current.isEmpty()) {
			body.add(section.section(text.text("Current entries"), List.of(entries(current, amounts))));
		}
		return section.section(text.text(path(account)), body);
	}

	/**
	 * A chart of months: the change in each month and the balance at its end, with a bar of the
	 * balance for an account that is an asset or a liability, and of the change for the others,
	 * such as groceries. Months after today are a forecast.
	 */
	private Widget<?, C> months(Account account, Amounts amounts, Commodity currency) {
		Map<YearMonth, BigDecimal> changes = amounts.monthly(account, currency);
		if (changes.isEmpty()) {
			return text.text("No entries");
		}
		boolean balanceSheet = isKind(account, "Asset") || isKind(account, "Liability");
		List<YearMonth> months = new ArrayList<>();
		for (YearMonth month = changes.keySet().iterator().next(); !month.isAfter(((TreeMap<YearMonth, BigDecimal>) changes).lastKey()); month = month.plusMonths(1)) {
			months.add(month);
		}
		// The change of an asset or a liability is that of its value, so that shares that go up count;
		// that of an expense or an income is what was booked in the month
		Map<YearMonth, BigDecimal> ends = new LinkedHashMap<>();
		Map<YearMonth, BigDecimal> change = new LinkedHashMap<>();
		BigDecimal previous = AccountingSupport.display(account, amounts.value(account, currency, months.getFirst().atDay(1).minusDays(1)));
		BigDecimal max = BigDecimal.ONE;
		for (YearMonth month: months) {
			BigDecimal end = AccountingSupport.display(account, amounts.value(account, currency, month.atEndOfMonth()));
			ends.put(month, end);
			change.put(month, balanceSheet ? end.subtract(previous) : AccountingSupport.display(account, changes.getOrDefault(month, BigDecimal.ZERO)));
			previous = end;
			max = max.max((balanceSheet ? end : change.get(month)).abs());
		}
		BigDecimal scale = max;
		YearMonth now = YearMonth.from(asOf);
		return table(months, List.of(
				column("Month", month -> month + (month.isAfter(now) ? " forecast" : month.equals(now) ? " to date" : ""), 3),
				amount("Change", month -> money(change.get(month), currency), 2),
				amount("Balance", month -> money(ends.get(month), currency), 2),
				column("", month -> bar(balanceSheet ? ends.get(month) : change.get(month), scale), 4)));
	}

	/** The composite assertions among the entries of a container: years, statements, months, a forecast. */
	private static List<CompositeAssertion> periods(EntryContainer container) {
		List<CompositeAssertion> ret = new ArrayList<>();
		for (Entry entry: container.getEntries()) {
			if (entry instanceof CompositeAssertion period) {
				ret.add(period);
			}
		}
		return ret;
	}

	/** The entries of a container that are not periods. */
	private static List<Entry> others(EntryContainer container) {
		List<Entry> ret = new ArrayList<>();
		for (Entry entry: container.getEntries()) {
			if (!(entry instanceof CompositeAssertion)) {
				ret.add(entry);
			}
		}
		return ret;
	}

	private Widget<?, C> periods(List<CompositeAssertion> periods, Amounts amounts) {
		return table(periods, List.of(
				column("Period", CompositeAssertion::getName, 2),
				column("From", period -> String.valueOf(period.getStart()), 2),
				column("To", period -> String.valueOf(period.getEffectiveDate()), 2),
				badge("Stage", period -> name(period.getStage()), period -> variant(period.getStage()), 2),
				amount("Transactions", period -> String.valueOf(AccountingSupport.booked(period).size()), 2),
				badge("Check", LedgerViews::check, period -> check(period).isEmpty() ? null : check(period).equals("Reconciles") ? Variant.SUCCESS : Variant.DANGER, 3)));
	}

	/** Whether a period and the periods in it reconcile, as far as they have opening and closing balances. */
	private static String check(CompositeAssertion period) {
		BigDecimal discrepancy = period.getDiscrepancy();
		if (discrepancy != null) {
			return discrepancy.signum() == 0 ? "Reconciles" : "Off by " + discrepancy.toPlainString();
		}
		int off = 0;
		int checked = 0;
		for (CompositeAssertion child: periods(period)) {
			String check = check(child);
			if (!check.isEmpty()) {
				++checked;
				if (!check.equals("Reconciles")) {
					++off;
				}
			}
		}
		return checked == 0 ? "" : off == 0 ? "Reconciles" : off + " of " + checked + " off";
	}

	// --- Periods -------------------------------------------------------------------------------

	private Widget<?, C> period(CompositeAssertion period) {
		Amounts amounts = new Amounts();
		List<Widget<?, C>> body = new ArrayList<>();
		documentation(period, body);
		List<Widget<?, C>> facts = new ArrayList<>();
		if (period instanceof Statement statement) {
			facts.add(text.text("Statement " + statement.getNumber() + (statement.getSource() == null ? "" : ", from " + statement.getSource().getLocation())));
		}
		facts.add(text.text(period.getStart() + " to " + period.getEffectiveDate()));
		facts.add(stageFact(period.getSojourns()));
		file(period, facts);
		body.add(list.list(false, facts));

		Assertion opening = period.getOpening();
		BigDecimal closing = period.getEffectiveBalance();
		if (opening != null && closing != null) {
			Commodity commodity = opening.getEffectiveCommodity();
			BigDecimal debits = BigDecimal.ZERO;
			BigDecimal credits = BigDecimal.ZERO;
			for (Transaction transaction: AccountingSupport.booked(period)) {
				if (commodity.equals(transaction.getEffectiveCommodity())) {
					BigDecimal amount = amounts.amount(transaction);
					if (amount.signum() > 0) {
						debits = debits.add(amount);
					} else {
						credits = credits.add(amount);
					}
				}
			}
			BigDecimal discrepancy = period.getDiscrepancy();
			List<String[]> rows = List.of(
					new String[] { "Opening balance", money(opening.getEffectiveBalance(), commodity) },
					new String[] { "Debits", money(debits, commodity) },
					new String[] { "Credits", money(credits, commodity) },
					new String[] { "Closing balance", money(closing, commodity) });
			body.add(section.section(text.text("Balances"), List.of(
					table(rows, List.of(column("", row -> row[0], 2), amount("Amount", row -> row[1], 2), column("", row -> "", 3))),
					discrepancy.signum() == 0
							? badge.badge("Reconciles: the opening balance and the transactions add up to the closing balance", Variant.SUCCESS)
							: badge.badge("Does not reconcile: the closing balance is off by " + money(discrepancy, commodity) + " from the opening balance and the transactions", Variant.DANGER))));
		}
		List<CompositeAssertion> periods = periods(period);
		if (!periods.isEmpty()) {
			body.add(section.section(text.text("Periods"), List.of(periods(periods, amounts))));
		}
		List<Entry> entries = others(period);
		if (!entries.isEmpty()) {
			body.add(section.section(text.text("Entries"), List.of(entries(entries, amounts))));
		}
		return section.section(text.text(path(period)), body);
	}

	/** Entries by date: the amount of a transaction, and the balance of an assertion, such as an opening balance. */
	private Widget<?, C> entries(List<Entry> entries, Amounts amounts) {
		List<Entry> sorted = new ArrayList<>(entries);
		sorted.sort(Comparator.comparing(Entry::getEffectiveDate, Comparator.nullsLast(Comparator.naturalOrder())));
		return table(sorted, List.of(
				column("Date", entry -> String.valueOf(entry.getEffectiveDate()), 2),
				column("Entry", entry -> entry.getName() + (entry instanceof Transaction t && t.getAmountEvaluator() != null ? " =" : ""), 4),
				column("Counterparty", entry -> actor(entry.getCounterparty()), 3),
				amount("Amount", entry -> entry instanceof Transaction t ? money(amounts.amount(t), t.getEffectiveCommodity())
						: entry instanceof Assertion a ? money(a.getEffectiveBalance(), a.getEffectiveCommodity()) : "", 3),
				badge("Stage", entry -> name(entry.getStage()), entry -> variant(entry.getStage()), 2)));
	}

	// --- Entries -------------------------------------------------------------------------------

	private Widget<?, C> transaction(Transaction transaction) {
		Amounts amounts = new Amounts();
		Commodity commodity = transaction.getEffectiveCommodity();
		BigDecimal amount = amounts.amount(transaction);
		List<Widget<?, C>> body = new ArrayList<>();
		documentation(transaction, body);
		List<Widget<?, C>> facts = new ArrayList<>();
		facts.add(text.text("Account: " + path(transaction.getAccount())));
		facts.add(text.text("Amount: " + money(amount, commodity) + (amount == null ? "" : amount.signum() >= 0 ? ", a debit" : ", a credit")));
		if (transaction.getAmountEvaluator() instanceof ScriptEvaluator formula) {
			facts.add(text.text("Formula, " + formula.getLanguage() + ": " + formula.getScript()));
		}
		facts.add(text.text("Date: " + transaction.getEffectiveDate() + written(transaction)));
		facts.add(stageFact(transaction.getSojourns()));
		if (transaction.getCounterparty() != null) {
			facts.add(text.text("Counterparty: " + actor(transaction.getCounterparty())));
		}
		if (transaction.getSource() != null) {
			facts.add(text.text("Source: " + transaction.getSource().getName()));
		}
		file(transaction, facts);
		body.add(list.list(false, facts));

		if (transaction instanceof CompositeTransaction composite && !composite.getEntries().isEmpty()) {
			body.add(section.section(text.text("Parts"), List.of(entries(composite.getEntries(), amounts))));
			BigDecimal discrepancy = composite.getDiscrepancy();
			if (discrepancy != null) {
				body.add(discrepancy.signum() == 0
						? badge.badge("The parts add up to the amount", Variant.SUCCESS)
						: badge.badge("The parts are off by " + money(discrepancy, commodity) + " from the amount", Variant.DANGER));
			}
		}
		List<Transaction> legs = transaction.getLegs();
		if (legs.size() == 1) {
			body.add(badge.badge("A single leg: the other side is not assigned yet", Variant.WARNING));
		} else {
			body.add(section.section(text.text("Legs"), List.of(table(legs, List.of(
					column("", leg -> leg == transaction ? ">" : "", 1),
					column("Account", leg -> path(leg.getAccount()), 6),
					column("Leg", leg -> leg.getName() + (leg.getAmountEvaluator() != null ? " =" : ""), 4),
					amount("Amount", leg -> money(amounts.amount(leg), leg.getEffectiveCommodity()), 3))))));
			Map<Commodity, BigDecimal> imbalance = new LinkedHashMap<>();
			for (Transaction leg: legs) {
				imbalance.merge(leg.getEffectiveCommodity(), amounts.amount(leg), BigDecimal::add);
			}
			List<Commodity> off = AccountingSupport.held(imbalance);
			if (off.isEmpty()) {
				body.add(badge.badge("Balanced: the legs add up to zero in each commodity", Variant.SUCCESS));
			} else if (off.size() == 2) {
				Commodity paid = imbalance.get(off.get(0)).signum() < 0 ? off.get(0) : off.get(1);
				Commodity got = paid == off.get(0) ? off.get(1) : off.get(0);
				BigDecimal price = imbalance.get(paid).negate().divide(imbalance.get(got), paid.getFractionDigits(), RoundingMode.HALF_EVEN);
				body.add(badge.badge("An exchange: " + money(imbalance.get(paid).negate(), paid) + " for " + money(imbalance.get(got), got) + ", "
						+ money(price, paid) + " a unit", Variant.INFO));
			} else {
				body.add(badge.badge("Unbalanced by " + off.stream().map(c -> money(imbalance.get(c), c)).toList(), Variant.DANGER));
			}
		}
		return section.section(text.text(transaction.getEffectiveDate() + " " + transaction.getName()), body);
	}

	private Widget<?, C> assertion(Assertion assertion) {
		List<Widget<?, C>> body = new ArrayList<>();
		documentation(assertion, body);
		Commodity commodity = assertion.getEffectiveCommodity();
		Account account = assertion.getAccount();
		LocalDate date = assertion.getEffectiveDate();
		BigDecimal ledger = account == null || date == null ? null : account.balance(commodity, date);
		List<Widget<?, C>> facts = new ArrayList<>();
		facts.add(text.text("Account: " + path(account)));
		facts.add(text.text("Balance: " + money(assertion.getEffectiveBalance(), commodity) + " at the end of the day"));
		facts.add(text.text("The ledger: " + money(ledger, commodity)));
		facts.add(stageFact(assertion.getSojourns()));
		file(assertion, facts);
		body.add(list.list(false, facts));
		return section.section(text.text(date + " " + assertion.getName()), body);
	}

	// --- Commodities ---------------------------------------------------------------------------

	private Widget<?, C> commodity(Commodity commodity) {
		List<Widget<?, C>> body = new ArrayList<>();
		documentation(commodity, body);
		List<Widget<?, C>> facts = new ArrayList<>();
		facts.add(text.text("Code: " + commodity.getCode()));
		facts.add(text.text("Digits after the point: " + commodity.getFractionDigits()));
		file(commodity, facts);
		body.add(list.list(false, facts));
		if (!commodity.getConversions().isEmpty()) {
			List<Conversion> conversions = new ArrayList<>(commodity.getConversions());
			conversions.sort(Comparator.comparing(Conversion::getEffectiveDate, Comparator.nullsFirst(Comparator.naturalOrder())).reversed());
			body.add(section.section(text.text("Conversions, the latest first"), List.of(table(conversions, List.of(
					column("Date", conversion -> String.valueOf(conversion.getEffectiveDate()), 2),
					amount("Buy", conversion -> money(conversion.getBuy(), conversion.getTarget()), 2),
					amount("Sell", conversion -> money(conversion.getSell(), conversion.getTarget()), 2),
					column("", conversion -> "", 3))))));
		}
		return section.section(text.text(commodity.getName() + " (" + commodity.getCode() + ")"), body);
	}

	private Widget<?, C> commodities(String name, List<? extends EObject> elements) {
		List<Commodity> commodities = new ArrayList<>();
		collect(elements, commodities);
		Commodity currency = null;
		for (Commodity commodity: commodities) {
			if (commodity.eContainer() != null && commodity.eContainer().eContainer() instanceof Ledger ledger) {
				currency = ledger.getCurrency();
			}
		}
		return section.section(text.text(name), List.of(prices(commodities, currency)));
	}

	private Widget<?, C> prices(List<Commodity> commodities, Commodity currency) {
		return table(commodities, List.of(
				column("Code", Commodity::getCode, 2),
				column("Name", Commodity::getName, 3),
				amount("Price on " + asOf, commodity -> currency == null ? "" : money(commodity.convert(BigDecimal.ONE, currency, asOf), currency), 2)));
	}

	private static void collect(List<? extends EObject> elements, List<Commodity> accumulator) {
		for (EObject element: elements) {
			if (element instanceof Commodity commodity) {
				accumulator.add(commodity);
			} else if (element instanceof CommodityGroup group) {
				collect(group.getCommodities(), accumulator);
			} else if (element instanceof CommodityReference reference && reference.getTarget() != null) {
				accumulator.add(reference.getTarget());
			}
		}
	}

	// --- Pieces --------------------------------------------------------------------------------

	private record Column<T>(String header, Function<T, String> text, Function<T, Variant> variant, int weight, boolean right) {

	}

	private static <T> Column<T> column(String header, Function<T, String> text, int weight) {
		return new Column<>(header, text, null, weight, false);
	}

	/** A column of amounts: right-aligned, as far as its width allows. */
	private static <T> Column<T> amount(String header, Function<T, String> text, int weight) {
		return new Column<>(header, text, null, weight, true);
	}

	private static <T> Column<T> badge(String header, Function<T, String> text, Function<T, Variant> variant, int weight) {
		return new Column<>(header, text, variant, weight, false);
	}

	/**
	 * A table whose cells are computed once. Right-aligned columns are padded to their widest
	 * cell, since a view does not know how wide a column will be.
	 */
	private <T> Widget<?, C> table(List<T> rows, List<Column<T>> columns) {
		List<Table.Column<Integer, C>> ret = new ArrayList<>();
		for (Column<T> column: columns) {
			List<String> cells = new ArrayList<>();
			int width = column.header().length();
			for (T row: rows) {
				String cell = column.text().apply(row);
				cells.add(cell == null ? "" : cell);
				width = Math.max(width, cells.getLast().length());
			}
			int pad = width;
			Function<String, String> align = value -> column.right() ? " ".repeat(Math.max(0, pad - value.length())) + value : value;
			ret.add(new Table.Column<Integer, C>(text.text(align.apply(column.header())), index -> {
				String cell = align.apply(cells.get(index));
				Variant variant = column.variant() == null ? null : column.variant().apply(rows.get(index));
				return variant == null || cells.get(index).isEmpty() ? text.text(cell) : badge.badge(cell, variant);
			}, column.weight()));
		}
		List<Integer> indexes = new ArrayList<>();
		for (int i = 0; i < rows.size(); ++i) {
			indexes.add(i);
		}
		return table.table(ret, Table.Rows.of(indexes));
	}

	private void documentation(org.nasdanika.sdk.runtime.models.core.base.Documented element, List<Widget<?, C>> body) {
		String documentation = element.getDocumentationText();
		if (documentation != null && !documentation.isBlank()) {
			body.add(text.text(documentation.replaceAll("\\s+", " ").trim()));
		}
	}

	private Widget<?, C> stageFact(List<Sojourn> sojourns) {
		for (Sojourn sojourn: sojourns.reversed()) {
			if (sojourn.getEnd() == null && sojourn.getStage() != null) {
				String since = sojourn.getStart() == null ? "" : " since " + sojourn.getStart().toInstant().atZone(ZoneOffset.UTC).toLocalDate();
				return text.text("Stage: " + sojourn.getStage().getName() + since);
			}
		}
		return text.text("Stage: none");
	}

	/** The file an element is kept in, relative to the ledger's, where it has one of its own. */
	private void file(EObject element, List<Widget<?, C>> facts) {
		Resource resource = element.eResource();
		EObject container = element.eContainer();
		if (resource == null || resource.getURI() == null || container != null && container.eResource() == resource) {
			return;
		}
		EObject root = element;
		while (root.eContainer() != null) {
			root = root.eContainer();
		}
		URI base = root.eResource() == null ? null : root.eResource().getURI();
		URI uri = resource.getURI();
		facts.add(text.text("File: " + (base == null ? uri : uri.deresolve(base)).toString()));
	}

	/** How a date is written, where it is not a date but an occupancy relative to the start of the composite entry that contains the entry. */
	private static String written(Entry entry) {
		if (entry.getDate() != null) {
			return "";
		}
		for (Occupancy occupancy: AccountingSupport.current(entry)) {
			for (Extent extent: occupancy.getExtents()) {
				if (extent.getStart() != null && extent.getStart().getValue() != null && extent.getStart().getValue().startsWith("P")) {
					String container = entry.eContainer() instanceof Entry composite ? composite.getName().toLowerCase(Locale.ROOT) : "the account";
					return ", written as " + extent.getStart().getValue() + " from the start of " + container;
				}
			}
		}
		return "";
	}

	private static String name(Stage stage) {
		return stage == null ? "" : stage.getName();
	}

	private static Variant variant(Stage stage) {
		return stage == null ? null : switch (stage.getName()) {
			case "Reconciled", "Closed" -> Variant.SUCCESS;
			case "Reviewed" -> Variant.PRIMARY;
			case "Imported", "Open" -> Variant.WARNING;
			case "Scheduled" -> Variant.INFO;
			case "Estimated" -> Variant.SECONDARY;
			default -> Variant.SECONDARY;
		};
	}

	private static String actor(AbstractActor actor) {
		AbstractActor target = actor instanceof ActorReference reference ? reference.getTarget() : actor;
		return target instanceof org.nasdanika.sdk.runtime.models.core.base.Named named ? named.getName() : target == null ? "" : target.getId();
	}

	private static String owners(Account account) {
		List<String> owners = new ArrayList<>();
		for (Role role: account.getRoles()) {
			if ("Owner".equals(role.getName())) {
				for (RoleAssignment assignment: role.getAssignments()) {
					for (AbstractActor actor: assignment.getActors()) {
						owners.add(actor(actor));
					}
				}
			}
		}
		return String.join(", ", owners);
	}

	/** The names of the kinds of an account and of the accounts above it. */
	private static String kinds(Account account) {
		List<String> names = new ArrayList<>();
		for (EObject element = account; element instanceof Account a; element = element.eContainer()) {
			for (AbstractKind kind: a.getKinds()) {
				Kind target = kind instanceof KindReference reference ? reference.getTarget() : (Kind) kind;
				if (target != null && !names.contains(target.getName())) {
					names.add(target.getName());
				}
			}
		}
		return String.join(", ", names);
	}

	static boolean isKind(Account account, String name) {
		for (EObject element = account; element instanceof Account a; element = element.eContainer()) {
			for (AbstractKind kind: a.getKinds()) {
				Kind target = kind instanceof KindReference reference ? reference.getTarget() : (Kind) kind;
				if (target != null && name.equals(target.getName())) {
					return true;
				}
			}
		}
		return false;
	}

	private static Account find(List<Account> accounts, String kind) {
		for (Account account: accounts) {
			if (isKind(account, kind)) {
				return account;
			}
		}
		return null;
	}

	/** Where an element is in the tree of accounts and periods, such as "Assets / My Bank / Checking / 2026 / November". */
	static String path(EObject element) {
		List<String> segments = new ArrayList<>();
		for (EObject e = element; e != null && !(e instanceof Ledger); e = e.eContainer()) {
			if (e instanceof Account account) {
				segments.addFirst(account.getName());
			} else if (e instanceof CompositeAssertion period) {
				segments.addFirst(period.getName());
			}
		}
		return String.join(" / ", segments);
	}

	static String money(BigDecimal amount, Commodity commodity) {
		if (amount == null) {
			return "";
		}
		int digits = commodity == null ? 2 : commodity.getFractionDigits();
		DecimalFormat format = new DecimalFormat(digits == 0 ? "#,##0" : "#,##0." + "0".repeat(digits), DecimalFormatSymbols.getInstance(Locale.US));
		String number = format.format(amount.setScale(digits, RoundingMode.HALF_EVEN).abs());
		String sign = amount.signum() < 0 ? "-" : "";
		if (commodity == null) {
			return sign + number;
		}
		return commodity.getSymbol() != null ? sign + commodity.getSymbol() + number : sign + number + " " + commodity.getCode();
	}

	private static String share(BigDecimal part, BigDecimal whole) {
		return part == null || whole == null || whole.signum() == 0 ? "" : DemoLedger.percent(part, whole) + "%";
	}

	private static String bar(BigDecimal value, BigDecimal max) {
		if (value == null || max.signum() == 0) {
			return "";
		}
		int length = value.abs().multiply(BigDecimal.valueOf(BAR)).divide(max, 0, RoundingMode.HALF_UP).intValue();
		return (value.signum() < 0 ? "-" : "") + "\u2588".repeat(length);
	}

	/**
	 * Amounts read once for a view: a formula is computed the first time its transaction is read,
	 * and the postings of an account are collected once.
	 */
	private static final class Amounts {

		private final Map<Transaction, BigDecimal> amounts = new IdentityHashMap<>();
		private final Map<Account, List<Transaction>> postings = new IdentityHashMap<>();

		BigDecimal amount(Transaction transaction) {
			return amounts.computeIfAbsent(transaction, t -> {
				BigDecimal value = t.getEffectiveAmount();
				return value == null ? BigDecimal.ZERO : value;
			});
		}

		List<Transaction> postings(Account account) {
			return postings.computeIfAbsent(account, a -> AccountingSupport.transactions(a, true));
		}

		Map<Commodity, BigDecimal> balances(Account account, LocalDate date) {
			Map<Commodity, BigDecimal> ret = new LinkedHashMap<>();
			for (Transaction transaction: postings(account)) {
				LocalDate day = transaction.getEffectiveDate();
				if (date == null || day != null && !day.isAfter(date)) {
					ret.merge(transaction.getEffectiveCommodity(), amount(transaction), BigDecimal::add);
				}
			}
			return ret;
		}

		BigDecimal value(Account account, Commodity target, LocalDate date) {
			BigDecimal sum = BigDecimal.ZERO;
			for (Map.Entry<Commodity, BigDecimal> balance: balances(account, date).entrySet()) {
				BigDecimal converted = balance.getKey() == null || target == null ? null : balance.getKey().convert(balance.getValue(), target, date);
				sum = sum.add(converted == null ? BigDecimal.ZERO : converted);
			}
			return sum;
		}

		/** The changes of an account by month, in a commodity; other commodities are left out. */
		Map<YearMonth, BigDecimal> monthly(Account account, Commodity commodity) {
			Map<YearMonth, BigDecimal> ret = new TreeMap<>();
			for (Transaction transaction: postings(account)) {
				if (transaction.getEffectiveDate() != null) {
					YearMonth month = YearMonth.from(transaction.getEffectiveDate());
					BigDecimal amount = commodity.equals(transaction.getEffectiveCommodity()) ? amount(transaction) : BigDecimal.ZERO;
					ret.merge(month, amount, BigDecimal::add);
				}
			}
			return ret;
		}

		LocalDate last(Account account) {
			LocalDate last = null;
			for (Transaction transaction: postings(account)) {
				LocalDate day = transaction.getEffectiveDate();
				if (day != null && (last == null || day.isAfter(last))) {
					last = day;
				}
			}
			return last;
		}

	}

	static List<AbstractCommodity> commodities(Ledger ledger) {
		return ledger.getCommodities();
	}

}
