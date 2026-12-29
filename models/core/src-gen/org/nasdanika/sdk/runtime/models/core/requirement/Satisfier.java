/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

import org.nasdanika.sdk.runtime.models.core.related.Related;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Satisfier</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something with requirements on it, and something that can satisfy requirements: a system, an
 * activity, work, an element of a diagram, a capability. The two are different. A portal has a
 * requirement to be available, and it is the cluster it runs on that satisfies it.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfier#getRequirements <em>Requirements</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getSatisfier()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface Satisfier extends StringIdentity, Related {
	/**
	 * Returns the value of the '<em><b>Requirements</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getSubject <em>Subject</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What has to be true of this element.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Requirements</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getSatisfier_Requirements()
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getSubject
	 * @model opposite="subject" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractRequirement> getRequirements();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The relationships of this element that are satisfactions: what it claims to satisfy.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Satisfaction> getSatisfactions();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The requirements on this element at any depth, each once and before its parts: with those in
	 * the catalogs it has, and with those that its references lead to.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Requirement> getAllRequirements();

} // Satisfier
