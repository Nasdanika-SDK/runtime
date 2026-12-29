package org.nasdanika.sdk.runtime.models.core.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.ModelElement;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AlternativeCatalog;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisFactory;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Criterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionCatalog;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionReference;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.DirectWeight;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.EvidenceKind;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Narrative;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.PairwiseComparison;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Parameter;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Result;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.ResultEntry;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Binding;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingFactory;
import org.nasdanika.sdk.runtime.models.core.decision.binding.DecisionSpace;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Embodiment;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration;
import org.nasdanika.sdk.runtime.models.core.decision.binding.ParameterValue;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.DecisionSupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;

/**
 * Decisions: what there is to choose from and by, what everybody said, and what was chosen.
 */
class DecisionTests {

	private static final AnalysisFactory ANALYSIS = AnalysisFactory.eINSTANCE;

	private static final BindingFactory BINDING = BindingFactory.eINSTANCE;

	/** Where to run a portal: the cloud opens the choice of a region and of a database, and the data center only the latter. */
	private final ModelElement portal = RequirementTests.element("Portal");

	private final VariationPoint hosting = variationPoint(portal, "Hosting");
	private final Alternative cloud = alternative(hosting, "Cloud");
	private final Alternative dataCenter = alternative(hosting, "Data center");

	private final VariationPoint region = variationPoint(portal, "Region");
	private final Alternative east = alternative(region, "East");

	private final VariationPoint database = variationPoint(portal, "Database");
	private final Alternative managed = alternative(database, "Managed");
	private final Alternative own = alternative(database, "Our own");

	@BeforeEach
	void open() {
		alternative(region, "West");
		DecisionSupport.open(cloud, region);
		DecisionSupport.open(cloud, database);
		DecisionSupport.open(dataCenter, database);
	}

	private static VariationPoint variationPoint(VariableElement element, String name) {
		VariationPoint point = BINDING.createVariationPoint();
		point.setId(KeySupport.slug(name));
		point.setName(name);
		element.getVariationPoints().add(point);
		return point;
	}

	private static Alternative alternative(AlternativeCatalog catalog, String name) {
		Alternative alternative = ANALYSIS.createAlternative();
		alternative.setId(KeySupport.slug(name));
		alternative.setName(name);
		catalog.getAlternatives().add(alternative);
		return alternative;
	}

	private static Criterion criterion(CriterionCatalog catalog, String name, String unit) {
		Criterion criterion = ANALYSIS.createCriterion();
		criterion.setId(KeySupport.slug(name));
		criterion.setName(name);
		criterion.setUnit(unit);
		catalog.getCriteria().add(criterion);
		return criterion;
	}

	private static Evaluation evaluation(Comparand evaluated, AbstractCriterion criterion, String value) {
		Evaluation evaluation = ANALYSIS.createEvaluation();
		evaluation.setEvaluated(evaluated);
		evaluation.setCriterion(criterion);
		evaluation.setValue(value);
		return evaluation;
	}

	private static Actor actor(String name) {
		Actor actor = RoleFactory.eINSTANCE.createActor();
		actor.setId(KeySupport.slug(name));
		actor.setName(name);
		return actor;
	}

	// --- Bindings ------------------------------------------------------------------------------

	@Test
	void whatThereIsToDecideDependsOnWhatWasChosen() {
		assertThat(portal.getOpenVariationPoints()).containsExactly(hosting);

		Binding toCloud = DecisionSupport.bind(portal.getBindings(), cloud);
		assertThat(portal.getOpenVariationPoints()).containsExactly(region, database);
		Binding inEast = DecisionSupport.bind(portal.getBindings(), east);
		DecisionSupport.bind(portal.getBindings(), managed);
		assertThat(portal.getOpenVariationPoints()).isEmpty();
		assertThat(DecisionSupport.check(portal)).isEmpty();

		// The hosting is decided again. The region is not a question any more, and there is an answer to it
		Binding home = DecisionSupport.bind(portal.getBindings(), dataCenter);
		assertThat(DecisionSupport.check(portal)).containsExactly("Decided twice, and neither supersedes the other: Hosting");
		home.setSupersedes(toCloud);
		home.setRationale("The price has doubled.");
		assertThat(DecisionSupport.check(portal)).containsExactly("Decided, and nothing that was chosen opens it: Region");
		portal.getBindings().remove(inEast);
		assertThat(DecisionSupport.check(portal)).isEmpty();
		assertThat(portal.getCurrentBindings()).extracting(Binding::getSelected).containsExactly(managed, dataCenter);
		assertThat(portal.getBindings()).as("What was decided before, and why, is still known").contains(toCloud);
	}

