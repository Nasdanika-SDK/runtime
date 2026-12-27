/**
 */
package org.nasdanika.sdk.runtime.models.meta;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Package Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A package or a catalog that is defined somewhere else: the vocabulary of
 * another team in the catalog of a program.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.PackageReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getPackageReference()
 * @model
 * @generated
 */
public interface PackageReference extends AbstractPackage {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(AbstractPackage)
	 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getPackageReference_Target()
	 * @model
	 * @generated
	 */
	AbstractPackage getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.meta.PackageReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(AbstractPackage value);

} // PackageReference
