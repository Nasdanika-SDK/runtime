import org.nasdanika.sdk.runtime.common.capability.CapabilityFactory;
import org.nasdanika.sdk.runtime.models.react.bootstrap.widgets.ReactBootstrapKinds;

/**
 * React Bootstrap as a format of the widget module: the kinds of HTML in JSX, and the kinds React
 * Bootstrap does better, built from its components.
 */
// tag::module[]
module org.nasdanika.sdk.runtime.models.react.bootstrap.widgets {

	requires transitive org.nasdanika.sdk.runtime.models.react.widgets;
	requires transitive org.nasdanika.sdk.runtime.models.react.bootstrap;

	exports org.nasdanika.sdk.runtime.models.react.bootstrap.widgets;

	provides CapabilityFactory with ReactBootstrapKinds;

}
// end::module[]
