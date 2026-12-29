package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.nasdanika.sdk.runtime.models.core.book.RequirementTests.element;
import static org.nasdanika.sdk.runtime.models.core.book.RequirementTests.models;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.Concern;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.ModelElement;
import org.nasdanika.sdk.runtime.models.core.Need;
import org.nasdanika.sdk.runtime.models.core.PainPoint;
import org.nasdanika.sdk.runtime.models.core.Stakeholder;
import org.nasdanika.sdk.runtime.models.core.capability.Capability;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityCatalog;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityFactory;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProvider;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderReference;
import org.nasdanika.sdk.runtime.models.core.capability.DependencyKind;
import org.nasdanika.sdk.runtime.models.core.util.CapabilitySupport;
import org.nasdanika.sdk.runtime.models.core.util.RequirementSupport;
import org.nasdanika.sdk.runtime.models.core.util.Traceability;

/**
 * The capabilities chapter: what records management is made of, for whom, and which tool does what.
 */
class CapabilityTests {

	final Stakeholder clerk = CoreFactory.eINSTANCE.createStakeholder();
	final PainPoint paper = concern(CoreFactory.eINSTANCE.createPainPoint(), "Records arrive as paper");
	final Need find = concern(CoreFactory.eINSTANCE.createNeed(), "Find a record by customer");
	final Need prove = concern(CoreFactory.eINSTANCE.createNeed(), "Prove that a record was erased");

	final Capability records;
	final Capability capture;
	final Capability search;
	final Capability erasure;

	CapabilityTests() {
		// tag::map[]
		Capability records = capability(null, "Records management"); // <1>
		Capability capture = capability(records, "Capture");
		Capability search = capability(records, "Search");
		Capability erasure = capability(records, "Erasure");
		CapabilitySupport.depend(search, capture, DependencyKind.REQUIRES); // <2>

		RequirementSupport.satisfy(capture, paper); // <3>
		RequirementSupport.satisfy(search, find);
		RequirementSupport.satisfy(erasure, prove);
		// end::map[]
		this.records = records;
		this.capture = capture;
		this.search = search;
		this.erasure = erasure;
	}

	private <T extends Concern> T concern(T concern, String name) {
		concern.setName(name);
		clerk.getConcerns().add(concern);
		return concern;
	}

	static Capability capability(CapabilityCatalog catalog, String name) {
		Capability capability = CapabilityFactory.eINSTANCE.createCapability();
		capability.setName(name);
		if (catalog != null) {
			catalog.getCapabilities().add(capability);
		}
		return capability;
	}

	static CapabilityProvider provider(String name) {
		CapabilityProvider provider = CapabilityFactory.eINSTANCE.createCapabilityProvider();
		provider.setName(name);
		return provider;
	}

	@Test
	void whoProvidesIt() {
		// tag::providers[]
		CapabilityProvider scanner = provider("Scanner");
		capture.getProviders().add(scanner); // <1>

		ModelElement archive = element("Archive");
		CapabilityProviderReference system =
				CapabilityFactory.eINSTANCE.createCapabilityProviderReference();
		system.setTarget(archive); // <2>
		search.getProviders().add(system);

		CapabilitySupport.provide(scanner, search).setPartial(true); // <3>

		Traceability traceability = new Traceability(models(clerk, records, archive));
		assertThat(traceability.getProviders(search)).containsExactly(archive, scanner);
		assertThat(traceability.getUnsatisfied(Concern.class)).containsExactly(prove); // <4>
		// end::providers[]
	}

	@Test
	void twoToolsForOneProblem() {
		// tag::compare[]
		CapabilityProvider suite = provider("Records suite");
		CapabilitySupport.provide(suite, capture);
		CapabilitySupport.provide(suite, search);
		CapabilityProvider script = provider("Script of the night shift");
		CapabilitySupport.provide(script, erasure);
		CapabilityProvider dashboard = provider("Dashboard");

		Traceability traceability = new Traceability(models(clerk, records, suite, script, dashboard));
		assertThat(traceability.getPurposes(suite, Concern.class)).containsExactly(paper, find); // <1>
		assertThat(traceability.getPurposes(script, Concern.class)).containsExactly(prove); // <2>
		assertThat(traceability.getPurposes(dashboard, Concern.class)).isEmpty(); // <3>
		// end::compare[]
		assertThat(List.of(suite, script, dashboard)).allSatisfy(provider -> assertThat(provider.getCatalog()).isNull());
	}

}
