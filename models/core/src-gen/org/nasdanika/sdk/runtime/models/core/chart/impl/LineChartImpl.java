/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.Line;
import org.nasdanika.sdk.runtime.models.core.chart.LineChart;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Line Chart</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class LineChartImpl extends CartesianChartImpl<Line> implements LineChart {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected LineChartImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.LINE_CHART;
	}

} //LineChartImpl
