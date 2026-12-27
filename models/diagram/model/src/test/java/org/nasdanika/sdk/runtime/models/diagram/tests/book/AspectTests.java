package org.nasdanika.sdk.runtime.models.diagram.tests.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.stream.Stream;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.common.NasdanikaResourceSet;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountReference;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingFactory;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.Conversion;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecycleFactory;
import org.nasdanika.sdk.runtime.models.core.related.RelatedFactory;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.diagram.Diagram;
import org.nasdanika.sdk.runtime.models.diagram.DiagramElement;
import org.nasdanika.sdk.runtime.models.diagram.DiagramFactory;
import org.nasdanika.sdk.runtime.models.diagram.DiagramPackage;
import org.nasdanika.sdk.runtime.models.diagram.Node;

/**
 * The aspects of the core model on diagram elements: what an element takes, what it is classified
 * as, what it is related to, and the lifecycles it is in.
 */
public class AspectTests {

	@TempDir
	Path directory;

	/** The diagram defines the tokens, and each node books its own use of them. */
	@TestFactory
	public Stream<DynamicTest> anElementTracksWhatItTakes() {
		return Stream.of("xmi", "json", "yaml")
			.map(format -> DynamicTest.dynamicTest(format, () -> anElementTracksWhatItTakes(format)));
	}

	private void anElementTracksWhatItTakes(String format) throws Exception {
		Diagram diagram = DiagramFactory.eINSTANCE.createDiagram();
		diagram.setId("system");
		Commodity tokens = AccountingFactory.eINSTANCE.createCommodity();
		tokens.setId("tokens");
		diagram.getCommodities().add(tokens);
		Node agent = node(diagram, "agent");
		Node database = node(diagram, "database");

		Account usage = AccountingFactory.eINSTANCE.createAccount();
		usage.setId("usage");
		usage.getCommodities().add(tokens);
		agent.getAccounts().add(usage);
		book(usage, "first", "1200");
		book(usage, "second", "300");

		Kind service = KindFactory.eINSTANCE.createKind();
		service.setId("service");
		agent.getKinds().add(service);
		Relationship dependsOn = RelatedFactory.eINSTANCE.createRelationship();
		dependsOn.setName("depends on");
		dependsOn.setTarget(database);
		agent.getRelationships().add(dependsOn);

		// The lifecycles of entries are contained, and those of the element are referred to
		Lifecycle lifecycle = LifecycleFactory.eINSTANCE.createLifecycle();
		lifecycle.setId("entry");
		diagram.getEntryLifecycles().add(lifecycle);
		agent.getLifecycles().add(lifecycle);
		assertThat(lifecycle.eContainer()).isSameAs(diagram);

		URI uri = URI.createFileURI(directory.resolve("system." + format).toString());
		Resource saved = resourceSet().createResource(uri);
		saved.getContents().add(diagram);
		saved.save(null);
		Diagram loaded = (Diagram) resourceSet().getResource(uri, true).getContents().getFirst();

		assertThat(EcoreUtil.equals(loaded, diagram)).isTrue();
		Node loadedAgent = (Node) loaded.getChildren().getFirst();
		Account loadedUsage = (Account) loadedAgent.getAccounts().getFirst();
		assertThat(loadedUsage.getLedger()).isSameAs(loadedAgent);
		assertThat(loadedUsage.balance((Commodity) loaded.getCommodities().getFirst(), null)).isEqualByComparingTo("1500");
		assertThat(loadedAgent.getRelationships().getFirst().getTarget()).isSameAs(loaded.getChildren().get(1));
		assertThat(loadedAgent.getLifecycles()).containsExactlyElementsOf(loaded.getEntryLifecycles());
	}

	@Test
	public void aDateIsWrittenByHandInYaml() throws Exception {
		assertThat(usage("2026-12-24").getEntries().getFirst()).isInstanceOfSatisfying(Transaction.class,
			transaction -> assertThat(transaction.getDate()).isEqualTo(LocalDate.of(2026, 12, 24)));
		assertThatThrownBy(() -> usage("yesterday")).hasStackTraceContaining("not a valid LocalDate");
	}

	private Account usage(String date) throws Exception {
		Path file = Files.writeString(directory.resolve("node-" + date + ".yaml"), """
			eClass: https://runtime.sdk.nasdanika.org/models/diagram#//Node
			id: agent
			accounts:
			  - eClass: https://runtime.sdk.nasdanika.org/models/core/accounting#//Account
			    id: usage
			    entries:
			      - eClass: https://runtime.sdk.nasdanika.org/models/core/accounting#//Transaction
			        id: first
			        date: %s
			        amount: 1200
			""".formatted(date));
		Node node = (Node) resourceSet().getResource(URI.createFileURI(file.toString()), true).getContents().getFirst();
		return (Account) node.getAccounts().getFirst();
	}

	/** The currency of a diagram holds for the elements in it, unless they have their own. */
	@Test
	public void anElementUsesTheCurrencyAroundIt() {
		Diagram diagram = DiagramFactory.eINSTANCE.createDiagram();
		Commodity dollars = AccountingFactory.eINSTANCE.createCommodity();
		Commodity tokens = AccountingFactory.eINSTANCE.createCommodity();
		Node outer = node(diagram, "outer");
		Node inner = DiagramFactory.eINSTANCE.createNode();
		outer.getChildren().add(inner);
		Account cost = AccountingFactory.eINSTANCE.createAccount();
		inner.getAccounts().add(cost);
		book(cost, "first", "40");
		book(cost, "second", "2");
		assertThat(cost.getDefaultCommodity()).isNull();

		diagram.setCurrency(dollars);
		assertThat(cost.getDefaultCommodity()).isSameAs(dollars);
		assertThat(cost.balance(null, null)).isEqualByComparingTo("42");
		assertThat(cost.getLedger()).isSameAs(inner);

		inner.setCurrency(tokens);
		assertThat(cost.getDefaultCommodity()).isSameAs(tokens);
	}

