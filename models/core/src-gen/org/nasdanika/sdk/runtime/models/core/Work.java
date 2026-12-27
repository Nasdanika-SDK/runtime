/**
 */
package org.nasdanika.sdk.runtime.models.core;

import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Work</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Work that is a ledger: what it takes, such as hours of people, tokens of assistants and materials,
 * is booked to its accounts, and what its parts take rolls up. An estimate is an entry too, in
 * an account of its own, so that the two can be compared. The ledger of a project has the calendar,
 * the actors and the commodities that its parts refer to.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getWork()
 * @model
 * @generated
 */
public interface Work extends org.nasdanika.sdk.runtime.models.core.work.Work, Ledger {
} // Work
