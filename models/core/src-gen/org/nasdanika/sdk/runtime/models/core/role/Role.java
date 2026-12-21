/**
 */
package org.nasdanika.sdk.runtime.models.core.role;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.NamedElement;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Role</b></em>'.
 * <!-- end-user-doc -->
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
	 * @return the value of the '<em>Assignments</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getRole_Assignments()
	 * @model containment="true"
	 * @generated
	 */
	EList<RoleAssignment> getAssignments();

} // Role
