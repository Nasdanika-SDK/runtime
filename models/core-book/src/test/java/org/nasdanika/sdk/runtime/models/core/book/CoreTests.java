package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.example.policy.Policy;
import org.example.policy.PolicyPackage;
import org.example.policy.Rule;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.DocumentCatalog;
import org.nasdanika.sdk.runtime.models.core.TextDocument;
import org.nasdanika.sdk.runtime.models.core.base.BaseFactory;
import org.nasdanika.sdk.runtime.models.core.base.DocumentReference;
import org.nasdanika.sdk.runtime.models.core.base.GitMarker;
import org.nasdanika.sdk.runtime.models.core.base.Marker;
import org.nasdanika.sdk.runtime.models.core.base.NamedElement;
import org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator;
import org.nasdanika.sdk.runtime.models.core.related.RelatedFactory;
import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;

class CoreTests {

	@Test
	void aPolicyIsSavedAndLoaded(@TempDir Path directory) throws IOException {
		// tag::save[]
		Policy policy = Retention.policy();
		Resource resource = Retention.resourceSet()
				.createResource(Retention.uri(directory, "retention.xmi"));
		resource.getContents().add(policy);
		resource.save(null);

		Resource loaded = Retention.resourceSet().getResource(resource.getURI(), true);
		NamedElement element = (NamedElement) loaded.getContents().get(0); // <1>
		// end::save[]
		assertThat(element).isInstanceOf(Policy.class);
		assertThat(element.getName()).isEqualTo("Records retention");
		assertThat(((Policy) element).getRules()).extracting(Rule::getRetention).containsExactly("P7Y", "P1Y");
	}

	@Test
	void whoeverRefersToAnElementIsFound() {
		// tag::replaces[]
		Policy filing = Retention.policy();
		filing.setName("Paper records");
		Policy retention = Retention.policy();
		Relationship replaces = RelatedFactory.eINSTANCE.createRelationship();
		replaces.setName("replaces");
		replaces.setTarget(filing);
		retention.getRelationships().add(replaces);
		// end::replaces[]
		Retention.resourceSet().createResource(URI.createURI("policies.xmi")).getContents().addAll(List.of(filing, retention));

		// tag::referrers[]
		List<EObject> referrers = filing.getReferrers(RelatedPackage.Literals.RELATIONSHIP__TARGET); // <1>
		// end::referrers[]
		assertThat(referrers).containsExactly(replaces);
	}

	@Test
	void documentationIsDocuments() {
		// tag::documentation[]
		Policy policy = Retention.policy();
		policy.setDocumentation("How long we keep what we write down."); // <1>

		TextDocument background = CoreFactory.eINSTANCE.createTextDocument();
		background.setName("Background");
		background.setSummary("Why seven years, and who asked for it");
		background.setContentRef("retention/background.adoc"); // <2>
		policy.getDocuments().add(background);

		DocumentCatalog exceptions = CoreFactory.eINSTANCE.createDocumentCatalog(); // <3>
		exceptions.setName("Exceptions");
		exceptions.setDocumentation("When a document is kept for longer.");
		TextDocument hold = CoreFactory.eINSTANCE.createTextDocument();
		hold.setName("Legal hold");
		hold.setContent("What a **legal hold** covers is kept until the hold ends.");
		exceptions.getDocuments().add(hold);
		policy.getDocuments().add(exceptions);

		DocumentReference shared = BaseFactory.eINSTANCE.createDocumentReference(); // <4>
		shared.setTarget(hold);
		Policy mail = Retention.policy();
		mail.setDocumentation(shared);
		// end::documentation[]

		// tag::documentation-text[]
		assertThat(policy.getDocumentationText()).isEqualTo("How long we keep what we write down.");
		assertThat(mail.getDocumentationText()).startsWith("What a **legal hold** covers"); // <1>
		assertThat(background.getTextFormat()).isEqualTo("asciidoc"); // <2>
		// end::documentation-text[]
	}

	@Test
	void markersSayWhereAnElementCameFrom() {
		// tag::markers[]
		Policy policy = Retention.policy();
		GitMarker source = BaseFactory.eINSTANCE.createGitMarker();
		source.setPath("policies/retention.md"); // <1>
		source.setPosition("12:1");
		source.setHead("8c1f2ab");
		source.setBranch("main");
		source.getRemotes().put("origin", "https://git.example.org/policies.git");
		policy.getMarkers().add(source);

		Marker review = BaseFactory.eINSTANCE.createMarker();
		review.setFeature(PolicyPackage.Literals.POLICY__REVIEW_MONTHS.getName()); // <2>
		review.setLocation("minutes/2026-11-03.md");
		review.setComment("Agreed in the November meeting");
		policy.getMarkers().add(review);
		// end::markers[]
		assertThat(policy.getMarkers()).extracting(Marker::getFeature).containsExactly(null, "reviewMonths");
	}

	@Test
	void anEvaluatorIsARuleInTheModel() {
		// tag::evaluator[]
		ScriptEvaluator shortLived = BaseFactory.eINSTANCE.createScriptEvaluator();
		shortLived.setLanguage("groovy"); // <1>
		shortLived.setScript(
				"policy.rules.findAll { java.time.Period.parse(it.retention).years < 2 }.name");
		shortLived.setDocumentation("Rules that somebody has to act on within two years");

		Object names = shortLived.evaluate(Map.of("policy", Retention.policy())); // <2>
		// end::evaluator[]
		assertThat(names).isEqualTo(List.of("Delete job applications after a year"));
	}

	@Test
	void threeEvaluatorsAreDeclaredAndDoNotEvaluate() {
		for (var evaluator: List.of(BaseFactory.eINSTANCE.createGroovyEvaluator(), BaseFactory.eINSTANCE.createSpelEvaluator(), BaseFactory.eINSTANCE.createXPathEvaluator())) {
			assertThatThrownBy(() -> evaluator.evaluate()).isInstanceOf(UnsupportedOperationException.class);
		}
	}

}
