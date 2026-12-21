/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>XAxis</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.XAxis#getDataKey <em>Data Key</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.XAxis#getType <em>Type</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getXAxis()
 * @model
 * @generated
 */
public interface XAxis extends Axis {
	/**
	 * Returns the value of the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The column of categories, or of the x values of a scatter. Empty: the first column.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Data Key</em>' attribute.
	 * @see #setDataKey(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getXAxis_DataKey()
	 * @model unique="false"
	 * @generated
	 */
	String getDataKey();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.XAxis#getDataKey <em>Data Key</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Data Key</em>' attribute.
	 * @see #getDataKey()
	 * @generated
	 */
	void setDataKey(String value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The default value is <code>"category"</code>.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.chart.AxisType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.AxisType
	 * @see #setType(AxisType)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getXAxis_Type()
	 * @model default="category" unique="false"
	 * @generated
	 */
	AxisType getType();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.XAxis#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.AxisType
	 * @see #getType()
	 * @generated
	 */
	void setType(AxisType value);

} // XAxis
