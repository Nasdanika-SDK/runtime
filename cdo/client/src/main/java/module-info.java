import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.cdo.client.CDOSessionInitializer;
import org.nasdanika.sdk.runtime.cdo.client.EPackageInitializer;

/**
 * Sessions, views and transactions of CDO repositories. CDO's jars are automatic modules. The jars of
 * the Eclipse platform that they need, equinox.common, equinox.registry and osgi, have to be on the
 * class path, because two of them have classes of the same package. So none of them is required here.
 */
// tag::module[]
module org.nasdanika.sdk.runtime.cdo.client {

	exports org.nasdanika.sdk.runtime.cdo.client;
	exports org.nasdanika.sdk.runtime.cdo.client.telemetry;

	requires transitive org.nasdanika.sdk.runtime.common;
	requires transitive io.opentelemetry.api;
	requires transitive io.opentelemetry.context;
	requires transitive org.eclipse.emf.common;
	requires transitive org.eclipse.emf.ecore;
	requires transitive org.eclipse.emf.cdo;
	requires transitive org.eclipse.emf.cdo.common;
	requires transitive org.eclipse.emf.cdo.net4j;
	requires transitive org.eclipse.net4j;
	requires transitive org.eclipse.net4j.util;
	requires org.eclipse.net4j.jvm;
	requires org.eclipse.net4j.tcp;

	uses EPackage;
	uses CDOSessionInitializer;

	provides CDOSessionInitializer with EPackageInitializer;

}
// end::module[]
