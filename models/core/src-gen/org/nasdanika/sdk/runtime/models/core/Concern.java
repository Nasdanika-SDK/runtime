/**
 */
package org.nasdanika.sdk.runtime.models.core;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.requirement.Verifiable;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Concern</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A concern that can be verified, by asking those who are said to have it. It has a kind, for
 * vocabularies other than goals, needs and pain points, and there can be work on it.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getConcern()
 * @model
 * @generated
 */
public interface Concern extends org.nasdanika.sdk.runtime.models.core.enterprise.Concern, Kinded, Undergoer, Situated, Staged, Verifiable, Workable {
} // Concern
