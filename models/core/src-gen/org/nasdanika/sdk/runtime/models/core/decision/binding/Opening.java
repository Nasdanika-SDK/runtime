/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

import org.nasdanika.sdk.runtime.models.core.related.Relationship;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Opening</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Its source, an alternative, opens its target, a variation point: choosing the one raises the
 * question of the other. Several alternatives, also of different variation points, can open one.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Opening#getCondition <em>Condition</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getOpening()
 * @model
 * @generated
 */
public interface Opening extends Relationship {
	/**
	 * Returns the value of the '<em><b>Condition</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Whether it does, where that depends on parameters or on something outside. Unset is always.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Condition</em>' containment reference.
	 * @see #setCondition(Evaluator)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getOpening_Condition()
	 * @model containment="true"
	 * @generated
	 */
	Evaluator getCondition();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Opening#getCondition <em>Condition</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Condition</em>' containment reference.
	 * @see #getCondition()
	 * @generated
	 */
	void setCondition(Evaluator value);

} // Opening
