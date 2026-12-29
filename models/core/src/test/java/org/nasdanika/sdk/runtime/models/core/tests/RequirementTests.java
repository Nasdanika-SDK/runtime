package org.nasdanika.sdk.runtime.models.core.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.Concern;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.ModelElement;
import org.nasdanika.sdk.runtime.models.core.Requirement;
import org.nasdanika.sdk.runtime.models.core.Stakeholder;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.flow.Activity;
import org.nasdanika.sdk.runtime.models.core.flow.FlowFactory;
import org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement;
import org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementFactory;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementReference;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;
import org.nasdanika.sdk.runtime.models.core.requirement.Verifiable;
import org.nasdanika.sdk.runtime.models.core.requirement.Verification;
import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethod;
import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog;
import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodReference;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.core.util.RequirementSupport;
import org.nasdanika.sdk.runtime.models.core.util.Traceability;

/**
 * Requirements: where they come from, what claims to satisfy them, and who has checked.
 */
class RequirementTests {

	private static final RequirementFactory FACTORY = RequirementFactory.eINSTANCE;

	static Requirement requirement(List<? super Requirement> holder, String name) {
		Requirement requirement = CoreFactory.eINSTANCE.createRequirement();
		requirement.setId(KeySupport.slug(name));
		requirement.setName(name);
		holder.add(requirement);
		return requirement;
	}

	private static RequirementCatalog catalog(String name) {
		RequirementCatalog catalog = FACTORY.createRequirementCatalog();
		catalog.setId(KeySupport.slug(name));
		catalog.setName(name);
		return catalog;
	}

	private static RequirementReference take(Satisfier satisfier, AbstractRequirement target) {
		RequirementReference reference = FACTORY.createRequirementReference();
		reference.setId(target.getId());
		reference.setTarget(target);
		satisfier.getRequirements().add(reference);
		return reference;
	}

	private static AcceptanceCriterion criterion(Requirement requirement, String id, String statement) {
		AcceptanceCriterion criterion = FACTORY.createAcceptanceCriterion();
		criterion.setId(id);
		criterion.setStatement(statement);
		requirement.getAcceptanceCriteria().add(criterion);
		return criterion;
	}

	static Verification verify(Verifiable verifiable, String date, Boolean passed, AcceptanceCriterion... criteria) {
		Verification verification = FACTORY.createVerification();
		verification.setDate(date == null ? null : LocalDate.parse(date));
		verification.setPassed(passed);
		verification.getCriteria().addAll(List.of(criteria));
		verifiable.getVerifications().add(verification);
		return verification;
	}

	static ModelElement element(String name) {
		ModelElement element = CoreFactory.eINSTANCE.createModelElement();
		element.setId(KeySupport.slug(name));
		element.setName(name);
		return element;
	}

