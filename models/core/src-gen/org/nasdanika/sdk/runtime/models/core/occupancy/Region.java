/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Region</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A box: at most one extent per dimension.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Region#getExtents <em>Extents</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getRegion()
 * @model
 * @generated
 */
public interface Region extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Extents</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.occupancy.Extent}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Extents</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getRegion_Extents()
	 * @model containment="true"
	 * @generated
	 */
	EList<Extent> getExtents();

} // Region
