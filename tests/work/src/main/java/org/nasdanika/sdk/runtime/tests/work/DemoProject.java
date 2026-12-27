package org.nasdanika.sdk.runtime.tests.work;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingFactory;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.Conversion;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.flow.Port;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecycleFactory;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Transition;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.ActorDomain;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.FlowSupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;
import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Dependency;
import org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint;
import org.nasdanika.sdk.runtime.models.core.work.WorkFactory;
import org.nasdanika.sdk.runtime.models.core.work.WorkReference;

/**
 * A made-up software project of a made-up insurer: a portal where customers follow their claims.
 *
 * <p>The architecture part is made from {@link ArchitectureFlow}, which follows the phases of the
 * TOGAF ADM as far as a project of this size needs them: preliminary, vision, the business, data,
 * application and technology architectures, and opportunities and solutions, where the work is cut
 * into work packages and grouped into transition architectures. The work packages are then handed to
 * delivery teams. Migration planning and governance of the implementation are left out.
 *
 * <ul>
 * <li>The work breakdown structure is work that contains work, and its kinds say what is a phase, a
 * deliverable, a task and a work package. The phases, their steps, who does them and what waits for
 * what come from the flow.</li>
 * <li>The project says the rest: people and teams for the positions of the flow, names of steps that
 * are about claims, dates, and where a step starts before what it waits for has ended. The work
 * packages are its own, and the flow does not have them.</li>
 * <li>Each work item has a plan, and a history of stages: planned, in progress, done.</li>
 * <li>Actors are the business, the architects, an assistant, and four delivery teams. RACI is four
 * roles on each work item, and exactly one actor is accountable for each.</li>
 * <li>Estimates and actual effort are entries of two accounts on each work item, in hours at
 * several rates, in tokens of the assistant, and in dollars. They roll up.</li>
 * <li>The transition architectures refer to the work packages, so there is a second breakdown, by
 * release.</li>
 * </ul>
 *
 * Three things are off, on purpose, for the explorer to show. The handover of the work packages
 * slipped from December to January, past its deadline, and one work package still starts before it.
 * And the identity work package, which started early, has taken more than its estimate already. The
 * project as a whole ends four weeks before its own deadline.
 */
public final class DemoProject {

	/** Today, for the demo: what happened up to this day is recorded. */
	public static final LocalDate AS_OF = LocalDate.of(2026, 12, 23);

	/** The day the plan was made. */
	public static final LocalDate PLANNED_ON = LocalDate.of(2026, 9, 1);

	/** The roles of a RACI matrix, in the order of its letters. */
	public static final List<String> RACI = List.of("Responsible", "Accountable", "Consulted", "Informed");

	/** The accounts of each work item that takes something. */
	public static final String ESTIMATE = "estimate";
	public static final String ACTUAL = "actual";

	private final Map<String, AbstractActor> actors = new LinkedHashMap<>();

	private Work project;
	private Dimension calendar;

	private Stage planned;
	private Stage inProgress;
	private Stage done;
	private Lifecycle lifecycle;

	private Kind projectKind;
	private Kind deliverable;
	private Kind task;
	private Kind workPackage;
	private Kind transition;

	private Commodity usd;
	private Commodity businessHour;
	private Commodity architectHour;
	private Commodity developerHour;
	private Commodity token;

	private DemoProject() {
	}

	/** The demo project, made in memory. The kinds and the lifecycle of its work are catalogs of their own, which it refers to. */
	public static Work generate() {
		return new DemoProject().build();
	}

