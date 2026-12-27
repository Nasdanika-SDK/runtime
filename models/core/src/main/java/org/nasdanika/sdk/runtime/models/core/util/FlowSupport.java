package org.nasdanika.sdk.runtime.models.core.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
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
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity;
import org.nasdanika.sdk.runtime.models.core.flow.Activity;
import org.nasdanika.sdk.runtime.models.core.flow.ActivityReference;
import org.nasdanika.sdk.runtime.models.core.flow.Call;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;
import org.nasdanika.sdk.runtime.models.core.flow.Port;
import org.nasdanika.sdk.runtime.models.core.flow.Transition;
import org.nasdanika.sdk.runtime.models.core.kind.AbstractKind;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Dependency;
import org.nasdanika.sdk.runtime.models.core.work.Payload;

/**
 * Operations of the flow model, and what programs that read and write flows need besides: checks of
 * a flow, and work made from one.
 */
public final class FlowSupport {

	private FlowSupport() {
	}

	/** The activity that an element of a flow stands for: the activity, or the target of a reference. */
	public static Activity resolve(AbstractActivity activity) {
		return activity instanceof ActivityReference reference ? reference.getTarget() : (Activity) activity;
	}

	public static EList<Transition> getTransitions(AbstractActivity activity) {
		EList<Transition> ret = new BasicEList<>();
		for (Relationship relationship: activity.getRelationships()) {
			if (relationship instanceof Transition transition) {
				ret.add(transition);
			}
		}
		return ECollections.unmodifiableEList(ret);
	}

	/**
	 * The transitions of an activity that lead on from it, calls included. For a flow, these are not
	 * the ones that lead into it, from its inputs to its activities.
	 */
	public static List<Transition> outgoing(AbstractActivity activity) {
		List<Transition> ret = new ArrayList<>(activity.getTransitions());
		ret.removeIf(FlowSupport::isInto);
		return ret;
	}

	/** The transitions inside a flow: those that lead into it, and those that lead on from its activities. */
	public static List<Transition> inside(Flow flow) {
		List<Transition> ret = new ArrayList<>(flow.getTransitions());
		ret.removeIf(transition -> !isInto(transition));
		for (AbstractActivity element: flow.getActivities()) {
			ret.addAll(outgoing(element));
		}
		return ret;
	}

	/** Whether a transition leads from a flow to an activity in it. */
	private static boolean isInto(Transition transition) {
		return !(transition instanceof Call) && transition.getSource() instanceof Flow flow && flow.getActivities().contains(transition.getTarget());
	}

	public static boolean isExpected(Transition transition) {
		if (transition.getCondition() != null) {
			return false;
		}
		Port port = top(transition.getSourcePort());
		if (port == null || transition instanceof Call || port.eContainmentFeature() == FlowPackage.Literals.ACTIVITY__INPUTS) {
			return true;
		}
		return port.eContainer() instanceof Activity activity && activity.getOutputs().indexOf(port) == 0;
	}

	/** The port of an activity that a port is, or is a part of. */
	private static Port top(Port port) {
		Port ret = port;
		while (ret != null && ret.eContainer() instanceof Port whole) {
			ret = whole;
		}
		return ret;
	}

	// --- Checks --------------------------------------------------------------------------------

	/** An input of an element of a flow. A port alone does not say which, if an activity is used twice. */
	private record Input(AbstractActivity element, Port port) {

	}

