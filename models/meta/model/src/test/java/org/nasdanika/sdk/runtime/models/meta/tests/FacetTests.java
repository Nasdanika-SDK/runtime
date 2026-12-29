package org.nasdanika.sdk.runtime.models.meta.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.base.Marked;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionReference;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.Indeterminacy;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.requirement.Requirement;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.ActorDomain;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.meta.Annotation;
import org.nasdanika.sdk.runtime.models.meta.Class;
import org.nasdanika.sdk.runtime.models.meta.Classifier;
import org.nasdanika.sdk.runtime.models.meta.Enum;
import org.nasdanika.sdk.runtime.models.meta.MetaFactory;
import org.nasdanika.sdk.runtime.models.meta.MetaPackage;
import org.nasdanika.sdk.runtime.models.meta.ModelElement;
import org.nasdanika.sdk.runtime.models.meta.Package;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaResourceFactory;
import org.nasdanika.sdk.runtime.models.meta.resource.MetaWriter;
import org.nasdanika.sdk.runtime.models.meta.services.MetaEPackageProvider;

/**
 * Facets whose types are classes of core: they are read into the aspects of elements, written from
 * them, and kept as annotations when there is something in them that cannot be resolved.
 */
public class FacetTests {

	private static final String IMPORTS = """
			import "https://runtime.sdk.nasdanika.org/models/core/role" as role
			import "https://runtime.sdk.nasdanika.org/models/core/occupancy" as occupancy
			import "https://runtime.sdk.nasdanika.org/models/core/lifecycle" as lifecycle
			import "https://runtime.sdk.nasdanika.org/models/core/kind" as kind
			import "https://runtime.sdk.nasdanika.org/models/core/related" as related
			import "https://runtime.sdk.nasdanika.org/models/core" as core
			""";

