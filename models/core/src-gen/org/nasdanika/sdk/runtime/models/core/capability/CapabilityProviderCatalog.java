/**
 */
package org.nasdanika.sdk.runtime.models.core.capability;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Provider Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Providers kept together: a group of them, or the capability that they provide. A provider that is
 * kept with a capability, directly or in a group, provides it, and nothing else has to say so.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderCatalog#getProviders <em>Providers</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapabilityProviderCatalog()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface CapabilityProviderCatalog extends StringIdentity {
	/**
	 * Returns the value of the '<em><b>Providers</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.capability.AbstractCapabilityProvider}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.capability.AbstractCapabilityProvider#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Providers</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapabilityProviderCatalog_Providers()
	 * @see org.nasdanika.sdk.runtime.models.core.capability.AbstractCapabilityProvider#getCatalog
	 * @model opposite="catalog" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractCapabilityProvider> getProviders();

} // CapabilityProviderCatalog
