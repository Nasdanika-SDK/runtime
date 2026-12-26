/**
 * What makes documents of the document model of the core module, and what writes them.
 * The Flexmark jars are automatic modules.
 */
module org.nasdanika.sdk.runtime.models.document {

	exports org.nasdanika.sdk.runtime.models.document.asciidoc;
	exports org.nasdanika.sdk.runtime.models.document.ecore;

	requires transitive org.nasdanika.sdk.runtime.models.core;
	requires transitive org.nasdanika.sdk.runtime.models.svg.chart;
	requires transitive org.eclipse.emf.ecore;
	requires org.eclipse.emf.common;
	requires flexmark;
	requires flexmark.util.ast;
	requires flexmark.util.collection;
	requires flexmark.util.data;
	requires flexmark.util.sequence;
	requires flexmark.ext.tables;
	requires flexmark.ext.definition;
	requires flexmark.ext.gfm.tasklist;

}
