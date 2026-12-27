package org.nasdanika.sdk.runtime.models.core.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.base.BaseFactory;
import org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity;
import org.nasdanika.sdk.runtime.models.core.flow.Activity;
import org.nasdanika.sdk.runtime.models.core.flow.ActivityCatalog;
import org.nasdanika.sdk.runtime.models.core.flow.ActivityReference;
import org.nasdanika.sdk.runtime.models.core.flow.Call;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.flow.FlowFactory;
import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;
import org.nasdanika.sdk.runtime.models.core.flow.Port;
import org.nasdanika.sdk.runtime.models.core.flow.Transition;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.util.FlowSupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;
import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint;

/**
 * Flows: what leads to what, what is wrong with a flow, and work made from one.
 */
public class FlowTests {

	private static final FlowFactory FACTORY = FlowFactory.eINSTANCE;

	private final Flow flow = named(FACTORY.createFlow(), "Change");

	private static <T extends AbstractActivity> T named(T activity, String name) {
		activity.setId(KeySupport.slug(name));
		activity.setName(name);
		return activity;
	}

	private static <T extends AbstractActivity> T add(ActivityCatalog catalog, T activity, String name) {
		catalog.getActivities().add(named(activity, name));
		return activity;
	}

	private Activity step(String name) {
		return add(flow, FACTORY.createActivity(), name);
	}

	private static Port port(List<Port> ports, String name) {
		Port port = FACTORY.createPort();
		port.setId(name);
		port.setName(name);
		ports.add(port);
		return port;
	}

	private static <T extends Transition> T lead(T transition, AbstractActivity source, Port sourcePort, AbstractActivity target, Port targetPort) {
		transition.setTarget(target);
		transition.setSourcePort(sourcePort);
		transition.setTargetPort(targetPort);
		source.getRelationships().add(transition);
		return transition;
	}

	private static Transition go(AbstractActivity source, AbstractActivity target) {
		return go(source, null, target, null);
	}

	private static Transition go(AbstractActivity source, Port sourcePort, AbstractActivity target, Port targetPort) {
		return lead(FACTORY.createTransition(), source, sourcePort, target, targetPort);
	}

	private static Call call(AbstractActivity source, AbstractActivity target, Port targetPort, Port replyPort) {
		Call call = lead(FACTORY.createCall(), source, null, target, targetPort);
		call.setReplyPort(replyPort);
		return call;
	}

	/** Work as an outline: a line for each work item, with what it waits for. */
	private static String outline(Work work) {
		StringBuilder ret = new StringBuilder();
		outline(work, "", ret);
		return ret.toString();
	}

	private static void outline(Work work, String indent, StringBuilder ret) {
		List<String> after = work.getDependencies().stream().map(dependency -> dependency.getPredecessor().getName()).toList();
		ret.append(indent).append(work.getName()).append(after.isEmpty() ? "" : " after " + String.join(", ", after)).append('\n');
		for (AbstractWork part: work.getWork()) {
			outline((Work) part, indent + "  ", ret);
		}
	}

	@Test
	void noFeatureOfAClassHidesAnother() {
		assertThat(FlowPackage.eINSTANCE.getEClassifiers()).filteredOn(EClass.class::isInstance).allSatisfy(type ->
				assertThat(((EClass) type).getEAllStructuralFeatures()).extracting(EStructuralFeature::getName).doesNotHaveDuplicates());
		assertThat(CorePackage.Literals.WORK.getEAllStructuralFeatures()).extracting(EStructuralFeature::getName).doesNotHaveDuplicates();
	}

	/** Draft, review and release, where a review may reject, and asks for an opinion. */
	private void change() {
		Activity draft = step("Draft");
		Activity review = step("Review");
		Activity correct = step("Correct");
		Activity explain = step("Explain");
		Activity release = step("Release");
		Activity assess = step("Assess");
		Port text = port(draft.getOutputs(), "text");
		Port toReview = port(review.getInputs(), "text");
		Port opinion = port(review.getInputs(), "opinion");
		Port approved = port(review.getOutputs(), "approved");
		Port rejected = port(review.getOutputs(), "rejected");
		Port comments = port(correct.getInputs(), "comments");
		Port corrected = port(correct.getOutputs(), "text");
		go(draft, text, review, toReview);
		call(review, assess, null, opinion);
		go(review, approved, release, null);
		go(review, rejected, correct, comments);
		go(correct, corrected, review, toReview);
		go(correct, explain);
	}

