/**
 */
package org.nasdanika.sdk.runtime.models.core;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.related.Related;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Model Element</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * What a list of model elements holds: an element, or a reference to one. A reference has
 * relationships of its own, so what an element has to do with this model can be said here, and the
 * file it is defined in does not change.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.AbstractModelElement#getParent <em>Parent</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getAbstractModelElement()
 * @model abstract="true"
 * @generated
 */
public interface AbstractModelElement extends NamedElement, Related {
	/**
	 * Returns the value of the '<em><b>Parent</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.ModelElement#getElements <em>Elements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  The element that this is a part of. An element in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Parent</em>' container reference.
	 * @see #setParent(ModelElement)
	 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getAbstractModelElement_Parent()
	 * @see org.nasdanika.sdk.runtime.models.core.ModelElement#getElements
	 * @model opposite="elements" transient="false"
	 * @generated
	 */
	ModelElement getParent();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.AbstractModelElement#getParent <em>Parent</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Parent</em>' container reference.
	 * @see #getParent()
	 * @generated
	 */
	void setParent(ModelElement value);

} // AbstractModelElement
