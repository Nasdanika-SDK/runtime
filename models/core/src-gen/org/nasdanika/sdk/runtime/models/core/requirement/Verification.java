/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;

import java.time.LocalDate;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;

import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Verification</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * The record of a check: by which method, when, by whom, and what came out. It can be signed, as an
 * approval can. Reports and recordings are among its documents, wherever they are kept.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getMethod <em>Method</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getCriteria <em>Criteria</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getDate <em>Date</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getBy <em>By</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getPassed <em>Passed</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getEvidence <em>Evidence</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerification()
 * @model
 * @generated
 */
public interface Verification extends ModelElement, SealedElement {
	/**
	 * Returns the value of the '<em><b>Method</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Method</em>' reference.
	 * @see #setMethod(VerificationMethod)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerification_Method()
	 * @model
	 * @generated
	 */
	VerificationMethod getMethod();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getMethod <em>Method</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Method</em>' reference.
	 * @see #getMethod()
	 * @generated
	 */
	void setMethod(VerificationMethod value);

	/**
	 * Returns the value of the '<em><b>Criteria</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What was checked, of the criteria of the requirement. Empty is the whole of it.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Criteria</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerification_Criteria()
	 * @model
	 * @generated
	 */
	EList<AcceptanceCriterion> getCriteria();

	/**
	 * Returns the value of the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Date</em>' attribute.
	 * @see #setDate(LocalDate)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerification_Date()
	 * @model unique="false" dataType="org.nasdanika.sdk.runtime.models.core.occupancy.LocalDate"
	 * @generated
	 */
	LocalDate getDate();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getDate <em>Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Date</em>' attribute.
	 * @see #getDate()
	 * @generated
	 */
	void setDate(LocalDate value);

	/**
	 * Returns the value of the '<em><b>By</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Who checked: a person, a team, an agent, an authority that certifies.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>By</em>' reference.
	 * @see #setBy(AbstractActor)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerification_By()
	 * @model
	 * @generated
	 */
	AbstractActor getBy();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getBy <em>By</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>By</em>' reference.
	 * @see #getBy()
	 * @generated
	 */
	void setBy(AbstractActor value);

	/**
	 * Returns the value of the '<em><b>Passed</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Whether it holds. Unset means that the check did not tell.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Passed</em>' attribute.
	 * @see #setPassed(Boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerification_Passed()
	 * @model unique="false"
	 * @generated
	 */
	Boolean getPassed();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getPassed <em>Passed</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Passed</em>' attribute.
	 * @see #getPassed()
	 * @generated
	 */
	void setPassed(Boolean value);

	/**
	 * Returns the value of the '<em><b>Evidence</b></em>' reference list.
	 * The list contents are of type {@link org.eclipse.emf.ecore.EObject}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What the verdict is based on, where that is in a model: a run of tests, an entry of a ledger, an analysis.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Evidence</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerification_Evidence()
	 * @model
	 * @generated
	 */
	EList<EObject> getEvidence();

} // Verification
