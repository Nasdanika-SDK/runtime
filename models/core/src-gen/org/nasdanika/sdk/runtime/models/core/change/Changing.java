/**
 */
package org.nasdanika.sdk.runtime.models.core.change;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Changing</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something that carries changes to apply to a host: a kind, a transition.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.Changing#getChanges <em>Changes</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getChanging()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface Changing extends EObject {
	/**
	 * Returns the value of the '<em><b>Changes</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.change.AbstractChange}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Changes</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getChanging_Changes()
	 * @model containment="true"
	 * @generated
	 */
	EList<AbstractChange> getChanges();

} // Changing