	@Test
	public void costsRollUpFromTheParts() {
		Commodity dollars = commodity("usd", 2);
		Commodity tokens = commodity("tokens", 0);
		Conversion price = AccountingFactory.eINSTANCE.createConversion();
		price.setTarget(dollars);
		price.setBuy(new BigDecimal("3"));
		price.setPer(new BigDecimal("1000000"));
		tokens.getConversions().add(price);

		// tag::rollup[]
		Diagram diagram = DiagramFactory.eINSTANCE.createDiagram();
		diagram.setCurrency(dollars);
		Node assistant = node(diagram, "assistant");
		Node model = node(assistant, "model"); // <1>
		Node index = node(assistant, "index");

		book(account(assistant, "run"), "hosting", "20");
		book(account(index, "run"), "storage", "15");
		book(account(index, "build"), "setup", "400"); // <2>
		Account calls = account(model, "run");
		calls.getCommodities().add(tokens);
		book(calls, "november", "2000000");

		assertThat(assistant.balance("run", null, null)).isEqualByComparingTo("35"); // <3>
		assertThat(assistant.balance("run", tokens, null)).isEqualByComparingTo("2000000");
		assertThat(AccountingSupport.value(assistant, "run", dollars, null)).isEqualByComparingTo("41"); // <4>
		// end::rollup[]
		assertThat(assistant.balance("build", null, null)).isEqualByComparingTo("400");
		assertThat(assistant.balance(null, null, null)).isEqualByComparingTo("435");
		assertThat(diagram.balance("run", null, null)).isEqualByComparingTo("35");
		assertThat(index.balance("run", null, null)).isEqualByComparingTo("15");
		assertThat(assistant.balance("no such account", null, null)).isZero();
		assertThat(assistant.balance("run", null, LocalDate.of(2026, 12, 23))).isZero();

		// An account of a part that the whole refers to as well is counted once
		AccountReference reference = AccountingFactory.eINSTANCE.createAccountReference();
		reference.setTarget((Account) index.getAccounts().getFirst());
		assistant.getAccounts().add(reference);
		assertThat(assistant.balance("run", null, null)).isEqualByComparingTo("35");

		// An account is found below another one, and has its sub-accounts with it
		Account operations = account(model, "operations");
		Account nested = account(operations, "run");
		book(account(nested, "support"), "december", "5");
		operations.getCommodities().add(dollars);
		assertThat(assistant.balance("run", null, null)).isEqualByComparingTo("40");

		diagram.setCurrency(null);
		assertThat(assistant.balance("run", null, null)).isNull();
	}

	/** What there is to do on an element is kept with it, and what the work takes is a cost of the element. */
	@Test
	public void workIsOnAnElement() {
		Diagram diagram = DiagramFactory.eINSTANCE.createDiagram();
		Commodity hours = commodity("hours", 0);
		diagram.setCurrency(hours);
		Node database = node(diagram, "database");
		Work migrate = CoreFactory.eINSTANCE.createWork();
		migrate.setId("migrate");
		database.getWork().add(migrate);
		book(account(migrate, "build"), "week-1", "30");
		book(account(database, "build"), "setup", "10");

		assertThat(migrate.getSubject()).isSameAs(database);
		assertThat(database.getAllWork()).containsExactly(migrate);
		assertThat(diagram.balance("build", null, null)).isEqualByComparingTo("40");
	}

	private static Commodity commodity(String id, int fractionDigits) {
		Commodity commodity = AccountingFactory.eINSTANCE.createCommodity();
		commodity.setId(id);
		commodity.setFractionDigits(fractionDigits);
		return commodity;
	}

	private static Account account(AccountCatalog catalog, String id) {
		Account account = AccountingFactory.eINSTANCE.createAccount();
		account.setId(id);
		catalog.getAccounts().add(account);
		return account;
	}

	/** Aspects come from models that do not know each other, so two of them can use one name. */
	@Test
	public void theAspectsDoNotHaveFeaturesOfTheSameName() {
		assertThat(DiagramPackage.eINSTANCE.getEClassifiers()).filteredOn(EClass.class::isInstance).allSatisfy(type ->
			assertThat(((EClass) type).getEAllStructuralFeatures()).extracting(EStructuralFeature::getName).doesNotHaveDuplicates());
	}

	private static ResourceSet resourceSet() {
		ResourceSet resourceSet = NasdanikaResourceSet.createAndConfigure();
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		return resourceSet;
	}

	private static Node node(DiagramElement parent, String id) {
		Node node = DiagramFactory.eINSTANCE.createNode();
		node.setId(id);
		parent.getChildren().add(node);
		return node;
	}

	private static void book(Account account, String id, String amount) {
		Transaction transaction = AccountingFactory.eINSTANCE.createTransaction();
		transaction.setId(id);
		transaction.setDate(LocalDate.of(2026, 12, 24));
		transaction.setAmount(new BigDecimal(amount));
		account.getEntries().add(transaction);
	}

}
