package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.nasdanika.sdk.runtime.models.core.book.OccupancyTests.occupancy;
import static org.nasdanika.sdk.runtime.models.core.book.OccupancyTests.period;
import static org.nasdanika.sdk.runtime.models.core.book.OccupancyTests.time;

import org.example.policy.Policy;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.ActorDomain;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.role.Section;

class RoleTests {

	// tag::assigned[]
	static Role role(String name, String actorId, String actorName) {
		Actor actor = RoleFactory.eINSTANCE.createActor();
		actor.setId(actorId);
		actor.setName(actorName);
		RoleAssignment assignment = RoleFactory.eINSTANCE.createRoleAssignment();
		assignment.setActors(actor); // <1>
		Role role = RoleFactory.eINSTANCE.createRole();
		role.setName(name);
		role.getAssignments().add(assignment);
		return role;
	}
	// end::assigned[]

	@Test
	void aPolicyAndAPartOfItHaveSomebody() {
		// tag::roles[]
		Policy policy = Retention.policy();
		Role owner = role("Owner", "nadia", "Nadia");
		policy.getRoles().add(owner); // <1>
		owner.getAssignments().get(0).setComment("Took over from Tom, who moved to audit");
		owner.getAssignments().get(0).getOccupancies().add( // <2>
				occupancy(period(time(), "2027-01-01", null)));

		Section exceptions = RoleFactory.eINSTANCE.createSection(); // <3>
		exceptions.setTitle("Exceptions");
		exceptions.getRoles().add(role("Author", "tom", "Tom"));
		policy.getDocSections().add(exceptions);
		// end::roles[]
		assertThat(policy.getRoles()).containsExactly(owner);
		assertThat(policy.getDocSections()).containsExactly(exceptions);
	}

	@Test
	void anActorIsInOnePlace() {
		// What the editor's note of the chapter says: an assignment takes the actor out of its domain
		ActorDomain records = RoleFactory.eINSTANCE.createActorDomain();
		Actor nadia = RoleFactory.eINSTANCE.createActor();
		records.getActors().add(nadia);
		RoleAssignment assignment = RoleFactory.eINSTANCE.createRoleAssignment();
		assignment.setActors(nadia);
		assertThat(records.getActors()).isEmpty();
	}

}
