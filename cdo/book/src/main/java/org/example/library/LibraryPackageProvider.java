package org.example.library;

import org.eclipse.emf.ecore.EPackage;

/**
 * Provides the package as a service, so that sessions and resource sets know it without being told.
 */
// tag::provider[]
public class LibraryPackageProvider {

	public static EPackage provider() {
		return LibraryPackage.eINSTANCE;
	}

}
// end::provider[]
