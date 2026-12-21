package org.nasdanika.sdk.runtime.models.document.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EEnumLiteral;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EModelElement;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EParameter;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.ETypeParameter;
import org.eclipse.emf.ecore.EcoreFactory;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.Document;
import org.nasdanika.sdk.runtime.models.core.Section;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.document.DocumentPackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.example.ExamplePackage;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;
import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;
import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;
import org.nasdanika.sdk.runtime.models.document.asciidoc.AsciiDocWriter;
import org.nasdanika.sdk.runtime.models.document.ecore.EcoreReference;

class EcoreReferenceTests {

	private static final EcoreFactory FACTORY = EcoreFactory.eINSTANCE;
	private static final EcorePackage ECORE = EcorePackage.eINSTANCE;

	@Test
	void everythingAPackageCanHave() {
		EPackage shop = ePackage("shop", "The words of a *shop*.");

		EClass item = eClass(shop, "Item", "* Something for sale.\n\nFor example, `{name}`.");
		item.setAbstract(true);
		EAttribute sku = attribute(item, "sku", ECORE.getEString(), "* The number of the item.");
		sku.setID(true);
		sku.setLowerBound(1);
		EAttribute price = attribute(item, "price", ECORE.getEDouble(), null);
		price.setDefaultValueLiteral("0.0");
		EAttribute total = attribute(item, "total", ECORE.getEDouble(), "Computed.");
		total.setDerived(true);
		total.setChangeable(false);
		total.setTransient(true);

		EClass order = eClass(shop, "Order", null);
		EReference lines = reference(order, "lines", item, true);
		lines.setLowerBound(1);
		lines.setUpperBound(-1);
		EReference in = reference(item, "in", order, false);
		in.setEOpposite(lines);
		lines.setEOpposite(in);

		EClass book = eClass(shop, "Book", null);
		book.getESuperTypes().add(item);

		EClass box = eClass(shop, "Box", "A box of something.");
		ETypeParameter content = typeParameter("T");
		box.getETypeParameters().add(content);
		EOperation open = FACTORY.createEOperation();
		open.setName("open");
		EGenericType ofContent = FACTORY.createEGenericType();
		ofContent.setETypeParameter(content);
		open.setEGenericType(ofContent);
		document(open, "Opens the box.");
		EParameter tool = parameter("tool", ECORE.getEString(), "What to open it with.\nA knife will do.");
		EGenericType boxOfAnything = FACTORY.createEGenericType();
		boxOfAnything.setEClassifier(box);
		boxOfAnything.getETypeArguments().add(FACTORY.createEGenericType());
		EParameter other = parameter("other", null, null);
		other.setEGenericType(boxOfAnything);
		open.getEParameters().addAll(List.of(tool, other));
		EDataType problem = eDataType(shop, "Problem", "java.lang.Exception");
		open.getEExceptions().add(problem);
		EOperation close = FACTORY.createEOperation();
		close.setName("close");
		box.getEOperations().addAll(List.of(open, close));

		EEnum size = FACTORY.createEEnum();
		size.setName("Size");
		size.getELiterals().addAll(List.of(literal("S", "S", "Small."), literal("XL", "extra-large", null)));
		EEnum color = FACTORY.createEEnum();
		color.setName("Color");
		color.getELiterals().add(literal("RED", "RED", null));
		shop.getEClassifiers().addAll(List.of(size, color));

		String asciiDoc = write(new EcoreReference(shop)).get("shop");
		assertThat(asciiDoc).isEqualTo("""
				[#shop-reference]
				= shop reference

				The words of a __shop__.

				Namespace URI: ``urn:shop``

				[#shop-Item]
				== Item

				Something for sale.

				For example, ``&#123;name&#125;``.

				Abstract class. Extended by <<shop-Book,Book>>.

				[%header]
				[cols="3,3,5"]
				|===
				|Feature
				|Type
				|Description

				|``sku``
				|String&#91;1&#93;
				a|
				The number of the item.

				Identifies the object.

				|``price``
				|double
				|Default: ``0.0``.

				|``total``
				|double
				a|
				Computed.

				Derived. Read-only.

				|``in``
				|container <<shop-Order,Order>>
				|Opposite of ``lines`` of <<shop-Order,Order>>.
				|===

				[#shop-Order]
				== Order

				Class.

				[%header]
				[cols="3,3,5"]
				|===
				|Feature
				|Type
				|Description

				|``lines``
				|contains <<shop-Item,Item>>&#91;1..&#42;&#93;
				|Opposite of ``in`` of <<shop-Item,Item>>.
				|===

				[#shop-Book]
				== Book

				Class, extends <<shop-Item,Item>>.

				[#shop-Box]
				== Box

				A box of something.

				Class&#60;T&#62;.

				[%header]
				[cols="3,3,5"]
				|===
				|Operation
				|Returns
				|Description

				|``open``(``tool``: String, ``other``: <<shop-Box,Box>>&#60;?&#62;)
				|T
				a|
				Opens the box.

				* ``tool``: What to open it with.
				A knife will do.

				Throws <<shop-Problem,Problem>>.

				|``close``()
				|void
				|
				|===

				[#shop-Problem]
				== Problem

				Data type, ``java.lang.Exception`` in Java.

				[#shop-Size]
				== Size

				Enumeration.

				[%header]
				[cols="1,3"]
				|===
				|Literal
				|Description

				|``S``
				|Small.

				|``XL``
				|Written as ``extra-large``.
				|===

				[#shop-Color]
				== Color

				Enumeration.

				[%header]
				[cols="1"]
				|===
				|Literal

				|``RED``
				|===
				""");
		render(asciiDoc);
	}