	private Work build() {
		definitions();
		Flow flow = ArchitectureFlow.create((KindCatalog) projectKind.eContainer());
		project = FlowSupport.instantiate(flow);
		rename(project, "Claims Portal");
		project.setDocumentation("""
				A portal where the customers of an insurer report claims and follow them, made up for the \
				demo of the work model. The architecture follows the phases of the TOGAF ADM from the \
				preliminary phase to opportunities and solutions, and hands work packages to delivery teams. \
				The contract for the old site ends with April, which is the deadline.""");
		project.setDeadline(date("2027-04-30"));
		project.getLifecycles().add(lifecycle);
		for (var work: project.getAllWork()) {
			work.getLifecycles().add(lifecycle);
			moved((Work) work, planned, PLANNED_ON);
		}
		calendar = OccupancyFactory.eINSTANCE.createDimension();
		calendar.setName("Calendar");
		calendar.setId("calendar");
		calendar.setComparator(AccountingSupport.ISO8601);
		project.getDimensions().add(calendar);
		commodities();
		actors();
		staff(flow);
		moved(project, inProgress, date("2026-09-07"));

		preliminary();
		vision();
		business();
		Work data = data();
		Work applications = applications();
		technology();
		Work solutions = solutions();
		delivery(data, applications, solutions);
		overlaps();

		// Ids for what has none yet, so that references are by id
		AccountingSupport.identify(project);
		AccountingSupport.identify(projectKind.eContainer());
		AccountingSupport.identify(lifecycle);
		return project;
	}

	/** Finds an actor of the project for each position of the flow. */
	private void staff(Flow flow) {
		for (AbstractActor position: List.copyOf(flow.getActors())) {
			AbstractActor[] found = switch (position.getId()) {
				case "experts" -> new AbstractActor[] { actors.get("claims") };
				case "teams" -> new AbstractActor[] { actors.get("portal"), actors.get("integration"), actors.get("data-team") };
				case "operations" -> new AbstractActor[] { actors.get("platform") };
				default -> new AbstractActor[] { actors.get(position.getId()) };
			};
			WorkSupport.staff(project, position, found);
		}
	}

	/**
	 * By the flow a step starts when what it waits for is done. The project does not have the time,
	 * and starts some of them earlier: a planner calls it fast tracking.
	 */
	private void overlaps() {
		Work business = find(project, "B. Business architecture");
		Work data = find(project, "C. Data architecture");
		Work applications = find(project, "C. Application architecture");
		Work technology = find(project, "D. Technology architecture");
		Work solutions = find(project, "E. Opportunities and solutions");
		overlap(data, business, "P14D");
		overlap(technology, applications, "P21D");
		overlap(find(project, "Delivery"), solutions, null); // For customer identity
		Work entities = find(data, "Entities and where they are mastered");
		overlap(find(data, "Classification and retention"), entities, "P7D");
		overlap(find(data, "History of claims to migrate"), entities, "P10D");
		overlap(find(applications, "Interfaces to the claims system"), find(applications, "Systems and containers"), "P9D");
		overlap(find(technology, "Environments and pipelines"), find(technology, "Hosting options compared"), "P7D");
		Work packages = find(solutions, "Work packages and estimates");
		overlap(packages, find(solutions, "Gap analysis"), "P2D");
		overlap(find(solutions, "Transition architectures"), packages, "P5D");
	}

	/** Work starts some time after other work starts, and not after it ends. */
	private static void overlap(Work work, Work predecessor, String lag) {
		Dependency dependency = work.getDependencies().stream().filter(candidate -> candidate.getPredecessor() == predecessor).findFirst().orElseThrow();
		dependency.setConstraint(TemporalConstraint.START_TO_START);
		dependency.setLag(lag);
	}

	// --- Phases --------------------------------------------------------------------------------

	private void preliminary() {
		Work phase = phase("Preliminary",
				"Who does what, by which principles, and with which tools: what has to be settled before there is an architecture.");
		task(phase, "Scope and stakeholders", "2026-09-07", "2026-09-09", 16, 14, architectHour);
		task(phase, "Architecture principles", "2026-09-10", "2026-09-15", 24, 22, architectHour);
		task(phase, "Model repository and tools", "2026-09-14", "2026-09-18", 24, 31, architectHour);
		finish(phase);
	}

	private void vision() {
		Work phase = phase("A. Architecture vision",
				"What the portal is for, how anybody will know that it works, and a sketch that everybody can agree on.");
		rename(find(phase, "Concerns of stakeholders"), "Concerns of customers and claims handlers");
		task(phase, "Concerns of customers and claims handlers", "2026-09-21", "2026-09-25", 30, 34, businessHour);
		task(phase, "Goals and measures", "2026-09-24", "2026-09-29", 16, 16, businessHour);
		task(phase, "Solution sketch", "2026-09-28", "2026-10-02", 32, 30, architectHour);
		finish(phase);
	}

