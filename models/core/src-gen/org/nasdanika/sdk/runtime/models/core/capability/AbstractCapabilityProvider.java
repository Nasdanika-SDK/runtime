/**
 */
package org.nasdanika.sdk.runtime.models.core.capability;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Capability Provider</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * What a list of providers holds: a provider, a group, or a reference.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.AbstractCapabilityProvider#getCatalog <em>Catalog</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getAbstractCapabilityProvider()
 * @model abstract="true"
 * @generated
 */
public interface AbstractCapabilityProvider extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Catalog</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderCatalog#getProviders <em>Providers</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What holds this. A provider in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Catalog</em>' container reference.
	 * @see #setCatalog(CapabilityProviderCatalog)
	 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getAbstractCapabilityProvider_Catalog()
	 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderCatalog#getProviders
	 * @model opposite="providers" transient="false"
	 * @generated
	 */
	CapabilityProviderCatalog getCatalog();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.capability.AbstractCapabilityProvider#getCatalog <em>Catalog</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Catalog</em>' container reference.
	 * @see #getCatalog()
	 * @generated
	 */
	void setCatalog(CapabilityProviderCatalog value);

} // AbstractCapabilityProvider
