package org.nasdanika.sdk.runtime.drawio.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;

import org.eclipse.emf.common.util.URI;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.drawio.Document;
import org.nasdanika.sdk.runtime.drawio.Document.Context;
import org.nasdanika.sdk.runtime.drawio.Element;
import org.nasdanika.sdk.runtime.drawio.LinkTarget;
import org.nasdanika.sdk.runtime.drawio.ModelElement;
import org.nasdanika.sdk.runtime.drawio.Node;
import org.nasdanika.sdk.runtime.drawio.Page;
import org.nasdanika.sdk.runtime.drawio.util.ConfigurationException;

public class TestLinkTargets {
	
	// --- Page links ---
		
	@Test 
	public void testInternalPageLink() throws Exception {
		Document document = Document.load(getClass().getResource("links.drawio"));
		Optional<Node> linkToPage2 = document
				.stream(null).
				filter(Node.class::isInstance)
				.map(Node.class::cast)
				.filter(n -> "Link to Page 2".equals(n.getLabel()))
				.findFirst();
		
		assertTrue(linkToPage2.isPresent());		
		Page linkedPage = (Page) linkToPage2.get().getLinkTarget();
		assertThat(linkedPage).isNotNull();
		assertThat(linkedPage.getName()).isEqualTo("Page 2");
		assertTrue(document == linkedPage.getDocument());
	}
	
	@Test 
	public void testExternalPageLink() throws Exception {
		Document document = Document.load(getClass().getResource("links.drawio"));
		Optional<Node> linkToPage = document
				.stream(null)
				.filter(Node.class::isInstance)
				.map(Node.class::cast)
				.filter(n -> "Link to compressed second page".equals(n.getLabel()))
				.findFirst();
		
		assertTrue(linkToPage.isPresent());		
		Page linkedPage = (Page) linkToPage.get().getLinkTarget();
		assertThat(linkedPage).isNotNull();
		assertThat(linkedPage.getName()).isEqualTo("Page 2");
		URI linkedDocURI = linkedPage.getDocument().getURI();
		assertEquals("compressed.drawio", linkedDocURI.lastSegment());
	}
	
	@Test 
	public void testDocumentFirstPageLink() throws Exception {
		Document document = Document.load(getClass().getResource("links.drawio"));
		Optional<Node> linkToPage = document
				.stream(null)
				.filter(Node.class::isInstance)
				.map(Node.class::cast)
				.filter(n -> "Link to compressed first page".equals(n.getLabel()))
				.findFirst();
		assertTrue(linkToPage.isPresent());		
		Page linkedPage = (Page) ((Node) linkToPage.get()).getLinkTarget();
		assertThat(linkedPage).isNotNull();
		assertThat(linkedPage.getName()).isEqualTo("Page-1");
		assertEquals("compressed.drawio", linkedPage.getDocument().getURI().lastSegment());
	}
			
	@Test 
	public void testLinkedPagesTraversal() throws Exception {
		Document document = Document.load(getClass().getResource("links.drawio"));
		Consumer<Element<?>> visitor = e -> {
			if (e instanceof ModelElement) {
//				System.out.println(((ModelElement) e).getLabel());
			} else if (e instanceof Page) {
				Page page = (Page) e;
				System.out.println(page.getName() + " " + page.getId() + " " + page.getDocument().getURI());				
			}
		};
		
		document.accept(visitor, null);
		System.out.println("===");
		document.accept(org.nasdanika.sdk.runtime.drawio.util.Util.withLinkTargets(visitor, null), null);
	}
	
	// --- Element links ---
	
	@Test 
	public void testSamePageElementLink() throws Exception {
		Document document = Document.load(getClass().getResource("links.drawio"));
		Optional<Node> linkSource = document
				.stream(null)
				.filter(Node.class::isInstance)
				.map(Node.class::cast)
				.filter(n -> "Link to Linked on this page".equals(n.getLabel()))
				.findFirst();
		
		assertTrue(linkSource.isPresent());		
		LinkTarget<?> linkTarget = linkSource.get().getLinkTarget();
		assertNotNull(linkTarget);
		assertEquals("Linked", ((Node) linkTarget).getLabel());
		assertTrue(linkSource.get().getModel().getPage() == ((Node) linkTarget).getModel().getPage());
	}
		
