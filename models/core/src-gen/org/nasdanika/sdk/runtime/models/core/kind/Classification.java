/**
 */
package org.nasdanika.sdk.runtime.models.core.kind;

import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Classification</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A classification that holds in a region, such as a period: an occupancy of its subject. Ending
 * it removes the layer that the changes of the kind added, since changes are overlays and not
 * mutations.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.kind.Classification#getKind <em>Kind</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getClassification()
 * @model
 * @generated
 */
public interface Classification extends Occupancy {
	/**
	 * Returns the value of the '<em><b>Kind</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kind</em>' containment reference.
	 * @see #setKind(AbstractKind)
	 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getClassification_Kind()
	 * @model containment="true"
	 * @generated
	 */
	AbstractKind getKind();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.kind.Classification#getKind <em>Kind</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kind</em>' containment reference.
	 * @see #getKind()
	 * @generated
	 */
	void setKind(AbstractKind value);

} // Classification
