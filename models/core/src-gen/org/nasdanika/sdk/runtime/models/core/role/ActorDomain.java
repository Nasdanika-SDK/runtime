/**
 */
package org.nasdanika.sdk.runtime.models.core.role;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Actor Domain</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Actors that belong together: a team, a unit, the people of a customer. A domain is an actor too,
 * so a team can be in a role as one person can. Domains nest.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.role.ActorDomain#getActors <em>Actors</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getActorDomain()
 * @model
 * @generated
 */
public interface ActorDomain extends NamedElement, AbstractActor {
	/**
	 * Returns the value of the '<em><b>Actors</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.role.AbstractActor}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The actors of the domain, defined here, or referred to if they are defined somewhere else: a
	 * person in two teams is defined in one of them.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Actors</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getActorDomain_Actors()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractActor> getActors();

} // ActorDomain
