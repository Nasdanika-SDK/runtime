package org.nasdanika.sdk.runtime.common.services;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EStructuralFeature;

/**
 * Finds models that would lose data in a CDO repository.
 * <p>
 * The classes of the runtime's models extend CDO's own implementation of {@link EObject}. A repository
 * stores what that implementation holds. A model that extends them and is generated with the defaults of
 * EMF holds the values of its own features in Java fields, which CDO does not look at: it commits such
 * an object without an error and without the values. Models that are not on CDO's implementation at all
 * are not affected, since CDO reads them through adapters.
 */
final class NativeState {

	private static final String NATIVE_CLASS = "org.eclipse.emf.internal.cdo.CDOObjectImpl"; // This module does not depend on CDO

	private NativeState() {}

	/**
	 * @throws IllegalArgumentException If objects of the package would lose data in a CDO repository
	 */
	static void check(EPackage ePackage) {
		List<EStructuralFeature> features = getFieldFeatures(ePackage);
		if (!features.isEmpty()) {
			EClass eClass = features.getFirst().getEContainingClass();
			throw new IllegalArgumentException(
					"The package " + ePackage.getNsURI() + " cannot be registered, because its objects would lose data in a CDO repository. "
					+ "Its classes extend " + NATIVE_CLASS + ", which the models of the runtime are generated with, "
					+ "and keep features in Java fields, which CDO does not store: "
					+ String.join(", ", features.stream().map(EStructuralFeature::getName).toList()) + " of " + eClass.getName() + ". "
					+ "Generate the model with featureDelegation=\"Dynamic\" and rootExtendsClass=\"" + NATIVE_CLASS + "\" in @GenModel.");
		}
	}

	/**
	 * One class is enough to know: all classes of a package are generated with the same settings.
	 *
	 * @return Features, all of one class, that native objects of the package keep in Java fields
	 */
	private static List<EStructuralFeature> getFieldFeatures(EPackage ePackage) {
		for (EClassifier eClassifier : ePackage.getEClassifiers()) {
			if (eClassifier instanceof EClass eClass && !eClass.isAbstract() && !eClass.isInterface() && isExtension(eClass)) {
				List<EStructuralFeature> stored = eClass.getEAllStructuralFeatures().stream()
						.filter(feature -> feature.getEContainingClass().getEPackage() == ePackage && isStored(feature))
						.toList();
				if (!stored.isEmpty()) {
					Class<?> implementation = ePackage.getEFactoryInstance().create(eClass).getClass();
					if (isNative(implementation)) {
						Set<String> fields = getFields(implementation);
						List<EStructuralFeature> ret = stored.stream().filter(feature -> fields.contains(feature.getName())).toList();
						return ret.stream().filter(feature -> feature.getEContainingClass() == ret.getFirst().getEContainingClass()).toList();
					}
				}
			}
		}
		return List.of();
	}

	/** Whether it has a supertype from another package. Without one it can be native only if the package is generated so. */
	private static boolean isExtension(EClass eClass) {
		return eClass.getEAllSuperTypes().stream().anyMatch(superType -> superType.getEPackage() != eClass.getEPackage());
	}

	/** Whether EMF's generator makes a field for the feature by default. */
	private static boolean isStored(EStructuralFeature feature) {
		return !feature.isVolatile() && !feature.isTransient() && !(feature instanceof EReference eReference && eReference.isContainer());
	}

	private static boolean isNative(Class<?> implementation) {
		for (Class<?> c = implementation; c != null; c = c.getSuperclass()) {
			if (NATIVE_CLASS.equals(c.getName())) {
				return true;
			}
		}
		return false;
	}

	/** Names of the fields below CDO's class. The generator adds an underscore to a name that is a Java keyword. */
	private static Set<String> getFields(Class<?> implementation) {
		Set<String> ret = new HashSet<>();
		for (Class<?> c = implementation; !NATIVE_CLASS.equals(c.getName()); c = c.getSuperclass()) {
			for (Field field : c.getDeclaredFields()) {
				if (!Modifier.isStatic(field.getModifiers())) {
					ret.add(field.getName().replaceFirst("_$", ""));
				}
			}
		}
		return ret;
	}

}
