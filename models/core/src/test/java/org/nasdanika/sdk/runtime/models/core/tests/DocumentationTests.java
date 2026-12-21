package org.nasdanika.sdk.runtime.models.core.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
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
import org.nasdanika.sdk.runtime.models.core.TextDocument;
import org.nasdanika.sdk.runtime.models.core.base.BaseFactory;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.base.DocumentReference;
import org.nasdanika.sdk.runtime.models.core.document.DocumentPackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterpriseFactory;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.Viewpoint;

/**
 * Documentation of an element: a text, a file, several documents in catalogs, a document kept
 * elsewhere, and a document with structure where a text is not enough.
 */
class DocumentationTests {

	private static ResourceSet resourceSet() {
		ResourceSet ret = new ResourceSetImpl();
		ret.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		for (EPackage ePackage: List.of(BasePackage.eINSTANCE, EnterprisePackage.eINSTANCE, DocumentPackage.eINSTANCE, CorePackage.eINSTANCE)) {
			ret.getPackageRegistry().put(ePackage.getNsURI(), ePackage);
		}
		return ret;
	}

	private static TextDocument text(String name, String contentRef) {
		TextDocument ret = CoreFactory.eINSTANCE.createTextDocument();
		ret.setName(name);
		ret.setContentRef(contentRef);
		return ret;
	}

	@Test
	void aTextIsAMarkdownDocument() {
		Viewpoint statement = EnterpriseFactory.eINSTANCE.createViewpoint();
		assertThat(statement.getDocumentationText()).isNull();

		statement.setDocumentation("How to read a *statement*.");
		assertThat(statement.getDocumentation()).isInstanceOfSatisfying(TextDocument.class, document -> {
			assertThat(document.getContent()).isEqualTo("How to read a *statement*.");
			assertThat(document.getTextFormat()).isEqualTo("markdown");
			assertThat(document.eContainer()).isSameAs(statement);
		});
		assertThat(statement.getDocumentationText()).isEqualTo("How to read a *statement*.");

		statement.setDocumentation((String) null);
		assertThat(statement.getDocumentation()).isNull();
	}

	@Test
	void theFormatFollowsFromTheFileUnlessItIsGiven() {
		assertThat(text(null, "guide.md").getTextFormat()).isEqualTo("markdown");
		assertThat(text(null, "docs/Guide.ADOC").getTextFormat()).isEqualTo("asciidoc");
		assertThat(text(null, "https://example.org/guide.html").getTextFormat()).isEqualTo("html");
		assertThat(text(null, "notes.txt").getTextFormat()).isEqualTo("plain");
		assertThat(text(null, "guide.rst").getTextFormat()).isEqualTo("rst");
		assertThat(text(null, "README").getTextFormat()).isEqualTo("markdown");

		TextDocument given = text(null, "notes.txt");
		given.setFormat("markdown");
		assertThat(given.getTextFormat()).isEqualTo("markdown");
	}

	@Test
	void aTextIsLoadedFromAFileNextToTheModel(@TempDir Path directory) throws IOException {
		Files.createDirectories(directory.resolve("docs"));
		Files.writeString(directory.resolve("docs/statement.md"), "Read it from the top.");
		Viewpoint statement = EnterpriseFactory.eINSTANCE.createViewpoint();
		TextDocument file = text("How to read a statement", "docs/statement.md");
		statement.setDocumentation(file);
		resourceSet().createResource(URI.createFileURI(directory.resolve("model.xmi").toString())).getContents().add(statement);

		assertThat(statement.getDocumentationText()).isEqualTo("Read it from the top.");

		file.setContentRef("docs/nowhere.md");
		assertThatThrownBy(file::getText).isInstanceOf(IllegalStateException.class).hasMessageContaining("nowhere.md");

		file.setContent("And a text as well");
		assertThatThrownBy(file::getText).isInstanceOf(IllegalStateException.class).hasMessageContaining("Only one of");
	}

