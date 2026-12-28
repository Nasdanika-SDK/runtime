package org.nasdanika.sdk.runtime.models.meta.resource;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.util.InternalEList;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Position;
import org.nasdanika.sdk.runtime.models.meta.AbstractPackage;
import org.nasdanika.sdk.runtime.models.meta.Classifier;
import org.nasdanika.sdk.runtime.models.meta.EnumLiteral;
import org.nasdanika.sdk.runtime.models.meta.Feature;
import org.nasdanika.sdk.runtime.models.meta.MetaPackage;
import org.nasdanika.sdk.runtime.models.meta.ModelElement;
import org.nasdanika.sdk.runtime.models.meta.Package;          // Shadows java.lang.Package in this file
import org.nasdanika.sdk.runtime.models.meta.PackageCatalog;

/**
 * What the names in the facets of a package refer to, the same for reading and for writing, and what
 * of an element is an aspect.
 *
 * <p>
 * A name is the id of what it refers to, or its name if it has no id. It can be qualified with those
 * of what contains it, {@code vocabulary.approved}. It is looked for in the aspects of the element
 * that has the facet, then in those of the package, where its actors, dimensions, lifecycles and
 * kinds are, then in the catalogs that hold the package, from the closest one. What another package
 * keeps is qualified with its import alias, {@code people.ann}.
 */
final class FacetNames {

	/** The features that the text syntax has a notation of its own for. The aspects are in other models. */
	private static final Set<EPackage> MODELS = Set.of(MetaPackage.eINSTANCE, BasePackage.eINSTANCE);

	private final Package pkg;
	private final Function<String, String> imports;
	private final Function<String, Optional<Package>> packages;
	private List<PackageCatalog> catalogs;

	/**
	 * @param imports From an alias to a package id, or null
	 * @param packages From an id to the package, if it is available
	 */
	FacetNames(Package pkg, Function<String, String> imports, Function<String, Optional<Package>> packages) {
		this.pkg = pkg;
		this.imports = imports;
		this.packages = packages;
	}

	// --- Aspects ---

	/** Whether the feature is an aspect of Meta's elements, or what a package keeps for the aspects. */
	static boolean isAspect(EStructuralFeature feature) {
		EClass owner = feature.getEContainingClass();
		return !feature.isDerived()
				&& !(feature instanceof EReference reference && reference.isContainer())
				&& (owner == MetaPackage.Literals.ASPECT_CATALOG || !MODELS.contains(owner.getEPackage()));
	}

	/** The feature of an element that a facet of the type goes to, or null if there is none. */
	static EReference aspect(EClass element, EClass type) {
		for (EReference feature: element.getEAllContainments()) {
			if (isAspect(feature) && feature.getEReferenceType().isSuperTypeOf(type)) {
				return feature;
			}
		}
		return null;
	}

	/** Whether a facet can have the feature as a property. Markers are the reader's own. */
	static boolean isProperty(EStructuralFeature feature) {
		return feature.isChangeable()
				&& !feature.isDerived()
				&& !feature.isTransient()
				&& !(feature instanceof EReference reference && reference.isContainer())
				&& feature != BasePackage.Literals.MARKED__MARKERS;
	}

	/**
	 * The feature that says what a use of something defined elsewhere is of, such as the target of an
	 * ActorReference, or null if the class is not such a class.
	 */
	static EReference target(EClass type) {
		return !type.isAbstract()
				&& type.getName().endsWith("Reference")
				&& type.getEStructuralFeature("target") instanceof EReference target
				&& !target.isContainment() ? target : null;
	}

	/** The class whose instances stand for something defined elsewhere, ActorReference for AbstractActor, or null. */
	static EClass referenceClass(EClass type) {
		for (EClassifier classifier: type.getEPackage().getEClassifiers()) {
			if (classifier instanceof EClass candidate && target(candidate) != null && type.isSuperTypeOf(candidate)) {
				return candidate;
			}
		}
		return null;
	}

	/** The id, or the name of what has no id. */
	static String id(EObject element) {
		if (element instanceof StringIdentity identity && identity.getId() != null) {
			return identity.getId();
		}
		EStructuralFeature name = element.eClass().getEStructuralFeature("name");
		return name != null && !name.isMany() && element.eGet(name) instanceof String text ? text : null;
	}

