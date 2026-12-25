/**
 * Charts of the core module's chart model, written to the SVG model.
 */
// tag::module[]
module org.nasdanika.sdk.runtime.models.svg.chart {

	requires transitive org.nasdanika.sdk.runtime.models.core;
	requires transitive org.nasdanika.sdk.runtime.models.svg;

	exports org.nasdanika.sdk.runtime.models.svg.chart;

}
// end::module[]
