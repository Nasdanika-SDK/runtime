/**
 */
package org.nasdanika.sdk.runtime.models.core.role;

import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Actor</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Who can be in a role: an actor, a domain of actors, or a reference to either. A class of another
 * model, such as an employee or a unit of an organization, can implement it, and is then assigned
 * to roles through a reference.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getAbstractActor()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface AbstractActor extends StringIdentity {
} // AbstractActor
