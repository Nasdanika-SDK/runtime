/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Embodiment</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * One way through a design space: a binding for each of its variation points, or for some of them. The
 * members of a product line are embodiments of one design space, and so are the candidates that an
 * analysis compares.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Embodiment#getBindings <em>Bindings</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getEmbodiment()
 * @model
 * @generated
 */
public interface Embodiment extends NamedElement, Comparand, Kinded, Related, Situated, Staged, Workable {
	/**
	 * Returns the value of the '<em><b>Bindings</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bindings</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getEmbodiment_Bindings()
	 * @model containment="true"
	 * @generated
	 */
	EList<Binding> getBindings();

} // Embodiment
