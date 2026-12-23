/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import java.math.BigDecimal;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Transaction</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A movement on the account, with the legs on other accounts that it corresponds to, where they
 * are known. A paycheck is one leg on the employer's income account, with legs for taxes,
 * retirement contributions, and the deposits to checking and savings.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getAmount <em>Amount</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getAmountEvaluator <em>Amount Evaluator</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getCorrespondents <em>Correspondents</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getTransaction()
 * @model
 * @generated
 */
public interface Transaction extends Entry {
	/**
	 * Returns the value of the '<em><b>Amount</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The amount as a value. Positive is a debit, negative a credit.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Amount</em>' attribute.
	 * @see #setAmount(BigDecimal)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getTransaction_Amount()
	 * @model unique="false"
	 * @generated
	 */
	BigDecimal getAmount();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getAmount <em>Amount</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Amount</em>' attribute.
	 * @see #getAmount()
	 * @generated
	 */
	void setAmount(BigDecimal value);

	/**
	 * Returns the value of the '<em><b>Amount Evaluator</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The amount as a formula. If it is set, it is what counts, and it can compute the amount from
	 * the value, which it sees as amount. It also sees the transaction as entry, its account as
	 * account, the ledger as ledger, the effective date as date, and the other legs as others, so
	 * a leg can be a share of another one, or what balances them.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Amount Evaluator</em>' containment reference.
	 * @see #setAmountEvaluator(Evaluator)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getTransaction_AmountEvaluator()
	 * @model containment="true"
	 * @generated
	 */
	Evaluator getAmountEvaluator();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getAmountEvaluator <em>Amount Evaluator</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Amount Evaluator</em>' containment reference.
	 * @see #getAmountEvaluator()
	 * @generated
	 */
	void setAmountEvaluator(Evaluator value);

	/**
	 * Returns the value of the '<em><b>Correspondents</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The other legs of the movement. Symmetric by convention, since a reference cannot be its own
	 * opposite: link legs with AccountingSupport.correspond, which sets both sides. A leg reached
	 * from either side is a leg.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Correspondents</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getTransaction_Correspondents()
	 * @model
	 * @generated
	 */
	EList<Transaction> getCorrespondents();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The amount: what the evaluator computes, or the value, rounded to the digits of the
	 * commodity. For a composite transaction with neither, the sum of its parts.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	BigDecimal getEffectiveAmount();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * All legs of the movement: this one and those it corresponds to, directly or through other legs.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Transaction> getLegs();

} // Transaction
