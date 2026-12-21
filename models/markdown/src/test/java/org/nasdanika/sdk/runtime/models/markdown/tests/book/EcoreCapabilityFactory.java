package org.nasdanika.sdk.runtime.models.markdown.tests.book;

import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Flow;

import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.common.TypeToken;
import org.nasdanika.sdk.runtime.common.capability.ReflectiveCapabilityFactory;
import org.nasdanika.sdk.runtime.common.capability.Requirement;
import org.nasdanika.sdk.runtime.common.capability.emf.ResourceContentsHandler;
import org.nasdanika.sdk.runtime.common.flow.Flows;
import org.nasdanika.sdk.runtime.models.markdown.Document;

// tag::factory[]
/**
 * Contents handlers for pages with the {@code ecore} qualifier: {@code library.ecore.md}.
 */
public class EcoreCapabilityFactory extends ReflectiveCapabilityFactory {

	public EcoreCapabilityFactory() {
		super(MethodHandles.lookup());
	}

	@Capability
	public Flow.Publisher<ResourceContentsHandler<EObject[]>> ecore(
			ResourceContentsHandler.Requirement requirement, // <1>
			Loader loader) {

		int index = requirement.getQualifierIndex();
		if (!EObject[].class.equals(requirement.getContentsType())
				|| index == 0
				|| !"ecore".equals(requirement.getQualifiers()[index])) { // <2>
			return null;
		}

		ResourceContentsHandler.Requirement page = ResourceContentsHandler.createRequirement(
				requirement.getResource(),
				Document.class, // <3>
				requirement.getQualifiers(),
				index - 1); // <4>
		CompletableFuture<List<ResourceContentsHandler<Document>>> sources =
				loader.loadAll(Requirement.of(
						new TypeToken<ResourceContentsHandler<Document>>() {}, page));

		CompletableFuture<List<ResourceContentsHandler<EObject[]>>> handlers = sources
				.thenApply(list -> list
					.stream()
					.<ResourceContentsHandler<EObject[]>>map(EcoreContentsHandler::new) // <5>
					.toList());
		return Flows.concatMap(Flows.fromFuture(handlers), Flows::fromIterable);
	}

}
// end::factory[]
