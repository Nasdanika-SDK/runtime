/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Legend</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.Legend#getPosition <em>Position</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getLegend()
 * @model
 * @generated
 */
public interface Legend extends EObject {
	/**
	 * Returns the value of the '<em><b>Position</b></em>' attribute.
	 * The default value is <code>"bottom"</code>.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.chart.Side}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Position</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Side
	 * @see #setPosition(Side)
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getLegend_Position()
	 * @model default="bottom" unique="false"
	 * @generated
	 */
	Side getPosition();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.chart.Legend#getPosition <em>Position</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Position</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Side
	 * @see #getPosition()
	 * @generated
	 */
	void setPosition(Side value);

} // Legend
