package org.nasdanika.sdk.runtime.models.core.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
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
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.Document;
import org.nasdanika.sdk.runtime.models.core.DocumentCatalog;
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
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;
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
			RolePackage.eINSTANCE, IamPackage.eINSTANCE, WorkPackage.eINSTANCE);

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
		assertThat(classes(CorePackage.eINSTANCE)).allSatisfy(type ->
			assertThat(type.getInstanceClass()).isAssignableTo(Staged.class).isAssignableTo(AccessControlled.class));
	}

	@Test
	void aClassIsInTheCoreModelOnlyIfItAddsSomething() {
		assertThat(classes(CorePackage.eINSTANCE)).isNotEmpty().allSatisfy(type -> {
			assertThat(type.isAbstract()).isFalse();
			assertThat(type.getESuperTypes()).hasSizeGreaterThan(1);
			assertThat(type.getESuperTypes().getFirst().getName()).isEqualTo(type.getName());
		});
	}

	/** Otherwise there are two sections to create, and one of them can never have an owner. */
	@Test
	void whatIsSpecializedCannotBeCreatedWhereItComesFrom() {
		List<String> names = classes(CorePackage.eINSTANCE).map(EClass::getName).toList();
		List<EClass> inner = INNER.stream().flatMap(CoreModelTests::classes).filter(type -> names.contains(type.getName())).toList();
		assertThat(inner).hasSameSizeAs(names).allSatisfy(type -> assertThat(type.isAbstract()).isTrue());
	}

	@Test
	void theAspectsDoNotHaveFeaturesOfTheSameName() {
		assertThat(classes(CorePackage.eINSTANCE)).allSatisfy(type ->
			assertThat(type.getEAllStructuralFeatures()).extracting(EStructuralFeature::getName).doesNotHaveDuplicates());
	}

}
