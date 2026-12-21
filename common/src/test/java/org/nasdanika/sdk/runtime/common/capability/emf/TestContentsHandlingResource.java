package org.nasdanika.sdk.runtime.common.capability.emf;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EcoreFactory;
import org.eclipse.emf.ecore.resource.Resource;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.common.TypeToken;
import org.nasdanika.sdk.runtime.common.capability.CapabilityLoader;
import org.nasdanika.sdk.runtime.common.capability.ReflectiveCapabilityFactory;
import org.nasdanika.sdk.runtime.common.capability.Requirement;

/**
 * Handlers are found by the contents they declare, which may be of a generic type.
 */
class TestContentsHandlingResource {

	private static final Type LINES = new TypeToken<List<String>>() {}.getType();

	/**
	 * {@code *.packages.lines}: a package per line. The packages handler builds on the handler of
	 * lines. No method looks at the contents type, so only the declared types tell them apart.
	 */
	static class LinesFactory extends ReflectiveCapabilityFactory {

		final List<String> called = new ArrayList<>();
		final List<Type> contentsTypes = new ArrayList<>();

		LinesFactory() {
			super(MethodHandles.lookup());
		}

		@Capability
		public CompletionStage<ResourceContentsHandler<EObject[]>> packages(ResourceContentsHandler.Requirement requirement, Loader loader) {
			called.add("packages");
			if (!"packages".equals(requirement.getQualifiers()[requirement.getQualifierIndex()])) {
				return null;
			}
			CompletableFuture<List<ResourceContentsHandler<List<String>>>> lines = loader.loadAll(Requirement.of(
					new TypeToken<ResourceContentsHandler<List<String>>>() {},
					ResourceContentsHandler.createRequirement(
							requirement.getResource(),
							LINES,
							requirement.getQualifiers(),
							requirement.getQualifierIndex() - 1)));
			return lines.thenApply(handlers -> handlers.getFirst().adapt(
					names -> names.stream().map(TestContentsHandlingResource::createPackage).toArray(EObject[]::new),
					null));
		}

		@Capability
		public ResourceContentsHandler<List<String>> lines(ResourceContentsHandler.Requirement requirement) {
			called.add("lines");
			contentsTypes.add(requirement.getContentsType());
			return handler(in -> new String(in.readAllBytes(), StandardCharsets.UTF_8).lines().toList());
		}

		@Capability
		public ResourceContentsHandler<List<Integer>> lengths(ResourceContentsHandler.Requirement requirement) {
			called.add("lengths");
			return handler(in -> List.of(in.available()));
		}

	}

	interface Load<T> {

		T load(InputStream in) throws IOException;

	}

	static <T> ResourceContentsHandler<T> handler(Load<T> load) {
		return new ResourceContentsHandler<>() {

			@Override
			public Order getOrder() {
				return Order.of(0);
			}

			@Override
			public T load(InputStream inputStream, Map<?, ?> options) throws IOException {
				return load.load(inputStream);
			}

		};
	}

	static EPackage createPackage(String name) {
		EPackage ePackage = EcoreFactory.eINSTANCE.createEPackage();
		ePackage.setName(name);
		return ePackage;
	}

	private static void load(Resource resource, String text) throws IOException {
		resource.load(new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)), null);
	}

	@Test
	void handlersAreMatchedByDeclaredContents() throws Exception {
		LinesFactory factory = new LinesFactory();
		Resource resource = new ContentsHandlingResourceFactory(CapabilityLoader.of(factory), null)
				.createResource(URI.createURI("memory:/library.packages.lines"));
		load(resource, "books\nreaders");

		assertThat(resource.getContents()).extracting(e -> ((EPackage) e).getName()).containsExactly("books", "readers");
		// Twice for packages: the leftmost qualifier, library, is asked for first, and declined
		assertThat(factory.called).containsExactly("packages", "packages", "lines");
		assertThat(factory.contentsTypes).containsExactly(LINES);
	}

	@Test
	void aHandlerOfOtherContentsDoesNotAnswer() {
		Resource resource = new ContentsHandlingResourceFactory(CapabilityLoader.of(new LinesFactory()), null)
				.createResource(URI.createURI("memory:/names.lines"));
		assertThatThrownBy(() -> load(resource, "books"))
			.hasMessage("No contents handler for memory:/names.lines");
	}

	/**
	 * A requirement is a cache key, so the contents type is compared by what it describes.
	 */
	@Test
	void requirementsForEqualContentsAreEqual() {
		Resource resource = new ContentsHandlingResource(URI.createURI("memory:/names.lines"), null);
		String[] qualifiers = { "lines", "names" };
		Type sameLines = new TypeToken<List<String>>() {}.getType();
		assertThat(sameLines).isNotSameAs(LINES);

		assertThat(ResourceContentsHandler.createRequirement(resource, LINES, qualifiers, 0))
			.isEqualTo(ResourceContentsHandler.createRequirement(resource, sameLines, qualifiers, 0))
			.hasSameHashCodeAs(ResourceContentsHandler.createRequirement(resource, sameLines, qualifiers, 0))
			.isNotEqualTo(ResourceContentsHandler.createRequirement(resource, List.class, qualifiers, 0));
	}

}
