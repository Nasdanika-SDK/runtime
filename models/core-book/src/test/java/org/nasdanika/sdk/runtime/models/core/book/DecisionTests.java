package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.nasdanika.sdk.runtime.models.core.book.RequirementTests.element;
import static org.nasdanika.sdk.runtime.models.core.book.RoleTests.actor;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.Concern;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.ModelElement;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AlternativeCatalog;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisFactory;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Criterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.DirectWeight;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.EvidenceKind;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Judgment;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Binding;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingFactory;
import org.nasdanika.sdk.runtime.models.core.decision.binding.DecisionSpace;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Embodiment;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.util.DecisionSupport;
import org.nasdanika.sdk.runtime.models.core.util.RequirementSupport;

/**
 * The decisions chapter: where an archive keeps what it keeps, and why there.
 */
class DecisionTests {

	private static final AnalysisFactory ANALYSIS = AnalysisFactory.eINSTANCE;

	final Actor nadia = actor("nadia", "Nadia");
	final Actor tom = actor("tom", "Tom");
	final ModelElement archive = element("Archive");
	final VariationPoint storage;
	final Alternative cloud;
	final Alternative basement;
	final VariationPoint region;

	DecisionTests() {
		// tag::variation-point[]
		VariationPoint storage = variationPoint(archive, "Storage"); // <1>
		Alternative cloud = alternative(storage, "Cloud storage");
		Alternative basement = alternative(storage, "Our own servers");

		VariationPoint region = variationPoint(archive, "Region");
		alternative(region, "Canada");
		alternative(region, "Europe");
		DecisionSupport.open(cloud, region); // <2>
		assertThat(archive.getOpenVariationPoints()).containsExactly(storage); // <3>
		// end::variation-point[]
		this.storage = storage;
		this.cloud = cloud;
		this.basement = basement;
		this.region = region;
	}

	static VariationPoint variationPoint(VariableElement element, String name) {
		VariationPoint point = BindingFactory.eINSTANCE.createVariationPoint();
		point.setName(name);
		element.getVariationPoints().add(point);
		return point;
	}

	static Alternative alternative(AlternativeCatalog catalog, String name) {
		Alternative alternative = ANALYSIS.createAlternative();
		alternative.setName(name);
		catalog.getAlternatives().add(alternative);
		return alternative;
	}

	private static Criterion criterion(Analysis analysis, String name, String unit) {
		Criterion criterion = ANALYSIS.createCriterion();
		criterion.setName(name);
		criterion.setUnit(unit);
		analysis.getCriteria().add(criterion);
		return criterion;
	}

	// tag::evaluation[]
	static Evaluation evaluation(Actor expert, Comparand evaluated,
			AbstractCriterion criterion, String value) {
		Evaluation evaluation = ANALYSIS.createEvaluation();
		evaluation.setExpert(expert);
		evaluation.setEvaluated(evaluated);
		evaluation.setCriterion(criterion);
		evaluation.setValue(value); // <1>
		return evaluation;
	}
	// end::evaluation[]

	@Test
	void aDecisionIsMadeAndMadeAgain() {
		// tag::binding[]
		Binding toCloud = DecisionSupport.bind(archive.getBindings(), cloud); // <1>
		toCloud.setBoundBy(nadia);
		toCloud.setBoundOn(LocalDate.parse("2026-03-02"));
		toCloud.setRationale("Nobody has to change disks.");
		toCloud.setRevisitTrigger("The bill is more than 2000 dollars a month"); // <2>
		assertThat(archive.getOpenVariationPoints()).containsExactly(region); // <3>
		// end::binding[]

		// tag::superseded[]
		Binding home = DecisionSupport.bind(archive.getBindings(), basement);
		home.setBoundBy(nadia);
		home.setBoundOn(LocalDate.parse("2026-12-14"));
		home.setRationale("The bill was 2300 dollars in November.");
		home.setSupersedes(toCloud); // <1>
		assertThat(archive.getCurrentBindings()).containsExactly(home);
		assertThat(archive.getOpenVariationPoints()).isEmpty(); // <2>
		assertThat(DecisionSupport.check(archive)).isEmpty(); // <3>
		// end::superseded[]
	}

	@Test
	void whoSaidWhat() {
		Concern cheap = CoreFactory.eINSTANCE.createConcern();
		cheap.setName("What does it cost to keep this?");

		// tag::analysis[]
		Analysis analysis = ANALYSIS.createAnalysis();
		analysis.setQuestion("Where does the archive keep its records?");
		analysis.getComparands().addAll(storage.getAlternatives()); // <1>
		archive.getAnalyses().add(analysis);
		Criterion cost = criterion(analysis, "Cost", "USD a month");
		Criterion effort = criterion(analysis, "Effort", "hours a month");
		RequirementSupport.derive(cost, cheap); // <2>
		// end::analysis[]

		// tag::judgments[]
		Evaluation guess = evaluation(tom, cloud, cost, "1500");
		Evaluation bill = evaluation(tom, cloud, cost, "2300");
		bill.setKind(EvidenceKind.MEASURED); // <1>
		bill.setOverrides(guess); // <2>
		DirectWeight weight = ANALYSIS.createDirectWeight(); // <3>
		weight.setExpert(nadia);
		weight.setCriterion(cost);
		weight.setWeight(0.7);
		List<Judgment> judgments = List.of(guess, bill, weight,
				evaluation(tom, basement, cost, "900"), evaluation(tom, basement, effort, "16"));
		analysis.getJudgments().addAll(judgments);
		assertThat(analysis.getCurrentJudgments()).hasSize(4).doesNotContain(guess);
		// end::judgments[]
	}

	@Test
	void editions() {
		// tag::embodiments[]
		DecisionSpace editions = BindingFactory.eINSTANCE.createDecisionSpace();
		VariationPoint copies = variationPoint(editions, "Copies");
		Alternative one = alternative(copies, "One");
		Alternative three = alternative(copies, "Three");
		for (Alternative chosen: List.of(one, three)) {
			Embodiment edition = BindingFactory.eINSTANCE.createEmbodiment(); // <1>
			editions.getEmbodiments().add(edition);
			DecisionSupport.bind(edition.getBindings(), chosen);
			assertThat(DecisionSupport.check(editions, edition.getBindings())).isEmpty();
		}
		assertThat(editions.getOpenVariationPoints()).containsExactly(copies); // <2>
		// end::embodiments[]
	}

}
