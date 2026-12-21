/**
 */
package org.nasdanika.sdk.runtime.models.core.change;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Change</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A change to the objects a selector finds.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.Change#getSelector <em>Selector</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.Change#getMode <em>Mode</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getChange()
 * @model abstract="true"
 * @generated
 */
public interface Change extends AbstractChange {
	/**
	 * Returns the value of the '<em><b>Selector</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * Finds the objects to change, in the context of the host. Without a selector the host itself
	 * is changed.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Selector</em>' containment reference.
	 * @see #setSelector(Evaluator)
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getChange_Selector()
	 * @model containment="true"
	 * @generated
	 */
	Evaluator getSelector();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.change.Change#getSelector <em>Selector</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Selector</em>' containment reference.
	 * @see #getSelector()
	 * @generated
	 */
	void setSelector(Evaluator value);

	/**
	 * Returns the value of the '<em><b>Mode</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.change.ChangeMode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mode</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangeMode
	 * @see #setMode(ChangeMode)
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getChange_Mode()
	 * @model unique="false"
	 * @generated
	 */
	ChangeMode getMode();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.change.Change#getMode <em>Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Mode</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangeMode
	 * @see #getMode()
	 * @generated
	 */
	void setMode(ChangeMode value);

} // Change