	private void business() {
		Work phase = phase("B. Business architecture",
				"How a claim is reported, assessed and paid today, and what changes for whom.");
		Work processes = rename(find(phase, "Business processes"), "Claim processes");
		rename(find(processes, "Current process"), "Current process with the claims department");
		task(processes, "Current process with the claims department", "2026-10-05", "2026-10-13", 40, 46, architectHour);
		Work target = task(processes, "Target process", "2026-10-14", "2026-10-21", 40, 38, architectHour);
		tokens(target, "Drafts of the process model", 3_000_000, 4_150_000);
		task(phase, "Business vocabulary", "2026-10-12", "2026-10-23", 32, 27, architectHour);
		finish(phase);
	}

	private Work data() {
		Work phase = phase("C. Data architecture",
				"What the portal knows about a claim, a policy and a customer, where each of them is mastered, and who may see it.");
		task(phase, "Entities and where they are mastered", "2026-10-19", "2026-10-30", 56, 61, architectHour);
		task(phase, "Classification and retention", "2026-10-26", "2026-11-03", 24, 24, architectHour);
		raci(rename(find(phase, "History to migrate"), "History of claims to migrate"), "A:data R:data C:data-team");
		task(phase, "History of claims to migrate", "2026-10-29", "2026-11-06", 32, 40, architectHour);
		finish(phase);
		return phase;
	}

	private Work applications() {
		Work phase = phase("C. Application architecture",
				"The portal, the services behind it and what they exchange with the claims system.");
		Work containers = task(phase, "Systems and containers", "2026-10-26", "2026-11-06", 48, 52, architectHour);
		tokens(containers, "Diagrams checked against the model", 5_000_000, 6_700_000);
		raci(rename(find(phase, "Interfaces"), "Interfaces to the claims system"), "A:lead R:integration,lead C:data");
		task(phase, "Interfaces to the claims system", "2026-11-04", "2026-11-13", 48, 44, architectHour);
		task(phase, "Threats and controls", "2026-11-09", "2026-11-20", 40, 47, architectHour);
		finish(phase);
		return phase;
	}

	private void technology() {
		Work phase = phase("D. Technology architecture",
				"What it all runs on, and what running it costs.");
		Work options = task(phase, "Hosting options compared", "2026-11-16", "2026-11-25", 40, 36, architectHour);
		Work policies = task(options, "Check against the policies", "2026-11-18", "2026-11-20", 2, 1, architectHour); // The options call it
		tokens(policies, "Comparison of options against the policies", 4_000_000, 3_300_000);
		task(phase, "Environments and pipelines", "2026-11-23", "2026-12-04", 48, 55, developerHour);
		finish(phase);
	}

	private Work solutions() {
		Work phase = phase("E. Opportunities and solutions",
				"The gaps between what is there and what was designed, cut into work packages, and grouped into transition architectures that each are of use to somebody.");
		task(phase, "Gap analysis", "2026-12-07", "2026-12-11", 32, 30, architectHour);
		Work packages = task(phase, "Work packages and estimates", "2026-12-09", "2026-12-16", 40, 49, architectHour);
		tokens(packages, "Drafts of the work packages from the models", 6_000_000, 7_900_000);

		Work transitions = planned(phase, "Transition architectures", "2026-12-14", "2026-12-18");
		estimate(transitions, 24, architectHour);
		moved(transitions, inProgress, date("2026-12-15"));
		actual(transitions, 18, architectHour, date("2026-12-15"), AS_OF);
		replan(transitions, "2026-12-14", "2027-01-08");

		Work handover = planned(phase, "Handover to the delivery teams", "2026-12-17", "2026-12-18");
		handover.setDocumentation("""
				Each team gets its work package: the elements of the models it is about, its interfaces, the \
				decisions behind it, what it depends on, and what says that it is done. The teams were \
				promised it by the end of the year.""");
		handover.setDeadline(date("2026-12-31"));
		estimate(handover, 12, architectHour);
		// It slipped: the sponsor asked for a second look at the releases. The plan of December stays as the baseline
		replan(handover, "2027-01-11", "2027-01-12");
		moved(phase, inProgress, date("2026-12-07"));
		return phase;
	}

