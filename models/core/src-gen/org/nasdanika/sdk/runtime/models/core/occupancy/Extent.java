/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Extent</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A range on one dimension. Without a start it is unbounded below, and without an end unbounded above.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Extent#getDimension <em>Dimension</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Extent#getStart <em>Start</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Extent#getEnd <em>End</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Extent#isStartExclusive <em>Start Exclusive</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Extent#isEndExclusive <em>End Exclusive</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getExtent()
 * @model
 * @generated
 */
public interface Extent extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Dimension</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Dimension</em>' reference.
	 * @see #setDimension(AbstractDimension)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getExtent_Dimension()
	 * @model
	 * @generated
	 */
	AbstractDimension getDimension();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Extent#getDimension <em>Dimension</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Dimension</em>' reference.
	 * @see #getDimension()
	 * @generated
	 */
	void setDimension(AbstractDimension value);

	/**
	 * Returns the value of the '<em><b>Start</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Start</em>' containment reference.
	 * @see #setStart(Coordinate)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getExtent_Start()
	 * @model containment="true"
	 * @generated
	 */
	Coordinate getStart();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Extent#getStart <em>Start</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Start</em>' containment reference.
	 * @see #getStart()
	 * @generated
	 */
	void setStart(Coordinate value);

	/**
	 * Returns the value of the '<em><b>End</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>End</em>' containment reference.
	 * @see #setEnd(Coordinate)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getExtent_End()
	 * @model containment="true"
	 * @generated
	 */
	Coordinate getEnd();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Extent#getEnd <em>End</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>End</em>' containment reference.
	 * @see #getEnd()
	 * @generated
	 */
	void setEnd(Coordinate value);

	/**
	 * Returns the value of the '<em><b>Start Exclusive</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Start Exclusive</em>' attribute.
	 * @see #setStartExclusive(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getExtent_StartExclusive()
	 * @model unique="false"
	 * @generated
	 */
	boolean isStartExclusive();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Extent#isStartExclusive <em>Start Exclusive</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Start Exclusive</em>' attribute.
	 * @see #isStartExclusive()
	 * @generated
	 */
	void setStartExclusive(boolean value);

	/**
	 * Returns the value of the '<em><b>End Exclusive</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>End Exclusive</em>' attribute.
	 * @see #setEndExclusive(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getExtent_EndExclusive()
	 * @model unique="false"
	 * @generated
	 */
	boolean isEndExclusive();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Extent#isEndExclusive <em>End Exclusive</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>End Exclusive</em>' attribute.
	 * @see #isEndExclusive()
	 * @generated
	 */
	void setEndExclusive(boolean value);

} // Extent
