package org.nasdanika.sdk.runtime.models.diagram.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.common.NasdanikaResourceSet;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.diagram.Connectable;
import org.nasdanika.sdk.runtime.models.diagram.Connection;
import org.nasdanika.sdk.runtime.models.diagram.Diagram;
import org.nasdanika.sdk.runtime.models.diagram.DiagramElement;
import org.nasdanika.sdk.runtime.models.diagram.DiagramFactory;
import org.nasdanika.sdk.runtime.models.diagram.DiagramPackage;
import org.nasdanika.sdk.runtime.models.diagram.Node;
import org.nasdanika.sdk.runtime.models.diagram.Port;
import org.nasdanika.sdk.runtime.models.diagram.services.DiagramEPackageProvider;
import org.nasdanika.sdk.runtime.models.diagram.util.DiagramSupport;

/**
 * References to diagram elements are by id, with the keys that Xcore leaves out and the ids that
 * they need.
 */
public class DiagramKeyTests {

	private static final DiagramFactory FACTORY = DiagramFactory.eINSTANCE;

	static {
		DiagramEPackageProvider.provider(); // Installs the keys, whichever test runs first
	}

	private static final Pattern TYPE = Pattern.compile("^\\s*(?:abstract\\s+)?(?:class|interface)\\s+(\\w+)");

	private static final Pattern KEYED = Pattern.compile("^\\s*contains\\b.*?\\s\\^?(\\w+)(?:\\s+opposite\\s+\\S+)?\\s+keys\\s");

	/** The bridge follows the Xcore file, and what Xcore generates once it does has to be the same. */
	@Test
	void theKeysAreThoseTheXcoreFileDeclares() throws IOException {
		Set<String> declared = new TreeSet<>();
		String type = null;
		for (String line : Files.readAllLines(Path.of("src/main/resources/org/nasdanika/sdk/runtime/models/diagram/diagram.xcore"))) {
			Matcher typeMatcher = TYPE.matcher(line);
			if (typeMatcher.find()) {
				type = typeMatcher.group(1);
			}
			Matcher keyed = KEYED.matcher(line);
			if (keyed.find()) {
				declared.add(type + "." + keyed.group(1));
			}
		}

		Set<String> keyed = new TreeSet<>();
		DiagramPackage diagramPackage = (DiagramPackage) DiagramEPackageProvider.provider();
		for (EClassifier classifier : diagramPackage.getEClassifiers()) {
			if (classifier instanceof EClass eClass) {
				for (EReference reference : eClass.getEReferences()) {
					if (!reference.getEKeys().isEmpty()) {
						assertThat(reference.getEKeys()).extracting(key -> key.getName()).containsExactly("id");
						keyed.add(eClass.getName() + "." + reference.getName());
					}
				}
			}
		}
		assertThat(keyed).isEqualTo(declared).containsExactly("DiagramElement.children", "Node.ports");
	}

	@Test
	void idsComeFromNamesAndFromTheEndsOfConnections() {
		Diagram diagram = FACTORY.createDiagram();
		Node customer = node(diagram, "Personal Banking Customer");
		Node bank = node(diagram, "Bank");
		bank.setId("ibs"); // An id that is there stays
		Node inside = node(bank, "Bank");
		Node another = node(bank, "Bank");
		Node unnamed = node(diagram, null);
		Port port = FACTORY.createPort();
		port.setName("API");
		bank.getPorts().add(port);
		Connection uses = connection(diagram, customer, port);
		Connection again = connection(diagram, customer, port);
		Connection loose = connection(diagram, customer, null);
		loose.setName("Uses");
		Work work = CoreFactory.eINSTANCE.createWork();
		work.setName("Replace");
		bank.getWork().add(work);

		assertThat(KeySupport.check(diagram)).hasSize(9);
		assertThat(DiagramSupport.identify(diagram)).isEqualTo(9);
		assertThat(KeySupport.check(diagram)).isEmpty();
		assertThat(List.of(customer, bank, inside, another, unnamed, port, uses, again, loose)).extracting(DiagramElement::getId).containsExactly(
				"personal-banking-customer", "ibs", "bank", "bank-2", "node", "api",
				"personal-banking-customer-api", "personal-banking-customer-api-2", "uses");
		assertThat(work.getId()).isEqualTo("replace");
		assertThat(DiagramSupport.identify(diagram)).isZero();
	}

	/** In Draw.io ids are of a page, and not of a list. */
	@Test
	void anIdIsUniqueInTheWholeDiagram() {
		Diagram diagram = FACTORY.createDiagram();
		Node first = node(node(diagram, "East"), "Database");
		Node second = node(node(diagram, "West"), "Database");
		Node third = node(node(diagram, "North"), "Whatever");
		third.setId("database-2");
		DiagramSupport.identify(diagram);
		assertThat(first.getId()).isEqualTo("database");
		assertThat(second.getId()).isEqualTo("database-3");
	}

	/** Without ids, both ends of the connection would be read as the first node. */
	@Test
	void aDiagramMadeWithoutIdsIsReadAsItWasOnceIdentified(@TempDir Path directory) throws IOException {
		for (String extension : List.of("xmi", "json", "yaml")) {
			saveAndLoad(extension, directory);
		}
	}

	private static void saveAndLoad(String extension, Path directory) throws IOException {
		Diagram diagram = FACTORY.createDiagram();
		node(diagram, null);
		Node source = node(diagram, null);
		Node target = node(diagram, null);
		Port port = FACTORY.createPort();
		target.getPorts().add(port);
		connection(diagram, source, port);
		assertThat(KeySupport.check(diagram)).isNotEmpty();
		DiagramSupport.identify(diagram);

		URI uri = URI.createFileURI(directory.resolve("diagram." + extension).toString());
		Resource resource = resourceSet().createResource(uri);
		resource.getContents().add(diagram);
		resource.save(null);
		assertThat(Files.readString(directory.resolve("diagram." + extension))).contains("@children[id='node-3']/@ports[id='port']").doesNotContain("id=null");

		Diagram loaded = (Diagram) resourceSet().getResource(uri, true).getContents().getFirst();
		assertThat(EcoreUtil.equals(loaded, diagram)).isTrue();
	}

	private static ResourceSet resourceSet() {
		ResourceSet ret = NasdanikaResourceSet.createAndConfigure();
		ret.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		return ret;
	}

	@Test
	void aReferenceSurvivesAnElementAddedBeforeIt() {
		Diagram diagram = FACTORY.createDiagram();
		Node bank = node(diagram, "Bank");
		DiagramSupport.identify(diagram);
		Resource resource = new ResourceImpl(URI.createURI("diagram.xmi"));
		resource.getContents().add(diagram);
		String fragment = resource.getURIFragment(bank);
		assertThat(fragment).isEqualTo("//@children[id='bank']");
		diagram.getChildren().addFirst(FACTORY.createNode());
		assertThat(resource.getEObject(fragment)).isSameAs(bank);
	}

	private static Node node(DiagramElement parent, String name) {
		Node node = FACTORY.createNode();
		node.setName(name);
		parent.getChildren().add(node);
		return node;
	}

	private static Connection connection(DiagramElement parent, Connectable source, Connectable target) {
		Connection connection = FACTORY.createConnection();
		connection.setSource(source);
		connection.setTarget(target);
		parent.getChildren().add(connection);
		return connection;
	}

}
