/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Alternative</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * One of the things to choose from. It can be described here, as three restaurants would be, or
 * stand for an element that is described somewhere else, such as a product or a team.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative#getCatalog <em>Catalog</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative#getRepresents <em>Represents</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative#getParameters <em>Parameters</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAlternative()
 * @model
 * @generated
 */
public interface Alternative extends NamedElement, Comparand, Kinded, Related, Situated, Staged, Undergoer, Workable {
	/**
	 * Returns the value of the '<em><b>Catalog</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.AlternativeCatalog#getAlternatives <em>Alternatives</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What the alternative is one of. An alternative in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Catalog</em>' container reference.
	 * @see #setCatalog(AlternativeCatalog)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAlternative_Catalog()
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AlternativeCatalog#getAlternatives
	 * @model opposite="alternatives" transient="false"
	 * @generated
	 */
	AlternativeCatalog getCatalog();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative#getCatalog <em>Catalog</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Catalog</em>' container reference.
	 * @see #getCatalog()
	 * @generated
	 */
	void setCatalog(AlternativeCatalog value);

	/**
	 * Returns the value of the '<em><b>Represents</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The element this alternative stands for, if there is one.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Represents</em>' reference.
	 * @see #setRepresents(EObject)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAlternative_Represents()
	 * @model
	 * @generated
	 */
	EObject getRepresents();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative#getRepresents <em>Represents</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Represents</em>' reference.
	 * @see #getRepresents()
	 * @generated
	 */
	void setRepresents(EObject value);

	/**
	 * Returns the value of the '<em><b>Parameters</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Parameter}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What is still open if this is chosen: the size of a cluster, a temperature. With parameters, one alternative is a family of them.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Parameters</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAlternative_Parameters()
	 * @model containment="true"
	 * @generated
	 */
	EList<Parameter> getParameters();

} // Alternative
