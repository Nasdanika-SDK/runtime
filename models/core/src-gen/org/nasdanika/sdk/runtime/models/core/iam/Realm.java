/**
 */
package org.nasdanika.sdk.runtime.models.core.iam;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Realm</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A protection / identity domain: the container of subjects and the action
 * taxonomy they are granted against. Nests like a catalog: an organization
 * realm containing team realms, a public realm containing subscription
 * tiers. A realm is itself access controlled: who may administer the
 * realm is instance data, not a special mechanism.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.Realm#getRealms <em>Realms</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.Realm#getSubjects <em>Subjects</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.Realm#getActions <em>Actions</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.iam.IamPackage#getRealm()
 * @model
 * @generated
 */
public interface Realm extends NamedElement, Situated, AccessControlled {
	/**
	 * Returns the value of the '<em><b>Realms</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.iam.Realm}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Realms</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.iam.IamPackage#getRealm_Realms()
	 * @model containment="true"
	 * @generated
	 */
	EList<Realm> getRealms();

	/**
	 * Returns the value of the '<em><b>Subjects</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.iam.Subject}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Subjects</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.iam.IamPackage#getRealm_Subjects()
	 * @model containment="true"
	 * @generated
	 */
	EList<Subject> getSubjects();

	/**
	 * Returns the value of the '<em><b>Actions</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.iam.Action}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Actions</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.iam.IamPackage#getRealm_Actions()
	 * @model containment="true"
	 * @generated
	 */
	EList<Action> getActions();

} // Realm
