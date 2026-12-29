/**
 */
package org.nasdanika.sdk.runtime.models.core;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;

import org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Model Element</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * An element of a model that needs no class of its own: a system, a container, a component, a
 * person, a cluster, a business unit. Its kinds say which, from a catalog such as C4 or that of a
 * cloud, and an element can have kinds from several.
 * 
 * It has all the aspects: who owns it, where and when there is one, what stage it is in, what it is
 * related to, what it has to satisfy and does, what was decided about it, what there is to do on it,
 * and what it takes.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.ModelElement#getElements <em>Elements</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getModelElement()
 * @model
 * @generated
 */
public interface ModelElement extends org.nasdanika.sdk.runtime.models.core.base.ModelElement, AbstractModelElement, Ledger, Satisfier, VariableElement, Kinded, Situated, Staged {
	/**
	 * Returns the value of the '<em><b>Elements</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.AbstractModelElement}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.AbstractModelElement#getParent <em>Parent</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Elements</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#getModelElement_Elements()
	 * @see org.nasdanika.sdk.runtime.models.core.AbstractModelElement#getParent
	 * @model opposite="parent" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractModelElement> getElements();

} // ModelElement
