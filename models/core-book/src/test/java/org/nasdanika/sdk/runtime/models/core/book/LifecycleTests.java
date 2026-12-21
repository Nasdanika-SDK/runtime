package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Instant;
import java.util.Date;
import java.util.List;

import org.example.policy.Policy;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.iam.Subject;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecycleFactory;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Transition;

class LifecycleTests {

	final Lifecycle editorial = LifecycleFactory.eINSTANCE.createLifecycle();
	final Stage draft = LifecycleFactory.eINSTANCE.createStage();
	final Stage review = LifecycleFactory.eINSTANCE.createStage();
	final Stage inForce = LifecycleFactory.eINSTANCE.createStage();
	final Transition approve;

	static Transition transition(Stage to, Stage... from) {
		Transition transition = LifecycleFactory.eINSTANCE.createTransition();
		transition.getFrom().addAll(List.of(from));
		transition.setTo(to);
		return transition;
	}

	LifecycleTests() {
		// tag::definition[]
		editorial.getStages().addAll(List.of(draft, review, inForce));
		editorial.getInitial().add(draft); // <1>

		approve = transition(inForce, review); // <2>
		approve.setGuard("sojourn.signatures.size() > 0"); // <3>
		editorial.getTransitions().addAll(List.of(
				transition(review, draft),
				transition(draft, review),
				approve));
		// end::definition[]
	}

	// tag::enter[]
	/** Ends the stay in the stage that the element is in, and starts one in another stage. */
	static Sojourn enter(Staged element, Stage stage, Subject by, String at) {
		Date date = Date.from(Instant.parse(at));
		element.getSojourns().stream()
				.filter(sojourn -> sojourn.getEnd() == null)
				.forEach(sojourn -> sojourn.setEnd(date)); // <1>
		Sojourn sojourn = LifecycleFactory.eINSTANCE.createSojourn();
		sojourn.setStage(stage);
		sojourn.setStart(date);
		sojourn.setBy(by);
		element.getSojourns().add(sojourn);
		return sojourn;
	}
	// end::enter[]

	// tag::current[]
	static List<Stage> current(Staged element) {
		return element.getSojourns().stream()
				.filter(sojourn -> sojourn.getEnd() == null)
				.map(Sojourn::getStage)
				.toList();
	}

	static List<Transition> available(Staged element) {
		List<Stage> current = current(element);
		return element.getLifecycles().stream()
				.flatMap(lifecycle -> lifecycle.getTransitions().stream())
				.filter(transition -> transition.getFrom().isEmpty() // <1>
						|| transition.getFrom().stream().anyMatch(current::contains))
				.toList();
	}
	// end::current[]

	@Test
	void aPolicyIsWrittenReviewedAndPutInForce() {
		Subject tom = IamTests.principal("tom");
		Subject nadia = IamTests.principal("nadia");
		// tag::history[]
		Policy policy = Retention.policy();
		policy.getLifecycles().add(editorial);
		enter(policy, draft, tom, "2026-11-03T09:00:00Z");
		enter(policy, review, tom, "2026-12-01T09:00:00Z")
				.setComment("Ready. The archive agrees with **P7Y** for invoices.");
		// end::history[]
		assertThat(current(policy)).containsExactly(review);
		assertThat(available(policy)).hasSize(2).contains(approve);

		enter(policy, inForce, nadia, "2026-12-18T15:00:00Z");
		assertThat(current(policy)).containsExactly(inForce);
		assertThat(available(policy)).isEmpty();
		assertThat(policy.getSojourns()).hasSize(3).extracting(Sojourn::getBy).containsExactly(tom, tom, nadia);
	}

	@Test
	void theCurrentStageIsNotComputedYet() {
		// What the editor's note of the chapter says. Fails when the model computes the current stages
		Policy policy = Retention.policy();
		assertThat(policy.getCurrent()).isNull();
		assertThatThrownBy(() -> policy.eIsSet(LifecyclePackage.Literals.STAGED__CURRENT)).isInstanceOf(NullPointerException.class);
	}

}
