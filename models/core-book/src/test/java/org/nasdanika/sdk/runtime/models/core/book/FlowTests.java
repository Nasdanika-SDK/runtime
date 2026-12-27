package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.nasdanika.sdk.runtime.models.core.book.RoleTests.actor;
import static org.nasdanika.sdk.runtime.models.core.book.RoleTests.role;
import static org.nasdanika.sdk.runtime.models.core.book.WorkTests.kind;

import java.util.List;

import org.example.policy.Policy;
import org.example.policy.PolicyPackage;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.base.NamedElement;
import org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity;
import org.nasdanika.sdk.runtime.models.core.flow.Activity;
import org.nasdanika.sdk.runtime.models.core.flow.ActivityCatalog;
import org.nasdanika.sdk.runtime.models.core.flow.ActivityReference;
import org.nasdanika.sdk.runtime.models.core.flow.Call;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.flow.FlowFactory;
import org.nasdanika.sdk.runtime.models.core.flow.Port;
import org.nasdanika.sdk.runtime.models.core.flow.Transition;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.util.FlowSupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;
import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;

/**
 * The flow chapter: how a policy of the organization is changed, every time, and one time that it is.
 */
class FlowTests {

	final Flow change;
	final Activity draft;
	final Activity review;
	final Activity publish;

	FlowTests() {
		// tag::steps[]
		Flow change = named(FlowFactory.eINSTANCE.createFlow(), "Change of a policy");
		Activity draft = step(change, "Draft");
		Activity review = step(change, "Review");
		Activity publish = step(change, "Publish");
		go(draft, review); // <1>
		go(review, publish);
		// end::steps[]
		this.change = change;
		this.draft = draft;
		this.review = review;
		this.publish = publish;
	}

	// tag::step[]
	static Activity step(ActivityCatalog flow, String name) {
		Activity activity = named(FlowFactory.eINSTANCE.createActivity(), name);
		flow.getActivities().add(activity);
		return activity;
	}

	static <T extends NamedElement> T named(T activity, String name) {
		activity.setId(name.toLowerCase().replace(' ', '-'));
		activity.setName(name);
		return activity;
	}

	static Transition go(AbstractActivity source, AbstractActivity target) {
		Transition transition = FlowFactory.eINSTANCE.createTransition();
		transition.setTarget(target);
		source.getRelationships().add(transition); // <1>
		return transition;
	}
	// end::step[]

	// tag::port[]
	static Port port(List<Port> ports, String name) {
		Port port = FlowFactory.eINSTANCE.createPort();
		port.setId(name);
		port.setName(name);
		ports.add(port); // <1>
		return port;
	}
	// end::port[]

	static List<String> names(Work work) {
		return work.getWork().stream().map(AbstractWork::getName).toList();
	}

	static Work part(Work work, String name) {
		return (Work) work.getWork().stream().filter(part -> name.equals(part.getName())).findFirst().orElseThrow();
	}

	@Test
	void stepsInAnOrder() {
		assertThat(FlowSupport.check(change)).isEmpty();
		assertThat(names(FlowSupport.instantiate(change))).containsExactly("Draft", "Review", "Publish");
	}

	/** The outcomes of the review, and the way back. */
	Activity outcomes() {
		// tag::outcomes[]
		Port approved = port(review.getOutputs(), "approved"); // <1>
		Port rejected = port(review.getOutputs(), "rejected");
		Activity correct = step(change, "Correct");
		review.getTransitions().getFirst().setSourcePort(approved); // <2>
		go(review, correct).setSourcePort(rejected); // <3>
		go(correct, review); // <4>
		// end::outcomes[]
		return correct;
	}

	@Test
	void whatIsExpected() {
		Activity correct = outcomes();
		// tag::expected[]
		assertThat(review.getTransitions()).extracting(Transition::isExpected)
				.containsExactly(true, false);
		// end::expected[]
		assertThat(FlowSupport.check(change)).isEmpty();
		assertThat(review.getTransitions().getLast().getTarget()).isSameAs(correct);
	}

