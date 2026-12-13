import org.nasdanika.sdk.runtime.tui.TamboUIKinds;
import org.nasdanika.sdk.runtime.common.capability.CapabilityFactory;

/**
 * The terminal on TamboUI: a provider of the widget module's terminal context, kinds that use what
 * TamboUI has, and screenshots. The only module of the runtime that sees TamboUI.
 */
// tag::module[]
module org.nasdanika.sdk.runtime.tui {

	requires transitive org.nasdanika.sdk.runtime.widget;
	requires transitive dev.tamboui.core;
	requires transitive dev.tamboui.widgets;

	exports org.nasdanika.sdk.runtime.tui;

	provides CapabilityFactory with TamboUIKinds;

}
// end::module[]
