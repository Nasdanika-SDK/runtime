/**
 */
package org.nasdanika.sdk.runtime.models.core.role;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Assignment</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Actors in a role, for a time. The occupancies of an assignment are when and where it holds.
 * Without any, it holds always and everywhere.
 * 
 * Actors who are in the role together, from the same date, are in one assignment. Actors who come
 * and go separately are in assignments of their own.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.role.RoleAssignment#getComment <em>Comment</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.role.RoleAssignment#getActors <em>Actors</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getRoleAssignment()
 * @model
 * @generated
 */
public interface RoleAssignment extends Situated {
	/**
	 * Returns the value of the '<em><b>Comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Why these actors, and why now. Markdown.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Comment</em>' attribute.
	 * @see #setComment(String)
	 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getRoleAssignment_Comment()
	 * @model unique="false"
	 * @generated
	 */
	String getComment();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.role.RoleAssignment#getComment <em>Comment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Comment</em>' attribute.
	 * @see #getComment()
	 * @generated
	 */
	void setComment(String value);

	/**
	 * Returns the value of the '<em><b>Actors</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.role.AbstractActor}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * Who is in the role. As a rule these are references, since an actor is defined once and has
	 * roles with many elements.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Actors</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getRoleAssignment_Actors()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractActor> getActors();

} // RoleAssignment
