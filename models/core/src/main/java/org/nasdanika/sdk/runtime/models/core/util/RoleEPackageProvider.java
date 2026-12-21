package org.nasdanika.sdk.runtime.models.core.util;

import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;

/**
 * Registers the role nano-model as a service, so that a resource set finds it by its namespace.
 */
public class RoleEPackageProvider {

	public static EPackage provider() {
		return RolePackage.eINSTANCE;
	}

}
