package org.nasdanika.sdk.runtime.models.diagram.services;

import java.util.List;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EReference;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.diagram.DiagramPackage;

/**
 * The keys that the Xcore file of this module declares with {@code keys ^id}, and that Xcore leaves
 * out of the generated package because {@code id} is declared in another one, by base's
 * {@code StringIdentity}: <a href="https://github.com/eclipse-emf/org.eclipse.emf/issues/127">EMF
 * issue 127</a>, fixed for Xcore 1.40. The core module has the same bridge for its models.
 *
 * <p>A reference that has keys already is left alone, so the bridge does nothing once Xcore
 * generates them. Then delete this class and its calls. DiagramKeyTests keeps checking the keys.
 */
public final class DiagramKeys {

	private static boolean installed;

	private DiagramKeys() {
	}

	/** Adds the keys, once. */
	public static synchronized void install() {
		if (installed) {
			return;
		}
		installed = true;
		EAttribute id = BasePackage.Literals.STRING_IDENTITY__ID;
		for (EReference reference : List.of(
				DiagramPackage.Literals.DIAGRAM_ELEMENT__CHILDREN,
				DiagramPackage.Literals.NODE__PORTS)) {
			if (reference.getEKeys().isEmpty()) {
				reference.getEKeys().add(id);
			}
		}
	}

}
