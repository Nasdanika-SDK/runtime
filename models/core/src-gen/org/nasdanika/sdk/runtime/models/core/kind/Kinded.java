/**
 */
package org.nasdanika.sdk.runtime.models.core.kind;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Kinded</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * An element classified with kinds, in an order that matters when kinds configure.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.kind.Kinded#getKinds <em>Kinds</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getKinded()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface Kinded extends EObject {
	/**
	 * Returns the value of the '<em><b>Kinds</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.kind.AbstractKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kinds</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getKinded_Kinds()
	 * @model containment="true"
	 * @generated
	 */
	EList<AbstractKind> getKinds();

} // Kinded
