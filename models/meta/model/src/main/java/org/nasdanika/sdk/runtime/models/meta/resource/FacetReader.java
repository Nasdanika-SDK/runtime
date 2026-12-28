package org.nasdanika.sdk.runtime.models.meta.resource;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.antlr.v4.runtime.ParserRuleContext;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EEnumLiteral;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.TextDocument;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionReference;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Position;
import org.nasdanika.sdk.runtime.models.core.occupancy.Region;
import org.nasdanika.sdk.runtime.models.meta.ModelElement;
import org.nasdanika.sdk.runtime.models.meta.parser.MetaParser.*;

/**
 * Reads facets whose types are classes of EMF models, such as the role and the occupancy models of
 * core, into the aspects of elements: {@code @role.Role { ... }} becomes a role of the element. An
 * object literal is an object of its class, with a property for a feature.
 *
 * <p>
 * It is done in two steps, because a facet can refer to what another one defines, wherever in the
 * file it is. First the objects are built and put in the aspects, then the names in them are
 * resolved. A facet with a problem in either step is taken out, and {@link #problems} says why:
 * a facet is read as a whole or not at all.
 */
final class FacetReader {

	static {
		CorePackage.eINSTANCE.eClass(); // Registers itself. Meta itself refers only to the other packages of core
	}

	record Problem(ParserRuleContext ctx, String message) {}

	/** A facet of an element, with the names in it that are to be resolved. */
	private static final class Facet {

		private final ModelElement element;
		private final EReference aspect;
		private final List<Name> names = new ArrayList<>();
		private final List<Point> points = new ArrayList<>();
		private final List<Problem> problems = new ArrayList<>();
		private EObject object;

		private Facet(ModelElement element, EReference aspect) {
			this.element = element;
			this.aspect = aspect;
		}

		private void problem(ParserRuleContext ctx, String message) {
			Problem problem = new Problem(ctx, message);
			if (!problems.contains(problem)) { // The start and the end of a point are one value
				problems.add(problem);
			}
		}

	}

	/** A reference that is written as a name. */
	private static final class Name {

		private final ParserRuleContext ctx;
		private final EObject owner;
		private final EReference feature;
		private final String text;
		private EObject target;

		private Name(ParserRuleContext ctx, EObject owner, EReference feature, String text) {
			this.ctx = ctx;
			this.owner = owner;
			this.feature = feature;
			this.text = text;
		}

	}

	/** A coordinate that is written as text: a value, or a position if its dimension has positions. */
	private record Point(ParserRuleContext ctx, Extent extent, Coordinate coordinate, String text) {}

	private final Function<QualifiedTypeNameContext, EClass> types;
	private final FacetNames names;
	private final Map<FacetContext, Facet> facets = new LinkedHashMap<>();
	private final Map<EObject, EObject> targets = new IdentityHashMap<>(); // Of references, before they are set

	/**
	 * @param types The class of an EMF model that a type name is, or null
	 */
	FacetReader(Function<QualifiedTypeNameContext, EClass> types, FacetNames names) {
		this.types = types;
		this.names = names;
	}

	// --- Objects ---

	/**
	 * @return The object that is now in an aspect of the element. Null if the facet has problems, and if
	 * its type is not one of an aspect of the element
	 */
	EObject read(ModelElement element, FacetContext ctx) {
		EClass type = types.apply(ctx.qualifiedTypeName());
		EReference aspect = type == null ? null : FacetNames.aspect(element.eClass(), type);
		if (aspect == null) {
			return null;
		}
		Facet facet = new Facet(element, aspect);
		facets.put(ctx, facet);
		facet.object = object(facet, ctx.objectLiteral(), type);
		if (!aspect.isMany() && element.eIsSet(aspect)) {
			facet.problem(ctx, "There is one " + aspect.getName() + " already");
		}
		if (!facet.problems.isEmpty()) {
			return null;
		}
		add(element, aspect, facet.object);
		return facet.object;
	}

	private EObject object(Facet facet, ObjectLiteralContext ctx, EClass type) {
		if (type.isAbstract() || type.isInterface()) {
			facet.problem(ctx, type.getName() + " is abstract, write the class of the object, Type { }");
			return null;
		}
		EObject object = EcoreUtil.create(type);
		properties(facet, ctx, object);
		return object;
	}

	private void properties(Facet facet, ObjectLiteralContext ctx, EObject object) {
		Set<String> keys = new HashSet<>();
		for (PropertyContext property: ctx.property()) {
			String key = property.name() == null ? MetaReader.string(property.STRING()) : MetaReader.name(property.name());
			EStructuralFeature feature = object.eClass().getEStructuralFeature(key);
			if (!keys.add(key)) {
				facet.problem(property, "There is one " + key + " already");
			} else if (feature != null && FacetNames.isProperty(feature)) {
				values(facet, object, feature, property.value());
			} else if (feature == null && object instanceof Region region) {
				extent(facet, region, key, property);
			} else {
				facet.problem(property, object.eClass().getName() + " has no feature " + key);
			}
		}
	}

