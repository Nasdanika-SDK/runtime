/**
 */
package org.nasdanika.sdk.runtime.models.core.change.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

import org.nasdanika.sdk.runtime.models.core.change.AddChange;
import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Add Change</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.impl.AddChangeImpl#getValue <em>Value</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.impl.AddChangeImpl#getLiteral <em>Literal</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.impl.AddChangeImpl#getPosition <em>Position</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AddChangeImpl extends FeatureChangeImpl implements AddChange {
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
	 * The default value of the '{@link #getPosition() <em>Position</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosition()
	 * @generated
	 * @ordered
	 */
	protected static final int POSITION_EDEFAULT = -1;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AddChangeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChangePackage.Literals.ADD_CHANGE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Evaluator getValue() {
		return (Evaluator)eDynamicGet(ChangePackage.ADD_CHANGE__VALUE, ChangePackage.Literals.ADD_CHANGE__VALUE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetValue(Evaluator newValue, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newValue, ChangePackage.ADD_CHANGE__VALUE, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setValue(Evaluator newValue) {
		eDynamicSet(ChangePackage.ADD_CHANGE__VALUE, ChangePackage.Literals.ADD_CHANGE__VALUE, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getLiteral() {
		return (String)eDynamicGet(ChangePackage.ADD_CHANGE__LITERAL, ChangePackage.Literals.ADD_CHANGE__LITERAL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLiteral(String newLiteral) {
		eDynamicSet(ChangePackage.ADD_CHANGE__LITERAL, ChangePackage.Literals.ADD_CHANGE__LITERAL, newLiteral);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getPosition() {
		return (Integer)eDynamicGet(ChangePackage.ADD_CHANGE__POSITION, ChangePackage.Literals.ADD_CHANGE__POSITION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPosition(int newPosition) {
		eDynamicSet(ChangePackage.ADD_CHANGE__POSITION, ChangePackage.Literals.ADD_CHANGE__POSITION, newPosition);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ChangePackage.ADD_CHANGE__VALUE:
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
			case ChangePackage.ADD_CHANGE__VALUE:
				return getValue();
			case ChangePackage.ADD_CHANGE__LITERAL:
				return getLiteral();
			case ChangePackage.ADD_CHANGE__POSITION:
				return getPosition();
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
			case ChangePackage.ADD_CHANGE__VALUE:
				setValue((Evaluator)newValue);
				return;
			case ChangePackage.ADD_CHANGE__LITERAL:
				setLiteral((String)newValue);
				return;
			case ChangePackage.ADD_CHANGE__POSITION:
				setPosition((Integer)newValue);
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
			case ChangePackage.ADD_CHANGE__VALUE:
				setValue((Evaluator)null);
				return;
			case ChangePackage.ADD_CHANGE__LITERAL:
				setLiteral(LITERAL_EDEFAULT);
				return;
			case ChangePackage.ADD_CHANGE__POSITION:
				setPosition(POSITION_EDEFAULT);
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
			case ChangePackage.ADD_CHANGE__VALUE:
				return getValue() != null;
			case ChangePackage.ADD_CHANGE__LITERAL:
				return LITERAL_EDEFAULT == null ? getLiteral() != null : !LITERAL_EDEFAULT.equals(getLiteral());
			case ChangePackage.ADD_CHANGE__POSITION:
				return getPosition() != POSITION_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //AddChangeImpl
