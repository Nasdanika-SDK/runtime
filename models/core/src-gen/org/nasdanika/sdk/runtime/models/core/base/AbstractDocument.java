/**
 */
package org.nasdanika.sdk.runtime.models.core.base;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Document</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Something to read about an element.
 * 
 * What is here is a foundation, and in many cases it is enough: a text, kept in the model or in a
 * file of its own, several of them in catalogs, and references to documents that are kept
 * elsewhere. A document of the document model, with sections, tables and data, is an abstract
 * document too, so it goes wherever a text goes when a text is no longer enough.
 * 
 * The name of a document is its title, and the id is its anchor. The markers say where it came
 * from. What contains it is its eContainer(), also when it is in a resource of its own.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.AbstractDocument#getSummary <em>Summary</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getAbstractDocument()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface AbstractDocument extends StringIdentity, Named, Marked {
	/**
	 * Returns the value of the '<em><b>Summary</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * What the document is about, in a sentence or two. This is what a list of documents shows.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Summary</em>' attribute.
	 * @see #setSummary(String)
	 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getAbstractDocument_Summary()
	 * @model unique="false"
	 * @generated
	 */
	String getSummary();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.base.AbstractDocument#getSummary <em>Summary</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Summary</em>' attribute.
	 * @see #getSummary()
	 * @generated
	 */
	void setSummary(String value);

} // AbstractDocument
