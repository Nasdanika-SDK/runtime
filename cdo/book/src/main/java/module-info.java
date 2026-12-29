import org.eclipse.emf.ecore.EPackage;
import org.example.library.LibraryPackageProvider;
import org.example.library.cli.LendCommand;
import org.nasdanika.sdk.runtime.common.capability.CapabilityFactory;

// tag::module[]
module org.example.library {

	exports org.example.library;
	exports org.example.library.impl;
	exports org.example.library.util;

	requires transitive org.eclipse.emf.common;
	requires transitive org.eclipse.emf.ecore;
	requires transitive org.eclipse.emf.cdo; // <1>
	requires transitive org.eclipse.emf.cdo.common;
	requires transitive org.eclipse.net4j.util;

	requires org.nasdanika.sdk.runtime.cdo.server.h2; // <2>

	provides EPackage with LibraryPackageProvider; // <3>
	// end::module[]

	// tag::command[]
	requires org.nasdanika.sdk.runtime.cdo.server.cli;
	requires org.nasdanika.sdk.runtime.emf.json;

	opens org.example.library.cli;

	provides CapabilityFactory with LendCommand.Factory;
	// end::command[]

	// tag::module[]

}
// end::module[]