	private static ResourceSet resourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		var factories = resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap();
		factories.put("nmeta", new MetaResourceFactory());
		factories.put("xmi", new XMIResourceFactoryImpl());
		resourceSet.getPackageRegistry().put(MetaPackage.eNS_URI, MetaEPackageProvider.provider());
		return resourceSet;
	}

	private static URI uri(Path directory, String name) {
		return URI.createFileURI(directory.resolve(name).toAbsolutePath().toString());
	}

	private static Resource load(String text) throws IOException {
		Resource resource = resourceSet().createResource(URI.createURI("test.nmeta"));
		resource.load(new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)), null);
		return resource;
	}

	private static Package read(String text) throws IOException {
		Resource resource = load(text);
		assertThat(resource.getWarnings()).isEmpty();
		return (Package) resource.getContents().getFirst();
	}

	private static List<String> warnings(Resource resource) {
		return resource.getWarnings().stream().map(d -> d.getLine() + ":" + d.getColumn() + ": " + d.getMessage()).toList();
	}

	/** Reads back what is written as the same model, apart from where it was read from. */
	private static void assertSameWhenWritten(Package pkg) throws IOException {
		assertThat(MetaWriter.unwritable(pkg)).isEmpty();
		String written = MetaWriter.write(pkg);
		Package read = read(written);
		assertThat(MetaWriter.write(read)).isEqualTo(written);
		assertThat(EcoreUtil.equals(withoutMarkers(read), withoutMarkers(pkg))).as(written).isTrue();
	}

	private static EObject withoutMarkers(Package pkg) {
		EObject copy = EcoreUtil.copy(pkg);
		List<EObject> all = new ArrayList<>(List.of(copy));
		copy.eAllContents().forEachRemaining(all::add);
		all.forEach(element -> {
			if (element instanceof Marked marked) {
				marked.getMarkers().clear();
			}
		});
		return copy;
	}

	/** Who answers for a class, and since when. */
	@Test
	public void roles() throws IOException {
		Package bank = read("""
				@role.ActorDomain { id: "retail", name: "Retail Banking", actors: [ role.Actor { id: "ann", name: "Ann" } ] }
				@occupancy.Dimension { id: "calendar", comparator: "iso8601" }
				package bank id "https://example.org/bank"
				""" + IMPORTS + """
				@role.Role { name: "Owner", assignments: { actors: retail } }
				@role.Role {
				    name: "Steward"
				    documentation: "Keeps the definition up to date."
				    assignments: [
				        { actors: [ann], comment: "Until the merger", occupancies: { calendar: { start: "2026-01-01", end: "2026-12-31" } } }
				        { actors: [ann, retail] }
				    ]
				}
				class Account {}
				""");
		ActorDomain retail = (ActorDomain) bank.getActors().getFirst();
		Actor ann = (Actor) retail.getActors().getFirst();
		ModelElement account = bank.getClassifiers().getFirst();
		assertThat(account.getAnnotations()).isEmpty();
		assertThat(account.getRoles()).extracting(Role::getName).containsExactly("Owner", "Steward");
		assertThat(account.getRoles().get(0).getMarkers()).singleElement()
			.satisfies(marker -> assertThat(marker.getPosition()).isEqualTo("10:1"));

		// An actor is defined once, and a role refers to it. The reference is keyed by the id of its target
		ActorReference owner = (ActorReference) account.getRoles().get(0).getAssignments().getFirst().getActors().getFirst();
		assertThat(owner.getTarget()).isSameAs(retail);
		assertThat(owner.getId()).isEqualTo("retail");
		assertThat(KeySupport.check(bank)).isEmpty();

		Role steward = account.getRoles().get(1);
		assertThat(steward.getDocumentationText()).isEqualTo("Keeps the definition up to date.");
		assertThat(steward.getAssignments().get(0).getComment()).isEqualTo("Until the merger");
		assertThat(((ActorReference) steward.getAssignments().get(0).getActors().getFirst()).getTarget()).isSameAs(ann);
		assertThat(AccountingSupport.getOccupancyStart(steward.getAssignments().get(0))).isEqualTo(LocalDate.of(2026, 1, 1));
		assertThat(steward.getAssignments().get(1).getActors()).hasSize(2);

		assertSameWhenWritten(bank);
		assertThat(MetaWriter.write(bank))
			.contains("import \"https://runtime.sdk.nasdanika.org/models/core/role\" as role\n")
			.contains("\n@role.Role { name: \"Owner\", assignments: { actors: retail } }\n");
	}

	/** Where and when something holds: points, ranges and named positions, one box in each occupancy. */
	@Test
	public void occupancies() throws IOException {
		Package bank = read("""
				@occupancy.Dimension { id: "jurisdiction" }
				@occupancy.Dimension { id: "calendar", comparator: "iso8601" }
				@occupancy.Dimension { id: "audience", positions: [ { id: "public" } { id: "staff", ordinal: 10 } ] }
				package bank id "https://example.org/bank"
				""" + IMPORTS + """
				class Customer {
				    @occupancy.Occupancy { jurisdiction: "CA-QC", audience: public }
				    @occupancy.Occupancy { jurisdiction: "CA-ON", calendar: { start: "2027-07-01", end: { value: "2028-07-01", indeterminacy: BEFORE }, endExclusive: true } }
				    string contractLanguage = "fr"
				}
				""");
		ModelElement language = ((Class) bank.getClassifiers().getFirst()).getFeatures().getFirst();
		assertThat(language.getOccupancies()).hasSize(2);

		Occupancy quebec = language.getOccupancies().get(0);
		Dimension jurisdiction = (Dimension) bank.getDimensions().getFirst();
		Extent place = quebec.getExtents().get(0);
		assertThat(place.getDimension()).isSameAs(jurisdiction);
		assertThat(place.getStart().getValue()).isEqualTo("CA-QC");
		assertThat(place.getEnd().getValue()).isEqualTo("CA-QC"); // There and nowhere else
		Extent audience = quebec.getExtents().get(1);
		assertThat(audience.getStart().getPosition()).isSameAs(((Dimension) bank.getDimensions().get(2)).getPositions().getFirst());
		assertThat(audience.getStart().getValue()).isNull();

		Extent period = language.getOccupancies().get(1).getExtents().get(1);
		assertThat(period.getStart().getValue()).isEqualTo("2027-07-01");
		assertThat(period.getEnd().getIndeterminacy()).isEqualTo(Indeterminacy.BEFORE);
		assertThat(period.isEndExclusive()).isTrue();

		assertSameWhenWritten(bank);
		assertThat(MetaWriter.write(bank)).contains("    @occupancy.Occupancy { jurisdiction: \"CA-QC\", audience: public }\n");
	}

	/** An occupancy in full, where a dimension cannot be a property: it has the name of a feature. */
	@Test
	public void extentsInFull() throws IOException {
		Package bank = read("""
				@occupancy.Dimension { id: "icon" }
				package bank
				""" + IMPORTS + """
				@occupancy.Occupancy { id: "pilot", extents: { dimension: icon, start: "a", end: "b" } }
				@occupancy.Occupancy { predecessors: pilot }
				class Account {}
				""");
		List<Occupancy> occupancies = bank.getClassifiers().getFirst().getOccupancies();
		assertThat(occupancies.get(0).getExtents().getFirst().getDimension()).isSameAs(bank.getDimensions().getFirst());
		assertThat(occupancies.get(1).getPredecessors()).containsExactly(occupancies.get(0));
		assertSameWhenWritten(bank);
	}

	/** The rest of the aspects are read the same way, and so is what the package keeps for them. */
	@Test
	public void theOtherAspects() throws IOException {
		Package bank = read("""
				@lifecycle.Lifecycle {
				    id: "vocabulary"
				    stages: [ { id: "draft" } { id: "approved", name: "Approved" } ]
				    transitions: { id: "approve", from: draft, to: approved }
				    initial: draft
				}
				@kind.KindCatalog { id: "tactical", kinds: [ { id: "entity" } ] }
				package bank id "https://example.org/bank"
				""" + IMPORTS + """
				@lifecycle.Sojourn { stage: vocabulary.approved, start: "2027-01-01" }
				@kind.KindReference { target: entity }
				@related.Relationship { name: "is billed to", target: Customer.address }
				@core.Work { id: "define", name: "Agree on the definition", deadline: "2027-03-31", kinds: entity }
				class Account {}
				class Customer { string address }
				""");
		Lifecycle vocabulary = bank.getElementLifecycles().getFirst();
		assertThat(vocabulary.getInitial()).containsExactly(vocabulary.getStages().getFirst());
		assertThat(vocabulary.getTransitions().getFirst().getTo().getName()).isEqualTo("Approved");
		Classifier account = bank.getClassifiers().getFirst();
		assertThat(account.getCurrent()).extracting(Stage::getName).containsExactly("Approved");
		assertThat(((KindReference) account.getKinds().getFirst()).getTarget()).isSameAs(bank.getKindCatalogs().getFirst().getKinds().getFirst());
		assertThat(account.getRelationships().getFirst().getTarget()).isSameAs(((Class) bank.getClassifiers().get(1)).getFeatures().getFirst());
		assertThat(((Work) account.getWork().getFirst()).getDeadline()).isEqualTo(LocalDate.of(2027, 3, 31));
		assertSameWhenWritten(bank);
	}

	/** A rule that a vocabulary has to follow, how anybody knows, and what follows it. */
	@Test
	public void requirements() throws IOException {
		Package bank = read("""
				@requirement.VerificationMethodCatalog {
				    id: "methods"
				    methods: [ requirement.VerificationMethod { id: "review", name: "Review by the owner of the data" } ]
				}
				@core.Requirement { id: "personal-data", statement: "Personal data is marked as such." }
				package bank id "https://example.org/bank"
				import "https://runtime.sdk.nasdanika.org/models/core/requirement" as requirement
				""" + IMPORTS + """
				@core.Requirement {
				    id: "unique"
				    statement: "An account number is never used twice."
				    acceptanceCriteria: { id: "closed", statement: "The number of a closed account is refused" }
				    verifications: { method: methods.review, criteria: closed, date: "2026-12-20", passed: true }
				}
				class Account {
				    @requirement.Satisfaction { target: "personal-data", partial: true }
				    string holder
				}
				""");
		Requirement personalData = (Requirement) bank.getRequirements().getFirst();
		Class account = (Class) bank.getClassifiers().getFirst();
		Requirement unique = account.getAllRequirements().getFirst();
		assertThat(unique.getSubject()).isSameAs(account);
		assertThat(unique.getVerdict()).isTrue();
		assertThat(unique.getVerifications().getFirst().getMethod()).isSameAs(bank.getVerificationMethodCatalogs().getFirst().getMethods().getFirst());
		assertThat(account.getFeatures().getFirst().getSatisfactions()).singleElement().satisfies(satisfaction -> {
			assertThat(satisfaction.getTarget()).isSameAs(personalData);
			assertThat(satisfaction.isPartial()).isTrue();
		});
		assertSameWhenWritten(bank);
	}

	/** Everywhere an annotation can be, on one line where the element is. */
	@Test
	public void onEveryElement() throws IOException {
		Package bank = read("""
				@occupancy.Dimension { id: "j" }
				@occupancy.Occupancy { j: "p" }
				package bank
				""" + IMPORTS + """
				@occupancy.Occupancy { j: "t" } type Amount as string
				enum Direction { @occupancy.Occupancy { j: "l" } IN, OUT }
				class Account<@occupancy.Occupancy { j: "tp" } T> {
				    @occupancy.Occupancy { j: "o" } op Amount balance(@occupancy.Occupancy { j: "pa" } date day)
				}
				""");
		Class account = (Class) bank.getClassifiers().get(2);
		List<ModelElement> elements = List.of(
				bank,
				bank.getClassifiers().get(0),
				((Enum) bank.getClassifiers().get(1)).getLiterals().getFirst(),
				account.getTypeParameters().getFirst(),
				account.getOperations().getFirst(),
				account.getOperations().getFirst().getParameters().getFirst());
		assertThat(elements)
			.extracting(element -> element.getOccupancies().getFirst().getExtents().getFirst().getStart().getValue())
			.containsExactly("p", "t", "l", "tp", "o", "pa");
		assertSameWhenWritten(bank);
	}

	/** A facet is read as a whole or not at all: with a problem in it, it stays as it was written. */
	@Test
	public void problemsLeaveAnnotations() throws IOException {
		Resource resource = load("""
				@occupancy.Dimension { id: "jurisdiction" }
				@occupancy.Dimension { id: "audience", positions: { id: "public" } }
				@role.Actor { id: "ann" }
				@role.ActorDomain { id: "a", actors: role.Actor { id: "bob" } }
				@role.ActorDomain { id: "b", actors: role.Actor { id: "bob" } }
				package bank
				""" + IMPORTS + """
				@role.Role { name: "Owner", assignments: { actors: retail } }
				@role.Role { name: "Owner", assignments: { actors: bob } }
				@role.Role { name: "Owner", assignments: { actors: a.bob } }
				@role.Role { nme: "Owner", assignments: { actors: { id: "ann" } } }
				@occupancy.Occupancy { jurisdicton: "CA-QC", audience: secret }
				@occupancy.Occupancy { jurisdiction: [ "CA-QC", "CA-ON" ] }
				@occupancy.Occupancy { jurisdiction: { start: { value: "a", indeterminacy: ROUGHLY }, endExclusive: "maybe" } }
				@occupancy.Dimension { id: "elsewhere" }
				@role.Assignment { role: owner }
				class Account {}
				""");
		assertThat(warnings(resource)).containsExactly(
				"13:52: Unknown actor retail, so @role.Role stays an annotation",
				"14:52: Ambiguous actor bob, so @role.Role stays an annotation",
				"16:14: Role has no feature nme, so @role.Role stays an annotation",
				"16:51: AbstractActor is abstract, write the class of the object, Type { }, so @role.Role stays an annotation",
				"17:24: Unknown dimension jurisdicton, so @occupancy.Occupancy stays an annotation",
				"17:56: audience has no position secret, so @occupancy.Occupancy stays an annotation",
				"18:38: jurisdiction is one point or one range. Another one is in an occupancy of its own, so @occupancy.Occupancy stays an annotation",
				"19:76: ROUGHLY is not an Indeterminacy, so @occupancy.Occupancy stays an annotation",
				"19:101: maybe is not a Boolean, so @occupancy.Occupancy stays an annotation",
				"20:2: There is no aspect of a Class for @occupancy.Dimension, so it stays an annotation",
				"21:2: There is no class Assignment in https://runtime.sdk.nasdanika.org/models/core/role, the properties of the facet are not checked");
		Package bank = (Package) resource.getContents().getFirst();
		Classifier account = bank.getClassifiers().getFirst();
		assertThat(account.getRoles()).singleElement();
		assertThat(account.getOccupancies()).isEmpty();
		assertThat(account.getAnnotations()).extracting(Annotation::getName).containsExactly(
				"Role", "Role", "Role", "Occupancy", "Occupancy", "Occupancy", "Dimension", "Assignment");

		// Nothing is lost by writing it
		String written = MetaWriter.write(bank);
		assertThat(written).contains("@occupancy.Occupancy { jurisdicton: \"CA-QC\", audience: \"secret\" }\n");
		Resource again = load(written);
		assertThat(again.getWarnings()).hasSameSizeAs(resource.getWarnings());
		assertThat(MetaWriter.write((Package) again.getContents().getFirst())).isEqualTo(written);
	}

	/** What refers to a facet that is not read is not read either, and what waits for a reference is. */
	@Test
	public void facetsThatDependOnFacets() throws IOException {
		Resource resource = load("""
				@occupancy.Occupancy { place: "x" }
				@occupancy.DimensionReference { target: jurisdiction }
				@occupancy.Dimension { id: "place", unknown: 1 }
				@occupancy.DimensionReference { id: "where", target: jurisdiction }
				@occupancy.Occupancy { where: "CA" }
				@occupancy.Dimension { id: "jurisdiction", positions: { id: "CA" } }
				package bank
				""" + IMPORTS);
		assertThat(warnings(resource)).containsExactly(
				"1:24: Unknown dimension place, so @occupancy.Occupancy stays an annotation",
				"3:37: Dimension has no feature unknown, so @occupancy.Dimension stays an annotation");
		Package bank = (Package) resource.getContents().getFirst();
		assertThat(bank.getDimensions()).hasSize(3);
		Dimension jurisdiction = (Dimension) bank.getDimensions().get(2);
		assertThat(((DimensionReference) bank.getDimensions().get(0)).getId()).isEqualTo("jurisdiction");
		Extent extent = bank.getOccupancies().getFirst().getExtents().getFirst();
		assertThat(extent.getDimension()).isSameAs(bank.getDimensions().get(1));
		assertThat(extent.getStart().getPosition()).isSameAs(jurisdiction.getPositions().getFirst()); // Of the target
	}

	/** People and dimensions of another vocabulary, by its alias, whichever way the files import each other. */
	@Test
	public void namesInImportedPackages(@TempDir Path directory) throws IOException {
		Files.writeString(directory.resolve("account.nmeta"), """
				@occupancy.Dimension { id: "currency" }
				@role.Role { name: "Owner", assignments: { actors: people.ann } }
				package account id "https://example.org/account"
				import "https://example.org/people" as people
				import "https://runtime.sdk.nasdanika.org/models/core/role" as role
				import "https://runtime.sdk.nasdanika.org/models/core/occupancy" as occupancy
				@occupancy.Occupancy { 'people.jurisdiction': "CA", currency: "CAD" }
				class Account { refers people.Person holder }
				""");
		Files.writeString(directory.resolve("people.nmeta"), """
				@role.Actor { id: "ann" }
				@occupancy.Dimension { id: "jurisdiction" }
				@occupancy.Occupancy { "account.currency": "USD" }
				package people id "https://example.org/people"
				import "https://example.org/account" as account
				import "https://runtime.sdk.nasdanika.org/models/core/role" as role
				import "https://runtime.sdk.nasdanika.org/models/core/occupancy" as occupancy
				class Person { refers account.Account[*] accounts }
				""");
		for (String first: List.of("account", "people")) {
			ResourceSet resourceSet = resourceSet();
			for (String name: List.of("account", "people")) {
				resourceSet.getURIConverter().getURIMap().put(URI.createURI("https://example.org/" + name), uri(directory, name + ".nmeta"));
			}
			resourceSet.getResource(uri(directory, first + ".nmeta"), true);
			Package account = (Package) resourceSet.getResource(uri(directory, "account.nmeta"), true).getContents().getFirst();
			Package people = (Package) resourceSet.getResource(uri(directory, "people.nmeta"), true).getContents().getFirst();
			assertThat(warnings(account.eResource())).isEmpty();
			assertThat(warnings(people.eResource())).isEmpty();

			ActorReference owner = (ActorReference) account.getRoles().getFirst().getAssignments().getFirst().getActors().getFirst();
			assertThat(owner.getTarget()).isSameAs(people.getActors().getFirst());
			assertThat(people.getOccupancies().getFirst().getExtents().getFirst().getDimension()).isSameAs(account.getDimensions().getFirst());

			account.eResource().save(null);
			assertThat(Files.readString(directory.resolve("account.nmeta")))
				.contains("@role.Role { name: \"Owner\", assignments: { actors: people.ann } }\n")
				.contains("@occupancy.Occupancy { \"people.jurisdiction\": \"CA\", currency: \"CAD\" }\n");
		}
	}

	/** One lifecycle and one list of people for all the packages of a catalog, each in a file of its own. */
	@Test
	public void namesInTheCatalogOfThePackage(@TempDir Path directory) throws IOException {
		Files.writeString(directory.resolve("account.nmeta"), """
				package account id "https://example.org/account"
				import "https://runtime.sdk.nasdanika.org/models/core/role" as role
				import "https://runtime.sdk.nasdanika.org/models/core/lifecycle" as lifecycle
				@role.Role { name: "Owner", assignments: { actors: ann } }
				@lifecycle.Sojourn { stage: approved }
				class Account {}
				""");
		Files.writeString(directory.resolve("bank.xmi"), """
				<?xml version="1.0" encoding="ASCII"?>
				<meta:PackageCatalog xmi:version="2.0" xmlns:xmi="http://www.omg.org/XMI" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
				    xmlns:meta="https://runtime.sdk.nasdanika.org/models/meta"
				    xmlns:role="https://runtime.sdk.nasdanika.org/models/core/role" id="bank">
				  <elementLifecycles id="vocabulary"><stages id="approved"/></elementLifecycles>
				  <actors xsi:type="role:Actor" id="ann"/>
				  <packages xsi:type="meta:PackageCatalog" id="retail">
				    <packages xsi:type="meta:Package" href="account.nmeta#/"/>
				  </packages>
				</meta:PackageCatalog>
				""");
		ResourceSet resourceSet = resourceSet();
		resourceSet.getResource(uri(directory, "bank.xmi"), true);
		Resource resource = resourceSet.getResource(uri(directory, "account.nmeta"), true);
		assertThat(warnings(resource)).isEmpty();
		Package account = (Package) resource.getContents().getFirst();
		EcoreUtil.resolveAll(resourceSet);
		assertThat(account.getPackageCatalog().getId()).isEqualTo("retail");
		assertThat(account.getClassifiers().getFirst().getCurrent()).extracting(Stage::getId).containsExactly("approved");
		assertThat(MetaWriter.unwritable(account)).isEmpty();
		assertThat(MetaWriter.write(account)).contains("@role.Role { name: \"Owner\", assignments: { actors: ann } }\n");

		// Read on its own, the package does not know who Ann is
		assertThat(warnings(resourceSet().getResource(uri(directory, "account.nmeta"), true))).containsExactly(
				"4:52: Unknown actor ann, so @role.Role stays an annotation",
				"5:29: Unknown stage approved, so @lifecycle.Sojourn stays an annotation");
	}

	/** Two facets of one type were annotations with one source, and a reference into the second led to the first. */
	@Test
	public void referencesToTheSecondOccupancy(@TempDir Path directory) throws IOException {
		Files.writeString(directory.resolve("bank.nmeta"), """
				@occupancy.Dimension { id: "jurisdiction" }
				package bank
				import "https://runtime.sdk.nasdanika.org/models/core/occupancy" as occupancy
				@occupancy.Occupancy { jurisdiction: "CA-QC" }
				@occupancy.Occupancy { jurisdiction: "CA-ON" }
				class Account {}
				""");
		ResourceSet resourceSet = resourceSet();
		Package bank = (Package) resourceSet.getResource(uri(directory, "bank.nmeta"), true).getContents().getFirst();
		Occupancy ontario = bank.getClassifiers().getFirst().getOccupancies().get(1);
		assertThat(resourceSet.getEObject(EcoreUtil.getURI(ontario), true)).isSameAs(ontario);
	}

	/** What has no name cannot be referred to in text, so saving fails, and the file is as it was. */
	@Test
	public void whatAFacetCannotSay(@TempDir Path directory) throws IOException {
		Package bank = read("""
				@role.Actor { id: "ann" }
				package bank
				""" + IMPORTS + """
				@role.Role { name: "Owner", assignments: { actors: ann } }
				class Account { string number }
				""");
		((Actor) bank.getActors().getFirst()).setId(null);
		assertThat(MetaWriter.unwritable(bank)).containsExactly("roles");
		Resource resource = resourceSet().createResource(uri(directory, "bank.nmeta"));
		resource.getContents().add(bank);
		assertThatThrownBy(() -> resource.save(null))
			.isInstanceOf(IOException.class)
			.hasMessageContaining("There is no way to write all of roles as text");

		// A type reference has no place for a facet
		bank.getClassifiers().getFirst().getRoles().clear();
		assertThat(MetaWriter.unwritable(bank)).isEmpty();
		Class account = (Class) bank.getClassifiers().getFirst();
		account.getFeatures().getFirst().getType().getOccupancies().add(OccupancyFactory.eINSTANCE.createOccupancy());
		assertThat(MetaWriter.unwritable(bank)).containsExactly("occupancies");
	}

	/** Without a resource and with nothing registered by hand. */
	@Test
	public void writtenFromCode() {
		Package bank = MetaFactory.eINSTANCE.createPackage();
		bank.setName("bank");
		Actor ann = RoleFactory.eINSTANCE.createActor();
		ann.setId("ann-smith");
		bank.getActors().add(ann);
		assertThat(MetaWriter.write(bank)).isEqualTo("""
				@role.Actor { id: "ann-smith" }
				package bank

				import "https://runtime.sdk.nasdanika.org/models/core/role" as role
				""");
	}

}
