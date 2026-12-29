/**
 */
package org.nasdanika.sdk.runtime.models.core.capability;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;

import org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Capability</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something that can be done. A capability is made of others, to any depth, as on a capability map.
 * 
 * Its satisfactions say which concerns and requirements it is for. One that is for nobody is worth a
 * question. Its requirements are how well it has to be done. Its providers are who does it, and there
 * can be several, or none yet. Its occupancies are where and when there is, or is to be, such a
 * capability.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapability()
 * @model
 * @generated
 */
public interface Capability extends AbstractCapability, CapabilityCatalog, CapabilityProviderCatalog, Satisfier, VariableElement, Kinded, Situated, Staged, Ledger {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The relationships of this capability that are dependencies: on what other capabilities it depends, and how.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<CapabilityDependency> getDependencies();

} // Capability
