/**
 */
package org.nasdanika.sdk.runtime.models.core;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Stakeholder</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A stakeholder with those who speak for it: a representative of the customers, a contact at the
 * regulator. Its occupancies say where and when it has the interest.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getStakeholder()
 * @model
 * @generated
 */
public interface Stakeholder extends org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder, Undergoer, Situated, Staged {
} // Stakeholder