	@Test
	void whatIsExpectedBecomesWork() {
		change();
		assertThat(FlowSupport.check(flow)).isEmpty();
		// What only follows a rejection is not planned, and neither is what follows that
		assertThat(outline(FlowSupport.instantiate(flow))).isEqualTo("""
				Change
				  Draft
				  Review after Draft
				    Assess
				  Release after Review
				""");
	}

	@Test
	void whatIsExpected() {
		Activity review = step("Review");
		Activity next = step("Next");
		Port first = port(review.getOutputs(), "approved");
		Port second = port(review.getOutputs(), "rejected");
		Port failed = port(review.getErrors(), "failed");
		Port part = port(first.getParts(), "minutes");
		assertThat(go(review, next).isExpected()).isTrue();
		assertThat(go(review, first, next, null).isExpected()).isTrue();
		assertThat(go(review, part, next, null).isExpected()).isTrue();
		assertThat(go(review, second, next, null).isExpected()).isFalse();
		assertThat(go(review, failed, next, null).isExpected()).isFalse();
		Transition conditional = go(review, first, next, null);
		conditional.setCondition(BaseFactory.eINSTANCE.createSpelEvaluator());
		assertThat(conditional.isExpected()).isFalse();
		// A request is not an outcome
		assertThat(lead(FACTORY.createCall(), review, second, next, null).isExpected()).isTrue();
		assertThat(review.getTransitions()).hasSize(7);
	}

	@Test
	void anInputThatNothingLeadsToIsAProblem() {
		Activity plan = step("Plan");
		Activity build = step("Build");
		port(build.getInputs(), "budget");
		port(build.getInputs(), "advice").setLowerBound(0);
		go(plan, build);
		assertThat(FlowSupport.check(flow)).containsExactly("Build needs 'budget', and nothing in Change leads to it");

		// It can come from outside, as an input of the flow
		Port budget = port(flow.getInputs(), "budget");
		go(flow, budget, build, build.getInputs().getFirst());
		assertThat(FlowSupport.check(flow)).isEmpty();
	}

	/** An activity that is used twice needs its inputs twice. */
	@Test
	void eachUseOfAnActivityHasInputsOfItsOwn() {
		ActivityCatalog catalog = FACTORY.createActivityCatalog();
		Activity review = add(catalog, FACTORY.createActivity(), "Review");
		Port text = port(review.getInputs(), "text");
		Activity draft = step("Draft");
		ActivityReference design = add(flow, FACTORY.createActivityReference(), "Review of the design");
		ActivityReference code = add(flow, FACTORY.createActivityReference(), "Review of the code");
		design.setTarget(review);
		code.setTarget(review);
		go(draft, null, design, text);
		go(design, code);
		assertThat(FlowSupport.check(flow)).containsExactly("Review of the code needs 'text', and nothing in Change leads to it");

		Work work = FlowSupport.instantiate(flow);
		assertThat(outline(work)).isEqualTo("""
				Change
				  Draft
				  Review of the design after Draft
				  Review of the code after Review of the design
				""");
		// Work knows which use it is an instance of
		assertThat(((Work) work.getWork().get(2)).getDefinition()).isSameAs(code);

		code.setTarget(null);
		assertThat(FlowSupport.check(flow)).containsExactly("Review of the code in Change refers to nothing");
	}

	@Test
	void partsOfAPortArriveOneByOne() {
		Activity data = step("Data");
		Activity interfaces = step("Interfaces");
		Activity plan = step("Plan");
		Port architecture = port(plan.getInputs(), "architecture");
		Port entities = port(architecture.getParts(), "entities");
		Port contracts = port(architecture.getParts(), "contracts");
		go(data, null, plan, entities);
		Transition late = go(interfaces, plan);
		assertThat(FlowSupport.check(flow)).containsExactly("Plan needs 'architecture', and nothing in Change leads to it");
		late.setTargetPort(contracts);
		assertThat(FlowSupport.check(flow)).isEmpty();
	}

