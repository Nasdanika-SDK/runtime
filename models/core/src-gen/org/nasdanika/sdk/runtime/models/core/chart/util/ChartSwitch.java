/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.nasdanika.sdk.runtime.models.core.base.Attributed;
import org.nasdanika.sdk.runtime.models.core.base.Documented;
import org.nasdanika.sdk.runtime.models.core.base.Marked;
import org.nasdanika.sdk.runtime.models.core.base.ModelElement;
import org.nasdanika.sdk.runtime.models.core.base.Referrable;
import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

import org.nasdanika.sdk.runtime.models.core.chart.*;

import org.nasdanika.sdk.runtime.models.core.document.Block;

import org.nasdanika.sdk.runtime.models.core.enterprise.RepresentationElement;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage
 * @generated
 */
public class ChartSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static ChartPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ChartSwitch() {
		if (modelPackage == null) {
			modelPackage = ChartPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case ChartPackage.CHART: {
				Chart<?> chart = (Chart<?>)theEObject;
				T result = caseChart(chart);
				if (result == null) result = caseBlock(chart);
				if (result == null) result = caseRepresentationElement(chart);
				if (result == null) result = caseAttributed(chart);
				if (result == null) result = caseModelElement(chart);
				if (result == null) result = caseStringIdentity(chart);
				if (result == null) result = caseDocumented(chart);
				if (result == null) result = caseMarked(chart);
				if (result == null) result = caseReferrable(chart);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.CARTESIAN_CHART: {
				CartesianChart<?> cartesianChart = (CartesianChart<?>)theEObject;
				T result = caseCartesianChart(cartesianChart);
				if (result == null) result = caseChart(cartesianChart);
				if (result == null) result = caseBlock(cartesianChart);
				if (result == null) result = caseRepresentationElement(cartesianChart);
				if (result == null) result = caseAttributed(cartesianChart);
				if (result == null) result = caseModelElement(cartesianChart);
				if (result == null) result = caseStringIdentity(cartesianChart);
				if (result == null) result = caseDocumented(cartesianChart);
				if (result == null) result = caseMarked(cartesianChart);
				if (result == null) result = caseReferrable(cartesianChart);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.BAR_SPACING: {
				BarSpacing barSpacing = (BarSpacing)theEObject;
				T result = caseBarSpacing(barSpacing);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.LINE_CHART: {
				LineChart lineChart = (LineChart)theEObject;
				T result = caseLineChart(lineChart);
				if (result == null) result = caseCartesianChart(lineChart);
				if (result == null) result = caseChart(lineChart);
				if (result == null) result = caseBlock(lineChart);
				if (result == null) result = caseRepresentationElement(lineChart);
				if (result == null) result = caseAttributed(lineChart);
				if (result == null) result = caseModelElement(lineChart);
				if (result == null) result = caseStringIdentity(lineChart);
				if (result == null) result = caseDocumented(lineChart);
				if (result == null) result = caseMarked(lineChart);
				if (result == null) result = caseReferrable(lineChart);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.AREA_CHART: {
				AreaChart areaChart = (AreaChart)theEObject;
				T result = caseAreaChart(areaChart);
				if (result == null) result = caseCartesianChart(areaChart);
				if (result == null) result = caseChart(areaChart);
				if (result == null) result = caseBlock(areaChart);
				if (result == null) result = caseRepresentationElement(areaChart);
				if (result == null) result = caseAttributed(areaChart);
				if (result == null) result = caseModelElement(areaChart);
				if (result == null) result = caseStringIdentity(areaChart);
				if (result == null) result = caseDocumented(areaChart);
				if (result == null) result = caseMarked(areaChart);
				if (result == null) result = caseReferrable(areaChart);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.BAR_CHART: {
				BarChart barChart = (BarChart)theEObject;
				T result = caseBarChart(barChart);
				if (result == null) result = caseCartesianChart(barChart);
				if (result == null) result = caseBarSpacing(barChart);
				if (result == null) result = caseChart(barChart);
				if (result == null) result = caseBlock(barChart);
				if (result == null) result = caseRepresentationElement(barChart);
				if (result == null) result = caseAttributed(barChart);
				if (result == null) result = caseModelElement(barChart);
				if (result == null) result = caseStringIdentity(barChart);
				if (result == null) result = caseDocumented(barChart);
				if (result == null) result = caseMarked(barChart);
				if (result == null) result = caseReferrable(barChart);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.SCATTER_CHART: {
				ScatterChart scatterChart = (ScatterChart)theEObject;
				T result = caseScatterChart(scatterChart);
				if (result == null) result = caseCartesianChart(scatterChart);
				if (result == null) result = caseChart(scatterChart);
				if (result == null) result = caseBlock(scatterChart);
				if (result == null) result = caseRepresentationElement(scatterChart);
				if (result == null) result = caseAttributed(scatterChart);
				if (result == null) result = caseModelElement(scatterChart);
				if (result == null) result = caseStringIdentity(scatterChart);
				if (result == null) result = caseDocumented(scatterChart);
				if (result == null) result = caseMarked(scatterChart);
				if (result == null) result = caseReferrable(scatterChart);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.COMPOSED_CHART: {
				ComposedChart composedChart = (ComposedChart)theEObject;
				T result = caseComposedChart(composedChart);
				if (result == null) result = caseCartesianChart(composedChart);
				if (result == null) result = caseBarSpacing(composedChart);
				if (result == null) result = caseChart(composedChart);
				if (result == null) result = caseBlock(composedChart);
				if (result == null) result = caseRepresentationElement(composedChart);
				if (result == null) result = caseAttributed(composedChart);
				if (result == null) result = caseModelElement(composedChart);
				if (result == null) result = caseStringIdentity(composedChart);
				if (result == null) result = caseDocumented(composedChart);
				if (result == null) result = caseMarked(composedChart);
				if (result == null) result = caseReferrable(composedChart);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.PIE_CHART: {
				PieChart pieChart = (PieChart)theEObject;
				T result = casePieChart(pieChart);
				if (result == null) result = caseChart(pieChart);
				if (result == null) result = caseBlock(pieChart);
				if (result == null) result = caseRepresentationElement(pieChart);
				if (result == null) result = caseAttributed(pieChart);
				if (result == null) result = caseModelElement(pieChart);
				if (result == null) result = caseStringIdentity(pieChart);
				if (result == null) result = caseDocumented(pieChart);
				if (result == null) result = caseMarked(pieChart);
				if (result == null) result = caseReferrable(pieChart);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.AXIS: {
				Axis axis = (Axis)theEObject;
				T result = caseAxis(axis);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.XAXIS: {
				XAxis xAxis = (XAxis)theEObject;
				T result = caseXAxis(xAxis);
				if (result == null) result = caseAxis(xAxis);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.YAXIS: {
				YAxis yAxis = (YAxis)theEObject;
				T result = caseYAxis(yAxis);
				if (result == null) result = caseAxis(yAxis);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.CARTESIAN_GRID: {
				CartesianGrid cartesianGrid = (CartesianGrid)theEObject;
				T result = caseCartesianGrid(cartesianGrid);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.LEGEND: {
				Legend legend = (Legend)theEObject;
				T result = caseLegend(legend);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.TOOLTIP: {
				Tooltip tooltip = (Tooltip)theEObject;
				T result = caseTooltip(tooltip);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.REFERENCE_LINE: {
				ReferenceLine referenceLine = (ReferenceLine)theEObject;
				T result = caseReferenceLine(referenceLine);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.CELL: {
				Cell cell = (Cell)theEObject;
				T result = caseCell(cell);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.SERIES: {
				Series series = (Series)theEObject;
				T result = caseSeries(series);
				if (result == null) result = caseRepresentationElement(series);
				if (result == null) result = caseModelElement(series);
				if (result == null) result = caseStringIdentity(series);
				if (result == null) result = caseDocumented(series);
				if (result == null) result = caseMarked(series);
				if (result == null) result = caseReferrable(series);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.CARTESIAN_SERIES: {
				CartesianSeries cartesianSeries = (CartesianSeries)theEObject;
				T result = caseCartesianSeries(cartesianSeries);
				if (result == null) result = caseSeries(cartesianSeries);
				if (result == null) result = caseRepresentationElement(cartesianSeries);
				if (result == null) result = caseModelElement(cartesianSeries);
				if (result == null) result = caseStringIdentity(cartesianSeries);
				if (result == null) result = caseDocumented(cartesianSeries);
				if (result == null) result = caseMarked(cartesianSeries);
				if (result == null) result = caseReferrable(cartesianSeries);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.LINE: {
				Line line = (Line)theEObject;
				T result = caseLine(line);
				if (result == null) result = caseCartesianSeries(line);
				if (result == null) result = caseSeries(line);
				if (result == null) result = caseRepresentationElement(line);
				if (result == null) result = caseModelElement(line);
				if (result == null) result = caseStringIdentity(line);
				if (result == null) result = caseDocumented(line);
				if (result == null) result = caseMarked(line);
				if (result == null) result = caseReferrable(line);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.AREA: {
				Area area = (Area)theEObject;
				T result = caseArea(area);
				if (result == null) result = caseCartesianSeries(area);
				if (result == null) result = caseSeries(area);
				if (result == null) result = caseRepresentationElement(area);
				if (result == null) result = caseModelElement(area);
				if (result == null) result = caseStringIdentity(area);
				if (result == null) result = caseDocumented(area);
				if (result == null) result = caseMarked(area);
				if (result == null) result = caseReferrable(area);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.BAR: {
				Bar bar = (Bar)theEObject;
				T result = caseBar(bar);
				if (result == null) result = caseCartesianSeries(bar);
				if (result == null) result = caseSeries(bar);
				if (result == null) result = caseRepresentationElement(bar);
				if (result == null) result = caseModelElement(bar);
				if (result == null) result = caseStringIdentity(bar);
				if (result == null) result = caseDocumented(bar);
				if (result == null) result = caseMarked(bar);
				if (result == null) result = caseReferrable(bar);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.SCATTER: {
				Scatter scatter = (Scatter)theEObject;
				T result = caseScatter(scatter);
				if (result == null) result = caseCartesianSeries(scatter);
				if (result == null) result = caseSeries(scatter);
				if (result == null) result = caseRepresentationElement(scatter);
				if (result == null) result = caseModelElement(scatter);
				if (result == null) result = caseStringIdentity(scatter);
				if (result == null) result = caseDocumented(scatter);
				if (result == null) result = caseMarked(scatter);
				if (result == null) result = caseReferrable(scatter);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.ENCODING: {
				Encoding encoding = (Encoding)theEObject;
				T result = caseEncoding(encoding);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.ZAXIS: {
				ZAxis zAxis = (ZAxis)theEObject;
				T result = caseZAxis(zAxis);
				if (result == null) result = caseEncoding(zAxis);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.SHADE: {
				Shade shade = (Shade)theEObject;
				T result = caseShade(shade);
				if (result == null) result = caseEncoding(shade);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.BORDER: {
				Border border = (Border)theEObject;
				T result = caseBorder(border);
				if (result == null) result = caseEncoding(border);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChartPackage.PIE: {
				Pie pie = (Pie)theEObject;
				T result = casePie(pie);
				if (result == null) result = caseSeries(pie);
				if (result == null) result = caseRepresentationElement(pie);
				if (result == null) result = caseModelElement(pie);
				if (result == null) result = caseStringIdentity(pie);
				if (result == null) result = caseDocumented(pie);
				if (result == null) result = caseMarked(pie);
				if (result == null) result = caseReferrable(pie);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Chart</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Chart</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public <S extends Series> T caseChart(Chart<S> object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Cartesian Chart</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Cartesian Chart</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public <S extends CartesianSeries> T caseCartesianChart(CartesianChart<S> object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bar Spacing</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bar Spacing</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBarSpacing(BarSpacing object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Line Chart</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Line Chart</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLineChart(LineChart object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Area Chart</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Area Chart</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAreaChart(AreaChart object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bar Chart</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bar Chart</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBarChart(BarChart object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Scatter Chart</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Scatter Chart</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseScatterChart(ScatterChart object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Composed Chart</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Composed Chart</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseComposedChart(ComposedChart object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Pie Chart</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Pie Chart</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePieChart(PieChart object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Axis</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Axis</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAxis(Axis object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>XAxis</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>XAxis</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseXAxis(XAxis object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>YAxis</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>YAxis</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseYAxis(YAxis object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Cartesian Grid</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Cartesian Grid</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCartesianGrid(CartesianGrid object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Legend</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Legend</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLegend(Legend object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Tooltip</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Tooltip</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTooltip(Tooltip object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Reference Line</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Reference Line</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseReferenceLine(ReferenceLine object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Cell</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Cell</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCell(Cell object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Series</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Series</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSeries(Series object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Cartesian Series</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Cartesian Series</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCartesianSeries(CartesianSeries object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Line</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Line</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLine(Line object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Area</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Area</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseArea(Area object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bar</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bar</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBar(Bar object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Scatter</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Scatter</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseScatter(Scatter object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Encoding</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Encoding</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEncoding(Encoding object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>ZAxis</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>ZAxis</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseZAxis(ZAxis object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Shade</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Shade</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseShade(Shade object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Border</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Border</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBorder(Border object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Pie</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Pie</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePie(Pie object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseReferrable(Referrable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStringIdentity(StringIdentity object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDocumented(Documented object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMarked(Marked object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseModelElement(ModelElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Representation Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Representation Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRepresentationElement(RepresentationElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Attributed</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Attributed</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAttributed(Attributed object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Block</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Block</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBlock(Block object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //ChartSwitch
