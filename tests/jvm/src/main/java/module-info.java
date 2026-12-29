/**
 * The JVM model at work: what Java virtual machines are made of, in a CDO repository in one file, and
 * Nasdanika Explorer over it, with its branches and its commits.
 */
module org.nasdanika.sdk.runtime.tests.jvm {

	requires transitive org.nasdanika.sdk.runtime.models.jvm;
	requires transitive org.nasdanika.sdk.runtime.explorer;
	requires transitive org.nasdanika.sdk.runtime.cdo.client;
	requires org.nasdanika.sdk.runtime.cdo.server;
	requires org.nasdanika.sdk.runtime.cdo.server.h2;
	requires org.eclipse.emf.cdo.server.db;
	requires dev.tamboui.jline_three.backend;

	exports org.nasdanika.sdk.runtime.tests.jvm;

}
