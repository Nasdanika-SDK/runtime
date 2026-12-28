package org.example.meta;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.common.NasdanikaResourceSet;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.meta.Class;            // Shadows java.lang.Class in this file
import org.nasdanika.sdk.runtime.models.meta.Classifier;
import org.nasdanika.sdk.runtime.models.meta.ClassifierReference;
import org.nasdanika.sdk.runtime.models.meta.Feature;
import org.nasdanika.sdk.runtime.models.meta.Package;
import org.nasdanika.sdk.runtime.models.meta.Reference;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaGlossary;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaValidator;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaValidator.Problem;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaWriter;

class TestMeta {

	private static final Path TEXT = Path.of("src/main/meta").toAbsolutePath();

	private static final URI LENDING = URI.createFileURI(TEXT.resolve("lending.nmeta").toString());

	// tag::text-resource-set[]
	static ResourceSet vocabularies() {
		ResourceSet resourceSet = NasdanikaResourceSet.createAndConfigure();    // <1>
		resourceSet.getURIConverter().getURIMap().put(                          // <2>
				URI.createURI("https://example.org/vocabulary/library"),
				URI.createFileURI(TEXT.resolve("library.nmeta").toString()));
		return resourceSet;
	}
	// end::text-resource-set[]

	private static Classifier classifier(Package pkg, String name) {
		return pkg.getClassifiers().stream().filter(c -> name.equals(c.getName())).findFirst().orElseThrow();
	}

	private static Feature feature(Class type, String name) {
		return type.getFeatures().stream().filter(f -> name.equals(f.getName())).findFirst().orElseThrow();
	}

	@Test
	void textSyntax() {
		// tag::text-load[]
		Resource resource = vocabularies().getResource(LENDING, true);
		Package lending = (Package) resource.getContents().getFirst();

		Class loan = (Class) classifier(lending, "Loan");
		ClassifierReference book = (ClassifierReference) feature(loan, "book").getType();
		assertThat(book.getTarget().getName()).isEqualTo("Book");                 // <1>
		assertThat(book.getTarget().eResource().getURI().lastSegment())
			.isEqualTo("library.nmeta");

		Reference loans = (Reference) feature((Class) classifier(lending, "Member"), "loans");
		assertThat(loans.isContainment()).isTrue();                               // <2>
		assertThat(loans.getOpposite()).isSameAs(feature(loan, "member"));
		assertThat(loans.getKeys()).extracting(Feature::getName).containsExactly("loanId");

		Extent extent = feature(loan, "fine").getOccupancies().getFirst()         // <3>
			.getExtents().getFirst();
		assertThat(extent.getDimension()).isSameAs(lending.getDimensions().getFirst());
		assertThat(extent.getStart().getValue()).isEqualTo("CA-ON");
		// end::text-load[]
		assertThat(resource.getWarnings()).isEmpty();
		assertThat(lending.getRoles().getFirst().getAssignments().getFirst().getActors().getFirst())
			.isInstanceOfSatisfying(ActorReference.class, owner -> assertThat(owner.getTarget()).isSameAs(lending.getActors().getFirst()));

		assertThat(loan.getDocumentationText()).isEqualTo("A book in a member's hands, until it comes back.");
		assertThat(loan.getMarkers().getFirst().getPosition()).isEqualTo("38:1");
		assertThat(loan.getOperations().getFirst().getName()).isEqualTo("fineOn");
		assertThat(MetaGlossary.write(lending))
			.contains("## Loan")
			.contains("| book | Book (from library) | required | The book on loan. Defined by the library's vocabulary, not here. |")
			.contains("| loans | Loan | any number, part of it, the other side of Loan.member |");
	}

	@Test
	void validator() {
		// tag::text-validate[]
		List<Problem> problems = MetaValidator.validate(TEXT, TEXT);            // <1>
		assertThat(problems).isEmpty();                                         // <2>
		// end::text-validate[]
	}

