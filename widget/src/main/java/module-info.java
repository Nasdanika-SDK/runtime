import org.nasdanika.sdk.runtime.common.capability.CapabilityFactory;
import org.nasdanika.sdk.runtime.widget.markdown.MarkdownKinds;
import org.nasdanika.sdk.runtime.widget.terminal.TerminalKinds;

/**
 * A candidate runtime module: {@code org.nasdanika.sdk.runtime.widget} once it graduates.
 */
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
