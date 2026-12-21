/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Dimension Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.DimensionReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getDimensionReference()
 * @model
 * @generated
 */
public interface DimensionReference extends AbstractDimension {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Dimension)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getDimensionReference_Target()
	 * @model
	 * @generated
	 */
	Dimension getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.DimensionReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Dimension value);

} // DimensionReference
