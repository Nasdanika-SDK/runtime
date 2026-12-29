/**
 */
package org.nasdanika.sdk.runtime.models.core.capability;

import org.nasdanika.sdk.runtime.models.core.related.Relationship;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Dependency</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Its source depends on its target, which is a capability or a reference to one. The source is a
 * capability, or a provider that needs something that others provide. A dependency of another sort is
 * a plain relationship with a name.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.CapabilityDependency#getKind <em>Kind</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapabilityDependency()
 * @model
 * @generated
 */
public interface CapabilityDependency extends Relationship {
	/**
	 * Returns the value of the '<em><b>Kind</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.capability.DependencyKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kind</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.capability.DependencyKind
	 * @see #setKind(DependencyKind)
	 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#getCapabilityDependency_Kind()
	 * @model unique="false"
	 * @generated
	 */
	DependencyKind getKind();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.capability.CapabilityDependency#getKind <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kind</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.capability.DependencyKind
	 * @see #getKind()
	 * @generated
	 */
	void setKind(DependencyKind value);

} // CapabilityDependency
