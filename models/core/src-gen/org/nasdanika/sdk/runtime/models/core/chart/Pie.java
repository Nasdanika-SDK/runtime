/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Pie</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Slices, one per row: the size from dataKey and the name from nameKey.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getNameKey <em>Name Key</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getInnerRadius <em>Inner Radius</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getOuterRadius <em>Outer Radius</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getStartAngle <em>Start Angle</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getEndAngle <em>End Angle</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getPaddingAngle <em>Padding Angle</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#isLabel <em>Label</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getCells <em>Cells</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getPie()
 * @model
 * @generated
 */
public interface Pie extends Series {
	/**
	 * Returns the value of the '<em><b>Name Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The column of slice names. Empty: the first column.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Name Key</em>' attribute.
	 * @see #setNameKey(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getPie_NameKey()
	 * @model unique="false"
	 * @generated
	 */
	String getNameKey();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getNameKey <em>Name Key</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name Key</em>' attribute.
	 * @see #getNameKey()
	 * @generated
	 */
	void setNameKey(String value);

	/**
	 * Returns the value of the '<em><b>Inner Radius</b></em>' attribute.
	 * The default value is <code>"0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * In pixels or as a percentage of the chart. Greater than zero for a ring.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Inner Radius</em>' attribute.
	 * @see #setInnerRadius(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getPie_InnerRadius()
	 * @model default="0" unique="false"
	 * @generated
	 */
	String getInnerRadius();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getInnerRadius <em>Inner Radius</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Inner Radius</em>' attribute.
	 * @see #getInnerRadius()
	 * @generated
	 */
	void setInnerRadius(String value);

	/**
	 * Returns the value of the '<em><b>Outer Radius</b></em>' attribute.
	 * The default value is <code>"80%"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Outer Radius</em>' attribute.
	 * @see #setOuterRadius(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getPie_OuterRadius()
	 * @model default="80%" unique="false"
	 * @generated
	 */
	String getOuterRadius();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getOuterRadius <em>Outer Radius</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Outer Radius</em>' attribute.
	 * @see #getOuterRadius()
	 * @generated
	 */
	void setOuterRadius(String value);

	/**
	 * Returns the value of the '<em><b>Start Angle</b></em>' attribute.
	 * The default value is <code>"0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Start Angle</em>' attribute.
	 * @see #setStartAngle(int)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getPie_StartAngle()
	 * @model default="0" unique="false"
	 * @generated
	 */
	int getStartAngle();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getStartAngle <em>Start Angle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Start Angle</em>' attribute.
	 * @see #getStartAngle()
	 * @generated
	 */
	void setStartAngle(int value);

	/**
	 * Returns the value of the '<em><b>End Angle</b></em>' attribute.
	 * The default value is <code>"360"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>End Angle</em>' attribute.
	 * @see #setEndAngle(int)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getPie_EndAngle()
	 * @model default="360" unique="false"
	 * @generated
	 */
	int getEndAngle();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getEndAngle <em>End Angle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>End Angle</em>' attribute.
	 * @see #getEndAngle()
	 * @generated
	 */
	void setEndAngle(int value);

	/**
	 * Returns the value of the '<em><b>Padding Angle</b></em>' attribute.
	 * The default value is <code>"0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Degrees between slices.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Padding Angle</em>' attribute.
	 * @see #setPaddingAngle(int)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getPie_PaddingAngle()
	 * @model default="0" unique="false"
	 * @generated
	 */
	int getPaddingAngle();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getPaddingAngle <em>Padding Angle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Padding Angle</em>' attribute.
	 * @see #getPaddingAngle()
	 * @generated
	 */
	void setPaddingAngle(int value);

	/**
	 * Returns the value of the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Show the name and value beside each slice.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Label</em>' attribute.
	 * @see #setLabel(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getPie_Label()
	 * @model unique="false"
	 * @generated
	 */
	boolean isLabel();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#isLabel <em>Label</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Label</em>' attribute.
	 * @see #isLabel()
	 * @generated
	 */
	void setLabel(boolean value);

	/**
	 * Returns the value of the '<em><b>Cells</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.chart.Cell}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cells</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getPie_Cells()
	 * @model containment="true"
	 * @generated
	 */
	EList<Cell> getCells();

} // Pie
