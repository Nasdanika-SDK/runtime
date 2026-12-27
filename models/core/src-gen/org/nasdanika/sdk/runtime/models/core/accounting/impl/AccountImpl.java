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
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.Entry;
import org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance;

import org.nasdanika.sdk.runtime.models.core.kind.AbstractKind;
import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;
import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Work;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Account</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl#getAccounts <em>Accounts</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl#getEntries <em>Entries</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl#getCommodities <em>Commodities</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl#getNormalBalance <em>Normal Balance</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AccountImpl extends AbstractAccountImpl implements Account {
	/**
	 * The default value of the '{@link #getNormalBalance() <em>Normal Balance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNormalBalance()
	 * @generated
	 * @ordered
	 */
	protected static final NormalBalance NORMAL_BALANCE_EDEFAULT = NormalBalance.DEBIT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AccountImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AccountingPackage.Literals.ACCOUNT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractAccount> getAccounts() {
		return (EList<AbstractAccount>)eDynamicGet(AccountingPackage.ACCOUNT__ACCOUNTS, AccountingPackage.Literals.ACCOUNT_CATALOG__ACCOUNTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Entry> getEntries() {
		return (EList<Entry>)eDynamicGet(AccountingPackage.ACCOUNT__ENTRIES, AccountingPackage.Literals.ENTRY_CONTAINER__ENTRIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(AccountingPackage.ACCOUNT__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(AccountingPackage.ACCOUNT__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(AccountingPackage.ACCOUNT__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(AccountingPackage.ACCOUNT__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Commodity> getCommodities() {
		return (EList<Commodity>)eDynamicGet(AccountingPackage.ACCOUNT__COMMODITIES, AccountingPackage.Literals.ACCOUNT__COMMODITIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NormalBalance getNormalBalance() {
		return (NormalBalance)eDynamicGet(AccountingPackage.ACCOUNT__NORMAL_BALANCE, AccountingPackage.Literals.ACCOUNT__NORMAL_BALANCE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setNormalBalance(NormalBalance newNormalBalance) {
		eDynamicSet(AccountingPackage.ACCOUNT__NORMAL_BALANCE, AccountingPackage.Literals.ACCOUNT__NORMAL_BALANCE, newNormalBalance);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void unsetNormalBalance() {
		eDynamicUnset(AccountingPackage.ACCOUNT__NORMAL_BALANCE, AccountingPackage.Literals.ACCOUNT__NORMAL_BALANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isSetNormalBalance() {
		return eDynamicIsSet(AccountingPackage.ACCOUNT__NORMAL_BALANCE, AccountingPackage.Literals.ACCOUNT__NORMAL_BALANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Ledger getLedger() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getLedger(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity getDefaultCommodity() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getDefaultCommodity(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NormalBalance getEffectiveNormalBalance() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveNormalBalance(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BigDecimal balance(final Commodity commodity, final LocalDate date) {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.balance(this, commodity, date);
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
	public EList<Entry> getAllEntries() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getAllEntries(this);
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
			case AccountingPackage.ACCOUNT__ACCOUNTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getAccounts()).basicAdd(otherEnd, msgs);
			case AccountingPackage.ACCOUNT__ENTRIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getEntries()).basicAdd(otherEnd, msgs);
			case AccountingPackage.ACCOUNT__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case AccountingPackage.ACCOUNT__WORK:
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
			case AccountingPackage.ACCOUNT__ACCOUNTS:
				return ((InternalEList<?>)getAccounts()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ACCOUNT__ENTRIES:
				return ((InternalEList<?>)getEntries()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ACCOUNT__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ACCOUNT__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ACCOUNT__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ACCOUNT__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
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
			case AccountingPackage.ACCOUNT__ACCOUNTS:
				return getAccounts();
			case AccountingPackage.ACCOUNT__ENTRIES:
				return getEntries();
			case AccountingPackage.ACCOUNT__OCCUPANCIES:
				return getOccupancies();
			case AccountingPackage.ACCOUNT__ROLES:
				return getRoles();
			case AccountingPackage.ACCOUNT__KINDS:
				return getKinds();
			case AccountingPackage.ACCOUNT__WORK:
				return getWork();
			case AccountingPackage.ACCOUNT__COMMODITIES:
				return getCommodities();
			case AccountingPackage.ACCOUNT__NORMAL_BALANCE:
				return getNormalBalance();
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
			case AccountingPackage.ACCOUNT__ACCOUNTS:
				getAccounts().clear();
				getAccounts().addAll((Collection<? extends AbstractAccount>)newValue);
				return;
			case AccountingPackage.ACCOUNT__ENTRIES:
				getEntries().clear();
				getEntries().addAll((Collection<? extends Entry>)newValue);
				return;
			case AccountingPackage.ACCOUNT__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case AccountingPackage.ACCOUNT__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case AccountingPackage.ACCOUNT__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case AccountingPackage.ACCOUNT__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case AccountingPackage.ACCOUNT__COMMODITIES:
				getCommodities().clear();
				getCommodities().addAll((Collection<? extends Commodity>)newValue);
				return;
			case AccountingPackage.ACCOUNT__NORMAL_BALANCE:
				setNormalBalance((NormalBalance)newValue);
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
			case AccountingPackage.ACCOUNT__ACCOUNTS:
				getAccounts().clear();
				return;
			case AccountingPackage.ACCOUNT__ENTRIES:
				getEntries().clear();
				return;
			case AccountingPackage.ACCOUNT__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case AccountingPackage.ACCOUNT__ROLES:
				getRoles().clear();
				return;
			case AccountingPackage.ACCOUNT__KINDS:
				getKinds().clear();
				return;
			case AccountingPackage.ACCOUNT__WORK:
				getWork().clear();
				return;
			case AccountingPackage.ACCOUNT__COMMODITIES:
				getCommodities().clear();
				return;
			case AccountingPackage.ACCOUNT__NORMAL_BALANCE:
				unsetNormalBalance();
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
			case AccountingPackage.ACCOUNT__ACCOUNTS:
				return !getAccounts().isEmpty();
			case AccountingPackage.ACCOUNT__ENTRIES:
				return !getEntries().isEmpty();
			case AccountingPackage.ACCOUNT__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case AccountingPackage.ACCOUNT__ROLES:
				return !getRoles().isEmpty();
			case AccountingPackage.ACCOUNT__KINDS:
				return !getKinds().isEmpty();
			case AccountingPackage.ACCOUNT__WORK:
				return !getWork().isEmpty();
			case AccountingPackage.ACCOUNT__COMMODITIES:
				return !getCommodities().isEmpty();
			case AccountingPackage.ACCOUNT__NORMAL_BALANCE:
				return isSetNormalBalance();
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
		if (baseClass == AccountCatalog.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ACCOUNT__ACCOUNTS: return AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == EntryContainer.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ACCOUNT__ENTRIES: return AccountingPackage.ENTRY_CONTAINER__ENTRIES;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ACCOUNT__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ACCOUNT__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ACCOUNT__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ACCOUNT__WORK: return WorkPackage.WORKABLE__WORK;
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
		if (baseClass == AccountCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS: return AccountingPackage.ACCOUNT__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == EntryContainer.class) {
			switch (baseFeatureID) {
				case AccountingPackage.ENTRY_CONTAINER__ENTRIES: return AccountingPackage.ACCOUNT__ENTRIES;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return AccountingPackage.ACCOUNT__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return AccountingPackage.ACCOUNT__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return AccountingPackage.ACCOUNT__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return AccountingPackage.ACCOUNT__WORK;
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
		if (baseClass == AccountCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == EntryContainer.class) {
			switch (baseOperationID) {
				case AccountingPackage.ENTRY_CONTAINER___GET_ALL_ENTRIES: return AccountingPackage.ACCOUNT___GET_ALL_ENTRIES;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return AccountingPackage.ACCOUNT___GET_ALL_WORK;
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
			case AccountingPackage.ACCOUNT___GET_LEDGER:
				return getLedger();
			case AccountingPackage.ACCOUNT___GET_DEFAULT_COMMODITY:
				return getDefaultCommodity();
			case AccountingPackage.ACCOUNT___GET_EFFECTIVE_NORMAL_BALANCE:
				return getEffectiveNormalBalance();
			case AccountingPackage.ACCOUNT___BALANCE__COMMODITY_LOCALDATE:
				return balance((Commodity)arguments.get(0), (LocalDate)arguments.get(1));
			case AccountingPackage.ACCOUNT___GET_ALL_WORK:
				return getAllWork();
			case AccountingPackage.ACCOUNT___GET_ALL_ENTRIES:
				return getAllEntries();
		}
		return super.eInvoke(operationID, arguments);
	}

} //AccountImpl