	static ResourceSet resourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		resourceSet.getPackageRegistry().put(CorePackage.eNS_URI, CorePackage.eINSTANCE);
		return resourceSet;
	}

	@Test
	void aRequirementComesFromAConcernAndAnElementSatisfiesIt() {
		Stakeholder customer = CoreFactory.eINSTANCE.createStakeholder();
		customer.setName("Customer");
		Concern concern = CoreFactory.eINSTANCE.createConcern();
		concern.setName("What happens with my claim?");
		customer.getConcerns().add(concern);

		ModelElement portal = element("Claims portal");
		Requirement status = requirement(portal.getRequirements(), "Status of a claim");
		status.setStatement("When a customer opens a claim, the portal shall show its status within two seconds.");
		RequirementSupport.derive(status, concern).setDocumentation("Customers call when they do not see the status.");
		ModelElement page = element("Claim page");
		portal.getElements().add(page);

		assertThat(status.getSubject()).isSameAs(portal);
		assertThat(status.getDerivations()).singleElement().satisfies(derivation -> assertThat(derivation.getTarget()).isSameAs(concern));

		Traceability before = traceability(customer, portal);
		assertThat(before.getDerived(concern)).containsExactly(status);
		assertThat(before.getUnsatisfied(Concern.class)).containsExactly(concern);

		Satisfaction satisfaction = RequirementSupport.satisfy(page, status);
		assertThat(page.getSatisfactions()).containsExactly(satisfaction);

		Traceability after = traceability(customer, portal);
		assertThat(after.getSatisfactions(status)).containsExactly(satisfaction);
		assertThat(after.isSatisfied(status)).isTrue();
		assertThat(after.getUnsatisfied(Concern.class)).isEmpty();
		assertThat(after.getPurposes(page)).containsExactly(status, concern);
	}

	/** In a resource set, as models that were loaded are. */
	static Traceability traceability(EObject... roots) {
		ResourceSet resourceSet = resourceSet();
		resourceSet.createResource(URI.createURI("memory.xmi")).getContents().addAll(List.of(roots));
		return new Traceability(resourceSet);
	}

	@Test
	void aRegulationIsTakenOnWithAReferenceAndNotCopied() {
		RequirementCatalog regulation = catalog("Records regulation");
		RequirementCatalog retention = catalog("Retention");
		regulation.getRequirements().add(retention);
		Requirement keep = requirement(retention.getRequirements(), "Keep for seven years");
		Requirement erase = requirement(retention.getRequirements(), "Erase after ten years");
		Requirement log = requirement(regulation.getRequirements(), "Log every access");

		ModelElement archive = element("Archive");
		take(archive, regulation);
		take(archive, log); // Already in the regulation
		Requirement own = requirement(archive.getRequirements(), "Search by customer");
		ModelElement mail = element("Mail server");
		RequirementReference mailRetention = take(mail, retention);

		assertThat(archive.getAllRequirements()).containsExactly(keep, erase, log, own);
		assertThat(mail.getAllRequirements()).containsExactly(keep, erase);
		assertThat(retention.getCatalog()).isSameAs(regulation);
		assertThat(keep.getSubject()).isNull();

		// Each says for itself that it satisfies the regulation, and nobody says it for the other
		RequirementSupport.satisfy(archive, regulation);
		Traceability traceability = traceability(regulation, archive, mail);
		assertThat(archive.getRequirements().subList(0, 2)).allSatisfy(reference -> assertThat(traceability.isSatisfied(reference)).isTrue());
		assertThat(traceability.getSatisfactions(mailRetention)).isEmpty();
		assertThat(traceability.getUnsatisfied(RequirementReference.class)).containsExactly(mailRetention);
		assertThat(traceability.getUnsatisfied(Requirement.class)).containsExactly(own);

		// By a part of it, and by a requirement that says what it means there
		ModelElement store = element("Mail store");
		mail.getElements().add(store);
		RequirementSupport.satisfy(store, keep);
		Requirement purge = requirement(mail.getRequirements(), "Purge every January");
		RequirementSupport.derive(purge, erase);
		assertThat(traceability(regulation, archive, mail).isSatisfied(mailRetention)).isFalse();
		verify(purge, "2026-12-20", true);
		assertThat(traceability(regulation, archive, mail).isSatisfied(mailRetention)).isTrue();
	}

	@Test
	void aRequirementHoldsIfThoseThatRefineItDo() {
		ModelElement portal = element("Portal");
		Requirement available = requirement(portal.getRequirements(), "Available");
		Requirement redundant = requirement(available.getRequirements(), "No single point of failure");
		Requirement restored = requirement(available.getRequirements(), "Restored within an hour");
		ModelElement cluster = element("Cluster");
		RequirementSupport.satisfy(cluster, redundant);
		Satisfaction backup = RequirementSupport.satisfy(cluster, restored);
		backup.setPartial(true);
		assertThat(traceability(portal, cluster).getUnsatisfied(Requirement.class)).containsExactly(available, restored);

		backup.setPartial(false);
		assertThat(traceability(portal, cluster).isSatisfied(available)).isTrue();

		// A drill was a failure, and that is worth more than the claim
		verify(backup, "2026-12-01", false);
		assertThat(traceability(portal, cluster).isSatisfied(available)).isFalse();
		verify(backup, "2026-12-15", true);
		assertThat(traceability(portal, cluster).isSatisfied(available)).isTrue();
		verify(available, "2026-12-20", false);
		assertThat(traceability(portal, cluster).isSatisfied(available)).isFalse();
	}

	@Test
	void theLastVerificationOfEachCriterionCounts() {
		Requirement status = requirement(element("Portal").getRequirements(), "Status of a claim");
		assertThat(status.getVerdict()).isNull();
		verify(status, "2026-12-01", true);
		assertThat(status.getVerdict()).isTrue();

		Requirement fast = requirement(element("Portal").getRequirements(), "Fast");
		AcceptanceCriterion median = criterion(fast, "median", "Half of the pages take less than a second");
		AcceptanceCriterion slowest = criterion(fast, "slowest", "No page takes more than five seconds");
		verify(fast, "2026-12-02", true, median);
		assertThat(fast.getVerdict()).as("The other one has not been checked").isNull();
		verify(fast, "2026-12-03", false, slowest);
		assertThat(fast.getVerdict()).isFalse();
		verify(fast, "2026-12-01", true, slowest); // Written down later, and done before
		assertThat(fast.getVerdict()).isFalse();
		verify(fast, "2026-12-04", null, slowest); // It did not tell
		assertThat(fast.getVerdict()).isFalse();
		verify(fast, "2026-12-05", true, slowest);
		assertThat(fast.getVerdict()).isTrue();
		verify(fast, "2026-12-06", false); // As a whole, which is every criterion
		assertThat(fast.getVerdict()).isFalse();

		// The criteria of a reference and of a claim are those of the requirement
		RequirementReference reference = take(element("Mobile application"), fast);
		verify(reference, "2026-12-07", true, median);
		assertThat(reference.getVerdict()).isNull();
		verify(reference, "2026-12-07", true, slowest);
		assertThat(reference.getVerdict()).isTrue();
		assertThat(fast.getVerdict()).as("Another element").isFalse();
	}

	@Test
	void whoCheckedAndHow() {
		VerificationMethodCatalog standard = FACTORY.createVerificationMethodCatalog();
		standard.setName("Verification methods");
		for (String name: List.of("Test", "Inspection", "Analysis", "Demonstration")) {
			VerificationMethod method = FACTORY.createVerificationMethod();
			method.setId(KeySupport.slug(name));
			method.setName(name);
			standard.getMethods().add(method);
		}
		VerificationMethodCatalog own = FACTORY.createVerificationMethodCatalog();
		VerificationMethod interview = FACTORY.createVerificationMethod();
		interview.setId("interview");
		interview.setName("Interview");
		own.getMethods().add(interview);
		VerificationMethodReference all = FACTORY.createVerificationMethodReference();
		all.setId("standard");
		all.setTarget(standard);
		own.getMethods().add(all);
		assertThat(KeySupport.check(own)).isEmpty();
		assertThat(interview.getCatalog()).isSameAs(own);

		// A concern that somebody has assumed is not one that customers have confirmed
		Actor analyst = RoleFactory.eINSTANCE.createActor();
		analyst.setName("Analyst");
		Concern concern = CoreFactory.eINSTANCE.createConcern();
		concern.setName("What happens with my claim?");
		assertThat(concern.getVerdict()).isNull();
		Verification interviews = verify(concern, "2026-11-20", true);
		interviews.setMethod(interview);
		interviews.setBy(analyst);
		interviews.setDocumentation("Eight of ten customers have asked for it without being prompted.");
		assertThat(concern.getVerdict()).isTrue();
	}

	@Test
	void anActivityAndWorkHaveRequirementsToo() {
		Activity review = FlowFactory.eINSTANCE.createActivity();
		review.setName("Review");
		Requirement twoPeople = requirement(review.getRequirements(), "Two people review");
		assertThat(twoPeople.getSubject()).isSameAs(review);

		Work migration = CoreFactory.eINSTANCE.createWork();
		migration.setName("Migration");
		Requirement noDowntime = requirement(migration.getRequirements(), "No downtime");
		Work writing = CoreFactory.eINSTANCE.createWork();
		writing.setName("Describe how that is measured");
		noDowntime.getWork().add(writing);
		assertThat(migration.getAllRequirements()).containsExactly(noDowntime);
		assertThat(migration.getAllWork()).as("Work on a requirement is not a part of the work it is on").doesNotContain(writing);
		assertThat(noDowntime.getAllWork()).containsExactly(writing);
	}

	@Test
	void whatGoesInACircleComesToAnEnd() {
		ModelElement one = element("One");
		RequirementReference first = FACTORY.createRequirementReference();
		RequirementReference second = FACTORY.createRequirementReference();
		first.setTarget(second);
		second.setTarget(first);
		one.getRequirements().addAll(List.of(first, second));
		assertThat(RequirementSupport.resolve(first)).isNull();
		assertThat(one.getAllRequirements()).isEmpty();

		Requirement chicken = requirement(one.getRequirements(), "Chicken");
		Requirement egg = requirement(one.getRequirements(), "Egg");
		RequirementSupport.derive(chicken, egg);
		RequirementSupport.derive(egg, chicken);
		Traceability traceability = traceability(one);
		assertThat(traceability.isSatisfied(chicken)).isFalse();
		assertThat(traceability.isSatisfied(first)).isFalse();
		assertThat(traceability.getPurposes(chicken)).containsExactly(egg);
	}

	/** A regulation, a chapter of it, a system and a requirement of the system, each in a file of its own. */
	@Test
	void requirementsInFilesOfTheirOwn(@TempDir Path directory) throws IOException {
		RequirementCatalog regulation = catalog("Records regulation");
		RequirementCatalog retention = catalog("Retention");
		regulation.getRequirements().add(retention);
		Requirement keep = requirement(retention.getRequirements(), "Keep for seven years");
		ModelElement archive = element("Archive");
		take(archive, keep);
		Requirement search = requirement(archive.getRequirements(), "Search by customer");
		RequirementSupport.satisfy(archive, keep);

		ResourceSet resourceSet = resourceSet();
		Map<String, EObject> files = Map.of("regulation", regulation, "retention", retention, "archive", archive, "search", search);
		files.forEach((name, root) -> resourceSet.createResource(uri(directory, name)).getContents().add(root));
		for (Resource resource: resourceSet.getResources()) {
			resource.save(null);
		}
		assertThat(Files.readString(directory.resolve("archive.xmi"))).contains("retention.xmi#//@requirements[id='keep-for-seven-years']");
		assertThat(Files.readString(directory.resolve("regulation.xmi"))).as("It does not know who satisfies it").doesNotContain("archive");

		// From the system to the regulation
		ModelElement loaded = (ModelElement) resourceSet().getResource(uri(directory, "archive"), true).getContents().getFirst();
		assertThat(loaded.getAllRequirements()).extracting(r -> r.getName()).containsExactly("Keep for seven years", "Search by customer");
		assertThat(loaded.getAllRequirements().getFirst().getCatalog().getCatalog().getName()).isEqualTo("Records regulation");

		// From a file with one requirement to what it is on
		Requirement alone = (Requirement) resourceSet().getResource(uri(directory, "search"), true).getContents().getFirst();
		assertThat(alone.getSubject()).isInstanceOfSatisfying(ModelElement.class, subject -> assertThat(subject.getName()).isEqualTo("Archive"));

		// The parts in other files are looked at too
		Traceability traceability = new Traceability(resourceSet().getResource(uri(directory, "archive"), true));
		assertThat(traceability.getUnsatisfied(Requirement.class)).extracting(Requirement::getName).containsExactly("Search by customer");
	}

	private static URI uri(Path directory, String name) {
		return URI.createFileURI(directory.resolve(name + ".xmi").toString());
	}

}
