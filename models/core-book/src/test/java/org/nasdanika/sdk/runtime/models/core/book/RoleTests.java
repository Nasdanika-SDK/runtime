package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.nasdanika.sdk.runtime.models.core.book.OccupancyTests.occupancy;
import static org.nasdanika.sdk.runtime.models.core.book.OccupancyTests.period;
import static org.nasdanika.sdk.runtime.models.core.book.OccupancyTests.time;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.example.policy.Policy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.TextDocument;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.ActorDomain;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

class RoleTests {

	final Actor nadia = actor("nadia", "Nadia");
	final Actor tom = actor("tom", "Tom");
	final ActorDomain records = RoleFactory.eINSTANCE.createActorDomain();

	RoleTests() {
		// tag::actors[]
		records.setId("records");
		records.setName("Records team");
		records.getActors().addAll(List.of(nadia, tom));
		// end::actors[]
	}

	static Actor actor(String id, String name) {
		Actor actor = RoleFactory.eINSTANCE.createActor();
		actor.setId(id);
		actor.setName(name);
		return actor;
	}

	// tag::assigned[]
	static Role role(String name, AbstractActor... actors) {
		RoleAssignment assignment = RoleFactory.eINSTANCE.createRoleAssignment();
		for (AbstractActor actor: actors) {
			assignment.getActors().add(reference(actor)); // <1>
		}
		Role role = RoleFactory.eINSTANCE.createRole();
		role.setName(name);
		role.getAssignments().add(assignment);
		return role;
	}

	static ActorReference reference(AbstractActor actor) {
		ActorReference reference = RoleFactory.eINSTANCE.createActorReference();
		reference.setTarget(actor);
		return reference;
	}
	// end::assigned[]

	// tag::responsible[]
	/** The elements that an actor or a team has a role with, now or at another time. */
	static List<Undergoer> responsible(AbstractActor actor) {
		return actor.getReferrers(RolePackage.Literals.ACTOR_REFERENCE__TARGET).stream() // <1>
				.map(EObject::eContainer)
				.filter(RoleAssignment.class::isInstance) // <2>
				.map(assignment -> (Undergoer) assignment.eContainer().eContainer()) // <3>
				.distinct()
				.toList();
	}
	// end::responsible[]

	Policy policy() {
		// tag::roles[]
		Policy policy = Retention.policy();
		Role owner = role("Owner", nadia);
		policy.getRoles().add(owner); // <1>
		owner.getAssignments().get(0).setComment("Took over from Tom, who moved to audit");
		owner.getAssignments().get(0).getOccupancies().add( // <2>
				occupancy(period(time(), "2027-01-01", null)));
		policy.getRoles().add(role("Reviewer", records)); // <3>

		TextDocument exceptions = CoreFactory.eINSTANCE.createTextDocument(); // <4>
		exceptions.setName("Exceptions");
		exceptions.getRoles().add(role("Author", tom, nadia));
		policy.getDocuments().add(exceptions);
		// end::roles[]
		return policy;
	}

	@Test
	void anActorHasSeveralRolesAndStaysInTheDomain() {
		Policy policy = policy();
		Undergoer exceptions = (Undergoer) policy.getDocuments().get(0);
		ResourceSet resourceSet = Retention.resourceSet();
		resourceSet.createResource(URI.createURI("people.xmi")).getContents().add(records);
		resourceSet.createResource(URI.createURI("retention.xmi")).getContents().add(policy);

		assertThat(records.getActors()).containsExactly(nadia, tom);
		assertThat(responsible(nadia)).containsExactlyInAnyOrder(policy, exceptions);
		assertThat(responsible(tom)).containsExactly(exceptions);
		assertThat(responsible(records)).containsExactly(policy);
	}

	@Test
	void anActorCanBeInSeveralDomains() {
		ActorDomain audit = RoleFactory.eINSTANCE.createActorDomain();
		audit.getActors().add(reference(tom));
		assertThat(records.getActors()).contains(tom);
		// A membership is not a responsibility
		Retention.resourceSet().createResource(URI.createURI("people.xmi"))
				.getContents().addAll(List.of(records, audit));
		assertThat(responsible(tom)).isEmpty();
	}

	@Test
	void peopleAreInAFileOfTheirOwn(@TempDir Path directory) throws IOException {
		Policy policy = Retention.policy();
		policy.getRoles().add(role("Owner", nadia));
		ResourceSet resourceSet = Retention.resourceSet();
		Resource people = resourceSet.createResource(Retention.uri(directory, "people.xmi"));
		people.getContents().add(records);
		Resource policies = resourceSet.createResource(Retention.uri(directory, "retention.xmi"));
		policies.getContents().add(policy);
		people.save(null);
		policies.save(null);

		Resource loaded = Retention.resourceSet().getResource(policies.getURI(), true);
		RoleAssignment ownership = ((Policy) loaded.getContents().get(0)).getRoles().get(0).getAssignments().get(0);
		assertThat(ownership.getActors()).singleElement().isInstanceOfSatisfying(ActorReference.class, reference -> {
			assertThat(reference.getTarget()).isInstanceOfSatisfying(Actor.class, actor -> assertThat(actor.getName()).isEqualTo("Nadia"));
		});
	}

}
