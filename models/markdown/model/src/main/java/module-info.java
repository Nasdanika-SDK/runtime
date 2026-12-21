import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.models.markdown.util.MarkdownEPackageProvider;

// tag::module[]
module org.nasdanika.sdk.runtime.models.markdown {
	
	exports org.nasdanika.sdk.runtime.models.markdown;
	exports org.nasdanika.sdk.runtime.models.markdown.impl;
	exports org.nasdanika.sdk.runtime.models.markdown.util;
	
	requires transitive org.eclipse.emf.common;
	requires transitive org.eclipse.emf.ecore;
	requires flexmark;
	requires flexmark.util.ast;
	requires flexmark.util.visitor;
	requires flexmark.util.sequence;
	requires flexmark.util.collection;
	requires flexmark.ext.attributes;
	requires flexmark.ext.tables;
	requires flexmark.ext.definition;
	requires flexmark.ext.gfm.tasklist;
	
	provides EPackage with 
		MarkdownEPackageProvider;
	
}
// end::module[]
