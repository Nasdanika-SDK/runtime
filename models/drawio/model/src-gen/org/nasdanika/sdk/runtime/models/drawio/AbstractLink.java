/**
 */
package org.nasdanika.sdk.runtime.models.drawio;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Link</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Base class for the contents of the 'link' attribute.
 * 
 * Draw.io puts three different things in that one attribute - an ordinary URL, a
 * data: URI naming a page or an element, or a JSON blob of custom actions - so a
 * single polymorphic reference is a more honest model than three optional
 * attributes, and it keeps "what happens when this shape is clicked" answerable
 * with one question.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.drawio.DrawioPackage#getAbstractLink()
 * @model abstract="true"
 * @generated
 */
public interface AbstractLink extends EObject {
} // AbstractLink
