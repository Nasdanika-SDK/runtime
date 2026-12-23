/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import java.math.BigDecimal;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Assertion</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A statement of fact about the account: its balance at the end of a day, such as the balance on
 * a statement.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Assertion#getBalance <em>Balance</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Assertion#getBalanceEvaluator <em>Balance Evaluator</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAssertion()
 * @model
 * @generated
 */
public interface Assertion extends Entry {
	/**
	 * Returns the value of the '<em><b>Balance</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The balance as a value.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Balance</em>' attribute.
	 * @see #setBalance(BigDecimal)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAssertion_Balance()
	 * @model unique="false"
	 * @generated
	 */
	BigDecimal getBalance();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Assertion#getBalance <em>Balance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Balance</em>' attribute.
	 * @see #getBalance()
	 * @generated
	 */
	void setBalance(BigDecimal value);

	/**
	 * Returns the value of the '<em><b>Balance Evaluator</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The balance as a formula. If it is set, it is what counts, and it can compute the balance
	 * from the value, which it sees as balance. It also sees the assertion as entry, its account as
	 * account, the ledger as ledger, and the effective date as date.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Balance Evaluator</em>' containment reference.
	 * @see #setBalanceEvaluator(Evaluator)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAssertion_BalanceEvaluator()
	 * @model containment="true"
	 * @generated
	 */
	Evaluator getBalanceEvaluator();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Assertion#getBalanceEvaluator <em>Balance Evaluator</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Balance Evaluator</em>' containment reference.
	 * @see #getBalanceEvaluator()
	 * @generated
	 */
	void setBalanceEvaluator(Evaluator value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The balance: what the evaluator computes, or the value, rounded to the digits of the commodity.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	BigDecimal getEffectiveBalance();

} // Assertion
