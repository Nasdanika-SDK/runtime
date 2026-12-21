/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Cartesian Series</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianSeries#getYAxis <em>YAxis</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianSeries()
 * @model abstract="true"
 * @generated
 */
public interface CartesianSeries extends Series {
	/**
	 * Returns the value of the '<em><b>YAxis</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The y axis of the values. Empty: the first.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>YAxis</em>' reference.
	 * @see #setYAxis(YAxis)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianSeries_YAxis()
	 * @model
	 * @generated
	 */
	YAxis getYAxis();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianSeries#getYAxis <em>YAxis</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>YAxis</em>' reference.
	 * @see #getYAxis()
	 * @generated
	 */
	void setYAxis(YAxis value);

} // CartesianSeries
