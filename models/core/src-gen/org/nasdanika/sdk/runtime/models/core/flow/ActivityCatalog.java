/**
 */
package org.nasdanika.sdk.runtime.models.core.flow;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Activity Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Activities published together, in a file that others refer to.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.ActivityCatalog#getActivities <em>Activities</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.ActivityCatalog#getActors <em>Actors</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getActivityCatalog()
 * @model
 * @generated
 */
public interface ActivityCatalog extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Activities</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Activities</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getActivityCatalog_Activities()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractActivity> getActivities();

	/**
	 * Returns the value of the '<em><b>Actors</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.role.AbstractActor}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * Who the roles of the activities name: positions, as a rule, and not people. "Java developer"
	 * is an actor here, or a domain of actors, and somebody is found for it when there is work.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Actors</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getActivityCatalog_Actors()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractActor> getActors();

} // ActivityCatalog
