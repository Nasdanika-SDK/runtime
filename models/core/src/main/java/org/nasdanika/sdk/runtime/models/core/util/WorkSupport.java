package org.nasdanika.sdk.runtime.models.core.util;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.common.util.BasicEList;
import org.eclipse.emf.common.util.ECollections;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.models.core.flow.Port;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;
import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Dependency;
import org.nasdanika.sdk.runtime.models.core.work.Payload;
import org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint;
import org.nasdanika.sdk.runtime.models.core.work.Work;
import org.nasdanika.sdk.runtime.models.core.work.WorkFactory;
import org.nasdanika.sdk.runtime.models.core.work.WorkReference;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * Operations of the work model, and what programs that read and write plans need besides: the plan
 * of work, its dependencies, and who is in which role.
 *
 * <p>The plan of work is an occupancy with an extent on a calendar dimension, as {@link AccountingSupport}
 * describes. The days of a plan are inclusive, so work from Monday to Friday takes five days. A
 * plan can be relative: P14D is two weeks after the start of the nearest work above that has a
 * start of its own, so a plan can be a template that moves with the date it starts on.
 */
public final class WorkSupport {

	private WorkSupport() {
	}

	/** The work an element of a list of work stands for: the work, or the target of a reference. */
	public static Work resolve(AbstractWork work) {
		return work instanceof WorkReference reference ? reference.getTarget() : (Work) work;
	}

	public static EList<Work> getAllWork(Workable workable) {
		List<Work> ret = new ArrayList<>();
		collect(workable, ret);
		return ECollections.unmodifiableEList(new BasicEList<>(ret));
	}

	private static void collect(Workable workable, List<Work> accumulator) {
		for (AbstractWork element: workable.getWork()) {
			if (element instanceof Work work) {
				accumulator.add(work);
				collect(work, accumulator);
			}
		}
	}

	public static Stage getStage(Work work) {
		List<Stage> current = work.getCurrent();
		return current.isEmpty() ? null : current.getFirst();
	}

	// --- Plan ----------------------------------------------------------------------------------

	public static LocalDate getStart(Work work) {
		Extent extent = AccountingSupport.calendarExtent(work);
		LocalDate ret = extent == null || extent.getStart() == null ? null : AccountingSupport.resolve(extent.getStart(), work);
		if (ret != null) {
			return extent.isStartExclusive() ? ret.plusDays(1) : ret;
		}
		for (AbstractWork part: work.getWork()) {
			LocalDate start = part instanceof Work w ? w.getStart() : null;
			if (start != null && (ret == null || start.isBefore(ret))) {
				ret = start;
			}
		}
		return ret;
	}

	public static LocalDate getEnd(Work work) {
		Extent extent = AccountingSupport.calendarExtent(work);
		LocalDate ret = extent == null || extent.getEnd() == null ? null : AccountingSupport.resolve(extent.getEnd(), work);
		if (ret != null) {
			return extent.isEndExclusive() ? ret.minusDays(1) : ret;
		}
		for (AbstractWork part: work.getWork()) {
			LocalDate end = part instanceof Work w ? w.getEnd() : null;
			if (end != null && (ret == null || end.isAfter(ret))) {
				ret = end;
			}
		}
		return ret;
	}

	/** Plans work from a first day to a last day, both included. See {@link #plan(Work, AbstractDimension, String, String)}. */
	public static Occupancy plan(Work work, AbstractDimension calendar, LocalDate start, LocalDate end) {
		return plan(work, calendar, start == null ? null : start.toString(), end == null ? null : end.toString());
	}

	/**
	 * Plans work with an occupancy: one extent on the calendar, from a first day to a last day,
	 * both included. Each is an ISO-8601 date, a period relative to the start of the work above,
	 * such as P14D, or null if it is not known. The new plan supersedes the current one, which
	 * stays as the record of what the plan was.
	 */
	public static Occupancy plan(Work work, AbstractDimension calendar, String start, String end) {
		Extent extent = OccupancyFactory.eINSTANCE.createExtent();
		extent.setDimension(calendar);
		extent.setStart(coordinate(start));
		extent.setEnd(coordinate(end));
		Occupancy occupancy = OccupancyFactory.eINSTANCE.createOccupancy();
		occupancy.getExtents().add(extent);
		occupancy.getPredecessors().addAll(AccountingSupport.current(work));
		work.getOccupancies().add(occupancy);
		return occupancy;
	}

