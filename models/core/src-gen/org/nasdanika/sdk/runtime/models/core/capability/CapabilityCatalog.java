/**
 */
package org.nasdanika.sdk.runtime.models.core.capability;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * Capabilities kept together: a group of them, or a capability with those it is made of.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.CapabilityCatalog#getCapabilities <em>Capabilities</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapabilityCatalog()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface CapabilityCatalog extends StringIdentity {
	/**
	 * Returns the value of the '<em><b>Capabilities</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.capability.AbstractCapability}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.capability.AbstractCapability#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Capabilities</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapabilityCatalog_Capabilities()
	 * @see org.nasdanika.sdk.runtime.models.core.capability.AbstractCapability#getCatalog
	 * @model opposite="catalog" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractCapability> getCapabilities();

} // CapabilityCatalog
