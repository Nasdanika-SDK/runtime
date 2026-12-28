package org.nasdanika.sdk.runtime.models.meta.resource;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.base.TextDocument;
import org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionReference;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Position;
import org.nasdanika.sdk.runtime.models.core.occupancy.Region;
import org.nasdanika.sdk.runtime.models.meta.ModelElement;
import org.nasdanika.sdk.runtime.models.meta.Package;          // Shadows java.lang.Package in this file

/**
 * Writes what is in the aspects of an element as the facets that {@link FacetReader} reads. A facet
 * that would not read back as the same object is not written.
 */
final class FacetWriter {

	private static final String INDENT = "    ";

	/** An object that has something in it that there is no way to write. */
	private static final class Unwritable extends RuntimeException {

		private static final long serialVersionUID = 1L;

		private Unwritable() {
			super(null, null, false, false);
		}

	}

	private final FacetNames names;
	private final Function<EClass, String> types;
	private final Function<Package, String> aliases;

	/**
	 * @param types The qualified name of a class, importing its package
	 * @param aliases The import alias of a package, importing it
	 */
	FacetWriter(FacetNames names, Function<EClass, String> types, Function<Package, String> aliases) {
		this.names = names;
		this.types = types;
		this.aliases = aliases;
	}

	/**
	 * The aspects of an element as facets, in the order of its features.
	 *
	 * @param unwritable Gets the names of the features that something is left out of
	 */
	List<String> write(ModelElement element, String indent, Set<String> unwritable) {
		List<String> facets = new ArrayList<>();
		for (EStructuralFeature feature: element.eClass().getEAllStructuralFeatures()) {
			if (!FacetNames.isAspect(feature) || !element.eIsSet(feature)) {
				continue;
			}
			if (feature instanceof EReference aspect && aspect.isContainment()) {
				for (EObject object: FacetNames.values(element, aspect)) {
					try {
						if (FacetNames.aspect(element.eClass(), object.eClass()) != aspect) {
							throw new Unwritable();
						}
						String text = object(element, object, null, indent);
						facets.add("@" + types.apply(object.eClass()) + " " + text);
					} catch (Unwritable e) {
						unwritable.add(feature.getName());
					}
				}
			} else {
				unwritable.add(feature.getName());
			}
		}
		return facets;
	}

	private String object(ModelElement element, EObject object, EStructuralFeature except, String indent) {
		if (object.eIsProxy()) {
			throw new Unwritable(); // In a file that is not available
		}
		List<String> properties = new ArrayList<>();
		for (EStructuralFeature feature: object.eClass().getEAllStructuralFeatures()) {
			if (feature == except || !FacetNames.isProperty(feature) || !object.eIsSet(feature) || isImplied(object, feature)) {
				continue;
			}
			List<String> extents = object instanceof Region region && feature == OccupancyPackage.Literals.REGION__EXTENTS
					? extents(element, region, indent + INDENT)
					: null;
			if (extents == null) {
				properties.add(MetaWriter.key(feature.getName()) + ": " + values(element, object, feature, indent + INDENT));
			} else {
				properties.addAll(extents);
			}
		}
		return block("{", properties, "}", indent);
	}

	/** The id of a reference, if it is that of its target: the reader sets it. */
	private static boolean isImplied(EObject object, EStructuralFeature feature) {
		EReference target = FacetNames.target(object.eClass());
		return target != null
				&& feature == BasePackage.Literals.STRING_IDENTITY__ID
				&& object.eGet(target) instanceof EObject definition
				&& definition.eClass().getEAllStructuralFeatures().contains(feature)
				&& object.eGet(feature).equals(definition.eGet(feature));
	}

	private String values(ModelElement element, EObject owner, EStructuralFeature feature, String indent) {
		if (!feature.isMany()) {
			return value(element, owner, feature, owner.eGet(feature), indent);
		}
		List<?> values = List.copyOf((Collection<?>) owner.eGet(feature));
		if (values.size() == 1) {
			return value(element, owner, feature, values.getFirst(), indent);
		}
		return block("[", values.stream().map(value -> value(element, owner, feature, value, indent + INDENT)).toList(), "]", indent);
	}

