package org.nasdanika.sdk.runtime.models.document.ecore;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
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
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.ETypeParameter;
import org.eclipse.emf.ecore.ETypedElement;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Document;
import org.nasdanika.sdk.runtime.models.core.Section;
import org.nasdanika.sdk.runtime.models.core.document.DocumentFactory;
import org.nasdanika.sdk.runtime.models.core.document.Row;
import org.nasdanika.sdk.runtime.models.core.document.Table;
import org.nasdanika.sdk.runtime.models.core.document.Text;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterpriseFactory;
import org.nasdanika.sdk.runtime.models.core.enterprise.Representation;
import org.nasdanika.sdk.runtime.models.document.asciidoc.AsciiDocWriter;

/**
 * Makes the reference of Ecore packages as documents, one for each package: a section for each
 * classifier with its documentation, and tables of its features, operations or literals.
 *
 * <p>
 * The input is the package and not its source, so it does not matter whether it was written in Xcore
 * or Ecore, and a generated package needs no parser. Documentation is where the GenModel annotation has
 * it, and is Markdown. Xcore puts comments there if {@code suppressGenModelAnnotations} is
 * {@code "false"}.
 *
 * <p>
 * All the text in the documents is Markdown too, links included. A type is a link if its package is one
 * of the packages of this reference, which are those that are published together, such as in one book.
 * The target of the link is the anchor of the type's section: the name of its package and its own name,
 * {@code iam-Principal}. Text around the reference can use the same anchors.
 *
 * <p>
 * What a classifier inherits is not repeated: its supertypes are named, and are links where they can be.
 */
public class EcoreReference {

	/** Xcore keeps the second asterisk of a comment that starts with two of them. */
	private static final Pattern LEADING_ASTERISK = Pattern.compile("\\A\\s*\\*(?=\\s|\\z)");

	private final Map<String, EPackage> packages = new LinkedHashMap<>();

	public EcoreReference(EPackage... packages) {
		this(List.of(packages));
	}

	/**
	 * @param packages Packages that are documented together. Their subpackages are added to them
	 */
	public EcoreReference(Collection<? extends EPackage> packages) {
		packages.forEach(this::add);
	}

	private void add(EPackage ePackage) {
		EPackage existing = packages.putIfAbsent(prefix(ePackage), ePackage);
		if (existing != null && existing != ePackage) {
			throw new IllegalArgumentException("Anchors of " + existing.getNsURI() + " and " + ePackage.getNsURI() + " would be the same: both start with " + prefix(ePackage));
		}
		ePackage.getESubpackages().forEach(this::add);
	}

	/**
	 * What the anchors of a package start with, and the name of its file. The name of the package, unless
	 * overridden: packages with the same name cannot be in one reference then. Called by the constructor.
	 */
	protected String prefix(EPackage ePackage) {
		return ePackage.getName();
	}

	/**
	 * @return The anchor of the section of a classifier
	 */
	public String anchor(EClassifier classifier) {
		return prefix(classifier.getEPackage()) + "-" + classifier.getName();
	}

	/**
	 * @return Documents by the names of their files, without extensions, in the order of the packages
	 */
	public Map<String, Document> documents() {
		Map<String, Document> documents = new LinkedHashMap<>();
		packages.forEach((prefix, ePackage) -> documents.put(prefix, document(prefix, ePackage)));
		return documents;
	}

	private Document document(String prefix, EPackage ePackage) {
		Document document = CoreFactory.eINSTANCE.createDocument();
		document.setId(prefix + "-reference");
		document.setName(ePackage.getName() + " reference");

		Representation introduction = EnterpriseFactory.eINSTANCE.createRepresentation();
		introduction.getRepresents().add(ePackage);
		String documentation = documentation(ePackage);
		if (!documentation.isEmpty()) {
			introduction.getElements().add(text(documentation));
		}
		introduction.getElements().add(text("Namespace URI: " + code(ePackage.getNsURI())));
		document.getRepresentations().add(introduction);

		for (EClassifier classifier: ePackage.getEClassifiers()) {
			document.getRepresentations().add(section(classifier));
		}
		return document;
	}

	private Section section(EClassifier classifier) {
		Section section = CoreFactory.eINSTANCE.createSection();
		section.setId(anchor(classifier));
		section.setTitle(classifier.getName());
		section.getRepresents().add(classifier);
		String documentation = documentation(classifier);
		if (!documentation.isEmpty()) {
			section.getElements().add(text(documentation));
		}
		switch (classifier) {
			case EClass type -> {
				section.getElements().add(text(kind(type)));
				features(type, section);
				operations(type, section);
			}
			case EEnum enumeration -> literals(enumeration, section);
			case EDataType type -> section.getElements().add(text("Data type"
					+ typeParameters(type.getETypeParameters())
					+ (type.getInstanceTypeName() == null ? "." : ", " + code(type.getInstanceTypeName()) + " in Java.")));
			default -> throw new IllegalArgumentException("Unknown kind of classifier: " + classifier);
		}
		return section;
	}

