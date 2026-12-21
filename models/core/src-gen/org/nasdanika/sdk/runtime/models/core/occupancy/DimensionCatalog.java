/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Dimension Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.DimensionCatalog#getDimensions <em>Dimensions</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getDimensionCatalog()
 * @model
 * @generated
 */
public interface DimensionCatalog extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Dimensions</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Dimensions</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getDimensionCatalog_Dimensions()
	 * @model containment="true"
	 * @generated
	 */
	EList<AbstractDimension> getDimensions();

} // DimensionCatalog
