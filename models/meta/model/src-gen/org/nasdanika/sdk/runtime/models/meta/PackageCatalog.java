/**
 */
package org.nasdanika.sdk.runtime.models.meta;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Package Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Packages kept together: those of an enterprise, of a domain, or of one file.
 * Catalogs nest.
 * 
 * A catalog is a place and not a namespace. It is not a part of the identity of
 * its packages, so a package that moves to another catalog is the same package,
 * and references to it hold.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.PackageCatalog#getPackages <em>Packages</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getPackageCatalog()
 * @model
 * @generated
 */
public interface PackageCatalog extends AbstractPackage, AspectCatalog {
	/**
	 * Returns the value of the '<em><b>Packages</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.meta.AbstractPackage}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.meta.AbstractPackage#getPackageCatalog <em>Package Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Packages</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getPackageCatalog_Packages()
	 * @see org.nasdanika.sdk.runtime.models.meta.AbstractPackage#getPackageCatalog
	 * @model opposite="packageCatalog" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractPackage> getPackages();

} // PackageCatalog
