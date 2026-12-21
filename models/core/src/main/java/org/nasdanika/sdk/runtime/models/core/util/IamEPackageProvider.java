package org.nasdanika.sdk.runtime.models.core.util;

import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

/**
 * Registers the iam nano-model as a service, so that a resource set finds it by its namespace.
 */
public class IamEPackageProvider {

	public static EPackage provider() {
		return IamPackage.eINSTANCE;
	}

}
