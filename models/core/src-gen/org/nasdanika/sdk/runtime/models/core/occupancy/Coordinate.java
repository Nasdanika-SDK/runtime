/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Coordinate</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A point on a dimension, as text the dimension interprets, or as a named position.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate#getDimension <em>Dimension</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate#getValue <em>Value</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate#getPosition <em>Position</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate#getIndeterminacy <em>Indeterminacy</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getCoordinate()
 * @model
 * @generated
 */
public interface Coordinate extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Dimension</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Dimension</em>' reference.
	 * @see #setDimension(AbstractDimension)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getCoordinate_Dimension()
	 * @model
	 * @generated
	 */
	AbstractDimension getDimension();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate#getDimension <em>Dimension</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Dimension</em>' reference.
	 * @see #getDimension()
	 * @generated
	 */
	void setDimension(AbstractDimension value);

	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see #setValue(String)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getCoordinate_Value()
	 * @model unique="false"
	 * @generated
	 */
	String getValue();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(String value);

	/**
	 * Returns the value of the '<em><b>Position</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Position</em>' reference.
	 * @see #setPosition(Position)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getCoordinate_Position()
	 * @model
	 * @generated
	 */
	Position getPosition();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate#getPosition <em>Position</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Position</em>' reference.
	 * @see #getPosition()
	 * @generated
	 */
	void setPosition(Position value);

	/**
	 * Returns the value of the '<em><b>Indeterminacy</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.occupancy.Indeterminacy}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Indeterminacy</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.Indeterminacy
	 * @see #setIndeterminacy(Indeterminacy)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getCoordinate_Indeterminacy()
	 * @model unique="false"
	 * @generated
	 */
	Indeterminacy getIndeterminacy();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate#getIndeterminacy <em>Indeterminacy</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Indeterminacy</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.Indeterminacy
	 * @see #getIndeterminacy()
	 * @generated
	 */
	void setIndeterminacy(Indeterminacy value);

} // Coordinate