	static Position position(List<Position> positions, String name) {
		return positions.stream().filter(position -> name.equals(id(position))).findFirst()
			.or(() -> positions.stream().filter(position -> name.equals(position.getName())).findFirst())
			.orElse(null);
	}

	// --- From a name to an object ---

	/**
	 * @param element The element that has the facet
	 * @param owner What has the reference. It does not refer to itself
	 * @return What the name can mean in the closest place that has it: empty if it is not known, and
	 * several if it is ambiguous
	 */
	List<EObject> find(ModelElement element, EObject owner, String name, EClass type) {
		if (type == EcorePackage.Literals.EOBJECT || type.getEPackage() == MetaPackage.eINSTANCE) {
			EObject found = metaElement(name);
			if (found != null && isA(found, type)) {
				return List.of(found);
			}
		}
		List<ModelElement> places = new ArrayList<>(List.of(element, pkg));
		places.addAll(catalogs());
		for (ModelElement place: places) {
			List<EObject> found = findIn(place, owner, name, type);
			if (!found.isEmpty()) {
				return found;
			}
		}
		int dot = name.indexOf('.');
		String packageId = dot == -1 ? null : imports.apply(name.substring(0, dot));
		return packageId == null ? List.of() : packages.apply(packageId)
			.map(imported -> findIn(imported, owner, name.substring(dot + 1), type))
			.orElse(List.of());
	}

	/**
	 * Something defined in the place, or else a reference that the place keeps in its catalogs, such as
	 * a dimension of a package that is defined in another one. A reference in a role is a use only.
	 */
	private static List<EObject> findIn(ModelElement place, EObject owner, String name, EClass type) {
		List<EObject> definitions = new ArrayList<>();
		List<EObject> references = new ArrayList<>();
		for (EReference feature: place.eClass().getEAllContainments()) {
			if (isAspect(feature)) {
				EClass keeper = feature.getEContainingClass();
				boolean isCatalog = keeper == MetaPackage.Literals.ASPECT_CATALOG || keeper == OccupancyPackage.Literals.DIMENSION_CATALOG;
				for (EObject root: values(place, feature)) {
					if (isMatch(root, owner, name, type)) {
						add(root, isCatalog, definitions, references);
					}
					for (Iterator<EObject> contents = root.eAllContents(); contents.hasNext();) {
						EObject candidate = contents.next();
						if (isMatch(candidate, owner, name, type)) {
							add(candidate, isCatalog, definitions, references);
						}
					}
				}
			}
		}
		return definitions.isEmpty() ? references : definitions;
	}

	private static void add(EObject candidate, boolean isCatalog, List<EObject> definitions, List<EObject> references) {
		if (target(candidate.eClass()) == null) {
			definitions.add(candidate);
		} else if (isCatalog) {
			references.add(candidate);
		}
	}

	private static boolean isMatch(EObject candidate, EObject owner, String name, EClass type) {
		return candidate != owner && isA(candidate, type) && isNamed(candidate, name);
	}

	private static boolean isA(EObject candidate, EClass type) {
		return type == EcorePackage.Literals.EOBJECT || type.isSuperTypeOf(candidate.eClass());
	}

	/** An id can have dots in it, so a name is taken as an id first and as a path next. */
	private static boolean isNamed(EObject candidate, String name) {
		String id = id(candidate);
		if (id == null || !name.endsWith(id)) {
			return false;
		}
		if (name.equals(id)) {
			return true;
		}
		if (!name.endsWith("." + id)) {
			return false;
		}
		String path = name.substring(0, name.length() - id.length() - 1);
		for (EObject container = parent(candidate); container != null; container = parent(container)) {
			if (isNamed(container, path)) {
				return true;
			}
		}
		return false;
	}

	/** What contains an object of an aspect, up to the element that has the aspect, which is not a part of a name. */
	private static EObject parent(EObject object) {
		return object.eContainer() instanceof ModelElement ? null : object.eContainer();
	}

	@SuppressWarnings("unchecked")
	static List<EObject> values(EObject owner, EReference feature) {
		return owner.eGet(feature) instanceof EObject value ? List.of(value)
				: owner.eGet(feature) instanceof Collection<?> values ? List.copyOf((Collection<EObject>) values)
				: List.of();
	}

