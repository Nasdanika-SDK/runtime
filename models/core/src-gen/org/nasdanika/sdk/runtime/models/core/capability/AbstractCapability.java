/**
 */
package org.nasdanika.sdk.runtime.models.core.capability;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Capability</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * What a list of capabilities holds: a capability, a group, or a reference to either.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.AbstractCapability#getCatalog <em>Catalog</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getAbstractCapability()
 * @model abstract="true"
 * @generated
 */
public interface AbstractCapability extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Catalog</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.capability.CapabilityCatalog#getCapabilities <em>Capabilities</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What holds this. A capability in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Catalog</em>' container reference.
	 * @see #setCatalog(CapabilityCatalog)
	 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getAbstractCapability_Catalog()
	 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityCatalog#getCapabilities
	 * @model opposite="capabilities" transient="false"
	 * @generated
	 */
	CapabilityCatalog getCatalog();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.capability.AbstractCapability#getCatalog <em>Catalog</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Catalog</em>' container reference.
	 * @see #getCatalog()
	 * @generated
	 */
	void setCatalog(CapabilityCatalog value);

} // AbstractCapability
