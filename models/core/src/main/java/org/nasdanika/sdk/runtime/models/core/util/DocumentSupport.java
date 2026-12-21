package org.nasdanika.sdk.runtime.models.core.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.URIConverter;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.base.AbstractDocument;
import org.nasdanika.sdk.runtime.models.core.base.DocumentReference;
import org.nasdanika.sdk.runtime.models.core.base.Documented;
import org.nasdanika.sdk.runtime.models.core.base.TextDocument;

/**
 * Operations of the documentation classes of the base model. They read any text, and the text that they
 * make is the one of the core model, which can have an author and readers.
 */
public class DocumentSupport {

	public static final String MARKDOWN = "markdown";
	public static final String ASCIIDOC = "asciidoc";
	public static final String HTML = "html";
	public static final String PLAIN = "plain";

	private DocumentSupport() { }

	/**
	 * @return The text of a document, loaded in UTF-8 if it is by reference. {@code null} if there is none
	 * @throws IllegalStateException If the document has both a text and a reference to one, or if
	 * the text cannot be loaded
	 */
	public static String getText(TextDocument document) {
		String contentRef = document.getContentRef();
		if (contentRef == null || contentRef.isBlank()) {
			return document.getContent();
		}
		if (document.getContent() != null && !document.getContent().isBlank()) {
			throw new IllegalStateException("Only one of content and contentRef can be set: " + document);
		}
		URI uri = URI.createURI(contentRef);
		Resource resource = document.eResource();
		if (uri.isRelative() && resource != null && resource.getURI() != null && resource.getURI().isHierarchical()) {
			uri = uri.resolve(resource.getURI());
		}
		URIConverter uriConverter = resource != null && resource.getResourceSet() != null
				? resource.getResourceSet().getURIConverter()
				: URIConverter.INSTANCE;
		try (InputStream in = uriConverter.createInputStream(uri)) {
			return new String(in.readAllBytes(), StandardCharsets.UTF_8);
		} catch (IOException e) {
			throw new IllegalStateException("Cannot load a document from " + uri + ": " + e, e);
		}
	}

	/**
	 * @return The format of a document if it is set. Otherwise what the extension of its reference
	 * says: the name of the format if it is known, and the extension itself if it is not. Markdown
	 * if there is nothing to tell from
	 */
	public static String getTextFormat(TextDocument document) {
		if (document.getFormat() != null && !document.getFormat().isBlank()) {
			return document.getFormat();
		}
		String contentRef = document.getContentRef();
		String extension = contentRef == null || contentRef.isBlank() ? null : URI.createURI(contentRef).fileExtension();
		if (extension == null) {
			return MARKDOWN;
		}
		extension = extension.toLowerCase(Locale.ROOT);
		return switch (extension) {
			case "md", "markdown" -> MARKDOWN;
			case "adoc", "asciidoc" -> ASCIIDOC;
			case "html", "htm" -> HTML;
			case "txt" -> PLAIN;
			default -> extension;
		};
	}

	/**
	 * @return The document that a reference leads to, also through other references, or the document
	 * itself if it is not a reference
	 * @throws IllegalStateException If references lead to each other
	 */
	public static AbstractDocument resolve(AbstractDocument document) {
		Set<AbstractDocument> references = new HashSet<>();
		while (document instanceof DocumentReference reference) {
			if (!references.add(reference)) {
				throw new IllegalStateException("References to documents lead to each other: " + reference);
			}
			document = reference.getTarget();
		}
		return document;
	}

	public static String getDocumentationText(Documented element) {
		return resolve(element.getDocumentation()) instanceof TextDocument document ? document.getText() : null;
	}

	public static void setDocumentation(Documented element, String text) {
		if (text == null) {
			element.setDocumentation((AbstractDocument) null);
			return;
		}
		TextDocument document = CoreFactory.eINSTANCE.createTextDocument();
		document.setContent(text);
		element.setDocumentation(document);
	}

}
