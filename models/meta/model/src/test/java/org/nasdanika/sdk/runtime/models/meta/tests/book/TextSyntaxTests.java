package org.nasdanika.sdk.runtime.models.meta.tests.book;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.meta.Annotation;
import org.nasdanika.sdk.runtime.models.meta.Class;            // Shadows java.lang.Class in this file
import org.nasdanika.sdk.runtime.models.meta.Classifier;
import org.nasdanika.sdk.runtime.models.meta.ClassifierReference;
import org.nasdanika.sdk.runtime.models.meta.Feature;
import org.nasdanika.sdk.runtime.models.meta.MetaPackage;
import org.nasdanika.sdk.runtime.models.meta.Package;          // Shadows java.lang.Package in this file
import org.nasdanika.sdk.runtime.models.meta.Reference;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaGlossary;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaResourceFactory;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaValidator;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaValidator.Problem;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaWriter;

/**
 * The listings of the text syntax chapter: a bank's vocabulary in a .nmeta file, importing the
 * party vocabulary another team owns.
 */
public class TextSyntaxTests {

	private static final Path BOOK = Path.of("src/test/resources/org/nasdanika/sdk/runtime/models/meta/tests/book");

	private static final URI BANK = URI.createFileURI(BOOK.resolve("bank.nmeta").toAbsolutePath().toString());

	// tag::resource-set[]
	static ResourceSet resourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		Map<String, Object> factories = resourceSet.getResourceFactoryRegistry()
			.getExtensionToFactoryMap();
		factories.put("nmeta", new MetaResourceFactory());                  // <1>
		factories.put("xml", new XMIResourceFactoryImpl());
		resourceSet.getPackageRegistry().put(MetaPackage.eNS_URI, MetaPackage.eINSTANCE);

