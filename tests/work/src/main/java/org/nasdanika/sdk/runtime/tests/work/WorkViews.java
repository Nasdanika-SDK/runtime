package org.nasdanika.sdk.runtime.tests.work;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.base.Documented;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity;
import org.nasdanika.sdk.runtime.models.core.flow.Activity;
import org.nasdanika.sdk.runtime.models.core.flow.Call;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.flow.Port;
import org.nasdanika.sdk.runtime.models.core.flow.Transition;
import org.nasdanika.sdk.runtime.models.core.kind.AbstractKind;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.kind.Kinded;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.ActorDomain;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.FlowSupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;
import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Dependency;
import org.nasdanika.sdk.runtime.models.core.work.Payload;
import org.nasdanika.sdk.runtime.models.core.work.WorkReference;
import org.nasdanika.sdk.runtime.widget.Badge;
import org.nasdanika.sdk.runtime.widget.ItemList;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Text;
import org.nasdanika.sdk.runtime.widget.Variant;
import org.nasdanika.sdk.runtime.widget.Widget;

/**
 * The views of a project in the explorer. Work has one view at every level, from the project to a
 * task: its plan and progress, its parts, a RACI matrix, what it depends on and what waits for it,
 * its estimate and what it took so far, and its history. An actor has a view of the work they have
 * a role in. A step of the flow that the project is made from has a view of what it needs, what can
 * come out of it, what that leads to, and the work that was made from it. The views name no format, so
 * the view in the terminal is also a page of Markdown, a status report.
 *
 * @param <C> The type of the context the views render into
 */
public final class WorkViews<C> {

	private final Text<C> text;
	private final Section<C> section;
	private final ItemList<C> list;
	private final Table<C> table;
	private final Badge<C> badge;
	private final Work project;
	private final LocalDate asOf;

	/**
	 * @param project The project, where the views look for what depends on work and what an actor does
	 * @param asOf Today: roles are those that hold on this day, and what was booked is up to it
	 */
	public WorkViews(Kinds<C> kinds, Work project, LocalDate asOf) {
		text = kinds.require(Text.class);
		section = kinds.require(Section.class);
		list = kinds.require(ItemList.class);
		table = kinds.require(Table.class);
		badge = kinds.require(Badge.class);
		this.project = project;
		this.asOf = asOf;
	}

	/** The view of what is at a path of a {@link WorkVolume}. */
	public Widget<?, C> view(Object content) {
		return switch (content) {
			case Work work -> work(work);
			case WorkReference reference -> section.section(text.text(reference.getName()), List.of(
					text.text("Refers to " + title(reference.getTarget())),
					work((Work) reference.getTarget())));
			case WorkVolume.Actors actors -> actors(WorkVolume.ACTORS, actors.project().getActors());
			case ActorDomain domain when !domain.getActors().isEmpty() -> actors(domain.getName(), domain.getActors());
			case AbstractActor actor -> actor(actor);
			case AbstractActivity activity -> activity(activity);
			default -> text.text("No view for " + content);
		};
	}

	// --- Work ----------------------------------------------------------------------------------

