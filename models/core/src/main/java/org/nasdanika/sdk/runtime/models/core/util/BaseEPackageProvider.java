package org.nasdanika.sdk.runtime.models.core.util;

import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

public class BaseEPackageProvider {

	public static EPackage provider() {
		return BasePackage.eINSTANCE;
	}

}
