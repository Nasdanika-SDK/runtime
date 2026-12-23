/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import java.math.BigDecimal;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Composite Transaction</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A transaction made of parts: a receipt made of line items, a request made of calls, a run of an
 * evaluation made of retries. The parts are booked, and the composite is not. Its amount, if it
 * has one, is what the parts are checked against; without one, its amount is their sum. A part
 * without a date is as of the date of the composite.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getCompositeTransaction()
 * @model
 * @generated
 */
public interface CompositeTransaction extends Transaction, EntryContainer {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The amount less the sum of the parts in its commodity: zero if they add up. Null if the
	 * composite has no amount of its own, or no parts.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	BigDecimal getDiscrepancy();

} // CompositeTransaction
