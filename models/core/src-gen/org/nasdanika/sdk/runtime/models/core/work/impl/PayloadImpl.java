/**
 */
package org.nasdanika.sdk.runtime.models.core.work.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.flow.Port;

import org.nasdanika.sdk.runtime.models.core.related.impl.RelationshipImpl;

import org.nasdanika.sdk.runtime.models.core.work.Payload;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Payload</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.PayloadImpl#isOutput <em>Output</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.PayloadImpl#getPort <em>Port</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PayloadImpl extends RelationshipImpl implements Payload {
	/**
	 * The default value of the '{@link #isOutput() <em>Output</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isOutput()
	 * @generated
	 * @ordered
	 */
	protected static final boolean OUTPUT_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PayloadImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return WorkPackage.Literals.PAYLOAD;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isOutput() {
		return (Boolean)eDynamicGet(WorkPackage.PAYLOAD__OUTPUT, WorkPackage.Literals.PAYLOAD__OUTPUT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setOutput(boolean newOutput) {
		eDynamicSet(WorkPackage.PAYLOAD__OUTPUT, WorkPackage.Literals.PAYLOAD__OUTPUT, newOutput);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port getPort() {
		return (Port)eDynamicGet(WorkPackage.PAYLOAD__PORT, WorkPackage.Literals.PAYLOAD__PORT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Port basicGetPort() {
		return (Port)eDynamicGet(WorkPackage.PAYLOAD__PORT, WorkPackage.Literals.PAYLOAD__PORT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPort(Port newPort) {
		eDynamicSet(WorkPackage.PAYLOAD__PORT, WorkPackage.Literals.PAYLOAD__PORT, newPort);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case WorkPackage.PAYLOAD__OUTPUT:
				return isOutput();
			case WorkPackage.PAYLOAD__PORT:
				if (resolve) return getPort();
				return basicGetPort();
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
			case WorkPackage.PAYLOAD__OUTPUT:
				setOutput((Boolean)newValue);
				return;
			case WorkPackage.PAYLOAD__PORT:
				setPort((Port)newValue);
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
			case WorkPackage.PAYLOAD__OUTPUT:
				setOutput(OUTPUT_EDEFAULT);
				return;
			case WorkPackage.PAYLOAD__PORT:
				setPort((Port)null);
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
			case WorkPackage.PAYLOAD__OUTPUT:
				return isOutput() != OUTPUT_EDEFAULT;
			case WorkPackage.PAYLOAD__PORT:
				return basicGetPort() != null;
		}
		return super.eIsSet(featureID);
	}

} //PayloadImpl
