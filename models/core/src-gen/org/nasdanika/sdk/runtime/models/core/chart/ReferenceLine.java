/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Reference Line</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A line across the chart: a target, a threshold, a date.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getX <em>X</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getY <em>Y</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getYAxis <em>YAxis</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getLabel <em>Label</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getStroke <em>Stroke</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getStrokeDasharray <em>Stroke Dasharray</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getReferenceLine()
 * @model
 * @generated
 */
public interface ReferenceLine extends EObject {
	/**
	 * Returns the value of the '<em><b>X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * A vertical line at this value of the x axis.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>X</em>' attribute.
	 * @see #setX(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getReferenceLine_X()
	 * @model unique="false"
	 * @generated
	 */
	String getX();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getX <em>X</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>X</em>' attribute.
	 * @see #getX()
	 * @generated
	 */
	void setX(String value);

	/**
	 * Returns the value of the '<em><b>Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * A horizontal line at this value of a y axis.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Y</em>' attribute.
	 * @see #setY(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getReferenceLine_Y()
	 * @model unique="false"
	 * @generated
	 */
	String getY();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getY <em>Y</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Y</em>' attribute.
	 * @see #getY()
	 * @generated
	 */
	void setY(String value);

	/**
	 * Returns the value of the '<em><b>YAxis</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The y axis of the value. Empty: the first.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>YAxis</em>' reference.
	 * @see #setYAxis(YAxis)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getReferenceLine_YAxis()
	 * @model
	 * @generated
	 */
	YAxis getYAxis();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getYAxis <em>YAxis</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>YAxis</em>' reference.
	 * @see #getYAxis()
	 * @generated
	 */
	void setYAxis(YAxis value);

	/**
	 * Returns the value of the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Label</em>' attribute.
	 * @see #setLabel(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getReferenceLine_Label()
	 * @model unique="false"
	 * @generated
	 */
	String getLabel();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getLabel <em>Label</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Label</em>' attribute.
	 * @see #getLabel()
	 * @generated
	 */
	void setLabel(String value);

	/**
	 * Returns the value of the '<em><b>Stroke</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Stroke</em>' attribute.
	 * @see #setStroke(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getReferenceLine_Stroke()
	 * @model unique="false"
	 * @generated
	 */
	String getStroke();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getStroke <em>Stroke</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stroke</em>' attribute.
	 * @see #getStroke()
	 * @generated
	 */
	void setStroke(String value);

	/**
	 * Returns the value of the '<em><b>Stroke Dasharray</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Stroke Dasharray</em>' attribute.
	 * @see #setStrokeDasharray(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getReferenceLine_StrokeDasharray()
	 * @model unique="false"
	 * @generated
	 */
	String getStrokeDasharray();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getStrokeDasharray <em>Stroke Dasharray</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stroke Dasharray</em>' attribute.
	 * @see #getStrokeDasharray()
	 * @generated
	 */
	void setStrokeDasharray(String value);

} // ReferenceLine
