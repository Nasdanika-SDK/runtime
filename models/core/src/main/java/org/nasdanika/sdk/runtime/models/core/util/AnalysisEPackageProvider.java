package org.nasdanika.sdk.runtime.models.core.util;

import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;

/**
 * Registers the decision analysis model as a service, so that a resource set finds it by its namespace.
 */
public class AnalysisEPackageProvider {

	public static EPackage provider() {
		CoreKeys.install(); // Keys that Xcore does not generate
		return AnalysisPackage.eINSTANCE;
	}

}
