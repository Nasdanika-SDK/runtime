/**
 */
package org.nasdanika.sdk.runtime.models.core.capability;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Provision</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Its source provides its target, a capability. It is a satisfaction, so it can be partial, and it can
 * be verified: a certificate of a person, a demonstration of a product, or a reference project is a
 * verification with a method, a date and somebody who did it. Its occupancies are where and when the
 * capability is provided: since July, and not in Asia.
 * 
 * Any related element can have provisions, and not only a provider.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getProvision()
 * @model
 * @generated
 */
public interface Provision extends Satisfaction, Situated {
} // Provision
