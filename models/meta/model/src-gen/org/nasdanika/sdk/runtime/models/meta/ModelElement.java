/**
 */
package org.nasdanika.sdk.runtime.models.meta;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Model Element</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Base of everything. Inherits name, documentation-as-structure and nested
 * markers from nxcore - markers are what let a Class say which XSD element or
 * which JDBC table it was loaded from, which is the whole provenance story.
 * 
 * The aspects of the core model say the rest of what there is to say about a
 * definition: who answers for it (roles), where and when it holds (occupancies),
 * whether it is a draft, approved or deprecated and who signed it off (stages),
 * what it is classified as, such as an entity or a value object (kinds), what it
 * is related to, such as a synonym in another vocabulary (relationships), what
 * has to be true of it, such as a rule for its values, and which requirements it
 * satisfies (requirements and relationships), and what there is to do on it
 * (work).
 * 
 * They are about the definition and not about its instances. A projection of a
 * Class emits its features, and not its owners, so what is generated from a
 * package does not depend on them. What they refer to - lifecycles, actors,
 * dimensions, kinds and verification methods - can be kept in the package, or in
 * a catalog of packages.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.ModelElement#getAnnotations <em>Annotations</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getModelElement()
 * @model abstract="true"
 * @generated
 */
public interface ModelElement extends NamedElement, Undergoer, Situated, Staged, Kinded, Satisfier, Workable {
	/**
	 * Returns the value of the '<em><b>Annotations</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.meta.Annotation}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Everything a source language expressed that this model does not. Loaders
	 * put what they cannot map here rather than dropping it silently, so a
	 * round trip back to the source stays possible even though this model is a
	 * projection.
	 * 
	 * Keyed by source, so one annotation for each: a source that has more to say
	 * adds details. The facets that the text syntax keeps here are the exception:
	 * two of one type have one source, and a URI into them leads to the first.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Annotations</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getModelElement_Annotations()
	 * @model containment="true" keys="source"
	 * @generated
	 */
	EList<Annotation> getAnnotations();

} // ModelElement
