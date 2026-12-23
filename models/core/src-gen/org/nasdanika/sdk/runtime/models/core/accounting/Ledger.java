/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;

import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionCatalog;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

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
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getActors <em>Actors</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getLedger()
 * @model
 * @generated
 */
public interface Ledger extends DimensionCatalog, CommodityCatalog, AccountCatalog, SourceCatalog, Undergoer {
	/**
	 * Returns the value of the '<em><b>Currency</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The commodity balances are reported in, such as US dollars.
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
	 * Returns the value of the '<em><b>Lifecycles</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The lifecycles of entries.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Lifecycles</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getLedger_Lifecycles()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<Lifecycle> getLifecycles();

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

} // Ledger