	@Test
	void onlyWhatIsPublishedTogetherIsLinked() {
		EPackage library = ePackage("library", null);
		EClass book = eClass(library, "Book", null);
		EPackage shop = ePackage("shop", null);
		eClass(shop, "Book", null).getESuperTypes().add(book);

		assertThat(write(new EcoreReference(shop)).get("shop")).contains("Class, extends library.Book.");
		assertThat(write(new EcoreReference(library, shop)).get("shop")).contains("Class, extends <<library-Book,library.Book>>.");
	}

	@Test
	void subpackagesAreDocumentedToo() {
		EPackage shop = ePackage("shop", null);
		EPackage stock = ePackage("stock", null);
		shop.getESubpackages().add(stock);
		assertThat(new EcoreReference(shop).documents()).containsOnlyKeys("shop", "stock");
	}

	@Test
	void anchorsAreUnique() {
		EPackage one = ePackage("shop", null);
		EPackage another = ePackage("shop", null);
		another.setNsURI("urn:shop-2");
		assertThatThrownBy(() -> new EcoreReference(one, another)).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("urn:shop-2");

		EcoreReference reference = new EcoreReference(one, another) {

			@Override
			protected String prefix(EPackage ePackage) {
				return ePackage.getNsURI().substring("urn:".length());
			}

		};
		assertThat(reference.documents()).containsOnlyKeys("shop", "shop-2");
	}

	@Test
	void iam() throws IOException {
		Document document = new EcoreReference(IamPackage.eINSTANCE).documents().get("iam");
		List<Section> sections = document.getRepresentations().stream().filter(Section.class::isInstance).map(Section.class::cast).toList();
		assertThat(sections).extracting(Section::getTitle).containsExactlyElementsOf(IamPackage.eINSTANCE.getEClassifiers().stream().map(EClassifier::getName).toList());
		assertThat(sections.getFirst().getRepresents()).containsExactly(IamPackage.Literals.ACTION);

		String asciiDoc = new AsciiDocWriter().write(document);
		assertThat(asciiDoc)
				.contains("Something that can be done to a protected element") // And not the divider that was before it
				.contains("Class, extends base.ModelElement, occupancy.Situated.")
				.contains("|``children``\n|contains <<iam-Action,Action>>&#91;&#42;&#93;");
		render(asciiDoc);
	}

