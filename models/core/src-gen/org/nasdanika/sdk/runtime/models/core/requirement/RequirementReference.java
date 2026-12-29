/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A requirement or a catalog that is defined somewhere else, taken on here: a clause of a
 * regulation on a system, or the requirement of a customer in the model of a supplier.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.RequirementReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getRequirementReference()
 * @model
 * @generated
 */
public interface RequirementReference extends AbstractRequirement {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(AbstractRequirement)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getRequirementReference_Target()
	 * @model
	 * @generated
	 */
	AbstractRequirement getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.RequirementReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(AbstractRequirement value);

} // RequirementReference
