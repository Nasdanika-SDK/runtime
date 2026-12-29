package org.nasdanika.sdk.runtime.models.meta.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceImpl;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.meta.Annotation;
import org.nasdanika.sdk.runtime.models.meta.Attribute;
import org.nasdanika.sdk.runtime.models.meta.Class;
import org.nasdanika.sdk.runtime.models.meta.MetaFactory;
import org.nasdanika.sdk.runtime.models.meta.Operation;
import org.nasdanika.sdk.runtime.models.meta.Package;
import org.nasdanika.sdk.runtime.models.meta.PackageCatalog;
import org.nasdanika.sdk.runtime.models.meta.Parameter;
import org.nasdanika.sdk.runtime.models.meta.services.MetaEPackageProvider;

/**
 * References to elements of a package are by their keys: packages by id, annotations by source, and
 * classifiers, features, literals and parameters by name.
 */
public class MetaKeyTests {

	private static final MetaFactory META = MetaFactory.eINSTANCE;

	private static final Pattern TYPE = Pattern.compile("^\\s*(?:abstract\\s+)?(?:class|interface)\\s+(\\w+)");

	private static final Pattern KEYED = Pattern.compile("^\\s*contains\\b.*?\\s\\^?(\\w+)(?:\\s+opposite\\s+\\S+)?\\s+keys\\s+\\^?(\\w+)");

	/** The bridge follows the Xcore file, and what Xcore generates once it does has to be the same. */
	@Test
	public void theKeysAreThoseTheXcoreFileDeclares() throws IOException {
		Map<String, String> declared = new TreeMap<>();
		String type = null;
		for (String line : Files.readAllLines(Path.of("src/main/resources/org/nasdanika/sdk/runtime/models/meta/meta.xcore"))) {
			Matcher typeMatcher = TYPE.matcher(line);
			if (typeMatcher.find()) {
				type = typeMatcher.group(1);
			}
			Matcher keyed = KEYED.matcher(line);
			if (keyed.find()) {
				declared.put(type + "." + keyed.group(1), keyed.group(2));
			}
		}

		Map<String, String> keyed = new TreeMap<>();
		EPackage metaPackage = MetaEPackageProvider.provider();
		for (EClassifier classifier : metaPackage.getEClassifiers()) {
			if (classifier instanceof EClass eClass) {
				for (EReference reference : eClass.getEReferences()) {
					if (!reference.getEKeys().isEmpty()) {
						assertThat(reference.getEKeys()).hasSize(1);
						keyed.put(eClass.getName() + "." + reference.getName(), reference.getEKeys().getFirst().getName());
					}
				}
			}
		}
		assertThat(keyed).isEqualTo(declared)
			.containsEntry("PackageCatalog.packages", "id")
			.containsEntry("Package.classifiers", "name")
			.containsEntry("Class.features", "name")
			.containsEntry("ModelElement.annotations", "source")
			.hasSize(13);
	}

	/** Ids and sources are URIs, so what they have in them has to survive in a fragment. */
	@Test
	public void referencesAreByIdNameAndSource() {
		PackageCatalog catalog = META.createPackageCatalog();
		Package shop = META.createPackage();
		shop.setId("https://example.org/shop?edition=2#a [draft]'s");
		catalog.getPackages().add(shop);
		Class order = META.createClass();
		order.setName("Order");
		shop.getClassifiers().add(order);
		Attribute number = META.createAttribute();
		number.setName("number");
		order.getFeatures().add(number);
		Annotation annotation = META.createAnnotation();
		annotation.setSource("urn:org.nasdanika");
		number.getAnnotations().add(annotation);

		Resource resource = new XMIResourceImpl(URI.createURI("catalog.xmi"));
		resource.getContents().add(catalog);
		String fragment = resource.getURIFragment(annotation);
		assertThat(fragment)
			.startsWith("//@packages[id='")
			.endsWith("']/@classifiers[name='Order']/@features[name='number']/@annotations[source='urn%3Aorg.nasdanika']");

		// Elements added before them would change positions
		catalog.getPackages().addFirst(META.createPackage());
		shop.getClassifiers().addFirst(META.createEnum());
		order.getFeatures().addFirst(META.createReference());
		number.getAnnotations().addFirst(META.createAnnotation());
		assertThat(resource.getEObject(fragment)).isSameAs(annotation);

		// References by position, as written before there were keys, are still read
		assertThat(resource.getEObject("//@packages.1/@classifiers.1/@features.1")).isSameAs(number);
	}

	/** Overloaded operations have one name, so they are by position, and what is in them is by name. */
	@Test
	public void operationsAreByPosition() {
		Package shop = META.createPackage();
		Class order = META.createClass();
		order.setName("Order");
		shop.getClassifiers().add(order);
		for (String parameterName : List.of("rate", "code")) {
			Operation discount = META.createOperation();
			discount.setName("discount");
			Parameter parameter = META.createParameter();
			parameter.setName(parameterName);
			discount.getParameters().add(parameter);
			order.getOperations().add(discount);
		}

		Resource resource = new XMIResourceImpl(URI.createURI("shop.xmi"));
		resource.getContents().add(shop);
		Parameter code = order.getOperations().getLast().getParameters().getFirst();
		assertThat(resource.getURIFragment(code)).isEqualTo("//@classifiers[name='Order']/@operations.1/@parameters[name='code']");
		assertThat(resource.getEObject(resource.getURIFragment(code))).isSameAs(code);
		assertThat(KeySupport.check(shop)).isEmpty();
	}

}