	private static Coordinate coordinate(String value) {
		return value == null ? null : AccountingSupport.coordinate(value);
	}

	// --- Deadlines -----------------------------------------------------------------------------

	public static boolean isWithinDeadline(Work work) {
		LocalDate deadline = work.getDeadline();
		if (deadline == null) {
			return true;
		}
		// The parts too, since the work may have an end of its own that is before the end of a part
		for (Work candidate: withParts(work)) {
			LocalDate end = candidate.getEnd();
			if (end != null && end.isAfter(deadline)) {
				return false;
			}
		}
		return true;
	}

	/** The work on an element, at any depth, that is planned to end after its deadline. For work, itself is included. */
	public static List<Work> late(Workable workable) {
		List<Work> ret = withParts(workable);
		ret.removeIf(Work::isWithinDeadline);
		return ret;
	}

	/** All work on an element, after the element itself if it is work. */
	private static List<Work> withParts(Workable workable) {
		List<Work> ret = new ArrayList<>();
		if (workable instanceof Work work) {
			ret.add(work);
		}
		ret.addAll(workable.getAllWork());
		return ret;
	}

	// --- Dependencies --------------------------------------------------------------------------

	public static EList<Dependency> getDependencies(Work work) {
		EList<Dependency> ret = new BasicEList<>();
		for (Relationship relationship: work.getRelationships()) {
			if (relationship instanceof Dependency dependency) {
				ret.add(dependency);
			}
		}
		return ECollections.unmodifiableEList(ret);
	}

	/** Makes work depend on other work: it starts after the other one ends. */
	public static Dependency depend(Work work, AbstractWork predecessor) {
		return depend(work, predecessor, TemporalConstraint.FINISH_TO_START, null);
	}

	/**
	 * Makes work depend on other work.
	 *
	 * @param lag An ISO-8601 period, such as P2D, or null
	 */
	public static Dependency depend(Work work, AbstractWork predecessor, TemporalConstraint constraint, String lag) {
		Dependency dependency = WorkFactory.eINSTANCE.createDependency();
		dependency.setTarget(predecessor);
		dependency.setConstraint(constraint);
		dependency.setLag(lag);
		work.getRelationships().add(dependency);
		return dependency;
	}

	public static Work getPredecessor(Dependency dependency) {
		return dependency.getTarget() instanceof AbstractWork work ? resolve(work) : null;
	}

	public static boolean isSatisfied(Dependency dependency) {
		Work predecessor = dependency.getPredecessor();
		if (predecessor == null || !(dependency.getSource() instanceof Work work)) {
			return true;
		}
		TemporalConstraint constraint = dependency.getConstraint();
		boolean finish = constraint == TemporalConstraint.FINISH_TO_START || constraint == TemporalConstraint.FINISH_TO_FINISH;
		boolean start = constraint == TemporalConstraint.FINISH_TO_START || constraint == TemporalConstraint.START_TO_START;
		LocalDate from = finish ? predecessor.getEnd() : predecessor.getStart();
		LocalDate to = start ? work.getStart() : work.getEnd();
		if (from == null || to == null) {
			return true;
		}
		if (dependency.getLag() != null && !dependency.getLag().isBlank()) {
			from = from.plus(Period.parse(dependency.getLag().trim()));
		}
		// The last day of the other work is a day of work, so what follows it starts on the next one
		return constraint == TemporalConstraint.FINISH_TO_START ? to.isAfter(from) : !to.isBefore(from);
	}

	/** The dependencies of the work on an element, at any depth, that the plan does not satisfy. For work, its own are included. */
	public static List<Dependency> conflicts(Workable workable) {
		List<Dependency> ret = new ArrayList<>();
		for (Work work: withParts(workable)) {
			for (Dependency dependency: work.getDependencies()) {
				if (!dependency.isSatisfied()) {
					ret.add(dependency);
				}
			}
		}
		return ret;
	}

	// --- What goes in and what comes out -------------------------------------------------------

	public static EList<Payload> getInputs(Work work) {
		return payloads(work, false);
	}

