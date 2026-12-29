import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.common.capability.CapabilityFactory;
import org.nasdanika.sdk.runtime.common.services.ResourceSetContributor;
import org.nasdanika.sdk.runtime.models.markdown.services.MarkdownCapabilityFactory;
import org.nasdanika.sdk.runtime.models.markdown.services.MarkdownResourceSetContributor;
import org.nasdanika.sdk.runtime.models.markdown.util.MarkdownEPackageProvider;

// tag::module[]
module org.nasdanika.sdk.runtime.models.markdown {
	
	exports org.nasdanika.sdk.runtime.models.markdown;
	exports org.nasdanika.sdk.runtime.models.markdown.impl;
	exports org.nasdanika.sdk.runtime.models.markdown.resource;
	exports org.nasdanika.sdk.runtime.models.markdown.services;
	exports org.nasdanika.sdk.runtime.models.markdown.util;
	
	requires transitive org.nasdanika.sdk.runtime.common;
	requires transitive org.eclipse.emf.common;
	requires transitive org.eclipse.emf.ecore;
	requires transitive org.eclipse.emf.cdo;
	requires transitive org.eclipse.emf.cdo.common;
	requires transitive org.eclipse.net4j.util;
	requires flexmark;
	requires flexmark.util.ast;
	requires flexmark.util.data;
	requires flexmark.util.visitor;
	requires flexmark.util.sequence;
	requires flexmark.util.collection;
	requires flexmark.ext.attributes;
	requires flexmark.ext.tables;
	requires flexmark.ext.definition;
	requires flexmark.ext.gfm.tasklist;
	
	provides EPackage with MarkdownEPackageProvider;
	
	provides CapabilityFactory with MarkdownCapabilityFactory;
	
	provides ResourceSetContributor with MarkdownResourceSetContributor;
	
}
// end::module[]
