/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.related.Related;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Occupancy</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * The recorded fact that a subject is in a region.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy#getSubject <em>Subject</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy#getPredecessors <em>Predecessors</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getOccupancy()
 * @model
 * @generated
 */
public interface Occupancy extends Region, Related {
	/**
	 * Returns the value of the '<em><b>Subject</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Situated#getOccupancies <em>Occupancies</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Subject</em>' container reference.
	 * @see #setSubject(Situated)
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getOccupancy_Subject()
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.Situated#getOccupancies
	 * @model opposite="occupancies" transient="false"
	 * @generated
	 */
	Situated getSubject();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy#getSubject <em>Subject</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Subject</em>' container reference.
	 * @see #getSubject()
	 * @generated
	 */
	void setSubject(Situated value);

	/**
	 * Returns the value of the '<em><b>Predecessors</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The occupancies this one supersedes. What nothing supersedes is current.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Predecessors</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getOccupancy_Predecessors()
	 * @model
	 * @generated
	 */
	EList<Occupancy> getPredecessors();

} // Occupancy
