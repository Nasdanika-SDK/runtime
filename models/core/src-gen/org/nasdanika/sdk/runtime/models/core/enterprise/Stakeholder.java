/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Stakeholder</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Someone, or something, with an interest: a customer, an auditor, an operator, an AI agent.
 * The one to create is in the core model, with those who speak for it.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder#getConcerns <em>Concerns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder#getFormats <em>Formats</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder#getChannels <em>Channels</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getStakeholder()
 * @model abstract="true"
 * @generated
 */
public interface Stakeholder extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Concerns</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.enterprise.Concern}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Concern#getStakeholder <em>Stakeholder</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Concerns</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getStakeholder_Concerns()
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.Concern#getStakeholder
	 * @model opposite="stakeholder" containment="true"
	 * @generated
	 */
	EList<Concern> getConcerns();

	/**
	 * Returns the value of the '<em><b>Formats</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.enterprise.Format}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The formats the stakeholder can take, most preferred first.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Formats</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getStakeholder_Formats()
	 * @model
	 * @generated
	 */
	EList<Format> getFormats();

	/**
	 * Returns the value of the '<em><b>Channels</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.enterprise.Channel}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The channels the stakeholder can be reached over, most preferred first.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Channels</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getStakeholder_Channels()
	 * @model
	 * @generated
	 */
	EList<Channel> getChannels();

} // Stakeholder