	@Test
	void anOutputOfAFlowIsMadeInIt() {
		Activity build = step("Build");
		Port product = port(flow.getOutputs(), "product");
		assertThat(FlowSupport.check(flow)).containsExactly("Nothing in Change makes its output 'product'");
		go(build, null, flow, product);
		assertThat(FlowSupport.check(flow)).isEmpty();
	}

	@Test
	void transitionsStayInTheirFlowAndAtTheirPorts() {
		Activity draft = step("Draft");
		Activity review = step("Review");
		Port input = port(review.getInputs(), "text");
		Port output = port(review.getOutputs(), "approved");
		Flow other = named(FACTORY.createFlow(), "Other");
		Activity elsewhere = add(other, FACTORY.createActivity(), "Elsewhere");

		Transition transition = go(draft, null, review, input);
		assertThat(FlowSupport.check(flow)).isEmpty();
		transition.setSourcePort(output);
		assertThat(FlowSupport.check(flow)).containsExactly("A transition from Draft to Review leaves by 'approved', which is not an output or an error of Draft");
		transition.setSourcePort(null);
		transition.setTargetPort(output);
		assertThat(FlowSupport.check(flow)).contains("A transition from Draft to Review arrives at 'approved', which is not an input of Review");
		transition.setTargetPort(input);
		go(review, elsewhere);
		assertThat(FlowSupport.check(flow)).containsExactly("A transition from Review to Elsewhere leads out of Change");
		review.getRelationships().clear();
		go(review, null);
		assertThat(FlowSupport.check(flow)).containsExactly("A transition from Review in Change leads to no activity");

		// A call can lead anywhere, and what is called is a part of the work
		review.getRelationships().clear();
		call(review, elsewhere, null, null);
		assertThat(FlowSupport.check(flow)).isEmpty();
		assertThat(outline(FlowSupport.instantiate(flow))).endsWith("  Review after Draft\n    Elsewhere\n");
	}

	@Test
	void typesOfPortsHaveToFit() {
		Activity write = step("Write");
		Activity read = step("Read");
		Port written = port(write.getOutputs(), "written");
		Port needed = port(read.getInputs(), "needed");
		go(write, written, read, needed);
		written.setType(CorePackage.Literals.DOCUMENT);
		assertThat(FlowSupport.check(flow)).isEmpty(); // Nobody has said what is needed
		needed.setType(CorePackage.Literals.DOCUMENT.getESuperTypes().getFirst());
		assertThat(FlowSupport.check(flow)).isEmpty();
		needed.setType(EcorePackage.Literals.EOBJECT);
		assertThat(FlowSupport.check(flow)).isEmpty();
		needed.setType(CorePackage.Literals.WORK);
		assertThat(FlowSupport.check(flow)).containsExactly("A transition from Write to Read: 'written' is Document, and 'needed' is Work");
		needed.setType(EcorePackage.Literals.ESTRING);
		assertThat(FlowSupport.check(flow)).hasSize(1);

		// A reply is what the called activity is expected to end with
		write.getRelationships().clear();
		call(read, write, null, needed);
		assertThat(FlowSupport.check(flow)).containsExactly("The reply to Read from Write: 'written' is Document, and 'needed' is EString");
	}

	/** A loop has to be entered, and is planned once. */
	@Test
	void aLoopIsEnteredFromTheFlow() {
		Activity plan = step("Plan");
		Activity act = step("Act");
		go(plan, act);
		go(act, plan);
		assertThat(FlowSupport.check(flow)).containsExactly("Nothing starts Plan in Change", "Nothing starts Act in Change");
		go(flow, plan);
		assertThat(FlowSupport.check(flow)).isEmpty();
		assertThat(outline(FlowSupport.instantiate(flow))).isEqualTo("""
				Change
				  Plan
				  Act after Plan
				""");
	}

	@Test
	void anActivityThatCallsItselfIsNotPlannedInItself() {
		Activity count = step("Count");
		call(count, count, null, null);
		go(flow, count);
		assertThat(outline(FlowSupport.instantiate(flow))).isEqualTo("Change\n  Count\n");
		call(count, flow, null, null);
		assertThat(outline(FlowSupport.instantiate(flow))).isEqualTo("Change\n  Count\n");
	}

