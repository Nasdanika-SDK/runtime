/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Cartesian Grid</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#isHorizontal <em>Horizontal</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#isVertical <em>Vertical</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#getStrokeDasharray <em>Stroke Dasharray</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianGrid()
 * @model
 * @generated
 */
public interface CartesianGrid extends EObject {
	/**
	 * Returns the value of the '<em><b>Horizontal</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Horizontal</em>' attribute.
	 * @see #setHorizontal(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianGrid_Horizontal()
	 * @model default="true" unique="false"
	 * @generated
	 */
	boolean isHorizontal();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#isHorizontal <em>Horizontal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Horizontal</em>' attribute.
	 * @see #isHorizontal()
	 * @generated
	 */
	void setHorizontal(boolean value);

	/**
	 * Returns the value of the '<em><b>Vertical</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Vertical</em>' attribute.
	 * @see #setVertical(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianGrid_Vertical()
	 * @model default="true" unique="false"
	 * @generated
	 */
	boolean isVertical();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#isVertical <em>Vertical</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Vertical</em>' attribute.
	 * @see #isVertical()
	 * @generated
	 */
	void setVertical(boolean value);

	/**
	 * Returns the value of the '<em><b>Stroke Dasharray</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * A dash pattern, as SVG's stroke-dasharray: "3 3". Solid when empty.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Stroke Dasharray</em>' attribute.
	 * @see #setStrokeDasharray(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getCartesianGrid_StrokeDasharray()
	 * @model unique="false"
	 * @generated
	 */
	String getStrokeDasharray();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#getStrokeDasharray <em>Stroke Dasharray</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stroke Dasharray</em>' attribute.
	 * @see #getStrokeDasharray()
	 * @generated
	 */
	void setStrokeDasharray(String value);

} // CartesianGrid
