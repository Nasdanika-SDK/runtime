/**
 */
package org.nasdanika.sdk.runtime.models.core.base;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Document Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A document that is kept elsewhere, for having one document in several catalogs. A name and a
 * summary given here are for this place, instead of those of the target.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.DocumentReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getDocumentReference()
 * @model
 * @generated
 */
public interface DocumentReference extends AbstractDocument {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(AbstractDocument)
	 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getDocumentReference_Target()
	 * @model
	 * @generated
	 */
	AbstractDocument getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.base.DocumentReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(AbstractDocument value);

} // DocumentReference
