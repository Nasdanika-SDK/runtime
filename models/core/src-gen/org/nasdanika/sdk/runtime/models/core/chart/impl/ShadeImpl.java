/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.Shade;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Shade</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ShadeImpl#getLow <em>Low</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ShadeImpl#getHigh <em>High</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ShadeImpl extends EncodingImpl implements Shade {
	/**
	 * The default value of the '{@link #getLow() <em>Low</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLow()
	 * @generated
	 * @ordered
	 */
	protected static final String LOW_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getHigh() <em>High</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHigh()
	 * @generated
	 * @ordered
	 */
	protected static final String HIGH_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ShadeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.SHADE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getLow() {
		return (String)eDynamicGet(ChartPackage.SHADE__LOW, ChartPackage.Literals.SHADE__LOW, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLow(String newLow) {
		eDynamicSet(ChartPackage.SHADE__LOW, ChartPackage.Literals.SHADE__LOW, newLow);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getHigh() {
		return (String)eDynamicGet(ChartPackage.SHADE__HIGH, ChartPackage.Literals.SHADE__HIGH, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setHigh(String newHigh) {
		eDynamicSet(ChartPackage.SHADE__HIGH, ChartPackage.Literals.SHADE__HIGH, newHigh);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.SHADE__LOW:
				return getLow();
			case ChartPackage.SHADE__HIGH:
				return getHigh();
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
			case ChartPackage.SHADE__LOW:
				setLow((String)newValue);
				return;
			case ChartPackage.SHADE__HIGH:
				setHigh((String)newValue);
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
			case ChartPackage.SHADE__LOW:
				setLow(LOW_EDEFAULT);
				return;
			case ChartPackage.SHADE__HIGH:
				setHigh(HIGH_EDEFAULT);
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
			case ChartPackage.SHADE__LOW:
				return LOW_EDEFAULT == null ? getLow() != null : !LOW_EDEFAULT.equals(getLow());
			case ChartPackage.SHADE__HIGH:
				return HIGH_EDEFAULT == null ? getHigh() != null : !HIGH_EDEFAULT.equals(getHigh());
		}
		return super.eIsSet(featureID);
	}

} //ShadeImpl
