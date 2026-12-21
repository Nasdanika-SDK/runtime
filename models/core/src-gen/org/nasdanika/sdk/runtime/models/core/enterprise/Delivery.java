/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise;

import java.util.Date;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Delivery</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A message delivered to stakeholders at a time. An e-mail sent to three people at once is one
 * delivery; sent again a week later, it is another. A page published on a site is delivered to the
 * stakeholders it is for when it is published, and again when it is updated.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Delivery#getMessage <em>Message</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Delivery#getRecipients <em>Recipients</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Delivery#getAt <em>At</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getDelivery()
 * @model
 * @generated
 */
public interface Delivery extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Message</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Message#getDeliveries <em>Deliveries</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Message</em>' container reference.
	 * @see #setMessage(Message)
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getDelivery_Message()
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.Message#getDeliveries
	 * @model opposite="deliveries" transient="false"
	 * @generated
	 */
	Message getMessage();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Delivery#getMessage <em>Message</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Message</em>' container reference.
	 * @see #getMessage()
	 * @generated
	 */
	void setMessage(Message value);

	/**
	 * Returns the value of the '<em><b>Recipients</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Recipients</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getDelivery_Recipients()
	 * @model
	 * @generated
	 */
	EList<Stakeholder> getRecipients();

	/**
	 * Returns the value of the '<em><b>At</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>At</em>' attribute.
	 * @see #setAt(Date)
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getDelivery_At()
	 * @model unique="false"
	 * @generated
	 */
	Date getAt();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Delivery#getAt <em>At</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>At</em>' attribute.
	 * @see #getAt()
	 * @generated
	 */
	void setAt(Date value);

} // Delivery
