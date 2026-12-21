/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Tooltip</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Tooltip#getSeparator <em>Separator</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getTooltip()
 * @model
 * @generated
 */
public interface Tooltip extends EObject {
	/**
	 * Returns the value of the '<em><b>Separator</b></em>' attribute.
	 * The default value is <code>" : "</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Between the name of a series and its value.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Separator</em>' attribute.
	 * @see #setSeparator(String)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getTooltip_Separator()
	 * @model default=" : " unique="false"
	 * @generated
	 */
	String getSeparator();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Tooltip#getSeparator <em>Separator</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Separator</em>' attribute.
	 * @see #getSeparator()
	 * @generated
	 */
	void setSeparator(String value);

} // Tooltip
