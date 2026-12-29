package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.nasdanika.sdk.runtime.models.core.book.RoleTests.actor;

import java.time.LocalDate;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.example.policy.Policy;
import org.example.policy.Rule;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.ModelElement;
import org.nasdanika.sdk.runtime.models.core.Requirement;
import org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementFactory;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementReference;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction;
import org.nasdanika.sdk.runtime.models.core.requirement.Verifiable;
import org.nasdanika.sdk.runtime.models.core.requirement.Verification;
import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethod;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.util.RequirementSupport;
import org.nasdanika.sdk.runtime.models.core.util.Traceability;

/**
 * The requirements chapter: what the policy asks of an archive, and whether the archive does it.
 */
class RequirementTests {

	final Policy policy = Retention.policy();
	final Rule applications = policy.getRules().get(1);
	final Actor tom = actor("tom", "Tom");
	final VerificationMethod test = method("Test");
	final ModelElement archive = element("Archive");
	final Requirement erase;

	RequirementTests() {
		// tag::requirement[]
		Requirement erase = requirement("Erase when the time is over",
				"The archive shall erase a record within 30 days after its retention period.");
		archive.getRequirements().add(erase); // <1>
		RequirementSupport.derive(erase, applications); // <2>
		// end::requirement[]
		this.erase = erase;
	}

	static ModelElement element(String name) {
		ModelElement element = CoreFactory.eINSTANCE.createModelElement();
		element.setName(name);
		return element;
	}

	// tag::create[]
	static Requirement requirement(String name, String statement) {
		Requirement requirement = CoreFactory.eINSTANCE.createRequirement();
		requirement.setName(name);
		requirement.setStatement(statement); // <1>
		return requirement;
	}
	// end::create[]

	static VerificationMethod method(String name) {
		VerificationMethod method = RequirementFactory.eINSTANCE.createVerificationMethod();
		method.setName(name);
		return method;
	}

	/** Models that are looked at together, as those in one resource set. */
	static ResourceSet models(EObject... roots) {
		ResourceSet models = Retention.resourceSet();
		models.createResource(URI.createURI("memory.xmi")).getContents().addAll(List.of(roots));
		return models;
	}

	// tag::verify[]
	Verification verify(Verifiable verifiable, String date, boolean passed) {
		Verification verification = RequirementFactory.eINSTANCE.createVerification();
		verification.setMethod(test);
		verification.setBy(tom);
		verification.setDate(LocalDate.parse(date));
		verification.setPassed(passed);
		verifiable.getVerifications().add(verification);
		return verification;
	}
	// end::verify[]

	@Test
	void whoSatisfiesIt() {
		// tag::satisfaction[]
		ModelElement purge = element("Nightly purge");
		archive.getElements().add(purge);
		Satisfaction claim = RequirementSupport.satisfy(purge, erase); // <1>
		assertThat(purge.getSatisfactions()).containsExactly(claim);
		assertThat(claim.getVerdict()).isNull(); // <2>
		// end::satisfaction[]

		// tag::verification[]
		verify(claim, "2026-11-30", false).setDocumentation("Backups were not purged.");
		assertThat(claim.getVerdict()).isFalse();
		verify(claim, "2026-12-14", true);
		assertThat(claim.getVerdict()).isTrue(); // <1>
		assertThat(claim.getVerifications()).hasSize(2);
		// end::verification[]
	}

	@Test
	void criteria() {
		// tag::criteria[]
		AcceptanceCriterion records = RequirementFactory.eINSTANCE.createAcceptanceCriterion();
		records.setStatement("A record of last year is not found");
		AcceptanceCriterion backups = RequirementFactory.eINSTANCE.createAcceptanceCriterion();
		backups.setStatement("And neither is it in a backup");
		erase.getAcceptanceCriteria().addAll(List.of(records, backups));

		verify(erase, "2026-12-14", true).getCriteria().add(records);
		assertThat(erase.getVerdict()).isNull(); // <1>
		// end::criteria[]
	}

	@Test
	void aRegulation() {
		// tag::catalog[]
		RequirementCatalog privacy = RequirementFactory.eINSTANCE.createRequirementCatalog();
		privacy.setName("Privacy");
		Requirement purpose = requirement("Purpose",
				"Personal data shall be kept for a stated purpose.");
		Requirement access = requirement("Access",
				"People shall be able to see what is kept about them.");
		privacy.getRequirements().addAll(List.of(purpose, access));

		ModelElement payroll = element("Payroll");
		for (ModelElement system: List.of(archive, payroll)) {
			RequirementReference all = RequirementFactory.eINSTANCE.createRequirementReference();
			all.setTarget(privacy); // <1>
			system.getRequirements().add(all);
		}
		assertThat(archive.getAllRequirements()).containsExactly(erase, purpose, access); // <2>
		// end::catalog[]

		// tag::compliance[]
		RequirementSupport.satisfy(archive, privacy);
		Traceability traceability = new Traceability(models(policy, privacy, archive, payroll));
		assertThat(traceability.isSatisfied(archive.getRequirements().get(1))).isTrue();
		assertThat(traceability.isSatisfied(payroll.getRequirements().get(0))).isFalse(); // <1>
		// end::compliance[]
	}

	@Test
	void bothWays() {
		ModelElement purge = element("Nightly purge");
		archive.getElements().add(purge);
		RequirementSupport.satisfy(purge, erase);

		// tag::trace[]
		Traceability traceability = new Traceability(models(policy, archive)); // <1>
		assertThat(traceability.getPurposes(purge)).containsExactly(erase, applications); // <2>
		assertThat(traceability.getDerived(applications)).containsExactly(erase); // <3>
		assertThat(traceability.isSatisfied(applications)).isTrue();
		assertThat(traceability.isSatisfied(policy.getRules().get(0))).isFalse(); // <4>
		// end::trace[]
	}

}
