package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Date;
import java.util.List;

import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.example.policy.Policy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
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
	static List<Transition> available(Staged element) {
		List<Stage> current = element.getCurrent(); // <1>
		return element.getLifecycles().stream()
				.flatMap(lifecycle -> lifecycle.getTransitions().stream())
				.filter(transition -> transition.getFrom().isEmpty() // <2>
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
		assertThat(policy.getCurrent()).containsExactly(review);
		assertThat(available(policy)).hasSize(2).contains(approve);

		enter(policy, inForce, nadia, "2026-12-18T15:00:00Z");
		assertThat(policy.getCurrent()).containsExactly(inForce);
		assertThat(available(policy)).isEmpty();
		assertThat(policy.getSojourns()).hasSize(3).extracting(Sojourn::getBy).containsExactly(tom, tom, nadia);
	}

	@Test
	void anElementIsInAStageOfEachLifecycle() {
		Stage dueForReview = LifecycleFactory.eINSTANCE.createStage();
		Policy policy = Retention.policy();
		assertThat(policy.getCurrent()).isEmpty();
		assertThat(policy.eIsSet(LifecyclePackage.Literals.STAGED__CURRENT)).isFalse();

		policy.getSojourns().add(LifecycleFactory.eINSTANCE.createSojourn()); // Of no stage yet
		assertThat(policy.getCurrent()).isEmpty();

		Subject tom = IamTests.principal("tom");
		enter(policy, draft, tom, "2026-11-03T09:00:00Z");
		enter(policy, inForce, tom, "2026-12-18T15:00:00Z");
		Sojourn review = LifecycleFactory.eINSTANCE.createSojourn();
		review.setStage(dueForReview);
		policy.getSojourns().add(review);
		assertThat(policy.getCurrent()).containsExactly(inForce, dueForReview);
		assertThat(policy.eIsSet(LifecyclePackage.Literals.STAGED__CURRENT)).isTrue();
		assertThat(policy.eGet(LifecyclePackage.Literals.STAGED__CURRENT)).isEqualTo(policy.getCurrent());
	}

	@Test
	void theCurrentStagesAreReadOnlyAndNotSaved(@TempDir Path directory) throws IOException {
		Policy policy = Retention.policy();
		enter(policy, draft, null, "2026-11-03T09:00:00Z");
		assertThat(LifecyclePackage.Literals.STAGED__CURRENT.isChangeable()).isFalse();
		assertThatThrownBy(() -> policy.getCurrent().add(review)).isInstanceOf(UnsupportedOperationException.class);

		Resource resource = Retention.resourceSet().createResource(Retention.uri(directory, "retention.xmi"));
		resource.getContents().addAll(List.of(policy, editorial));
		resource.save(null);
		assertThat(Files.readString(directory.resolve("retention.xmi"))).contains("sojourns").doesNotContain("current");
		Policy loaded = (Policy) Retention.resourceSet().getResource(resource.getURI(), true).getContents().get(0);
		assertThat(loaded.getCurrent()).hasSize(1);
		assertThat(EcoreUtil.copy(policy).getCurrent()).containsExactly(draft);
	}

}