	/** A flow in a flow leads into itself and on from itself, and the flow around it sees the second only. */
	@Test
	void aFlowInAFlowHasAnInsideAndAnOutside() {
		Flow design = add(flow, FACTORY.createFlow(), "Design");
		Activity sketch = add(design, FACTORY.createActivity(), "Sketch");
		Activity detail = add(design, FACTORY.createActivity(), "Detail");
		Activity build = step("Build");
		Port goals = port(flow.getInputs(), "goals");
		Port designGoals = port(design.getInputs(), "goals");
		Port drawing = port(design.getOutputs(), "drawing");
		Transition around = go(flow, goals, design, designGoals);
		Transition into = go(design, designGoals, sketch, port(sketch.getInputs(), "goals"));
		Transition between = go(sketch, detail);
		Transition out = go(detail, port(detail.getOutputs(), "drawing"), design, drawing);
		Transition on = go(design, drawing, build, port(build.getInputs(), "drawing"));

		assertThat(FlowSupport.check(flow)).isEmpty();
		assertThat(FlowSupport.inside(flow)).containsExactly(around, on);
		assertThat(FlowSupport.inside(design)).containsExactly(into, between, out);
		assertThat(FlowSupport.outgoing(design)).containsExactly(on);
		assertThat(outline(FlowSupport.instantiate(flow))).isEqualTo("""
				Change
				  Design
				    Sketch
				    Detail after Sketch
				  Build after Design
				""");
	}

	@Test
	void problemsOfFlowsInFlowsAreFound() {
		Flow inner = add(flow, FACTORY.createFlow(), "Inner");
		port(add(inner, FACTORY.createActivity(), "Deep").getInputs(), "key");
		assertThat(FlowSupport.check(flow)).containsExactly("Deep needs 'key', and nothing in Inner leads to it");
	}

	@Test
	void somebodyIsFoundForAPosition() {
		Actor developer = RoleFactory.eINSTANCE.createActor();
		developer.setId("java-developer");
		developer.setName("Java developer");
		flow.getActors().add(developer);
		Kind coding = KindFactory.eINSTANCE.createKind();
		coding.setId("coding");
		Activity build = step("Build");
		build.getKinds().add(coding); // Defined in place
		role(build, "Responsible", reference(developer));
		Actor reviewer = RoleFactory.eINSTANCE.createActor(); // Defined in place too
		reviewer.setId("reviewer");
		role(build, "Consulted", reviewer);
		Actor jim = RoleFactory.eINSTANCE.createActor();
		jim.setId("jim");
		Actor ann = RoleFactory.eINSTANCE.createActor();
		ann.setId("ann");

		Work work = FlowSupport.instantiate(flow);
		Work part = (Work) work.getWork().getFirst();
		assertThat(part.getKinds()).singleElement().isInstanceOfSatisfying(KindReference.class, kind -> assertThat(kind.getTarget()).isSameAs(coding));
		assertThat(WorkSupport.actors(part, "Responsible", null)).containsExactly(developer);
		assertThat(WorkSupport.actors(part, "Consulted", null)).containsExactly(reviewer);
		assertThat(build.getKinds()).containsExactly(coding);
		assertThat(build.getRoles().get(1).getAssignments().getFirst().getActors()).containsExactly(reviewer);

		WorkSupport.staff(work, developer, jim, ann);
		assertThat(WorkSupport.actors(part, "Responsible", null)).containsExactly(jim, ann);
		assertThat(WorkSupport.actors(build, "Responsible", null)).containsExactly(developer); // The flow is as it was
		// One actor for two positions is in the role once
		WorkSupport.staff(work, jim, ann);
		assertThat(WorkSupport.actors(part, "Responsible", null)).containsExactly(ann);
		assertThat(part.getRoles().getFirst().getAssignments().getFirst().getActors()).hasSize(1);
	}

	private static ActorReference reference(Actor actor) {
		ActorReference reference = RoleFactory.eINSTANCE.createActorReference();
		reference.setId(actor.getId());
		reference.setTarget(actor);
		return reference;
	}

