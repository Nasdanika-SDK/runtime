/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.chart.AxisType;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.XAxis;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>XAxis</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.XAxisImpl#getDataKey <em>Data Key</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.XAxisImpl#getType <em>Type</em>}</li>
 * </ul>
 *
 * @generated
 */
public class XAxisImpl extends AxisImpl implements XAxis {
	/**
	 * The default value of the '{@link #getDataKey() <em>Data Key</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDataKey()
	 * @generated
	 * @ordered
	 */
	protected static final String DATA_KEY_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected static final AxisType TYPE_EDEFAULT = AxisType.CATEGORY;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected XAxisImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.XAXIS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getDataKey() {
		return (String)eDynamicGet(ChartPackage.XAXIS__DATA_KEY, ChartPackage.Literals.XAXIS__DATA_KEY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDataKey(String newDataKey) {
		eDynamicSet(ChartPackage.XAXIS__DATA_KEY, ChartPackage.Literals.XAXIS__DATA_KEY, newDataKey);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AxisType getType() {
		return (AxisType)eDynamicGet(ChartPackage.XAXIS__TYPE, ChartPackage.Literals.XAXIS__TYPE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setType(AxisType newType) {
		eDynamicSet(ChartPackage.XAXIS__TYPE, ChartPackage.Literals.XAXIS__TYPE, newType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.XAXIS__DATA_KEY:
				return getDataKey();
			case ChartPackage.XAXIS__TYPE:
				return getType();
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
			case ChartPackage.XAXIS__DATA_KEY:
				setDataKey((String)newValue);
				return;
			case ChartPackage.XAXIS__TYPE:
				setType((AxisType)newValue);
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
			case ChartPackage.XAXIS__DATA_KEY:
				setDataKey(DATA_KEY_EDEFAULT);
				return;
			case ChartPackage.XAXIS__TYPE:
				setType(TYPE_EDEFAULT);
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
			case ChartPackage.XAXIS__DATA_KEY:
				return DATA_KEY_EDEFAULT == null ? getDataKey() != null : !DATA_KEY_EDEFAULT.equals(getDataKey());
			case ChartPackage.XAXIS__TYPE:
				return getType() != TYPE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //XAxisImpl
