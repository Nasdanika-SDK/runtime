/**
 */
package org.example.policy;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.example.Exemplified;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Rule</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * One thing that a policy asks for. It can be shown to fewer people than the rest.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.example.policy.Rule#getPolicy <em>Policy</em>}</li>
 *   <li>{@link org.example.policy.Rule#getRetention <em>Retention</em>}</li>
 * </ul>
 *
 * @see org.example.policy.PolicyPackage#getRule()
 * @model
 * @generated
 */
public interface Rule extends NamedElement, AccessControlled, Exemplified {
	/**
	 * Returns the value of the '<em><b>Policy</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.example.policy.Policy#getRules <em>Rules</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Policy</em>' container reference.
	 * @see #setPolicy(Policy)
	 * @see org.example.policy.PolicyPackage#getRule_Policy()
	 * @see org.example.policy.Policy#getRules
	 * @model opposite="rules" transient="false"
	 * @generated
	 */
	Policy getPolicy();

	/**
	 * Sets the value of the '{@link org.example.policy.Rule#getPolicy <em>Policy</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Policy</em>' container reference.
	 * @see #getPolicy()
	 * @generated
	 */
	void setPolicy(Policy value);

	/**
	 * Returns the value of the '<em><b>Retention</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * How long the thing that the rule is about is kept, as an ISO 8601 period: `P7Y`.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Retention</em>' attribute.
	 * @see #setRetention(String)
	 * @see org.example.policy.PolicyPackage#getRule_Retention()
	 * @model unique="false"
	 * @generated
	 */
	String getRetention();

	/**
	 * Sets the value of the '{@link org.example.policy.Rule#getRetention <em>Retention</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Retention</em>' attribute.
	 * @see #getRetention()
	 * @generated
	 */
	void setRetention(String value);

} // Rule