	private Widget<?, C> work(Work work) {
		List<Widget<?, C>> body = new ArrayList<>();
		documentation(work, body);
		body.add(list.list(false, facts(work)));

		List<Dependency> conflicts = WorkSupport.conflicts(work);
		if (!conflicts.isEmpty()) {
			body.add(section.section(text.text("Conflicts in the plan"), List.of(table(conflicts, List.of(
					badge("Work", conflict -> title((Work) conflict.getSource()), conflict -> Variant.DANGER, 4),
					column("Starts", conflict -> day(((Work) conflict.getSource()).getStart()), 2),
					column("Needs", conflict -> title(conflict.getPredecessor()), 5),
					column("Ends", conflict -> day(conflict.getPredecessor().getEnd()), 2))))));
		}

		List<Work> late = new ArrayList<>();
		WorkSupport.late(work).forEach(w -> late.add((Work) w));
		if (!late.isEmpty()) {
			body.add(section.section(text.text("Deadlines the plan misses"), List.of(table(late, List.of(
					badge("Work", WorkViews::title, w -> Variant.DANGER, 7),
					column("Deadline", w -> day(w.getDeadline()), 3),
					column("Ends", w -> day(w.getEnd()), 3))))));
		}

		if (!work.getWork().isEmpty()) {
			List<AbstractWork> parts = work.getWork();
			body.add(section.section(text.text("Parts"), List.of(parts(parts))));
			body.add(section.section(text.text("Plan, by week"), List.of(plan(work, parts))));
		}
		body.add(section.section(text.text("RACI"), List.of(raci(work))));

		List<Dependency> dependencies = work.getDependencies();
		if (!dependencies.isEmpty()) {
			body.add(section.section(text.text("Depends on"), List.of(table(dependencies, List.of(
					column("Work", dependency -> title(dependency.getPredecessor()), 5),
					column("Constraint", WorkViews::constraint, 3),
					column("Starts", dependency -> day(dependency.getPredecessor().getStart()), 2),
					column("Ends", dependency -> day(dependency.getPredecessor().getEnd()), 2),
					badge("Plan", dependency -> dependency.isSatisfied() ? "Works" : "Conflict", dependency -> dependency.isSatisfied() ? Variant.SUCCESS : Variant.DANGER, 2))))));
		}
		List<Work> waiting = waiting(work);
		if (!waiting.isEmpty()) {
			body.add(section.section(text.text("Needed by"), List.of(table(waiting, List.of(
					column("Work", WorkViews::title, 5),
					badge("Stage", w -> name(w.getStage()), w -> variant(w.getStage()), 2),
					column("Starts", w -> day(w.getStart()), 2))))));
		}
		payloads("What it was given", work.getInputs(), body);
		payloads("What it made", work.getOutputs(), body);
		effort(work, body);
		if (!work.getSojourns().isEmpty()) {
			body.add(section.section(text.text("History"), List.of(table(work.getSojourns(), List.of(
					badge("Stage", sojourn -> name(sojourn.getStage()), sojourn -> variant(sojourn.getStage()), 2),
					column("From", sojourn -> day(day(sojourn.getStart())), 2),
					column("To", sojourn -> day(day(sojourn.getEnd())), 2),
					column("", sojourn -> "", 3))))));
		}
		return section.section(text.text(title(work)), body);
	}

	private List<Widget<?, C>> facts(Work work) {
		List<Widget<?, C>> facts = new ArrayList<>();
		facts.add(text.text("Kind: " + kinds(work) + (work.getPriority() == null ? "" : ", priority " + work.getPriority())));
		facts.add(text.text("Stage: " + (work.getStage() == null ? "none" : work.getStage().getName() + " since " + day(work.getSojourns().getLast().getStart()))));
		if (work.getStart() != null || work.getEnd() != null) {
			facts.add(text.text("Plan: " + day(work.getStart()) + " to " + day(work.getEnd()) + baseline(work)));
		}
		if (work.getDeadline() != null) {
			facts.add(text.text("Deadline: " + day(work.getDeadline()) + margin(work)));
		}
		if (work.getDefinition() != null) {
			facts.add(text.text("Made from: " + place(work.getDefinition())));
			if (work.getStage() == null || "Planned".equals(work.getStage().getName())) {
				List<String> missing = FlowSupport.missing(work).stream().map(Port::getName).toList();
				if (!missing.isEmpty()) {
					facts.add(text.text("Waits for: " + String.join(", ", missing)));
				}
			}
			Activity step = FlowSupport.resolve(work.getDefinition());
			List<String> known = FlowDocument.known(step);
			if (!known.isEmpty() && step.getDocumentationText() != null) {
				facts.add(text.text("How: " + step.getDocumentationText().replaceAll("\\s+", " ").trim()));
			}
			known.forEach(line -> facts.add(text.text(line)));
		}
		List<Work> tasks = tasks(work);
		if (!tasks.isEmpty()) {
			long done = tasks.stream().filter(task -> isDone(task)).count();
			long started = tasks.stream().filter(task -> task.getStage() != null && "In progress".equals(task.getStage().getName())).count();
			facts.add(text.text("Tasks: " + done + " of " + tasks.size() + " done, " + started + " in progress"));
		}
		BigDecimal estimate = value(work, DemoProject.ESTIMATE);
		BigDecimal actual = value(work, DemoProject.ACTUAL);
		if (estimate.signum() != 0 || actual.signum() != 0) {
			facts.add(text.text("Estimate: " + money(estimate) + ", so far: " + (actual.signum() == 0 ? "nothing" : money(actual) + share(actual, estimate))));
		}
		file(work, facts);
		return facts;
	}

