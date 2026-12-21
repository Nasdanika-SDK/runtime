/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>ZAxis</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * The size of a point, by area: twice the value is twice the ink. The values map from zero, or from
 * the least value when it is negative, to the greatest, onto the range.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.ZAxis#getRange <em>Range</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getZAxis()
 * @model
 * @generated
 */
public interface ZAxis extends Encoding {
	/**
	 * Returns the value of the '<em><b>Range</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.Integer}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The least and the greatest area of a point, in square pixels. Empty: 64 and 1024. Recharts has
	 * 64 and 64, which leaves every point one size.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Range</em>' attribute list.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#getZAxis_Range()
	 * @model unique="false"
	 * @generated
	 */
	EList<Integer> getRange();

} // ZAxis
