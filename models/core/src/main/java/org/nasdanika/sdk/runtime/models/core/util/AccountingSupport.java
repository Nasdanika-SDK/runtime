package org.nasdanika.sdk.runtime.models.core.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.common.notify.Notifier;
import org.eclipse.emf.common.util.BasicEList;
import org.eclipse.emf.common.util.ECollections;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountReference;
import org.nasdanika.sdk.runtime.models.core.accounting.Assertion;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion;
import org.nasdanika.sdk.runtime.models.core.accounting.CompositeTransaction;
import org.nasdanika.sdk.runtime.models.core.accounting.Conversion;
import org.nasdanika.sdk.runtime.models.core.accounting.Dated;
import org.nasdanika.sdk.runtime.models.core.accounting.Entry;
import org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.base.Evaluator;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionReference;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.Indeterminacy;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;
import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Work;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * Operations of the accounting model, and what programs that read and write ledgers need besides:
 * dates, balances, conversions and evaluators.
 *
 * <h2>Dates</h2>
 *
 * The date of an entry is its {@code date} attribute, which wins over its occupancies. Without
 * one, it is the start of the extent on a calendar dimension, a dimension whose comparator is
 * {@code iso8601}, of an occupancy that no other occupancy of the element supersedes. An extent
 * that names no dimension is taken to be on the calendar. The value of a coordinate is an ISO-8601
 * date, a date and time whose date is taken, or an ISO-8601 period such as {@code P14D}, which is
 * relative to the start of the nearest composite assertion, account or work above the element. A
 * coordinate that is {@link Indeterminacy#NOW now} is today.
 *
 * <h2>Evaluators</h2>
 *
 * An amount or a balance with an evaluator is computed each time it is read, as a cell of a
 * spreadsheet is, and rounded to the digits of its commodity. An evaluator that reads its own
 * value, directly or through other evaluators, is an error that names the entries, and never a
 * stack overflow.
 *
 * <h2>Booking</h2>
 *
 * A transaction is booked if it contains no transactions. Balances add up booked transactions, so
 * the parts of a composite transaction count, and the composite does not.
 */
public final class AccountingSupport {

	/** The comparator of a calendar dimension. */
	public static final String ISO8601 = "iso8601";

	static {
		CoreKeys.install(); // The keys of the accounting model that Xcore does not generate
	}

	private static final ThreadLocal<Set<EObject>> EVALUATING = ThreadLocal.withInitial(LinkedHashSet::new);

	private static final ThreadLocal<Set<EObject>> STARTING = ThreadLocal.withInitial(HashSet::new);

	private static final Comparator<Entry> BY_DATE = Comparator.comparing(Entry::getEffectiveDate, Comparator.nullsLast(Comparator.naturalOrder()));

	private AccountingSupport() {
	}

	// --- Dates ---------------------------------------------------------------------------------

	/** Whether a dimension is a calendar: its comparator is iso8601. A missing dimension is taken to be one. */
	public static boolean isCalendar(AbstractDimension dimension) {
		if (dimension == null) {
			return true;
		}
		Dimension target = target(dimension);
		return target != null && ISO8601.equalsIgnoreCase(target.getComparator());
	}

	private static Dimension target(AbstractDimension dimension) {
		return dimension instanceof DimensionReference reference ? reference.getTarget() : dimension instanceof Dimension d ? d : null;
	}

	/** The calendar of a ledger: its first dimension that is one, or null. */
	public static Dimension getCalendar(Ledger ledger) {
		if (ledger != null) {
			for (AbstractDimension dimension: ledger.getDimensions()) {
				if (dimension != null && isCalendar(dimension)) {
					return target(dimension);
				}
			}
		}
		return null;
	}

	/** The calendar of the ledger an element is in, or null. */
	public static Dimension getCalendar(EObject element) {
		for (EObject e = element; e != null; e = e.eContainer()) {
			if (e instanceof Ledger ledger) {
				return getCalendar(ledger);
			}
		}
		return null;
	}

	/** The occupancies of an element that no other one supersedes. */
	public static List<Occupancy> current(Situated situated) {
		List<Occupancy> occupancies = situated.getOccupancies();
		Set<Occupancy> superseded = new HashSet<>();
		for (Occupancy occupancy: occupancies) {
			superseded.addAll(occupancy.getPredecessors());
		}
		List<Occupancy> ret = new ArrayList<>();
		for (Occupancy occupancy: occupancies) {
			if (!superseded.contains(occupancy)) {
				ret.add(occupancy);
			}
		}
		return ret;
	}

	/** The extent on the calendar of the first current occupancy that has one, or null. */
	static Extent calendarExtent(Situated situated) {
		for (Occupancy occupancy: current(situated)) {
			for (Extent extent: occupancy.getExtents()) {
				if (isCalendar(extent.getDimension())) {
					return extent;
				}
			}
		}
		return null;
	}

	/** The first day of an element on the calendar, by its occupancies: the start of its extent, or the end if it has no start. */
	public static LocalDate getOccupancyStart(Situated situated) {
		Extent extent = calendarExtent(situated);
		if (extent == null) {
			return null;
		}
		if (extent.getStart() != null) {
			LocalDate start = resolve(extent.getStart(), (EObject) situated);
			return start != null && extent.isStartExclusive() ? start.plusDays(1) : start;
		}
		return extent.getEnd() == null ? null : getOccupancyEnd(situated);
	}

	/** The last day of an element on the calendar, by its occupancies: the end of its extent, or the start if it has no end. */
	public static LocalDate getOccupancyEnd(Situated situated) {
		Extent extent = calendarExtent(situated);
		if (extent == null) {
			return null;
		}
		if (extent.getEnd() != null) {
			LocalDate end = resolve(extent.getEnd(), (EObject) situated);
			return end != null && extent.isEndExclusive() ? end.minusDays(1) : end;
		}
		return extent.getStart() == null ? null : getOccupancyStart(situated);
	}

	static LocalDate resolve(Coordinate coordinate, EObject element) {
		if (coordinate.getIndeterminacy() == Indeterminacy.NOW) {
			return LocalDate.now();
		}
		String value = coordinate.getValue();
		if (value == null || value.isBlank()) {
			return null;
		}
		value = value.trim();
		if (value.startsWith("P") || value.startsWith("-P")) {
			LocalDate base = base(element);
			return base == null ? null : base.plus(Period.parse(value));
		}
		try {
			return LocalDate.parse(value.length() > 10 && value.charAt(10) == 'T' ? value.substring(0, 10) : value);
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Not a date or a period: " + value, e);
		}
	}

	/** What a relative date is relative to: the start of the nearest composite assertion, account or work above the element that has one. */
	private static LocalDate base(EObject element) {
		for (EObject container = element.eContainer(); container != null; container = container.eContainer()) {
			LocalDate start = container instanceof CompositeAssertion composite ? composite.getStart()
					: container instanceof Account account ? getOccupancyStart(account)
					: container instanceof Work work ? getOccupancyStart(work)
					: null;
			if (start != null) {
				return start;
			}
		}
		return null;
	}

	public static LocalDate getEffectiveDate(Dated dated) {
		if (dated.getDate() != null) {
			return dated.getDate();
		}
		LocalDate date = dated instanceof CompositeAssertion ? getOccupancyEnd(dated) : getOccupancyStart(dated);
		if (date == null && dated instanceof Entry entry && entry.eContainer() instanceof CompositeTransaction composite) {
			return composite.getEffectiveDate(); // A part is as of the date of the whole
		}
		return date;
	}

	public static Occupancy getEffectiveOccupancy(Dated dated) {
		LocalDate end = dated.getEffectiveDate();
		LocalDate start = dated instanceof CompositeAssertion composite ? composite.getStart() : end;
		List<Occupancy> current = current(dated);
		if (current.isEmpty() && start == null && end == null) {
			return null;
		}
		Occupancy ret = current.isEmpty() ? OccupancyFactory.eINSTANCE.createOccupancy() : EcoreUtil.copy(current.getFirst());
		ret.getPredecessors().clear();
		ret.getExtents().removeIf(extent -> isCalendar(extent.getDimension()));
		if (start != null || end != null) {
			Extent extent = OccupancyFactory.eINSTANCE.createExtent();
			extent.setDimension(getCalendar((EObject) dated));
			if (start != null) {
				extent.setStart(coordinate(start.toString()));
			}
			if (end != null && !end.equals(start)) {
				extent.setEnd(coordinate(end.toString()));
			}
			ret.getExtents().addFirst(extent);
		}
		return ret;
	}

	/**
	 * Dates an element with an occupancy: one extent on the calendar that starts and ends at a
	 * value, an ISO-8601 date or period, such as P14D for the fifteenth day of the composite
	 * assertion that contains the element. The new occupancy supersedes the current ones, which
	 * stay as the record. An exact date is better set as the date attribute.
	 */
	public static Occupancy date(Situated situated, AbstractDimension calendar, String value) {
		return occupy(situated, calendar, value, value);
	}

	/** Adds an occupancy from a first day to a last day, both included. A null bound is open. */
	public static Occupancy span(Situated situated, AbstractDimension calendar, LocalDate start, LocalDate end) {
		return occupy(situated, calendar, start == null ? null : start.toString(), end == null ? null : end.toString());
	}

	private static Occupancy occupy(Situated situated, AbstractDimension calendar, String start, String end) {
		Extent extent = OccupancyFactory.eINSTANCE.createExtent();
		extent.setDimension(calendar);
		if (start != null) {
			extent.setStart(coordinate(start));
		}
		if (end != null && !end.equals(start)) {
			extent.setEnd(coordinate(end));
		}
		Occupancy occupancy = OccupancyFactory.eINSTANCE.createOccupancy();
		occupancy.getExtents().add(extent);
		occupancy.getPredecessors().addAll(current(situated));
		situated.getOccupancies().add(occupancy);
		return occupancy;
	}

	static Coordinate coordinate(String value) {
		Coordinate coordinate = OccupancyFactory.eINSTANCE.createCoordinate();
		coordinate.setValue(value);
		return coordinate;
	}

	/**
	 * Where an element is on a dimension other than the calendar, by its effective occupancy: the
	 * value of the start of its extent on the dimension, or the name of the position there. Null
	 * if it has no extent on the dimension.
	 */
	public static String coordinate(Dated dated, AbstractDimension dimension) {
		Occupancy occupancy = dated.getEffectiveOccupancy();
		if (occupancy == null) {
			return null;
		}
		Dimension target = target(dimension);
		for (Extent extent: occupancy.getExtents()) {
			if (extent.getDimension() != null && target(extent.getDimension()) == target && extent.getStart() != null) {
				Coordinate start = extent.getStart();
				return start.getPosition() != null ? start.getPosition().getName() : start.getValue();
			}
		}
		return null;
	}

	// --- Entries -------------------------------------------------------------------------------

	public static Account getAccount(Entry entry) {
		for (EObject container = entry.eContainer(); container != null; container = container.eContainer()) {
			if (container instanceof Account account) {
				return account;
			}
		}
		return null;
	}

	public static Stage getStage(Entry entry) {
		List<Stage> current = entry.getCurrent();
		return current.isEmpty() ? null : current.getFirst();
	}

	public static Commodity getEffectiveCommodity(Entry entry) {
		if (entry.getCommodity() != null) {
			return entry.getCommodity();
		}
		Account account = entry.getAccount();
		return account == null ? null : account.getDefaultCommodity();
	}

	public static EList<Entry> getAllEntries(EntryContainer container) {
		List<Entry> entries = new ArrayList<>();
		collect(container, entries);
		entries.sort(BY_DATE); // Stable: entries of the same day stay in the order they are kept in
		return ECollections.unmodifiableEList(new BasicEList<>(entries));
	}

	private static void collect(EntryContainer container, List<Entry> accumulator) {
		for (Entry entry: container.getEntries()) {
			accumulator.add(entry);
			if (entry instanceof EntryContainer composite) {
				collect(composite, accumulator);
			}
		}
	}

	/** Whether a transaction is booked: it contains no transactions. */
	public static boolean isBooked(Transaction transaction) {
		if (transaction instanceof CompositeTransaction composite) {
			for (Entry entry: composite.getEntries()) {
				if (entry instanceof Transaction) {
					return false;
				}
			}
		}
		return true;
	}

	/** The booked transactions in a container and in the composite entries in it, by date. */
	public static List<Transaction> booked(EntryContainer container) {
		List<Transaction> ret = new ArrayList<>();
		for (Entry entry: container.getAllEntries()) {
			if (entry instanceof Transaction transaction && isBooked(transaction)) {
				ret.add(transaction);
			}
		}
		return ret;
	}

	/** Makes two legs correspond, on both sides. */
	public static void correspond(Transaction leg, Transaction other) {
		if (!leg.getCorrespondents().contains(other)) {
			leg.getCorrespondents().add(other);
		}
		if (!other.getCorrespondents().contains(leg)) {
			other.getCorrespondents().add(leg);
		}
	}

	/** All legs of a movement: the transaction and those it corresponds to, directly or through other legs, in the order they are reached. */
	public static EList<Transaction> getLegs(Transaction transaction) {
		Set<Transaction> legs = new LinkedHashSet<>();
		Deque<Transaction> queue = new ArrayDeque<>();
		queue.add(transaction);
		while (!queue.isEmpty()) {
			Transaction leg = queue.poll();
			if (legs.add(leg)) {
				queue.addAll(leg.getCorrespondents());
			}
		}
		return ECollections.unmodifiableEList(new BasicEList<>(legs));
	}

	/** The sum of the legs of a movement by commodity: zero in each for a balanced movement in one commodity. */
	public static Map<Commodity, BigDecimal> imbalance(Transaction transaction) {
		Map<Commodity, BigDecimal> ret = new LinkedHashMap<>();
		for (Transaction leg: transaction.getLegs()) {
			BigDecimal amount = leg.getEffectiveAmount();
			if (amount != null) {
				ret.merge(leg.getEffectiveCommodity(), amount, BigDecimal::add);
			}
		}
		return ret;
	}

	// --- Amounts and balances ------------------------------------------------------------------

	public static BigDecimal getEffectiveAmount(Transaction transaction) {
		Evaluator evaluator = transaction.getAmountEvaluator();
		if (evaluator != null) {
			Map<String, Object> bindings = bindings(transaction);
			bindings.put("amount", transaction.getAmount());
			List<Transaction> others = new ArrayList<>(transaction.getLegs());
			others.remove(transaction);
			bindings.put("others", others);
			return evaluate(transaction, evaluator, bindings);
		}
		if (transaction.getAmount() != null || !(transaction instanceof CompositeTransaction composite)) {
			return transaction.getAmount();
		}
		return parts(composite);
	}

	/** The sum of the parts of a composite transaction in its commodity, or null if it has none. */
	private static BigDecimal parts(CompositeTransaction composite) {
		Commodity commodity = composite.getEffectiveCommodity();
		BigDecimal sum = null;
		for (Transaction part: booked(composite)) {
			BigDecimal amount = part.getEffectiveAmount();
			if (amount != null && (commodity == null || commodity.equals(part.getEffectiveCommodity()))) {
				sum = sum == null ? amount : sum.add(amount);
			}
		}
		return sum;
	}

	public static BigDecimal getDiscrepancy(CompositeTransaction composite) {
		BigDecimal own = composite.getAmountEvaluator() == null && composite.getAmount() == null ? null : composite.getEffectiveAmount();
		BigDecimal parts = parts(composite);
		return own == null || parts == null ? null : own.subtract(parts);
	}

	public static BigDecimal getEffectiveBalance(Assertion assertion) {
		Evaluator evaluator = assertion.getBalanceEvaluator();
		if (evaluator == null) {
			return assertion.getBalance();
		}
		Map<String, Object> bindings = bindings(assertion);
		bindings.put("balance", assertion.getBalance());
		return evaluate(assertion, evaluator, bindings);
	}

	private static Map<String, Object> bindings(Entry entry) {
		Map<String, Object> bindings = new HashMap<>();
		Account account = entry.getAccount();
		bindings.put("entry", entry);
		bindings.put("account", account);
		bindings.put("ledger", account == null ? null : account.getLedger());
		bindings.put("date", entry.getEffectiveDate());
		return bindings;
	}

	private static BigDecimal evaluate(Entry entry, Evaluator evaluator, Map<String, Object> bindings) {
		Set<EObject> evaluating = EVALUATING.get();
		if (!evaluating.add(entry)) {
			List<String> cycle = new ArrayList<>();
			for (EObject element: evaluating) {
				cycle.add(describe((Entry) element));
			}
			cycle.add(describe(entry));
			throw new IllegalStateException("Circular evaluation: " + String.join(" -> ", cycle));
		}
		try {
			BigDecimal value = toBigDecimal(evaluator.evaluate(bindings));
			Commodity commodity = entry.getEffectiveCommodity();
			return value == null || commodity == null ? value : value.setScale(commodity.getFractionDigits(), RoundingMode.HALF_EVEN);
		} finally {
			evaluating.remove(entry);
		}
	}

	private static String describe(Entry entry) {
		Account account = entry.getAccount();
		return (account == null ? "" : account.getName() + ": ") + entry.getEffectiveDate() + " " + entry.getName();
	}

	private static BigDecimal toBigDecimal(Object value) {
		return switch (value) {
			case null -> null;
			case BigDecimal decimal -> decimal;
			case Double number -> BigDecimal.valueOf(number);
			case Float number -> BigDecimal.valueOf(number.doubleValue());
			case Number number -> new BigDecimal(number.toString());
			default -> new BigDecimal(value.toString().trim());
		};
	}

	// --- Accounts ------------------------------------------------------------------------------

	public static Ledger getLedger(Account account) {
		for (EObject container = account.eContainer(); container != null; container = container.eContainer()) {
			if (container instanceof Ledger ledger) {
				return ledger;
			}
		}
		return null;
	}

	public static Commodity getDefaultCommodity(Account account) {
		return getDefaultCommodity((EObject) account);
	}

	/** The currency of a ledger, or of the nearest one around it that has one. */
	public static Commodity getEffectiveCurrency(Ledger ledger) {
		return getDefaultCommodity((EObject) ledger);
	}

	private static Commodity getDefaultCommodity(EObject start) {
		for (EObject element = start; element != null; element = element.eContainer()) {
			if (element instanceof Account a && !a.getCommodities().isEmpty()) {
				return a.getCommodities().getFirst();
			}
			if (element instanceof Ledger ledger && ledger.getCurrency() != null) {
				return ledger.getCurrency();
			}
		}
		return null;
	}

	public static NormalBalance getEffectiveNormalBalance(Account account) {
		for (EObject element = account; element instanceof Account a; element = element.eContainer()) {
			if (a.isSetNormalBalance()) {
				return a.getNormalBalance();
			}
		}
		return NormalBalance.DEBIT;
	}

	/** An amount as an account shows it: negated for an account with a credit normal balance. */
	public static BigDecimal display(Account account, BigDecimal amount) {
		return amount == null || account.getEffectiveNormalBalance() == NormalBalance.DEBIT ? amount : amount.negate();
	}

	/** The account an element of a list of accounts stands for: the account, or the target of a reference. */
	public static Account resolve(AbstractAccount account) {
		return account instanceof AccountReference reference ? reference.getTarget() : (Account) account;
	}

	/** The booked transactions of an account and, if asked, of its sub-accounts and the accounts referenced from them, each once. */
	public static List<Transaction> transactions(Account account, boolean rollUp) {
		List<Transaction> ret = new ArrayList<>();
		collect(account, rollUp, ret, Collections.newSetFromMap(new IdentityHashMap<>()));
		return ret;
	}

	private static void collect(Account account, boolean rollUp, List<Transaction> accumulator, Set<Account> visited) {
		if (account == null || !visited.add(account)) {
			return;
		}
		accumulator.addAll(booked(account));
		if (rollUp) {
			for (AbstractAccount child: account.getAccounts()) {
				collect(resolve(child), true, accumulator, visited);
			}
		}
	}

	/**
	 * The booked transactions of the accounts with an id, or of all accounts if the id is null, in a
	 * ledger and in the ledgers inside it at any depth, rolled up, each once.
	 */
	public static List<Transaction> transactions(Ledger ledger, String accountId) {
		List<Transaction> ret = new ArrayList<>();
		collect(ledger, accountId, ret, Collections.newSetFromMap(new IdentityHashMap<>()), Collections.newSetFromMap(new IdentityHashMap<>()));
		return ret;
	}

	private static void collect(EObject element, String accountId, List<Transaction> accumulator, Set<Account> visited, Set<Account> searched) {
		if (element instanceof Ledger ledger) {
			for (AbstractAccount account: ledger.getAccounts()) {
				find(account, accountId, accumulator, visited, searched);
			}
		}
		for (EObject child: element.eContents()) {
			if (child instanceof Account account) {
				collectWork(account, accountId, accumulator, visited, searched);
			} else if (!(child instanceof AbstractAccount)) {
				collect(child, accountId, accumulator, visited, searched);
			}
		}
	}

	/** The ledgers inside an account: the work on it, on its sub-accounts and on its entries. */
	private static void collectWork(Workable workable, String accountId, List<Transaction> accumulator, Set<Account> visited, Set<Account> searched) {
		for (AbstractWork work: workable.getWork()) {
			collect(work, accountId, accumulator, visited, searched);
		}
		if (workable instanceof Account account) {
			for (AbstractAccount child: account.getAccounts()) {
				if (child instanceof Account a) {
					collectWork(a, accountId, accumulator, visited, searched);
				}
			}
		}
		if (workable instanceof EntryContainer container) {
			for (Entry entry: container.getEntries()) {
				collectWork(entry, accountId, accumulator, visited, searched);
			}
		}
	}

	private static void find(AbstractAccount element, String accountId, List<Transaction> accumulator, Set<Account> visited, Set<Account> searched) {
		Account account = resolve(element);
		if (account == null) {
			return;
		}
		if (accountId == null || accountId.equals(element.getId()) || accountId.equals(account.getId())) {
			collect(account, true, accumulator, visited);
		} else if (searched.add(account)) {
			for (AbstractAccount child: account.getAccounts()) {
				find(child, accountId, accumulator, visited, searched);
			}
		}
	}

	public static BigDecimal balance(Account account, Commodity commodity, LocalDate date) {
		return balance(transactions(account, true), commodity == null ? account.getDefaultCommodity() : commodity, date);
	}

	public static BigDecimal balance(Ledger ledger, String accountId, Commodity commodity, LocalDate date) {
		Commodity target = commodity == null ? getEffectiveCurrency(ledger) : commodity;
		return target == null ? null : balance(transactions(ledger, accountId), target, date);
	}

	private static BigDecimal balance(List<Transaction> transactions, Commodity target, LocalDate date) {
		BigDecimal sum = BigDecimal.ZERO;
		for (Transaction transaction: transactions) {
			if (target != null && target.equals(transaction.getEffectiveCommodity()) && within(transaction, date)) {
				BigDecimal amount = transaction.getEffectiveAmount();
				if (amount != null) {
					sum = sum.add(amount);
				}
			}
		}
		return sum;
	}

	private static boolean within(Entry entry, LocalDate date) {
		if (date == null) {
			return true;
		}
		LocalDate entryDate = entry.getEffectiveDate();
		return entryDate != null && !entryDate.isAfter(date);
	}

	/** The balances of an account by commodity on a date, rolled up, in the order the commodities are first met. */
	public static Map<Commodity, BigDecimal> balances(Account account, LocalDate date) {
		return balances(transactions(account, true), date);
	}

	/**
	 * The balances by commodity on a date of the accounts with an id, or of all accounts if the id is
	 * null, in a ledger and in the ledgers inside it, rolled up.
	 */
	public static Map<Commodity, BigDecimal> balances(Ledger ledger, String accountId, LocalDate date) {
		return balances(transactions(ledger, accountId), date);
	}

	private static Map<Commodity, BigDecimal> balances(List<Transaction> transactions, LocalDate date) {
		Map<Commodity, BigDecimal> ret = new LinkedHashMap<>();
		for (Transaction transaction: transactions) {
			BigDecimal amount = transaction.getEffectiveAmount();
			if (amount != null && within(transaction, date)) {
				ret.merge(transaction.getEffectiveCommodity(), amount, BigDecimal::add);
			}
		}
		return ret;
	}

	/**
	 * The balance of an account in a commodity, rolled up, by where its transactions are on a
	 * dimension other than the calendar, such as the model an evaluation ran on. Transactions that
	 * are not on the dimension are left out. In the order the coordinates are first met.
	 */
	public static Map<String, BigDecimal> breakdown(Account account, Commodity commodity, AbstractDimension dimension) {
		Map<String, BigDecimal> ret = new LinkedHashMap<>();
		for (Transaction transaction: transactions(account, true)) {
			BigDecimal amount = transaction.getEffectiveAmount();
			String coordinate = coordinate(transaction, dimension);
			if (amount != null && coordinate != null && commodity.equals(transaction.getEffectiveCommodity())) {
				ret.merge(coordinate, amount, BigDecimal::add);
			}
		}
		return ret;
	}

	/**
	 * What an account holds on a date, in one commodity: each balance converted on that date. Null
	 * if a balance cannot be converted.
	 */
	public static BigDecimal value(Account account, Commodity target, LocalDate date) {
		return value(balances(account, date), target, date);
	}

	/**
	 * What the accounts with an id, or all accounts if the id is null, come to on a date in one
	 * commodity, in a ledger and in the ledgers inside it: tokens and hours as dollars. Each balance
	 * is converted on that date. Null if a balance cannot be converted.
	 */
	public static BigDecimal value(Ledger ledger, String accountId, Commodity target, LocalDate date) {
		return value(balances(ledger, accountId, date), target, date);
	}

	private static BigDecimal value(Map<Commodity, BigDecimal> balances, Commodity target, LocalDate date) {
		BigDecimal sum = BigDecimal.ZERO;
		for (Map.Entry<Commodity, BigDecimal> balance: balances.entrySet()) {
			BigDecimal converted = balance.getKey() == null ? null : balance.getKey().convert(balance.getValue(), target, date);
			if (converted == null) {
				return null;
			}
			sum = sum.add(converted);
		}
		return sum;
	}

	// --- Composite assertions ------------------------------------------------------------------

	public static Assertion getOpening(CompositeAssertion composite) {
		Assertion ret = null;
		LocalDate retDate = null;
		for (Entry entry: composite.getEntries()) {
			if (entry instanceof Assertion assertion && !(entry instanceof EntryContainer) && !(entry instanceof Transaction)) {
				LocalDate date = assertion.getEffectiveDate();
				if (ret == null || date != null && (retDate == null || date.isBefore(retDate))) {
					ret = assertion;
					retDate = date;
				}
			}
		}
		return ret;
	}

	public static LocalDate getStart(CompositeAssertion composite) {
		Set<EObject> starting = STARTING.get();
		if (!starting.add(composite)) {
			return null; // An opening dated relative to the start it gives
		}
		try {
			Assertion opening = composite.getOpening();
			LocalDate openingDate = opening == null ? null : opening.getEffectiveDate();
			if (openingDate != null) {
				return openingDate.plusDays(1);
			}
			LocalDate start = getOccupancyStart(composite);
			if (start != null) {
				return start;
			}
			LocalDate earliest = null;
			for (Entry entry: composite.getEntries()) {
				LocalDate date = entry instanceof CompositeAssertion child ? child.getStart() : entry.getDate(); // Relative dates are relative to this start
				if (date != null && (earliest == null || date.isBefore(earliest))) {
					earliest = date;
				}
			}
			return earliest;
		} finally {
			starting.remove(composite);
		}
	}

	public static BigDecimal getDiscrepancy(CompositeAssertion composite) {
		BigDecimal closing = composite.getEffectiveBalance();
		Assertion opening = composite.getOpening();
		BigDecimal sum = opening == null ? null : opening.getEffectiveBalance();
		if (closing == null || sum == null) {
			return null;
		}
		Commodity commodity = opening.getEffectiveCommodity();
		for (Transaction transaction: booked(composite)) {
			BigDecimal amount = transaction.getEffectiveAmount();
			if (amount != null && commodity.equals(transaction.getEffectiveCommodity())) {
				sum = sum.add(amount);
			}
		}
		return closing.subtract(sum);
	}

	// --- Commodities ---------------------------------------------------------------------------

	public static Conversion getConversion(Commodity commodity, Commodity target, LocalDate date) {
		Conversion latest = null;
		LocalDate latestDate = null;
		Conversion earliest = null;
		LocalDate earliestDate = null;
		Conversion undated = null;
		for (Conversion conversion: commodity.getConversions()) {
			if (conversion.getTarget() == null || !conversion.getTarget().equals(target)) {
				continue;
			}
			LocalDate start = conversion.getEffectiveDate();
			if (start == null) {
				undated = conversion;
			} else {
				if ((date == null || !start.isAfter(date)) && (latestDate == null || start.isAfter(latestDate))) {
					latest = conversion;
					latestDate = start;
				}
				if (earliestDate == null || start.isBefore(earliestDate)) {
					earliest = conversion;
					earliestDate = start;
				}
			}
		}
		return latest != null ? latest : undated != null ? undated : earliest;
	}

	/** What a unit of a conversion is worth: the sell rate if there is one, the buy rate otherwise, per unit. */
	public static BigDecimal rate(Conversion conversion) {
		BigDecimal rate = conversion.getSell() != null ? conversion.getSell() : conversion.getBuy();
		if (rate == null) {
			return null;
		}
		BigDecimal per = conversion.getPer();
		return per == null || per.signum() == 0 ? rate : rate.divide(per, 12, RoundingMode.HALF_EVEN);
	}

	public static BigDecimal convert(Commodity commodity, BigDecimal quantity, Commodity target, LocalDate date) {
		if (quantity == null || target == null) {
			return null;
		}
		if (commodity.equals(target)) {
			return quantity;
		}
		BigDecimal converted = null;
		Conversion direct = commodity.getConversion(target, date);
		BigDecimal rate = direct == null ? null : rate(direct);
		if (rate != null) {
			converted = quantity.multiply(rate);
		} else {
			Conversion inverse = target.getConversion(commodity, date);
			BigDecimal inverseRate = inverse == null ? null : rate(inverse);
			if (inverseRate != null && inverseRate.signum() != 0) {
				converted = quantity.divide(inverseRate, 12, RoundingMode.HALF_EVEN);
			}
		}
		return converted == null ? null : converted.setScale(target.getFractionDigits(), RoundingMode.HALF_EVEN);
	}

	/** The commodities of a collection of balances, without the ones that are zero. */
	public static List<Commodity> held(Map<Commodity, BigDecimal> balances) {
		List<Commodity> ret = new ArrayList<>();
		for (Map.Entry<Commodity, BigDecimal> balance: balances.entrySet()) {
			if (balance.getValue().signum() != 0) {
				ret.add(balance.getKey());
			}
		}
		return ret;
	}

	/** Sums amounts, skipping nulls. */
	public static BigDecimal sum(Collection<BigDecimal> amounts) {
		BigDecimal sum = BigDecimal.ZERO;
		for (BigDecimal amount: amounts) {
			if (amount != null) {
				sum = sum.add(amount);
			}
		}
		return sum;
	}

	// --- Ids -----------------------------------------------------------------------------------

	/**
	 * Sets the missing ids of the elements under a notifier, in every keyed list, so that
	 * references to them are by id and not by position (see {@link KeySupport}). An entry gets
	 * its date and its name, as 2026-11-06-paycheck, and a composite assertion with a name its
	 * name, as november. A commodity gets its code, a conversion its date and its target, and
	 * anything else its name, or the name of its class. An id that another element of the list
	 * has gets -2, -3 and so on.
	 *
	 * @return how many ids were set
	 */
	public static int identify(Notifier notifier) {
		return KeySupport.identify(notifier, AccountingSupport::proposeId);
	}

	private static String proposeId(EObject element) {
		String name = element instanceof Named named ? KeySupport.slug(named.getName()) : null;
		if (element instanceof Commodity commodity && commodity.getCode() != null) {
			return KeySupport.slug(commodity.getCode());
		}
		if (element instanceof Conversion conversion) {
			Commodity target = conversion.getTarget();
			return join(text(conversion.getEffectiveDate()), target == null ? null : target.getId() == null ? proposeId(target) : target.getId());
		}
		if (element instanceof CompositeAssertion && name != null && !name.isEmpty()) {
			return name;
		}
		if (element instanceof Entry entry) {
			return join(text(entry.getEffectiveDate()), name);
		}
		return name == null || name.isEmpty() ? KeySupport.slug(element.eClass().getName()) : name;
	}

	private static String text(LocalDate date) {
		return date == null ? null : date.toString();
	}

	private static String join(String... parts) {
		List<String> present = new ArrayList<>();
		for (String part: parts) {
			if (part != null && !part.isEmpty()) {
				present.add(part);
			}
		}
		return present.isEmpty() ? null : String.join("-", present);
	}

}
