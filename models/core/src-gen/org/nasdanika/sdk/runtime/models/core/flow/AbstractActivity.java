/**
 */
package org.nasdanika.sdk.runtime.models.core.flow;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Activity</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What a flow is made of: an activity, or a use of one that is somewhere else. What it leads to is
 * among its relationships. A relationship that is not a transition says something else, such as
 * which system it needs.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getAbstractActivity()
 * @model abstract="true"
 * @generated
 */
public interface AbstractActivity extends NamedElement, Satisfier {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The relationships that are transitions, calls included.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Transition> getTransitions();

} // AbstractActivity