	/** How far the end of the plan is from the deadline. */
	private static String margin(Work work) {
		if (work.getEnd() == null) {
			return "";
		}
		long days = ChronoUnit.DAYS.between(work.getEnd(), work.getDeadline());
		return days == 0 ? ", the day the plan ends"
				: ", " + Math.abs(days) + (Math.abs(days) == 1 ? " day " : " days ") + (days > 0 ? "after" : "before") + " the plan ends";
	}

	/** The first plan, where there was another one: what the current plan and the ones before it supersede. */
	private static String baseline(Work work) {
		List<Occupancy> current = AccountingSupport.current(work);
		if (current.isEmpty() || current.getFirst().getPredecessors().isEmpty()) {
			return "";
		}
		Occupancy first = current.getFirst();
		while (!first.getPredecessors().isEmpty()) {
			first = first.getPredecessors().getFirst();
		}
		var extent = first.getExtents().getFirst();
		return ", at first " + extent.getStart().getValue() + " to " + extent.getEnd().getValue();
	}

	private Widget<?, C> parts(List<AbstractWork> parts) {
		return table(parts, List.of(
				column("Work", part -> WorkVolume.code(part) + " " + part.getName(), 8),
				badge("Stage", part -> name(WorkSupport.resolve(part).getStage()), part -> variant(WorkSupport.resolve(part).getStage()), 3),
				column("Starts", part -> day(WorkSupport.resolve(part).getStart()), 3),
				column("Ends", part -> day(WorkSupport.resolve(part).getEnd()), 3),
				amount("Estimate", part -> money(value(WorkSupport.resolve(part), DemoProject.ESTIMATE)), 3),
				amount("So far", part -> money(value(WorkSupport.resolve(part), DemoProject.ACTUAL)), 3)));
	}

	/** A chart with a character for each week: solid for the weeks of the plan that work is over in, light for the others. */
	private Widget<?, C> plan(Work work, List<AbstractWork> parts) {
		LocalDate first = null;
		LocalDate last = null;
		for (AbstractWork part: parts) {
			LocalDate start = WorkSupport.resolve(part).getStart();
			LocalDate end = WorkSupport.resolve(part).getEnd();
			first = first == null || start != null && start.isBefore(first) ? start : first;
			last = last == null || end != null && end.isAfter(last) ? end : last;
		}
		if (first == null || last == null) {
			return text.text("No plan");
		}
		LocalDate monday = first.minusDays(first.getDayOfWeek().getValue() - 1);
		long weeks = ChronoUnit.WEEKS.between(monday, last) + 1;
		return table(parts, List.of(
				column("Work", part -> WorkVolume.code(part) + " " + part.getName(), 5),
				column("Weeks from " + monday, part -> bar(WorkSupport.resolve(part), monday, weeks), 5)));
	}

