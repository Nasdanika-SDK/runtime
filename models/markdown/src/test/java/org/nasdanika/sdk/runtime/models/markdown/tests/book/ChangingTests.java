package org.nasdanika.sdk.runtime.models.markdown.tests.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.nasdanika.sdk.runtime.models.markdown.tests.book.Pages.all;
import static org.nasdanika.sdk.runtime.models.markdown.tests.book.Pages.title;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.common.NasdanikaResourceSet;
import org.nasdanika.sdk.runtime.models.markdown.Document;
import org.nasdanika.sdk.runtime.models.markdown.Heading;
import org.nasdanika.sdk.runtime.models.markdown.MarkdownFactory;
import org.nasdanika.sdk.runtime.models.markdown.TableBody;

/**
 * Listings of the Markdown Model Zephyr Book: a page changed in one place and saved.
 */
public class ChangingTests {

	@Test
	public void change() throws IOException {
		String before = Files.readString(ReadingTests.BOOK.resolve("library.md")).replace("\r\n", "\n");
		Path file = Path.of("target/changed/library.md");
		Files.createDirectories(file.getParent());
		Files.writeString(file, before);

		ResourceSet resourceSet = NasdanikaResourceSet.createAndConfigure();
		Resource resource = resourceSet.getResource(URI.createFileURI(file.toAbsolutePath().toString()), true);
		Document page = (Document) resource.getContents().getFirst();
		// tag::change[]
		Heading author = all(page, Heading.class)
			.filter(section -> "Author".equals(title(section)))
			.findFirst()
			.orElseThrow();
		TableBody rows = all(author, TableBody.class).findFirst().orElseThrow();

		String row = "\n| died     | number | The year of death     |";
		page.setContent(new StringBuilder(page.getContent()) // <1>
			.insert(rows.getEndOffset(), row) // <2>
			.toString());
		resource.save(null); // <3>
		// end::change[]

		// tag::reload[]
		resource.unload();
		resource.load(null);
		page = (Document) resource.getContents().getFirst();
		// end::reload[]
		assertThat(Pages.rows(page)).hasSize(6);
		assertThat(Files.readString(file)).isEqualTo(before.replace("year of birth     |", "year of birth     |" + row));
	}

	@Test
	public void create() throws IOException {
		Path file = Path.of("target/changed/created.md");
		Resource resource = NasdanikaResourceSet.createAndConfigure()
			.createResource(URI.createFileURI(file.toAbsolutePath().toString()));
		Document page = MarkdownFactory.eINSTANCE.createDocument();
		page.setContent("# Created\n");
		resource.getContents().add(page);
		resource.save(null);
		assertThat(Files.readString(file)).isEqualTo("# Created\n");
	}

}
