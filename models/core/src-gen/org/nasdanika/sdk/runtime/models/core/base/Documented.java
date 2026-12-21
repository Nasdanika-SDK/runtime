/**
 */
package org.nasdanika.sdk.runtime.models.core.base;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Documented</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Something that can have documentation: one document that is read first, and any number of others.
 * A documented element has documents and is not one itself.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.Documented#getDocumentation <em>Documentation</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.Documented#getDocuments <em>Documents</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getDocumented()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface Documented extends EObject {
	/**
	 * Returns the value of the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * The primary documentation. It can be in a resource of its own.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Documentation</em>' containment reference.
	 * @see #setDocumentation(AbstractDocument)
	 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getDocumented_Documentation()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	AbstractDocument getDocumentation();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.base.Documented#getDocumentation <em>Documentation</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Documentation</em>' containment reference.
	 * @see #getDocumentation()
	 * @generated
	 */
	void setDocumentation(AbstractDocument value);

	/**
	 * Returns the value of the '<em><b>Documents</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.base.AbstractDocument}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * More documents, organized with catalogs if there are many. Each can be in a resource of its
	 * own.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Documents</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getDocumented_Documents()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractDocument> getDocuments();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * The text of the primary documentation: that of a text document or of what a reference leads
	 * to. Null if there is no documentation, and if it is not a text but has structure.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	String getDocumentationText();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Makes a Markdown text the primary documentation, in place of the one there is. Null removes
	 * the documentation.
	 * <!-- end-model-doc -->
	 * @model textUnique="false"
	 * @generated
	 */
	void setDocumentation(String text);

} // Documented