	/** One value for a feature that can have many is a list of one. */
	private void values(Facet facet, EObject owner, EStructuralFeature feature, ValueContext ctx) {
		if (ctx instanceof ListValueContext list) {
			if (feature.isMany()) {
				list.value().forEach(item -> value(facet, owner, feature, item));
			} else {
				facet.problem(ctx, feature.getName() + " is one value and not a list");
			}
		} else if (!(ctx instanceof NullValueContext)) { // Null leaves the feature unset
			value(facet, owner, feature, ctx);
		}
	}

	private void value(Facet facet, EObject owner, EStructuralFeature feature, ValueContext ctx) {
		String text = text(ctx);
		switch (feature) {
			case EAttribute attribute when text != null -> attribute(facet, owner, attribute, text, ctx);
			case EReference reference when reference.isContainment() -> {
				EObject contained = contained(facet, owner, reference, text, ctx);
				if (contained != null) {
					add(owner, reference, contained);
				}
			}
			case EReference reference when text != null -> facet.names.add(new Name(ctx, owner, reference, text));
			default -> facet.problem(ctx, feature.getName() + " is " + label(feature) + ", which is written as a name or a value");
		}
	}

	private static void attribute(Facet facet, EObject owner, EAttribute attribute, String text, ValueContext ctx) {
		try {
			Object value;
			if (attribute.getEAttributeType() instanceof EEnum enumeration) {
				EEnumLiteral literal = enumeration.getEEnumLiteral(text);
				if (literal == null) {
					literal = enumeration.getEEnumLiteralByLiteral(text);
				}
				value = literal == null ? null : literal.getInstance();
			} else {
				value = EcoreUtil.createFromString(attribute.getEAttributeType(), text);
			}
			if (value == null) {
				facet.problem(ctx, text + " is not " + label(attribute));
			} else {
				add(owner, attribute, value);
			}
		} catch (RuntimeException e) { // What a data type throws for text that is not a value of it
			facet.problem(ctx, text + " is not " + label(attribute));
		}
	}

	private EObject contained(Facet facet, EObject owner, EReference feature, String text, ValueContext ctx) {
		EClass type = feature.getEReferenceType();
		if (ctx instanceof ObjectValueContext untyped) {
			return object(facet, untyped.objectLiteral(), type); // The type comes from the property
		}
		if (ctx instanceof TypedObjectValueContext typed) {
			EClass actual = types.apply(typed.qualifiedTypeName());
			if (actual == null || !type.isSuperTypeOf(actual)) {
				facet.problem(ctx, typed.qualifiedTypeName().getText() + " is not " + label(feature));
				return null;
			}
			return object(facet, typed.objectLiteral(), actual);
		}
		if (text != null && feature == BasePackage.Literals.DOCUMENTED__DOCUMENTATION) {
			TextDocument documentation = CoreFactory.eINSTANCE.createTextDocument();
			documentation.setContent(text);
			return documentation;
		}
		if (text != null && type == OccupancyPackage.Literals.COORDINATE && owner instanceof Extent extent) {
			return coordinate(facet, extent, text, ctx);
		}
		EClass referenceClass = text == null ? null : FacetNames.referenceClass(type);
		if (referenceClass == null) {
			facet.problem(ctx, feature.getName() + " is " + label(feature) + ", which is written as an object, { }");
			return null;
		}
		EObject reference = EcoreUtil.create(referenceClass);
		facet.names.add(new Name(ctx, reference, FacetNames.target(referenceClass), text));
		return reference;
	}

	/**
	 * A property of a region that is not a feature of it is a dimension, and its value is the extent:
	 * a point, or a range with a start and an end.
	 */
	private void extent(Facet facet, Region region, String dimension, PropertyContext ctx) {
		if (ctx.value() instanceof NullValueContext) {
			return; // Unconstrained, as a dimension that is not mentioned
		}
		Extent extent = OccupancyFactory.eINSTANCE.createExtent();
		String text = text(ctx.value());
		if (text != null) {
			extent.setStart(coordinate(facet, extent, text, ctx.value()));
			extent.setEnd(coordinate(facet, extent, text, ctx.value()));
		} else if (ctx.value() instanceof ObjectValueContext range) {
			properties(facet, range.objectLiteral(), extent);
			if (facet.names.stream().anyMatch(name -> name.owner == extent)) {
				facet.problem(ctx, "The dimension of the extent is " + dimension + " already");
			}
		} else {
			facet.problem(ctx.value(), dimension + " is one point or one range. Another one is in an occupancy of its own");
		}
		facet.names.add(new Name(ctx, extent, OccupancyPackage.Literals.EXTENT__DIMENSION, dimension));
		region.getExtents().add(extent);
	}