	private String bar(org.nasdanika.sdk.runtime.models.core.work.Work work, LocalDate monday, long weeks) {
		StringBuilder bar = new StringBuilder();
		for (long week = 0; week < weeks; ++week) {
			LocalDate from = monday.plusWeeks(week);
			LocalDate to = from.plusDays(6);
			boolean planned = work.getStart() != null && work.getEnd() != null && !work.getStart().isAfter(to) && !work.getEnd().isBefore(from);
			bar.append(!planned ? "\u00b7" : isDone(work) || work.getStage() != null && "In progress".equals(work.getStage().getName()) && !from.isAfter(asOf) ? "\u2588" : "\u2591");
		}
		return bar.toString();
	}

	/** Work and its parts down, the actors who have a role in any of them across, and the letters of the roles in the cells. */
	private Widget<?, C> raci(Work work) {
		List<Work> rows = new ArrayList<>();
		rows.add(work);
		for (AbstractWork part: work.getWork()) {
			rows.add((Work) WorkSupport.resolve(part));
		}
		Set<AbstractActor> involved = new LinkedHashSet<>();
		for (AbstractActor actor: allActors()) {
			if (rows.stream().anyMatch(row -> !letters(row, actor).isEmpty())) {
				involved.add(actor);
			}
		}
		List<Column<Work>> columns = new ArrayList<>();
		columns.add(column("Work", row -> row == work ? "All of it" : row.getName(), 24));
		for (AbstractActor actor: involved) {
			columns.add(column(actor.getId(), row -> letters(row, actor), actor.getId().length() + 2));
		}
		return table(rows, columns);
	}

	/** The letters of the roles that an actor has in work or in a step of a flow, such as RA. */
	String letters(Undergoer work, AbstractActor actor) {
		StringBuilder letters = new StringBuilder();
		for (String role: DemoProject.RACI) {
			if (WorkSupport.actors(work, role, asOf).contains(actor)) {
				letters.append(role.charAt(0));
			}
		}
		return letters.toString();
	}

	private static String constraint(Dependency dependency) {
		String lag = dependency.getLag() == null ? "" : ", " + dependency.getLag();
		return switch (dependency.getConstraint()) {
			case FINISH_TO_START -> "finish to start" + lag;
			case START_TO_START -> "start to start" + lag;
			case FINISH_TO_FINISH -> "finish to finish" + lag;
			case START_TO_FINISH -> "start to finish" + lag;
		};
	}

	/** The work that depends on work. */
	private List<Work> waiting(Work work) {
		List<Work> ret = new ArrayList<>();
		for (var candidate: project.getAllWork()) {
			if (candidate.getDependencies().stream().anyMatch(dependency -> dependency.getPredecessor() == work)) {
				ret.add((Work) candidate);
			}
		}
		return ret;
	}

	/** The estimate and what was booked, by commodity, with the parts rolled up. */
	private void effort(Work work, List<Widget<?, C>> body) {
		Map<Commodity, BigDecimal> estimates = AccountingSupport.balances(work, DemoProject.ESTIMATE, null);
		Map<Commodity, BigDecimal> actuals = AccountingSupport.balances(work, DemoProject.ACTUAL, asOf);
		Map<Commodity, BigDecimal[]> rows = new LinkedHashMap<>();
		estimates.forEach((commodity, amount) -> rows.computeIfAbsent(commodity, c -> new BigDecimal[] { BigDecimal.ZERO, BigDecimal.ZERO })[0] = amount);
		actuals.forEach((commodity, amount) -> rows.computeIfAbsent(commodity, c -> new BigDecimal[] { BigDecimal.ZERO, BigDecimal.ZERO })[1] = amount);
		if (rows.isEmpty()) {
			return;
		}
		Commodity currency = project.getCurrency();
		body.add(section.section(text.text("What it takes"), List.of(table(new ArrayList<>(rows.entrySet()), List.of(
				column("", row -> row.getKey().getName(), 4),
				amount("Estimate", row -> number(row.getValue()[0], row.getKey()), 3),
				amount("So far", row -> number(row.getValue()[1], row.getKey()), 3),
				amount("Estimate, $", row -> money(row.getKey().convert(row.getValue()[0], currency, asOf)), 3),
				amount("So far, $", row -> money(row.getKey().convert(row.getValue()[1], currency, asOf)), 3))))));
		if (isDone(work) || tasks(work).isEmpty()) {
			BigDecimal over = value(work, DemoProject.ACTUAL).subtract(value(work, DemoProject.ESTIMATE));
			if (over.signum() > 0) {
				body.add(badge.badge("Over the estimate by " + money(over), Variant.WARNING));
			}
		} else {
			for (AbstractWork part: work.getWork()) {
				if (part instanceof Work w && value(w, DemoProject.ACTUAL).compareTo(value(w, DemoProject.ESTIMATE)) > 0 && !isDone(w)) {
					body.add(badge.badge(title(w) + " is not done, and is over its estimate by "
							+ money(value(w, DemoProject.ACTUAL).subtract(value(w, DemoProject.ESTIMATE))), Variant.WARNING));
				}
			}
		}
	}

