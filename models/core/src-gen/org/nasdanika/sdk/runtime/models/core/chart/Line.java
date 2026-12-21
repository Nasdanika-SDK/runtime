/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Line</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Line#getStroke <em>Stroke</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Line#getStrokeWidth <em>Stroke Width</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Line#getCurve <em>Curve</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Line#isDot <em>Dot</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getLine()
 * @model
 * @generated
 */
public interface Line extends CartesianSeries {
	/**
	 * Returns the value of the '<em><b>Stroke</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Stroke</em>' attribute.
	 * @see #setStroke(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getLine_Stroke()
	 * @model unique="false"
	 * @generated
	 */
	String getStroke();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Line#getStroke <em>Stroke</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stroke</em>' attribute.
	 * @see #getStroke()
	 * @generated
	 */
	void setStroke(String value);

	/**
	 * Returns the value of the '<em><b>Stroke Width</b></em>' attribute.
	 * The default value is <code>"2"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * 2, as in ECharts. Recharts has 1, which is thin on a page.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Stroke Width</em>' attribute.
	 * @see #setStrokeWidth(int)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getLine_StrokeWidth()
	 * @model default="2" unique="false"
	 * @generated
	 */
	int getStrokeWidth();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Line#getStrokeWidth <em>Stroke Width</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stroke Width</em>' attribute.
	 * @see #getStrokeWidth()
	 * @generated
	 */
	void setStrokeWidth(int value);

	/**
	 * Returns the value of the '<em><b>Curve</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.chart.Curve}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Curve</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Curve
	 * @see #setCurve(Curve)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getLine_Curve()
	 * @model unique="false"
	 * @generated
	 */
	Curve getCurve();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Line#getCurve <em>Curve</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Curve</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Curve
	 * @see #getCurve()
	 * @generated
	 */
	void setCurve(Curve value);

	/**
	 * Returns the value of the '<em><b>Dot</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * A dot at each value.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Dot</em>' attribute.
	 * @see #setDot(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getLine_Dot()
	 * @model default="true" unique="false"
	 * @generated
	 */
	boolean isDot();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Line#isDot <em>Dot</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Dot</em>' attribute.
	 * @see #isDot()
	 * @generated
	 */
	void setDot(boolean value);

} // Line
