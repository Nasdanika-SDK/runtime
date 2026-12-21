package org.nasdanika.sdk.runtime.models.markdown.util;

import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.models.markdown.MarkdownPackage;

public class MarkdownEPackageProvider {

	public static EPackage provider() {
		return MarkdownPackage.eINSTANCE;
	}

}
