/**
 */
package org.example.policy;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Policy</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What the organization has decided that its people do, and do not do.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.example.policy.Policy#getReviewMonths <em>Review Months</em>}</li>
 *   <li>{@link org.example.policy.Policy#getRules <em>Rules</em>}</li>
 * </ul>
 *
 * @see org.example.policy.PolicyPackage#getPolicy()
 * @model
 * @generated
 */
public interface Policy extends NamedElement, Related, Situated, Kinded, Undergoer, Staged {
	/**
	 * Returns the value of the '<em><b>Review Months</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Months between two reviews. Zero if nobody has decided.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Review Months</em>' attribute.
	 * @see #setReviewMonths(int)
	 * @see org.example.policy.PolicyPackage#getPolicy_ReviewMonths()
	 * @model unique="false"
	 * @generated
	 */
	int getReviewMonths();

	/**
	 * Sets the value of the '{@link org.example.policy.Policy#getReviewMonths <em>Review Months</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Review Months</em>' attribute.
	 * @see #getReviewMonths()
	 * @generated
	 */
	void setReviewMonths(int value);

	/**
	 * Returns the value of the '<em><b>Rules</b></em>' containment reference list.
	 * The list contents are of type {@link org.example.policy.Rule}.
	 * It is bidirectional and its opposite is '{@link org.example.policy.Rule#getPolicy <em>Policy</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What the policy asks for, one thing at a time.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Rules</em>' containment reference list.
	 * @see org.example.policy.PolicyPackage#getPolicy_Rules()
	 * @see org.example.policy.Rule#getPolicy
	 * @model opposite="policy" containment="true"
	 * @generated
	 */
	EList<Rule> getRules();

} // Policy
