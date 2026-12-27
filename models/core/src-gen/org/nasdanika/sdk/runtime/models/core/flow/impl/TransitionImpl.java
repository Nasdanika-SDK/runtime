/**
 */
package org.nasdanika.sdk.runtime.models.core.flow.impl;

import java.lang.reflect.InvocationTargetException;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;
import org.nasdanika.sdk.runtime.models.core.flow.Port;
import org.nasdanika.sdk.runtime.models.core.flow.Transition;

import org.nasdanika.sdk.runtime.models.core.related.impl.RelationshipImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Transition</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.impl.TransitionImpl#getSourcePort <em>Source Port</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.impl.TransitionImpl#getTargetPort <em>Target Port</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.impl.TransitionImpl#getCondition <em>Condition</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TransitionImpl extends RelationshipImpl implements Transition {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TransitionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FlowPackage.Literals.TRANSITION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port getSourcePort() {
		return (Port)eDynamicGet(FlowPackage.TRANSITION__SOURCE_PORT, FlowPackage.Literals.TRANSITION__SOURCE_PORT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port basicGetSourcePort() {
		return (Port)eDynamicGet(FlowPackage.TRANSITION__SOURCE_PORT, FlowPackage.Literals.TRANSITION__SOURCE_PORT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSourcePort(Port newSourcePort) {
		eDynamicSet(FlowPackage.TRANSITION__SOURCE_PORT, FlowPackage.Literals.TRANSITION__SOURCE_PORT, newSourcePort);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port getTargetPort() {
		return (Port)eDynamicGet(FlowPackage.TRANSITION__TARGET_PORT, FlowPackage.Literals.TRANSITION__TARGET_PORT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port basicGetTargetPort() {
		return (Port)eDynamicGet(FlowPackage.TRANSITION__TARGET_PORT, FlowPackage.Literals.TRANSITION__TARGET_PORT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTargetPort(Port newTargetPort) {
		eDynamicSet(FlowPackage.TRANSITION__TARGET_PORT, FlowPackage.Literals.TRANSITION__TARGET_PORT, newTargetPort);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Evaluator getCondition() {
		return (Evaluator)eDynamicGet(FlowPackage.TRANSITION__CONDITION, FlowPackage.Literals.TRANSITION__CONDITION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCondition(Evaluator newCondition, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newCondition, FlowPackage.TRANSITION__CONDITION, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCondition(Evaluator newCondition) {
		eDynamicSet(FlowPackage.TRANSITION__CONDITION, FlowPackage.Literals.TRANSITION__CONDITION, newCondition);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isExpected() {
		return org.nasdanika.sdk.runtime.models.core.util.FlowSupport.isExpected(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case FlowPackage.TRANSITION__CONDITION:
				return basicSetCondition(null, msgs);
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
			case FlowPackage.TRANSITION__SOURCE_PORT:
				if (resolve) return getSourcePort();
				return basicGetSourcePort();
			case FlowPackage.TRANSITION__TARGET_PORT:
				if (resolve) return getTargetPort();
				return basicGetTargetPort();
			case FlowPackage.TRANSITION__CONDITION:
				return getCondition();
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
			case FlowPackage.TRANSITION__SOURCE_PORT:
				setSourcePort((Port)newValue);
				return;
			case FlowPackage.TRANSITION__TARGET_PORT:
				setTargetPort((Port)newValue);
				return;
			case FlowPackage.TRANSITION__CONDITION:
				setCondition((Evaluator)newValue);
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
			case FlowPackage.TRANSITION__SOURCE_PORT:
				setSourcePort((Port)null);
				return;
			case FlowPackage.TRANSITION__TARGET_PORT:
				setTargetPort((Port)null);
				return;
			case FlowPackage.TRANSITION__CONDITION:
				setCondition((Evaluator)null);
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
			case FlowPackage.TRANSITION__SOURCE_PORT:
				return basicGetSourcePort() != null;
			case FlowPackage.TRANSITION__TARGET_PORT:
				return basicGetTargetPort() != null;
			case FlowPackage.TRANSITION__CONDITION:
				return getCondition() != null;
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
			case FlowPackage.TRANSITION___IS_EXPECTED:
				return isExpected();
		}
		return super.eInvoke(operationID, arguments);
	}

} //TransitionImpl
