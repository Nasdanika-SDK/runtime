/**
 */
package org.nasdanika.sdk.runtime.models.core.change;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Remove Change</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Removes from a many-valued feature what the value evaluator selects.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.RemoveChange#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getRemoveChange()
 * @model
 * @generated
 */
public interface RemoveChange extends FeatureChange {
	/**
	 * Returns the value of the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' containment reference.
	 * @see #setValue(Evaluator)
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getRemoveChange_Value()
	 * @model containment="true"
	 * @generated
	 */
	Evaluator getValue();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.change.RemoveChange#getValue <em>Value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' containment reference.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(Evaluator value);

} // RemoveChange
