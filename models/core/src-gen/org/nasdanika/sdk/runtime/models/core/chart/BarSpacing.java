/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Bar Spacing</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * The spacing of bars, in a chart that has them.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.BarSpacing#getBarCategoryGap <em>Bar Category Gap</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.BarSpacing#getBarGap <em>Bar Gap</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getBarSpacing()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface BarSpacing extends EObject {
	/**
	 * Returns the value of the '<em><b>Bar Category Gap</b></em>' attribute.
	 * The default value is <code>"10%"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The gap between categories, in pixels or as a percentage of a category.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Bar Category Gap</em>' attribute.
	 * @see #setBarCategoryGap(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getBarSpacing_BarCategoryGap()
	 * @model default="10%" unique="false"
	 * @generated
	 */
	String getBarCategoryGap();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.BarSpacing#getBarCategoryGap <em>Bar Category Gap</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bar Category Gap</em>' attribute.
	 * @see #getBarCategoryGap()
	 * @generated
	 */
	void setBarCategoryGap(String value);

	/**
	 * Returns the value of the '<em><b>Bar Gap</b></em>' attribute.
	 * The default value is <code>"4"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The gap between the bars of one category, in pixels or as a percentage.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Bar Gap</em>' attribute.
	 * @see #setBarGap(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getBarSpacing_BarGap()
	 * @model default="4" unique="false"
	 * @generated
	 */
	String getBarGap();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.BarSpacing#getBarGap <em>Bar Gap</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bar Gap</em>' attribute.
	 * @see #getBarGap()
	 * @generated
	 */
	void setBarGap(String value);

} // BarSpacing
