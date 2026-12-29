package org.nasdanika.sdk.runtime.models.meta.services;

import java.util.Map;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EReference;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.meta.MetaPackage;

/**
 * The keys that the Xcore file of this module declares with {@code keys ^id} and {@code keys name},
 * and that Xcore leaves out of the generated package because {@code id} and {@code name} are
 * declared in another one, by base's {@code StringIdentity} and {@code Named}:
 * <a href="https://github.com/eclipse-emf/org.eclipse.emf/issues/127">EMF issue 127</a>, fixed for
 * Xcore 1.40. The core and the diagram modules have the same bridge for their models. Annotations
 * are keyed by an attribute of their own, their source, so that key is generated.
 *
 * <p>A reference that has keys already is left alone, so the bridge does nothing once Xcore
 * generates them. Then delete this class and its calls. MetaKeyTests keeps checking the keys.
 */
public final class MetaKeys {

	private static boolean installed;

	private MetaKeys() {
	}

	/** Adds the keys, once. */
	public static synchronized void install() {
		if (installed) {
			return;
		}
		installed = true;
		EAttribute id = BasePackage.Literals.STRING_IDENTITY__ID;
		EAttribute name = BasePackage.Literals.NAMED__NAME;
		Map.<EReference, EAttribute>ofEntries(
				Map.entry(MetaPackage.Literals.ASPECT_CATALOG__ELEMENT_LIFECYCLES, id),
				Map.entry(MetaPackage.Literals.ASPECT_CATALOG__ACTORS, id),
				Map.entry(MetaPackage.Literals.ASPECT_CATALOG__KIND_CATALOGS, id),
				Map.entry(MetaPackage.Literals.ASPECT_CATALOG__VERIFICATION_METHOD_CATALOGS, id),
				Map.entry(MetaPackage.Literals.PACKAGE_CATALOG__PACKAGES, id),
				Map.entry(MetaPackage.Literals.PACKAGE__CLASSIFIERS, name),
				Map.entry(MetaPackage.Literals.CLASSIFIER__TYPE_PARAMETERS, name),
				Map.entry(MetaPackage.Literals.CLASS__FEATURES, name),
				Map.entry(MetaPackage.Literals.ENUM__LITERALS, name),
				Map.entry(MetaPackage.Literals.OPERATION__TYPE_PARAMETERS, name),
				Map.entry(MetaPackage.Literals.OPERATION__PARAMETERS, name)).forEach((reference, key) -> {
			if (reference.getEKeys().isEmpty()) {
				reference.getEKeys().add(key);
			}
		});
	}

}
