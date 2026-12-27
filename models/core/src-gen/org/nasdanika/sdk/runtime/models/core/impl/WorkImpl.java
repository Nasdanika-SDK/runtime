/**
 */
package org.nasdanika.sdk.runtime.models.core.impl;

import java.lang.reflect.InvocationTargetException;

import java.math.BigDecimal;

import java.time.LocalDate;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.Work;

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

import org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionCatalog;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Work</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.WorkImpl#getDimensions <em>Dimensions</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.WorkImpl#getCommodities <em>Commodities</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.WorkImpl#getAccounts <em>Accounts</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.WorkImpl#getSources <em>Sources</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.WorkImpl#getCurrency <em>Currency</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.WorkImpl#getEntryLifecycles <em>Entry Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.WorkImpl#getActors <em>Actors</em>}</li>
 * </ul>
 *
 * @generated
 */
public class WorkImpl extends org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl implements Work {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected WorkImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CorePackage.Literals.WORK;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractDimension> getDimensions() {
		return (EList<AbstractDimension>)eDynamicGet(CorePackage.WORK__DIMENSIONS, OccupancyPackage.Literals.DIMENSION_CATALOG__DIMENSIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCommodity> getCommodities() {
		return (EList<AbstractCommodity>)eDynamicGet(CorePackage.WORK__COMMODITIES, AccountingPackage.Literals.COMMODITY_CATALOG__COMMODITIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractAccount> getAccounts() {
		return (EList<AbstractAccount>)eDynamicGet(CorePackage.WORK__ACCOUNTS, AccountingPackage.Literals.ACCOUNT_CATALOG__ACCOUNTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractSource> getSources() {
		return (EList<AbstractSource>)eDynamicGet(CorePackage.WORK__SOURCES, AccountingPackage.Literals.SOURCE_CATALOG__SOURCES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity getCurrency() {
		return (Commodity)eDynamicGet(CorePackage.WORK__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity basicGetCurrency() {
		return (Commodity)eDynamicGet(CorePackage.WORK__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCurrency(Commodity newCurrency) {
		eDynamicSet(CorePackage.WORK__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, newCurrency);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getEntryLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(CorePackage.WORK__ENTRY_LIFECYCLES, AccountingPackage.Literals.LEDGER__ENTRY_LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractActor> getActors() {
		return (EList<AbstractActor>)eDynamicGet(CorePackage.WORK__ACTORS, AccountingPackage.Literals.LEDGER__ACTORS, true, true);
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
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case CorePackage.WORK__COMMODITIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getCommodities()).basicAdd(otherEnd, msgs);
			case CorePackage.WORK__ACCOUNTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getAccounts()).basicAdd(otherEnd, msgs);
			case CorePackage.WORK__SOURCES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getSources()).basicAdd(otherEnd, msgs);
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
			case CorePackage.WORK__DIMENSIONS:
				return ((InternalEList<?>)getDimensions()).basicRemove(otherEnd, msgs);
			case CorePackage.WORK__COMMODITIES:
				return ((InternalEList<?>)getCommodities()).basicRemove(otherEnd, msgs);
			case CorePackage.WORK__ACCOUNTS:
				return ((InternalEList<?>)getAccounts()).basicRemove(otherEnd, msgs);
			case CorePackage.WORK__SOURCES:
				return ((InternalEList<?>)getSources()).basicRemove(otherEnd, msgs);
			case CorePackage.WORK__ENTRY_LIFECYCLES:
				return ((InternalEList<?>)getEntryLifecycles()).basicRemove(otherEnd, msgs);
			case CorePackage.WORK__ACTORS:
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
			case CorePackage.WORK__DIMENSIONS:
				return getDimensions();
			case CorePackage.WORK__COMMODITIES:
				return getCommodities();
			case CorePackage.WORK__ACCOUNTS:
				return getAccounts();
			case CorePackage.WORK__SOURCES:
				return getSources();
			case CorePackage.WORK__CURRENCY:
				if (resolve) return getCurrency();
				return basicGetCurrency();
			case CorePackage.WORK__ENTRY_LIFECYCLES:
				return getEntryLifecycles();
			case CorePackage.WORK__ACTORS:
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
			case CorePackage.WORK__DIMENSIONS:
				getDimensions().clear();
				getDimensions().addAll((Collection<? extends AbstractDimension>)newValue);
				return;
			case CorePackage.WORK__COMMODITIES:
				getCommodities().clear();
				getCommodities().addAll((Collection<? extends AbstractCommodity>)newValue);
				return;
			case CorePackage.WORK__ACCOUNTS:
				getAccounts().clear();
				getAccounts().addAll((Collection<? extends AbstractAccount>)newValue);
				return;
			case CorePackage.WORK__SOURCES:
				getSources().clear();
				getSources().addAll((Collection<? extends AbstractSource>)newValue);
				return;
			case CorePackage.WORK__CURRENCY:
				setCurrency((Commodity)newValue);
				return;
			case CorePackage.WORK__ENTRY_LIFECYCLES:
				getEntryLifecycles().clear();
				getEntryLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case CorePackage.WORK__ACTORS:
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
			case CorePackage.WORK__DIMENSIONS:
				getDimensions().clear();
				return;
			case CorePackage.WORK__COMMODITIES:
				getCommodities().clear();
				return;
			case CorePackage.WORK__ACCOUNTS:
				getAccounts().clear();
				return;
			case CorePackage.WORK__SOURCES:
				getSources().clear();
				return;
			case CorePackage.WORK__CURRENCY:
				setCurrency((Commodity)null);
				return;
			case CorePackage.WORK__ENTRY_LIFECYCLES:
				getEntryLifecycles().clear();
				return;
			case CorePackage.WORK__ACTORS:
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
			case CorePackage.WORK__DIMENSIONS:
				return !getDimensions().isEmpty();
			case CorePackage.WORK__COMMODITIES:
				return !getCommodities().isEmpty();
			case CorePackage.WORK__ACCOUNTS:
				return !getAccounts().isEmpty();
			case CorePackage.WORK__SOURCES:
				return !getSources().isEmpty();
			case CorePackage.WORK__CURRENCY:
				return basicGetCurrency() != null;
			case CorePackage.WORK__ENTRY_LIFECYCLES:
				return !getEntryLifecycles().isEmpty();
			case CorePackage.WORK__ACTORS:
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
		if (baseClass == DimensionCatalog.class) {
			switch (derivedFeatureID) {
				case CorePackage.WORK__DIMENSIONS: return OccupancyPackage.DIMENSION_CATALOG__DIMENSIONS;
				default: return -1;
			}
		}
		if (baseClass == CommodityCatalog.class) {
			switch (derivedFeatureID) {
				case CorePackage.WORK__COMMODITIES: return AccountingPackage.COMMODITY_CATALOG__COMMODITIES;
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (derivedFeatureID) {
				case CorePackage.WORK__ACCOUNTS: return AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (derivedFeatureID) {
				case CorePackage.WORK__SOURCES: return AccountingPackage.SOURCE_CATALOG__SOURCES;
				default: return -1;
			}
		}
		if (baseClass == Ledger.class) {
			switch (derivedFeatureID) {
				case CorePackage.WORK__CURRENCY: return AccountingPackage.LEDGER__CURRENCY;
				case CorePackage.WORK__ENTRY_LIFECYCLES: return AccountingPackage.LEDGER__ENTRY_LIFECYCLES;
				case CorePackage.WORK__ACTORS: return AccountingPackage.LEDGER__ACTORS;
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
		if (baseClass == DimensionCatalog.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.DIMENSION_CATALOG__DIMENSIONS: return CorePackage.WORK__DIMENSIONS;
				default: return -1;
			}
		}
		if (baseClass == CommodityCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.COMMODITY_CATALOG__COMMODITIES: return CorePackage.WORK__COMMODITIES;
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS: return CorePackage.WORK__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.SOURCE_CATALOG__SOURCES: return CorePackage.WORK__SOURCES;
				default: return -1;
			}
		}
		if (baseClass == Ledger.class) {
			switch (baseFeatureID) {
				case AccountingPackage.LEDGER__CURRENCY: return CorePackage.WORK__CURRENCY;
				case AccountingPackage.LEDGER__ENTRY_LIFECYCLES: return CorePackage.WORK__ENTRY_LIFECYCLES;
				case AccountingPackage.LEDGER__ACTORS: return CorePackage.WORK__ACTORS;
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
		if (baseClass == DimensionCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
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
		if (baseClass == Ledger.class) {
			switch (baseOperationID) {
				case AccountingPackage.LEDGER___BALANCE__STRING_COMMODITY_LOCALDATE: return CorePackage.WORK___BALANCE__STRING_COMMODITY_LOCALDATE;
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
			case CorePackage.WORK___BALANCE__STRING_COMMODITY_LOCALDATE:
				return balance((String)arguments.get(0), (Commodity)arguments.get(1), (LocalDate)arguments.get(2));
		}
		return super.eInvoke(operationID, arguments);
	}

} //WorkImpl
