/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Cartesian Chart</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A chart on x and y axes. The x axis has the categories, or the numbers or times of a scatter, and
 * the y axes have the values.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getXAxis <em>XAxis</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getYAxes <em>YAxes</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getGrid <em>Grid</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getReferenceLines <em>Reference Lines</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getLayout <em>Layout</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianChart()
 * @model abstract="true"
 * @generated
 */
public interface CartesianChart<S extends CartesianSeries> extends Chart<S> {
	/**
	 * Returns the value of the '<em><b>XAxis</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>XAxis</em>' containment reference.
	 * @see #setXAxis(XAxis)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianChart_XAxis()
	 * @model containment="true"
	 * @generated
	 */
	XAxis getXAxis();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getXAxis <em>XAxis</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>XAxis</em>' containment reference.
	 * @see #getXAxis()
	 * @generated
	 */
	void setXAxis(XAxis value);

	/**
	 * Returns the value of the '<em><b>YAxes</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.chart.YAxis}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * One axis, as a rule. A second one, on the right, is there because Recharts has it: values of
	 * different units read better as two small charts on one frame, since two scales on one chart
	 * suggest comparisons that the data does not support.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>YAxes</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianChart_YAxes()
	 * @model containment="true"
	 * @generated
	 */
	EList<YAxis> getYAxes();

	/**
	 * Returns the value of the '<em><b>Grid</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Grid</em>' containment reference.
	 * @see #setGrid(CartesianGrid)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianChart_Grid()
	 * @model containment="true"
	 * @generated
	 */
	CartesianGrid getGrid();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getGrid <em>Grid</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Grid</em>' containment reference.
	 * @see #getGrid()
	 * @generated
	 */
	void setGrid(CartesianGrid value);

	/**
	 * Returns the value of the '<em><b>Reference Lines</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Reference Lines</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianChart_ReferenceLines()
	 * @model containment="true"
	 * @generated
	 */
	EList<ReferenceLine> getReferenceLines();

	/**
	 * Returns the value of the '<em><b>Layout</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.chart.Layout}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Layout</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Layout
	 * @see #setLayout(Layout)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianChart_Layout()
	 * @model unique="false"
	 * @generated
	 */
	Layout getLayout();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getLayout <em>Layout</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Layout</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Layout
	 * @see #getLayout()
	 * @generated
	 */
	void setLayout(Layout value);

} // CartesianChart
