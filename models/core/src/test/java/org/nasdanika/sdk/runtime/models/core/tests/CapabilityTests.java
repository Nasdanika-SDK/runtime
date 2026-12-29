package org.nasdanika.sdk.runtime.models.core.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.Concern;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Goal;
import org.nasdanika.sdk.runtime.models.core.ModelElement;
import org.nasdanika.sdk.runtime.models.core.Need;
import org.nasdanika.sdk.runtime.models.core.PainPoint;
import org.nasdanika.sdk.runtime.models.core.Requirement;
import org.nasdanika.sdk.runtime.models.core.Stakeholder;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingFactory;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.capability.Capability;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityCatalog;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityFactory;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityGroup;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProvider;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderCatalog;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderGroup;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderReference;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityReference;
import org.nasdanika.sdk.runtime.models.core.capability.DependencyKind;
import org.nasdanika.sdk.runtime.models.core.capability.Provision;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterpriseFactory;
import org.nasdanika.sdk.runtime.models.core.enterprise.Influence;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.CapabilitySupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.core.util.RequirementSupport;
import org.nasdanika.sdk.runtime.models.core.util.Traceability;

/**
 * Capabilities between the concerns of stakeholders and those who provide what is needed: two
 * solutions for one problem, compared.
 */
class CapabilityTests {

	private static final CapabilityFactory FACTORY = CapabilityFactory.eINSTANCE;

	// Somebody who travels for work, and has to be paid back

	private final Stakeholder traveler = CoreFactory.eINSTANCE.createStakeholder();
	private final Goal paidBack = concern(CoreFactory.eINSTANCE.createGoal(), "Be paid back within a week");
	private final Need oneStep = concern(CoreFactory.eINSTANCE.createNeed(), "Report an expense when it is made");
	private final PainPoint typing = concern(CoreFactory.eINSTANCE.createPainPoint(), "Receipts are typed in by hand");
	private final Need abroad = concern(CoreFactory.eINSTANCE.createNeed(), "Report expenses in the currency of the country");

	// What can be done about it

	private final CapabilityGroup expenses = FACTORY.createCapabilityGroup();
	private final Capability reporting = capability(expenses, "Expense reporting");
	private final Capability capture = capability(reporting, "Receipt capture");
	private final Capability conversion = capability(reporting, "Currency conversion");

	CapabilityTests() {
		traveler.setId("traveler");
		traveler.setName("Traveler");
		influence(oneStep, paidBack, false);
		influence(typing, paidBack, true);
		expenses.setName("Expenses");
		RequirementSupport.satisfy(capture, typing);
		RequirementSupport.satisfy(capture, oneStep);
		RequirementSupport.satisfy(conversion, abroad);
	}

	private <T extends Concern> T concern(T concern, String name) {
		concern.setId(KeySupport.slug(name));
		concern.setName(name);
		traveler.getConcerns().add(concern);
		return concern;
	}

	private static void influence(Concern source, Concern target, boolean hinders) {
		Influence influence = EnterpriseFactory.eINSTANCE.createInfluence();
		influence.setTarget(target);
		influence.setHinders(hinders);
		source.getRelationships().add(influence);
	}

	private static Capability capability(CapabilityCatalog catalog, String name) {
		Capability capability = FACTORY.createCapability();
		capability.setId(KeySupport.slug(name));
		capability.setName(name);
		catalog.getCapabilities().add(capability);
		return capability;
	}

	private static CapabilityProvider provider(CapabilityProviderCatalog catalog, String name) {
		CapabilityProvider provider = FACTORY.createCapabilityProvider();
		provider.setId(KeySupport.slug(name));
		provider.setName(name);
		catalog.getProviders().add(provider);
		return provider;
	}

	/** A persona is a stakeholder with goals, needs and pain points. */
	@Test
	void aPersonaIsAStakeholder() {
		assertThat(traveler.getConcerns()).containsExactly(paidBack, oneStep, typing, abroad);
		assertThat(typing.getInfluences()).singleElement().satisfies(influence -> {
			assertThat(influence.getTarget()).isSameAs(paidBack);
			assertThat(influence.isHinders()).isTrue();
		});
		RequirementTests.verify(oneStep, "2026-12-10", true);
		assertThat(Stream.of(paidBack, oneStep, typing, abroad).filter(concern -> concern.getVerdict() == null))
				.as("What has been assumed, and not asked").containsExactly(paidBack, typing, abroad);
	}

	/** Ten solutions for one problem can be compared if there is something that they have in common. */
	@Test
	void twoSolutionsAreComparedByTheConcernsTheyAreFor() {
		CapabilityProviderGroup tools = FACTORY.createCapabilityProviderGroup();
		tools.setName("Tools");
		CapabilityProvider scanner = provider(tools, "Scanner");
		CapabilityProvider desk = provider(tools, "Expense desk");
		CapabilityProvider dashboard = provider(tools, "Dashboard");
		CapabilitySupport.provide(scanner, capture);
		CapabilitySupport.provide(desk, capture);
		CapabilitySupport.provide(desk, conversion);

		Traceability traceability = RequirementTests.traceability(traveler, expenses, tools);
		assertThat(traceability.getProviders(capture)).containsExactly(scanner, desk);
		List<Concern> forScanner = traceability.getPurposes(scanner, Concern.class);
		List<Concern> forDesk = traceability.getPurposes(desk, Concern.class);
		assertThat(forScanner).containsExactlyInAnyOrder(typing, oneStep, paidBack);
		assertThat(forDesk).containsAll(forScanner).contains(abroad);
		assertThat(traceability.getPurposes(dashboard, Concern.class)).as("A solution that looks for a problem").isEmpty();
		assertThat(traceability.getPurposes(scanner, Capability.class)).containsExactly(capture, reporting);
	}

