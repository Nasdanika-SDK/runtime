package org.nasdanika.sdk.runtime.models.core.util;

import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;

public class KindEPackageProvider {

	public static EPackage provider() {
		CoreKeys.install(); // Keys that Xcore does not generate
		return KindPackage.eINSTANCE;
	}

}
