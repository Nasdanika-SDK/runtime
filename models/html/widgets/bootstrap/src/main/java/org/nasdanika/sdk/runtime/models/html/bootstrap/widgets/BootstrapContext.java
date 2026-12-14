package org.nasdanika.sdk.runtime.models.html.bootstrap.widgets;

import java.util.Locale;
import java.util.function.BiConsumer;

import org.nasdanika.sdk.runtime.models.html.Container;
import org.nasdanika.sdk.runtime.models.html.bootstrap.Variant;
import org.nasdanika.sdk.runtime.models.html.widgets.HtmlContext;

import io.opentelemetry.api.logs.Severity;

/**
 * Where a Bootstrap page is built: an HTML context whose kinds may use the Bootstrap model. Every
 * kind of HTML serves it, and the kinds Bootstrap does better are provided for it: a badge in its
 * logical color, a section as a card, and a table styled by Bootstrap.
 *
 * <p>
 * What is built is written with the Bootstrap model's structure:
 * {@code new Generator(new BootstrapStructure())}.
 */
// tag::context[]
public class BootstrapContext extends HtmlContext {

	public BootstrapContext(Container container) {
		super(container);
	}

	public BootstrapContext(
			Container container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		super(container, level, mode, diagnostics);
	}

	@Override
	protected BootstrapContext derive(
			Container container,
			int level,
			Mode mode,
			BiConsumer<Severity, String> diagnostics) {
		return new BootstrapContext(container, level, mode, diagnostics);
	}
	// end::context[]

	@Override
	public BootstrapContext into(Container container, Mode mode) {
		return (BootstrapContext) super.into(container, mode);
	}

	@Override
	public BootstrapContext nested(Container container) {
		return (BootstrapContext) super.nested(container);
	}

	/**
	 * Bootstrap's theme color for a logical color. The logical colors have Bootstrap's names.
	 */
	// tag::variant[]
	public static Variant variant(org.nasdanika.sdk.runtime.widget.Variant variant) {
		return Variant.get(variant.name().toLowerCase(Locale.ROOT));
	}
	// end::variant[]

}
