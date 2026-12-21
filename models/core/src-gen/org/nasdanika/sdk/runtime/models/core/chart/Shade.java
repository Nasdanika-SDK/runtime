/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Shade</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * The fill of a point, a shade of one color: lighter for the least value, darker for the greatest.
 * The values map from the least to the greatest. Red, amber and green are not shades: they mean
 * status.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Shade#getLow <em>Low</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Shade#getHigh <em>High</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getShade()
 * @model
 * @generated
 */
public interface Shade extends Encoding {
	/**
	 * Returns the value of the '<em><b>Low</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The color of the least value. Empty, with high empty too: the shades of the writer.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Low</em>' attribute.
	 * @see #setLow(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getShade_Low()
	 * @model unique="false"
	 * @generated
	 */
	String getLow();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Shade#getLow <em>Low</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Low</em>' attribute.
	 * @see #getLow()
	 * @generated
	 */
	void setLow(String value);

	/**
	 * Returns the value of the '<em><b>High</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The color of the greatest value.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>High</em>' attribute.
	 * @see #setHigh(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getShade_High()
	 * @model unique="false"
	 * @generated
	 */
	String getHigh();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Shade#getHigh <em>High</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>High</em>' attribute.
	 * @see #getHigh()
	 * @generated
	 */
	void setHigh(String value);

} // Shade
