/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise;

import org.nasdanika.sdk.runtime.models.core.related.Relationship;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Influence</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What one concern does to another, of the same stakeholder or of a different one: a need supports a
 * goal, a pain point hinders it, and a goal of the auditor hinders one of the developer.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Influence#isHinders <em>Hinders</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getInfluence()
 * @model
 * @generated
 */
public interface Influence extends Relationship {
	/**
	 * Returns the value of the '<em><b>Hinders</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Whether it is in the way of the other one. If not, it helps.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Hinders</em>' attribute.
	 * @see #setHinders(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getInfluence_Hinders()
	 * @model unique="false"
	 * @generated
	 */
	boolean isHinders();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Influence#isHinders <em>Hinders</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Hinders</em>' attribute.
	 * @see #isHinders()
	 * @generated
	 */
	void setHinders(boolean value);

} // Influence
