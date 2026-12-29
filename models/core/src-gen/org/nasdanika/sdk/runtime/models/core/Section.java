/**
 */
package org.nasdanika.sdk.runtime.models.core;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Section</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A section with those who answer for it, which can be others than those of the document, and where
 * and when it holds.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getSection()
 * @model
 * @generated
 */
public interface Section extends org.nasdanika.sdk.runtime.models.core.document.Section, Undergoer, Situated, Staged {
} // Section