	@Test
	void documentsAreInCatalogsAndInFilesOfTheirOwn(@TempDir Path directory) throws IOException {
		Viewpoint statement = EnterpriseFactory.eINSTANCE.createViewpoint();
		DocumentCatalog guides = CoreFactory.eINSTANCE.createDocumentCatalog();
		guides.setName("Guides");
		guides.setDocumentation("Start here.");
		guides.getDocuments().add(text("For customers", "customers.md"));
		guides.getDocuments().add(text("For auditors", "auditors.md"));
		statement.getDocuments().add(guides);

		ResourceSet resourceSet = resourceSet();
		Resource model = resourceSet.createResource(URI.createFileURI(directory.resolve("model.xmi").toString()));
		model.getContents().add(statement);
		Resource documents = resourceSet.createResource(URI.createFileURI(directory.resolve("guides/catalog.xmi").toString()));
		documents.getContents().add(guides); // Still contained by the viewpoint
		documents.save(null);
		model.save(null);

		Resource loaded = resourceSet().getResource(model.getURI(), true);
		assertThat(loaded.getResourceSet().getResources()).hasSize(1);
		Viewpoint loadedStatement = (Viewpoint) loaded.getContents().getFirst();
		DocumentCatalog loadedGuides = (DocumentCatalog) loadedStatement.getDocuments().getFirst();
		assertThat(loadedGuides.eResource().getURI()).isEqualTo(documents.getURI());
		assertThat(loadedGuides.eContainer()).isSameAs(loadedStatement);
		assertThat(loadedGuides.getDocumentationText()).isEqualTo("Start here.");
		assertThat(loadedGuides.getDocuments()).extracting(document -> document.getName()).containsExactly("For customers", "For auditors");
	}

	@Test
	void oneDocumentCanBeInSeveralPlaces() {
		TextDocument glossary = CoreFactory.eINSTANCE.createTextDocument();
		glossary.setContent("The words we use.");

		DocumentReference reference = BaseFactory.eINSTANCE.createDocumentReference();
		reference.setTarget(glossary);
		Viewpoint statement = EnterpriseFactory.eINSTANCE.createViewpoint();
		statement.setDocumentation(reference);
		assertThat(statement.getDocumentationText()).isEqualTo("The words we use.");

		DocumentReference back = BaseFactory.eINSTANCE.createDocumentReference();
		back.setTarget(reference);
		reference.setTarget(back);
		assertThatThrownBy(statement::getDocumentationText).isInstanceOf(IllegalStateException.class).hasMessageContaining("lead to each other");
	}

	@Test
	void aDocumentWithStructureGoesWhereATextGoes() {
		Document guide = CoreFactory.eINSTANCE.createDocument();
		guide.setName("How to read a statement");
		guide.setSummary("Three sections and a table.");
		guide.getRepresentations().add(CoreFactory.eINSTANCE.createSection());

		Viewpoint statement = EnterpriseFactory.eINSTANCE.createViewpoint();
		statement.setDocumentation(guide);
		assertThat(statement.getDocumentation()).isSameAs(guide);
		assertThat(statement.getDocumentationText()).isNull(); // It is not a text
	}

	/**
	 * What accepts a document accepts documents only. If every element were one, a viewpoint could be
	 * the documentation of another, and the Groovy DSL, which puts an element into the one reference
	 * that accepts it, would find three.
	 */
	@Test
	void anElementHasDocumentsAndIsNotOne() {
		EClass document = BasePackage.Literals.ABSTRACT_DOCUMENT;
		assertThat(document.isSuperTypeOf(BasePackage.Literals.MODEL_ELEMENT)).isFalse();
		assertThat(document.isSuperTypeOf(EnterprisePackage.Literals.VIEWPOINT)).isFalse();
		assertThat(document.isSuperTypeOf(CorePackage.Literals.DOCUMENT_CATALOG)).isTrue();
		assertThat(document.isSuperTypeOf(CorePackage.Literals.DOCUMENT)).isTrue();
	}

}
