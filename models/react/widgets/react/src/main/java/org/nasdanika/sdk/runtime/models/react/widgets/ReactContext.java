package org.nasdanika.sdk.runtime.models.react.widgets;

import java.util.Objects;
import java.util.function.BiConsumer;

import org.nasdanika.sdk.runtime.models.html.Container;
import org.nasdanika.sdk.runtime.models.html.Element;
import org.nasdanika.sdk.runtime.models.html.HtmlFactory;
import org.nasdanika.sdk.runtime.models.html.Markup;
import org.nasdanika.sdk.runtime.models.html.Node;
import org.nasdanika.sdk.runtime.models.html.widgets.HtmlContext;
import org.nasdanika.sdk.runtime.models.react.Intrinsic;
import org.nasdanika.sdk.runtime.models.react.JsxContainer;
import org.nasdanika.sdk.runtime.models.react.JsxContent;
import org.nasdanika.sdk.runtime.models.react.JsxNode;
import org.nasdanika.sdk.runtime.models.react.JsxText;
import org.nasdanika.sdk.runtime.models.react.ReactFactory;

import io.opentelemetry.api.logs.Severity;

/**
 * Where the JSX of a React component is built: the children of a JSX container, such as the
 * fragment a component renders, or an HTML container inside an intrinsic element.
 *
 * <p>
 * Every kind of HTML serves this context, and what it builds is turned into JSX as it is added:
 * an element becomes an intrinsic element, text becomes JSX text, and raw HTML becomes the inner
 * HTML of an element of its own, since that is the only place JSX takes it. Inside an intrinsic
 * element the HTML stays HTML, which the React model's generator writes as JSX. A kind written for
 * a component library adds JSX nodes with {@link #addJsx(JsxNode)}, inside HTML too.
 */
// tag::context[]
public class ReactContext extends HtmlContext {

	private final JsxContainer jsx;

	/**
	 * A context for the children of a JSX container: block mode, with top-level sections at
	 * heading level 1.
	 */
	public ReactContext(JsxContainer container) {
		this(container, 1, Mode.BLOCK, null);
	}

	public ReactContext(
			JsxContainer container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		super(level, mode, diagnostics);
		this.jsx = Objects.requireNonNull(container, "container");
	}

	/**
	 * A context for an HTML container inside an intrinsic element.
	 */
	public ReactContext(
			Container container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		super(container, level, mode, diagnostics);
		this.jsx = null;
	}
	// end::context[]

	@Override
	protected ReactContext derive(
			Container container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		return new ReactContext(container, level, mode, diagnostics);
	}

	/**
	 * Creates a derived context for a JSX container. Subclasses override it to return their own
	 * class.
	 */
	protected ReactContext derive(
			JsxContainer container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		return new ReactContext(container, level, mode, diagnostics);
	}

	/**
	 * @return Where JSX nodes are added, or null if the context builds into an HTML container
	 */
	public JsxContainer getJsxContainer() {
		return jsx;
	}

	@Override
	public ReactContext into(Container container, Mode mode) {
		return (ReactContext) super.into(container, mode);
	}

	@Override
	public ReactContext nested(Container container) {
		return (ReactContext) super.nested(container);
	}

	/**
	 * A context that builds into a JSX container at the same heading level, such as the header
	 * of a component.
	 */
	public ReactContext into(JsxContainer container, Mode mode) {
		return derive(container, getLevel(), mode, getDiagnostics());
	}

	/**
	 * A context one heading level down, building blocks into a JSX container: for the body of a
	 * section.
	 */
	public ReactContext nested(JsxContainer container) {
		return derive(container, getLevel() + 1, Mode.BLOCK, getDiagnostics());
	}

	/**
	 * Adds an HTML node: to the HTML container, or as JSX to the JSX container.
	 */
	// tag::add[]
	@Override
	public <N extends Node> N add(N node) {
		Node placed = node;
		if (node instanceof Markup) {
			var element = getMode() == Mode.BLOCK ? HTML.createDiv() : HTML.createSpan();
			element.getContents().add(node); // <1>
			placed = element;
		}
		if (jsx == null) {
			super.add(placed); // <2>
		} else {
			jsx.getChildren().add(jsx(placed)); // <3>
		}
		return node;
	}
	// end::add[]

	/**
	 * Adds a JSX node, such as a component of a library, as a block.
	 *
	 * @return The node
	 */
	public <J extends JsxNode> J addJsx(J node) {
		add(content(node));
		return node;
	}

	/**
	 * Adds a JSX node as content within a line. In block mode it is put in a paragraph of its own.
	 *
	 * @return The node
	 */
	public <J extends JsxNode> J addJsxInline(J node) {
		addInline(content(node));
		return node;
	}

	private static final HtmlFactory HTML = HtmlFactory.eINSTANCE;

	private static final ReactFactory REACT = ReactFactory.eINSTANCE;

	/** JSX in an HTML container. */
	private static JsxContent content(JsxNode node) {
		JsxContent content = REACT.createJsxContent();
		content.setNode(node);
		return content;
	}

	/**
	 * An HTML node as a JSX node.
	 */
	// tag::jsx[]
	protected JsxNode jsx(Node node) {
		return switch (node) {
			case JsxContent content -> content.getNode(); // <1>
			case org.nasdanika.sdk.runtime.models.html.Text text -> {
				JsxText jsxText = REACT.createJsxText(); // <2>
				jsxText.setText(text.getContent());
				yield jsxText;
			}
			case Element element -> {
				Intrinsic intrinsic = REACT.createIntrinsic(); // <3>
				intrinsic.setElement(element);
				yield intrinsic;
			}
			default -> throw new IllegalArgumentException(
					"Not a child of JSX: " + node.eClass().getName());
		};
	}
	// end::jsx[]

}
