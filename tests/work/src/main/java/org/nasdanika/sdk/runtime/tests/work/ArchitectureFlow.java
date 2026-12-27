package org.nasdanika.sdk.runtime.tests.work;

import java.util.List;

import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.flow.Activity;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.flow.FlowFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;

/**
 * How a project with an architecture is done, whatever it builds: the phases of the TOGAF ADM as far
 * as a project of a modest size needs them, and the delivery that they lead to. {@link DemoProject}
 * is made from it.
 *
 * <p>It knows no customer, no claims and no dates. Who does a step is a position, such as the
 * security architect. What a phase needs and gives is at its ports, so whether every phase gets what
 * it needs can be checked before there is a project.
 *
 * <p>One path is not expected: threats that are not accepted lead to changes of the design, and back.
 * A project has work for it when it happens, and not before. And one step calls another: options are
 * checked against the policies while they are compared, and not after.
 */
public final class ArchitectureFlow extends FlowBuilder {

	private ArchitectureFlow(KindCatalog kinds) {
		super(kinds);
	}

	/** The flow, whose activities are of kinds in a catalog. */
	public static Flow create(KindCatalog kinds) {
		return new ArchitectureFlow(kinds).build();
	}

	private Flow build() {
		position("sponsor", "Sponsor", "Pays, and decides what it is worth.");
		position("owner", "Product owner", "Speaks for those who will use it.");
		position("experts", "Business experts", "Know how it is done today, and will work with what is built.");
		position("lead", "Lead architect", "Answers for the architecture as a whole.");
		position("data", "Data architect", null);
		position("security", "Security architect", null);
		position("assistant", "Modeling assistant", "An AI assistant: responsible for drafts, and accountable for nothing.");
		position("teams", "Delivery teams", "Build it.");
		position("operations", "Operations", "Run it, and build what it runs on.");

		describe(flow, "Architecture to delivery", "project", "A:sponsor R:lead C:experts,security I:teams,operations", """
				How a project with an architecture is done: the phases of the TOGAF ADM from the preliminary \
				phase to opportunities and solutions, as far as a project of a modest size needs them, and \
				the delivery of the work packages.""");
		Flow preliminary = preliminary();
		Flow vision = vision();
		Flow business = business();
		Flow data = data();
		Flow applications = applications();
		Flow technology = technology();
		Flow solutions = solutions();
		Activity delivery = step(flow, "Delivery", "phase", "A:sponsor R:teams,operations C:lead,security I:experts");
		delivery.setDocumentation("The work packages, each with a team that is responsible for it. What they are is different every time, so the flow ends here.");

		pass(preliminary, "Principles", vision, "Principles");
		pass(vision, "Vision", business, "Vision");
		pass(business, "Business architecture", data, "Business architecture");
		pass(business, "Business architecture", applications, "Business architecture");
		pass(applications, "Application architecture", technology, "Application architecture");
		pass(data, "Data architecture", solutions, "Architecture/Data");
		pass(applications, "Application architecture", solutions, "Architecture/Applications");
		pass(technology, "Technology architecture", solutions, "Architecture/Technology");
		pass(solutions, "Work packages", delivery, "Work packages");
		type(solutions.getOutputs(), "Work packages", CorePackage.Literals.WORK);
		type(delivery.getInputs(), "Work packages", CorePackage.Literals.WORK);

		AccountingSupport.identify(flow);
		return flow;
	}

	// --- Phases --------------------------------------------------------------------------------

	private Flow preliminary() {
		Flow phase = phase("Preliminary", "A:sponsor R:lead C:security I:owner",
				"Who does what, by which principles, and with which tools: what has to be settled before there is an architecture.");
		Activity scope = step(phase, "Scope and stakeholders", "task", "A:sponsor R:lead C:owner");
		Activity principles = step(phase, "Architecture principles", "task", "A:lead R:lead C:security,sponsor");
		Activity repository = step(phase, "Model repository and tools", "task", "A:lead R:assistant,lead I:teams,operations");
		pass(scope, "Scope", principles, "Scope");
		then(scope, repository);
		pass(principles, "Principles", phase, "Principles");
		return phase;
	}

	private Flow vision() {
		Flow phase = phase("A. Architecture vision", "A:sponsor R:lead C:owner,experts I:security",
				"What it is for, how anybody will know that it works, and a sketch that everybody can agree on.");
		Activity concerns = step(phase, "Concerns of stakeholders", "task", "A:owner R:owner,lead C:experts");
		Activity goals = step(phase, "Goals and measures", "task", "A:sponsor R:owner C:lead");
		Activity sketch = step(phase, "Solution sketch", "task", "A:lead R:lead C:owner,security I:sponsor");
		pass(phase, "Principles", sketch, "Principles");
		pass(concerns, "Concerns", sketch, "Concerns");
		pass(goals, "Goals", phase, "Vision/Goals");
		pass(sketch, "Sketch", phase, "Vision/Sketch");
		return phase;
	}

