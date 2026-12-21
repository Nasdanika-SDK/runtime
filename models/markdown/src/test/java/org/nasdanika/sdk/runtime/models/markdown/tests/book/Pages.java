package org.nasdanika.sdk.runtime.models.markdown.tests.book;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.models.markdown.Attributable;
import org.nasdanika.sdk.runtime.models.markdown.Attribute;
import org.nasdanika.sdk.runtime.models.markdown.FencedCodeBlock;
import org.nasdanika.sdk.runtime.models.markdown.Heading;
import org.nasdanika.sdk.runtime.models.markdown.Node;
import org.nasdanika.sdk.runtime.models.markdown.TableBody;
import org.nasdanika.sdk.runtime.models.markdown.TableRow;

/**
 * What the listings of the Markdown Model Zephyr Book ask of a page more than once.
 */
final class Pages {

	private Pages() {}

	// tag::all[]
	/** All elements of a type under an element, in the order of the text. */
	static <T extends EObject> Stream<T> all(Node node, Class<T> type) {
		Iterable<EObject> contents = node::eAllContents; // <1>
		return StreamSupport.stream(contents.spliterator(), false)
			.filter(type::isInstance)
			.map(type::cast);
	}
	// end::all[]

	// tag::title[]
	/** The text of a heading without its attributes, which are at its end. */
	static String title(Heading heading) {
		String text = heading.getText();
		int attributes = heading.getAttributesEndOffset()
			- heading.getAttributesStartOffset(); // <1>
		return text.substring(0, text.length() - attributes).strip();
	}
	// end::title[]

	// tag::attribute[]
	static Optional<String> attribute(Attributable element, String key) {
		return element.getAttributes().stream()
			.filter(attribute -> key.equals(attribute.getKey()))
			.map(Attribute::getValue)
			.findFirst();
	}
	// end::attribute[]

	// tag::rows[]
	/** The rows of the tables under an element, without their headers. */
	static List<TableRow> rows(Node node) {
		return all(node, TableBody.class)
			.flatMap(body -> all(body, TableRow.class))
			.toList();
	}
	// end::rows[]

	// tag::code[]
	/** The code in a code block, without the fences. */
	static String code(FencedCodeBlock block) {
		List<String> lines = block.getChars().lines().toList();
		return String.join("\n", lines.subList(1, lines.size() - 1));
	}
	// end::code[]

}
