/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Representation Element</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something shown. A representation is a representation element, so representations nest, as
 * sections do in a document.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.RepresentationElement#getRepresents <em>Represents</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getRepresentationElement()
 * @model abstract="true"
 * @generated
 */
public interface RepresentationElement extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Represents</b></em>' reference list.
	 * The list contents are of type {@link org.eclipse.emf.ecore.EObject}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The model elements this one shows.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Represents</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getRepresentationElement_Represents()
	 * @model
	 * @generated
	 */
	EList<EObject> getRepresents();

} // RepresentationElement
