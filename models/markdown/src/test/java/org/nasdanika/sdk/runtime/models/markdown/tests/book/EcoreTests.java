package org.nasdanika.sdk.runtime.models.markdown.tests.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.common.NasdanikaResourceSet;
import org.nasdanika.sdk.runtime.common.capability.CapabilityFactorySource;
import org.nasdanika.sdk.runtime.common.capability.CapabilityLoader;
import org.nasdanika.sdk.runtime.common.capability.emf.ContentsHandlingResourceFactory;
import org.nasdanika.sdk.runtime.models.markdown.Document;

/**
 * Listings of the Markdown Model Zephyr Book: a page loaded as an Ecore package.
 */
public class EcoreTests {

	@Test
	public void ecore() throws IOException {
		URI uri = copy("library.ecore.md", "", "");
		// tag::setup[]
		ResourceSet resourceSet = NasdanikaResourceSet.createAndConfigure();
		CapabilityLoader loader = CapabilityLoader.of(CapabilityFactorySource.concat(
			CapabilityFactorySource.of(new EcoreCapabilityFactory()), // <1>
			CapabilityFactorySource.serviceLoader())); // <2>
		resourceSet
			.getResourceFactoryRegistry()
			.getExtensionToFactoryMap()
			.put("md", new ContentsHandlingResourceFactory(loader, resourceSet)); // <3>

		Resource resource = resourceSet.getResource(uri, true); // <4>
		EPackage library = (EPackage) resource.getContents().getFirst();
		// end::setup[]

		assertThat(library.getName()).isEqualTo("library");
		assertThat(library.getNsURI()).isEqualTo("https://example.org/library");
		assertThat(library.getEClassifiers()).extracting(c -> c.getName()).containsExactly("Book", "Author");

		// tag::use[]
		EClass book = (EClass) library.getEClassifier("Book");
		EObject dune = EcoreUtil.create(book); // <1>
		dune.eSet(book.getEStructuralFeature("title"), "Dune");
		dune.eSet(book.getEStructuralFeature("pages"), 412);
		// end::use[]

		// A package is one of the models whose elements are addressed by name
		assertThat(resource.getURIFragment(book)).isEqualTo("//Book");

		EStructuralFeature author = book.getEStructuralFeature("author");
		assertThat(author).isInstanceOf(EReference.class);
		assertThat(author.getEType()).isSameAs(library.getEClassifier("Author"));
		assertThat(EcoreUtil.getDocumentation(author)).isEqualTo("Who wrote it");
		assertThat(EcoreUtil.getDocumentation(book)).startsWith("A work that we lend.");
		assertThat(dune.eGet(book.getEStructuralFeature("pages"))).isEqualTo(412);
	}

	@Test
	public void mistake() throws IOException {
		URI uri = copy("mistake.ecore.md", "| number            |", "| numbr             |");
		ResourceSet resourceSet = resourceSet();
		assertThatThrownBy(() -> resourceSet.getResource(uri, true))
			// tag::mistake[]
			.hasMessageContaining("Line 13: there is no type numbr");
			// end::mistake[]
	}

	/**
	 * With nobody to handle ecore, the page is a Markdown page.
	 */
	@Test
	public void noHandler() throws IOException {
		Resource resource = NasdanikaResourceSet.createAndConfigure().getResource(copy("nobody.ecore.md", "", ""), true);
		assertThat(resource.getContents().getFirst()).isInstanceOf(Document.class);
	}

	private static ResourceSet resourceSet() {
		ResourceSet resourceSet = NasdanikaResourceSet.createAndConfigure();
		CapabilityLoader loader = CapabilityLoader.of(CapabilityFactorySource.concat(
			CapabilityFactorySource.of(new EcoreCapabilityFactory()),
			CapabilityFactorySource.serviceLoader()));
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("md", new ContentsHandlingResourceFactory(loader, resourceSet));
		return resourceSet;
	}

	private static URI copy(String name, String from, String to) throws IOException {
		Path file = Path.of("target/ecore", name);
		Files.createDirectories(file.getParent());
		Files.writeString(file, Files.readString(ReadingTests.BOOK.resolve("library.md")).replace(from, to));
		return URI.createFileURI(file.toAbsolutePath().toString());
	}

}