	@Test
	void whatGoesIn() {
		// tag::inputs[]
		Port text = port(draft.getOutputs(), "text");
		Port toReview = port(review.getInputs(), "text");
		text.setType(PolicyPackage.Literals.POLICY); // <1>
		toReview.setType(PolicyPackage.Literals.POLICY);
		draft.getTransitions().getFirst().setSourcePort(text);
		draft.getTransitions().getFirst().setTargetPort(toReview); // <2>
		Port risk = port(review.getInputs(), "risk");

		assertThat(FlowSupport.check(change)).containsExactly( // <3>
				"Review needs 'risk', and nothing in Change of a policy leads to it");
		// end::inputs[]

		// tag::call[]
		Activity assess = step(change, "Assess the risk");
		Call call = FlowFactory.eINSTANCE.createCall();
		call.setTarget(assess);
		call.setReplyPort(risk); // <1>
		review.getRelationships().add(call);

		assertThat(FlowSupport.check(change)).isEmpty();
		// end::call[]
		assertThat(names(part(FlowSupport.instantiate(change), "Review"))).containsExactly("Assess the risk");
	}

	@Test
	void whereAFlowStartsAndEnds() {
		Port need = port(draft.getInputs(), "need");
		// tag::ends[]
		Port request = port(change.getInputs(), "request");
		Port policy = port(change.getOutputs(), "policy in force");
		Transition start = go(change, draft); // <1>
		start.setSourcePort(request);
		start.setTargetPort(need);
		go(publish, change).setTargetPort(policy); // <2>
		// end::ends[]
		assertThat(FlowSupport.check(change)).isEmpty();
	}

	@Test
	void anActivityOfACatalog() {
		// tag::reference[]
		ActivityCatalog common = named(FlowFactory.eINSTANCE.createActivityCatalog(), "Common steps");
		Activity inform = step(common, "Inform everybody");

		ActivityReference informStaff = named(FlowFactory.eINSTANCE.createActivityReference(), "Inform the staff");
		informStaff.setTarget(inform); // <1>
		change.getActivities().add(informStaff);
		go(publish, informStaff);
		// end::reference[]
		assertThat(FlowSupport.check(change)).isEmpty();
		assertThat(names(FlowSupport.instantiate(change))).endsWith("Publish", "Inform the staff");
	}

	@Test
	void whoDoesIt() {
		outcomes();
		Actor nadia = actor("nadia", "Nadia");
		Actor tom = actor("tom", "Tom");
		// tag::positions[]
		Actor editor = actor("editor", "Policy editor"); // <1>
		Actor lawyer = actor("lawyer", "Lawyer");
		change.getActors().addAll(List.of(editor, lawyer));
		draft.getRoles().add(role("Responsible", editor));
		review.getRoles().add(role("Responsible", lawyer));
		publish.getRoles().add(role("Responsible", editor));

		Kind approval = kind("Approval");
		KindReference reference = KindFactory.eINSTANCE.createKindReference();
		reference.setTarget(approval);
		review.getKinds().add(reference); // <2>
		// end::positions[]

		// tag::instance[]
		Work retention = FlowSupport.instantiate(change); // <1>
		retention.setName("Seven years become ten");
		assertThat(names(retention)).containsExactly("Draft", "Review", "Publish"); // <2>
		Work itsReview = part(retention, "Review");
		assertThat(itsReview.getDependencies()).singleElement().satisfies(
				dependency -> assertThat(dependency.getPredecessor()).isSameAs(part(retention, "Draft"))); // <3>
		assertThat(itsReview.getDefinition()).isSameAs(review); // <4>

		WorkSupport.staff(retention, editor, nadia); // <5>
		WorkSupport.staff(retention, lawyer, tom);
		assertThat(WorkSupport.actors(itsReview, "Responsible", null)).containsExactly(tom);
		// end::instance[]
		assertThat(WorkSupport.actors(review, "Responsible", null)).containsExactly(lawyer);
	}

	@Test
	void whatWorkWasGiven() {
		Port text = port(review.getInputs(), "text");
		draft.getTransitions().getFirst().setTargetPort(text);
		Policy policy = Retention.policy();
		Work itsReview = part(FlowSupport.instantiate(change), "Review");
		// tag::payload[]
		assertThat(FlowSupport.missing(itsReview)).containsExactly(text); // <1>
		WorkSupport.addInput(itsReview, policy, text); // <2>
		assertThat(FlowSupport.missing(itsReview)).isEmpty();
		// end::payload[]
	}

}
