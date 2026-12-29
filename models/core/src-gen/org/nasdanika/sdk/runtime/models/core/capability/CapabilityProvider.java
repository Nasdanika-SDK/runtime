/**
 */
package org.nasdanika.sdk.runtime.models.core.capability;

import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;

import org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Provider</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Somebody or something that provides capabilities: a product, a team, a person with a skill, a
 * service of a vendor, an agent. The one it is kept with it provides by being there, and others by
 * provisions.
 * 
 * It has requirements and decisions of its own, and since it is a ledger, what it costs is booked to
 * it.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapabilityProvider()
 * @model
 * @generated
 */
public interface CapabilityProvider extends AbstractCapabilityProvider, Satisfier, VariableElement, Kinded, Situated, Staged, Ledger {
} // CapabilityProvider
