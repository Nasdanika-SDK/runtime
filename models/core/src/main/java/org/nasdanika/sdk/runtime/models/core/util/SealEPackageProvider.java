package org.nasdanika.sdk.runtime.models.core.util;

import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;

/**
 * Registers the seal nano-model as a service, so that a resource set finds it by its namespace.
 */
public class SealEPackageProvider {

	public static EPackage provider() {
		return SealPackage.eINSTANCE;
	}

}
