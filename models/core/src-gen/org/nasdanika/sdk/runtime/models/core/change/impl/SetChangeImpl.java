/**
 */
package org.nasdanika.sdk.runtime.models.core.change.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;
import org.nasdanika.sdk.runtime.models.core.change.SetChange;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Set Change</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.impl.SetChangeImpl#getValue <em>Value</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.impl.SetChangeImpl#getLiteral <em>Literal</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SetChangeImpl extends FeatureChangeImpl implements SetChange {
	/**
	 * The default value of the '{@link #getLiteral() <em>Literal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLiteral()
	 * @generated
	 * @ordered
	 */
	protected static final String LITERAL_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SetChangeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChangePackage.Literals.SET_CHANGE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Evaluator getValue() {
		return (Evaluator)eDynamicGet(ChangePackage.SET_CHANGE__VALUE, ChangePackage.Literals.SET_CHANGE__VALUE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetValue(Evaluator newValue, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newValue, ChangePackage.SET_CHANGE__VALUE, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setValue(Evaluator newValue) {
		eDynamicSet(ChangePackage.SET_CHANGE__VALUE, ChangePackage.Literals.SET_CHANGE__VALUE, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getLiteral() {
		return (String)eDynamicGet(ChangePackage.SET_CHANGE__LITERAL, ChangePackage.Literals.SET_CHANGE__LITERAL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLiteral(String newLiteral) {
		eDynamicSet(ChangePackage.SET_CHANGE__LITERAL, ChangePackage.Literals.SET_CHANGE__LITERAL, newLiteral);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ChangePackage.SET_CHANGE__VALUE:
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
			case ChangePackage.SET_CHANGE__VALUE:
				return getValue();
			case ChangePackage.SET_CHANGE__LITERAL:
				return getLiteral();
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
			case ChangePackage.SET_CHANGE__VALUE:
				setValue((Evaluator)newValue);
				return;
			case ChangePackage.SET_CHANGE__LITERAL:
				setLiteral((String)newValue);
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
			case ChangePackage.SET_CHANGE__VALUE:
				setValue((Evaluator)null);
				return;
			case ChangePackage.SET_CHANGE__LITERAL:
				setLiteral(LITERAL_EDEFAULT);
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
			case ChangePackage.SET_CHANGE__VALUE:
				return getValue() != null;
			case ChangePackage.SET_CHANGE__LITERAL:
				return LITERAL_EDEFAULT == null ? getLiteral() != null : !LITERAL_EDEFAULT.equals(getLiteral());
		}
		return super.eIsSet(featureID);
	}

} //SetChangeImpl
