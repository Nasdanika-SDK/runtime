/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.Pie;
import org.nasdanika.sdk.runtime.models.core.chart.PieChart;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Pie Chart</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class PieChartImpl extends ChartImpl<Pie> implements PieChart {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PieChartImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.PIE_CHART;
	}

} //PieChartImpl
