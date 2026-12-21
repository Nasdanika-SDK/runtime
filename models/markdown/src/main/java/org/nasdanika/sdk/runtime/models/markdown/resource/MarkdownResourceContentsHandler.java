package org.nasdanika.sdk.runtime.models.markdown.resource;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.common.capability.emf.ResourceContentsHandler;
import org.nasdanika.sdk.runtime.common.capability.emf.ResourceEObjectContentsHandler;
import org.nasdanika.sdk.runtime.models.markdown.Document;
import org.nasdanika.sdk.runtime.models.markdown.MarkdownFactory;
import org.nasdanika.sdk.runtime.models.markdown.util.MarkdownVisitor;

import com.vladsch.flexmark.ext.attributes.AttributesExtension;
import com.vladsch.flexmark.ext.tables.TablesExtension;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.data.MutableDataSet;

/**
 * Loads Markdown, in UTF-8, as a {@link Document}: parsed by Flexmark with the attributes and tables
 * extensions, and turned into the model by {@link MarkdownVisitor}.
 *
 * <p>
 * Saving writes the document's content, which is the text it was loaded from. The model says what is
 * where in the text and does not generate it, so changes to the elements of a document are not saved.
 */
public class MarkdownResourceContentsHandler implements ResourceEObjectContentsHandler<Document> {

	@Override
	public Order getOrder() {
		return Order.of(0);
	}

	@Override
	public Document load(InputStream inputStream, Map<?, ?> options) throws IOException {
		MutableDataSet parserOptions = new MutableDataSet();
		parserOptions.set(Parser.EXTENSIONS, List.of(AttributesExtension.create(), TablesExtension.create()));
		Parser parser = Parser.builder(parserOptions).build();

		Document document = MarkdownFactory.eINSTANCE.createDocument();
		new MarkdownVisitor(document).visit(parser.parseReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)));
		return document;
	}

	@Override
	public void save(Document document, OutputStream outputStream, Map<?, ?> options) throws IOException {
		if (document.getContent() == null) {
			throw new IOException("The document has no content to save: Markdown is not generated from the elements of the model");
		}
		outputStream.write(document.getContent().getBytes(StandardCharsets.UTF_8));
	}

	@Override
	public ResourceContentsHandler<EObject[]> adaptToEObjectArrayContentsHandler() {
		return adapt(document -> new EObject[] { document }, MarkdownResourceContentsHandler::singleDocument);
	}

	private static Document singleDocument(EObject[] contents) {
		if (contents.length != 1 || !(contents[0] instanceof Document document)) {
			throw new IllegalArgumentException("A Markdown resource contains one Document");
		}
		return document;
	}

}
