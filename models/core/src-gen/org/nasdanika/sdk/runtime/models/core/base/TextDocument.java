/**
 */
package org.nasdanika.sdk.runtime.models.core.base;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Text Document</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A document that is a text, in the model or by reference. The one to create is in the core model.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument#getContent <em>Content</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument#getContentRef <em>Content Ref</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument#getFormat <em>Format</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getTextDocument()
 * @model abstract="true"
 * @generated
 */
public interface TextDocument extends AbstractDocument {
	/**
	 * Returns the value of the '<em><b>Content</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * The text. Either this or contentRef is set.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Content</em>' attribute.
	 * @see #setContent(String)
	 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getTextDocument_Content()
	 * @model unique="false"
	 * @generated
	 */
	String getContent();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument#getContent <em>Content</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Content</em>' attribute.
	 * @see #getContent()
	 * @generated
	 */
	void setContent(String value);

	/**
	 * Returns the value of the '<em><b>Content Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * URI of the text, resolved relative to the URI of the resource of this document.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Content Ref</em>' attribute.
	 * @see #setContentRef(String)
	 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getTextDocument_ContentRef()
	 * @model unique="false"
	 * @generated
	 */
	String getContentRef();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument#getContentRef <em>Content Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Content Ref</em>' attribute.
	 * @see #getContentRef()
	 * @generated
	 */
	void setContentRef(String value);

	/**
	 * Returns the value of the '<em><b>Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * The format of the text, such as markdown, asciidoc, html or plain. If it is not set, the
	 * extension of contentRef says what it is, and a text in the model is Markdown.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Format</em>' attribute.
	 * @see #setFormat(String)
	 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getTextDocument_Format()
	 * @model unique="false"
	 * @generated
	 */
	String getFormat();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument#getFormat <em>Format</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Format</em>' attribute.
	 * @see #getFormat()
	 * @generated
	 */
	void setFormat(String value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * The text, loaded if it is by reference, or null if there is none.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	String getText();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * The format if it is set, and what it follows from otherwise.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	String getTextFormat();

} // TextDocument
