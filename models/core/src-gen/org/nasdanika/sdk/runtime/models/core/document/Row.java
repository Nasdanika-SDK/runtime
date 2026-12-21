/**
 */
package org.nasdanika.sdk.runtime.models.core.document;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

import org.nasdanika.sdk.runtime.models.core.enterprise.Representation;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Row</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.Row#getCells <em>Cells</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getRow()
 * @model
 * @generated
 */
public interface Row extends EObject {
	/**
	 * Returns the value of the '<em><b>Cells</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.enterprise.Representation}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cells</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getRow_Cells()
	 * @model containment="true"
	 * @generated
	 */
	EList<Representation> getCells();

} // Row
