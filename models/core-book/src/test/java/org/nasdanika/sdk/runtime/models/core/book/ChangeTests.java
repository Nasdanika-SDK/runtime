package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.change.ChangeDescription;
import org.eclipse.emf.ecore.change.util.ChangeRecorder;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.example.policy.Policy;
import org.example.policy.Rule;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.base.BaseFactory;
import org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator;
import org.nasdanika.sdk.runtime.models.core.change.ChangeFactory;
import org.nasdanika.sdk.runtime.models.core.change.ChangeMode;
import org.nasdanika.sdk.runtime.models.core.change.SetChange;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;

/**
 * Changes, and the kinds that carry them.
 */
class ChangeTests {

	/** Applies one kind of change, with no checks of its mode. */
	// tag::apply[]
	static void apply(SetChange change, EObject host) {
		Object selected = change.getSelector() == null
				? List.of(host)
				: change.getSelector().evaluate(Map.of("host", host)); // <1>
		for (Object object : (Iterable<?>) selected) {
			EObject target = (EObject) object;
			EStructuralFeature feature = target.eClass().getEStructuralFeature(change.getFeature());
			target.eSet(feature, EcoreUtil.createFromString( // <2>
					(EDataType) feature.getEType(), change.getLiteral()));
		}
	}
	// end::apply[]

	@Test
	void aChangeIsAPlanUntilItIsApplied() {
		// tag::change[]
		ScriptEvaluator shortest = BaseFactory.eINSTANCE.createScriptEvaluator();
		shortest.setLanguage("groovy");
		shortest.setScript("host.rules.findAll { it.retention == 'P1Y' }");

		SetChange longer = ChangeFactory.eINSTANCE.createSetChange();
		longer.setDocumentation("A year is over before the audit that asks about it.");
		longer.setSelector(shortest); // <1>
		longer.setFeature("retention"); // <2>
		longer.setLiteral("P2Y");
		// end::change[]

		// tag::apply-change[]
		Policy policy = Retention.policy();
		ChangeRecorder recorder = new ChangeRecorder(policy);
		apply(longer, policy);
		ChangeDescription undo = recorder.endRecording(); // <1>
		// end::apply-change[]
		assertThat(policy.getRules()).extracting(Rule::getRetention).containsExactly("P7Y", "P2Y");
		undo.apply();
		assertThat(policy.getRules()).extracting(Rule::getRetention).containsExactly("P7Y", "P1Y");
	}

	@Test
	void aKindLivesInACatalogAndConfigures(@TempDir Path directory) throws IOException {
		// tag::kind[]
		SetChange yearly = ChangeFactory.eINSTANCE.createSetChange(); // <1>
		yearly.setFeature("reviewMonths");
		yearly.setLiteral("12");
		yearly.setMode(ChangeMode.CONSTRAINT);

		Kind regulatory = KindFactory.eINSTANCE.createKind();
		regulatory.setId("regulatory");
		regulatory.setName("Regulatory");
		regulatory.getChanges().add(yearly);

		KindCatalog catalog = KindFactory.eINSTANCE.createKindCatalog();
		catalog.setName("Kinds of policies");
		catalog.getKinds().add(regulatory);
		// end::kind[]

		// tag::classify[]
		Policy policy = Retention.policy();
		KindReference use = KindFactory.eINSTANCE.createKindReference(); // <1>
		use.setTarget(regulatory);
		policy.getKinds().add(use);

		ResourceSet resourceSet = Retention.resourceSet();
		Resource kinds = resourceSet.createResource(Retention.uri(directory, "kinds.xmi"));
		kinds.getContents().add(catalog);
		Resource policies = resourceSet.createResource(Retention.uri(directory, "retention.xmi"));
		policies.getContents().add(policy);
		kinds.save(null);
		policies.save(null);

		Resource loaded = Retention.resourceSet().getResource(policies.getURI(), true); // <2>
		Policy loadedPolicy = (Policy) loaded.getContents().get(0);
		Kind kind = ((KindReference) loadedPolicy.getKinds().get(0)).getTarget();
		// end::classify[]
		assertThat(kind.getName()).isEqualTo("Regulatory");
		assertThat(kind.eResource().getURI().lastSegment()).isEqualTo("kinds.xmi");

		assertThat(loadedPolicy.getReviewMonths()).isEqualTo(24);
		apply((SetChange) kind.getChanges().get(0), loadedPolicy);
		assertThat(loadedPolicy.getReviewMonths()).isEqualTo(12);
	}

}
