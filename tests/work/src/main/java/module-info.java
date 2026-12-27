/**
 * The work model at work: a made-up software project with its work breakdown structure, its plan,
 * who does what, and what it takes, and Nasdanika Explorer over it. And a real one beside it: how
 * the runtime is released, as a flow, and its next release.
 */
module org.nasdanika.sdk.runtime.tests.work {

	requires transitive org.nasdanika.sdk.runtime.models.core;
	requires transitive org.nasdanika.sdk.runtime.explorer;
	requires org.eclipse.emf.ecore.xmi;
	requires dev.tamboui.jline_three.backend;

	exports org.nasdanika.sdk.runtime.tests.work;

}