	@Test
	void whatDoesNotFitIsReported() {
		Parameter nodes = ANALYSIS.createParameter();
		nodes.setName("Nodes");
		own.getParameters().add(nodes);

		Binding binding = DecisionSupport.bind(portal.getBindings(), dataCenter);
		ParameterValue three = BINDING.createParameterValue();
		three.setParameter(nodes);
		three.setValue("3");
		binding.getParameterValues().add(three);
		Binding wrong = DecisionSupport.bind(portal.getBindings(), own);
		wrong.setSelected(cloud);
		portal.getBindings().add(BINDING.createBinding());

		assertThat(DecisionSupport.check(portal)).containsExactly(
				"Not a parameter of Data center: Nodes",
				"Not an alternative of Database: Cloud",
				"A binding without a variation point");
	}

	@Test
	void aDecisionHasSomebodyWhoIsAccountableAndTakesWork() {
		Role accountable = RoleFactory.eINSTANCE.createRole();
		accountable.setName("Accountable");
		RoleAssignment assignment = RoleFactory.eINSTANCE.createRoleAssignment();
		Actor lead = actor("Lead");
		assignment.getActors().add(lead);
		accountable.getAssignments().add(assignment);
		hosting.getRoles().add(accountable);
		Work prices = CoreFactory.eINSTANCE.createWork();
		prices.setName("Ask for prices");
		hosting.getWork().add(prices);

		assertThat(WorkSupport.actors(hosting, "Accountable", LocalDate.parse("2026-12-28"))).containsExactly(lead);
		assertThat(hosting.getAllWork()).containsExactly(prices);
		Binding binding = DecisionSupport.bind(portal.getBindings(), cloud);
		binding.setBoundBy(lead);
		binding.setBoundOn(LocalDate.parse("2026-12-28"));
		assertThat(portal.getCurrentBindings()).singleElement().satisfies(b -> assertThat(b.getBoundBy()).isSameAs(lead));
	}

	/** A product line: one design space, and a set of bindings for each member. */
	@Test
	void anEmbodimentIsAWayThroughADesignSpace() {
		DecisionSpace editions = BINDING.createDecisionSpace();
		editions.setName("Editions");
		VariationPoint storage = variationPoint(editions, "Storage");
		Alternative local = alternative(storage, "Local");
		Alternative replicated = alternative(storage, "Replicated");
		VariationPoint copies = variationPoint(editions, "Copies");
		Alternative two = alternative(copies, "Two");
		DecisionSupport.open(replicated, copies);
		assertThat(editions.getOpenVariationPoints()).containsExactly(storage);

		Embodiment standard = BINDING.createEmbodiment();
		standard.setName("Standard");
		Embodiment premium = BINDING.createEmbodiment();
		premium.setName("Premium");
		editions.getEmbodiments().addAll(List.of(standard, premium));
		DecisionSupport.bind(standard.getBindings(), local);
		DecisionSupport.bind(premium.getBindings(), replicated);
		assertThat(DecisionSupport.getOpenVariationPoints(editions, standard.getBindings())).isEmpty();
		assertThat(DecisionSupport.getOpenVariationPoints(editions, premium.getBindings())).containsExactly(copies);
		DecisionSupport.bind(premium.getBindings(), two);
		assertThat(DecisionSupport.check(editions, premium.getBindings())).isEmpty();
		assertThat(DecisionSupport.check(editions)).as("The design space itself has decided nothing").isEmpty();

		// Where to look for more: up to 100 dollars, on a criterion, since a criterion is a dimension
		Criterion price = criterion(editions, "Price", "USD");
		Coordinate limit = OccupancyFactory.eINSTANCE.createCoordinate();
		limit.setDimension(price);
		limit.setValue("100");
		Extent extent = OccupancyFactory.eINSTANCE.createExtent();
		extent.setDimension(price);
		extent.setEnd(limit);
		Exploration exploration = BINDING.createExploration();
		exploration.setRegion(OccupancyFactory.eINSTANCE.createRegion());
		exploration.getRegion().getExtents().add(extent);
		exploration.getProduced().add(premium);
		editions.getExplorations().add(exploration);
		assertThat(exploration.getRegion().getExtents().getFirst().getDimension()).isSameAs(price);
	}

	// --- Analysis ------------------------------------------------------------------------------

	private Analysis analysis() {
		Analysis analysis = ANALYSIS.createAnalysis();
		analysis.setId("hosting");
		analysis.setName("Hosting");
		analysis.setQuestion("Where does the portal run?");
		analysis.getComparands().addAll(hosting.getAlternatives());
		portal.getAnalyses().add(analysis);
		return analysis;
	}

