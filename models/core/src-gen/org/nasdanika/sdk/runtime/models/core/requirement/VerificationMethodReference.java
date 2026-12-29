/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Verification Method Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * A method or a catalog that is defined somewhere else, listed in this catalog too.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerificationMethodReference()
 * @model
 * @generated
 */
public interface VerificationMethodReference extends AbstractVerificationMethod {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(AbstractVerificationMethod)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerificationMethodReference_Target()
	 * @model
	 * @generated
	 */
	AbstractVerificationMethod getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(AbstractVerificationMethod value);

} // VerificationMethodReference