	private void payloads(String title, List<Payload> payloads, List<Widget<?, C>> body) {
		if (!payloads.isEmpty()) {
			body.add(section.section(text.text(title), List.of(table(payloads, List.of(
					column("As", payload -> payload.getPort() == null ? "" : payload.getPort().getName(), 3),
					column("", payload -> payload.getTarget() instanceof AbstractWork work ? title(work)
							: payload.getTarget() instanceof Named named ? named.getName() : "", 7))))));
		}
	}

	// --- Flow ----------------------------------------------------------------------------------

	/** A step of the flow, at every level: the flow itself is one. */
	private Widget<?, C> activity(AbstractActivity element) {
		Activity activity = FlowSupport.resolve(element);
		List<Widget<?, C>> body = new ArrayList<>();
		documentation(activity, body);
		List<Widget<?, C>> facts = new ArrayList<>();
		facts.add(text.text("Kind: " + kinds(activity)));
		List<String> instances = allWork().stream().filter(work -> work.getDefinition() == element).map(WorkViews::title).toList();
		facts.add(text.text("In this project: " + (instances.isEmpty() ? "none, which is not expected to happen" : String.join(", ", instances))));
		FlowDocument.known(activity).forEach(known -> facts.add(text.text(known)));
		body.add(list.list(false, facts));

		if (activity instanceof Flow flow) {
			List<String> problems = FlowSupport.check(flow);
			if (!problems.isEmpty()) {
				body.add(section.section(text.text("Problems"), problems.stream().<Widget<?, C>>map(problem -> badge.badge(problem, Variant.DANGER)).toList()));
			}
			body.add(section.section(text.text("Steps"), List.of(table(flow.getActivities(), List.of(
					column("Step", AbstractActivity::getName, 5),
					column("Needs", step -> ports(FlowSupport.resolve(step).getInputs()), 5),
					column("Then", step -> next(step), 6))))));
		}
		if (!activity.getInputs().isEmpty()) {
			body.add(section.section(text.text("Needs"), List.of(table(activity.getInputs(), List.of(
					column("Input", Port::getName, 3),
					column("What", WorkViews::what, 3),
					column("From", input -> from(element, input), 4))))));
		}
		List<Port> outcomes = new ArrayList<>(activity.getOutputs());
		outcomes.addAll(activity.getErrors());
		if (!outcomes.isEmpty()) {
			body.add(section.section(text.text("Outcomes"), List.of(table(outcomes, List.of(
					badge("Outcome", Port::getName, outcome -> outcome == activity.getOutputs().getFirst() ? Variant.SUCCESS : Variant.WARNING, 3),
					column("What", WorkViews::what, 3),
					column("Then", outcome -> to(element, outcome), 4))))));
		}
		List<Activity> rows = new ArrayList<>();
		rows.add(activity);
		if (activity instanceof Flow flow) {
			flow.getActivities().forEach(step -> rows.add(FlowSupport.resolve(step)));
		}
		body.add(section.section(text.text("RACI, by position"), List.of(positions(rows))));
		return section.section(text.text(activity.getName()), body);
	}