	private static Coordinate coordinate(Facet facet, Extent extent, String text, ValueContext ctx) {
		Coordinate coordinate = OccupancyFactory.eINSTANCE.createCoordinate();
		facet.points.add(new Point(ctx, extent, coordinate, text));
		return coordinate;
	}

	/** The text of a literal or of a name, or null if the value is something else. */
	private static String text(ValueContext ctx) {
		return switch (ctx) {
			case LiteralValueContext literal -> MetaReader.literal(literal.literal());
			case ReferenceValueContext reference -> reference(reference);
			default -> null;
		};
	}

	static String reference(ReferenceValueContext ctx) {
		return ctx.reference().referenceSegment().stream()
			.map(segment -> MetaReader.stripEscape(segment.getText()))
			.collect(Collectors.joining("."));
	}

	@SuppressWarnings("unchecked")
	private static void add(EObject owner, EStructuralFeature feature, Object value) {
		if (feature.isMany()) {
			((List<Object>) owner.eGet(feature)).add(value);
		} else {
			owner.eSet(feature, value);
		}
	}

	/** The type of a feature in a message: a Stage, an Actor for AbstractActor, a Boolean for EBoolean. */
	private static String label(EStructuralFeature feature) {
		String type = feature.getEType() == EcorePackage.Literals.EOBJECT ? "Element" : feature.getEType().getName();
		String name = type.startsWith("Abstract") ? type.substring("Abstract".length())
				: feature.getEType().getEPackage() == EcorePackage.eINSTANCE ? type.replaceFirst("^E(?=[A-Z])", "")
				: type;
		return ("AEIO".indexOf(name.charAt(0)) == -1 ? "a " : "an ") + name;
	}

	// --- Names ---

	/**
	 * Resolves the names in the facets that are in aspects. One facet can be waiting for another, such
	 * as for the id that a reference takes from its target, so those with unknown names are tried
	 * again as long as there is progress, and then are taken out, which can leave others without what
	 * they refer to.
	 */
	void resolve() {
		List<Facet> read = new ArrayList<>(facets.values().stream().filter(facet -> facet.problems.isEmpty()).toList());
		int unresolved = Integer.MAX_VALUE;
		while (true) {
			read.forEach(this::resolve);
			List<Facet> failed = read.stream().filter(facet -> !facet.problems.isEmpty()).toList();
			if (failed.isEmpty()) {
				break;
			}
			if (failed.size() < unresolved) {
				unresolved = failed.size();
			} else {
				failed.forEach(facet -> EcoreUtil.remove(facet.element, facet.aspect, facet.object));
				read.removeAll(failed);
				unresolved = Integer.MAX_VALUE;
			}
		}
		for (Facet facet: read) {
			facet.names.forEach(name -> add(name.owner, name.feature, name.target));
		}
	}

	private void resolve(Facet facet) {
		facet.problems.clear();
		for (Name name: facet.names) {
			List<EObject> found = names.find(facet.element, name.owner, name.text, name.feature.getEReferenceType());
			name.target = found.size() == 1 ? found.getFirst() : null;
			if (name.target == null) {
				String type = label(name.feature).replaceFirst("^an? ", "");
				facet.problem(name.ctx, (found.isEmpty() ? "Unknown " : "Ambiguous ") + type.substring(0, 1).toLowerCase() + type.substring(1) + " " + name.text);
			} else if (name.feature == FacetNames.target(name.owner.eClass())) {
				targets.put(name.owner, name.target);
				// Lists of references are keyed by id
				if (name.owner instanceof StringIdentity reference && reference.getId() == null && name.target instanceof StringIdentity target) {
					reference.setId(target.getId());
				}
			}
		}
		for (Point point: facet.points) {
			facet.names.stream()
				.filter(name -> name.owner == point.extent && name.feature == OccupancyPackage.Literals.EXTENT__DIMENSION)
				.findFirst()
				.ifPresentOrElse(name -> resolve(facet, point, name), () -> point.coordinate.setValue(point.text));
		}
	}

	private void resolve(Facet facet, Point point, Name dimensionName) {
		EObject target = dimensionName.target instanceof DimensionReference reference && reference.getTarget() == null
				? targets.get(reference)
				: dimensionName.target instanceof DimensionReference reference ? reference.getTarget() : dimensionName.target;
		if (!(target instanceof Dimension dimension) || dimension.getPositions().isEmpty()) {
			point.coordinate.setValue(point.text);
			point.coordinate.setPosition(null);
			return;
		}
		Position position = FacetNames.position(dimension.getPositions(), point.text);
		if (position == null) {
			facet.problem(point.ctx, dimensionName.text + " has no position " + point.text);
		} else {
			point.coordinate.setPosition(position);
			point.coordinate.setValue(null);
		}
	}

	/**
	 * What is wrong with a facet, empty if it is in an aspect of its element, and null if it is not
	 * about an aspect of it.
	 */
	List<Problem> problems(FacetContext ctx) {
		Facet facet = facets.get(ctx);
		return facet == null ? null : facet.problems;
	}

}
