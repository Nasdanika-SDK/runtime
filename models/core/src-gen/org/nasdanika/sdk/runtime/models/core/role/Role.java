/**
 */
package org.nasdanika.sdk.runtime.models.core.role;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Role</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A capacity in which somebody is responsible for an element: its name is "Owner", "Reviewer" or
 * "Author". A role is a part of its element, so two policies have two roles named "Owner". A role
 * with no assignments, or with none that holds now, is vacant.
 * 
 * The occupancies of a role are when and where the element has it, whoever is in it: a reviewer
 * for a pilot only.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.role.Role#getAssignments <em>Assignments</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getRole()
 * @model
 * @generated
 */
public interface Role extends NamedElement, Situated {
	/**
	 * Returns the value of the '<em><b>Assignments</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.role.RoleAssignment}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Who is in the role, and who was. An assignment that is over stays, as the history of the role.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Assignments</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getRole_Assignments()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<RoleAssignment> getAssignments();

} // Role