	private Widget<?, C> positions(List<Activity> rows) {
		List<Column<Activity>> columns = new ArrayList<>();
		columns.add(column("Step", row -> row == rows.getFirst() ? "All of it" : row.getName(), 24));
		if (project.getDefinition() instanceof Flow flow) {
			for (AbstractActor position: flow.getActors()) {
				if (rows.stream().anyMatch(row -> !letters(row, position).isEmpty())) {
					columns.add(column(position.getId(), row -> letters(row, position), position.getId().length() + 2));
				}
			}
		}
		return table(rows, columns);
	}

	/** Where a step leads, with the outcome it takes, if there is one. */
	static String next(AbstractActivity step) {
		List<String> ret = new ArrayList<>();
		for (Transition transition: FlowSupport.outgoing(step)) {
			String target = transition.getTarget() == step.eContainer() ? "done" : ((AbstractActivity) transition.getTarget()).getName();
			ret.add(transition instanceof Call ? "asks " + target
					: transition.isExpected() ? target
					: "if " + transition.getSourcePort().getName().toLowerCase(Locale.ROOT) + ": " + target);
		}
		return String.join("; ", ret);
	}

	/** What an outcome of a step leads to. */
	private static String to(AbstractActivity step, Port outcome) {
		List<String> ret = new ArrayList<>();
		for (Transition transition: FlowSupport.outgoing(step)) {
			if (outcome == transition.getSourcePort()) {
				ret.add(transition.getTarget() == step.eContainer() ? "the end of " + ((AbstractActivity) transition.getTarget()).getName()
						: ((AbstractActivity) transition.getTarget()).getName());
			}
		}
		return String.join(", ", ret);
	}

	/** The steps that an input comes from, or the flow the step is in. */
	private static String from(AbstractActivity step, Port input) {
		List<String> ret = new ArrayList<>();
		if (step.eContainer() instanceof Flow flow) {
			for (Transition transition: FlowSupport.inside(flow)) {
				Port port = transition.getTargetPort();
				if (transition.getTarget() == step && port != null && (port == input || port.eContainer() == input)) {
					String source = transition.getSource() == flow ? "the start of " + flow.getName() : ((AbstractActivity) transition.getSource()).getName();
					ret.add(source + (port == input ? "" : " (" + port.getName().toLowerCase(Locale.ROOT) + ")"));
				}
			}
		}
		for (Transition transition: FlowSupport.outgoing(step)) {
			if (transition instanceof Call call && call.getReplyPort() == input) {
				ret.add(((AbstractActivity) call.getTarget()).getName() + ", which it asks");
			}
		}
		return String.join("; ", ret);
	}

	static String ports(List<Port> ports) {
		return String.join(", ", ports.stream().map(Port::getName).toList());
	}

	/** What goes through a port: its parts, or its type, if it has them. */
	private static String what(Port port) {
		return port.getType() == null ? ports(port.getParts())
				: port.getType().getName() + (port.getUpperBound() == 1 ? "" : ", any number");
	}

	/** A step with the flow it is in. */
	private static String place(AbstractActivity activity) {
		return activity.getName() + (activity.eContainer() instanceof Flow flow ? ", in " + flow.getName() : "");
	}

	// --- Actors --------------------------------------------------------------------------------

	private Widget<?, C> actors(String name, List<AbstractActor> actors) {
		return section.section(text.text(name), List.of(table(actors, List.of(
				column("Actor", WorkViews::name, 3),
				column("Id", AbstractActor::getId, 2),
				amount("Responsible", actor -> count(actor, "Responsible"), 2),
				amount("Accountable", actor -> count(actor, "Accountable"), 2),
				amount("Consulted", actor -> count(actor, "Consulted"), 2),
				amount("Informed", actor -> count(actor, "Informed"), 2)))));
	}