	@Test
	void textIsCanonical(@TempDir Path directory) throws IOException {
		// tag::text-write[]
		Package library = Vocabulary.library();                                 // <1>
		String text = MetaWriter.write(library);

		URI uri = URI.createFileURI(directory.resolve("library.nmeta").toString());
		Resource resource = vocabularies().createResource(uri);
		resource.getContents().add(library);
		resource.save(null);                                                    // <2>
		// end::text-write[]
		assertThat(text).isEqualToNormalizingNewlines(Files.readString(TEXT.resolve("library.nmeta")));
		assertThat(Files.readString(directory.resolve("library.nmeta"))).isEqualTo(text);

		Package loaded = (Package) vocabularies().getResource(uri, true).getContents().getFirst();
		assertThat(MetaWriter.write(loaded)).isEqualTo(text);
		assertThat(MetaGlossary.write(loaded)).isEqualTo(MetaGlossary.write(Vocabulary.library()));
		EPackage projected = Projections.ecore(loaded);
		EClass book = (EClass) projected.getEClassifier("Book");
		assertThat(book.getEStructuralFeature("authors").getEType())
			.isSameAs(projected.getEClassifier("Person"));
	}

	/**
	 * The glossary is compared with the reviewed file the book includes.
	 */
	@Test
	void glossary(@TempDir Path directory) throws IOException {
		// tag::glossary[]
		String glossary = MetaGlossary.write(Vocabulary.library());             // <1>

		List<Path> written = MetaGlossary.generate(                             // <2>
				Path.of("src/main/meta"),
				directory.resolve("glossary"));
		// end::glossary[]
		assertThat(glossary).isEqualToNormalizingNewlines(
				Files.readString(Path.of("src/test/resources/library.md")));
		assertThat(written).hasSize(2);
	}

	@Test
	void vocabularyIsAModel(@TempDir Path directory) throws IOException {
		// tag::save[]
		ResourceSet resourceSet = NasdanikaResourceSet.createAndConfigure();
		URI uri = URI.createFileURI(directory.resolve("library.meta.yml").toString());
		Resource resource = resourceSet.createResource(uri);
		resource.getContents().add(Vocabulary.library());
		resource.save(null);                                            // <1>
		// end::save[]
		Package loaded = (Package) NasdanikaResourceSet.createAndConfigure()
				.getResource(uri, true)
				.getContents()
				.getFirst();
		assertThat(loaded.getClassifiers()).hasSize(2);
		assertThat(Files.readString(directory.resolve("library.meta.yml"))).contains("International Standard Book Number");
	}

	/** The owner of the vocabulary and the occupancy of the fine are in every format, not only in the text. */
	@Test
	void aspectsInOtherFormats(@TempDir Path directory) throws IOException {
		Package lending = (Package) vocabularies().getResource(LENDING, true).getContents().getFirst();
		String text = MetaWriter.write(lending);
		assertThat(text).contains("@role.Role { name: \"Owner\", assignments: { actors: desk } }");
		for (String extension: List.of("yml", "json")) {
			URI uri = URI.createFileURI(directory.resolve("lending." + extension).toString());
			Resource resource = vocabularies().createResource(uri);
			resource.getContents().add(EcoreUtil.copy(lending));
			resource.save(null);
			Package loaded = (Package) vocabularies().getResource(uri, true).getContents().getFirst();
			assertThat(MetaWriter.write(loaded)).isEqualTo(text);
		}
	}

	@Test
	void ecoreProjection(@TempDir Path directory) throws IOException {
		// tag::instances[]
		EPackage library = Projections.ecore(Vocabulary.library());
		EClass bookClass = (EClass) library.getEClassifier("Book");
		EObject book = EcoreUtil.create(bookClass);                     // <1>
		book.eSet(bookClass.getEStructuralFeature("isbn"), "978-0321125217");
		book.eSet(bookClass.getEStructuralFeature("title"), "Domain-Driven Design");

		ResourceSet resourceSet = NasdanikaResourceSet.createAndConfigure();
		resourceSet.getPackageRegistry().put(library.getNsURI(), library); // <2>
		URI uri = URI.createFileURI(directory.resolve("books.json").toString());
		Resource resource = resourceSet.createResource(uri);
		resource.getContents().add(book);
		resource.save(null);
		// end::instances[]
		List<String> lines = Files.readAllLines(directory.resolve("books.json"));
		assertThat(String.join("\n", lines)).contains("978-0321125217");
	}

}
