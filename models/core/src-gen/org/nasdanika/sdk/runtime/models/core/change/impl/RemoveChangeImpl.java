/**
 */
package org.nasdanika.sdk.runtime.models.core.change.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;
import org.nasdanika.sdk.runtime.models.core.change.RemoveChange;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Remove Change</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.impl.RemoveChangeImpl#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RemoveChangeImpl extends FeatureChangeImpl implements RemoveChange {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RemoveChangeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChangePackage.Literals.REMOVE_CHANGE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Evaluator getValue() {
		return (Evaluator)eDynamicGet(ChangePackage.REMOVE_CHANGE__VALUE, ChangePackage.Literals.REMOVE_CHANGE__VALUE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetValue(Evaluator newValue, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newValue, ChangePackage.REMOVE_CHANGE__VALUE, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setValue(Evaluator newValue) {
		eDynamicSet(ChangePackage.REMOVE_CHANGE__VALUE, ChangePackage.Literals.REMOVE_CHANGE__VALUE, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ChangePackage.REMOVE_CHANGE__VALUE:
				return basicSetValue(null, msgs);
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
			case ChangePackage.REMOVE_CHANGE__VALUE:
				return getValue();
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
			case ChangePackage.REMOVE_CHANGE__VALUE:
				setValue((Evaluator)newValue);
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
			case ChangePackage.REMOVE_CHANGE__VALUE:
				setValue((Evaluator)null);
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
			case ChangePackage.REMOVE_CHANGE__VALUE:
				return getValue() != null;
		}
		return super.eIsSet(featureID);
	}

} //RemoveChangeImpl
