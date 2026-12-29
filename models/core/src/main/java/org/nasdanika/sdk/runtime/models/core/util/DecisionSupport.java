package org.nasdanika.sdk.runtime.models.core.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.common.util.BasicEList;
import org.eclipse.emf.common.util.ECollections;
import org.eclipse.emf.common.util.EList;
import org.nasdanika.sdk.runtime.models.core.base.ModelElement;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionReference;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Judgment;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Narrative;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Binding;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingFactory;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Opening;
import org.nasdanika.sdk.runtime.models.core.decision.binding.ParameterValue;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint;

/**
 * Operations of the decision models, and what programs that read and write decisions need besides.
 *
 * <p>Judgments and bindings are records. What is current follows from what was recorded later: a
 * judgment that nothing overrides, and a binding that nothing supersedes.
 */
public final class DecisionSupport {

	private DecisionSupport() {
	}

	/** The criterion or the group that an element of a list of criteria stands for. Null if a reference leads nowhere. */
	public static AbstractCriterion resolve(AbstractCriterion criterion) {
		AbstractCriterion ret = criterion;
		Set<AbstractCriterion> seen = new HashSet<>();
		while (ret instanceof CriterionReference reference) {
			if (!seen.add(ret)) {
				return null; // References in a circle
			}
			ret = reference.getTarget();
		}
		return ret;
	}

	// --- Judgments -----------------------------------------------------------------------------

	public static EList<Judgment> getCurrentJudgments(Analysis analysis) {
		Set<Judgment> all = new LinkedHashSet<>();
		collect(analysis.getJudgments(), all);
		Set<Judgment> overridden = new HashSet<>();
		for (Judgment judgment: all) {
			if (judgment.getOverrides() != null) {
				overridden.add(judgment.getOverrides());
			}
		}
		all.removeAll(overridden);
		return ECollections.unmodifiableEList(new BasicEList<>(all));
	}

	private static void collect(List<Judgment> judgments, Set<Judgment> accumulator) {
		for (Judgment judgment: judgments) {
			accumulator.add(judgment);
			if (judgment instanceof Narrative narrative) {
				collect(narrative.getElicited(), accumulator);
			}
		}
	}

	// --- Bindings ------------------------------------------------------------------------------

	/** Says that an alternative was chosen at its variation point, in an element or in an embodiment. The binding is added to the list. */
	public static Binding bind(List<Binding> bindings, Alternative selected) {
		Binding ret = BindingFactory.eINSTANCE.createBinding();
		ret.setVariationPoint((VariationPoint) selected.getCatalog());
		ret.setSelected(selected);
		bindings.add(ret);
		return ret;
	}

	/** Says that choosing an alternative opens a variation point. */
	public static Opening open(Alternative alternative, VariationPoint variationPoint) {
		Opening ret = BindingFactory.eINSTANCE.createOpening();
		ret.setTarget(variationPoint);
		alternative.getRelationships().add(ret);
		return ret;
	}

	public static EList<Binding> getCurrentBindings(VariableElement element) {
		return ECollections.unmodifiableEList(new BasicEList<>(current(element.getBindings())));
	}

	/** The bindings of a list, such as that of an embodiment, that no other one of the list supersedes. */
	public static List<Binding> current(List<Binding> bindings) {
		List<Binding> ret = new ArrayList<>(bindings);
		for (Binding binding: bindings) {
			ret.remove(binding.getSupersedes());
		}
		return ret;
	}

	public static EList<VariationPoint> getOpenVariationPoints(VariableElement element) {
		return ECollections.unmodifiableEList(new BasicEList<>(getOpenVariationPoints(element, element.getBindings())));
	}

	/**
	 * What is still to be decided about an element, if the bindings are these: those of an
	 * embodiment, say. Conditions of openings are not evaluated: with one, a variation point is open.
	 */
	public static List<VariationPoint> getOpenVariationPoints(VariableElement element, List<Binding> bindings) {
		List<Binding> current = current(bindings);
		return reached(element, current).stream()
				.filter(point -> current.stream().noneMatch(binding -> binding.getVariationPoint() == point))
				.toList();
	}

	/** The variation points that nothing opens, and those that what was chosen has opened. */
	private static Set<VariationPoint> reached(VariableElement element, List<Binding> current) {
		Set<VariationPoint> opened = new HashSet<>();
		for (VariationPoint point: element.getVariationPoints()) {
			point.getAlternatives().forEach(alternative -> opened.addAll(opens(alternative)));
		}
		Set<VariationPoint> ret = new LinkedHashSet<>(element.getVariationPoints());
		ret.removeAll(opened);
		Deque<VariationPoint> queue = new ArrayDeque<>(ret);
		while (!queue.isEmpty()) {
			VariationPoint point = queue.remove();
			for (Binding binding: current) {
				if (binding.getVariationPoint() == point && binding.getSelected() != null) {
					for (VariationPoint next: opens(binding.getSelected())) {
						if (element.getVariationPoints().contains(next) && ret.add(next)) {
							queue.add(next);
						}
					}
				}
			}
		}
		return ret;
	}

	private static List<VariationPoint> opens(Alternative alternative) {
		return alternative.getRelationships().stream()
				.filter(Opening.class::isInstance)
				.map(opening -> opening.getTarget())
				.filter(VariationPoint.class::isInstance)
				.map(VariationPoint.class::cast)
				.toList();
	}

	/**
	 * What is wrong with the decisions about an element: a binding that does not say what was chosen,
	 * or chose what the variation point does not have, two current bindings of one variation point,
	 * a value for a parameter that what was chosen does not have, and a decision that nothing that was
	 * chosen has opened. A variation point that is still open is not a problem.
	 *
	 * @return one message per problem, empty if there is none
	 */
	public static List<String> check(VariableElement element) {
		return check(element, element.getBindings());
	}

	/** The same for other bindings than those of the element, such as those of an embodiment. */
	public static List<String> check(VariableElement element, List<Binding> bindings) {
		List<String> problems = new ArrayList<>();
		List<Binding> current = current(bindings);
		Set<VariationPoint> reached = reached(element, current);
		Map<VariationPoint, Binding> bound = new LinkedHashMap<>();
		for (Binding binding: current) {
			VariationPoint point = binding.getVariationPoint();
			Alternative selected = binding.getSelected();
			if (point == null || selected == null) {
				problems.add("A binding without " + (point == null ? "a variation point" : "an alternative: " + label(point)));
				continue;
			}
			if (selected.getCatalog() != point) {
				problems.add("Not an alternative of " + label(point) + ": " + label(selected));
			}
			for (ParameterValue value: binding.getParameterValues()) {
				if (!selected.getParameters().contains(value.getParameter())) {
					problems.add("Not a parameter of " + label(selected) + ": " + (value.getParameter() == null ? null : label(value.getParameter())));
				}
			}
			if (bound.putIfAbsent(point, binding) != null) {
				problems.add("Decided twice, and neither supersedes the other: " + label(point));
			}
			if (element.getVariationPoints().contains(point) && !reached.contains(point)) {
				problems.add("Decided, and nothing that was chosen opens it: " + label(point));
			}
		}
		return problems;
	}

	private static String label(ModelElement element) {
		return element instanceof Named named && named.getName() != null ? named.getName() : element.getId();
	}

}