	/** How many work items an actor, or anybody in a domain of actors, has a role in. */
	private String count(AbstractActor actor, String role) {
		List<AbstractActor> members = new ArrayList<>();
		collect(actor, members);
		return String.valueOf(allWork().stream()
				.filter(work -> WorkSupport.actors(work, role, asOf).stream().anyMatch(members::contains))
				.count());
	}

	private Widget<?, C> actor(AbstractActor actor) {
		List<Widget<?, C>> body = new ArrayList<>();
		if (actor instanceof Documented documented) {
			documentation(documented, body);
		}
		List<Work> open = new ArrayList<>();
		List<Work> done = new ArrayList<>();
		for (Work work: allWork()) {
			if (!letters(work, actor).isEmpty()) {
				(isDone(work) ? done : open).add(work);
			}
		}
		body.add(section.section(text.text("Open work"), List.of(roles(open, actor))));
		body.add(section.section(text.text("Done"), List.of(roles(done, actor))));
		return section.section(text.text(name(actor)), body);
	}

	private Widget<?, C> roles(List<Work> work, AbstractActor actor) {
		return work.isEmpty() ? text.text("None") : table(work, List.of(
				column("RACI", w -> letters(w, actor), 1),
				column("Work", WorkViews::title, 6),
				badge("Stage", w -> name(w.getStage()), w -> variant(w.getStage()), 2),
				column("Starts", w -> day(w.getStart()), 2),
				column("Ends", w -> day(w.getEnd()), 2)));
	}

	/** Actors that work is assigned to, in the order of the project: a domain with nobody in it, such as a team, is one. */
	private List<AbstractActor> allActors() {
		List<AbstractActor> ret = new ArrayList<>();
		for (AbstractActor actor: project.getActors()) {
			collect(actor, ret);
		}
		return ret;
	}

	private static void collect(AbstractActor actor, List<AbstractActor> accumulator) {
		if (actor instanceof ActorDomain domain && !domain.getActors().isEmpty()) {
			for (AbstractActor member: domain.getActors()) {
				collect(member, accumulator);
			}
		} else {
			accumulator.add(actor);
		}
	}

	// --- Pieces --------------------------------------------------------------------------------

	private List<Work> allWork() {
		List<Work> ret = new ArrayList<>();
		ret.add(project);
		for (var work: project.getAllWork()) {
			ret.add((Work) work);
		}
		return ret;
	}

	/** The work in work that is not made of other work. A release is made of references, and its work is counted where it is. */
	private static List<Work> tasks(Work work) {
		List<Work> ret = new ArrayList<>();
		for (var part: work.getAllWork()) {
			if (part.getWork().isEmpty()) {
				ret.add((Work) part);
			}
		}
		return ret;
	}

	private static boolean isDone(org.nasdanika.sdk.runtime.models.core.work.Work work) {
		return work.getStage() != null && "Done".equals(work.getStage().getName());
	}

	/** What an account of work and of its parts comes to in dollars: all of an estimate, and what was booked up to today. */
	private BigDecimal value(org.nasdanika.sdk.runtime.models.core.work.Work work, String account) {
		BigDecimal value = AccountingSupport.value((Work) work, account, project.getCurrency(), asOf);
		return value == null ? BigDecimal.ZERO : value;
	}

	private record Column<T>(String header, Function<T, String> text, Function<T, Variant> variant, int weight, boolean right) {

	}

	private static <T> Column<T> column(String header, Function<T, String> text, int weight) {
		return new Column<>(header, text, null, weight, false);
	}

	/** A column of amounts: right-aligned, as far as its width allows. */
	private static <T> Column<T> amount(String header, Function<T, String> text, int weight) {
		return new Column<>(header, text, null, weight, true);
	}

	private static <T> Column<T> badge(String header, Function<T, String> text, Function<T, Variant> variant, int weight) {
		return new Column<>(header, text, variant, weight, false);
	}

