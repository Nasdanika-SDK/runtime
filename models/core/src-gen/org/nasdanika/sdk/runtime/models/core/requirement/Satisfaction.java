/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;

import org.nasdanika.sdk.runtime.models.core.related.Relationship;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Satisfaction</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Its source claims to satisfy its target, which is a requirement, a catalog of them, or a concern
 * that nobody has written requirements for yet. Its documentation says how. It can be verified by
 * itself, which is of use where many elements satisfy one requirement, and one has been tested.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction#isPartial <em>Partial</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getSatisfaction()
 * @model
 * @generated
 */
public interface Satisfaction extends Relationship, Verifiable {
	/**
	 * Returns the value of the '<em><b>Partial</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Whether something else is needed too. If not, this is enough.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Partial</em>' attribute.
	 * @see #setPartial(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getSatisfaction_Partial()
	 * @model unique="false"
	 * @generated
	 */
	boolean isPartial();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction#isPartial <em>Partial</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Partial</em>' attribute.
	 * @see #isPartial()
	 * @generated
	 */
	void setPartial(boolean value);

} // Satisfaction