	@Test 
	public void testInternalElementLink() throws Exception {
		Document document = Document.load(getClass().getResource("links.drawio"));
		Optional<Node> linkSource = document
				.stream(null)
				.filter(Node.class::isInstance)
				.map(Node.class::cast)
				.filter(n -> "Link to Linked on Page 2".equals(n.getLabel()))
				.findFirst();
		
		assertTrue(linkSource.isPresent());		
		LinkTarget<?> linkTarget = linkSource.get().getLinkTarget();
		assertNotNull(linkTarget);
		Node targetNode = (Node) linkTarget;
		assertEquals("Linked", targetNode.getLabel());
		assertEquals("Page 2", targetNode.getModel().getPage().getName());
		assertTrue(linkSource.get().getModel().getPage().getDocument() == targetNode.getModel().getPage().getDocument());
	}
		
	@Test 
	public void testExternalElementLink() throws Exception {
		Document document = Document.load(getClass().getResource("links.drawio"));
		Optional<Node> linkSource = document
				.stream(null)
				.filter(Node.class::isInstance)
				.map(Node.class::cast)
				.filter(n -> "Link to linked on compressed second page".equals(n.getLabel()))
				.findFirst();
		
		assertTrue(linkSource.isPresent());		
		LinkTarget<?> linkTarget = linkSource.get().getLinkTarget();
		assertNotNull(linkTarget);
		Node targetNode = (Node) linkTarget;
		assertEquals("Linked", targetNode.getLabel());
		assertEquals("Page 2", targetNode.getModel().getPage().getName());
		Document targetDocument = targetNode.getModel().getPage().getDocument();
		assertTrue(linkSource.get().getModel().getPage().getDocument() != targetDocument);						
		assertEquals("compressed.drawio", targetDocument.getURI().lastSegment());
		
		// Linking back to make sure that back document is the same as the source document
		
		Optional<Node> backLinkSource = targetDocument
				.getPages()
				.get(0)
				.stream(null)
				.filter(Node.class::isInstance)
				.map(Node.class::cast)
				.filter(n -> "Link to Linked on linked Page 2".equals(n.getLabel()))
				.findFirst();
		
		assertTrue(backLinkSource.isPresent());		
		LinkTarget<?> backLinkTarget = backLinkSource.get().getLinkTarget();
		assertNotNull(backLinkTarget);
		Node backLinkTargetNode = (Node) backLinkTarget;
		assertEquals("Linked", backLinkTargetNode.getLabel());
		assertEquals("Page 2", backLinkTargetNode.getModel().getPage().getName());
		Document backLinkTargetDocument = backLinkTargetNode.getModel().getPage().getDocument();
		assertTrue(backLinkSource.get().getModel().getPage().getDocument() != backLinkTargetDocument);						
		assertEquals("links.drawio", backLinkTargetDocument.getURI().lastSegment());
		assertEquals(document.getURI(), backLinkTargetDocument.getURI());								
		assertTrue(document == backLinkTargetDocument);								
	}
	
	
	// TODO - link back
	
	// -SEOLJj5ORxnoyrb6d9t-1 - Linked on compressed page 2
	
	// --- Element links to documents whose URIs have slashes ---

	// The element labeled "Linked" on "Page 2" of compressed.drawio
	private static final String LINKED_BY_ID = "#name,Page+2/-SEOLJj5ORxnoyrb6d9t-1";
	private static final String LINKED_BY_NAME = "#name,Page+2/Linked";

	@Test
	public void testElementLinkToDocumentInFolder(@TempDir Path dir) throws Exception {
		Path linking = dir.resolve("jim/context.drawio");
		Path nested = copyCompressed(dir.resolve("jim/payments/sequence.drawio"));
		Path sibling = copyCompressed(dir.resolve("joe/payments/sequence.drawio"));

		assertLinked(linking, "payments/sequence.drawio", uri(nested));
		assertLinked(linking, "../joe/payments/sequence.drawio", uri(sibling));
		assertLinked(linking, uri(sibling).toString(), uri(sibling));
	}

