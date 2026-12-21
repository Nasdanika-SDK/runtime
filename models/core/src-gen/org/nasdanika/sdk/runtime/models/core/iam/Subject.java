/**
 */
package org.nasdanika.sdk.runtime.models.core.iam;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Subject</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Anyone or anything access can be granted to or denied. Subjects can be
 * assigned IAM roles and can carry subject-side permissions directly,
 * though permissions usually live on roles.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.Subject#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.Subject#getPermissions <em>Permissions</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.iam.IamPackage#getSubject()
 * @model abstract="true"
 * @generated
 */
public interface Subject extends ModelElement, Situated {
	/**
	 * Returns the value of the '<em><b>Roles</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.iam.Role}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Roles</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.iam.IamPackage#getSubject_Roles()
	 * @model
	 * @generated
	 */
	EList<Role> getRoles();

	/**
	 * Returns the value of the '<em><b>Permissions</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.iam.Permission}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Permissions</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.iam.IamPackage#getSubject_Permissions()
	 * @model containment="true"
	 * @generated
	 */
	EList<Permission> getPermissions();

} // Subject
