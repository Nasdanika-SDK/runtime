/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Verifiable</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something that somebody can check: a requirement, a claim to satisfy one, a concern of a
 * stakeholder that has been assumed so far.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Verifiable#getVerifications <em>Verifications</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerifiable()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface Verifiable extends EObject {
	/**
	 * Returns the value of the '<em><b>Verifications</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.requirement.Verification}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Every time it was checked. A new check is a new verification, and the old ones stay.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Verifications</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerifiable_Verifications()
	 * @model containment="true"
	 * @generated
	 */
	EList<Verification> getVerifications();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * What the verifications say together, the last one on each thing: true if it holds as a whole,
	 * or by each of its criteria, false if any of these has failed, and null if that is not known.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	Boolean getVerdict();

} // Verifiable
