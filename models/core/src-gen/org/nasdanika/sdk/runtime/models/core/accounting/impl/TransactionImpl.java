/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting.impl;

import java.lang.reflect.InvocationTargetException;

import java.math.BigDecimal;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Transaction</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionImpl#getAmount <em>Amount</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionImpl#getAmountEvaluator <em>Amount Evaluator</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionImpl#getCorrespondents <em>Correspondents</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TransactionImpl extends EntryImpl implements Transaction {
	/**
	 * The default value of the '{@link #getAmount() <em>Amount</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAmount()
	 * @generated
	 * @ordered
	 */
	protected static final BigDecimal AMOUNT_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TransactionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AccountingPackage.Literals.TRANSACTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BigDecimal getAmount() {
		return (BigDecimal)eDynamicGet(AccountingPackage.TRANSACTION__AMOUNT, AccountingPackage.Literals.TRANSACTION__AMOUNT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setAmount(BigDecimal newAmount) {
		eDynamicSet(AccountingPackage.TRANSACTION__AMOUNT, AccountingPackage.Literals.TRANSACTION__AMOUNT, newAmount);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Evaluator getAmountEvaluator() {
		return (Evaluator)eDynamicGet(AccountingPackage.TRANSACTION__AMOUNT_EVALUATOR, AccountingPackage.Literals.TRANSACTION__AMOUNT_EVALUATOR, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetAmountEvaluator(Evaluator newAmountEvaluator, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newAmountEvaluator, AccountingPackage.TRANSACTION__AMOUNT_EVALUATOR, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setAmountEvaluator(Evaluator newAmountEvaluator) {
		eDynamicSet(AccountingPackage.TRANSACTION__AMOUNT_EVALUATOR, AccountingPackage.Literals.TRANSACTION__AMOUNT_EVALUATOR, newAmountEvaluator);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Transaction> getCorrespondents() {
		return (EList<Transaction>)eDynamicGet(AccountingPackage.TRANSACTION__CORRESPONDENTS, AccountingPackage.Literals.TRANSACTION__CORRESPONDENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BigDecimal getEffectiveAmount() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveAmount(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Transaction> getLegs() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getLegs(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case AccountingPackage.TRANSACTION__AMOUNT_EVALUATOR:
				return basicSetAmountEvaluator(null, msgs);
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
			case AccountingPackage.TRANSACTION__AMOUNT:
				return getAmount();
			case AccountingPackage.TRANSACTION__AMOUNT_EVALUATOR:
				return getAmountEvaluator();
			case AccountingPackage.TRANSACTION__CORRESPONDENTS:
				return getCorrespondents();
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
			case AccountingPackage.TRANSACTION__AMOUNT:
				setAmount((BigDecimal)newValue);
				return;
			case AccountingPackage.TRANSACTION__AMOUNT_EVALUATOR:
				setAmountEvaluator((Evaluator)newValue);
				return;
			case AccountingPackage.TRANSACTION__CORRESPONDENTS:
				getCorrespondents().clear();
				getCorrespondents().addAll((Collection<? extends Transaction>)newValue);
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
			case AccountingPackage.TRANSACTION__AMOUNT:
				setAmount(AMOUNT_EDEFAULT);
				return;
			case AccountingPackage.TRANSACTION__AMOUNT_EVALUATOR:
				setAmountEvaluator((Evaluator)null);
				return;
			case AccountingPackage.TRANSACTION__CORRESPONDENTS:
				getCorrespondents().clear();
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
			case AccountingPackage.TRANSACTION__AMOUNT:
				return AMOUNT_EDEFAULT == null ? getAmount() != null : !AMOUNT_EDEFAULT.equals(getAmount());
			case AccountingPackage.TRANSACTION__AMOUNT_EVALUATOR:
				return getAmountEvaluator() != null;
			case AccountingPackage.TRANSACTION__CORRESPONDENTS:
				return !getCorrespondents().isEmpty();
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
			case AccountingPackage.TRANSACTION___GET_EFFECTIVE_AMOUNT:
				return getEffectiveAmount();
			case AccountingPackage.TRANSACTION___GET_LEGS:
				return getLegs();
		}
		return super.eInvoke(operationID, arguments);
	}

} //TransactionImpl
