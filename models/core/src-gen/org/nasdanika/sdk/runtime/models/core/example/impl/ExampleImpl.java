/**
 */
package org.nasdanika.sdk.runtime.models.core.example.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.example.Example;
import org.nasdanika.sdk.runtime.models.core.example.ExamplePackage;
import org.nasdanika.sdk.runtime.models.core.example.Payload;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Example</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleImpl#getName <em>Name</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleImpl#getInput <em>Input</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleImpl#getOutput <em>Output</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleImpl#getRationale <em>Rationale</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleImpl#isNegative <em>Negative</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ExampleImpl extends AbstractExampleImpl implements Example {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getRationale() <em>Rationale</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRationale()
	 * @generated
	 * @ordered
	 */
	protected static final String RATIONALE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #isNegative() <em>Negative</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNegative()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NEGATIVE_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ExampleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ExamplePackage.Literals.EXAMPLE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getName() {
		return (String)eDynamicGet(ExamplePackage.EXAMPLE__NAME, ExamplePackage.Literals.EXAMPLE__NAME, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setName(String newName) {
		eDynamicSet(ExamplePackage.EXAMPLE__NAME, ExamplePackage.Literals.EXAMPLE__NAME, newName);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Payload getInput() {
		return (Payload)eDynamicGet(ExamplePackage.EXAMPLE__INPUT, ExamplePackage.Literals.EXAMPLE__INPUT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetInput(Payload newInput, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newInput, ExamplePackage.EXAMPLE__INPUT, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setInput(Payload newInput) {
		eDynamicSet(ExamplePackage.EXAMPLE__INPUT, ExamplePackage.Literals.EXAMPLE__INPUT, newInput);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Payload getOutput() {
		return (Payload)eDynamicGet(ExamplePackage.EXAMPLE__OUTPUT, ExamplePackage.Literals.EXAMPLE__OUTPUT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetOutput(Payload newOutput, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newOutput, ExamplePackage.EXAMPLE__OUTPUT, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setOutput(Payload newOutput) {
		eDynamicSet(ExamplePackage.EXAMPLE__OUTPUT, ExamplePackage.Literals.EXAMPLE__OUTPUT, newOutput);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getRationale() {
		return (String)eDynamicGet(ExamplePackage.EXAMPLE__RATIONALE, ExamplePackage.Literals.EXAMPLE__RATIONALE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setRationale(String newRationale) {
		eDynamicSet(ExamplePackage.EXAMPLE__RATIONALE, ExamplePackage.Literals.EXAMPLE__RATIONALE, newRationale);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isNegative() {
		return (Boolean)eDynamicGet(ExamplePackage.EXAMPLE__NEGATIVE, ExamplePackage.Literals.EXAMPLE__NEGATIVE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setNegative(boolean newNegative) {
		eDynamicSet(ExamplePackage.EXAMPLE__NEGATIVE, ExamplePackage.Literals.EXAMPLE__NEGATIVE, newNegative);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ExamplePackage.EXAMPLE__INPUT:
				return basicSetInput(null, msgs);
			case ExamplePackage.EXAMPLE__OUTPUT:
				return basicSetOutput(null, msgs);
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
			case ExamplePackage.EXAMPLE__NAME:
				return getName();
			case ExamplePackage.EXAMPLE__INPUT:
				return getInput();
			case ExamplePackage.EXAMPLE__OUTPUT:
				return getOutput();
			case ExamplePackage.EXAMPLE__RATIONALE:
				return getRationale();
			case ExamplePackage.EXAMPLE__NEGATIVE:
				return isNegative();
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
			case ExamplePackage.EXAMPLE__NAME:
				setName((String)newValue);
				return;
			case ExamplePackage.EXAMPLE__INPUT:
				setInput((Payload)newValue);
				return;
			case ExamplePackage.EXAMPLE__OUTPUT:
				setOutput((Payload)newValue);
				return;
			case ExamplePackage.EXAMPLE__RATIONALE:
				setRationale((String)newValue);
				return;
			case ExamplePackage.EXAMPLE__NEGATIVE:
				setNegative((Boolean)newValue);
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
			case ExamplePackage.EXAMPLE__NAME:
				setName(NAME_EDEFAULT);
				return;
			case ExamplePackage.EXAMPLE__INPUT:
				setInput((Payload)null);
				return;
			case ExamplePackage.EXAMPLE__OUTPUT:
				setOutput((Payload)null);
				return;
			case ExamplePackage.EXAMPLE__RATIONALE:
				setRationale(RATIONALE_EDEFAULT);
				return;
			case ExamplePackage.EXAMPLE__NEGATIVE:
				setNegative(NEGATIVE_EDEFAULT);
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
			case ExamplePackage.EXAMPLE__NAME:
				return NAME_EDEFAULT == null ? getName() != null : !NAME_EDEFAULT.equals(getName());
			case ExamplePackage.EXAMPLE__INPUT:
				return getInput() != null;
			case ExamplePackage.EXAMPLE__OUTPUT:
				return getOutput() != null;
			case ExamplePackage.EXAMPLE__RATIONALE:
				return RATIONALE_EDEFAULT == null ? getRationale() != null : !RATIONALE_EDEFAULT.equals(getRationale());
			case ExamplePackage.EXAMPLE__NEGATIVE:
				return isNegative() != NEGATIVE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //ExampleImpl
