/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.chart.CartesianSeries;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.YAxis;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Cartesian Series</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianSeriesImpl#getYAxis <em>YAxis</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class CartesianSeriesImpl extends SeriesImpl implements CartesianSeries {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CartesianSeriesImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.CARTESIAN_SERIES;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public YAxis getYAxis() {
		return (YAxis)eDynamicGet(ChartPackage.CARTESIAN_SERIES__YAXIS, ChartPackage.Literals.CARTESIAN_SERIES__YAXIS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public YAxis basicGetYAxis() {
		return (YAxis)eDynamicGet(ChartPackage.CARTESIAN_SERIES__YAXIS, ChartPackage.Literals.CARTESIAN_SERIES__YAXIS, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setYAxis(YAxis newYAxis) {
		eDynamicSet(ChartPackage.CARTESIAN_SERIES__YAXIS, ChartPackage.Literals.CARTESIAN_SERIES__YAXIS, newYAxis);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.CARTESIAN_SERIES__YAXIS:
				if (resolve) return getYAxis();
				return basicGetYAxis();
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
			case ChartPackage.CARTESIAN_SERIES__YAXIS:
				setYAxis((YAxis)newValue);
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
			case ChartPackage.CARTESIAN_SERIES__YAXIS:
				setYAxis((YAxis)null);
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
			case ChartPackage.CARTESIAN_SERIES__YAXIS:
				return basicGetYAxis() != null;
		}
		return super.eIsSet(featureID);
	}

} //CartesianSeriesImpl