	/**
	 * What is wrong with a flow, and with the flows in it: an input that is needed and that nothing
	 * leads to, an output of the flow that nothing in it makes, an activity that is never reached, a
	 * transition that leads out of the flow, one that is at a port of something else, and ports of
	 * types that do not fit. Types are compared where both ports have one.
	 *
	 * @return one message per problem, empty if there is none
	 */
	public static List<String> check(Flow flow) {
		List<String> problems = new ArrayList<>();
		Set<Input> fed = new HashSet<>();
		Set<AbstractActivity> elements = new LinkedHashSet<>(flow.getActivities());
		for (Transition transition: inside(flow)) {
			checkTransition(flow, transition, problems);
			if (transition.getTarget() instanceof AbstractActivity target) {
				fed.add(new Input(target, transition.getTargetPort()));
				if (transition instanceof Call call) {
					elements.add(target); // What is called can be in another flow
					fed.add(new Input((AbstractActivity) call.getSource(), call.getReplyPort()));
				}
			}
		}
		for (AbstractActivity element: elements) {
			Activity activity = resolve(element);
			if (activity == null) {
				problems.add(name(element) + " in " + name(flow) + " refers to nothing");
				continue;
			}
			for (Port input: activity.getInputs()) {
				if (input.getLowerBound() > 0 && !isFed(element, input, fed)) {
					problems.add(name(element) + " needs " + quoted(input) + ", and nothing in " + name(flow) + " leads to it");
				}
			}
		}
		if (!flow.getActivities().isEmpty()) {
			for (Port output: flow.getOutputs()) {
				if (!isFed(flow, output, fed)) {
					problems.add("Nothing in " + name(flow) + " makes its output " + quoted(output));
				}
			}
			Set<AbstractActivity> reached = reached(flow, false);
			for (AbstractActivity element: flow.getActivities()) {
				if (!reached.contains(element)) {
					problems.add("Nothing starts " + name(element) + " in " + name(flow));
				}
			}
		}
		for (AbstractActivity element: flow.getActivities()) {
			if (element instanceof Flow inner) {
				problems.addAll(check(inner));
			}
		}
		return problems;
	}

	private static boolean isFed(AbstractActivity element, Port port, Set<Input> fed) {
		return fed.contains(new Input(element, port))
				|| !port.getParts().isEmpty() && port.getParts().stream().allMatch(part -> part.getLowerBound() == 0 || isFed(element, part, fed));
	}

	private static void checkTransition(Flow flow, Transition transition, List<String> problems) {
		AbstractActivity source = (AbstractActivity) transition.getSource();
		String subject = (transition instanceof Call ? "A call from " : "A transition from ") + name(source);
		if (!(transition.getTarget() instanceof AbstractActivity target)) {
			problems.add(subject + " in " + name(flow) + " leads to no activity");
			return;
		}
		subject += " to " + name(target);
		boolean call = transition instanceof Call;
		if (!call && target != flow && !flow.getActivities().contains(target)) {
			problems.add(subject + " leads out of " + name(flow));
			return;
		}
		Port sourcePort = transition.getSourcePort();
		Port targetPort = transition.getTargetPort();
		checkPort(subject + " leaves by ", sourcePort, source, source == flow
				? List.of(FlowPackage.Literals.ACTIVITY__INPUTS)
				: List.of(FlowPackage.Literals.ACTIVITY__OUTPUTS, FlowPackage.Literals.ACTIVITY__ERRORS), problems);
		checkPort(subject + " arrives at ", targetPort, target, target == flow && !call
				? List.of(FlowPackage.Literals.ACTIVITY__OUTPUTS, FlowPackage.Literals.ACTIVITY__ERRORS)
				: List.of(FlowPackage.Literals.ACTIVITY__INPUTS), problems);
		checkTypes(subject, sourcePort, targetPort, problems);
		if (transition instanceof Call c && c.getReplyPort() != null) {
			checkPort(subject + " has its reply at ", c.getReplyPort(), source, List.of(FlowPackage.Literals.ACTIVITY__INPUTS), problems);
			Activity called = resolve(target);
			if (called != null && !called.getOutputs().isEmpty()) {
				checkTypes("The reply to " + name(source) + " from " + name(target), called.getOutputs().getFirst(), c.getReplyPort(), problems);
			}
		}
	}

	private static void checkPort(String subject, Port port, AbstractActivity element, List<? extends EStructuralFeature> features, List<String> problems) {
		Port top = top(port);
		if (top != null && (top.eContainer() != resolve(element) || !features.contains(top.eContainmentFeature()))) {
			problems.add(subject + quoted(port) + ", which is not "
					+ (features.contains(FlowPackage.Literals.ACTIVITY__INPUTS) ? "an input" : "an output or an error") + " of " + name(element));
		}
	}

	private static void checkTypes(String subject, Port source, Port target, List<String> problems) {
		if (source != null && target != null && source.getType() != null && target.getType() != null && !accepts(target.getType(), source.getType())) {
			problems.add(subject + ": " + quoted(source) + " is " + source.getType().getName() + ", and " + quoted(target) + " is " + target.getType().getName());
		}
	}

