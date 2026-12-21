/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.nasdanika.sdk.runtime.models.core.enterprise.RepresentationElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Series</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Values from one column. A series is a representation element, so it can say which model elements
 * it shows, and a surface that can be clicked can open them.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Series#getName <em>Name</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Series#getDataKey <em>Data Key</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getSeries()
 * @model abstract="true"
 * @generated
 */
public interface Series extends RepresentationElement {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The legend entry. Empty: the label of the column.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getSeries_Name()
	 * @model unique="false"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Series#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The column of values.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Data Key</em>' attribute.
	 * @see #setDataKey(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getSeries_DataKey()
	 * @model unique="false"
	 * @generated
	 */
	String getDataKey();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Series#getDataKey <em>Data Key</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Data Key</em>' attribute.
	 * @see #getDataKey()
	 * @generated
	 */
	void setDataKey(String value);

} // Series
