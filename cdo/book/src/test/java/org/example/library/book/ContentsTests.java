package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.eclipse.emf.cdo.eresource.CDOResource;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.example.library.Author;
import org.example.library.Book;
import org.example.library.Library;
import org.example.library.LibraryFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.CDOContents;
import org.nasdanika.sdk.runtime.cdo.client.IsolatedResourceSet;
import org.nasdanika.sdk.runtime.cdo.client.IsolatedResourceSet.NotOpenedException;
import org.nasdanika.sdk.runtime.cdo.client.NotCommittedException;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;

/**
 * Resources as a whole: copied, replaced and deleted, with references between them.
 */
class ContentsTests {

	private static final String BRANCH = "/branch";

	private CDOServer server;
	private CDOClient client;

	/** Two libraries: a book in the second one is by the author in the first one. */
	@BeforeEach
	void open() {
		server = CDOServer.builder().repository("library", H2Databases.memory()).start();
		client = server.client("library").build();
		client.inTransaction(transaction -> {
			Author author = Shelf.fill(transaction).getAuthors().getFirst();
			Library branch = LibraryFactory.eINSTANCE.createLibrary();
			branch.getBooks().add(Shelf.book(author, "Tides", 2));
			return transaction.createResource(BRANCH).getContents().add(branch);
		});
	}

	@AfterEach
	void close() {
		client.close();
		server.close();
	}

	@Test
	void copiesOutliveTheView() {
		// tag::copy[]
		List<EObject> copies = client.inView(
				view -> CDOContents.copy(view.getResource(BRANCH).getContents()));

		Book tides = ((Library) copies.getFirst()).getBooks().getFirst();
		assertThat(tides.getTitle()).isEqualTo("Tides");
		assertThat(tides.getAuthor().eIsProxy()).isTrue(); // <1>
		// end::copy[]
	}

	private Resource copy(ResourceSet resourceSet) {
		Resource resource = resourceSet.createResource(URI.createURI("copy.xmi"));
		resource.getContents().addAll(client.inView(view -> CDOContents.copy(view.getResource(BRANCH).getContents())));
		return resource;
	}

	private List<String> titlesOfTheAuthor() {
		return client.inView(view -> Shelf.library(view).getAuthors().getFirst().getBooks().stream().map(Book::getTitle).toList());
	}

	@Test
	void bothEndsOfAReferenceAreKept() {
		assertThat(titlesOfTheAuthor()).containsExactly("Bridges", "Tunnels", "Tides");

		client.inTransaction(transaction -> {
			Resource copy = copy(transaction.getResourceSet());
			((Library) copy.getContents().getFirst()).getBooks().getFirst().setTitle("High Tides");
			assertThat(CDOContents.unresolved(copy)).isEmpty();
			CDOContents.replace(transaction.getResource(BRANCH), copy);
			return null;
		});
		assertThat(titlesOfTheAuthor()).containsExactly("Bridges", "Tunnels", "High Tides");
		assertThat(client.<String, RuntimeException>inView(view -> ((Library) view.getResource(BRANCH).getContents().getFirst())
				.getBooks().getFirst().getAuthor().getName())).isEqualTo("Ada Reed");

		client.inTransaction(transaction -> {
			CDOContents.delete(transaction.getResource(BRANCH));
			return null;
		});
		assertThat(titlesOfTheAuthor()).containsExactly("Bridges", "Tunnels");
	}

	@Test
	void whatOthersReferToIsNotDeleted() {
		client.inTransaction(transaction -> {
			Library branch = (Library) transaction.getResource(BRANCH).getContents().getFirst();
			Shelf.library(transaction).setFeatured(branch.getBooks().getFirst());
			return null;
		});

		// tag::integrity[]
		assertThatThrownBy(() -> client.inTransaction(transaction -> {
			CDOContents.delete(transaction.getResource(BRANCH));
			return null;
		})).isInstanceOf(NotCommittedException.class).hasMessageContaining("featured"); // <1>
		// end::integrity[]

		assertThat(client.<Boolean, RuntimeException>inView(view -> view.hasResource(BRANCH))).isTrue();
	}

	@Test
	void notEveryPathIsAPath() {
		for (String path: List.of("C:/library", "/library?", "/library#1", "/", "")) {
			assertThatThrownBy(() -> client.inTransaction(transaction -> CDOContents.getOrCreate(transaction, path)))
					.isInstanceOf(IllegalArgumentException.class);
		}
		client.inTransaction(transaction -> CDOContents.getOrCreate(transaction, "/branch:north").getContents()
				.add(Shelf.create()));
		client.inTransaction(transaction -> CDOContents.getOrCreate(transaction, "city/library").getContents()
				.add(LibraryFactory.eINSTANCE.createLibrary()));
		List<String> paths = client.inView(view -> CDOContents.resources(view).stream().map(CDOResource::getPath).toList());
		assertThat(paths).containsExactly(BRANCH, "/branch:north", "/city/library", Shelf.PATH);
	}

	@Test
	void anIsolatedResourceSetOpensNothingElse() {
		ResourceSet resourceSet = IsolatedResourceSet.create();
		URI file = URI.createURI("file:///nothing.xmi");
		assertThatThrownBy(() -> resourceSet.getResource(file, true)).isInstanceOf(NotOpenedException.class);
		assertThatThrownBy(() -> resourceSet.getURIConverter().createInputStream(file)).hasMessageContaining("not opened");
	}

}
