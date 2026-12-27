/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import java.math.BigDecimal;

import java.time.LocalDate;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;

import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionCatalog;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Ledger</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * The root: one per household, per concern, or per architecture. Its dimensions include the
 * calendar that dates entries, its lifecycles stage entries, and its actors are the people and
 * organizations that entries name as counterparties.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getCurrency <em>Currency</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getEntryLifecycles <em>Entry Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getActors <em>Actors</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getLedger()
 * @model
 * @generated
 */
public interface Ledger extends DimensionCatalog, CommodityCatalog, AccountCatalog, SourceCatalog, Undergoer, Workable {
	/**
	 * Returns the value of the '<em><b>Currency</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The commodity balances are reported in, such as US dollars. If it is not set, the accounts of a
	 * ledger inside another one, such as an element of a diagram, use the currency of the outer one.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Currency</em>' reference.
	 * @see #setCurrency(Commodity)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getLedger_Currency()
	 * @model
	 * @generated
	 */
	Commodity getCurrency();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getCurrency <em>Currency</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Currency</em>' reference.
	 * @see #getCurrency()
	 * @generated
	 */
	void setCurrency(Commodity value);

	/**
	 * Returns the value of the '<em><b>Entry Lifecycles</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The lifecycles of entries. Not those of the ledger itself: a ledger that is Staged, such as a
	 * diagram element, refers to its own in lifecycles.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Entry Lifecycles</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getLedger_EntryLifecycles()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<Lifecycle> getEntryLifecycles();

	/**
	 * Returns the value of the '<em><b>Actors</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.role.AbstractActor}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Counterparties and owners: an employer, a store, a bank, the members of the household.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Actors</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getLedger_Actors()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractActor> getActors();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The balance in a commodity on a date of the accounts with an id, in this ledger and in the
	 * ledgers inside it at any depth, such as the elements of a diagram and the work on accounts and
	 * entries, with their sub-accounts and the accounts referenced from them. So the running cost of
	 * a system includes that of its parts, and the hours of a project those of its tasks, if both
	 * have an account with the same id. An account that is reached twice is counted once, and the
	 * balance is zero if there is no such account.
	 * 
	 * Without an id it is the balance of all accounts, which is zero for a ledger where every
	 * movement has both legs. Without a commodity it is in the currency of this ledger, or of the
	 * nearest one around it that has one, and null if none has. Transactions dated after the date
	 * are left out; a null date takes all of them. Other commodities are not converted: for that,
	 * there is AccountingSupport.value.
	 * <!-- end-model-doc -->
	 * @model unique="false" accountIdUnique="false" commodityUnique="false" dateDataType="org.nasdanika.sdk.runtime.models.core.occupancy.LocalDate" dateUnique="false"
	 * @generated
	 */
	BigDecimal balance(String accountId, Commodity commodity, LocalDate date);

} // Ledger