	// --- Delivery ------------------------------------------------------------------------------

	private void delivery(Work data, Work applications, Work solutions) {
		Work handover = find(solutions, "Handover to the delivery teams");
		Work delivery = phase("Delivery",
				"The work packages, each with the team that is responsible for it. The architects stay on, as consulted.");
		moved(delivery, inProgress, date("2026-12-07"));

		Work identity = workPackage(delivery, "Customer identity", "A:platform R:platform C:security I:portal",
				"Customers sign in, and see their own claims only. It started before the handover, because the release of everything else waits for it.");
		Work provider = done(item(identity, "Identity provider", task, "2026-12-07", "2026-12-18", "A:platform R:platform C:security"), 40, 63, developerHour);
		Work consent = item(identity, "Consent and access rules", task, "2026-12-21", "2027-01-08", "A:security R:platform,security I:portal");
		estimate(consent, 40, developerHour);
		moved(consent, inProgress, date("2026-12-21"));
		actual(consent, 21, developerHour, date("2026-12-21"), AS_OF);
		dollars(identity, "Identity provider, yearly subscription", "4800.00", "5400.00", date("2026-12-10"));
		WorkSupport.depend(consent, provider);
		WorkSupport.depend(provider, applications);
		moved(identity, inProgress, date("2026-12-07"));

		Work claims = workPackage(delivery, "Claims service", "A:integration R:integration C:lead,claims I:portal,data-team",
				"One interface to claims for the portal, in front of the claims system.");
		Work status = future(claims, "Status of a claim", "2027-01-13", "2027-02-05", "A:integration R:integration C:claims", 120);
		future(claims, "Reporting a claim", "2027-02-08", "2027-03-12", "A:integration R:integration C:claims,security", 200);
		WorkSupport.depend(claims, handover);

		Work migration = workPackage(delivery, "Claims history", "A:data-team R:data-team C:data,claims I:integration",
				"The claims of the last seven years, where the portal can show them.");
		Work load = future(migration, "Load and reconcile", "2027-01-04", "2027-01-29", "A:data-team R:data-team C:data", 140);
		future(migration, "Daily updates", "2027-02-01", "2027-02-19", "A:data-team R:data-team C:integration", 80);
		WorkSupport.depend(migration, data);
		WorkSupport.depend(migration, handover); // Not satisfied since the handover slipped

		Work portal = workPackage(delivery, "Portal", "A:portal R:portal C:owner,lead I:claims,integration",
				"What customers see.");
		Work follow = future(portal, "Follow a claim", "2027-01-25", "2027-02-19", "A:portal R:portal C:owner", 160);
		Work report = future(portal, "Report a claim", "2027-02-22", "2027-04-02", "A:portal R:portal C:owner,claims", 240);
		WorkSupport.depend(portal, handover);
		WorkSupport.depend(follow, status, TemporalConstraint.START_TO_START, "P7D"); // The interface is stable a week after it is started
		WorkSupport.depend(follow, consent);
		WorkSupport.depend(follow, load, TemporalConstraint.FINISH_TO_FINISH, null);
		WorkSupport.depend(report, follow);

		// What was made of the architecture, and is to be handed over when the releases are settled
		Work packages = find(solutions, "Work packages and estimates");
		for (AbstractWork part: delivery.getWork()) {
			WorkSupport.addOutput(packages, part, port(FlowSupport.resolve(packages.getDefinition()).getOutputs(), "work-packages"));
			WorkSupport.addInput(handover, part, port(FlowSupport.resolve(handover.getDefinition()).getInputs(), "work-packages"));
		}

		// A second breakdown of the same work, by release
		Work transitions = find(solutions, "Transition architectures");
		release(transitions, "Release 1: follow a claim", "A customer signs in and sees where a claim is.", identity, status, migration, follow);
		release(transitions, "Release 2: report a claim", "A customer reports a claim, with photos, and does not need to call.", find(claims, "Reporting a claim"), report);
	}

