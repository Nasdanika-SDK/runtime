/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.related.Related;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Concern</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What a stakeholder wants to know or to be sure of: "what is the state of my finances". Goals, needs
 * and pain points are concerns that say more about why.
 * 
 * The ones to create are in the core model, where a concern can be verified. One that was made up in
 * a meeting and one that ten customers have confirmed look the same otherwise.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Concern#getStakeholder <em>Stakeholder</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getConcern()
 * @model abstract="true"
 * @generated
 */
public interface Concern extends NamedElement, Related {
	/**
	 * Returns the value of the '<em><b>Stakeholder</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder#getConcerns <em>Concerns</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Whose concern it is. A concern in a file of its own names the stakeholder there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Stakeholder</em>' container reference.
	 * @see #setStakeholder(Stakeholder)
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getConcern_Stakeholder()
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder#getConcerns
	 * @model opposite="concerns" transient="false"
	 * @generated
	 */
	Stakeholder getStakeholder();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Concern#getStakeholder <em>Stakeholder</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stakeholder</em>' container reference.
	 * @see #getStakeholder()
	 * @generated
	 */
	void setStakeholder(Stakeholder value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The relationships of this concern that are influences: which other concerns it helps, and which it hinders.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Influence> getInfluences();

} // Concern
