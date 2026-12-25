/**
 */
package org.nasdanika.sdk.runtime.models.core;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Text Document</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A text with those who answer for it, such as an author or an editor. Its occupancies say where
 * and when it holds, and its entries who may read it. This is the text that setting the
 * documentation of an element to a string makes.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getTextDocument()
 * @model
 * @generated
 */
public interface TextDocument extends org.nasdanika.sdk.runtime.models.core.base.TextDocument, Undergoer, Situated, AccessControlled, Staged {
} // TextDocument