	private String value(ModelElement element, EObject owner, EStructuralFeature feature, Object value, String indent) {
		if (feature instanceof EAttribute attribute) {
			String text;
			try {
				text = EcoreUtil.convertToString(attribute.getEAttributeType(), value);
			} catch (RuntimeException e) { // A data type that has no text form
				throw new Unwritable();
			}
			return attribute.getEAttributeType() instanceof EEnum ? name(text) : MetaWriter.value(text);
		}
		EReference reference = (EReference) feature;
		EObject target = (EObject) value;
		if (!reference.isContainment()) {
			return name(element, owner, reference, target);
		}
		if (reference == BasePackage.Literals.DOCUMENTED__DOCUMENTATION
				&& target.eClass() == CorePackage.Literals.TEXT_DOCUMENT
				&& isOnly(target, BasePackage.Literals.TEXT_DOCUMENT__CONTENT)) {
			return MetaWriter.value(((TextDocument) target).getContent());
		}
		if (target instanceof Coordinate coordinate && owner instanceof Extent extent) {
			String text = coordinate(coordinate, extent.getDimension());
			if (text != null) {
				return text;
			}
		}
		EReference targetFeature = FacetNames.target(target.eClass());
		if (targetFeature != null
				&& target.eClass() == FacetNames.referenceClass(reference.getEReferenceType())
				&& target.eGet(targetFeature) instanceof EObject definition
				&& target.eClass().getEAllStructuralFeatures().stream().allMatch(
						f -> f == targetFeature || !FacetNames.isProperty(f) || !target.eIsSet(f) || isImplied(target, f))) {
			return name(element, target, targetFeature, definition);
		}
		String text = object(element, target, null, indent);
		return target.eClass() == reference.getEReferenceType() ? text : types.apply(target.eClass()) + " " + text;
	}

	private static boolean isOnly(EObject object, EStructuralFeature feature) {
		return object.eIsSet(feature) && object.eClass().getEAllStructuralFeatures().stream().allMatch(
				f -> f == feature || !FacetNames.isProperty(f) || !object.eIsSet(f));
	}

	// --- Regions ---

	/**
	 * Extents as properties named after their dimensions, or null if one of them has to be written in
	 * full: it has no dimension, or one with the name of a feature or of another extent.
	 */
	private List<String> extents(ModelElement element, Region region, String indent) {
		List<String> properties = new ArrayList<>();
		Set<String> dimensions = new HashSet<>();
		for (Extent extent: region.getExtents()) {
			if (extent.getDimension() == null) {
				return null;
			}
			String dimension = names.nameOf(element, extent, extent.getDimension(), OccupancyPackage.Literals.ABSTRACT_DIMENSION, aliases);
			if (dimension == null) {
				throw new Unwritable();
			}
			if (region.eClass().getEStructuralFeature(dimension) != null || !dimensions.add(dimension)) {
				return null;
			}
			String start = coordinate(extent.getStart(), extent.getDimension());
			boolean isPoint = start != null
					&& start.equals(coordinate(extent.getEnd(), extent.getDimension()))
					&& extent.eClass().getEAllStructuralFeatures().stream().allMatch(
							f -> f == OccupancyPackage.Literals.EXTENT__START
								|| f == OccupancyPackage.Literals.EXTENT__END
								|| f == OccupancyPackage.Literals.EXTENT__DIMENSION
								|| !FacetNames.isProperty(f)
								|| !extent.eIsSet(f));
			properties.add(MetaWriter.key(dimension) + ": "
					+ (isPoint ? start : object(element, extent, OccupancyPackage.Literals.EXTENT__DIMENSION, indent)));
		}
		return properties;
	}

	/** A coordinate that is a value or a position and nothing else, or null if it is not. */
	private static String coordinate(Coordinate coordinate, AbstractDimension abstractDimension) {
		if (coordinate == null) {
			return null;
		}
		Dimension dimension = abstractDimension instanceof DimensionReference reference ? reference.getTarget() : (Dimension) abstractDimension;
		List<Position> positions = dimension == null ? List.of() : dimension.getPositions();
		if (isOnly(coordinate, OccupancyPackage.Literals.COORDINATE__VALUE)) {
			return positions.isEmpty() ? MetaWriter.value(coordinate.getValue()) : null;
		}
		if (isOnly(coordinate, OccupancyPackage.Literals.COORDINATE__POSITION)) {
			String name = FacetNames.id(coordinate.getPosition());
			return name != null && FacetNames.position(positions, name) == coordinate.getPosition() ? name(name) : null;
		}
		return null;
	}

	// --- Names and layout ---

	private String name(ModelElement element, EObject owner, EReference feature, EObject target) {
		String name = names.nameOf(element, owner, target, feature.getEReferenceType(), aliases);
		if (name == null) {
			throw new Unwritable();
		}
		return name(name);
	}

	/** A name as it is, or in quotes if it is not made of identifiers. */
	private static String name(String name) {
		return List.of(name.split("\\.", -1)).stream().allMatch(MetaWriter::isReferenceSegment) ? name : MetaWriter.string(name);
	}

	/** On one line when it fits, with the objects in it. */
	private static String block(String open, Collection<String> items, String close, String indent) {
		if (items.isEmpty()) {
			return open + close;
		}
		String inline = items.stream().collect(Collectors.joining(", ", open + " ", " " + close));
		if (indent.length() + inline.length() <= 90 && !inline.contains("\n")) {
			return inline;
		}
		return items.stream().map(item -> indent + INDENT + item).collect(Collectors.joining("\n", open + "\n", "\n" + indent + close));
	}

}
