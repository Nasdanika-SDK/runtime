/**
 */
package org.nasdanika.sdk.runtime.models.meta;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Package</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * What a catalog of packages holds: a package, a catalog, or a reference to
 * either.
 * 
 * The id of a package is its identity: a URI by convention, such as
 * https://example.org/vocabulary/bank, which is what other packages import and
 * what a reference to one of its classifiers resolves against. It is a name and
 * not an address, and nothing is fetched from it.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.AbstractPackage#getPackageCatalog <em>Package Catalog</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getAbstractPackage()
 * @model abstract="true"
 * @generated
 */
public interface AbstractPackage extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Package Catalog</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.meta.PackageCatalog#getPackages <em>Packages</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  The catalog that holds this. A package in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Package Catalog</em>' container reference.
	 * @see #setPackageCatalog(PackageCatalog)
	 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getAbstractPackage_PackageCatalog()
	 * @see org.nasdanika.sdk.runtime.models.meta.PackageCatalog#getPackages
	 * @model opposite="packages" transient="false"
	 * @generated
	 */
	PackageCatalog getPackageCatalog();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.meta.AbstractPackage#getPackageCatalog <em>Package Catalog</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Package Catalog</em>' container reference.
	 * @see #getPackageCatalog()
	 * @generated
	 */
	void setPackageCatalog(PackageCatalog value);

} // AbstractPackage
