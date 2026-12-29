package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.file.Path;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EcoreFactory;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.EcoreResourceFactoryImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.EPackageInitializer;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.RepositoryOptions;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;

/**
 * The model gets a new version, and the repository has objects of the old one.
 */
class EvolutionTests {

	private static final String URI_OF_THE_PACKAGE = "https://example.org/shop";

	/** An application starts with one version of a package. A test has to put it there. */
	private static EPackage version(String... features) {
		EPackage shop = EcoreFactory.eINSTANCE.createEPackage();
		shop.setName("shop");
		shop.setNsPrefix("shop");
		shop.setNsURI(URI_OF_THE_PACKAGE);
		EClass item = EcoreFactory.eINSTANCE.createEClass();
		item.setName("Item");
		shop.getEClassifiers().add(item);
		for (String feature: features) {
			EAttribute attribute = EcoreFactory.eINSTANCE.createEAttribute();
			attribute.setName(feature);
			attribute.setEType(EcorePackage.Literals.ESTRING);
			item.getEStructuralFeatures().add(attribute);
		}
		EcoreUtil.setDocumentation(item, "With " + String.join(" and ", features));
		new EcoreResourceFactoryImpl().createResource(URI.createURI(shop.getNsURI())).getContents().add(shop);
		EPackage.Registry.INSTANCE.put(shop.getNsURI(), shop);
		return shop;
	}

	@AfterEach
	void forget() {
		EPackage.Registry.INSTANCE.remove(URI_OF_THE_PACKAGE);
	}

	private static CDOClient client(CDOServer server, EPackage shop) {
		return server.client("shop").initializer(new EPackageInitializer(shop)).build();
	}

	private static Object get(EObject object, String feature) {
		return object.eGet(object.eClass().getEStructuralFeature(feature));
	}

	private static void fill(Path file, EPackage shop) {
		try (CDOServer server = CDOServer.builder().repository("shop", H2Databases.file(file)).start();
				CDOClient client = client(server, shop)) {
			client.inTransaction(transaction -> {
				EObject item = EcoreUtil.create((EClass) shop.getEClassifier("Item"));
				item.eSet(item.eClass().getEStructuralFeature("name"), "Lamp");
				return transaction.createResource("/items").getContents().add(item);
			});
		}
	}

	@Test
	void theTablesFollow(@TempDir Path directory) {
		Path file = directory.resolve("shop");
		Path folder = directory.resolve("evolution");
		fill(file, version("name"));

		EPackage shop = version("color", "name");
		// tag::refused[]
		assertThatThrownBy(() -> CDOServer.builder()
				.repository("shop", H2Databases.file(file))
				.start()).hasMessageContaining("another version of https://example.org/shop"); // <1>
		// end::refused[]

		// tag::follow[]
		RepositoryOptions options = RepositoryOptions.DEFAULT.withEvolution(folder); // <1>
		try (CDOServer server = CDOServer.builder()
				.repository("shop", H2Databases.file(file), options)
				.start();
				CDOClient client = client(server, shop)) {
			client.inView(view -> {
				EObject item = view.getResource("/items").getContents().getFirst();
				assertThat(get(item, "name")).isEqualTo("Lamp");
				assertThat(get(item, "color")).isNull(); // <2>
				return null;
			});
		}
		assertThat(folder.resolve("1/export.xml")).exists(); // <3>
		// end::follow[]
	}

	@Test
	void nothingIsWrittenElsewhere(@TempDir Path directory) {
		fill(directory.resolve("shop"), version("name"));
		assertThat(Path.of("state")).doesNotExist();
	}

	@Test
	void documentationIsNotAChange(@TempDir Path directory) {
		Path file = directory.resolve("shop");
		fill(file, version("name"));
		EPackage shop = version("name");
		EcoreUtil.setDocumentation(shop.getEClassifier("Item"), "Something to buy");
		try (CDOServer server = CDOServer.builder().repository("shop", H2Databases.file(file)).start();
				CDOClient client = client(server, shop)) {
			Object name = client.inView(view -> get(view.getResource("/items").getContents().getFirst(), "name"));
			assertThat(name).isEqualTo("Lamp");
		}
	}

}
