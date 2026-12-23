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

import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.Conversion;
import org.nasdanika.sdk.runtime.models.core.accounting.Dated;

import org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl;

import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Conversion</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.ConversionImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.ConversionImpl#getDate <em>Date</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.ConversionImpl#getTarget <em>Target</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.ConversionImpl#getBuy <em>Buy</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.ConversionImpl#getSell <em>Sell</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.ConversionImpl#getPer <em>Per</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ConversionImpl extends ModelElementImpl implements Conversion {
	/**
	 * The default value of the '{@link #getDate() <em>Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDate()
	 * @generated
	 * @ordered
	 */
	protected static final LocalDate DATE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getBuy() <em>Buy</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBuy()
	 * @generated
	 * @ordered
	 */
	protected static final BigDecimal BUY_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getSell() <em>Sell</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSell()
	 * @generated
	 * @ordered
	 */
	protected static final BigDecimal SELL_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getPer() <em>Per</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPer()
	 * @generated
	 * @ordered
	 */
	protected static final BigDecimal PER_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ConversionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AccountingPackage.Literals.CONVERSION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(AccountingPackage.CONVERSION__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalDate getDate() {
		return (LocalDate)eDynamicGet(AccountingPackage.CONVERSION__DATE, AccountingPackage.Literals.DATED__DATE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDate(LocalDate newDate) {
		eDynamicSet(AccountingPackage.CONVERSION__DATE, AccountingPackage.Literals.DATED__DATE, newDate);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity getTarget() {
		return (Commodity)eDynamicGet(AccountingPackage.CONVERSION__TARGET, AccountingPackage.Literals.CONVERSION__TARGET, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity basicGetTarget() {
		return (Commodity)eDynamicGet(AccountingPackage.CONVERSION__TARGET, AccountingPackage.Literals.CONVERSION__TARGET, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTarget(Commodity newTarget) {
		eDynamicSet(AccountingPackage.CONVERSION__TARGET, AccountingPackage.Literals.CONVERSION__TARGET, newTarget);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BigDecimal getBuy() {
		return (BigDecimal)eDynamicGet(AccountingPackage.CONVERSION__BUY, AccountingPackage.Literals.CONVERSION__BUY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBuy(BigDecimal newBuy) {
		eDynamicSet(AccountingPackage.CONVERSION__BUY, AccountingPackage.Literals.CONVERSION__BUY, newBuy);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BigDecimal getSell() {
		return (BigDecimal)eDynamicGet(AccountingPackage.CONVERSION__SELL, AccountingPackage.Literals.CONVERSION__SELL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSell(BigDecimal newSell) {
		eDynamicSet(AccountingPackage.CONVERSION__SELL, AccountingPackage.Literals.CONVERSION__SELL, newSell);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BigDecimal getPer() {
		return (BigDecimal)eDynamicGet(AccountingPackage.CONVERSION__PER, AccountingPackage.Literals.CONVERSION__PER, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPer(BigDecimal newPer) {
		eDynamicSet(AccountingPackage.CONVERSION__PER, AccountingPackage.Literals.CONVERSION__PER, newPer);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalDate getEffectiveDate() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveDate(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Occupancy getEffectiveOccupancy() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveOccupancy(this);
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
			case AccountingPackage.CONVERSION__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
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
			case AccountingPackage.CONVERSION__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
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
			case AccountingPackage.CONVERSION__OCCUPANCIES:
				return getOccupancies();
			case AccountingPackage.CONVERSION__DATE:
				return getDate();
			case AccountingPackage.CONVERSION__TARGET:
				if (resolve) return getTarget();
				return basicGetTarget();
			case AccountingPackage.CONVERSION__BUY:
				return getBuy();
			case AccountingPackage.CONVERSION__SELL:
				return getSell();
			case AccountingPackage.CONVERSION__PER:
				return getPer();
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
			case AccountingPackage.CONVERSION__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case AccountingPackage.CONVERSION__DATE:
				setDate((LocalDate)newValue);
				return;
			case AccountingPackage.CONVERSION__TARGET:
				setTarget((Commodity)newValue);
				return;
			case AccountingPackage.CONVERSION__BUY:
				setBuy((BigDecimal)newValue);
				return;
			case AccountingPackage.CONVERSION__SELL:
				setSell((BigDecimal)newValue);
				return;
			case AccountingPackage.CONVERSION__PER:
				setPer((BigDecimal)newValue);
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
			case AccountingPackage.CONVERSION__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case AccountingPackage.CONVERSION__DATE:
				setDate(DATE_EDEFAULT);
				return;
			case AccountingPackage.CONVERSION__TARGET:
				setTarget((Commodity)null);
				return;
			case AccountingPackage.CONVERSION__BUY:
				setBuy(BUY_EDEFAULT);
				return;
			case AccountingPackage.CONVERSION__SELL:
				setSell(SELL_EDEFAULT);
				return;
			case AccountingPackage.CONVERSION__PER:
				setPer(PER_EDEFAULT);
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
			case AccountingPackage.CONVERSION__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case AccountingPackage.CONVERSION__DATE:
				return DATE_EDEFAULT == null ? getDate() != null : !DATE_EDEFAULT.equals(getDate());
			case AccountingPackage.CONVERSION__TARGET:
				return basicGetTarget() != null;
			case AccountingPackage.CONVERSION__BUY:
				return BUY_EDEFAULT == null ? getBuy() != null : !BUY_EDEFAULT.equals(getBuy());
			case AccountingPackage.CONVERSION__SELL:
				return SELL_EDEFAULT == null ? getSell() != null : !SELL_EDEFAULT.equals(getSell());
			case AccountingPackage.CONVERSION__PER:
				return PER_EDEFAULT == null ? getPer() != null : !PER_EDEFAULT.equals(getPer());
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
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.CONVERSION__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Dated.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.CONVERSION__DATE: return AccountingPackage.DATED__DATE;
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
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return AccountingPackage.CONVERSION__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Dated.class) {
			switch (baseFeatureID) {
				case AccountingPackage.DATED__DATE: return AccountingPackage.CONVERSION__DATE;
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
		if (baseClass == Situated.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Dated.class) {
			switch (baseOperationID) {
				case AccountingPackage.DATED___GET_EFFECTIVE_DATE: return AccountingPackage.CONVERSION___GET_EFFECTIVE_DATE;
				case AccountingPackage.DATED___GET_EFFECTIVE_OCCUPANCY: return AccountingPackage.CONVERSION___GET_EFFECTIVE_OCCUPANCY;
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
			case AccountingPackage.CONVERSION___GET_EFFECTIVE_DATE:
				return getEffectiveDate();
			case AccountingPackage.CONVERSION___GET_EFFECTIVE_OCCUPANCY:
				return getEffectiveOccupancy();
		}
		return super.eInvoke(operationID, arguments);
	}

} //ConversionImpl
