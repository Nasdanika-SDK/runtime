/**
 * React as a format of the widget module: views written against kinds are built into the JSX of a
 * component, and the React model's generator writes it as TSX. The kinds are HTML's: the context
 * turns what they build into JSX.
 */
// tag::module[]
module org.nasdanika.sdk.runtime.models.react.widgets {

	requires transitive org.nasdanika.sdk.runtime.models.html.widgets;
	requires transitive org.nasdanika.sdk.runtime.models.react;

	exports org.nasdanika.sdk.runtime.models.react.widgets;

}
// end::module[]