	@Test
	void aJudgmentIsOverriddenAndNotErased() {
		Analysis analysis = analysis();
		Criterion cost = criterion(analysis, "Cost", "USD a month");
		Criterion effort = criterion(analysis, "Effort", null);
		Actor architect = actor("Architect");

		DirectWeight weight = ANALYSIS.createDirectWeight();
		weight.setCriterion(cost);
		weight.setWeight(0.7);
		weight.setExpert(architect);
		PairwiseComparison moreImportant = ANALYSIS.createPairwiseComparison();
		moreImportant.setFirst(effort);
		moreImportant.setSecond(cost);
		moreImportant.setValue(2);
		moreImportant.setOverrides(weight);
		moreImportant.setRationale("There are two of us.");
		Evaluation measured = evaluation(cloud, cost, "1840");
		measured.setKind(EvidenceKind.MEASURED);

		// What somebody said in a meeting, and what was found in it
		Narrative narrative = ANALYSIS.createNarrative();
		narrative.setDocumentation("The data center is cheap, and we spend every other Friday there.");
		Evaluation cheap = evaluation(dataCenter, cost, "400");
		Evaluation tiresome = evaluation(dataCenter, effort, "high");
		narrative.getElicited().addAll(List.of(cheap, tiresome));
		Evaluation corrected = evaluation(dataCenter, cost, "900");
		corrected.setOverrides(cheap);
		analysis.getJudgments().addAll(List.of(weight, moreImportant, measured, narrative, corrected));

		assertThat(analysis.getCurrentJudgments()).containsExactly(moreImportant, measured, narrative, tiresome, corrected);
		assertThat(analysis.getJudgments()).contains(weight);
		assertThat(cheap.getKind()).as("Until something is measured").isEqualTo(EvidenceKind.JUDGED);
	}

	@Test
	void criteriaAreSharedByReference() {
		Criterion vendor = ANALYSIS.createCriterion();
		vendor.setId("vendor");
		vendor.setName("Vendor");
		Criterion leaving = criterion(vendor, "How hard it is to leave", null);
		Analysis analysis = analysis();
		CriterionReference reference = ANALYSIS.createCriterionReference();
		reference.setId("vendor");
		reference.setTarget(vendor);
		analysis.getCriteria().add(reference);

		assertThat(DecisionSupport.resolve(reference)).isSameAs(vendor);
		assertThat(leaving.getCatalog()).isSameAs(vendor);
		CriterionReference circle = ANALYSIS.createCriterionReference();
		circle.setTarget(circle);
		assertThat(DecisionSupport.resolve(circle)).isNull();
	}

	/** The element, the analysis and the file that one of the variation points has to itself. */
	@Test
	void aDecisionIsSavedWithItsGrounds(@TempDir Path directory) throws IOException {
		Analysis analysis = analysis();
		Criterion cost = criterion(analysis, "Cost", "USD a month");
		analysis.getJudgments().add(evaluation(cloud, cost, "1840"));
		Result result = ANALYSIS.createResult();
		result.setName("Costs");
		result.getBasis().addAll(analysis.getCurrentJudgments());
		result.getAttributes().put("iterations", "1");
		ResultEntry entry = ANALYSIS.createResultEntry();
		entry.setComparand(cloud);
		entry.setCriterion(cost);
		entry.setValue("1840");
		result.getEntries().add(entry);
		analysis.getResults().add(result);
		Binding binding = DecisionSupport.bind(portal.getBindings(), cloud);
		binding.setAnalysis(analysis);
		binding.setRevisitTrigger("The price goes up");
		AccountingSupport.identify(portal);

		ResourceSet resourceSet = RequirementTests.resourceSet();
		Resource element = resourceSet.createResource(URI.createFileURI(directory.resolve("portal.xmi").toString()));
		element.getContents().add(portal);
		Resource point = resourceSet.createResource(URI.createFileURI(directory.resolve("hosting.xmi").toString()));
		point.getContents().add(hosting);
		assertThat(KeySupport.check(resourceSet)).isEmpty();
		element.save(null);
		point.save(null);
		assertThat(Files.readString(directory.resolve("portal.xmi")))
				.contains("hosting.xmi#//@alternatives[id='cloud']")
				.contains("//@analyses[id='hosting']/@criteria[id='cost']")
				.contains("//@analyses[id='hosting']/@judgments[id='evaluation']");

		// From the file with the decision to make to the element, and to what was chosen on which grounds
		VariationPoint loaded = (VariationPoint) RequirementTests.resourceSet().getResource(point.getURI(), true).getContents().getFirst();
		assertThat(loaded.getElement().getCurrentBindings()).singleElement().satisfies(b -> {
			assertThat(b.getVariationPoint()).isSameAs(loaded);
			assertThat(b.getSelected().getName()).isEqualTo("Cloud");
			assertThat(b.getAnalysis().getResults()).singleElement().satisfies(r -> {
				assertThat(r.getEntries().getFirst().getValue()).isEqualTo("1840");
				assertThat(r.getAttributes().get("iterations")).isEqualTo("1");
				assertThat(r.isConverged()).isTrue();
			});
		});
		assertThat(loaded.getElement().getOpenVariationPoints()).extracting(VariationPoint::getName).containsExactly("Region", "Database");
	}

}
