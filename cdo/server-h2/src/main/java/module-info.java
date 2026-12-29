import org.nasdanika.sdk.runtime.cdo.server.DatabaseProvider;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2DatabaseProvider;

/**
 * Repositories in H2.
 */
// tag::module[]
module org.nasdanika.sdk.runtime.cdo.server.h2 {

	exports org.nasdanika.sdk.runtime.cdo.server.h2;

	requires transitive org.nasdanika.sdk.runtime.cdo.server;
	requires org.eclipse.net4j.db.h2;
	requires com.h2database;
	requires java.naming;

	provides DatabaseProvider with H2DatabaseProvider;

}
// end::module[]
