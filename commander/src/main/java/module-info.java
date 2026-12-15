/**
 * Nasdanika Commander: two panels over volumes, with the classic keys, in a terminal.
 */
module org.nasdanika.sdk.runtime.commander {

	requires transitive org.nasdanika.sdk.runtime.tui;
	requires transitive org.nasdanika.sdk.runtime.volume;
	requires transitive dev.tamboui.tui;
	requires dev.tamboui.jline_three.backend;

	exports org.nasdanika.sdk.runtime.commander;

}