	private static boolean accepts(EClassifier target, EClassifier source) {
		if (target == source || target == EcorePackage.Literals.EJAVA_OBJECT) {
			return true;
		}
		if (target instanceof EClass targetClass && source instanceof EClass sourceClass) {
			return targetClass == EcorePackage.Literals.EOBJECT || targetClass.isSuperTypeOf(sourceClass);
		}
		Class<?> targetType = target.getInstanceClass();
		Class<?> sourceType = source.getInstanceClass();
		return targetType != null && sourceType != null && targetType.isAssignableFrom(sourceType);
	}

	/**
	 * The activities of a flow that are reached from its start: those that nothing in the flow leads
	 * to, and what they lead to and call. If only what is expected counts, an activity that only
	 * other transitions lead to is not reached, and neither is what comes after it.
	 */
	private static Set<AbstractActivity> reached(Flow flow, boolean expected) {
		Set<EObject> targets = new HashSet<>();
		Deque<AbstractActivity> next = new ArrayDeque<>();
		for (Transition transition: inside(flow)) {
			if (transition.getSource() != flow) {
				if (transition.getSource() != transition.getTarget()) {
					targets.add(transition.getTarget());
				}
			} else if (!expected || transition.isExpected()) {
				next.add((AbstractActivity) transition.getTarget());
			} else {
				targets.add(transition.getTarget());
			}
		}
		for (AbstractActivity element: flow.getActivities()) {
			if (!targets.contains(element)) {
				next.add(element);
			}
		}
		Set<AbstractActivity> ret = new HashSet<>();
		while (!next.isEmpty()) {
			AbstractActivity element = next.remove();
			if (flow.getActivities().contains(element) && ret.add(element)) {
				for (Transition transition: outgoing(element)) {
					if ((!expected || transition.isExpected()) && transition.getTarget() instanceof AbstractActivity target) {
						next.add(target);
					}
				}
			}
		}
		return ret;
	}

	private static String name(AbstractActivity activity) {
		if (activity.getName() != null) {
			return activity.getName();
		}
		return activity instanceof ActivityReference reference && reference.getTarget() != null ? name(reference.getTarget())
				: activity.getId() == null ? "An activity without a name" : activity.getId();
	}

	private static String quoted(Port port) {
		return "'" + (port.getName() == null ? port.getId() : port.getName()) + "'";
	}

	// --- Work ----------------------------------------------------------------------------------

	/**
	 * Makes work from a flow, or from an activity: this one time that it is done, if everything goes
	 * as expected.
	 *
	 * <p>The activities of a flow become parts of the work, and so does what an activity calls, which
	 * is a part of that activity. A transition becomes a dependency, finish to start. The work has the
	 * id, the name, the kinds and the roles of its activity. Actors that are defined in the roles are
	 * referred to, and not copied, and {@link WorkSupport#staff} puts people in their place.
	 *
	 * <p>What is not expected is left out: a correction is work when there is something to correct.
	 * A loop is planned once, and an activity that calls itself is not planned in itself. The work has
	 * no dates, no stages and no estimates, which the flow does not know.
	 */
	public static Work instantiate(AbstractActivity definition) {
		return instantiate(definition, new HashSet<>());
	}

	private static Work instantiate(AbstractActivity element, Set<Activity> above) {
		Activity activity = resolve(element);
		if (activity == null) {
			throw new IllegalArgumentException(name(element) + " refers to nothing");
		}
		above.add(activity);
		Work work = CoreFactory.eINSTANCE.createWork();
		work.setId(element.getId() == null ? activity.getId() : element.getId());
		work.setName(name(element));
		work.setDefinition(element);
		for (AbstractKind kind: activity.getKinds()) {
			work.getKinds().add(kind instanceof Kind target ? reference(target) : EcoreUtil.copy(kind));
		}
		for (Role role: activity.getRoles()) {
			work.getRoles().add(copy(role));
		}
		for (Transition transition: element.getTransitions()) {
			if (transition instanceof Call && transition.isExpected() && transition.getTarget() instanceof AbstractActivity target) {
				add(work, target, above);
			}
		}
		if (activity instanceof Flow flow) {
			instantiateActivities(flow, work, above);
		}
		above.remove(activity);
		return work;
	}

