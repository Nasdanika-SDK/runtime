/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Requirement</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something that has to be true. Its name is a title, its statement says it in a sentence that can
 * be tested, and its documentation is the discussion.
 * 
 * A requirement is a satisfier too, in two ways. Those it contains refine it: it holds if all of
 * them do. And one that was derived from another can claim to satisfy it.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getStatement <em>Statement</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getRationale <em>Rationale</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getPriority <em>Priority</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getAcceptanceCriteria <em>Acceptance Criteria</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getRequirement()
 * @model abstract="true"
 * @generated
 */
public interface Requirement extends AbstractRequirement, Satisfier, Kinded, Staged, Situated, Undergoer {
	/**
	 * Returns the value of the '<em><b>Statement</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The requirement itself, in one sentence, such as "When a customer opens a claim, the portal
	 * shall show its status within two seconds".
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Statement</em>' attribute.
	 * @see #setStatement(String)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getRequirement_Statement()
	 * @model unique="false"
	 * @generated
	 */
	String getStatement();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getStatement <em>Statement</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Statement</em>' attribute.
	 * @see #getStatement()
	 * @generated
	 */
	void setStatement(String value);

	/**
	 * Returns the value of the '<em><b>Rationale</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Why there is this requirement. Where it comes from is said by its derivations.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Rationale</em>' attribute.
	 * @see #setRationale(String)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getRequirement_Rationale()
	 * @model unique="false"
	 * @generated
	 */
	String getRationale();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getRationale <em>Rationale</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Rationale</em>' attribute.
	 * @see #getRationale()
	 * @generated
	 */
	void setRationale(String value);

	/**
	 * Returns the value of the '<em><b>Priority</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What matters most: smaller is more important. Unset means that nobody has said.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Priority</em>' attribute.
	 * @see #setPriority(Integer)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getRequirement_Priority()
	 * @model unique="false"
	 * @generated
	 */
	Integer getPriority();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getPriority <em>Priority</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Priority</em>' attribute.
	 * @see #getPriority()
	 * @generated
	 */
	void setPriority(Integer value);

	/**
	 * Returns the value of the '<em><b>Acceptance Criteria</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * How to tell that it is satisfied: conditions that can be tested one by one.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Acceptance Criteria</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getRequirement_AcceptanceCriteria()
	 * @model containment="true"
	 * @generated
	 */
	EList<AcceptanceCriterion> getAcceptanceCriteria();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The relationships of this requirement that are derivations: what it comes from.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Derivation> getDerivations();

} // Requirement
