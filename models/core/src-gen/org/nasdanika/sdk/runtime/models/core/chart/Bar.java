/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Bar</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Bar#getFill <em>Fill</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Bar#getStackId <em>Stack Id</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Bar#getCells <em>Cells</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getBar()
 * @model
 * @generated
 */
public interface Bar extends CartesianSeries {
	/**
	 * Returns the value of the '<em><b>Fill</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Fill</em>' attribute.
	 * @see #setFill(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getBar_Fill()
	 * @model unique="false"
	 * @generated
	 */
	String getFill();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Bar#getFill <em>Fill</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Fill</em>' attribute.
	 * @see #getFill()
	 * @generated
	 */
	void setFill(String value);

	/**
	 * Returns the value of the '<em><b>Stack Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Bars with the same stack id are stacked.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Stack Id</em>' attribute.
	 * @see #setStackId(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getBar_StackId()
	 * @model unique="false"
	 * @generated
	 */
	String getStackId();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Bar#getStackId <em>Stack Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stack Id</em>' attribute.
	 * @see #getStackId()
	 * @generated
	 */
	void setStackId(String value);

	/**
	 * Returns the value of the '<em><b>Cells</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.chart.Cell}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cells</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getBar_Cells()
	 * @model containment="true"
	 * @generated
	 */
	EList<Cell> getCells();

} // Bar
