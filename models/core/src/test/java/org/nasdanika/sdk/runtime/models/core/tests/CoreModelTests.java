package org.nasdanika.sdk.runtime.models.core.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.AbstractModelElement;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.Document;
import org.nasdanika.sdk.runtime.models.core.DocumentCatalog;
import org.nasdanika.sdk.runtime.models.core.ModelElement;
import org.nasdanika.sdk.runtime.models.core.ModelElementReference;
import org.nasdanika.sdk.runtime.models.core.Section;
import org.nasdanika.sdk.runtime.models.core.Stakeholder;
import org.nasdanika.sdk.runtime.models.core.TextDocument;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.document.DocumentPackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;
import org.nasdanika.sdk.runtime.models.core.iam.IamFactory;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;
import org.nasdanika.sdk.runtime.models.core.related.RelatedFactory;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;

/**
 * The core model: what its classes add to those they specialize, and the rules in the header of
 * {@code core.xcore}.
 */
class CoreModelTests {

	/** The packages with a class that the core model specializes, or once had one of their own. */
	private static final List<EPackage> INNER = List.of(BasePackage.eINSTANCE, EnterprisePackage.eINSTANCE, DocumentPackage.eINSTANCE,
			RolePackage.eINSTANCE, IamPackage.eINSTANCE, RequirementPackage.eINSTANCE, WorkPackage.eINSTANCE);

	/** What lists of model elements need: a common supertype, and a reference. They specialize nothing. */
	private static final Set<EClass> SUPPORTING = Set.of(CorePackage.Literals.ABSTRACT_MODEL_ELEMENT, CorePackage.Literals.MODEL_ELEMENT_REFERENCE);

	private static List<EClass> specialized() {
		return classes(CorePackage.eINSTANCE).filter(type -> !SUPPORTING.contains(type)).toList();
	}

	private static Stream<EClass> classes(EPackage ePackage) {
		return ePackage.getEClassifiers().stream().filter(EClass.class::isInstance).map(EClass.class::cast);
	}

	private static ResourceSet resourceSet() {
		ResourceSet ret = new ResourceSetImpl();
		ret.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		ret.getPackageRegistry().put(CorePackage.eNS_URI, CorePackage.eINSTANCE);
		return ret;
	}

	private static Role owner() {
		Role owner = RoleFactory.eINSTANCE.createRole();
		owner.setName("Owner");
		return owner;
	}

	private static Occupancy occupancy() {
		return OccupancyFactory.eINSTANCE.createOccupancy();
	}

	@Test
	void aSectionHasAnOwnerAndAPlace(@TempDir Path directory) throws IOException {
		Section section = CoreFactory.eINSTANCE.createSection();
		section.setTitle("In Canada");
		section.getRoles().add(owner());
		section.getOccupancies().add(occupancy());
		Document document = CoreFactory.eINSTANCE.createDocument();
		document.getRoles().add(owner());
		document.getRepresentations().add(section); // The reference is of the enterprise model

		Resource resource = resourceSet().createResource(URI.createFileURI(directory.resolve("policy.xmi").toString()));
		resource.getContents().add(document);
		resource.save(null);

		Resource loaded = resourceSet().getResource(resource.getURI(), true);
		assertThat(loaded.getContents()).singleElement().isInstanceOfSatisfying(Document.class, loadedDocument -> {
			assertThat(loadedDocument.getRoles()).extracting(Role::getName).containsExactly("Owner");
			assertThat(loadedDocument.getRepresentations()).singleElement().isInstanceOfSatisfying(Section.class, loadedSection -> {
				assertThat(loadedSection.getTitle()).isEqualTo("In Canada");
				assertThat(loadedSection.getRoles()).extracting(Role::getName).containsExactly("Owner");
				assertThat(loadedSection.getOccupancies()).hasSize(1);
			});
		});
	}

	/** Whoever creates a text decides what it can have, so the setter creates the one that can have the most. */
	@Test
	void aTextThatIsSetAsAStringCanHaveAnAuthorAndReaders() {
		DocumentCatalog guides = CoreFactory.eINSTANCE.createDocumentCatalog();
		guides.setDocumentation("Start here.");
		guides.getRoles().add(owner());
		guides.getAccessControl().add(IamFactory.eINSTANCE.createAccessControlEntry());

		assertThat(guides.getDocumentation()).isInstanceOfSatisfying(TextDocument.class, text -> {
			text.getRoles().add(owner());
			text.getOccupancies().add(occupancy());
			text.getAccessControl().add(IamFactory.eINSTANCE.createAccessControlEntry());
			assertThat(text.getText()).isEqualTo("Start here.");
		});
	}

