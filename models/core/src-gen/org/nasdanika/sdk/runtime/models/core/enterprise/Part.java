/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Part</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * This view in this format, as a part of a MIME message: the body of an e-mail in HTML and its
 * attachment in PDF, or a book in PDF and in EPUB. A view made only for the part is contained in
 * it, and a view that other parts or messages carry too is referenced.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Part#getMessage <em>Message</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Part#getView <em>View</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Part#getFormat <em>Format</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getPart()
 * @model
 * @generated
 */
public interface Part extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Message</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Message#getParts <em>Parts</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Message</em>' container reference.
	 * @see #setMessage(Message)
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getPart_Message()
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.Message#getParts
	 * @model opposite="parts" transient="false"
	 * @generated
	 */
	Message getMessage();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Part#getMessage <em>Message</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Message</em>' container reference.
	 * @see #getMessage()
	 * @generated
	 */
	void setMessage(Message value);

	/**
	 * Returns the value of the '<em><b>View</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>View</em>' containment reference.
	 * @see #setView(AbstractView)
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getPart_View()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	AbstractView getView();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Part#getView <em>View</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>View</em>' containment reference.
	 * @see #getView()
	 * @generated
	 */
	void setView(AbstractView value);

	/**
	 * Returns the value of the '<em><b>Format</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Format</em>' reference.
	 * @see #setFormat(Format)
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getPart_Format()
	 * @model
	 * @generated
	 */
	Format getFormat();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.enterprise.Part#getFormat <em>Format</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Format</em>' reference.
	 * @see #getFormat()
	 * @generated
	 */
	void setFormat(Format value);

} // Part
