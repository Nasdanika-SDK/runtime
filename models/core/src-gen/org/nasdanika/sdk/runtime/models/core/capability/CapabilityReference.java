/**
 */
package org.nasdanika.sdk.runtime.models.core.capability;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * A capability or a group that is defined somewhere else: a shared capability in the map of a unit.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.CapabilityReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapabilityReference()
 * @model
 * @generated
 */
public interface CapabilityReference extends AbstractCapability {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(AbstractCapability)
	 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapabilityReference_Target()
	 * @model
	 * @generated
	 */
	AbstractCapability getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.capability.CapabilityReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(AbstractCapability value);

} // CapabilityReference