	@Test
	public void testElementLinkToDocumentInJar(@TempDir Path dir) throws Exception {
		Path jar = dir.resolve("joe.jar");
		try (OutputStream out = Files.newOutputStream(jar); JarOutputStream jarOut = new JarOutputStream(out)) {
			jarOut.putNextEntry(new JarEntry("org/acme/payments/sequence.drawio"));
			try (InputStream in = getClass().getResourceAsStream("compressed.drawio")) {
				in.transferTo(jarOut);
			}
			jarOut.closeEntry();
		}
		String root = "jar:" + uri(jar) + "!/org/acme/";
		URI target = URI.createURI(root + "payments/sequence.drawio");

		// A cached jar stays open, and Windows does not delete open files
		boolean useCaches = URLConnection.getDefaultUseCaches("jar");
		URLConnection.setDefaultUseCaches("jar", false);
		try {
			assertLinked(uri(dir.resolve("context.drawio")), target.toString(), target, Context.INSTANCE);
			// From a document in the jar to another one in the same jar
			assertLinked(URI.createURI(root + "context/context.drawio"), "../payments/sequence.drawio", target, Context.INSTANCE);
		} finally {
			URLConnection.setDefaultUseCaches("jar", useCaches);
		}
	}

	@Test
	public void testElementLinkToLogicalUriWithPath(@TempDir Path dir) throws Exception {
		URI target = URI.createURI("diagrams://acme/payments/sequence.drawio");
		Context context = Context.fromURIHandler(uri -> {
			assertEquals(target, uri);
			return getClass().getResourceAsStream("compressed.drawio");
		});
		assertLinked(uri(dir.resolve("context.drawio")), target.toString(), target, context);
	}

	/**
	 * The document ends at the first hash only if there is a document.
	 */
	@Test
	public void testElementLinkToIdWithHashAndSlash() throws Exception {
		Document document = Document.create(false, null);
		Page target = document.createPage();
		target.setId("target");
		Node targetNode = target.getModel().getRoot().getLayers().getFirst().createNode();
		targetNode.setId("a#b/c");
		Node source = document.createPage().getModel().getRoot().getLayers().getFirst().createNode();

		source.setLink("data:element/id,id,target/a#b/c");
		assertThat(source.getLinkTarget()).isEqualTo(targetNode);
	}

	/**
	 * The error names the document that was searched, and its marker the document with the link.
	 */
	@Test
	public void testElementNotFoundInLinkedDocument(@TempDir Path dir) throws Exception {
		URI linking = uri(dir.resolve("jim/context.drawio"));
		URI linked = uri(copyCompressed(dir.resolve("joe/payments/sequence.drawio")));
		Node source = Document.create(false, linking).createPage().getModel().getRoot().getLayers().getFirst().createNode();

		for (String type : new String[] { "id", "name" }) {
			source.setLink("data:element/" + type + ",../joe/payments/sequence.drawio#name,Page+2/missing");
			assertThatThrownBy(source::getLinkTarget)
				.isInstanceOf(ConfigurationException.class)
				.hasMessageContaining("Element with " + type + " 'missing' not found on page 'Page 2' in " + linked)
				.hasMessageContaining(linking.toString());
		}
	}

	private static void assertLinked(Path linking, String documentReference, URI target) throws Exception {
		assertLinked(uri(linking), documentReference, target, Context.INSTANCE);
	}

	/**
	 * Links to the element labeled "Linked" by ID and by name.
	 * @param linking URI of the linking document
	 * @param documentReference The part of the link before the hash
	 * @param target Expected URI of the linked document
	 */
	private static void assertLinked(URI linking, String documentReference, URI target, Context context) throws Exception {
		Document document = Document.create(false, linking, context);
		Node source = document.createPage().getModel().getRoot().getLayers().getFirst().createNode();
		for (String link : new String[] {
				"data:element/id," + documentReference + LINKED_BY_ID,
				"data:element/name," + documentReference + LINKED_BY_NAME }) {

			source.setLink(link);
			Node linked = (Node) source.getLinkTarget();
			assertThat(linked.getLabel()).as(link).isEqualTo("Linked");
			Page page = linked.getModel().getPage();
			assertThat(page.getName()).as(link).isEqualTo("Page 2");
			assertThat(page.getDocument().getURI()).as(link).isEqualTo(target);
		}
	}

	private static Path copyCompressed(Path path) throws IOException {
		Files.createDirectories(path.getParent());
		try (InputStream in = TestLinkTargets.class.getResourceAsStream("compressed.drawio")) {
			Files.copy(in, path);
		}
		return path;
	}

	private static URI uri(Path path) {
		return URI.createURI(path.toUri().toString());
	}

}
