/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Acceptance Criterion</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * A condition that can be tested, on its own and by itself.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion#getStatement <em>Statement</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion#getMethod <em>Method</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getAcceptanceCriterion()
 * @model
 * @generated
 */
public interface AcceptanceCriterion extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Statement</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What to see if it is met, such as "A claim of today is on the page".
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Statement</em>' attribute.
	 * @see #setStatement(String)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getAcceptanceCriterion_Statement()
	 * @model unique="false"
	 * @generated
	 */
	String getStatement();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion#getStatement <em>Statement</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Statement</em>' attribute.
	 * @see #getStatement()
	 * @generated
	 */
	void setStatement(String value);

	/**
	 * Returns the value of the '<em><b>Method</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * How to test it.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Method</em>' reference.
	 * @see #setMethod(VerificationMethod)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getAcceptanceCriterion_Method()
	 * @model
	 * @generated
	 */
	VerificationMethod getMethod();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion#getMethod <em>Method</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Method</em>' reference.
	 * @see #getMethod()
	 * @generated
	 */
	void setMethod(VerificationMethod value);

} // AcceptanceCriterion
