/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>YAxis</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.YAxis#getType <em>Type</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.YAxis#getOrientation <em>Orientation</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.YAxis#getWidth <em>Width</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getYAxis()
 * @model
 * @generated
 */
public interface YAxis extends Axis {
	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The default value is <code>"number"</code>.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.chart.AxisType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.AxisType
	 * @see #setType(AxisType)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getYAxis_Type()
	 * @model default="number" unique="false"
	 * @generated
	 */
	AxisType getType();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.YAxis#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.AxisType
	 * @see #getType()
	 * @generated
	 */
	void setType(AxisType value);

	/**
	 * Returns the value of the '<em><b>Orientation</b></em>' attribute.
	 * The default value is <code>"left"</code>.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.chart.Side}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Orientation</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Side
	 * @see #setOrientation(Side)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getYAxis_Orientation()
	 * @model default="left" unique="false"
	 * @generated
	 */
	Side getOrientation();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.YAxis#getOrientation <em>Orientation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Orientation</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Side
	 * @see #getOrientation()
	 * @generated
	 */
	void setOrientation(Side value);

	/**
	 * Returns the value of the '<em><b>Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The width of the axis in pixels, with its ticks and its label. Zero: what its ticks need.
	 * Recharts has 60. Charts stacked to share their categories give their axes one width, so that
	 * the categories line up.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Width</em>' attribute.
	 * @see #setWidth(int)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getYAxis_Width()
	 * @model unique="false"
	 * @generated
	 */
	int getWidth();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.YAxis#getWidth <em>Width</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Width</em>' attribute.
	 * @see #getWidth()
	 * @generated
	 */
	void setWidth(int value);

} // YAxis
