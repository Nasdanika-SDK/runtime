/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import java.math.BigDecimal;

import java.time.LocalDate;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Composite Assertion</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * An assertion that contains entries: a period. A statement states the closing balance, and
 * contains the opening balance, as an assertion dated the day before its first day, and the
 * transactions; it reconciles if they add up. A year contains statements or months and states
 * nothing. A forecast or a budget contains entries at future dates.
 * 
 * Its date is its last day. Its first day is the day after the opening balance, or the start of
 * its occupancy on the calendar, or the earliest of its entries.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getCompositeAssertion()
 * @model
 * @generated
 */
public interface CompositeAssertion extends Assertion, EntryContainer {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The opening balance: the earliest of the assertions among the entries that are neither composite nor transactions. Null if there is none.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	Assertion getOpening();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The first day.
	 * <!-- end-model-doc -->
	 * @model kind="operation" dataType="org.nasdanika.sdk.runtime.models.core.accounting.LocalDate" unique="false"
	 * @generated
	 */
	LocalDate getStart();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The closing balance less the opening balance and the booked transactions in it, in the
	 * commodity of the opening balance: zero for a period that reconciles. Null if there is no
	 * closing or no opening balance.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	BigDecimal getDiscrepancy();

} // CompositeAssertion
