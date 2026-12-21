/**
 */
package org.nasdanika.sdk.runtime.models.core.change;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Add Change</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Adds to a many-valued feature.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.AddChange#getValue <em>Value</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.AddChange#getLiteral <em>Literal</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.AddChange#getPosition <em>Position</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getAddChange()
 * @model
 * @generated
 */
public interface AddChange extends FeatureChange {
	/**
	 * Returns the value of the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' containment reference.
	 * @see #setValue(Evaluator)
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getAddChange_Value()
	 * @model containment="true"
	 * @generated
	 */
	Evaluator getValue();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.change.AddChange#getValue <em>Value</em>}' containment reference.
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
	 * @return the value of the '<em>Literal</em>' attribute.
	 * @see #setLiteral(String)
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getAddChange_Literal()
	 * @model unique="false"
	 * @generated
	 */
	String getLiteral();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.change.AddChange#getLiteral <em>Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Literal</em>' attribute.
	 * @see #getLiteral()
	 * @generated
	 */
	void setLiteral(String value);

	/**
	 * Returns the value of the '<em><b>Position</b></em>' attribute.
	 * The default value is <code>"-1"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Where to add. Negative adds at the end.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Position</em>' attribute.
	 * @see #setPosition(int)
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getAddChange_Position()
	 * @model default="-1" unique="false"
	 * @generated
	 */
	int getPosition();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.change.AddChange#getPosition <em>Position</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Position</em>' attribute.
	 * @see #getPosition()
	 * @generated
	 */
	void setPosition(int value);

} // AddChange
