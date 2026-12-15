/**
 * Nasdanika Explorer: a tree over a generic volume and a view of what is selected in it, made of
 * the widget module's kinds, in a terminal.
 */
module org.nasdanika.sdk.runtime.explorer {

	requires transitive org.nasdanika.sdk.runtime.tui;
	requires transitive org.nasdanika.sdk.runtime.volume;
	requires transitive dev.tamboui.tui;
	requires dev.tamboui.jline_three.backend;

	exports org.nasdanika.sdk.runtime.explorer;
	exports org.nasdanika.sdk.runtime.explorer.jvm;

}
