package org.nasdanika.sdk.runtime.tests.accounting;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Stream;

import org.eclipse.emf.ecore.resource.ResourceSet;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.Statement;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;

/**
 * The demo ledger in many files: written to {@code target/demo-ledger}, which the explorer can be
 * started on, and read back as it is needed.
 */
class LedgerFilesTests {

	static final Path DIRECTORY = Path.of("target", "demo-ledger");

	static Map<String, BigDecimal> balances;

	@BeforeAll
	static void save() throws IOException {
		if (Files.exists(DIRECTORY)) {
			try (Stream<Path> files = Files.walk(DIRECTORY)) {
				files.sorted(Comparator.reverseOrder()).forEach(path -> path.toFile().delete());
			}
		}
		Ledger ledger = DemoLedger.generate();
		balances = balances(ledger);
		long start = System.currentTimeMillis();
		LedgerFiles.save(ledger, DIRECTORY);
		System.out.println("Saved the demo ledger in " + (System.currentTimeMillis() - start) + " ms");
	}

	/** The balance of each account in dollars, by its path in the explorer. */
	static Map<String, BigDecimal> balances(Ledger ledger) {
		Map<String, BigDecimal> ret = new LinkedHashMap<>();
		LedgerVolume volume = new LedgerVolume(ledger);
		for (Account account: DemoLedger.accounts(ledger)) {
			ret.put(volume.path(account), account.balance(ledger.getCurrency(), DemoLedger.AS_OF));
		}
		return ret;
	}

	@Test
	void theFilesAreLaidOutAsFolders() throws IOException {
		assertThat(DIRECTORY.resolve("ledger.xmi")).exists();
		assertThat(DIRECTORY.resolve("commodities/voo.xmi")).exists();
		assertThat(DIRECTORY.resolve("sources/my-bank.xmi")).exists();
		assertThat(DIRECTORY.resolve("assets/my-bank/checking/account.xmi")).exists();
		assertThat(DIRECTORY.resolve("assets/my-bank/checking/statements/2026/period.xmi")).exists();
		assertThat(DIRECTORY.resolve("assets/my-bank/checking/statements/2026/2026-11.xmi")).exists();
		assertThat(DIRECTORY.resolve("assets/my-bank/checking/statements/forecast.xmi")).exists();
		assertThat(DIRECTORY.resolve("investments/retirement-401k/statements/2026/q3.xmi")).exists();
		assertThat(DIRECTORY.resolve("expenses/groceries/periods/2026/q1/2026-03.xmi")).exists();
		try (Stream<Path> current = Files.list(DIRECTORY.resolve("assets/my-bank/checking/current-transactions"))) {
			assertThat(current.toList()).isNotEmpty().allSatisfy(file -> assertThat(file.getFileName().toString()).startsWith("2026-12-"));
		}
		try (Stream<Path> files = Files.walk(DIRECTORY)) {
			System.out.println(files.filter(Files::isRegularFile).count() + " files in " + DIRECTORY);
		}
	}

	@Test
	void whatIsReadBackHasTheSameBalances() {
		Ledger loaded = LedgerFiles.load(DIRECTORY);
		assertThat(balances(loaded)).isEqualTo(balances);
	}

	@Test
	void aStatementIsLoadedWhenItIsRead() {
		Ledger loaded = LedgerFiles.load(DIRECTORY);
		ResourceSet resourceSet = loaded.eResource().getResourceSet();
		assertThat(resourceSet.getResources()).hasSize(1);

		LedgerVolume volume = new LedgerVolume(loaded);
		Statement november = (Statement) volume.content("Assets/My Bank/Checking/2026/November");
		int loadedSoFar = resourceSet.getResources().size();
		System.out.println(loadedSoFar + " files loaded to read the statement");
		assertThat(loadedSoFar).isLessThan(100); // Of 900: the accounts on the way and what is listed in them
		assertThat(resourceSet.getResources()).noneMatch(resource -> resource.getURI().toString().contains("/statements/2024/2024-")); // Not the statements of other years
		assertThat(november.eResource().getURI().lastSegment()).isEqualTo("2026-11.xmi");
		assertThat(november.getDiscrepancy()).isEqualByComparingTo(DemoLedger.UNRECORDED_FEE.negate());

		Transaction deposit = (Transaction) volume.content("Assets/My Bank/Checking/2026/November/2026-11-06 Direct deposit");
		assertThat(deposit.getEffectiveAmount()).isPositive(); // The evaluator reads the other legs, in the files of other accounts
		assertThat(resourceSet.getResources().size()).isGreaterThan(loadedSoFar);
	}

	/**
	 * A statement file loaded on its own, as when a leg of a paycheck in another account leads to
	 * it, names the file of its container, and so on up to the ledger.
	 */
	@Test
	void aStatementLoadedAloneKnowsItsAccount() throws IOException {
		assertThat(Files.readString(DIRECTORY.resolve("assets/my-bank/checking/statements/2026/2026-11.xmi"))).containsPattern("<container [^>]*href=\"period.xmi#/\"");
		ResourceSet resourceSet = LedgerFiles.resourceSet();
		Statement november = (Statement) resourceSet.getResource(org.eclipse.emf.common.util.URI.createFileURI(
				DIRECTORY.resolve("assets/my-bank/checking/statements/2026/2026-11.xmi").toAbsolutePath().toString()), true).getContents().getFirst();
		assertThat(resourceSet.getResources()).hasSize(1);
		assertThat(november.getAccount().getName()).isEqualTo("Checking"); // Loads the year and the account
		assertThat(november.getAccount().getLedger().getName()).isEqualTo("Household");
		assertThat(november.getOpening().getEffectiveDate()).hasToString("2026-10-31"); // A date read back from its text
		assertThat(november.getDiscrepancy()).isEqualByComparingTo(DemoLedger.UNRECORDED_FEE.negate());
	}

}
