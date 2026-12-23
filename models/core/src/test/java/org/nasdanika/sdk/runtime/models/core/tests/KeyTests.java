package org.nasdanika.sdk.runtime.models.core.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceImpl;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingFactory;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;

/**
 * References by id: keyed lists, the ids that they need, and the keys that Xcore leaves out.
 */
public class KeyTests {

	private static final AccountingFactory FACTORY = AccountingFactory.eINSTANCE;

	private static final Pattern TYPE = Pattern.compile("^\\s*(?:abstract\\s+)?(?:class|interface)\\s+(\\w+)");

	private static final Pattern KEYED = Pattern.compile("^\\s*contains\\b.*?\\s\\^?(\\w+)(?:\\s+opposite\\s+\\S+)?\\s+keys\\s");

	/**
	 * The references that have keys at run time are those that the Xcore files declare keys on:
	 * the bridge for the keys that Xcore does not generate follows the files.
	 */
	@Test
	void theKeysAreThoseTheXcoreFilesDeclare() throws Exception {
		Set<String> declared = new TreeSet<>();
		try (var files = Files.list(Path.of("src/main/resources/org/nasdanika/sdk/runtime/models/core"))) {
			for (Path file : files.filter(f -> f.toString().endsWith(".xcore")).toList()) {
				String type = null;
				for (String line : Files.readAllLines(file)) {
					Matcher typeMatcher = TYPE.matcher(line);
					if (typeMatcher.find()) {
						type = typeMatcher.group(1);
					}
					Matcher keyed = KEYED.matcher(line);
					if (keyed.find()) {
						declared.add(type + "." + keyed.group(1));
					}
				}
			}
		}

		Set<String> keyed = new TreeSet<>();
		List<String> providers = KeyTests.class.getModule().getDescriptor().provides().stream()
				.filter(provides -> provides.service().equals(EPackage.class.getName()))
				.flatMap(provides -> provides.providers().stream())
				.toList();
		for (String provider : providers) {
			EPackage ePackage = (EPackage) Class.forName(provider).getMethod("provider").invoke(null);
			for (EClassifier classifier : ePackage.getEClassifiers()) {
				if (classifier instanceof EClass eClass) {
					for (EReference reference : eClass.getEReferences()) {
						if (!reference.getEKeys().isEmpty()) {
							keyed.add(eClass.getName() + "." + reference.getName());
						}
					}
				}
			}
		}

		assertThat(declared).contains("EntryContainer.entries", "AccountCatalog.accounts", "Lifecycle.stages");
		assertThat(keyed).isEqualTo(declared);
	}

	@Test
	void aReferenceIsByIdAndSurvivesAnElementAddedBeforeIt() throws IOException {
		Ledger ledger = FACTORY.createLedger();
		Account checking = account(ledger, "Checking");
		Account salary = account(ledger, "Salary");
		LocalDate payday = LocalDate.parse("2026-11-06");
		Transaction deposit = transaction(checking, payday, "Paycheck", "2900.00");
		Transaction pay = transaction(salary, payday, "Paycheck", "-2900.00");
		AccountingSupport.correspond(deposit, pay);
		assertThat(AccountingSupport.identify(ledger)).isEqualTo(4);
		assertThat(KeySupport.check(ledger)).isEmpty();

		Resource resource = new XMIResourceImpl(URI.createURI("ledger.xmi"));
		resource.getContents().add(ledger);
		String fragment = "//@accounts[id='checking']/@entries[id='2026-11-06-paycheck']";
		assertThat(resource.getURIFragment(deposit)).isEqualTo(fragment);
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		resource.save(out, null);
		assertThat(out.toString(StandardCharsets.UTF_8)).contains("correspondents=\"" + fragment + "\"");

		// By position, the deposit would now be the second entry, and a reference to the first would lead to the coffee
		checking.getEntries().addFirst(transaction(null, payday.minusDays(1), "Coffee", "-4.50"));
		AccountingSupport.identify(ledger);
		assertThat(resource.getEObject(fragment)).isSameAs(deposit);
	}

	@Test
	void anIdThatIsMissingOrSharedIsReported() {
		Ledger ledger = FACTORY.createLedger();
		account(ledger, "Checking").setId("cash");
		account(ledger, "Wallet").setId("cash");
		account(ledger, "Savings");

		List<String> problems = KeySupport.check(ledger);
		assertThat(problems).hasSize(2);
		assertThat(problems.get(0)).startsWith("The same id 'cash' as ").endsWith("//@accounts.1");
		assertThat(problems.get(1)).startsWith("No id: ").endsWith("//@accounts.2");

		assertThat(AccountingSupport.identify(ledger)).isEqualTo(1);
		assertThat(ledger.getAccounts().get(2).getId()).isEqualTo("savings");
	}

	@Test
	void anIdThatIsTakenGetsANumber() {
		Ledger ledger = FACTORY.createLedger();
		Account checking = account(ledger, "Checking");
		LocalDate day = LocalDate.parse("2026-11-07");
		Transaction first = transaction(checking, day, "Coffee", "-4.50");
		Transaction second = transaction(checking, day, "Coffee", "-3.75");
		AccountingSupport.identify(ledger);
		assertThat(first.getId()).isEqualTo("2026-11-07-coffee");
		assertThat(second.getId()).isEqualTo("2026-11-07-coffee-2");
	}

	private static Account account(Ledger ledger, String name) {
		Account account = FACTORY.createAccount();
		account.setName(name);
		ledger.getAccounts().add(account);
		return account;
	}

	private static Transaction transaction(Account account, LocalDate date, String name, String amount) {
		Transaction transaction = FACTORY.createTransaction();
		transaction.setName(name);
		transaction.setDate(date);
		transaction.setAmount(new BigDecimal(amount));
		if (account != null) {
			account.getEntries().add(transaction);
		}
		return transaction;
	}

}
