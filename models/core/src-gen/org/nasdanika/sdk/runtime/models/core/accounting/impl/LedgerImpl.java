/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting.impl;

import java.lang.reflect.InvocationTargetException;

import java.math.BigDecimal;

import java.time.LocalDate;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;

import org.nasdanika.sdk.runtime.models.core.occupancy.impl.DimensionCatalogImpl;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Work;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Ledger</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl#getCommodities <em>Commodities</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl#getAccounts <em>Accounts</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl#getSources <em>Sources</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl#getCurrency <em>Currency</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl#getEntryLifecycles <em>Entry Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl#getActors <em>Actors</em>}</li>
 * </ul>
 *
 * @generated
 */
public class LedgerImpl extends DimensionCatalogImpl implements Ledger {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected LedgerImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AccountingPackage.Literals.LEDGER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCommodity> getCommodities() {
		return (EList<AbstractCommodity>)eDynamicGet(AccountingPackage.LEDGER__COMMODITIES, AccountingPackage.Literals.COMMODITY_CATALOG__COMMODITIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractAccount> getAccounts() {
		return (EList<AbstractAccount>)eDynamicGet(AccountingPackage.LEDGER__ACCOUNTS, AccountingPackage.Literals.ACCOUNT_CATALOG__ACCOUNTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractSource> getSources() {
		return (EList<AbstractSource>)eDynamicGet(AccountingPackage.LEDGER__SOURCES, AccountingPackage.Literals.SOURCE_CATALOG__SOURCES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(AccountingPackage.LEDGER__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(AccountingPackage.LEDGER__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity getCurrency() {
		return (Commodity)eDynamicGet(AccountingPackage.LEDGER__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity basicGetCurrency() {
		return (Commodity)eDynamicGet(AccountingPackage.LEDGER__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCurrency(Commodity newCurrency) {
		eDynamicSet(AccountingPackage.LEDGER__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, newCurrency);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getEntryLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(AccountingPackage.LEDGER__ENTRY_LIFECYCLES, AccountingPackage.Literals.LEDGER__ENTRY_LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractActor> getActors() {
		return (EList<AbstractActor>)eDynamicGet(AccountingPackage.LEDGER__ACTORS, AccountingPackage.Literals.LEDGER__ACTORS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BigDecimal balance(final String accountId, final Commodity commodity, final LocalDate date) {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.balance(this, accountId, commodity, date);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Work> getAllWork() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getAllWork(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case AccountingPackage.LEDGER__COMMODITIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getCommodities()).basicAdd(otherEnd, msgs);
			case AccountingPackage.LEDGER__ACCOUNTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getAccounts()).basicAdd(otherEnd, msgs);
			case AccountingPackage.LEDGER__SOURCES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getSources()).basicAdd(otherEnd, msgs);
			case AccountingPackage.LEDGER__WORK:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getWork()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case AccountingPackage.LEDGER__COMMODITIES:
				return ((InternalEList<?>)getCommodities()).basicRemove(otherEnd, msgs);
			case AccountingPackage.LEDGER__ACCOUNTS:
				return ((InternalEList<?>)getAccounts()).basicRemove(otherEnd, msgs);
			case AccountingPackage.LEDGER__SOURCES:
				return ((InternalEList<?>)getSources()).basicRemove(otherEnd, msgs);
			case AccountingPackage.LEDGER__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case AccountingPackage.LEDGER__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case AccountingPackage.LEDGER__ENTRY_LIFECYCLES:
				return ((InternalEList<?>)getEntryLifecycles()).basicRemove(otherEnd, msgs);
			case AccountingPackage.LEDGER__ACTORS:
				return ((InternalEList<?>)getActors()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AccountingPackage.LEDGER__COMMODITIES:
				return getCommodities();
			case AccountingPackage.LEDGER__ACCOUNTS:
				return getAccounts();
			case AccountingPackage.LEDGER__SOURCES:
				return getSources();
			case AccountingPackage.LEDGER__ROLES:
				return getRoles();
			case AccountingPackage.LEDGER__WORK:
				return getWork();
			case AccountingPackage.LEDGER__CURRENCY:
				if (resolve) return getCurrency();
				return basicGetCurrency();
			case AccountingPackage.LEDGER__ENTRY_LIFECYCLES:
				return getEntryLifecycles();
			case AccountingPackage.LEDGER__ACTORS:
				return getActors();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case AccountingPackage.LEDGER__COMMODITIES:
				getCommodities().clear();
				getCommodities().addAll((Collection<? extends AbstractCommodity>)newValue);
				return;
			case AccountingPackage.LEDGER__ACCOUNTS:
				getAccounts().clear();
				getAccounts().addAll((Collection<? extends AbstractAccount>)newValue);
				return;
			case AccountingPackage.LEDGER__SOURCES:
				getSources().clear();
				getSources().addAll((Collection<? extends AbstractSource>)newValue);
				return;
			case AccountingPackage.LEDGER__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case AccountingPackage.LEDGER__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case AccountingPackage.LEDGER__CURRENCY:
				setCurrency((Commodity)newValue);
				return;
			case AccountingPackage.LEDGER__ENTRY_LIFECYCLES:
				getEntryLifecycles().clear();
				getEntryLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case AccountingPackage.LEDGER__ACTORS:
				getActors().clear();
				getActors().addAll((Collection<? extends AbstractActor>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case AccountingPackage.LEDGER__COMMODITIES:
				getCommodities().clear();
				return;
			case AccountingPackage.LEDGER__ACCOUNTS:
				getAccounts().clear();
				return;
			case AccountingPackage.LEDGER__SOURCES:
				getSources().clear();
				return;
			case AccountingPackage.LEDGER__ROLES:
				getRoles().clear();
				return;
			case AccountingPackage.LEDGER__WORK:
				getWork().clear();
				return;
			case AccountingPackage.LEDGER__CURRENCY:
				setCurrency((Commodity)null);
				return;
			case AccountingPackage.LEDGER__ENTRY_LIFECYCLES:
				getEntryLifecycles().clear();
				return;
			case AccountingPackage.LEDGER__ACTORS:
				getActors().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case AccountingPackage.LEDGER__COMMODITIES:
				return !getCommodities().isEmpty();
			case AccountingPackage.LEDGER__ACCOUNTS:
				return !getAccounts().isEmpty();
			case AccountingPackage.LEDGER__SOURCES:
				return !getSources().isEmpty();
			case AccountingPackage.LEDGER__ROLES:
				return !getRoles().isEmpty();
			case AccountingPackage.LEDGER__WORK:
				return !getWork().isEmpty();
			case AccountingPackage.LEDGER__CURRENCY:
				return basicGetCurrency() != null;
			case AccountingPackage.LEDGER__ENTRY_LIFECYCLES:
				return !getEntryLifecycles().isEmpty();
			case AccountingPackage.LEDGER__ACTORS:
				return !getActors().isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == CommodityCatalog.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.LEDGER__COMMODITIES: return AccountingPackage.COMMODITY_CATALOG__COMMODITIES;
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.LEDGER__ACCOUNTS: return AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.LEDGER__SOURCES: return AccountingPackage.SOURCE_CATALOG__SOURCES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.LEDGER__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.LEDGER__WORK: return WorkPackage.WORKABLE__WORK;
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == CommodityCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.COMMODITY_CATALOG__COMMODITIES: return AccountingPackage.LEDGER__COMMODITIES;
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS: return AccountingPackage.LEDGER__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.SOURCE_CATALOG__SOURCES: return AccountingPackage.LEDGER__SOURCES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return AccountingPackage.LEDGER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return AccountingPackage.LEDGER__WORK;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedOperationID(int baseOperationID, Class<?> baseClass) {
		if (baseClass == CommodityCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return AccountingPackage.LEDGER___GET_ALL_WORK;
				default: return -1;
			}
		}
		return super.eDerivedOperationID(baseOperationID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case AccountingPackage.LEDGER___BALANCE__STRING_COMMODITY_LOCALDATE:
				return balance((String)arguments.get(0), (Commodity)arguments.get(1), (LocalDate)arguments.get(2));
			case AccountingPackage.LEDGER___GET_ALL_WORK:
				return getAllWork();
		}
		return super.eInvoke(operationID, arguments);
	}

} //LedgerImpl
