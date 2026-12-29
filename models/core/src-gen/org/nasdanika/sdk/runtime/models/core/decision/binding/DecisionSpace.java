/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionCatalog;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Decision Space</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * The decisions of an effort, with the criteria that they share, and the candidates that are explored.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.DecisionSpace#getEmbodiments <em>Embodiments</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.DecisionSpace#getExplorations <em>Explorations</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getDecisionSpace()
 * @model
 * @generated
 */
public interface DecisionSpace extends NamedElement, VariableElement, CriterionCatalog, Kinded, Related, Situated, Staged, Undergoer, Workable {
	/**
	 * Returns the value of the '<em><b>Embodiments</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.binding.Embodiment}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Embodiments</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getDecisionSpace_Embodiments()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<Embodiment> getEmbodiments();

	/**
	 * Returns the value of the '<em><b>Explorations</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Explorations</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getDecisionSpace_Explorations()
	 * @model containment="true"
	 * @generated
	 */
	EList<Exploration> getExplorations();

} // DecisionSpace