	@Test
	void whatEachClassAdds() {
		assertThat(Stream.of(CorePackage.Literals.TEXT_DOCUMENT, CorePackage.Literals.DOCUMENT_CATALOG)).allSatisfy(type ->
			assertThat(type.getInstanceClass()).isAssignableTo(Undergoer.class).isAssignableTo(Situated.class).isAssignableTo(AccessControlled.class));
		assertThat(List.of(Document.class, Section.class, Stakeholder.class)).allSatisfy(type ->
			assertThat(type).isAssignableTo(Undergoer.class).isAssignableTo(Situated.class));
		assertThat(specialized()).allSatisfy(type ->
			assertThat(type.getInstanceClass()).isAssignableTo(Staged.class).isAssignableTo(AccessControlled.class));
	}

	@Test
	void aClassIsInTheCoreModelOnlyIfItAddsSomething() {
		assertThat(specialized()).isNotEmpty().allSatisfy(type -> {
			assertThat(type.isAbstract()).isFalse();
			assertThat(type.getESuperTypes()).hasSizeGreaterThan(1);
			assertThat(type.getESuperTypes().getFirst().getName()).isEqualTo(type.getName());
		});
	}

	/** Otherwise there are two sections to create, and one of them can never have an owner. */
	@Test
	void whatIsSpecializedCannotBeCreatedWhereItComesFrom() {
		List<String> names = specialized().stream().map(EClass::getName).toList();
		List<EClass> inner = INNER.stream().flatMap(CoreModelTests::classes).filter(type -> names.contains(type.getName())).toList();
		assertThat(inner).hasSameSizeAs(names).allSatisfy(type -> assertThat(type.isAbstract()).isTrue());
	}

	@Test
	void theAspectsDoNotHaveFeaturesOfTheSameName() {
		assertThat(classes(CorePackage.eINSTANCE)).allSatisfy(type ->
			assertThat(type.getEAllStructuralFeatures()).extracting(EStructuralFeature::getName).doesNotHaveDuplicates());
	}

	/** The four levels of C4 are kinds, and so are the services of a cloud. An element can be both. */
	@Test
	void anArchitectureIsElementsWithKinds() {
		KindCatalog c4 = KindFactory.eINSTANCE.createKindCatalog();
		Kind person = kind(c4, "Person");
		Kind system = kind(c4, "Software system");
		Kind container = kind(c4, "Container");
		Kind database = kind(c4, "Database");
		database.getSpecializes().add(container);

		ModelElement landscape = element(null, "Landscape");
		ModelElement customer = element(landscape, "Customer", person);
		ModelElement portal = element(landscape, "Portal", system);
		ModelElement application = element(portal, "Application", container);
		ModelElement claims = element(portal, "Claims", database, kind(KindFactory.eINSTANCE.createKindCatalog(), "Managed database"));
		uses(customer, portal, "reports claims with");
		uses(application, claims, "reads and writes");

		assertThat(ofKind(landscape, system)).containsExactly(portal);
		assertThat(ofKind(landscape, container)).as("A database is a container").containsExactly(application, claims);
		assertThat(claims.getParent()).isSameAs(portal);
		assertThat(application.getRelationships()).singleElement().satisfies(relationship -> assertThat(relationship.getTarget()).isSameAs(claims));

		// The system of another team, which has a relationship here, and nothing changes where it is defined
		ModelElement payments = element(null, "Payments", system);
		ModelElementReference reference = CoreFactory.eINSTANCE.createModelElementReference();
		reference.setTarget(payments);
		landscape.getElements().add(reference);
		uses(reference, portal, "asks for the status of a claim from");
		assertThat(payments.getRelationships()).isEmpty();
		assertThat(landscape.getElements()).containsExactly(customer, portal, reference);
	}

	private static Kind kind(KindCatalog catalog, String name) {
		Kind kind = KindFactory.eINSTANCE.createKind();
		kind.setName(name);
		catalog.getKinds().add(kind);
		return kind;
	}

	private static ModelElement element(ModelElement parent, String name, Kind... kinds) {
		ModelElement element = CoreFactory.eINSTANCE.createModelElement();
		element.setName(name);
		for (Kind kind: kinds) {
			KindReference reference = KindFactory.eINSTANCE.createKindReference();
			reference.setTarget(kind);
			element.getKinds().add(reference);
		}
		if (parent != null) {
			parent.getElements().add(element);
		}
		return element;
	}

	private static void uses(AbstractModelElement source, ModelElement target, String how) {
		Relationship relationship = RelatedFactory.eINSTANCE.createRelationship();
		relationship.setName(how);
		relationship.setTarget(target);
		source.getRelationships().add(relationship);
	}

	private static List<ModelElement> ofKind(ModelElement root, Kind kind) {
		List<ModelElement> ret = new ArrayList<>();
		root.eAllContents().forEachRemaining(element -> {
			if (element instanceof ModelElement modelElement && modelElement.getKinds().stream()
					.anyMatch(k -> k instanceof KindReference reference && (reference.getTarget() == kind || reference.getTarget().getSpecializes().contains(kind)))) {
				ret.add(modelElement);
			}
		});
		return ret;
	}

}