	private static void role(Activity activity, String name, AbstractActor actor) {
		RoleAssignment assignment = RoleFactory.eINSTANCE.createRoleAssignment();
		assignment.getActors().add(actor);
		Role role = RoleFactory.eINSTANCE.createRole();
		role.setName(name);
		role.getAssignments().add(assignment);
		activity.getRoles().add(role);
	}

	@Test
	void workKnowsWhatItIsGivenAndWaitsForTheRest() {
		change();
		Work work = FlowSupport.instantiate(flow);
		Work draft = (Work) work.getWork().getFirst();
		Work review = (Work) work.getWork().get(1);
		Activity definition = FlowSupport.resolve(review.getDefinition());
		assertThat(FlowSupport.missing(review)).extracting(Port::getName).containsExactly("text", "opinion");

		var document = CoreFactory.eINSTANCE.createDocument();
		WorkSupport.addOutput(draft, document, FlowSupport.resolve(draft.getDefinition()).getOutputs().getFirst());
		WorkSupport.addInput(review, document, definition.getInputs().getFirst());
		assertThat(draft.getOutputs()).singleElement().satisfies(output -> assertThat(output.getTarget()).isSameAs(document));
		assertThat(draft.getInputs()).isEmpty();
		assertThat(FlowSupport.missing(review)).extracting(Port::getName).containsExactly("opinion");
		assertThat(review.getDependencies()).hasSize(1); // A payload is not a dependency
		assertThat(review.getDependencies().getFirst().getConstraint()).isEqualTo(TemporalConstraint.FINISH_TO_START);

		// Work that is done once has inputs too
		Work once = CoreFactory.eINSTANCE.createWork();
		WorkSupport.addInput(once, document, null);
		assertThat(once.getInputs()).hasSize(1);
		assertThat(FlowSupport.missing(once)).isEmpty();
	}

	@Test
	void workInAFileRefersToTheFlowInAnother(@TempDir Path directory) throws IOException {
		change();
		Port text = flow.getActivities().getFirst() instanceof Activity draft ? draft.getOutputs().getFirst() : null;
		text.setType(CorePackage.Literals.DOCUMENT);
		Work work = FlowSupport.instantiate(flow);
		WorkSupport.addOutput((Work) work.getWork().getFirst(), flow, text);
		Resource flows = resourceSet().createResource(uri(directory, "change-flow.xmi"));
		flows.getContents().add(flow);
		Resource works = flows.getResourceSet().createResource(uri(directory, "change.xmi"));
		works.getContents().add(work);
		assertThat(KeySupport.check(flows.getResourceSet())).isEmpty();
		flows.save(null);
		works.save(null);
		assertThat(Files.readString(directory.resolve("change.xmi"))).contains("change-flow.xmi#//@activities[id='review']");
		assertThat(Files.readString(directory.resolve("change-flow.xmi"))).contains("@activities[id='review']/@inputs[id='text']");

		Work loaded = (Work) resourceSet().getResource(works.getURI(), true).getContents().getFirst();
		assertThat(outline(loaded)).isEqualTo(outline(work));
		assertThat(loaded.getDefinition()).isInstanceOfSatisfying(Flow.class, definition -> {
			assertThat(FlowSupport.check(definition)).isEmpty();
			assertThat(FlowSupport.resolve(definition.getActivities().getFirst()).getOutputs().getFirst().getType()).isSameAs(CorePackage.Literals.DOCUMENT);
			assertThat(outline(FlowSupport.instantiate(definition))).isEqualTo(outline(work));
		});
	}

	/** One id in a list of work, whichever way it is made. */
	@Test
	void callingTheSameActivityTwiceMakesTwoParts() {
		Activity review = step("Review");
		Activity ask = step("Ask");
		call(review, ask, null, null);
		call(review, ask, null, null);
		Work work = FlowSupport.instantiate(flow);
		assertThat(work.getWork()).singleElement().satisfies(part ->
			assertThat(((Work) part).getWork()).extracting(AbstractWork::getId).containsExactly("ask", "ask-2"));
		assertThat(KeySupport.check(work)).isEmpty();
	}

	private static ResourceSet resourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		resourceSet.getPackageRegistry().put(CorePackage.eNS_URI, CorePackage.eINSTANCE);
		return resourceSet;
	}

	private static URI uri(Path directory, String name) {
		return URI.createFileURI(directory.resolve(name).toString());
	}

}
