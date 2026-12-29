package org.nasdanika.sdk.runtime.tests.jvm;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.eclipse.emf.cdo.common.revision.CDORevision;
import org.eclipse.emf.cdo.util.CDOUtil;
import org.eclipse.emf.common.util.ECollections;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

/**
 * Makes a stored model the same as a scanned one and touches nothing that is the same already. A
 * repository records what is written to it, so this decides what the history says: a new copy for
 * every scan would be a history in which everything is always new.
 *
 * <p>
 * Elements are the same if they are in the same place and have the same id, or the same name if they
 * have no id. What a scan does not know is left alone: an element that is in both keeps the
 * documentation that somebody has written about it in the repository.
 */
public final class Reconciler {

	private final EPackage scanned;
	private final EClass unit;

	/** A scanned element to the stored one, or to itself if it is new and moves into the stored model. */
	private final Map<EObject, EObject> counterparts = new IdentityHashMap<>();
	private final Map<EClass, List<EStructuralFeature>> features = new HashMap<>();

	private Reconciler(EPackage scanned, EClass unit) {
		this.scanned = scanned;
		this.unit = unit;
	}

	/**
	 * @param scan Is taken apart: what is new in it moves into the stored model
	 * @param stored Of the same class
	 * @param unit What is in an object of this class is loaded from the repository in one go
	 */
	// tag::reconcile[]
	public static void reconcile(EObject scan, EObject stored, EClass unit) {
		Reconciler reconciler = new Reconciler(scan.eClass().getEPackage(), unit);
		reconciler.match(scan, stored);
		new ArrayList<>(reconciler.counterparts.entrySet()).forEach(
				pair -> reconciler.refer(pair.getKey(), pair.getValue())); // <1>
	}

	private void match(EObject scan, EObject stored) {
		counterparts.put(scan, stored);
		if (stored.eClass() == unit) {
			load(stored);
		}
		for (EStructuralFeature feature: features(scan.eClass())) {
			if (feature instanceof EAttribute) {
				set(stored, feature, scan.eGet(feature));
			} else if (((EReference) feature).isContainment()) {
				matchContents(elements(scan, feature), elements(stored, feature));
			}
		}
	}

	private void matchContents(EList<EObject> scan, EList<EObject> stored) {
		Map<String, EObject> gone = new LinkedHashMap<>();
		stored.forEach(element -> gone.put(key(element), element));
		List<EObject> added = new ArrayList<>();
		for (EObject element: scan) {
			EObject counterpart = gone.remove(key(element));
			if (counterpart == null) {
				added.add(element);
			} else {
				match(element, counterpart);
			}
		}
		if (!gone.isEmpty()) {
			gone.values().forEach(this::load); // <2>
			stored.removeAll(gone.values());
		}
		for (EObject element: added) {
			counterparts.put(element, element);
			element.eAllContents().forEachRemaining(content -> counterparts.put(content, content));
		}
		stored.addAll(added); // <3>
	}
	// end::reconcile[]

	// tag::load[]
	/** Asks for all that is in a unit at once, and not for one object after another. */
	private void load(EObject stored) {
		if (stored.eClass() == unit) {
			CDOUtil.getCDOObject(stored).cdoPrefetch(CDORevision.DEPTH_INFINITE);
		} else {
			stored.eContents().forEach(this::load);
		}
	}
	// end::load[]

	private static String key(EObject element) {
		String id = element instanceof StringIdentity identity ? identity.getId() : null;
		return id == null ? ((Named) element).getName() : id;
	}

	/** References lead to elements of the scan until this turns them to the stored ones. */
	private void refer(EObject scan, EObject stored) {
		for (EStructuralFeature feature: features(scan.eClass())) {
			if (feature instanceof EReference reference && !reference.isContainment()) {
				Object value = scan.eGet(feature);
				if (value instanceof List<?> targets) {
					set(stored, feature, targets.stream().map(this::counterpart).toList());
				} else {
					set(stored, feature, counterpart(value));
				}
			}
		}
	}

	private Object counterpart(Object target) {
		return counterparts.getOrDefault(target, (EObject) target);
	}

	// tag::set[]
	private static void set(EObject element, EStructuralFeature feature, Object value) {
		if (feature.isMany()) {
			EList<Object> values = values(element, feature);
			if (!values.equals(value)) {
				ECollections.setEList(values, (List<?>) value); // <1>
			}
		} else if (!Objects.equals(element.eGet(feature), value)) { // <2>
			element.eSet(feature, value);
		}
	}
	// end::set[]

	/** What a scan knows: the features of the model it makes, and the name and the id. */
	private List<EStructuralFeature> features(EClass eClass) {
		return features.computeIfAbsent(eClass, key -> key.getEAllStructuralFeatures().stream()
				.filter(feature -> feature.isChangeable() && !feature.isDerived())
				.filter(feature -> feature.getEContainingClass().getEPackage() == scanned
						|| feature.getEContainingClass().getInstanceClass() == Named.class
						|| feature.getEContainingClass().getInstanceClass() == StringIdentity.class)
				.toList());
	}

	@SuppressWarnings("unchecked")
	private static EList<EObject> elements(EObject element, EStructuralFeature feature) {
		return (EList<EObject>) element.eGet(feature);
	}

	@SuppressWarnings("unchecked")
	private static EList<Object> values(EObject element, EStructuralFeature feature) {
		return (EList<Object>) element.eGet(feature);
	}

}
