/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Representation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Representation#getElements <em>Elements</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getRepresentation()
 * @model
 * @generated
 */
public interface Representation extends RepresentationElement {
	/**
	 * Returns the value of the '<em><b>Elements</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.enterprise.RepresentationElement}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Elements</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getRepresentation_Elements()
	 * @model containment="true"
	 * @generated
	 */
	EList<RepresentationElement> getElements();

} // Representation