	private Flow business() {
		Flow phase = phase("B. Business architecture", "A:owner R:lead C:experts I:sponsor",
				"How it is done today, and what changes for whom.");
		Flow processes = describe(add(phase, FlowFactory.eINSTANCE.createFlow()), "Business processes", "deliverable", "A:owner R:lead C:experts", null);
		Activity current = step(processes, "Current process", "task", "A:lead R:lead C:experts");
		Activity target = step(processes, "Target process", "task", "A:owner R:lead C:experts,owner");
		Activity vocabulary = step(phase, "Business vocabulary", "task", "A:owner R:assistant,lead C:experts I:data");
		pass(phase, "Vision", processes, "Vision");
		pass(processes, "Vision", target, "Vision");
		pass(current, "Current process", target, "Current process");
		pass(target, "Target process", processes, "Target process");
		pass(processes, "Target process", phase, "Business architecture/Target process");
		pass(vocabulary, "Vocabulary", phase, "Business architecture/Vocabulary");
		return phase;
	}

	private Flow data() {
		Flow phase = phase("C. Data architecture", "A:lead R:data C:experts,security I:teams",
				"What there is to know, where each part of it is mastered, and who may see it.");
		Activity entities = step(phase, "Entities and where they are mastered", "task", "A:data R:data C:experts I:teams");
		Activity classification = step(phase, "Classification and retention", "task", "A:security R:data C:security I:owner");
		Activity history = step(phase, "History to migrate", "task", "A:data R:data C:teams");
		pass(phase, "Business architecture", entities, "Business architecture");
		pass(entities, "Entities", classification, "Entities");
		pass(entities, "Entities", history, "Entities");
		pass(entities, "Entities", phase, "Data architecture/Entities");
		pass(classification, "Rules", phase, "Data architecture/Rules");
		pass(history, "Migration", phase, "Data architecture/Migration");
		return phase;
	}

	private Flow applications() {
		Flow phase = phase("C. Application architecture", "A:lead R:lead C:security,teams I:owner",
				"The applications, the services behind them, and what they exchange with what is there already.");
		Activity containers = step(phase, "Systems and containers", "task", "A:lead R:lead C:teams I:owner");
		Activity interfaces = step(phase, "Interfaces", "task", "A:lead R:lead,teams C:data");
		Activity threats = step(phase, "Threats and controls", "task", "A:security R:security C:lead,operations I:sponsor");
		Activity changes = step(phase, "Changes to the design", "task", "A:lead R:lead C:security");
		pass(phase, "Business architecture", containers, "Business architecture");
		pass(containers, "Design", interfaces, "Design");
		pass(containers, "Design", threats, "Design");
		pass(threats, "Accepted", phase, "Application architecture/Controls"); // The first output is the expected one
		pass(threats, "Not accepted", changes, "Findings");
		pass(changes, "Design", threats, "Design");
		pass(interfaces, "Interfaces", phase, "Application architecture/Interfaces");
		return phase;
	}

	private Flow technology() {
		Flow phase = phase("D. Technology architecture", "A:lead R:operations,lead C:security I:teams",
				"What it all runs on, and what running it costs.");
		Activity options = step(phase, "Hosting options compared", "task", "A:lead R:operations C:security,lead I:sponsor");
		Activity policies = step(phase, "Check against the policies", "task", "A:lead R:assistant C:security");
		Activity environments = step(phase, "Environments and pipelines", "task", "A:operations R:operations C:lead I:teams");
		pass(phase, "Application architecture", options, "Application architecture");
		call(options, policies, "Findings");
		pass(options, "Hosting", environments, "Hosting");
		pass(environments, "Environments", phase, "Technology architecture");
		return phase;
	}

	private Flow solutions() {
		Flow phase = phase("E. Opportunities and solutions", "A:lead R:lead C:owner,teams,operations I:sponsor",
				"The gaps between what is there and what was designed, cut into work packages, and grouped into transition architectures that each are of use to somebody.");
		Activity gaps = step(phase, "Gap analysis", "task", "A:lead R:lead,data C:teams");
		Activity packages = step(phase, "Work packages and estimates", "task", "A:lead R:lead,teams,operations C:owner");
		Activity transitions = step(phase, "Transition architectures", "deliverable", "A:owner R:lead C:sponsor I:teams,operations");
		Activity handover = step(phase, "Handover to the delivery teams", "task", "A:lead R:lead C:teams,operations I:owner,sponsor");
		pass(phase, "Architecture", gaps, "Architecture");
		pass(gaps, "Gaps", packages, "Gaps");
		pass(packages, "Work packages", transitions, "Work packages");
		pass(packages, "Work packages", handover, "Work packages");
		pass(transitions, "Releases", handover, "Releases");
		pass(handover, "Work packages", phase, "Work packages");
		for (Activity activity: List.of(packages, handover)) {
			type(activity.getOutputs(), "Work packages", CorePackage.Literals.WORK);
		}
		for (Activity activity: List.of(transitions, handover)) {
			type(activity.getInputs(), "Work packages", CorePackage.Literals.WORK);
		}
		return phase;
	}

}
