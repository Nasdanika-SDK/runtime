/**
 */
package org.nasdanika.sdk.runtime.models.core.document;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.AbstractDocument;

import org.nasdanika.sdk.runtime.models.core.enterprise.View;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Document</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A view that is made of sections. The one to create is in the core model.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.Document#getFrames <em>Frames</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getDocument()
 * @model abstract="true"
 * @generated
 */
public interface Document extends View, AbstractDocument {
	/**
	 * Returns the value of the '<em><b>Frames</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.document.Frame}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Data that blocks refer to: frames shown more than once, or not shown yet.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Frames</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getDocument_Frames()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<Frame> getFrames();

} // Document
