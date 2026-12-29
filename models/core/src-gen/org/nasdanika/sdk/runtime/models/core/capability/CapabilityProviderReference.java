/**
 */
package org.nasdanika.sdk.runtime.models.core.capability;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Provider Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A provider that is defined somewhere else, listed here too: a provider or a group, and also an
 * element of another model, such as a system of an architecture, which does not have to be described
 * a second time to be a provider.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapabilityProviderReference()
 * @model
 * @generated
 */
public interface CapabilityProviderReference extends AbstractCapabilityProvider {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(EObject)
	 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapabilityProviderReference_Target()
	 * @model
	 * @generated
	 */
	EObject getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(EObject value);

} // CapabilityProviderReference
