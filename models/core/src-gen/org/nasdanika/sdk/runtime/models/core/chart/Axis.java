/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Axis</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getLabel <em>Label</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getUnit <em>Unit</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getMin <em>Min</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getMax <em>Max</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#isLogarithmic <em>Logarithmic</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#isHidden <em>Hidden</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getAxis()
 * @model abstract="true"
 * @generated
 */
public interface Axis extends EObject {
	/**
	 * Returns the value of the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The title of the axis.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Label</em>' attribute.
	 * @see #setLabel(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getAxis_Label()
	 * @model unique="false"
	 * @generated
	 */
	String getLabel();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getLabel <em>Label</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Label</em>' attribute.
	 * @see #getLabel()
	 * @generated
	 */
	void setLabel(String value);

	/**
	 * Returns the value of the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Appended to the values of the ticks: "%", "ms".
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Unit</em>' attribute.
	 * @see #setUnit(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getAxis_Unit()
	 * @model unique="false"
	 * @generated
	 */
	String getUnit();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getUnit <em>Unit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Unit</em>' attribute.
	 * @see #getUnit()
	 * @generated
	 */
	void setUnit(String value);

	/**
	 * Returns the value of the '<em><b>Min</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The least value shown: a number, "auto" or "dataMin". Empty: zero for numbers, as in Recharts, the least value otherwise.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Min</em>' attribute.
	 * @see #setMin(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getAxis_Min()
	 * @model unique="false"
	 * @generated
	 */
	String getMin();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getMin <em>Min</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Min</em>' attribute.
	 * @see #getMin()
	 * @generated
	 */
	void setMin(String value);

	/**
	 * Returns the value of the '<em><b>Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The greatest value shown: a number, "auto" or "dataMax". Empty: "auto".
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Max</em>' attribute.
	 * @see #setMax(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getAxis_Max()
	 * @model unique="false"
	 * @generated
	 */
	String getMax();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getMax <em>Max</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max</em>' attribute.
	 * @see #getMax()
	 * @generated
	 */
	void setMax(String value);

	/**
	 * Returns the value of the '<em><b>Logarithmic</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Logarithmic</em>' attribute.
	 * @see #setLogarithmic(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getAxis_Logarithmic()
	 * @model unique="false"
	 * @generated
	 */
	boolean isLogarithmic();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#isLogarithmic <em>Logarithmic</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Logarithmic</em>' attribute.
	 * @see #isLogarithmic()
	 * @generated
	 */
	void setLogarithmic(boolean value);

	/**
	 * Returns the value of the '<em><b>Hidden</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Hidden</em>' attribute.
	 * @see #setHidden(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getAxis_Hidden()
	 * @model unique="false"
	 * @generated
	 */
	boolean isHidden();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#isHidden <em>Hidden</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Hidden</em>' attribute.
	 * @see #isHidden()
	 * @generated
	 */
	void setHidden(boolean value);

} // Axis