	/**
	 * The packages of the core module as one book, which is how the packages are read. Written to
	 * {@code target/reference} to look at.
	 */
	@Test
	void core() throws IOException {
		Map<String, Document> documents = new EcoreReference(BasePackage.eINSTANCE, RelatedPackage.eINSTANCE, ChangePackage.eINSTANCE, OccupancyPackage.eINSTANCE,
				KindPackage.eINSTANCE, EnterprisePackage.eINSTANCE, DocumentPackage.eINSTANCE, ChartPackage.eINSTANCE, ExamplePackage.eINSTANCE,
				RolePackage.eINSTANCE, IamPackage.eINSTANCE, SealPackage.eINSTANCE, LifecyclePackage.eINSTANCE, CorePackage.eINSTANCE).documents();
		assertThat(documents).hasSize(14);
		AsciiDocWriter writer = new AsciiDocWriter();
		for (Map.Entry<String, Document> document: documents.entrySet()) {
			writer.write(document.getValue(), Path.of("target", "reference", document.getKey() + ".adoc"));
		}
		String book = documents.values().stream().map(writer::write).collect(Collectors.joining("\n"));
		String html = render("= Core\n:doctype: book\n\n:leveloffset: +1\n\n" + book);
		assertThat(html).contains("id=\"iam-Principal\"", "href=\"#iam-Principal\"", "href=\"#base-ModelElement\"");
	}

	private static Map<String, String> write(EcoreReference reference) {
		AsciiDocWriter writer = new AsciiDocWriter();
		return reference.documents().entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> writer.write(entry.getValue())));
	}

	private static String render(String asciiDoc) {
		try (Rendering rendering = new Rendering()) {
			return rendering.asciiDoc(asciiDoc);
		}
	}

	// Ecore

	private static EPackage ePackage(String name, String documentation) {
		EPackage ePackage = FACTORY.createEPackage();
		ePackage.setName(name);
		ePackage.setNsPrefix(name);
		ePackage.setNsURI("urn:" + name);
		document(ePackage, documentation);
		return ePackage;
	}

	private static void document(EModelElement element, String documentation) {
		if (documentation != null) {
			EcoreUtil.setDocumentation(element, documentation);
		}
	}

	private static EClass eClass(EPackage ePackage, String name, String documentation) {
		EClass eClass = FACTORY.createEClass();
		eClass.setName(name);
		document(eClass, documentation);
		ePackage.getEClassifiers().add(eClass);
		return eClass;
	}

	private static EDataType eDataType(EPackage ePackage, String name, String type) {
		EDataType dataType = FACTORY.createEDataType();
		dataType.setName(name);
		dataType.setInstanceTypeName(type);
		ePackage.getEClassifiers().add(dataType);
		return dataType;
	}

	private static EAttribute attribute(EClass eClass, String name, EDataType type, String documentation) {
		EAttribute attribute = FACTORY.createEAttribute();
		attribute.setName(name);
		attribute.setEType(type);
		document(attribute, documentation);
		eClass.getEStructuralFeatures().add(attribute);
		return attribute;
	}

	private static EReference reference(EClass eClass, String name, EClass type, boolean containment) {
		EReference reference = FACTORY.createEReference();
		reference.setName(name);
		reference.setEType(type);
		reference.setContainment(containment);
		eClass.getEStructuralFeatures().add(reference);
		return reference;
	}

	private static EParameter parameter(String name, EClassifier type, String documentation) {
		EParameter parameter = FACTORY.createEParameter();
		parameter.setName(name);
		if (type != null) {
			parameter.setEType(type);
		}
		document(parameter, documentation);
		return parameter;
	}

	private static ETypeParameter typeParameter(String name) {
		ETypeParameter typeParameter = FACTORY.createETypeParameter();
		typeParameter.setName(name);
		return typeParameter;
	}

	private static EEnumLiteral literal(String name, String literal, String documentation) {
		EEnumLiteral enumLiteral = FACTORY.createEEnumLiteral();
		enumLiteral.setName(name);
		enumLiteral.setLiteral(literal);
		document(enumLiteral, documentation);
		return enumLiteral;
	}

}
