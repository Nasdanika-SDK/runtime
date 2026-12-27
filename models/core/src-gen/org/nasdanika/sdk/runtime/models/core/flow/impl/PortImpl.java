/**
 */
package org.nasdanika.sdk.runtime.models.core.flow.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;
import org.nasdanika.sdk.runtime.models.core.flow.Port;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Port</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.impl.PortImpl#getType <em>Type</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.impl.PortImpl#getLowerBound <em>Lower Bound</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.impl.PortImpl#getUpperBound <em>Upper Bound</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.impl.PortImpl#getParts <em>Parts</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PortImpl extends NamedElementImpl implements Port {
	/**
	 * The default value of the '{@link #getLowerBound() <em>Lower Bound</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLowerBound()
	 * @generated
	 * @ordered
	 */
	protected static final int LOWER_BOUND_EDEFAULT = 1;

	/**
	 * The default value of the '{@link #getUpperBound() <em>Upper Bound</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUpperBound()
	 * @generated
	 * @ordered
	 */
	protected static final int UPPER_BOUND_EDEFAULT = 1;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PortImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FlowPackage.Literals.PORT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClassifier getType() {
		return (EClassifier)eDynamicGet(FlowPackage.PORT__TYPE, FlowPackage.Literals.PORT__TYPE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClassifier basicGetType() {
		return (EClassifier)eDynamicGet(FlowPackage.PORT__TYPE, FlowPackage.Literals.PORT__TYPE, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setType(EClassifier newType) {
		eDynamicSet(FlowPackage.PORT__TYPE, FlowPackage.Literals.PORT__TYPE, newType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getLowerBound() {
		return (Integer)eDynamicGet(FlowPackage.PORT__LOWER_BOUND, FlowPackage.Literals.PORT__LOWER_BOUND, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLowerBound(int newLowerBound) {
		eDynamicSet(FlowPackage.PORT__LOWER_BOUND, FlowPackage.Literals.PORT__LOWER_BOUND, newLowerBound);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getUpperBound() {
		return (Integer)eDynamicGet(FlowPackage.PORT__UPPER_BOUND, FlowPackage.Literals.PORT__UPPER_BOUND, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setUpperBound(int newUpperBound) {
		eDynamicSet(FlowPackage.PORT__UPPER_BOUND, FlowPackage.Literals.PORT__UPPER_BOUND, newUpperBound);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Port> getParts() {
		return (EList<Port>)eDynamicGet(FlowPackage.PORT__PARTS, FlowPackage.Literals.PORT__PARTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case FlowPackage.PORT__PARTS:
				return ((InternalEList<?>)getParts()).basicRemove(otherEnd, msgs);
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
			case FlowPackage.PORT__TYPE:
				if (resolve) return getType();
				return basicGetType();
			case FlowPackage.PORT__LOWER_BOUND:
				return getLowerBound();
			case FlowPackage.PORT__UPPER_BOUND:
				return getUpperBound();
			case FlowPackage.PORT__PARTS:
				return getParts();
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
			case FlowPackage.PORT__TYPE:
				setType((EClassifier)newValue);
				return;
			case FlowPackage.PORT__LOWER_BOUND:
				setLowerBound((Integer)newValue);
				return;
			case FlowPackage.PORT__UPPER_BOUND:
				setUpperBound((Integer)newValue);
				return;
			case FlowPackage.PORT__PARTS:
				getParts().clear();
				getParts().addAll((Collection<? extends Port>)newValue);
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
			case FlowPackage.PORT__TYPE:
				setType((EClassifier)null);
				return;
			case FlowPackage.PORT__LOWER_BOUND:
				setLowerBound(LOWER_BOUND_EDEFAULT);
				return;
			case FlowPackage.PORT__UPPER_BOUND:
				setUpperBound(UPPER_BOUND_EDEFAULT);
				return;
			case FlowPackage.PORT__PARTS:
				getParts().clear();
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
			case FlowPackage.PORT__TYPE:
				return basicGetType() != null;
			case FlowPackage.PORT__LOWER_BOUND:
				return getLowerBound() != LOWER_BOUND_EDEFAULT;
			case FlowPackage.PORT__UPPER_BOUND:
				return getUpperBound() != UPPER_BOUND_EDEFAULT;
			case FlowPackage.PORT__PARTS:
				return !getParts().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //PortImpl