	private void release(Work transitions, String name, String documentation, Work... parts) {
		Work release = CoreFactory.eINSTANCE.createWork();
		release.setName(name);
		release.setDocumentation(documentation);
		kind(release, transition);
		raci(release, "A:owner R:lead I:sponsor,claims");
		transitions.getWork().add(release);
		moved(release, planned, PLANNED_ON);
		for (Work part: parts) {
			WorkReference reference = WorkFactory.eINSTANCE.createWorkReference();
			reference.setName(part.getName());
			reference.setTarget(part);
			release.getWork().add(reference);
		}
	}

	// --- Work ----------------------------------------------------------------------------------

	/** A phase of the flow, and what it is about in this project. */
	private Work phase(String name, String documentation) {
		Work work = find(project, name);
		work.setDocumentation(documentation);
		return work;
	}

	/** A name of the project in the place of the one the flow has. */
	private static Work rename(Work work, String name) {
		work.setName(name);
		work.setId(slug(name));
		return work;
	}

	private static Port port(List<Port> ports, String id) {
		return ports.stream().filter(port -> id.equals(port.getId())).findFirst().orElseThrow();
	}

	private Work workPackage(Work parent, String name, String raci, String documentation) {
		Work work = item(parent, name, workPackage, null, null, raci);
		work.setDocumentation(documentation);
		work.setPriority(parent.getWork().size());
		return work;
	}

	/** A step of the flow with the days it is planned for. */
	private Work planned(Work parent, String name, String start, String end) {
		Work work = find(parent, name);
		WorkSupport.plan(work, calendar, start, end);
		return work;
	}

	/** A step of the flow that is done, on the days of its plan. */
	private Work task(Work parent, String name, String start, String end, int estimate, int actual, Commodity hour) {
		return done(planned(parent, name, start, end), estimate, actual, hour);
	}

	private Work done(Work work, int estimate, int actual, Commodity hour) {
		estimate(work, estimate, hour);
		actual(work, actual, hour, work.getStart(), work.getEnd());
		moved(work, inProgress, work.getStart());
		moved(work, done, work.getEnd());
		return work;
	}

	private Work future(Work parent, String name, String start, String end, String raci, int estimate) {
		Work work = item(parent, name, task, start, end, raci);
		estimate(work, estimate, developerHour);
		return work;
	}

	private Work item(Work parent, String name, Kind kind, String start, String end, String raci) {
		Work work = CoreFactory.eINSTANCE.createWork();
		work.setName(name);
		parent.getWork().add(work);
		kind(work, kind);
		work.getLifecycles().add(lifecycle);
		if (start != null) {
			WorkSupport.plan(work, calendar, start, end);
		}
		raci(work, raci);
		moved(work, planned, PLANNED_ON);
		return work;
	}

	private void replan(Work work, String start, String end) {
		WorkSupport.plan(work, calendar, start, end);
	}

	/** Moves work and the deliverables in it to the stages that follow from their parts, which are done. */
	private void finish(Work work) {
		moved(work, inProgress, work.getStart());
		moved(work, done, work.getEnd());
		for (AbstractWork part: work.getWork()) {
			if (part instanceof Work w && !w.getWork().isEmpty() && w.getStage() == planned) {
				finish((Work) part);
			}
		}
	}

	/** Ends the stay in the current stage, and starts one in the next. */
	static void moved(Work work, Stage stage, LocalDate on) {
		Date date = Date.from(on.atStartOfDay(ZoneOffset.UTC).toInstant());
		if (!work.getSojourns().isEmpty()) {
			work.getSojourns().getLast().setEnd(date);
		}
		Sojourn sojourn = LifecycleFactory.eINSTANCE.createSojourn();
		sojourn.setStage(stage);
		sojourn.setStart(date);
		work.getSojourns().add(sojourn);
	}

	private static void kind(Work work, Kind kind) {
		KindReference reference = KindFactory.eINSTANCE.createKindReference();
		reference.setId(kind.getId());
		reference.setTarget(kind);
		work.getKinds().add(reference);
	}

	static Work find(Work parent, String name) {
		for (AbstractWork part: parent.getWork()) {
			if (part instanceof Work work && name.equals(work.getName())) {
				return work;
			}
		}
		throw new IllegalArgumentException("No " + name + " in " + parent.getName());
	}

