/**
 */
package org.nasdanika.sdk.runtime.models.core.role;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Actor Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A use of an actor or a domain that is defined somewhere else, in the same file or in another. The
 * reference can have documentation of its own, about this use.
 * 
 * The referrers of an actor answer what they are responsible for: from the reference to its
 * assignment, its role and the element.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.role.ActorReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getActorReference()
 * @model
 * @generated
 */
public interface ActorReference extends ModelElement, AbstractActor {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(AbstractActor)
	 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#getActorReference_Target()
	 * @model
	 * @generated
	 */
	AbstractActor getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.role.ActorReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(AbstractActor value);

} // ActorReference
