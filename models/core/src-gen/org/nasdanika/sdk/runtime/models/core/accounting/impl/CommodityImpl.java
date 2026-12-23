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

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Commodity</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityImpl#getCode <em>Code</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityImpl#getSymbol <em>Symbol</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityImpl#getFractionDigits <em>Fraction Digits</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityImpl#getConversions <em>Conversions</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CommodityImpl extends AbstractCommodityImpl implements Commodity {
	/**
	 * The default value of the '{@link #getCode() <em>Code</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCode()
	 * @generated
	 * @ordered
	 */
	protected static final String CODE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getSymbol() <em>Symbol</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSymbol()
	 * @generated
	 * @ordered
	 */
	protected static final String SYMBOL_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getFractionDigits() <em>Fraction Digits</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFractionDigits()
	 * @generated
	 * @ordered
	 */
	protected static final int FRACTION_DIGITS_EDEFAULT = 0;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CommodityImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AccountingPackage.Literals.COMMODITY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getCode() {
		return (String)eDynamicGet(AccountingPackage.COMMODITY__CODE, AccountingPackage.Literals.COMMODITY__CODE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCode(String newCode) {
		eDynamicSet(AccountingPackage.COMMODITY__CODE, AccountingPackage.Literals.COMMODITY__CODE, newCode);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getSymbol() {
		return (String)eDynamicGet(AccountingPackage.COMMODITY__SYMBOL, AccountingPackage.Literals.COMMODITY__SYMBOL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSymbol(String newSymbol) {
		eDynamicSet(AccountingPackage.COMMODITY__SYMBOL, AccountingPackage.Literals.COMMODITY__SYMBOL, newSymbol);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getFractionDigits() {
		return (Integer)eDynamicGet(AccountingPackage.COMMODITY__FRACTION_DIGITS, AccountingPackage.Literals.COMMODITY__FRACTION_DIGITS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setFractionDigits(int newFractionDigits) {
		eDynamicSet(AccountingPackage.COMMODITY__FRACTION_DIGITS, AccountingPackage.Literals.COMMODITY__FRACTION_DIGITS, newFractionDigits);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Conversion> getConversions() {
		return (EList<Conversion>)eDynamicGet(AccountingPackage.COMMODITY__CONVERSIONS, AccountingPackage.Literals.COMMODITY__CONVERSIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Conversion getConversion(final Commodity target, final LocalDate date) {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getConversion(this, target, date);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BigDecimal convert(final BigDecimal quantity, final Commodity target, final LocalDate date) {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.convert(this, quantity, target, date);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case AccountingPackage.COMMODITY__CONVERSIONS:
				return ((InternalEList<?>)getConversions()).basicRemove(otherEnd, msgs);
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
			case AccountingPackage.COMMODITY__CODE:
				return getCode();
			case AccountingPackage.COMMODITY__SYMBOL:
				return getSymbol();
			case AccountingPackage.COMMODITY__FRACTION_DIGITS:
				return getFractionDigits();
			case AccountingPackage.COMMODITY__CONVERSIONS:
				return getConversions();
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
			case AccountingPackage.COMMODITY__CODE:
				setCode((String)newValue);
				return;
			case AccountingPackage.COMMODITY__SYMBOL:
				setSymbol((String)newValue);
				return;
			case AccountingPackage.COMMODITY__FRACTION_DIGITS:
				setFractionDigits((Integer)newValue);
				return;
			case AccountingPackage.COMMODITY__CONVERSIONS:
				getConversions().clear();
				getConversions().addAll((Collection<? extends Conversion>)newValue);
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
			case AccountingPackage.COMMODITY__CODE:
				setCode(CODE_EDEFAULT);
				return;
			case AccountingPackage.COMMODITY__SYMBOL:
				setSymbol(SYMBOL_EDEFAULT);
				return;
			case AccountingPackage.COMMODITY__FRACTION_DIGITS:
				setFractionDigits(FRACTION_DIGITS_EDEFAULT);
				return;
			case AccountingPackage.COMMODITY__CONVERSIONS:
				getConversions().clear();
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
			case AccountingPackage.COMMODITY__CODE:
				return CODE_EDEFAULT == null ? getCode() != null : !CODE_EDEFAULT.equals(getCode());
			case AccountingPackage.COMMODITY__SYMBOL:
				return SYMBOL_EDEFAULT == null ? getSymbol() != null : !SYMBOL_EDEFAULT.equals(getSymbol());
			case AccountingPackage.COMMODITY__FRACTION_DIGITS:
				return getFractionDigits() != FRACTION_DIGITS_EDEFAULT;
			case AccountingPackage.COMMODITY__CONVERSIONS:
				return !getConversions().isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case AccountingPackage.COMMODITY___GET_CONVERSION__COMMODITY_LOCALDATE:
				return getConversion((Commodity)arguments.get(0), (LocalDate)arguments.get(1));
			case AccountingPackage.COMMODITY___CONVERT__BIGDECIMAL_COMMODITY_LOCALDATE:
				return convert((BigDecimal)arguments.get(0), (Commodity)arguments.get(1), (LocalDate)arguments.get(2));
		}
		return super.eInvoke(operationID, arguments);
	}

} //CommodityImpl