	public static EList<Payload> getOutputs(Work work) {
		return payloads(work, true);
	}

	private static EList<Payload> payloads(Work work, boolean output) {
		EList<Payload> ret = new BasicEList<>();
		for (Relationship relationship: work.getRelationships()) {
			if (relationship instanceof Payload payload && payload.isOutput() == output) {
				ret.add(payload);
			}
		}
		return ECollections.unmodifiableEList(ret);
	}

	/** Gives something to work. The port is an input of its definition, or null. */
	public static Payload addInput(Work work, EObject element, Port port) {
		return payload(work, element, port, false);
	}

	/** Records something that work made. The port is an output or an error of its definition, or null. */
	public static Payload addOutput(Work work, EObject element, Port port) {
		return payload(work, element, port, true);
	}

	private static Payload payload(Work work, EObject element, Port port, boolean output) {
		Payload payload = WorkFactory.eINSTANCE.createPayload();
		payload.setTarget(element);
		payload.setPort(port);
		payload.setOutput(output);
		work.getRelationships().add(payload);
		return payload;
	}

	// --- Roles ---------------------------------------------------------------------------------

	/**
	 * Who is in a role of an element on a date, such as who is accountable for work: the actors of
	 * the assignments that hold on the date, with references followed. An assignment without
	 * occupancies on the calendar holds always. A null date takes all assignments, those that are
	 * over included.
	 *
	 * @param role The name of the role
	 */
	public static List<AbstractActor> actors(Undergoer undergoer, String role, LocalDate date) {
		List<AbstractActor> ret = new ArrayList<>();
		for (Role candidate: undergoer.getRoles()) {
			if (role.equals(candidate.getName())) {
				for (RoleAssignment assignment: candidate.getAssignments()) {
					if (holds(assignment, date)) {
						for (AbstractActor actor: assignment.getActors()) {
							AbstractActor target = resolve(actor);
							if (target != null && !ret.contains(target)) {
								ret.add(target);
							}
						}
					}
				}
			}
		}
		return ret;
	}

	/**
	 * Finds somebody for a position: puts actors in the place of an actor in the roles of work and
	 * of all of its parts, as references. Work that is made from a flow has the positions of the
	 * flow in its roles, such as a Java developer, and this replaces one of them with those who are
	 * going to do it. It is for work that has not started: after that, a change of who does it is a
	 * new assignment, and the old one stays.
	 */
	public static void staff(Work work, AbstractActor position, AbstractActor... actors) {
		for (Work candidate: withParts(work)) {
			for (Role role: candidate.getRoles()) {
				for (RoleAssignment assignment: role.getAssignments()) {
					staff(assignment.getActors(), position, actors);
				}
			}
		}
	}

	private static void staff(EList<AbstractActor> assigned, AbstractActor position, AbstractActor... actors) {
		for (int i = 0; i < assigned.size(); ++i) {
			if (resolve(assigned.get(i)) == position) {
				assigned.remove(i);
				for (AbstractActor actor: actors) {
					if (assigned.stream().noneMatch(other -> resolve(other) == actor)) {
						assigned.add(i++, reference(actor));
					}
				}
				return;
			}
		}
	}

	/** A reference to an actor, with the id of the actor. */
	static ActorReference reference(AbstractActor actor) {
		ActorReference reference = RoleFactory.eINSTANCE.createActorReference();
		reference.setId(actor.getId());
		reference.setTarget(actor);
		return reference;
	}

	private static AbstractActor resolve(AbstractActor actor) {
		return actor instanceof ActorReference reference ? reference.getTarget() : actor;
	}

	private static boolean holds(RoleAssignment assignment, LocalDate date) {
		Extent extent = date == null ? null : AccountingSupport.calendarExtent(assignment);
		if (extent == null) {
			return true;
		}
		EObject element = assignment;
		LocalDate start = extent.getStart() == null ? null : AccountingSupport.resolve(extent.getStart(), element);
		if (start != null && (date.isBefore(start) || extent.isStartExclusive() && date.equals(start))) {
			return false;
		}
		LocalDate end = extent.getEnd() == null ? null : AccountingSupport.resolve(extent.getEnd(), element);
		return end == null || date.isBefore(end) || date.equals(end) && !extent.isEndExclusive();
	}

}
