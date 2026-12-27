/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import java.math.BigDecimal;

import java.time.LocalDate;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Account</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A node of the account hierarchy. An account can hold balances in several commodities, such as
 * a brokerage account with cash and shares. Its entries are its current entries and the composite
 * entries, such as years and statements, that contain the rest. Its occupancies say when it is
 * open, and its roles who answers for it.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Account#getCommodities <em>Commodities</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Account#getNormalBalance <em>Normal Balance</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAccount()
 * @model
 * @generated
 */
public interface Account extends AbstractAccount, AccountCatalog, EntryContainer, Situated, Undergoer, Kinded, Workable {
	/**
	 * Returns the value of the '<em><b>Commodities</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The commodities the account may hold. Empty means unrestricted. The first is the default.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Commodities</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAccount_Commodities()
	 * @model
	 * @generated
	 */
	EList<Commodity> getCommodities();

	/**
	 * Returns the value of the '<em><b>Normal Balance</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * How the balance is shown. Unset means as the parent account shows it, and debit at the top.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Normal Balance</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance
	 * @see #isSetNormalBalance()
	 * @see #unsetNormalBalance()
	 * @see #setNormalBalance(NormalBalance)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAccount_NormalBalance()
	 * @model unique="false" unsettable="true"
	 * @generated
	 */
	NormalBalance getNormalBalance();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Account#getNormalBalance <em>Normal Balance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Normal Balance</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance
	 * @see #isSetNormalBalance()
	 * @see #unsetNormalBalance()
	 * @see #getNormalBalance()
	 * @generated
	 */
	void setNormalBalance(NormalBalance value);

	/**
	 * Unsets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Account#getNormalBalance <em>Normal Balance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSetNormalBalance()
	 * @see #getNormalBalance()
	 * @see #setNormalBalance(NormalBalance)
	 * @generated
	 */
	void unsetNormalBalance();

	/**
	 * Returns whether the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Account#getNormalBalance <em>Normal Balance</em>}' attribute is set.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return whether the value of the '<em>Normal Balance</em>' attribute is set.
	 * @see #unsetNormalBalance()
	 * @see #getNormalBalance()
	 * @see #setNormalBalance(NormalBalance)
	 * @generated
	 */
	boolean isSetNormalBalance();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The ledger the account is in, through its catalogs.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	Ledger getLedger();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The commodity of entries that do not name one: the first commodity of this account or of the one above, or the currency of the nearest ledger that has one.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	Commodity getDefaultCommodity();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The normal balance of this account, or of the nearest one above that has one, or debit.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	NormalBalance getEffectiveNormalBalance();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The balance in a commodity on a date, with the sub-accounts and the accounts referenced from
	 * here rolled up. Transactions dated after the date are left out; a null date takes all of them.
	 * <!-- end-model-doc -->
	 * @model unique="false" commodityUnique="false" dateDataType="org.nasdanika.sdk.runtime.models.core.occupancy.LocalDate" dateUnique="false"
	 * @generated
	 */
	BigDecimal balance(Commodity commodity, LocalDate date);

} // Account
