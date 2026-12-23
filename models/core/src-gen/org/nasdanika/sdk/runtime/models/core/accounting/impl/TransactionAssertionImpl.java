/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting.impl;

import java.lang.reflect.InvocationTargetException;

import java.math.BigDecimal;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Assertion;
import org.nasdanika.sdk.runtime.models.core.accounting.TransactionAssertion;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Transaction Assertion</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionAssertionImpl#getBalance <em>Balance</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionAssertionImpl#getBalanceEvaluator <em>Balance Evaluator</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TransactionAssertionImpl extends TransactionImpl implements TransactionAssertion {
	/**
	 * The default value of the '{@link #getBalance() <em>Balance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBalance()
	 * @generated
	 * @ordered
	 */
	protected static final BigDecimal BALANCE_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TransactionAssertionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AccountingPackage.Literals.TRANSACTION_ASSERTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BigDecimal getBalance() {
		return (BigDecimal)eDynamicGet(AccountingPackage.TRANSACTION_ASSERTION__BALANCE, AccountingPackage.Literals.ASSERTION__BALANCE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBalance(BigDecimal newBalance) {
		eDynamicSet(AccountingPackage.TRANSACTION_ASSERTION__BALANCE, AccountingPackage.Literals.ASSERTION__BALANCE, newBalance);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Evaluator getBalanceEvaluator() {
		return (Evaluator)eDynamicGet(AccountingPackage.TRANSACTION_ASSERTION__BALANCE_EVALUATOR, AccountingPackage.Literals.ASSERTION__BALANCE_EVALUATOR, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetBalanceEvaluator(Evaluator newBalanceEvaluator, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newBalanceEvaluator, AccountingPackage.TRANSACTION_ASSERTION__BALANCE_EVALUATOR, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBalanceEvaluator(Evaluator newBalanceEvaluator) {
		eDynamicSet(AccountingPackage.TRANSACTION_ASSERTION__BALANCE_EVALUATOR, AccountingPackage.Literals.ASSERTION__BALANCE_EVALUATOR, newBalanceEvaluator);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BigDecimal getEffectiveBalance() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveBalance(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case AccountingPackage.TRANSACTION_ASSERTION__BALANCE_EVALUATOR:
				return basicSetBalanceEvaluator(null, msgs);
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
			case AccountingPackage.TRANSACTION_ASSERTION__BALANCE:
				return getBalance();
			case AccountingPackage.TRANSACTION_ASSERTION__BALANCE_EVALUATOR:
				return getBalanceEvaluator();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case AccountingPackage.TRANSACTION_ASSERTION__BALANCE:
				setBalance((BigDecimal)newValue);
				return;
			case AccountingPackage.TRANSACTION_ASSERTION__BALANCE_EVALUATOR:
				setBalanceEvaluator((Evaluator)newValue);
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
			case AccountingPackage.TRANSACTION_ASSERTION__BALANCE:
				setBalance(BALANCE_EDEFAULT);
				return;
			case AccountingPackage.TRANSACTION_ASSERTION__BALANCE_EVALUATOR:
				setBalanceEvaluator((Evaluator)null);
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
			case AccountingPackage.TRANSACTION_ASSERTION__BALANCE:
				return BALANCE_EDEFAULT == null ? getBalance() != null : !BALANCE_EDEFAULT.equals(getBalance());
			case AccountingPackage.TRANSACTION_ASSERTION__BALANCE_EVALUATOR:
				return getBalanceEvaluator() != null;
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
		if (baseClass == Assertion.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.TRANSACTION_ASSERTION__BALANCE: return AccountingPackage.ASSERTION__BALANCE;
				case AccountingPackage.TRANSACTION_ASSERTION__BALANCE_EVALUATOR: return AccountingPackage.ASSERTION__BALANCE_EVALUATOR;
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
		if (baseClass == Assertion.class) {
			switch (baseFeatureID) {
				case AccountingPackage.ASSERTION__BALANCE: return AccountingPackage.TRANSACTION_ASSERTION__BALANCE;
				case AccountingPackage.ASSERTION__BALANCE_EVALUATOR: return AccountingPackage.TRANSACTION_ASSERTION__BALANCE_EVALUATOR;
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
		if (baseClass == Assertion.class) {
			switch (baseOperationID) {
				case AccountingPackage.ASSERTION___GET_EFFECTIVE_BALANCE: return AccountingPackage.TRANSACTION_ASSERTION___GET_EFFECTIVE_BALANCE;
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
			case AccountingPackage.TRANSACTION_ASSERTION___GET_EFFECTIVE_BALANCE:
				return getEffectiveBalance();
		}
		return super.eInvoke(operationID, arguments);
	}

} //TransactionAssertionImpl
