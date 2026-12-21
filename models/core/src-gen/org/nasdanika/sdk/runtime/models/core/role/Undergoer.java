/**
 */
package org.nasdanika.sdk.runtime.models.core.role;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Undergoer</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something that somebody is responsible for: a policy, a system, a section of a document. An
 * element without roles has nobody, which is worth asking about.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.role.Undergoer#getRoles <em>Roles</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getUndergoer()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface Undergoer extends EObject {
	/**
	 * Returns the value of the '<em><b>Roles</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.role.Role}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The capacities in which somebody is responsible for this element.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Roles</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getUndergoer_Roles()
	 * @model containment="true"
	 * @generated
	 */
	EList<Role> getRoles();

} // Undergoer
