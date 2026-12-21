package org.nasdanika.sdk.runtime.models.markdown.tests.book;

import static org.nasdanika.sdk.runtime.models.markdown.tests.book.Pages.all;
import static org.nasdanika.sdk.runtime.models.markdown.tests.book.Pages.attribute;
import static org.nasdanika.sdk.runtime.models.markdown.tests.book.Pages.rows;
import static org.nasdanika.sdk.runtime.models.markdown.tests.book.Pages.title;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.EcoreFactory;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.nasdanika.sdk.runtime.common.capability.emf.ResourceContentsHandler;
import org.nasdanika.sdk.runtime.models.markdown.Document;
import org.nasdanika.sdk.runtime.models.markdown.Heading;
import org.nasdanika.sdk.runtime.models.markdown.HeadingLevel;
import org.nasdanika.sdk.runtime.models.markdown.Link;
import org.nasdanika.sdk.runtime.models.markdown.Paragraph;
import org.nasdanika.sdk.runtime.models.markdown.TableCell;
import org.nasdanika.sdk.runtime.models.markdown.TableRow;

/**
 * A page as an Ecore package: a class for a heading, with a feature for a row of its table.
 */
// tag::handler[]
public class EcoreContentsHandler implements ResourceContentsHandler<EObject[]> {

	private static final Map<String, EClassifier> TYPES = Map.of(
			"text", EcorePackage.Literals.ESTRING,
			"number", EcorePackage.Literals.EINT);

	private final ResourceContentsHandler<Document> source;

	public EcoreContentsHandler(ResourceContentsHandler<Document> source) {
		this.source = source;
	}

	@Override
	public Order getOrder() {
		return source.getOrder().add(0); // <1>
	}

	@Override
	public EObject[] load(InputStream in, Map<?, ?> options) throws IOException {
		Document page = source.load(in, options); // <2>
		Heading top = all(page, Heading.class).findFirst()
			.orElseThrow(() -> new IOException("The page needs a heading"));

		EPackage ePackage = EcoreFactory.eINSTANCE.createEPackage();
		ePackage.setName(anchor(top));
		ePackage.setNsPrefix(anchor(top));
		ePackage.setNsURI(attribute(top, "uri")
			.orElseThrow(() -> new IOException("The first heading needs a uri attribute")));

		List<Heading> sections = all(page, Heading.class)
			.filter(section -> section.getLevel() == HeadingLevel.H2) // <3>
			.toList();
		Map<String, EClass> classes = new HashMap<>();
		for (Heading section : sections) {
			EClass eClass = EcoreFactory.eINSTANCE.createEClass();
			eClass.setName(title(section));
			all(section, Paragraph.class).findFirst()
				.ifPresent(text -> EcoreUtil.setDocumentation(eClass, text.getChars().strip()));
			ePackage.getEClassifiers().add(eClass);
			classes.put(anchor(section), eClass);
		}
		for (Heading section : sections) { // <4>
			EClass eClass = classes.get(anchor(section));
			for (TableRow row : rows(section)) {
				eClass.getEStructuralFeatures().add(feature(row, classes));
			}
		}
		return new EObject[] { ePackage };
	}
	// end::handler[]

	// tag::feature[]
	private static EStructuralFeature feature(TableRow row, Map<String, EClass> classes)
			throws IOException {

		List<TableCell> cells = all(row, TableCell.class).toList();
		TableCell type = cells.get(1);
		Link link = all(type, Link.class).findFirst().orElse(null);
		EClassifier eType = link == null
			? TYPES.get(type.getText())
			: classes.get(link.getAnchorRef()); // <1>
		if (eType == null) {
			int line = type.getStartLineNumber() + 1;
			throw new IOException("Line " + line + ": there is no type " + type.getText()); // <2>
		}

		EStructuralFeature feature = link == null
			? EcoreFactory.eINSTANCE.createEAttribute()
			: EcoreFactory.eINSTANCE.createEReference();
		feature.setName(cells.get(0).getText());
		feature.setEType(eType);
		EcoreUtil.setDocumentation(feature, cells.get(2).getText());
		return feature;
	}

	/** What a Git host makes of a heading for links to it. */
	private static String anchor(Heading section) {
		return title(section).toLowerCase(Locale.ROOT).replace(' ', '-');
	}
	// end::feature[]

}