	private static LocalDate date(String date) {
		return LocalDate.parse(date);
	}

	/** Who does it, in the place of what the flow says, if it does. */
	private void raci(Work work, String assignments) {
		work.getRoles().clear();
		work.getRoles().addAll(FlowBuilder.raci(assignments, actors));
	}

	// --- What it takes -------------------------------------------------------------------------

	private static Account account(Work work, String id, String name) {
		for (var account: work.getAccounts()) {
			if (id.equals(account.getId())) {
				return (Account) account;
			}
		}
		Account account = AccountingFactory.eINSTANCE.createAccount();
		account.setId(id);
		account.setName(name);
		work.getAccounts().add(account);
		return account;
	}

	private static void book(Account account, String name, LocalDate date, Commodity commodity, BigDecimal amount) {
		Transaction transaction = AccountingFactory.eINSTANCE.createTransaction();
		transaction.setName(name);
		transaction.setDate(date);
		transaction.setCommodity(commodity);
		transaction.setAmount(amount);
		account.getEntries().add(transaction);
	}

	private void estimate(Work work, int hours, Commodity hour) {
		book(account(work, ESTIMATE, "Estimate"), "Effort", PLANNED_ON, hour, BigDecimal.valueOf(hours));
	}

	/** The hours of a work item, spread evenly over its weeks: an entry a week, as in a time sheet. */
	private static void actual(Work work, int hours, Commodity hour, LocalDate start, LocalDate end) {
		List<LocalDate> weeks = new ArrayList<>(); // Their last days: Fridays, and the last day of the work
		for (LocalDate day = start; !day.isAfter(end); day = day.plusDays(1)) {
			if (day.equals(end) || day.getDayOfWeek() == DayOfWeek.FRIDAY) {
				weeks.add(day);
			}
		}
		BigDecimal left = BigDecimal.valueOf(hours);
		for (int i = 0; i < weeks.size(); ++i) {
			BigDecimal share = left.divide(BigDecimal.valueOf(weeks.size() - i), 0, RoundingMode.HALF_UP);
			book(account(work, ACTUAL, "Actual"), "Time sheet", weeks.get(i), hour, share);
			left = left.subtract(share);
		}
	}

	private void tokens(Work work, String name, long estimate, long actual) {
		book(account(work, ESTIMATE, "Estimate"), name, PLANNED_ON, token, BigDecimal.valueOf(estimate));
		book(account(work, ACTUAL, "Actual"), name, work.getEnd(), token, BigDecimal.valueOf(actual));
	}

	private void dollars(Work work, String name, String estimate, String actual, LocalDate on) {
		book(account(work, ESTIMATE, "Estimate"), name, PLANNED_ON, usd, new BigDecimal(estimate));
		book(account(work, ACTUAL, "Actual"), name, on, usd, new BigDecimal(actual));
	}

	// --- Definitions ---------------------------------------------------------------------------

	/** The kinds of work and its stages: catalogs that other projects can refer to as well. */
	private void definitions() {
		KindCatalog kinds = KindFactory.eINSTANCE.createKindCatalog();
		kinds.setName("Kinds of work");
		projectKind = kind(kinds, "Project");
		kind(kinds, "Phase");
		deliverable = kind(kinds, "Deliverable");
		task = kind(kinds, "Task");
		workPackage = kind(kinds, "Work package");
		workPackage.getSpecializes().add(deliverable);
		transition = kind(kinds, "Transition architecture");
		transition.getSpecializes().add(deliverable);

		lifecycle = lifecycle();
		planned = lifecycle.getStages().get(0);
		inProgress = lifecycle.getStages().get(1);
		done = lifecycle.getStages().get(2);
	}

	/** The stages of work, whatever it is: planned, in progress, done. */
	static Lifecycle lifecycle() {
		Lifecycle lifecycle = LifecycleFactory.eINSTANCE.createLifecycle();
		lifecycle.setName("Lifecycle of work");
		Stage planned = stage(lifecycle, "Planned");
		Stage inProgress = stage(lifecycle, "In progress");
		Stage done = stage(lifecycle, "Done");
		lifecycle.getInitial().add(planned);
		transition(lifecycle, "Start", planned, inProgress);
		transition(lifecycle, "Finish", inProgress, done);
		transition(lifecycle, "Reopen", done, inProgress);
		return lifecycle;
	}

