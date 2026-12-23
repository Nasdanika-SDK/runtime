package org.nasdanika.sdk.runtime.models.core.util;

import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;

/**
 * Registers the accounting model as a service, so that a resource set finds it by its namespace.
 */
public class AccountingEPackageProvider {

	public static EPackage provider() {
		CoreKeys.install(); // Keys that Xcore does not generate
		return AccountingPackage.eINSTANCE;
	}

}