		Path party = BOOK.resolve("party.nmeta").toAbsolutePath();
		resourceSet.getURIConverter().getURIMap().put(                      // <2>
				URI.createURI("https://example.org/vocabulary/party"),
				URI.createFileURI(party.toString()));
		return resourceSet;
	}
	// end::resource-set[]

	private static Classifier classifier(Package pkg, String name) {
		return pkg.getClassifiers().stream().filter(c -> name.equals(c.getName())).findFirst().orElseThrow();
	}

	private static Feature feature(Class type, String name) {
		return type.getFeatures().stream().filter(f -> name.equals(f.getName())).findFirst().orElseThrow();
	}

	@Test
	public void load() {
		// tag::load[]
		Resource resource = resourceSet().getResource(BANK, true);
		Package bank = (Package) resource.getContents().getFirst();
		assertThat(bank.getClassifiers()).extracting(Classifier::getName).containsExactly(
				"CurrencyCode", "Amount", "ProductCategory", "Direction",
				"Product", "Customer", "Account", "Transaction", "Statement");

		Class customer = (Class) classifier(bank, "Customer");
		ClassifierReference party = (ClassifierReference) feature(customer, "party").getType();
		assertThat(party.getTarget().getName()).isEqualTo("Party");                 // <1>
		assertThat(party.getTarget().eResource().getURI().lastSegment()).isEqualTo("party.nmeta");

		Class account = (Class) classifier(bank, "Account");
		Reference holders = (Reference) feature(account, "holders");
		assertThat(holders.getOpposite()).isSameAs(feature(customer, "accounts"));
		assertThat(holders.getLowerBound()).isEqualTo(1);                           // <2>
		assertThat(holders.getUpperBound()).isEqualTo(-1);
		assertThat(account.getDocumentationText())
			.isEqualTo("An arrangement under a product, in one currency, through which money moves.");

		assertThat(resource.getWarnings()).isEmpty();                               // <3>
		// end::load[]

		Reference transactions = (Reference) feature(account, "transactions");
		assertThat(transactions.isContainment()).isTrue();
		assertThat(transactions.getKeys()).extracting(Feature::getName).containsExactly("transactionId");
		assertThat(account.getOperations().getFirst().getName()).isEqualTo("balanceAt");
		assertThat(customer.getMarkers().getFirst().getPosition()).isEqualTo("56:1");
		assertThat(customer.getAnnotations().getFirst().getDetails().get("icon")).isEqualTo("bi-person");
	}

	@Test
	public void facet() {
		Package bank = (Package) resourceSet().getResource(BANK, true).getContents().getFirst();
		// tag::facet[]
		Class customer = (Class) classifier(bank, "Customer");
		Occupancy occupancy = feature(customer, "contractLanguage").getOccupancies().getFirst();
		Extent extent = occupancy.getExtents().getFirst();
		assertThat(extent.getDimension()).isSameAs(bank.getDimensions().getFirst()); // <1>
		assertThat(extent.getStart().getValue()).isEqualTo("CA-QC");                 // <2>
		assertThat(extent.getEnd().getValue()).isEqualTo("CA-QC");
		// end::facet[]
		assertThat(feature(customer, "contractLanguage").getAnnotations()).isEmpty();
	}

	@Test
	public void roles() {
		URI uri = URI.createFileURI(BOOK.resolve("offers.nmeta").toAbsolutePath().toString());
		Resource resource = resourceSet().getResource(uri, true);
		assertThat(resource.getWarnings()).isEmpty();
		// tag::roles[]
		Package offers = (Package) resource.getContents().getFirst();
		Class studentOffer = (Class) classifier(offers, "StudentOffer");
		Role owner = studentOffer.getRoles().getFirst();
		assertThat(owner.getName()).isEqualTo("Owner");
		ActorReference reference = (ActorReference) owner.getAssignments().getFirst()
			.getActors().getFirst();
		assertThat(reference.getTarget()).isSameAs(offers.getActors().getFirst());   // <1>

		RoleAssignment steward = studentOffer.getRoles().get(1).getAssignments().getFirst();
		assertThat(AccountingSupport.getOccupancyStart(steward)).isEqualTo("2027-01-01"); // <2>
		// end::roles[]
		assertThat(MetaWriter.unwritable(offers)).isEmpty();
	}

	/** The facet of the bank, with a dimension that nobody has declared. */
	@Test
	public void unknownDimension(@TempDir Path directory) throws IOException {
		Path file = directory.resolve("bank.nmeta");
		Files.writeString(file, Files.readString(BOOK.resolve("bank.nmeta")).replace("jurisdiction: \"CA-QC\"", "province: \"CA-QC\""));
		// tag::unknown[]
		Resource resource = resourceSet().getResource(URI.createFileURI(file.toString()), true);
		assertThat(resource.getWarnings()).extracting(Resource.Diagnostic::getMessage)
			.containsExactly("Unknown dimension province, "
					+ "so @occupancy.Occupancy stays an annotation");
		Class customer = (Class) classifier((Package) resource.getContents().getFirst(), "Customer");
		Annotation facet = feature(customer, "contractLanguage").getAnnotations().getFirst();
		assertThat(facet.getSource())
			.isEqualTo("https://runtime.sdk.nasdanika.org/models/core/occupancy#Occupancy");
		assertThat(facet.getDetails().get("province")).isEqualTo("CA-QC");
		// end::unknown[]
	}

	/**
	 * The glossary of the bank is compared with the reviewed file the book includes.
	 */
	@Test
	public void glossary() throws IOException {
		Package bank = (Package) resourceSet().getResource(BANK, true).getContents().getFirst();
		String glossary = MetaGlossary.write(bank);
		assertThat(glossary).isEqualToNormalizingNewlines(Files.readString(BOOK.resolve("bank.md")));
	}

	@Test
	public void saveAsXmi(@TempDir Path directory) throws IOException {
		// tag::xmi[]
		ResourceSet resourceSet = resourceSet();
		Package bank = (Package) resourceSet.getResource(BANK, true).getContents().getFirst();
		URI xmi = URI.createFileURI(directory.resolve("bank.xml").toString());
		Resource copy = resourceSet.createResource(xmi);
		copy.getContents().add(bank);                                           // <1>
		copy.save(null);
		assertThat(Files.readString(directory.resolve("bank.xml")))
			.contains("party.nmeta#//Party");                                   // <2>
		// end::xmi[]

		Package loaded = (Package) resourceSet().getResource(xmi, true).getContents().getFirst();
		ClassifierReference party = (ClassifierReference) feature((Class) classifier(loaded, "Customer"), "party").getType();
		assertThat(party.getTarget().getName()).isEqualTo("Party");
	}

	/**
	 * The library's vocabulary, built in Java, is compared with the reviewed file the book includes.
	 */
	@Test
	public void writeLibrary(@TempDir Path directory) throws IOException {
		// tag::write[]
		Package library = Vocabulary.library();
		String text = MetaWriter.write(library);                                // <1>

		URI uri = URI.createFileURI(directory.resolve("library.nmeta").toString());
		Resource resource = resourceSet().createResource(uri);
		resource.getContents().add(library);
		resource.save(null);                                                    // <2>
		// end::write[]
		assertThat(text).isEqualToNormalizingNewlines(Files.readString(BOOK.resolve("library.nmeta")));
		assertThat(Files.readString(directory.resolve("library.nmeta"))).isEqualTo(text);

		Package loaded = (Package) resourceSet().getResource(uri, true).getContents().getFirst();
		assertThat(MetaWriter.write(loaded)).isEqualTo(text);
	}

	@Test
	public void validateADirectory() {
		// tag::validate[]
		List<Problem> problems = MetaValidator.validate(BOOK, BOOK);                // <1>
		assertThat(problems).isEmpty();                                             // <2>
		// end::validate[]
	}

	@Test
	public void validatorReportsATypo(@TempDir Path directory) throws IOException {
		Path meta = Files.createDirectories(directory.resolve("src/main/meta"));
		Files.copy(BOOK.resolve("party.nmeta"), meta.resolve("party.nmeta"));
		// tag::validate-typo[]
		String typo = Files.readString(BOOK.resolve("bank.nmeta"))
			.replace("refers Account[*] accounts", "refers Acount[*] accounts");
		Files.writeString(meta.resolve("bank.nmeta"), typo);

		List<Problem> problems = MetaValidator.validate(meta, directory);
		assertThat(problems).extracting(Problem::toString).containsExactly(
				"src/main/meta/bank.nmeta:68:12: error: Unknown type Acount",       // <1>
				"src/main/meta/bank.nmeta:68:40: error: The opposite of accounts "
				+ "is in a class that is not available: holders");                  // <2>
		assertThat(MetaValidator.hasErrors(problems)).isTrue();                     // <3>
		// end::validate-typo[]
	}

	@Test
	public void bankReadsBackTheSame() throws IOException {
		ResourceSet resourceSet = resourceSet();
		Package bank = (Package) resourceSet.getResource(BANK, true).getContents().getFirst();
		String written = MetaWriter.write(bank);
		assertThat(written).contains("import \"https://example.org/vocabulary/party\" as party");
		assertThat(written).contains("    @occupancy.Occupancy { jurisdiction: \"CA-QC\" }\n");

		Resource copy = resourceSet.createResource(URI.createURI("copy.nmeta"));
		copy.load(new ByteArrayInputStream(written.getBytes(StandardCharsets.UTF_8)), null);
		Package read = (Package) copy.getContents().getFirst();
		assertThat(MetaWriter.write(read)).isEqualTo(written);
		Class customer = (Class) classifier(read, "Customer");
		ClassifierReference party = (ClassifierReference) feature(customer, "party").getType();
		assertThat(party.getTarget().eResource().getURI().lastSegment()).isEqualTo("party.nmeta");
	}

}
