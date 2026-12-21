/**
 */
package org.nasdanika.sdk.runtime.models.core.change;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Set Change</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Sets a single-valued feature.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.SetChange#getValue <em>Value</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.SetChange#getLiteral <em>Literal</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getSetChange()
 * @model
 * @generated
 */
public interface SetChange extends FeatureChange {
	/**
	 * Returns the value of the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * Computes the new value from the context: the host, the selected object and its current value.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Value</em>' containment reference.
	 * @see #setValue(Evaluator)
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getSetChange_Value()
	 * @model containment="true"
	 * @generated
	 */
	Evaluator getValue();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.change.SetChange#getValue <em>Value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' containment reference.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(Evaluator value);

	/**
	 * Returns the value of the '<em><b>Literal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The new value as text, converted to the type of the feature, for the common case that needs
	 * no computation.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Literal</em>' attribute.
	 * @see #setLiteral(String)
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getSetChange_Literal()
	 * @model unique="false"
	 * @generated
	 */
	String getLiteral();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.change.SetChange#getLiteral <em>Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Literal</em>' attribute.
	 * @see #getLiteral()
	 * @generated
	 */
	void setLiteral(String value);

} // SetChange
