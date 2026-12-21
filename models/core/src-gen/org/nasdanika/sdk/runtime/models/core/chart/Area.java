/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Area</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getStroke <em>Stroke</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getFill <em>Fill</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getFillOpacity <em>Fill Opacity</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getCurve <em>Curve</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Area#isDot <em>Dot</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getStackId <em>Stack Id</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getArea()
 * @model
 * @generated
 */
public interface Area extends CartesianSeries {
	/**
	 * Returns the value of the '<em><b>Stroke</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Stroke</em>' attribute.
	 * @see #setStroke(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getArea_Stroke()
	 * @model unique="false"
	 * @generated
	 */
	String getStroke();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getStroke <em>Stroke</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stroke</em>' attribute.
	 * @see #getStroke()
	 * @generated
	 */
	void setStroke(String value);

	/**
	 * Returns the value of the '<em><b>Fill</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Fill</em>' attribute.
	 * @see #setFill(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getArea_Fill()
	 * @model unique="false"
	 * @generated
	 */
	String getFill();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getFill <em>Fill</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Fill</em>' attribute.
	 * @see #getFill()
	 * @generated
	 */
	void setFill(String value);

	/**
	 * Returns the value of the '<em><b>Fill Opacity</b></em>' attribute.
	 * The default value is <code>"0.6"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Fill Opacity</em>' attribute.
	 * @see #setFillOpacity(double)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getArea_FillOpacity()
	 * @model default="0.6" unique="false"
	 * @generated
	 */
	double getFillOpacity();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getFillOpacity <em>Fill Opacity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Fill Opacity</em>' attribute.
	 * @see #getFillOpacity()
	 * @generated
	 */
	void setFillOpacity(double value);

	/**
	 * Returns the value of the '<em><b>Curve</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.chart.Curve}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Curve</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Curve
	 * @see #setCurve(Curve)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getArea_Curve()
	 * @model unique="false"
	 * @generated
	 */
	Curve getCurve();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getCurve <em>Curve</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Curve</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Curve
	 * @see #getCurve()
	 * @generated
	 */
	void setCurve(Curve value);

	/**
	 * Returns the value of the '<em><b>Dot</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Dot</em>' attribute.
	 * @see #setDot(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getArea_Dot()
	 * @model unique="false"
	 * @generated
	 */
	boolean isDot();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#isDot <em>Dot</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Dot</em>' attribute.
	 * @see #isDot()
	 * @generated
	 */
	void setDot(boolean value);

	/**
	 * Returns the value of the '<em><b>Stack Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Areas with the same stack id are stacked.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Stack Id</em>' attribute.
	 * @see #setStackId(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getArea_StackId()
	 * @model unique="false"
	 * @generated
	 */
	String getStackId();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getStackId <em>Stack Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stack Id</em>' attribute.
	 * @see #getStackId()
	 * @generated
	 */
	void setStackId(String value);

} // Area
