/**
 */
package org.nasdanika.sdk.runtime.models.core.flow.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.flow.Call;
import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;
import org.nasdanika.sdk.runtime.models.core.flow.Port;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Call</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.impl.CallImpl#getReplyPort <em>Reply Port</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CallImpl extends TransitionImpl implements Call {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CallImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FlowPackage.Literals.CALL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port getReplyPort() {
		return (Port)eDynamicGet(FlowPackage.CALL__REPLY_PORT, FlowPackage.Literals.CALL__REPLY_PORT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port basicGetReplyPort() {
		return (Port)eDynamicGet(FlowPackage.CALL__REPLY_PORT, FlowPackage.Literals.CALL__REPLY_PORT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setReplyPort(Port newReplyPort) {
		eDynamicSet(FlowPackage.CALL__REPLY_PORT, FlowPackage.Literals.CALL__REPLY_PORT, newReplyPort);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case FlowPackage.CALL__REPLY_PORT:
				if (resolve) return getReplyPort();
				return basicGetReplyPort();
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
			case FlowPackage.CALL__REPLY_PORT:
				setReplyPort((Port)newValue);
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
			case FlowPackage.CALL__REPLY_PORT:
				setReplyPort((Port)null);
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
			case FlowPackage.CALL__REPLY_PORT:
				return basicGetReplyPort() != null;
		}
		return super.eIsSet(featureID);
	}

} //CallImpl