	private static void instantiateActivities(Flow flow, Work work, Set<Activity> above) {
		Set<AbstractActivity> reached = reached(flow, true);
		Set<EObject> called = new HashSet<>();
		Set<EObject> leadTo = new HashSet<>();
		List<Transition> transitions = inside(flow);
		transitions.removeIf(transition -> !transition.isExpected()
				|| transition.getSource() != flow && !reached.contains(transition.getSource()));
		for (Transition transition: transitions) {
			(transition instanceof Call ? called : leadTo).add(transition.getTarget());
		}
		Map<EObject, Work> planned = new LinkedHashMap<>();
		for (AbstractActivity element: flow.getActivities()) {
			// What is only called is a part of the work that calls it
			if (reached.contains(element) && (!called.contains(element) || leadTo.contains(element))) {
				Work part = add(work, element, above);
				if (part != null) {
					planned.put(element, part);
				}
			}
		}
		for (Transition transition: transitions) {
			Work source = planned.get(transition.getSource());
			Work target = planned.get(transition.getTarget());
			if (!(transition instanceof Call) && source != null && target != null && !waitsFor(source, target, new HashSet<>())
					&& target.getDependencies().stream().noneMatch(dependency -> dependency.getPredecessor() == source)) {
				WorkSupport.depend(target, source);
			}
		}
	}

	/** Adds a part to work, with an id that no other part has. Null if the activity is being planned already. */
	private static Work add(Work work, AbstractActivity element, Set<Activity> above) {
		if (above.contains(resolve(element))) {
			return null;
		}
		Work part = instantiate(element, above);
		String id = part.getId();
		for (int n = 2; id != null && hasPart(work.getWork(), part.getId()); ++n) {
			part.setId(id + "-" + n);
		}
		work.getWork().add(part);
		return part;
	}

	private static boolean hasPart(Collection<AbstractWork> parts, String id) {
		return parts.stream().anyMatch(part -> id.equals(part.getId()));
	}

	/** Whether work is other work, or waits for it, directly or through what it waits for. */
	private static boolean waitsFor(org.nasdanika.sdk.runtime.models.core.work.Work work, Work other, Set<Object> visited) {
		if (work == other) {
			return true;
		}
		if (work != null && visited.add(work)) {
			for (Dependency dependency: work.getDependencies()) {
				if (waitsFor(dependency.getPredecessor(), other, visited)) {
					return true;
				}
			}
		}
		return false;
	}

	private static KindReference reference(Kind kind) {
		KindReference reference = KindFactory.eINSTANCE.createKindReference();
		reference.setId(kind.getId());
		reference.setTarget(kind);
		return reference;
	}

	private static Role copy(Role role) {
		Role ret = EcoreUtil.copy(role);
		for (int i = 0; i < ret.getAssignments().size(); ++i) {
			RoleAssignment assignment = ret.getAssignments().get(i);
			assignment.getActors().clear();
			for (AbstractActor actor: role.getAssignments().get(i).getActors()) {
				// An actor that is defined in the role stays where it is
				assignment.getActors().add(actor instanceof ActorReference ? EcoreUtil.copy(actor) : WorkSupport.reference(actor));
			}
		}
		return ret;
	}

	/** The inputs that work needs by its definition, and has not been given: what it waits for. Empty if it has no definition. */
	public static List<Port> missing(org.nasdanika.sdk.runtime.models.core.work.Work work) {
		List<Port> ret = new ArrayList<>();
		Activity activity = work.getDefinition() == null ? null : resolve(work.getDefinition());
		if (activity != null) {
			Set<Port> given = new HashSet<>();
			for (Payload input: work.getInputs()) {
				given.add(input.getPort());
			}
			for (Port port: activity.getInputs()) {
				if (!isGiven(port, given)) {
					ret.add(port);
				}
			}
		}
		return ret;
	}

	private static boolean isGiven(Port port, Set<Port> given) {
		return port.getLowerBound() == 0 || given.contains(port)
				|| !port.getParts().isEmpty() && port.getParts().stream().allMatch(part -> isGiven(part, given));
	}

}
