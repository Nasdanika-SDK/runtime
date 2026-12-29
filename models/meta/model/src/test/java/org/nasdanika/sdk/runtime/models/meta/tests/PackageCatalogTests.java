package org.nasdanika.sdk.runtime.models.meta.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.base.Marked;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecycleFactory;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.ActorDomain;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.meta.Class;
import org.nasdanika.sdk.runtime.models.meta.ClassifierReference;
import org.nasdanika.sdk.runtime.models.meta.MetaFactory;
import org.nasdanika.sdk.runtime.models.meta.MetaPackage;
import org.nasdanika.sdk.runtime.models.meta.Package;
import org.nasdanika.sdk.runtime.models.meta.PackageCatalog;
import org.nasdanika.sdk.runtime.models.meta.PackageReference;
import org.nasdanika.sdk.runtime.models.meta.Reference;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaResourceFactory;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaWriter;
import org.nasdanika.sdk.runtime.models.meta.services.MetaEPackageProvider;

/**
 * Packages in catalogs, in one file and in several, and the aspects of the elements of a package
 * with what a package keeps for them.
 */
public class PackageCatalogTests {

	private static final MetaFactory META = MetaFactory.eINSTANCE;

	private static ResourceSet resourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		var factories = resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap();
		factories.put("nmeta", new MetaResourceFactory());
		factories.put("xmi", new XMIResourceFactoryImpl());
		resourceSet.getPackageRegistry().put(MetaPackage.eNS_URI, MetaEPackageProvider.provider());
		return resourceSet;
	}

	private static URI uri(Path directory, String name) {
		return URI.createFileURI(directory.resolve(name).toAbsolutePath().toString());
	}

	private static Package pkg(String name, String... classes) {
		Package pkg = META.createPackage();
		pkg.setName(name);
		pkg.setId("https://example.org/" + name);
		for (String className : classes) {
			Class type = META.createClass();
			type.setName(className);
			pkg.getClassifiers().add(type);
		}
		return pkg;
	}

	/** Several packages in one file, one of them in a nested catalog, that refer to each other. */
	@Test
	public void manyPackagesInOneResource(@TempDir Path directory) throws IOException {
		PackageCatalog bank = META.createPackageCatalog();
		bank.setId("bank");
		Package party = pkg("party", "Party");
		Package account = pkg("account", "Account");
		PackageCatalog shared = META.createPackageCatalog();
		shared.setId("shared");
		shared.getPackages().add(party);
		bank.getPackages().add(shared);
		bank.getPackages().add(account);
		assertThat(party.getPackageCatalog()).isSameAs(shared);
		assertThat(shared.getPackageCatalog()).isSameAs(bank);

		Reference holder = META.createReference();
		holder.setName("holder");
		ClassifierReference type = META.createClassifierReference();
		type.setTarget(party.getClassifiers().getFirst());
		holder.setType(type);
		((Class) account.getClassifiers().getFirst()).getFeatures().add(holder);
		assertThat(KeySupport.check(bank)).isEmpty();

		Resource resource = resourceSet().createResource(uri(directory, "bank.xmi"));
		resource.getContents().add(bank);
		resource.save(null);
		assertThat(Files.readString(directory.resolve("bank.xmi")))
			.contains("//@packages[id='shared']/@packages[id='https%3A%2F%2Fexample.org%2Fparty']/@classifiers[name='Party']");

		EObject loaded = resourceSet().getResource(uri(directory, "bank.xmi"), true).getContents().getFirst();
		assertThat(EcoreUtil.equals(loaded, bank)).isTrue();
	}

	/**
	 * A catalog of vocabularies that are in files of their own. It says where the packages are, so
	 * an import needs no URI map, whichever way the files import each other.
	 */
	@Test
	public void importsResolveThroughACatalog(@TempDir Path directory) throws IOException {
		Files.writeString(directory.resolve("account.nmeta"), """
				package account id "https://example.org/account"
				import "https://example.org/party" as party
				class Account { refers party.Party[+] holders opposite accounts }
				""");
		Files.writeString(directory.resolve("party.nmeta"), """
				package party id "https://example.org/party"
				import "https://example.org/account" as account
				class Party { refers account.Account[*] accounts }
				""");
		Files.writeString(directory.resolve("branch.nmeta"), """
				package branch id "https://example.org/branch"
				import "https://example.org/party" as party
				class Branch { refers party.Party manager }
				""");
		Files.writeString(directory.resolve("broken.nmeta"), "package broken {");
		Files.writeString(directory.resolve("bank.xmi"), """
				<?xml version="1.0" encoding="ASCII"?>
				<meta:PackageCatalog xmi:version="2.0" xmlns:xmi="http://www.omg.org/XMI" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
				    xmlns:meta="https://runtime.sdk.nasdanika.org/models/meta" id="bank">
				  <packages xsi:type="meta:Package" href="broken.nmeta#/"/>
				  <packages xsi:type="meta:Package" href="account.nmeta#/"/>
				  <packages xsi:type="meta:Package" href="party.nmeta#/"/>
				</meta:PackageCatalog>
				""");

		ResourceSet resourceSet = resourceSet();
		PackageCatalog bank = (PackageCatalog) resourceSet.getResource(uri(directory, "bank.xmi"), true).getContents().getFirst();
		Package account = (Package) bank.getPackages().get(1);
		Package party = (Package) bank.getPackages().get(2);
		assertThat(target(account)).isSameAs(party.getClassifiers().getFirst());
		assertThat(target(party)).isSameAs(account.getClassifiers().getFirst());
		assertThat(account.getPackageCatalog()).isSameAs(bank);
		assertThat(account.eResource().getURI().lastSegment()).isEqualTo("account.nmeta");

		// A package that is not in the catalog imports one that is
		Package branch = (Package) resourceSet.getResource(uri(directory, "branch.nmeta"), true).getContents().getFirst();
		assertThat(target(branch)).isSameAs(party.getClassifiers().getFirst());
	}

	/** A package used in the catalog of somebody else, and a catalog that refers to itself. */
	@Test
	public void importsResolveThroughAReference(@TempDir Path directory) throws IOException {
		Files.writeString(directory.resolve("branch.nmeta"), """
				package branch id "https://example.org/branch"
				import "https://example.org/party" as party
				import "https://example.org/elsewhere" as elsewhere
				class Branch { refers party.Party manager refers elsewhere.Thing thing }
				""");
		ResourceSet resourceSet = resourceSet();
		PackageCatalog bank = META.createPackageCatalog();
		PackageReference itself = META.createPackageReference();
		itself.setTarget(bank);
		bank.getPackages().add(itself);
		PackageReference reference = META.createPackageReference();
		Package party = pkg("party", "Party");
		reference.setTarget(party);
		bank.getPackages().add(reference);
		resourceSet.createResource(uri(directory, "bank.xmi")).getContents().add(bank);

		Package branch = (Package) resourceSet.getResource(uri(directory, "branch.nmeta"), true).getContents().getFirst();
		assertThat(target(branch)).isSameAs(party.getClassifiers().getFirst());
		assertThat(party.getPackageCatalog()).isNull();
	}

	private static EObject target(Package pkg) {
		Class type = (Class) pkg.getClassifiers().getFirst();
		return ((ClassifierReference) type.getFeatures().getFirst().getType()).getTarget();
	}

	/** Who answers for a class, what stage it is in, what it is and where it holds. */
	@Test
	public void aspectsReferToWhatThePackageKeeps(@TempDir Path directory) throws IOException {
		Package bank = governed();
		Class account = (Class) bank.getClassifiers().getFirst();
		assertThat(account.getCurrent()).extracting(Stage::getName).containsExactly("Approved");
		assertThat(KeySupport.check(bank)).isEmpty();

		Resource resource = resourceSet().createResource(uri(directory, "bank.xmi"));
		resource.getContents().add(bank);
		resource.save(null);
		assertThat(Files.readString(directory.resolve("bank.xmi")))
			.contains("//@elementLifecycles[id='vocabulary']/@stages[id='approved']")
			.contains("//@actors[id='retail']/@actors[id='ann']")
			.contains("//@kindCatalogs[id='tactical']/@kinds[id='entity']")
			.contains("//@dimensions[id='jurisdiction']");

		EObject loaded = resourceSet().getResource(uri(directory, "bank.xmi"), true).getContents().getFirst();
		assertThat(EcoreUtil.equals(loaded, bank)).isTrue();
	}

	/** The aspects are written as facets, and what a facet cannot say is not lost by saving it. */
	@Test
	public void textKeepsAspects(@TempDir Path directory) throws IOException {
		Package plain = pkg("bank", "Account");
		plain.setDocumentation("The words of a bank.");
		assertThat(MetaWriter.unwritable(plain)).isEmpty();

		Package bank = governed();
		assertThat(MetaWriter.unwritable(bank)).containsExactly("lifecycles"); // The element refers to them itself
		Path file = directory.resolve("bank.nmeta");
		Resource resource = resourceSet().createResource(uri(directory, "bank.nmeta"));
		resource.getContents().add(bank);
		assertThatThrownBy(() -> resource.save(null))
			.isInstanceOf(IOException.class)
			.hasMessageContaining("There is no way to write all of lifecycles as text");
		assertThat(Files.exists(file) && Files.size(file) > 0).isFalse();

		Class account = (Class) bank.getClassifiers().getFirst();
		account.getLifecycles().clear();
		resource.save(null);
		Package loaded = (Package) resourceSet().getResource(uri(directory, "bank.nmeta"), true).getContents().getFirst();
		assertThat(loaded.getClassifiers().getFirst().getCurrent()).extracting(Stage::getName).containsExactly("Approved");
		loaded.getMarkers().clear(); // Where it was read from
		List<Marked> marked = new ArrayList<>(); // The tree is not changed while it is walked
		loaded.eAllContents().forEachRemaining(element -> {
			if (element instanceof Marked) {
				marked.add((Marked) element);
			}
		});
		marked.forEach(element -> element.getMarkers().clear());
		assertThat(EcoreUtil.equals(loaded, bank)).isTrue();

		resource.getContents().clear();
		resource.getContents().add(plain);
		resource.save(null);
		assertThat(Files.readString(file)).isEqualTo("""
				/** The words of a bank. */
				package bank id "https://example.org/bank"

				class Account {}
				""");
	}

	private static Package governed() {
		Package bank = pkg("bank", "Account");
		Class account = (Class) bank.getClassifiers().getFirst();

		Lifecycle lifecycle = LifecycleFactory.eINSTANCE.createLifecycle();
		lifecycle.setId("vocabulary");
		Stage approved = LifecycleFactory.eINSTANCE.createStage();
		approved.setId("approved");
		approved.setName("Approved");
		lifecycle.getStages().add(approved);
		bank.getElementLifecycles().add(lifecycle);
		Sojourn sojourn = LifecycleFactory.eINSTANCE.createSojourn();
		sojourn.setStage(approved);
		sojourn.setStart(new Date(0));
		account.getLifecycles().add(lifecycle);
		account.getSojourns().add(sojourn);

		ActorDomain retail = RoleFactory.eINSTANCE.createActorDomain();
		retail.setId("retail");
		Actor ann = RoleFactory.eINSTANCE.createActor();
		ann.setId("ann");
		retail.getActors().add(ann);
		bank.getActors().add(retail);
		ActorReference reference = RoleFactory.eINSTANCE.createActorReference();
		reference.setId("ann");
		reference.setTarget(ann);
		RoleAssignment assignment = RoleFactory.eINSTANCE.createRoleAssignment();
		assignment.getActors().add(reference);
		Role owner = RoleFactory.eINSTANCE.createRole();
		owner.setName("Owner");
		owner.getAssignments().add(assignment);
		account.getRoles().add(owner);

		KindCatalog tactical = KindFactory.eINSTANCE.createKindCatalog();
		tactical.setId("tactical");
		Kind entity = KindFactory.eINSTANCE.createKind();
		entity.setId("entity");
		tactical.getKinds().add(entity);
		bank.getKindCatalogs().add(tactical);
		KindReference kind = KindFactory.eINSTANCE.createKindReference();
		kind.setId("entity");
		kind.setTarget(entity);
		account.getKinds().add(kind);

		Dimension jurisdiction = OccupancyFactory.eINSTANCE.createDimension();
		jurisdiction.setId("jurisdiction");
		bank.getDimensions().add(jurisdiction);
		Coordinate quebec = OccupancyFactory.eINSTANCE.createCoordinate();
		quebec.setValue("CA-QC");
		Extent extent = OccupancyFactory.eINSTANCE.createExtent();
		extent.setDimension(jurisdiction);
		extent.setStart(quebec);
		Occupancy occupancy = OccupancyFactory.eINSTANCE.createOccupancy();
		occupancy.getExtents().add(extent);
		account.getOccupancies().add(occupancy);

		Work define = CoreFactory.eINSTANCE.createWork();
		define.setId("define");
		account.getWork().add(define);
		return bank;
	}

}
