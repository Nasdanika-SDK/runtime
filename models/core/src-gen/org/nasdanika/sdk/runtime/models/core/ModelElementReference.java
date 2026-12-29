/**
 */
package org.nasdanika.sdk.runtime.models.core;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Model Element Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * An element that is defined somewhere else, used here: the system of another team in the landscape
 * of a program.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.ModelElementReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getModelElementReference()
 * @model
 * @generated
 */
public interface ModelElementReference extends AbstractModelElement {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(ModelElement)
	 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getModelElementReference_Target()
	 * @model
	 * @generated
	 */
	ModelElement getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.ModelElementReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(ModelElement value);

} // ModelElementReference
