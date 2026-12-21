/**
 */
package org.nasdanika.sdk.runtime.models.core.change;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A change kept in a catalog, used from somewhere else.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.ChangeReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getChangeReference()
 * @model
 * @generated
 */
public interface ChangeReference extends AbstractChange {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(AbstractChange)
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getChangeReference_Target()
	 * @model
	 * @generated
	 */
	AbstractChange getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.change.ChangeReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(AbstractChange value);

} // ChangeReference
