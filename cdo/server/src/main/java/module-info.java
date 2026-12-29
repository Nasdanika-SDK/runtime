import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.cdo.server.DatabaseProvider;

/**
 * A CDO server. A module with a database, such as server.h2, provides it as a service.
 */
// tag::module[]
module org.nasdanika.sdk.runtime.cdo.server {

	exports org.nasdanika.sdk.runtime.cdo.server;

	requires transitive org.nasdanika.sdk.runtime.cdo.client;
	requires transitive java.sql;
	requires transitive org.eclipse.emf.cdo.server;
	requires transitive org.eclipse.net4j.db;
	requires org.eclipse.emf.cdo.server.db;
	requires org.eclipse.emf.cdo.server.net4j;
	requires org.eclipse.net4j.tcp;

	uses DatabaseProvider;
	uses EPackage;

}
// end::module[]
