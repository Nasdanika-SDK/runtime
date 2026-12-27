package org.nasdanika.sdk.runtime.tests.work;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClassifier;
import org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity;
import org.nasdanika.sdk.runtime.models.core.flow.Activity;
import org.nasdanika.sdk.runtime.models.core.flow.Call;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.flow.FlowFactory;
import org.nasdanika.sdk.runtime.models.core.flow.Port;
import org.nasdanika.sdk.runtime.models.core.flow.Transition;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;

/**
 * What it takes to write a flow in Java a line a step: positions, steps with their kinds and roles,
 * and what leads to what. Ports are added when they are first named.
 */
abstract class FlowBuilder {

	private final Map<String, AbstractActor> positions = new LinkedHashMap<>();
	private final KindCatalog kinds;

	/** The flow that is built. */
	protected final Flow flow = FlowFactory.eINSTANCE.createFlow();

	/**
	 * @param kinds The kinds that the steps are of
	 */
	protected FlowBuilder(KindCatalog kinds) {
		this.kinds = kinds;
	}

	// --- Activities ----------------------------------------------------------------------------

	protected Flow phase(String name, String raci, String documentation) {
		return describe(add(flow, FlowFactory.eINSTANCE.createFlow()), name, "phase", raci, documentation);
	}

	protected Activity step(Flow parent, String name, String kind, String raci) {
		return describe(add(parent, FlowFactory.eINSTANCE.createActivity()), name, kind, raci, null);
	}

	protected static <T extends AbstractActivity> T add(Flow parent, T activity) {
		parent.getActivities().add(activity);
		return activity;
	}

	protected <T extends Activity> T describe(T activity, String name, String kind, String raci, String documentation) {
		activity.setName(name);
		activity.setId(DemoProject.slug(name));
		if (documentation != null) {
			activity.setDocumentation(documentation);
		}
		Kind target = kinds.getKinds().stream().filter(candidate -> kind.equals(candidate.getId())).findFirst().orElseThrow();
		KindReference reference = KindFactory.eINSTANCE.createKindReference();
		reference.setId(kind);
		reference.setTarget(target);
		activity.getKinds().add(reference);
		activity.getRoles().addAll(raci(raci, positions));
		return activity;
	}

	/** Roles by their letters and the ids of the actors in them, such as "A:sponsor R:lead,data". */
	static List<Role> raci(String assignments, Map<String, AbstractActor> actors) {
		return List.of(assignments.split(" ")).stream().map(part -> {
			Role role = RoleFactory.eINSTANCE.createRole();
			role.setName(DemoProject.RACI.stream().filter(name -> name.charAt(0) == part.charAt(0)).findFirst().orElseThrow());
			RoleAssignment assignment = RoleFactory.eINSTANCE.createRoleAssignment();
			for (String id: part.substring(2).split(",")) {
				AbstractActor actor = actors.get(id);
				if (actor == null) {
					throw new IllegalArgumentException("No actor " + id);
				}
				ActorReference reference = RoleFactory.eINSTANCE.createActorReference();
				reference.setId(id);
				reference.setTarget(actor);
				assignment.getActors().add(reference);
			}
			role.getAssignments().add(assignment);
			return role;
		}).toList();
	}

	protected void position(String id, String name, String documentation) {
		Actor position = RoleFactory.eINSTANCE.createActor();
		position.setId(id);
		position.setName(name);
		if (documentation != null) {
			position.setDocumentation(documentation);
		}
		flow.getActors().add(position);
		positions.put(id, position);
	}

	// --- What leads to what --------------------------------------------------------------------

	protected static Transition then(Activity source, Activity target) {
		Transition transition = FlowFactory.eINSTANCE.createTransition();
		transition.setTarget(target);
		source.getRelationships().add(transition);
		return transition;
	}

	/**
	 * What one activity gives, another needs. From a flow to an activity in it, it is an input of the
	 * flow, and from an activity to the flow it is in, an output of the flow. A port of the target can
	 * be a part of one, such as "Architecture/Data".
	 */
	protected static void pass(Activity source, String sourcePort, Activity target, String targetPort) {
		Transition transition = then(source, target);
		transition.setSourcePort(port(target.eContainer() == source ? source.getInputs() : source.getOutputs(), sourcePort));
		transition.setTargetPort(port(source.eContainer() == target ? target.getOutputs() : target.getInputs(), targetPort));
	}

	/** The port with a name, which is added if it is not there. */
	protected static Port port(EList<Port> ports, String path) {
		int slash = path.indexOf('/');
		String name = slash == -1 ? path : path.substring(0, slash);
		Port port = ports.stream().filter(candidate -> name.equals(candidate.getName())).findFirst().orElse(null);
		if (port == null) {
			port = FlowFactory.eINSTANCE.createPort();
			port.setName(name);
			port.setId(DemoProject.slug(name));
			ports.add(port);
		}
		return slash == -1 ? port : port(port.getParts(), path.substring(slash + 1));
	}

	/** Says what a port is for: any number of elements of a type. */
	protected static void type(EList<Port> ports, String name, EClassifier type) {
		Port port = port(ports, name);
		port.setType(type);
		port.setUpperBound(-1);
	}

	/** One activity asks another, and waits for the result, which arrives at an input of the first. */
	protected static void call(Activity source, Activity target, String replyPort) {
		Call call = FlowFactory.eINSTANCE.createCall();
		call.setTarget(target);
		call.setReplyPort(port(source.getInputs(), replyPort));
		source.getRelationships().add(call);
	}

	/** Where to go if an activity fails: an error of the first is an input of the second. */
	protected static void fail(Activity source, String error, Activity target, String targetPort) {
		Transition transition = then(source, target);
		transition.setSourcePort(port(source.getErrors(), error));
		transition.setTargetPort(port(target.getInputs(), targetPort));
	}

}
