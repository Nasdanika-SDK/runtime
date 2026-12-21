/**
 */
package org.nasdanika.sdk.runtime.models.core.document;

import org.nasdanika.sdk.runtime.models.core.base.Attributed;

import org.nasdanika.sdk.runtime.models.core.enterprise.Representation;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Section</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A titled part of a document. Sections nest. The one to create is in the core model.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.Section#getTitle <em>Title</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getSection()
 * @model abstract="true"
 * @generated
 */
public interface Section extends Representation, Attributed {
	/**
	 * Returns the value of the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Title</em>' attribute.
	 * @see #setTitle(String)
	 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getSection_Title()
	 * @model unique="false"
	 * @generated
	 */
	String getTitle();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.document.Section#getTitle <em>Title</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Title</em>' attribute.
	 * @see #getTitle()
	 * @generated
	 */
	void setTitle(String value);

} // Section
