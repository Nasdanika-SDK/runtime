package org.nasdanika.sdk.runtime.models.markdown.services;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Type;

import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.common.capability.ReflectiveCapabilityFactory;
import org.nasdanika.sdk.runtime.common.capability.emf.ResourceContentsHandler;
import org.nasdanika.sdk.runtime.models.markdown.Document;
import org.nasdanika.sdk.runtime.models.markdown.resource.MarkdownResourceContentsHandler;

/**
 * Offers {@link MarkdownResourceContentsHandler} for resources whose name has an {@code md}
 * qualifier at the position being resolved, the last one: {@code readme.md}.
 *
 * <p>
 * A handler for a qualifier to the left, such as {@code glossary} in {@code library.glossary.md},
 * wins for the names that have it, and builds on this one by requiring a handler of
 * {@link Document}. Without such a handler the file is loaded as Markdown.
 */
public class MarkdownCapabilityFactory extends ReflectiveCapabilityFactory {

	public static final String QUALIFIER = "md";

	public MarkdownCapabilityFactory() {
		super(MethodHandles.lookup());
	}

	/**
	 * For resources: the document is the contents.
	 */
	@Capability
	public ResourceContentsHandler<EObject[]> contents(ResourceContentsHandler.Requirement requirement) {
		return isFor(requirement, EObject[].class) ? new MarkdownResourceContentsHandler().adaptToEObjectArrayContentsHandler() : null;
	}

	/**
	 * For handlers that build on Markdown.
	 */
	@Capability
	public ResourceContentsHandler<Document> document(ResourceContentsHandler.Requirement requirement) {
		return isFor(requirement, Document.class) ? new MarkdownResourceContentsHandler() : null;
	}

	private static boolean isFor(ResourceContentsHandler.Requirement requirement, Type contentsType) {
		return contentsType.equals(requirement.getContentsType())
				&& requirement.getQualifierIndex() == 0
				&& QUALIFIER.equalsIgnoreCase(requirement.getQualifiers()[0]);
	}

}