	private static Kind kind(KindCatalog catalog, String name) {
		Kind kind = KindFactory.eINSTANCE.createKind();
		kind.setName(name);
		kind.setId(slug(name));
		catalog.getKinds().add(kind);
		return kind;
	}

	private static Stage stage(Lifecycle lifecycle, String name) {
		Stage stage = LifecycleFactory.eINSTANCE.createStage();
		stage.setName(name);
		lifecycle.getStages().add(stage);
		return stage;
	}

	private static void transition(Lifecycle lifecycle, String name, Stage from, Stage to) {
		Transition transition = LifecycleFactory.eINSTANCE.createTransition();
		transition.setName(name);
		transition.getFrom().add(from);
		transition.setTo(to);
		lifecycle.getTransitions().add(transition);
	}

	private void commodities() {
		usd = commodity("US Dollar", "USD", 2);
		usd.setSymbol("$");
		project.setCurrency(usd);
		businessHour = commodity("Hour of the business", "BUSINESS-HOUR", 0);
		architectHour = commodity("Hour of an architect", "ARCHITECT-HOUR", 0);
		developerHour = commodity("Hour of a delivery team", "TEAM-HOUR", 0);
		token = commodity("Token of the assistant", "TOKEN", 0);
		rate(businessHour, "95.00", null);
		rate(architectHour, "140.00", null);
		rate(developerHour, "115.00", null);
		rate(token, "6.00", "1000000"); // Made up, as the other rates are
	}

	private Commodity commodity(String name, String code, int digits) {
		Commodity commodity = AccountingFactory.eINSTANCE.createCommodity();
		commodity.setName(name);
		commodity.setCode(code);
		commodity.setFractionDigits(digits);
		project.getCommodities().add(commodity);
		return commodity;
	}

	private void rate(Commodity commodity, String dollars, String per) {
		Conversion conversion = AccountingFactory.eINSTANCE.createConversion();
		conversion.setTarget(usd);
		conversion.setBuy(new BigDecimal(dollars));
		conversion.setPer(per == null ? null : new BigDecimal(per));
		conversion.setDate(PLANNED_ON);
		commodity.getConversions().add(conversion);
	}

	private void actors() {
		ActorDomain business = domain(null, "business", "Business");
		actor(business, "sponsor", "Sponsor", "Pays for the project, and decides what it is worth.");
		actor(business, "owner", "Product owner", "Speaks for the customers, and decides what comes first.");
		actor(business, "claims", "Claims department", "Knows how a claim is handled, and will work with what is built.");
		ActorDomain architecture = domain(null, "architecture", "Architecture");
		actor(architecture, "lead", "Lead architect", "Answers for the architecture as a whole.");
		actor(architecture, "data", "Data architect", null);
		actor(architecture, "security", "Security architect", null);
		actor(architecture, "assistant", "Modeling assistant", "An AI assistant: responsible for drafts, and accountable for nothing.");
		ActorDomain delivery = domain(null, "delivery", "Delivery teams");
		domain(delivery, "portal", "Portal team");
		domain(delivery, "integration", "Integration team");
		domain(delivery, "data-team", "Data team");
		domain(delivery, "platform", "Platform team");
	}

	private ActorDomain domain(ActorDomain parent, String id, String name) {
		ActorDomain domain = RoleFactory.eINSTANCE.createActorDomain();
		domain.setId(id);
		domain.setName(name);
		(parent == null ? project.getActors() : parent.getActors()).add(domain);
		actors.put(id, domain);
		return domain;
	}

	private void actor(ActorDomain domain, String id, String name, String documentation) {
		Actor actor = RoleFactory.eINSTANCE.createActor();
		actor.setId(id);
		actor.setName(name);
		if (documentation != null) {
			actor.setDocumentation(documentation);
		}
		domain.getActors().add(actor);
		actors.put(id, actor);
	}

	/** A name as a part of a path. */
	public static String slug(String name) {
		return KeySupport.slug(name);
	}

}