	// Classes

	private String kind(EClass type) {
		StringBuilder kind = new StringBuilder(type.isInterface() ? "Interface" : type.isAbstract() ? "Abstract class" : "Class");
		kind.append(typeParameters(type.getETypeParameters()));
		if (!type.getEGenericSuperTypes().isEmpty()) {
			kind.append(", extends ").append(type.getEGenericSuperTypes().stream().map(superType -> type(superType, type.getEPackage())).collect(Collectors.joining(", ")));
		}
		kind.append(".");
		List<EClass> subTypes = packages.values().stream()
				.flatMap(ePackage -> ePackage.getEClassifiers().stream())
				.filter(EClass.class::isInstance)
				.map(EClass.class::cast)
				.filter(candidate -> candidate.getESuperTypes().contains(type))
				.toList();
		if (!subTypes.isEmpty()) {
			kind.append(" Extended by ").append(subTypes.stream().map(subType -> classifier(subType, type.getEPackage())).collect(Collectors.joining(", "))).append(".");
		}
		return kind.toString();
	}

	private void features(EClass type, Section section) {
		List<List<String>> rows = new ArrayList<>();
		for (EStructuralFeature feature: type.getEStructuralFeatures()) {
			rows.add(List.of(code(feature.getName()), featureType(feature), paragraphs(documentation(feature), rules(feature))));
		}
		table(section, List.of("Feature", "Type", "Description"), rows);
	}

	/**
	 * As in Xcore, where the first word says whether the value is a part of the object or is elsewhere.
	 */
	private String featureType(EStructuralFeature feature) {
		String relation = feature instanceof EReference reference ? reference.isContainment() ? "contains " : reference.isContainer() ? "container " : "refers " : "";
		return relation + type(feature, feature.getEContainingClass().getEPackage());
	}

	private String rules(EStructuralFeature feature) {
		List<String> rules = new ArrayList<>();
		if (feature instanceof EAttribute attribute && attribute.isID()) {
			rules.add("Identifies the object.");
		}
		if (feature instanceof EReference reference && reference.getEOpposite() != null) {
			EReference opposite = reference.getEOpposite();
			rules.add("Opposite of " + code(opposite.getName()) + " of " + classifier(opposite.getEContainingClass(), feature.getEContainingClass().getEPackage()) + ".");
		}
		if (feature.isDerived()) {
			rules.add("Derived.");
		}
		if (!feature.isChangeable()) {
			rules.add("Read-only.");
		}
		if (feature.isTransient() && !feature.isDerived() && !(feature instanceof EReference reference && reference.isContainer())) {
			rules.add("Not saved.");
		}
		if (feature.getDefaultValueLiteral() != null) {
			rules.add("Default: " + code(feature.getDefaultValueLiteral()) + ".");
		}
		return String.join(" ", rules);
	}

	private void operations(EClass type, Section section) {
		List<List<String>> rows = new ArrayList<>();
		for (EOperation operation: type.getEOperations()) {
			EPackage from = type.getEPackage();
			String signature = code(operation.getName()) + typeParameters(operation.getETypeParameters()) + "("
					+ operation.getEParameters().stream().map(parameter -> code(parameter.getName()) + ": " + type(parameter, from)).collect(Collectors.joining(", ")) + ")";
			String parameters = operation.getEParameters().stream()
					.filter(parameter -> !documentation(parameter).isEmpty())
					.map(this::parameter)
					.collect(Collectors.joining("\n"));
			String exceptions = operation.getEGenericExceptions().isEmpty() ? "" : "Throws "
					+ operation.getEGenericExceptions().stream().map(exception -> type(exception, from)).collect(Collectors.joining(", ")) + ".";
			rows.add(List.of(signature, operation.getEGenericType() == null ? "void" : type(operation, from), paragraphs(documentation(operation), parameters, exceptions)));
		}
		table(section, List.of("Operation", "Returns", "Description"), rows);
	}

	private String parameter(EParameter parameter) {
		return "- " + code(parameter.getName()) + ": " + documentation(parameter).lines().collect(Collectors.joining("\n  "));
	}

	// Enumerations

	private void literals(EEnum enumeration, Section section) {
		section.getElements().add(text("Enumeration."));
		List<List<String>> rows = new ArrayList<>();
		for (EEnumLiteral literal: enumeration.getELiterals()) {
			String writtenAs = literal.getLiteral().equals(literal.getName()) ? "" : "Written as " + code(literal.getLiteral()) + ".";
			rows.add(List.of(code(literal.getName()), paragraphs(documentation(literal), writtenAs)));
		}
		table(section, List.of("Literal", "Description"), rows);
	}

