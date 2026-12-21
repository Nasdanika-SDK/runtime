/**
 */
package org.nasdanika.sdk.runtime.models.core.change.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

import org.nasdanika.sdk.runtime.models.core.change.Change;
import org.nasdanika.sdk.runtime.models.core.change.ChangeMode;
import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Change</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.impl.ChangeImpl#getSelector <em>Selector</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.impl.ChangeImpl#getMode <em>Mode</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class ChangeImpl extends AbstractChangeImpl implements Change {
	/**
	 * The default value of the '{@link #getMode() <em>Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMode()
	 * @generated
	 * @ordered
	 */
	protected static final ChangeMode MODE_EDEFAULT = ChangeMode.DEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ChangeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChangePackage.Literals.CHANGE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Evaluator getSelector() {
		return (Evaluator)eDynamicGet(ChangePackage.CHANGE__SELECTOR, ChangePackage.Literals.CHANGE__SELECTOR, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetSelector(Evaluator newSelector, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newSelector, ChangePackage.CHANGE__SELECTOR, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSelector(Evaluator newSelector) {
		eDynamicSet(ChangePackage.CHANGE__SELECTOR, ChangePackage.Literals.CHANGE__SELECTOR, newSelector);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ChangeMode getMode() {
		return (ChangeMode)eDynamicGet(ChangePackage.CHANGE__MODE, ChangePackage.Literals.CHANGE__MODE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMode(ChangeMode newMode) {
		eDynamicSet(ChangePackage.CHANGE__MODE, ChangePackage.Literals.CHANGE__MODE, newMode);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ChangePackage.CHANGE__SELECTOR:
				return basicSetSelector(null, msgs);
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
			case ChangePackage.CHANGE__SELECTOR:
				return getSelector();
			case ChangePackage.CHANGE__MODE:
				return getMode();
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
			case ChangePackage.CHANGE__SELECTOR:
				setSelector((Evaluator)newValue);
				return;
			case ChangePackage.CHANGE__MODE:
				setMode((ChangeMode)newValue);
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
			case ChangePackage.CHANGE__SELECTOR:
				setSelector((Evaluator)null);
				return;
			case ChangePackage.CHANGE__MODE:
				setMode(MODE_EDEFAULT);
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
			case ChangePackage.CHANGE__SELECTOR:
				return getSelector() != null;
			case ChangePackage.CHANGE__MODE:
				return getMode() != MODE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //ChangeImpl
