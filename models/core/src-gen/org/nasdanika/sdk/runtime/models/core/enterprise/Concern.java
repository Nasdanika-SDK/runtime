/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Concern</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What a stakeholder wants to know or to be sure of: "what is the state of my finances".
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
 * @model
 * @generated
 */
public interface Concern extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Stakeholder</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder#getConcerns <em>Concerns</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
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

} // Concern
