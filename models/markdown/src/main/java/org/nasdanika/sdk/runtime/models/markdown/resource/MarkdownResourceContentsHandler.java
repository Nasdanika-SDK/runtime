package org.nasdanika.sdk.runtime.models.markdown.resource;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.common.capability.emf.ResourceContentsHandler;
import org.nasdanika.sdk.runtime.common.capability.emf.ResourceEObjectContentsHandler;
import org.nasdanika.sdk.runtime.models.markdown.Document;
import org.nasdanika.sdk.runtime.models.markdown.MarkdownFactory;
import org.nasdanika.sdk.runtime.models.markdown.util.FencedDivExtension;
import org.nasdanika.sdk.runtime.models.markdown.util.MarkdownVisitor;

import com.vladsch.flexmark.ext.attributes.AttributesExtension;
import com.vladsch.flexmark.ext.tables.TablesExtension;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.data.MutableDataSet;
import com.vladsch.flexmark.util.sequence.BasedSequence;

/**
 * Loads Markdown, in UTF-8, as a {@link Document}: parsed by Flexmark with the attributes and tables
 * extensions and with {@link FencedDivExtension}, and turned into the model by {@link MarkdownVisitor}.
 *
 * <p>
 * A byte order mark and front matter are not Markdown, and are only in the content of the document.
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
		parserOptions.set(Parser.EXTENSIONS, List.of(AttributesExtension.create(), TablesExtension.create(), FencedDivExtension.create()));
		Parser parser = Parser.builder(parserOptions).build();

		Document document = MarkdownFactory.eINSTANCE.createDocument();
		String text = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
		new MarkdownVisitor(document).visit(parser.parse(BasedSequence.of(text).subSequence(bodyStart(text))));
		return document;
	}

	/**
	 * Where Markdown starts in a text: after a byte order mark and front matter, if there are any.
	 *
	 * <p>
	 * Front matter is between a first line of three dashes, with no blank line after it, and the next line of
	 * three dashes or dots. Otherwise the first line is a horizontal rule.
	 */
	private static int bodyStart(String text) {
		int start = text.startsWith("\uFEFF") ? 1 : 0;
		int line = nextLine(text, start);
		if (!"---".equals(text.substring(start, line).stripTrailing()) || text.substring(line, nextLine(text, line)).isBlank()) {
			return start;
		}
		while (line < text.length()) {
			int next = nextLine(text, line);
			String marker = text.substring(line, next).stripTrailing();
			if ("---".equals(marker) || "...".equals(marker)) {
				return next;
			}
			line = next;
		}
		return start;
	}

	private static int nextLine(String text, int offset) {
		int end = text.indexOf('\n', offset);
		return end == -1 ? text.length() : end + 1;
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
