package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.svg.Svg;
import org.nasdanika.sdk.runtime.models.svg.resource.SvgFormat;

/**
 * Draws the figures of the book from the models, so that a figure cannot differ from its model.
 */
class FigureTests {

	/** Read by the book, which is built after the tests. */
	static final Path DIRECTORY = Path.of("target", "figures");

	/** Models with too many classes for one figure on a page, and the classes on each of their figures. */
	private static final Map<String, Map<String, Set<String>>> PARTS = Map.ofEntries(
			Map.entry("base", Map.of(
					"elements", Set.of("Referrable", "StringIdentity", "Named", "Marked", "ModelElement", "NamedElement"),
					"documents", Set.of("Documented", "AbstractDocument", "TextDocument", "DocumentReference", "DocumentCatalog"),
					"parts", Set.of("Marker", "GitMarker", "Attributed", "StringToStringMapEntry"),
					"evaluators", Set.of("Evaluator", "SourceEvaluator", "ExpressionEvaluator", "ScriptEvaluator", "GroovyEvaluator",
							"SpelEvaluator", "XPathEvaluator"))),
			Map.entry("occupancy", Map.of(
					"dimensions", Set.of("AbstractDimension", "Dimension", "DimensionReference", "DimensionCatalog", "Position"),
					"occupancies", Set.of("Situated", "Occupancy", "Region", "Extent", "Coordinate", "Transition"))),
			Map.entry("iam", Map.of(
					"subjects", Set.of("Realm", "Action", "Subject", "Principal", "Group", "Role", "SubjectSelector", "EngagedSubject"),
					"statements", Set.of("AccessControlled", "AccessControlEntry", "Permission"))),
			Map.entry("seal", Map.of(
					"signatures", Set.of("SealedElement", "Signature", "Author", "Key", "Keyring"),
					"encryption", Set.of("EncryptedFeature", "EncryptedValue", "WrappedKey", "VariantFeature", "Variant"))),
			Map.entry("enterprise", Map.of(
					"stakeholders", Set.of("Stakeholder", "Viewpoint", "Format", "Channel", "EnterpriseCatalog"),
					"concerns", Set.of("Concern", "Goal", "Need", "PainPoint", "Influence"),
					"messages", Set.of("RepresentationElement", "Representation", "AbstractView", "View", "ViewReference", "Message",
							"Part", "Delivery"))),
			Map.entry("document", Map.of(
					"blocks", Set.of("Document", "Section", "Block", "Text", "Include", "Link", "Listing", "Figure"),
					"data", Set.of("ItemList", "Table", "Row", "AbstractFrame", "Frame", "FrameReference", "Column"))),
			Map.entry("requirement", Map.of(
					"requirements", Set.of("Satisfier", "AbstractRequirement", "Requirement", "RequirementCatalog", "RequirementReference",
							"AcceptanceCriterion", "Derivation", "Satisfaction"),
					"verification", Set.of("Verifiable", "Verification", "AbstractVerificationMethod", "VerificationMethod",
							"VerificationMethodCatalog", "VerificationMethodReference"))),
			Map.entry("accounting", Map.of(
					"ledgers", Set.of("Ledger", "AccountCatalog", "AbstractAccount", "Account", "AccountReference"),
					"sources", Set.of("SourceCatalog", "AbstractSource", "Source", "SourceGroup", "SourceReference"),
					"commodities", Set.of("CommodityCatalog", "AbstractCommodity", "Commodity", "CommodityGroup", "CommodityReference",
							"Conversion"),
					"entries", Set.of("Dated", "EntryContainer", "Entry", "Assertion", "Transaction", "TransactionAssertion",
							"CompositeAssertion", "Statement", "CompositeTransaction"))),
			Map.entry("analysis", Map.of(
					"alternatives", Set.of("Comparand", "AlternativeCatalog", "Alternative", "Parameter", "Analysis", "Result", "ResultEntry"),
					"criteria", Set.of("CriterionCatalog", "AbstractCriterion", "Criterion", "CriterionGroup", "CriterionReference"),
					"judgments", Set.of("Judgment", "DirectWeight", "Comparison", "PairwiseComparison", "NWiseComparison", "Evaluation",
							"Narrative"))),
			Map.entry("binding", Map.of(
					"variation-points", Set.of("VariableElement", "DecisionSpace", "VariationPoint", "Opening"),
					"bindings", Set.of("Binding", "ParameterValue", "Embodiment", "Exploration"))),
			Map.entry("capability", Map.of(
					"capabilities", Set.of("CapabilityCatalog", "AbstractCapability", "Capability", "CapabilityGroup", "CapabilityReference",
							"CapabilityDependency"),
					"providers", Set.of("CapabilityProviderCatalog", "AbstractCapabilityProvider", "CapabilityProvider",
							"CapabilityProviderGroup", "CapabilityProviderReference", "Provision"))),
			Map.entry("core", Map.of(
					"core", Set.of("TextDocument", "DocumentCatalog", "Document", "Section", "Stakeholder", "Requirement", "Work"),
					"core-concerns", Set.of("Concern", "Goal", "Need", "PainPoint"),
					"core-elements", Set.of("AbstractModelElement", "ModelElement", "ModelElementReference"))));

	@Test
	void everyClassIsOnAFigure() throws IOException {
		for (EPackage ePackage: Models.ALL) {
			if (ePackage == ChartPackage.eINSTANCE) {
				continue; // Below
			}
			List<EClass> all = classes(ePackage, type -> true);
			Map<String, Set<String>> parts = PARTS.getOrDefault(ePackage.getName(), Map.of(ePackage.getName(), names(all)));
			for (Map.Entry<String, Set<String>> part: parts.entrySet()) {
				save(part.getKey(), ClassDiagram.classes(classes(ePackage, type -> part.getValue().contains(type.getName()))));
			}
			assertThat(parts.values().stream().flatMap(Set::stream)).containsExactlyInAnyOrderElementsOf(names(all));
		}
	}

	@Test
	void chartsAndSeriesAreOnFigures() throws IOException {
		// Axes, legends and other parts are in the reference only
		ChartPackage chart = ChartPackage.eINSTANCE;
		save("charts", ClassDiagram.classes(classes(chart, chart.getChart()::isSuperTypeOf)));
		save("series", ClassDiagram.classes(classes(chart, chart.getSeries()::isSuperTypeOf)));
	}

	private static Set<String> names(List<EClass> classes) {
		return classes.stream().map(EClass::getName).collect(Collectors.toSet());
	}

	@Test
	void theModelsAndWhatEachBuildsOn() throws IOException {
		assertThat(ClassDiagram.uses(ChartPackage.eINSTANCE, Models.CORE)).isNotEmpty();
		save("models", ClassDiagram.packages(Models.CORE));
	}

	private static List<EClass> classes(EPackage ePackage, Predicate<EClass> which) {
		return ePackage.getEClassifiers().stream()
				.filter(EClass.class::isInstance)
				.map(EClass.class::cast)
				.filter(which)
				.toList();
	}

	private static void save(String name, Svg svg) throws IOException {
		assertThat(ClassDiagram.scale(svg)).as("Size of the text of " + name + " on a page").isGreaterThan(0.7);
		Files.createDirectories(DIRECTORY);
		Files.writeString(DIRECTORY.resolve(name + ".svg"), SvgFormat.toString(svg));
	}

}
