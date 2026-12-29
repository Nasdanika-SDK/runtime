/**
 */
package org.nasdanika.sdk.runtime.models.diagram;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;

import org.nasdanika.sdk.runtime.models.core.base.Attributed;
import org.nasdanika.sdk.runtime.models.core.base.NamedElement;
import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Element</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Attributes, from the base model's Attributed mixin, are generic string key/value pairs: the carrier for
 * annotations, layout options and semantic mappings, and for what a source notation carries and
 * the model does not (same composability technique as the document model).
 * 
 * An element is also a ledger, so what it takes, such as tokens or dollars, can be booked to it, and
 * it is workable, so what there is to do on it can be kept with it. It is a satisfier, so it has
 * requirements, and says which ones it satisfies.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.DiagramElement#getSemanticElements <em>Semantic Elements</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.DiagramElement#getChildren <em>Children</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.diagram.DiagramPackage#getDiagramElement()
 * @model abstract="true"
 * @generated
 */
public interface DiagramElement extends NamedElement, StringIdentity, Attributed, Undergoer, Situated, AccessControlled, Staged, Kinded, Satisfier, Ledger, Workable {
	/**
	 * Returns the value of the '<em><b>Semantic Elements</b></em>' reference list.
	 * The list contents are of type {@link org.eclipse.emf.ecore.EObject}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Semantic model elements this notation element depicts - the "other" model.
	 * Named after the semantic model / representation model distinction rather than
	 * after OMG DI's single-valued "modelElement", because a diagram element is
	 * itself a model element.
	 * 
	 * Multi-valued because a notation element may depict a collection rather than a
	 * single object: a "Forest" box mapping to a collection of trees, a container
	 * standing for a group of people or resources, or a shape representing an
	 * iteration over something.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Semantic Elements</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.diagram.DiagramPackage#getDiagramElement_SemanticElements()
	 * @model
	 * @generated
	 */
	EList<EObject> getSemanticElements();

	/**
	 * Returns the value of the '<em><b>Children</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.diagram.DiagramElement}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Children</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.diagram.DiagramPackage#getDiagramElement_Children()
	 * @model containment="true"
	 * @generated
	 */
	EList<DiagramElement> getChildren();

} // DiagramElement
