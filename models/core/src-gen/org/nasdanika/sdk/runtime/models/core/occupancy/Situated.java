/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Situated</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * An element that is somewhere, at some time.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.Situated#getOccupancies <em>Occupancies</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getSituated()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface Situated extends EObject {
	/**
	 * Returns the value of the '<em><b>Occupancies</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy#getSubject <em>Subject</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Occupancies</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#getSituated_Occupancies()
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy#getSubject
	 * @model opposite="subject" containment="true"
	 * @generated
	 */
	EList<Occupancy> getOccupancies();

} // Situated
