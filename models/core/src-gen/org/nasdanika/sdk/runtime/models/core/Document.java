/**
 */
package org.nasdanika.sdk.runtime.models.core;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Document</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A document with those who answer for it, such as an owner or a reviewer, and where and when it
 * holds: an edition for Canada, or one that applies from July.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getDocument()
 * @model
 * @generated
 */
public interface Document extends org.nasdanika.sdk.runtime.models.core.document.Document, Undergoer, Situated, Staged {
} // Document
