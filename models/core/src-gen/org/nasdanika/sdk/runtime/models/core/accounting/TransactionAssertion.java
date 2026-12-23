/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Transaction Assertion</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A transaction that is also an assertion: both the movement and the resulting balance are known
 * facts, such as a line of a statement with the running balance.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getTransactionAssertion()
 * @model
 * @generated
 */
public interface TransactionAssertion extends Transaction, Assertion {
} // TransactionAssertion
