/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Scatter</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Points at x and y, with an x axis of numbers. More columns can set the size, the shade and the
 * border of each point, so one chart shows more than two goals: cost along x, value up y, a third
 * goal as size, a risk as shade.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getFill <em>Fill</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getShape <em>Shape</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getNameKey <em>Name Key</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#isLabel <em>Label</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getZAxis <em>ZAxis</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getShade <em>Shade</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getBorder <em>Border</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getScatter()
 * @model
 * @generated
 */
public interface Scatter extends CartesianSeries {
	/**
	 * Returns the value of the '<em><b>Fill</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The fill of the points, when there is no shade.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Fill</em>' attribute.
	 * @see #setFill(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getScatter_Fill()
	 * @model unique="false"
	 * @generated
	 */
	String getFill();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getFill <em>Fill</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Fill</em>' attribute.
	 * @see #getFill()
	 * @generated
	 */
	void setFill(String value);

	/**
	 * Returns the value of the '<em><b>Shape</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.chart.Shape}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Shape</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Shape
	 * @see #setShape(Shape)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getScatter_Shape()
	 * @model unique="false"
	 * @generated
	 */
	Shape getShape();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getShape <em>Shape</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Shape</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Shape
	 * @see #getShape()
	 * @generated
	 */
	void setShape(Shape value);

	/**
	 * Returns the value of the '<em><b>Name Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The column that names each point: its tooltip, and its label when label is set.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Name Key</em>' attribute.
	 * @see #setNameKey(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getScatter_NameKey()
	 * @model unique="false"
	 * @generated
	 */
	String getNameKey();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getNameKey <em>Name Key</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name Key</em>' attribute.
	 * @see #getNameKey()
	 * @generated
	 */
	void setNameKey(String value);

	/**
	 * Returns the value of the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Show the name beside each point. For a few points: names on many points hide them.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Label</em>' attribute.
	 * @see #setLabel(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getScatter_Label()
	 * @model unique="false"
	 * @generated
	 */
	boolean isLabel();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#isLabel <em>Label</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Label</em>' attribute.
	 * @see #isLabel()
	 * @generated
	 */
	void setLabel(boolean value);

	/**
	 * Returns the value of the '<em><b>ZAxis</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The size of each point from a column.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>ZAxis</em>' containment reference.
	 * @see #setZAxis(ZAxis)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getScatter_ZAxis()
	 * @model containment="true"
	 * @generated
	 */
	ZAxis getZAxis();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getZAxis <em>ZAxis</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>ZAxis</em>' containment reference.
	 * @see #getZAxis()
	 * @generated
	 */
	void setZAxis(ZAxis value);

	/**
	 * Returns the value of the '<em><b>Shade</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The fill of each point from a column.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Shade</em>' containment reference.
	 * @see #setShade(Shade)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getScatter_Shade()
	 * @model containment="true"
	 * @generated
	 */
	Shade getShade();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getShade <em>Shade</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Shade</em>' containment reference.
	 * @see #getShade()
	 * @generated
	 */
	void setShade(Shade value);

	/**
	 * Returns the value of the '<em><b>Border</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * A border on the points for which a column is true.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Border</em>' containment reference.
	 * @see #setBorder(Border)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getScatter_Border()
	 * @model containment="true"
	 * @generated
	 */
	Border getBorder();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getBorder <em>Border</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Border</em>' containment reference.
	 * @see #getBorder()
	 * @generated
	 */
	void setBorder(Border value);

} // Scatter
