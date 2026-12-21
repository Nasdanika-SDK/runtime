package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import org.eclipse.emf.ecore.EPackage;
import org.example.policy.PolicyPackage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.document.Document;
import org.nasdanika.sdk.runtime.models.document.asciidoc.AsciiDocWriter;
import org.nasdanika.sdk.runtime.models.document.ecore.EcoreReference;

/**
 * Writes the reference part of the book, one file for each model, and checks the book's links into it.
 */
class ReferenceTests {

	/** Read by the book, which is built after the tests. */
	static final Path DIRECTORY = Path.of("target", "reference");

	static final Path BOOK = Path.of("src", "docs", "asciidoc");

	/** Once for all the tests, so that none of them depends on the order they run in. */
	@BeforeAll
	static void writeReferences() throws IOException {
		// tag::use[]
		write(new EcoreReference(Models.CORE), Models.CORE);
		write(new EcoreReference(Models.ALL), List.of(PolicyPackage.eINSTANCE)); // <1>
		// end::use[]
	}

	// tag::reference[]
	static void write(EcoreReference reference, List<EPackage> packages) throws IOException {
		Map<String, Document> documents = reference.documents(); // <1>
		for (EPackage ePackage: packages) {
			String name = ePackage.getName();
			Document document = documents.get(name);
			document.setName("The " + name + " package"); // <2>
			new AsciiDocWriter().write(document, DIRECTORY.resolve(name + ".adoc")); // <3>
		}
	}
	// end::reference[]

	@Test
	void everyModelOfTheModuleIsInTheBook() throws IOException {
		// The models of the module are the services that its descriptor names
		Path descriptor = Path.of("..", "core", "src", "main", "java", "module-info.java");
		long provided = Pattern.compile("import .*EPackageProvider;").matcher(Files.readString(descriptor)).results().count();
		assertThat(Models.CORE).hasSize((int) provided);

		String index = Files.readString(BOOK.resolve("index.adoc"));
		assertThat(Models.CORE).allSatisfy(ePackage -> assertThat(index).contains("include::{reference}/" + ePackage.getName() + ".adoc["));
	}

	/**
	 * The build of the book does not fail for a link to an anchor that is not there, so this does.
	 */
	@Test
	void everyLinkOfTheBookLeadsSomewhere() throws IOException {
		TreeSet<String> anchors = matches("^\\[#([^\\],.%]+)", BOOK, DIRECTORY);
		TreeSet<String> links = matches("<<([^,>]+)[,>]", BOOK, DIRECTORY);
		assertThat(links).isNotEmpty();
		assertThat(anchors).containsAll(links);
	}

	private static TreeSet<String> matches(String regex, Path... directories) throws IOException {
		Pattern pattern = Pattern.compile(regex, Pattern.MULTILINE);
		TreeSet<String> matches = new TreeSet<>();
		for (Path directory: directories) {
			try (Stream<Path> files = Files.walk(directory)) {
				for (Path file: files.filter(file -> file.toString().endsWith(".adoc")).toList()) {
					pattern.matcher(Files.readString(file)).results().map(match -> match.group(1)).forEach(matches::add);
				}
			}
		}
		return matches;
	}

}
