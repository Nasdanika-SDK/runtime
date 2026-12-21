/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.document.AbstractFrame;
import org.nasdanika.sdk.runtime.models.core.document.Block;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Chart</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getTitle <em>Title</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getAlternativeText <em>Alternative Text</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getData <em>Data</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getSeries <em>Series</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getLegend <em>Legend</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getTooltip <em>Tooltip</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getColors <em>Colors</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getWidth <em>Width</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getHeight <em>Height</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getChart()
 * @model abstract="true"
 * @generated
 */
public interface Chart<S extends Series> extends Block {
	/**
	 * Returns the value of the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Title</em>' attribute.
	 * @see #setTitle(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getChart_Title()
	 * @model unique="false"
	 * @generated
	 */
	String getTitle();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getTitle <em>Title</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Title</em>' attribute.
	 * @see #getTitle()
	 * @generated
	 */
	void setTitle(String value);

	/**
	 * Returns the value of the '<em><b>Alternative Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What the chart shows, in words: for a screen reader, for an agent, and for a format that has no picture.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Alternative Text</em>' attribute.
	 * @see #setAlternativeText(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getChart_AlternativeText()
	 * @model unique="false"
	 * @generated
	 */
	String getAlternativeText();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getAlternativeText <em>Alternative Text</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Alternative Text</em>' attribute.
	 * @see #getAlternativeText()
	 * @generated
	 */
	void setAlternativeText(String value);

	/**
	 * Returns the value of the '<em><b>Data</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * A frame, or a reference to a frame that a table or another chart shows too.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Data</em>' containment reference.
	 * @see #setData(AbstractFrame)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getChart_Data()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	AbstractFrame getData();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getData <em>Data</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Data</em>' containment reference.
	 * @see #getData()
	 * @generated
	 */
	void setData(AbstractFrame value);

	/**
	 * Returns the value of the '<em><b>Series</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Series</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getChart_Series()
	 * @model containment="true"
	 * @generated
	 */
	EList<S> getSeries();

	/**
	 * Returns the value of the '<em><b>Legend</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Present: a legend is shown. As in Recharts, there is none without it.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Legend</em>' containment reference.
	 * @see #setLegend(Legend)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getChart_Legend()
	 * @model containment="true"
	 * @generated
	 */
	Legend getLegend();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getLegend <em>Legend</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Legend</em>' containment reference.
	 * @see #getLegend()
	 * @generated
	 */
	void setLegend(Legend value);

	/**
	 * Returns the value of the '<em><b>Tooltip</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Present: values are shown on hover where the surface can show them.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Tooltip</em>' containment reference.
	 * @see #setTooltip(Tooltip)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getChart_Tooltip()
	 * @model containment="true"
	 * @generated
	 */
	Tooltip getTooltip();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getTooltip <em>Tooltip</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Tooltip</em>' containment reference.
	 * @see #getTooltip()
	 * @generated
	 */
	void setTooltip(Tooltip value);

	/**
	 * Returns the value of the '<em><b>Colors</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Colors of the series in order, for a series that has none. Empty: the colors of the writer.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Colors</em>' attribute list.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getChart_Colors()
	 * @model unique="false"
	 * @generated
	 */
	EList<String> getColors();

	/**
	 * Returns the value of the '<em><b>Width</b></em>' attribute.
	 * The default value is <code>"640"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * A size in pixels, which a writer scales to its surface. 16 to 9 by default.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Width</em>' attribute.
	 * @see #setWidth(int)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getChart_Width()
	 * @model default="640" unique="false"
	 * @generated
	 */
	int getWidth();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getWidth <em>Width</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Width</em>' attribute.
	 * @see #getWidth()
	 * @generated
	 */
	void setWidth(int value);

	/**
	 * Returns the value of the '<em><b>Height</b></em>' attribute.
	 * The default value is <code>"360"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Height</em>' attribute.
	 * @see #setHeight(int)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getChart_Height()
	 * @model default="360" unique="false"
	 * @generated
	 */
	int getHeight();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getHeight <em>Height</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Height</em>' attribute.
	 * @see #getHeight()
	 * @generated
	 */
	void setHeight(int value);

} // Chart
