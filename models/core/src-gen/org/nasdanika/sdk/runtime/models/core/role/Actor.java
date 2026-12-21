/**
 */
package org.nasdanika.sdk.runtime.models.core.role;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Actor</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A person, a team, a service or an agent. The occupancies of an actor are when and where there is
 * one: an employee since a date, in one country.
 * 
 * How an actor proves who they are is not said here. The iam model has principals for that.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getActor()
 * @model
 * @generated
 */
public interface Actor extends NamedElement, Situated, AbstractActor {
} // Actor