	/** An element of a package: Class, Class.feature, Enum.LITERAL, or one of these qualified with an alias. */
	private EObject metaElement(String name) {
		EObject found = MetaResource.find(pkg, name.split("\\."));
		if (found != null) {
			return found;
		}
		int dot = name.indexOf('.');
		String packageId = dot == -1 ? null : imports.apply(name.substring(0, dot));
		return packageId == null ? null : packages.apply(packageId)
			.map(imported -> MetaResource.find(imported, name.substring(dot + 1).split("\\.")))
			.orElse(null);
	}

	// --- Catalogs ---

	/** The catalogs that hold the package, from the closest one. */
	private List<PackageCatalog> catalogs() {
		if (catalogs == null) {
			catalogs = new ArrayList<>();
			if (pkg.getPackageCatalog() == null && pkg.eResource() != null && pkg.eResource().getURI() != null && pkg.eResource().getResourceSet() != null) {
				// A package that is loaded by its catalog is not in it before it is read
				ResourceSet resourceSet = pkg.eResource().getResourceSet();
				for (Resource resource: List.copyOf(resourceSet.getResources())) {
					for (EObject root: List.copyOf(resource.getContents())) {
						if (catalogs.isEmpty() && root instanceof PackageCatalog catalog) {
							addHolders(catalog, resourceSet);
						}
					}
				}
			}
			AbstractPackage outermost = catalogs.isEmpty() ? pkg : catalogs.getLast();
			for (PackageCatalog catalog = outermost.getPackageCatalog(); catalog != null; catalog = catalog.getPackageCatalog()) {
				catalogs.add(catalog);
			}
		}
		return catalogs;
	}

	private boolean addHolders(PackageCatalog catalog, ResourceSet resourceSet) {
		InternalEList<AbstractPackage> entries = (InternalEList<AbstractPackage>) catalog.getPackages();
		for (int i = 0; i < entries.size(); ++i) {
			AbstractPackage entry = entries.basicGet(i); // Not resolved, which would load the other packages
			boolean holds = entry.eIsProxy()
					? isLocation(((InternalEObject) entry).eProxyURI().trimFragment(), resourceSet)
					: entry instanceof PackageCatalog nested && addHolders(nested, resourceSet);
			if (holds) {
				catalogs.add(catalog);
				return true;
			}
		}
		return false;
	}

	private boolean isLocation(URI uri, ResourceSet resourceSet) {
		return resourceSet.getURIConverter().normalize(uri).equals(resourceSet.getURIConverter().normalize(pkg.eResource().getURI()));
	}

	// --- From an object to a name ---

	/**
	 * @param alias The import alias of a package, which gets one if it has none
	 * @return The shortest name that leads to the target, or null if there is none
	 */
	String nameOf(ModelElement element, EObject owner, EObject target, EClass type, Function<Package, String> alias) {
		List<String> names = names(target);
		for (String name: names) {
			if (leadsTo(element, owner, name, type, target)) {
				return name;
			}
		}
		Package home = home(target);
		if (home != null && home != pkg && home.getId() != null && !names.isEmpty()) {
			String prefix = alias.apply(home) + ".";
			for (String name: names) {
				if (leadsTo(element, owner, prefix + name, type, target)) {
					return prefix + name;
				}
			}
		}
		return null;
	}

	private boolean leadsTo(ModelElement element, EObject owner, String name, EClass type, EObject target) {
		List<EObject> found = find(element, owner, name, type);
		return found.size() == 1 && found.getFirst() == target;
	}

	private static List<String> names(EObject target) {
		if (target instanceof ModelElement) {
			return switch (target) {
				case Classifier classifier when classifier.getName() != null -> List.of(classifier.getName());
				case Feature feature when feature.eContainer() instanceof Classifier owner -> List.of(owner.getName() + "." + feature.getName());
				case EnumLiteral literal when literal.eContainer() instanceof Classifier owner -> List.of(owner.getName() + "." + literal.getName());
				default -> List.of();
			};
		}
		String name = id(target);
		if (name == null) {
			return List.of();
		}
		List<String> names = new ArrayList<>(List.of(name));
		for (EObject container = parent(target); container != null; container = parent(container)) {
			if (id(container) != null) {
				names.add(name = id(container) + "." + name);
			}
		}
		return names;
	}

	private static Package home(EObject target) {
		for (EObject container = target.eContainer(); container != null; container = container.eContainer()) {
			if (container instanceof Package home) {
				return home;
			}
		}
		return null;
	}

}
