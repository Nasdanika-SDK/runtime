package org.nasdanika.sdk.runtime.models.html.widgets;

import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;

import org.nasdanika.sdk.runtime.models.html.Container;
import org.nasdanika.sdk.runtime.models.html.HtmlFactory;
import org.nasdanika.sdk.runtime.models.html.Node;
import org.nasdanika.sdk.runtime.models.html.Paragraph;
import org.nasdanika.sdk.runtime.widget.RenderContext;

import io.opentelemetry.api.logs.Severity;

/**
 * Where HTML is built: a container of the HTML model, such as the body of a document, a section or
 * a table cell. Widgets add nodes to it and give back the node they added, which a view can refine
 * with a class, an id or an attribute. What is built is written as text by the HTML model's
 * generator, or used further, in a Bootstrap page or in a React component.
 *
 * <p>
 * The context knows how deep it is in sections, and whether it builds blocks or content within a
 * line. Nested widgets render into derived contexts: one level down for the body of a section
 * ({@link #nested(Container)}), or into another container ({@link #into(Container, Mode)}), as a
 * list places its items into list items. Derived contexts are of the same class as the context
 * they come from, so a widget written for a subclass keeps finding it.
 *
 * <p>
 * Plain text is escaped by the generator, and HTML is never parsed out of a value. A link leads
 * only where it is safe to go: see {@link #isSafe(String)}.
 */
// tag::context[]
public class HtmlContext implements RenderContext {

	/** What the context's container holds. */
	public enum Mode {

		/** Flow content: a page, the body of a section. Text is put in a paragraph. */
		BLOCK,

		/** Content within a line: a heading, a link's label, a list item, a table cell. */
		INLINE

	}

	private final Container container;
	private final int level;
	private final Mode mode;
	private final BiConsumer<Severity, String> diagnostics;
	// end::context[]

	/**
	 * A context for a page or a part of one: block mode, with top-level sections at heading level 1.
	 */
	public HtmlContext(Container container) {
		this(container, 1, Mode.BLOCK, null);
	}

	/**
	 * @param level The heading level of a section rendered into this context
	 * @param diagnostics Receives diagnostics. Null to report them as log records in the current span
	 */
	public HtmlContext(
			Container container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		this(level, mode, diagnostics, Objects.requireNonNull(container, "container"));
	}

	/**
	 * For a subclass that builds into something other than an HTML container, such as the
	 * children of a JSX element. It overrides {@link #add(Node)}.
	 */
	protected HtmlContext(int level, Mode mode, BiConsumer<Severity, String> diagnostics) {
		this(level, mode, diagnostics, null);
	}

	private HtmlContext(
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics,
			Container container) {
		this.container = container;
		this.level = level;
		this.mode = Objects.requireNonNull(mode, "mode");
		this.diagnostics = diagnostics;
	}

	/**
	 * Creates a derived context. Subclasses override it to return their own class.
	 */
	protected HtmlContext derive(
			Container container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		return new HtmlContext(container, level, mode, diagnostics);
	}

	/**
	 * @return Where nodes are added, or null if the context builds into something else
	 */
	public Container getContainer() {
		return container;
	}

	public int getLevel() {
		return level;
	}

	public Mode getMode() {
		return mode;
	}

	protected BiConsumer<Severity, String> getDiagnostics() {
		return diagnostics;
	}

	/**
	 * A context that builds into another container at the same heading level: a list item, a cell,
	 * a heading, a link.
	 */
	public HtmlContext into(Container container, Mode mode) {
		return derive(container, level, mode, diagnostics);
	}

	/**
	 * A context one heading level down, building blocks into the container: for the body of a
	 * section.
	 */
	public HtmlContext nested(Container container) {
		return derive(container, level + 1, Mode.BLOCK, diagnostics);
	}

	/**
	 * Adds a node where this context builds.
	 *
	 * @return The node
	 */
	public <N extends Node> N add(N node) {
		container.getContents().add(node);
		return node;
	}

	/**
	 * Adds content within a line, such as text, a link or a badge. In block mode it is put in a
	 * paragraph of its own.
	 *
	 * @return The node, not the paragraph
	 */
	// tag::inline[]
	public <N extends Node> N addInline(N node) {
		if (mode == Mode.BLOCK) {
			Paragraph paragraph = add(HtmlFactory.eINSTANCE.createParagraph());
			paragraph.getContents().add(node);
			return node;
		}
		return add(node);
	}
	// end::inline[]

	private static final Set<String> SAFE_SCHEMES = Set.of("http", "https", "mailto", "tel");

	/**
	 * Whether a link may lead to a target. A relative reference may, and so may a URL with a
	 * scheme of {@code http}, {@code https}, {@code mailto} or {@code tel}. Other schemes, such as
	 * {@code javascript} and {@code data}, run or carry content of their own, and a target with a
	 * control character in it may be read differently by a browser. Subclasses can allow more.
	 */
	// tag::safe[]
	public boolean isSafe(String target) {
		String trimmed = target.strip();
		if (trimmed.chars().anyMatch(Character::isISOControl)) {
			return false; // <1>
		}
		int colon = trimmed.indexOf(':');
		if (colon == -1) {
			return true; // <2>
		}
		String scheme = trimmed.substring(0, colon);
		if (scheme.contains("/") || scheme.contains("?") || scheme.contains("#")) {
			return true; // <3>
		}
		return SAFE_SCHEMES.contains(scheme.toLowerCase(Locale.ROOT)); // <4>
	}
	// end::safe[]

	@Override
	public void diagnostic(Severity severity, String message) {
		if (diagnostics == null) {
			RenderContext.super.diagnostic(severity, message);
		} else {
			diagnostics.accept(severity, message);
		}
	}

}
