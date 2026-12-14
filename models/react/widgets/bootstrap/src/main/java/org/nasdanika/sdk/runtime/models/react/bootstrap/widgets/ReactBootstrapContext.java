package org.nasdanika.sdk.runtime.models.react.bootstrap.widgets;

import java.util.Locale;
import java.util.function.BiConsumer;

import org.nasdanika.sdk.runtime.models.html.Container;
import org.nasdanika.sdk.runtime.models.react.JsxContainer;
import org.nasdanika.sdk.runtime.models.react.bootstrap.Variant;
import org.nasdanika.sdk.runtime.models.react.widgets.ReactContext;

import io.opentelemetry.api.logs.Severity;

/**
 * Where the JSX of a component that uses React Bootstrap is built. Every kind of HTML serves it, as
 * it serves any React context, and the kinds React Bootstrap does better are provided for it: a
 * badge in its logical color, a section as a card, and a table, each a component of React
 * Bootstrap.
 */
// tag::context[]
public class ReactBootstrapContext extends ReactContext {

	public ReactBootstrapContext(JsxContainer container) {
		super(container);
	}
	// end::context[]

	public ReactBootstrapContext(
			JsxContainer container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		super(container, level, mode, diagnostics);
	}

	public ReactBootstrapContext(
			Container container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		super(container, level, mode, diagnostics);
	}

	@Override
	protected ReactBootstrapContext derive(
			Container container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		return new ReactBootstrapContext(container, level, mode, diagnostics);
	}

	@Override
	protected ReactBootstrapContext derive(
			JsxContainer container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		return new ReactBootstrapContext(container, level, mode, diagnostics);
	}

	@Override
	public ReactBootstrapContext into(Container container, Mode mode) {
		return (ReactBootstrapContext) super.into(container, mode);
	}

	@Override
	public ReactBootstrapContext nested(Container container) {
		return (ReactBootstrapContext) super.nested(container);
	}

	@Override
	public ReactBootstrapContext into(JsxContainer container, Mode mode) {
		return (ReactBootstrapContext) super.into(container, mode);
	}

	@Override
	public ReactBootstrapContext nested(JsxContainer container) {
		return (ReactBootstrapContext) super.nested(container);
	}

	/**
	 * React Bootstrap's theme color for a logical color. The logical colors have Bootstrap's names.
	 */
	public static Variant variant(org.nasdanika.sdk.runtime.widget.Variant variant) {
		return Variant.get(variant.name().toLowerCase(Locale.ROOT));
	}

}
