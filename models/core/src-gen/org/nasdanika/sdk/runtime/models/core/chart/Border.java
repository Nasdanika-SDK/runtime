/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Border</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A border on a point for which the column is "true", "yes" or "1": a result from too few runs, a
 * configuration not yet approved.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Border#getStroke <em>Stroke</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Border#getStrokeWidth <em>Stroke Width</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Border#getStrokeDasharray <em>Stroke Dasharray</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getBorder()
 * @model
 * @generated
 */
public interface Border extends Encoding {
	/**
	 * Returns the value of the '<em><b>Stroke</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Empty: the color of ink.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Stroke</em>' attribute.
	 * @see #setStroke(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getBorder_Stroke()
	 * @model unique="false"
	 * @generated
	 */
	String getStroke();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Border#getStroke <em>Stroke</em>}' attribute.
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
	 * @return the value of the '<em>Stroke Width</em>' attribute.
	 * @see #setStrokeWidth(int)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getBorder_StrokeWidth()
	 * @model default="2" unique="false"
	 * @generated
	 */
	int getStrokeWidth();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Border#getStrokeWidth <em>Stroke Width</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stroke Width</em>' attribute.
	 * @see #getStrokeWidth()
	 * @generated
	 */
	void setStrokeWidth(int value);

	/**
	 * Returns the value of the '<em><b>Stroke Dasharray</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * A dash pattern, as SVG's stroke-dasharray. Solid when empty.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Stroke Dasharray</em>' attribute.
	 * @see #setStrokeDasharray(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getBorder_StrokeDasharray()
	 * @model unique="false"
	 * @generated
	 */
	String getStrokeDasharray();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Border#getStrokeDasharray <em>Stroke Dasharray</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stroke Dasharray</em>' attribute.
	 * @see #getStrokeDasharray()
	 * @generated
	 */
	void setStrokeDasharray(String value);

} // Border
