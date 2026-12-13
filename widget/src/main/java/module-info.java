import org.nasdanika.sdk.runtime.common.capability.CapabilityFactory;
import org.nasdanika.sdk.runtime.widget.markdown.MarkdownKinds;
import org.nasdanika.sdk.runtime.widget.terminal.TerminalKinds;

/**
 * One view, many formats: a view is written against kinds, such as text, a section or a table,
 * asked for by the type of the context it will be rendered into. Markdown, GitHub Flavored
 * Markdown and a neutral terminal context are in the module, since they need no dependency.
 */
// tag::module[]
module org.nasdanika.sdk.runtime.widget {

	requires transitive org.nasdanika.sdk.runtime.common;

	exports org.nasdanika.sdk.runtime.widget;
	exports org.nasdanika.sdk.runtime.widget.markdown;
	exports org.nasdanika.sdk.runtime.widget.terminal;

	// tag::provides[]
	provides CapabilityFactory with
		MarkdownKinds,
		TerminalKinds;
	// end::provides[]

}
// end::module[]
