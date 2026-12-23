/**
 * The accounting model at work: a synthetic household ledger, kept in many files, and Nasdanika
 * Explorer over it.
 */
module org.nasdanika.sdk.runtime.tests.accounting {

	requires transitive org.nasdanika.sdk.runtime.models.core;
	requires transitive org.nasdanika.sdk.runtime.explorer;
	requires org.eclipse.emf.ecore.xmi;
	requires org.apache.groovy.jsr223; // The engine of the formulas: resolved, so that java.scripting finds it
	requires dev.tamboui.jline_three.backend;

	exports org.nasdanika.sdk.runtime.tests.accounting;

}