	/** A table whose cells are computed once. Right-aligned columns are padded to their widest cell. */
	private <T> Widget<?, C> table(List<T> rows, List<Column<T>> columns) {
		List<Table.Column<Integer, C>> ret = new ArrayList<>();
		for (Column<T> column: columns) {
			List<String> cells = new ArrayList<>();
			int width = column.header().length();
			for (T row: rows) {
				String cell = column.text().apply(row);
				cells.add(cell == null ? "" : cell);
				width = Math.max(width, cells.getLast().length());
			}
			int pad = width;
			Function<String, String> align = value -> column.right() ? " ".repeat(Math.max(0, pad - value.length())) + value : value;
			ret.add(new Table.Column<Integer, C>(text.text(align.apply(column.header())), index -> {
				Variant variant = column.variant() == null || cells.get(index).isEmpty() ? null : column.variant().apply(rows.get(index));
				String cell = align.apply(cells.get(index));
				return variant == null ? text.text(cell) : badge.badge(cell, variant);
			}, column.weight()));
		}
		List<Integer> indexes = new ArrayList<>();
		for (int i = 0; i < rows.size(); ++i) {
			indexes.add(i);
		}
		return table.table(ret, Table.Rows.of(indexes));
	}

	private void documentation(Documented element, List<Widget<?, C>> body) {
		String documentation = element.getDocumentationText();
		if (documentation != null && !documentation.isBlank()) {
			body.add(text.text(documentation.replaceAll("\\s+", " ").trim()));
		}
	}

	/** The file work is kept in, relative to the project's, where it has one of its own. */
	private void file(Work work, List<Widget<?, C>> facts) {
		Resource resource = work.eResource();
		EObject container = work.eContainer();
		if (resource == null || resource.getURI() == null || container != null && container.eResource() == resource) {
			return;
		}
		facts.add(text.text("File: " + (project.eResource() == null ? resource.getURI() : resource.getURI().deresolve(project.eResource().getURI()))));
	}

	/** Work by its code and its name: "8.2 Claims service". */
	static String title(AbstractWork work) {
		return (WorkVolume.code(work) + " " + work.getName()).trim();
	}

	private static String name(Stage stage) {
		return stage == null ? "" : stage.getName();
	}

	private static String name(AbstractActor actor) {
		return actor instanceof Named named ? named.getName() : actor.getId();
	}

	private static Variant variant(Stage stage) {
		return stage == null ? null : switch (stage.getName()) {
			case "Done" -> Variant.SUCCESS;
			case "In progress" -> Variant.PRIMARY;
			default -> Variant.SECONDARY;
		};
	}

	static String kinds(Kinded work) {
		List<String> names = new ArrayList<>();
		for (AbstractKind kind: work.getKinds()) {
			Kind target = kind instanceof KindReference reference ? reference.getTarget() : (Kind) kind;
			names.add(target.getName());
		}
		return String.join(", ", names);
	}

	private static LocalDate day(Date date) {
		return date == null ? null : date.toInstant().atZone(ZoneOffset.UTC).toLocalDate();
	}

	private static String day(LocalDate date) {
		return date == null ? "" : date.toString();
	}

	private static String number(BigDecimal amount, Commodity commodity) {
		return commodity.getSymbol() == null ? format(amount, commodity.getFractionDigits()) : commodity.getSymbol() + format(amount, 0);
	}

	/** Dollars, without the cents: these are estimates. */
	private static String money(BigDecimal amount) {
		return amount == null || amount.signum() == 0 ? "" : (amount.signum() < 0 ? "-$" : "$") + format(amount.abs(), 0);
	}

	private static String format(BigDecimal amount, int digits) {
		DecimalFormat format = new DecimalFormat("#,##0" + (digits == 0 ? "" : "." + "0".repeat(digits)), DecimalFormatSymbols.getInstance(Locale.US));
		return format.format(amount.setScale(digits, RoundingMode.HALF_EVEN));
	}

	private static String share(BigDecimal part, BigDecimal whole) {
		return whole.signum() == 0 ? "" : ", " + part.multiply(BigDecimal.valueOf(100)).divide(whole, 0, RoundingMode.HALF_UP) + "%";
	}

}