	// Types

	private String type(ETypedElement element, EPackage from) {
		return element.getEGenericType() == null ? "undefined" : type(element.getEGenericType(), from) + multiplicity(element);
	}

	private String type(EGenericType type, EPackage from) {
		if (type.getETypeParameter() != null) {
			return escape(type.getETypeParameter().getName());
		}
		if (type.getEClassifier() == null) {
			return type.getEUpperBound() != null ? "? extends " + type(type.getEUpperBound(), from)
					: type.getELowerBound() != null ? "? super " + type(type.getELowerBound(), from)
					: "?";
		}
		return classifier(type.getEClassifier(), from) + (type.getETypeArguments().isEmpty() ? ""
				: escape("<") + type.getETypeArguments().stream().map(argument -> type(argument, from)).collect(Collectors.joining(", ")) + escape(">"));
	}

	private String typeParameters(List<ETypeParameter> parameters) {
		return parameters.isEmpty() ? "" : escape("<" + parameters.stream().map(ETypeParameter::getName).collect(Collectors.joining(", ")) + ">");
	}

	/**
	 * With the name of the package if it is another one, since the core model specializes classes of
	 * others under the same names. Data types of Ecore have the names they have in Xcore and Java.
	 */
	private String classifier(EClassifier classifier, EPackage from) {
		EPackage ePackage = classifier.getEPackage();
		if (ePackage == EcorePackage.eINSTANCE) {
			return escape(classifier instanceof EDataType && classifier.getInstanceClass() != null ? classifier.getInstanceClass().getSimpleName() : classifier.getName());
		}
		if (ePackage == null) {
			return escape(String.valueOf(classifier.getName()));
		}
		String name = escape(ePackage == from ? classifier.getName() : ePackage.getName() + "." + classifier.getName());
		return packages.get(prefix(ePackage)) == ePackage ? "[" + name + "](#" + anchor(classifier) + ")" : name;
	}

	private static String multiplicity(ETypedElement element) {
		int lower = element.getLowerBound();
		int upper = element.getUpperBound();
		if (lower == 0 && upper == 1) {
			return "";
		}
		String many = upper < 0 ? "*" : String.valueOf(upper);
		return escape("[" + (lower == upper || lower == 0 && upper < 0 ? many : lower + ".." + many) + "]");
	}

	// Documentation

	/**
	 * @return Markdown, empty if there is none
	 */
	protected String documentation(EModelElement element) {
		String documentation = EcoreUtil.getDocumentation(element);
		return documentation == null ? "" : LEADING_ASTERISK.matcher(documentation.replace("\r\n", "\n")).replaceFirst("").strip();
	}

	private static String paragraphs(String... paragraphs) {
		return List.of(paragraphs).stream().filter(paragraph -> !paragraph.isEmpty()).collect(Collectors.joining("\n\n"));
	}

	private static String code(String text) {
		String fence = text.contains("`") ? "``" : "`";
		String space = text.startsWith("`") || text.endsWith("`") ? " " : "";
		return fence + space + text + space + fence;
	}

	private static String escape(String text) {
		return text.replaceAll("([\\\\`*_\\[\\]<>])", "\\\\$1");
	}

	// Document model

	private static Text text(String markdown) {
		Text text = DocumentFactory.eINSTANCE.createText();
		text.setText(markdown);
		text.setFormat(AsciiDocWriter.MARKDOWN);
		return text;
	}

	/**
	 * Adds a table, without its last column if there is nothing in it.
	 */
	private static void table(Section section, List<String> header, List<List<String>> rows) {
		if (rows.isEmpty()) {
			return;
		}
		int columns = rows.stream().allMatch(row -> row.getLast().isEmpty()) ? header.size() - 1 : header.size();
		Table table = DocumentFactory.eINSTANCE.createTable();
		table.getAttributes().put(AsciiDocWriter.ATTRIBUTE_PREFIX + "cols", columns == 3 ? "3,3,5" : header.size() == 3 ? "1,1" : columns == 2 ? "1,3" : "1");
		header.subList(0, columns).forEach(cell -> table.getHeader().add(cell(cell)));
		for (List<String> cells: rows) {
			Row row = DocumentFactory.eINSTANCE.createRow();
			cells.subList(0, columns).forEach(cell -> row.getCells().add(cell(cell)));
			table.getRows().add(row);
		}
		section.getElements().add(table);
	}

	private static Representation cell(String markdown) {
		Representation cell = EnterpriseFactory.eINSTANCE.createRepresentation();
		if (!markdown.isEmpty()) {
			cell.getElements().add(text(markdown));
		}
		return cell;
	}

}
