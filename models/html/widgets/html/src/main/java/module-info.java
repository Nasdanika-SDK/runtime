import org.nasdanika.sdk.runtime.common.capability.CapabilityFactory;
import org.nasdanika.sdk.runtime.models.html.widgets.HtmlKinds;

/**
 * HTML as a format of the widget module: views written against kinds are built into the HTML
 * model, and the model's generator writes them as HTML.
 */
// tag::module[]
module org.nasdanika.sdk.runtime.models.html.widgets {

	requires transitive org.nasdanika.sdk.runtime.widget;
	requires transitive org.nasdanika.sdk.runtime.models.html;

	exports org.nasdanika.sdk.runtime.models.html.widgets;

	provides CapabilityFactory with HtmlKinds;

}
// end::module[]
