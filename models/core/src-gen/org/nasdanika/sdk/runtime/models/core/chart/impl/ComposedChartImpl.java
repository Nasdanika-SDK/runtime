/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.chart.BarSpacing;
import org.nasdanika.sdk.runtime.models.core.chart.CartesianSeries;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.ComposedChart;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Composed Chart</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ComposedChartImpl#getBarCategoryGap <em>Bar Category Gap</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ComposedChartImpl#getBarGap <em>Bar Gap</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ComposedChartImpl extends CartesianChartImpl<CartesianSeries> implements ComposedChart {
	/**
	 * The default value of the '{@link #getBarCategoryGap() <em>Bar Category Gap</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBarCategoryGap()
	 * @generated
	 * @ordered
	 */
	protected static final String BAR_CATEGORY_GAP_EDEFAULT = "10%";

	/**
	 * The default value of the '{@link #getBarGap() <em>Bar Gap</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBarGap()
	 * @generated
	 * @ordered
	 */
	protected static final String BAR_GAP_EDEFAULT = "4";

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ComposedChartImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.COMPOSED_CHART;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getBarCategoryGap() {
		return (String)eDynamicGet(ChartPackage.COMPOSED_CHART__BAR_CATEGORY_GAP, ChartPackage.Literals.BAR_SPACING__BAR_CATEGORY_GAP, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBarCategoryGap(String newBarCategoryGap) {
		eDynamicSet(ChartPackage.COMPOSED_CHART__BAR_CATEGORY_GAP, ChartPackage.Literals.BAR_SPACING__BAR_CATEGORY_GAP, newBarCategoryGap);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getBarGap() {
		return (String)eDynamicGet(ChartPackage.COMPOSED_CHART__BAR_GAP, ChartPackage.Literals.BAR_SPACING__BAR_GAP, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBarGap(String newBarGap) {
		eDynamicSet(ChartPackage.COMPOSED_CHART__BAR_GAP, ChartPackage.Literals.BAR_SPACING__BAR_GAP, newBarGap);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.COMPOSED_CHART__BAR_CATEGORY_GAP:
				return getBarCategoryGap();
			case ChartPackage.COMPOSED_CHART__BAR_GAP:
				return getBarGap();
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
			case ChartPackage.COMPOSED_CHART__BAR_CATEGORY_GAP:
				setBarCategoryGap((String)newValue);
				return;
			case ChartPackage.COMPOSED_CHART__BAR_GAP:
				setBarGap((String)newValue);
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
			case ChartPackage.COMPOSED_CHART__BAR_CATEGORY_GAP:
				setBarCategoryGap(BAR_CATEGORY_GAP_EDEFAULT);
				return;
			case ChartPackage.COMPOSED_CHART__BAR_GAP:
				setBarGap(BAR_GAP_EDEFAULT);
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
			case ChartPackage.COMPOSED_CHART__BAR_CATEGORY_GAP:
				return BAR_CATEGORY_GAP_EDEFAULT == null ? getBarCategoryGap() != null : !BAR_CATEGORY_GAP_EDEFAULT.equals(getBarCategoryGap());
			case ChartPackage.COMPOSED_CHART__BAR_GAP:
				return BAR_GAP_EDEFAULT == null ? getBarGap() != null : !BAR_GAP_EDEFAULT.equals(getBarGap());
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == BarSpacing.class) {
			switch (derivedFeatureID) {
				case ChartPackage.COMPOSED_CHART__BAR_CATEGORY_GAP: return ChartPackage.BAR_SPACING__BAR_CATEGORY_GAP;
				case ChartPackage.COMPOSED_CHART__BAR_GAP: return ChartPackage.BAR_SPACING__BAR_GAP;
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == BarSpacing.class) {
			switch (baseFeatureID) {
				case ChartPackage.BAR_SPACING__BAR_CATEGORY_GAP: return ChartPackage.COMPOSED_CHART__BAR_CATEGORY_GAP;
				case ChartPackage.BAR_SPACING__BAR_GAP: return ChartPackage.COMPOSED_CHART__BAR_GAP;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //ComposedChartImpl
