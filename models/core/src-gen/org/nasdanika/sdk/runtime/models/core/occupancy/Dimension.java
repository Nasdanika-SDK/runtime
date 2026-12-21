/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Dimension</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * An ordered axis: calendar time, a version line, a sensitivity ladder.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Dimension#getUnit <em>Unit</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Dimension#getComparator <em>Comparator</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Dimension#getPositions <em>Positions</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Dimension#getComparison <em>Comparison</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getDimension()
 * @model
 * @generated
 */
public interface Dimension extends AbstractDimension {
	/**
	 * Returns the value of the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The unit, where the dimension is measured: UCUM notation. Empty for named positions.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Unit</em>' attribute.
	 * @see #setUnit(String)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getDimension_Unit()
	 * @model unique="false"
	 * @generated
	 */
	String getUnit();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Dimension#getUnit <em>Unit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Unit</em>' attribute.
	 * @see #getUnit()
	 * @generated
	 */
	void setUnit(String value);

	/**
	 * Returns the value of the '<em><b>Comparator</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * How text values are ordered: "iso8601", "maven-version", "natural". Resolved as a capability.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Comparator</em>' attribute.
	 * @see #setComparator(String)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getDimension_Comparator()
	 * @model unique="false"
	 * @generated
	 */
	String getComparator();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Dimension#getComparator <em>Comparator</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Comparator</em>' attribute.
	 * @see #getComparator()
	 * @generated
	 */
	void setComparator(String value);

	/**
	 * Returns the value of the '<em><b>Positions</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.occupancy.Position}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Named positions in order, for a dimension that is not measured: public, internal, restricted.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Positions</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getDimension_Positions()
	 * @model containment="true"
	 * @generated
	 */
	EList<Position> getPositions();

	/**
	 * Returns the value of the '<em><b>Comparison</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Orders two coordinates, where neither a comparator nor positions do.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Comparison</em>' containment reference.
	 * @see #setComparison(Evaluator)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getDimension_Comparison()
	 * @model containment="true"
	 * @generated
	 */
	Evaluator getComparison();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Dimension#getComparison <em>Comparison</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Comparison</em>' containment reference.
	 * @see #getComparison()
	 * @generated
	 */
	void setComparison(Evaluator value);

} // Dimension