	@Test
	void aCapabilityThatNobodyProvidesSatisfiesNothing() {
		assertThat(RequirementTests.traceability(traveler, expenses).getUnsatisfied(Concern.class))
				.containsExactly(paidBack, oneStep, typing, abroad);

		provider(capture, "Scanner");
		Traceability traceability = RequirementTests.traceability(traveler, expenses);
		assertThat(traceability.getUnsatisfied(Concern.class)).containsExactly(paidBack, abroad);
		assertThat(traceability.isSatisfied(reporting)).as("One of its parts is missing").isFalse();
		provider(conversion, "Rates of the central bank");
		assertThat(RequirementTests.traceability(traveler, expenses).isSatisfied(reporting)).isTrue();
	}

	@Test
	void aCapabilityIsACatalogOfItsProviders() {
		CapabilityProvider scanner = provider(capture, "Scanner");
		CapabilityProviderGroup vendor = FACTORY.createCapabilityProviderGroup();
		vendor.setName("Vendor");
		CapabilityProvider suite = provider(vendor, "Suite");
		CapabilityProviderReference listed = FACTORY.createCapabilityProviderReference();
		listed.setTarget(vendor);
		capture.getProviders().add(listed);

		// An element of an architecture is a provider without being described a second time
		ModelElement mobile = RequirementTests.element("Mobile application");
		CapabilityProviderReference system = FACTORY.createCapabilityProviderReference();
		system.setTarget(mobile);
		capture.getProviders().add(system);

		Traceability traceability = RequirementTests.traceability(traveler, expenses, vendor, mobile);
		assertThat(traceability.getProviders(capture)).containsExactly(scanner, suite, mobile);
		assertThat(CapabilitySupport.getCapability(scanner)).isSameAs(capture);
		assertThat(CapabilitySupport.getCapability(suite)).as("Its vendor is listed, and is somewhere else").isNull();
		for (var provider: List.of(scanner, suite, mobile)) {
			assertThat(traceability.getPurposes(provider)).contains(capture, reporting, typing, paidBack);
		}
	}

	@Test
	void aProvisionIsVerified() {
		Requirement accurate = RequirementTests.requirement(capture.getRequirements(), "Nineteen of twenty receipts are read right");
		CapabilityProviderGroup tools = FACTORY.createCapabilityProviderGroup();
		Provision provision = CapabilitySupport.provide(provider(tools, "Scanner"), capture);
		assertThat(RequirementTests.traceability(expenses, tools).isSatisfied(capture)).isTrue();

		RequirementTests.verify(provision, "2026-12-11", false).getEvidence().add(accurate);
		assertThat(provision.getVerdict()).isFalse();
		Traceability traceability = RequirementTests.traceability(expenses, tools);
		assertThat(traceability.isSatisfied(capture)).isFalse();
		assertThat(traceability.getProviders(capture)).as("It is still offered").hasSize(1);
	}

	@Test
	void whatACapabilityDependsOn() {
		CapabilitySupport.depend(reporting, capture, DependencyKind.ENHANCES);
		CapabilityReference elsewhere = FACTORY.createCapabilityReference();
		elsewhere.setTarget(conversion);
		CapabilityGroup shared = FACTORY.createCapabilityGroup();
		shared.getCapabilities().add(elsewhere);
		CapabilitySupport.depend(reporting, elsewhere, DependencyKind.REQUIRES);

		assertThat(reporting.getDependencies()).extracting(d -> d.getKind()).containsExactly(DependencyKind.ENHANCES, DependencyKind.REQUIRES);
		assertThat(CapabilitySupport.resolve(elsewhere)).isSameAs(conversion);
		CapabilityReference circle = FACTORY.createCapabilityReference();
		circle.setTarget(circle);
		assertThat(CapabilitySupport.resolve(circle)).isNull();
	}

	/** What a capability takes is what its parts and its providers take, since all of them are ledgers. */
	@Test
	void whatACapabilityCosts() {
		Dimension calendar = OccupancyFactory.eINSTANCE.createDimension();
		calendar.setId("calendar");
		calendar.setComparator(AccountingSupport.ISO8601);
		Commodity dollar = AccountingFactory.eINSTANCE.createCommodity();
		dollar.setCode("USD");
		Ledger books = AccountingFactory.eINSTANCE.createLedger();
		books.getDimensions().add(calendar);
		books.getCommodities().add(dollar);
		books.setCurrency(dollar);

		cost(provider(capture, "Scanner"), calendar, dollar, "300.00");
		cost(provider(conversion, "Rates"), calendar, dollar, "25.00");
		LocalDate end = LocalDate.parse("2026-12-31");
		assertThat(AccountingSupport.balance(capture, "cost", dollar, end)).isEqualByComparingTo("300.00");
		assertThat(AccountingSupport.balance(reporting, "cost", dollar, end)).isEqualByComparingTo("325.00");
	}

	private static void cost(Ledger ledger, Dimension calendar, Commodity commodity, String amount) {
		Account cost = AccountingFactory.eINSTANCE.createAccount();
		cost.setId("cost");
		cost.setName("Cost");
		cost.getCommodities().add(commodity);
		ledger.getAccounts().add(cost);
		Transaction transaction = AccountingFactory.eINSTANCE.createTransaction();
		transaction.setName("December");
		AccountingSupport.date(transaction, calendar, "2026-12-01");
		transaction.setAmount(new BigDecimal(amount));
		cost.getEntries().add(transaction);
	}

}
