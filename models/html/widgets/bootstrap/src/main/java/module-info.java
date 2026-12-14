import org.nasdanika.sdk.runtime.common.capability.CapabilityFactory;
import org.nasdanika.sdk.runtime.models.html.bootstrap.widgets.BootstrapKinds;

/**
 * Bootstrap as a format of the widget module: the kinds of HTML, and the kinds Bootstrap does
 * better, built into the Bootstrap model.
 */
// tag::module[]
module org.nasdanika.sdk.runtime.models.html.bootstrap.widgets {

	requires transitive org.nasdanika.sdk.runtime.models.html.widgets;
	requires transitive org.nasdanika.sdk.runtime.models.html.bootstrap;

	exports org.nasdanika.sdk.runtime.models.html.bootstrap.widgets;

	provides CapabilityFactory with BootstrapKinds;

}
// end::module[]
