package org.nasdanika.sdk.runtime.tests.accounting;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityGroup;
import org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion;
import org.nasdanika.sdk.runtime.models.core.accounting.Entry;
import org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.core.accounting.Statement;

/**
 * A ledger in many files, laid out as a person would lay out folders:
 *
 * <pre>
 * ledger.xmi                                    the ledger: calendar, lifecycles, counterparties
 * commodities/voo.xmi                           a commodity with its price history
 * sources/my-bank.xmi                           where entries came from
 * assets/my-bank/checking/account.xmi           an account
 * assets/my-bank/checking/statements/2026/period.xmi        a year
 * assets/my-bank/checking/statements/2026/2026-11.xmi       a statement, with its opening balance and transactions
 * assets/my-bank/checking/current-transactions/2026-12-04-costco.xmi   a transaction of its own
 * expenses/groceries/periods/2026/q1/2026-03.xmi            a month of an account without statements
 * </pre>
 *
 * Containment is resolving in the accounting model, so the account file refers to its statement
 * files, and a statement is loaded when it is read. Each contained element has a resolving
 * container reference too, so a file names the file of its container: a statement reached first
 * through a leg of a paycheck knows its year, its account and its ledger. The format is XMI here;
 * it is a question of preference, since the files are EMF resources.
 *
 * References are by id, as {@code ../ledger.xmi#//@accounts[id='income']/@entries[id='2026-11-06-paycheck']},
 * because the lists of the accounting model are keyed by id. A file edited by hand, with an entry
 * added, removed or moved, keeps its references. Saving checks that every id is there and unique
 * in its list.
 */
public final class LedgerFiles {

	public static final String LEDGER = "ledger.xmi";

	private LedgerFiles() {
	}

	/** A resource set that reads and writes XMI and knows the models of a ledger, without service discovery. */
	public static ResourceSet resourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		// The packages register themselves, and those they are built on, when they are initialized
		resourceSet.getPackageRegistry().put(AccountingPackage.eNS_URI, AccountingPackage.eINSTANCE);
		resourceSet.getPackageRegistry().put(CorePackage.eNS_URI, CorePackage.eINSTANCE);
		return resourceSet;
	}

	/** Loads the ledger in a directory. Accounts, statements and transactions are loaded when they are read. */
	public static Ledger load(Path directory) {
		Resource resource = resourceSet().getResource(uri(directory.resolve(LEDGER)), true);
		return (Ledger) resource.getContents().getFirst();
	}

	/** Saves a ledger that is in no resource yet, in files under a directory. */
	public static void save(Ledger ledger, Path directory) throws IOException {
		ResourceSet resourceSet = resourceSet();
		Set<String> taken = new HashSet<>();
		place(resourceSet, ledger, directory, LEDGER, taken);
		for (AbstractCommodity commodity: ledger.getCommodities()) {
			commodities(resourceSet, commodity, directory, taken);
		}
		for (AbstractSource source: ledger.getSources()) {
			place(resourceSet, source, directory, "sources/" + DemoLedger.slug(source.getName()) + ".xmi", taken);
		}
		for (AbstractAccount account: ledger.getAccounts()) {
			if (account instanceof Account a) {
				account(resourceSet, a, directory, DemoLedger.slug(a.getName()), taken);
			}
		}
		// A reference by an id that is missing or shared would lead to the wrong element on loading
		List<String> problems = KeySupport.check(ledger);
		if (!problems.isEmpty()) {
			throw new IllegalArgumentException("Ids to fix before saving:\n" + String.join("\n", problems));
		}
		Map<Object, Object> options = Map.of(XMLResource.OPTION_ENCODING, "UTF-8", XMLResource.OPTION_LINE_WIDTH, 120);
		for (Resource resource: resourceSet.getResources()) {
			resource.save(options);
		}
	}

	private static void commodities(ResourceSet resourceSet, AbstractCommodity commodity, Path directory, Set<String> taken) {
		if (commodity instanceof CommodityGroup group) {
			for (AbstractCommodity member: group.getCommodities()) {
				commodities(resourceSet, member, directory, taken);
			}
		} else if (commodity instanceof Commodity c && !c.getConversions().isEmpty()) {
			place(resourceSet, c, directory, "commodities/" + DemoLedger.slug(c.getCode()) + ".xmi", taken);
		}
	}

	private static void account(ResourceSet resourceSet, Account account, Path directory, String folder, Set<String> taken) {
		place(resourceSet, account, directory, folder + "/account.xmi", taken);
		String periods = folder + (hasStatements(account) ? "/statements" : "/periods");
		for (Entry entry: account.getEntries()) {
			if (entry instanceof CompositeAssertion period) {
				period(resourceSet, period, directory, periods, taken);
			} else {
				place(resourceSet, entry, directory, folder + "/current-transactions/" + entry.getEffectiveDate() + "-" + DemoLedger.slug(entry.getName()) + ".xmi", taken);
			}
		}
		for (AbstractAccount child: account.getAccounts()) {
			if (child instanceof Account a) {
				account(resourceSet, a, directory, folder + "/" + DemoLedger.slug(a.getName()), taken);
			}
		}
	}

	/** A period of periods is a folder; a period of transactions, such as a statement, is a file with its entries in it. */
	private static void period(ResourceSet resourceSet, CompositeAssertion period, Path directory, String folder, Set<String> taken) {
		List<CompositeAssertion> children = new ArrayList<>();
		for (Entry entry: period.getEntries()) {
			if (entry instanceof CompositeAssertion child) {
				children.add(child);
			}
		}
		if (children.isEmpty()) {
			place(resourceSet, period, directory, folder + "/" + fileName(period) + ".xmi", taken);
		} else {
			String own = folder + "/" + DemoLedger.slug(period.getName());
			place(resourceSet, period, directory, own + "/period.xmi", taken);
			for (CompositeAssertion child: children) {
				period(resourceSet, child, directory, own, taken);
			}
		}
	}

	/** A month is named by its year and month, as statements are filed; another period by its name. */
	private static String fileName(CompositeAssertion period) {
		LocalDate start = period.getStart();
		LocalDate end = period.getEffectiveDate();
		if (start != null && end != null && start.getDayOfMonth() == 1 && end.equals(start.withDayOfMonth(start.lengthOfMonth()))) {
			return start.toString().substring(0, 7);
		}
		return DemoLedger.slug(period.getName());
	}

	static boolean hasStatements(EntryContainer container) {
		for (Entry entry: container.getEntries()) {
			if (entry instanceof Statement || entry instanceof CompositeAssertion period && hasStatements(period)) {
				return true;
			}
		}
		return false;
	}

	/** Puts an element in a resource of its own, which keeps it in its container: containment is resolving. */
	private static void place(ResourceSet resourceSet, EObject element, Path directory, String path, Set<String> taken) {
		String unique = path;
		for (int i = 2; !taken.add(unique); ++i) {
			unique = path.substring(0, path.length() - 4) + "-" + i + ".xmi";
		}
		Resource resource = resourceSet.createResource(uri(directory.resolve(unique)));
		resource.getContents().add(element);
	}

	private static URI uri(Path path) {
		return URI.createFileURI(path.toAbsolutePath().normalize().toString());
	}

}
