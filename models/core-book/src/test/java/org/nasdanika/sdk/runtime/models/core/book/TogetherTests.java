package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.nasdanika.sdk.runtime.models.core.book.OccupancyTests.at;
import static org.nasdanika.sdk.runtime.models.core.book.OccupancyTests.occupancy;
import static org.nasdanika.sdk.runtime.models.core.book.RoleTests.actor;
import static org.nasdanika.sdk.runtime.models.core.book.RoleTests.role;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.example.policy.Policy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Document;
import org.nasdanika.sdk.runtime.models.core.ModelElement;
import org.nasdanika.sdk.runtime.models.core.Section;
import org.nasdanika.sdk.runtime.models.core.Stakeholder;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.occupancy.Position;
import org.nasdanika.sdk.runtime.models.core.related.RelatedFactory;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

/**
 * Documents, sections and stakeholders of the core model, which have owners and a place.
 */
class TogetherTests {

	final Actor nadia = actor("nadia", "Nadia");
	final Actor tom = actor("tom", "Tom");
	final Dimension jurisdiction = OccupancyFactory.eINSTANCE.createDimension();
	final Position canada = OccupancyFactory.eINSTANCE.createPosition();

	TogetherTests() {
		jurisdiction.setName("Jurisdiction");
		canada.setName("Canada");
		jurisdiction.getPositions().add(canada);
	}

	Document handbook(Policy policy) {
		// tag::section[]
		Document handbook = EnterpriseTests.document(policy);
		handbook.getRoles().add(role("Owner", nadia));

		Section inCanada = CoreFactory.eINSTANCE.createSection();
		inCanada.setTitle("In Canada");
		inCanada.getRoles().add(role("Owner", tom)); // <1>
		inCanada.getOccupancies().add(occupancy(at(jurisdiction, canada))); // <2>
		handbook.getRepresentations().add(inCanada);
		// end::section[]
		return handbook;
	}

	// tag::answerable[]
	/** The roles of an element, or of the nearest one around it that has any. */
	static List<Role> answerable(EObject element) {
		for (EObject next = element; next != null; next = next.eContainer()) {
			if (next instanceof Undergoer undergoer && !undergoer.getRoles().isEmpty()) {
				return undergoer.getRoles();
			}
		}
		return List.of(); // <1>
	}
	// end::answerable[]

	@Test
	void aSectionHasAnOwnerOfItsOwnOrThatOfTheDocument(@TempDir Path directory) throws IOException {
		Resource resource = Retention.resourceSet().createResource(Retention.uri(directory, "handbook.xmi"));
		Policy policy = Retention.policy();
		resource.getContents().addAll(List.of(handbook(policy), policy, nadia, tom, jurisdiction));
		resource.save(null);

		Resource loaded = Retention.resourceSet().getResource(resource.getURI(), true);
		Document handbook = (Document) loaded.getContents().getFirst();
		Section schedule = (Section) handbook.getRepresentations().get(0);
		Section inCanada = (Section) handbook.getRepresentations().get(1);
		assertThat(answerable(schedule)).isEqualTo(handbook.getRoles());
		assertThat(answerable(schedule.getElements().getFirst())).isEqualTo(handbook.getRoles());
		assertThat(answerable(inCanada)).isEqualTo(inCanada.getRoles()).isNotEqualTo(handbook.getRoles());
		assertThat(answerable(loaded.getContents().get(2))).isEmpty();
		assertThat(inCanada.getOccupancies().getFirst().getExtents().getFirst().getStart().getPosition().getName()).isEqualTo("Canada");
	}

	// tag::element[]
	static ModelElement element(ModelElement parent, String name, Kind kind) {
		ModelElement element = CoreFactory.eINSTANCE.createModelElement();
		element.setName(name);
		KindReference reference = KindFactory.eINSTANCE.createKindReference();
		reference.setTarget(kind); // <1>
		element.getKinds().add(reference);
		if (parent != null) {
			parent.getElements().add(element); // <2>
		}
		return element;
	}
	// end::element[]

	@Test
	void anArchitectureNeedsNoModelOfItsOwn() {
		Kind system = WorkTests.kind("Software system");
		Kind container = WorkTests.kind("Container");
		// tag::architecture[]
		ModelElement archive = element(null, "Archive", system); // <1>
		ModelElement application = element(archive, "Archive application", container);
		ModelElement store = element(archive, "Record store", container);
		Relationship writes = RelatedFactory.eINSTANCE.createRelationship();
		writes.setName("writes to");
		writes.setTarget(store);
		application.getRelationships().add(writes); // <2>
		store.getRoles().add(role("Owner", tom)); // <3>
		// end::architecture[]
		assertThat(archive.getElements()).containsExactly(application, store);
		assertThat(store.getParent()).isSameAs(archive);
	}

	@Test
	void somebodySpeaksForAStakeholder() {
		// tag::stakeholder[]
		Stakeholder regulator = CoreFactory.eINSTANCE.createStakeholder();
		regulator.setName("Privacy regulator");
		regulator.getRoles().add(role("Contact", nadia)); // <1>
		regulator.getOccupancies().add(occupancy(at(jurisdiction, canada)));
		// end::stakeholder[]
		assertThat(answerable(regulator)).extracting(Role::getName).containsExactly("Contact");
	}

}
