/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AlternativeCatalog;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Variation Point</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A decision to make: its name is what is decided, such as "Database", and its documentation is why
 * there is something to decide. Its roles are who is accountable, who has to be asked and who is told.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint#getElement <em>Element</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint#getBindingMode <em>Binding Mode</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint#getBindingTime <em>Binding Time</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint#getBindingTrigger <em>Binding Trigger</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint#getCriteria <em>Criteria</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getVariationPoint()
 * @model
 * @generated
 */
public interface VariationPoint extends NamedElement, AlternativeCatalog, Kinded, Related, Situated, Staged, Undergoer, Workable {
	/**
	 * Returns the value of the '<em><b>Element</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement#getVariationPoints <em>Variation Points</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What the decision is about. A variation point in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Element</em>' container reference.
	 * @see #setElement(VariableElement)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getVariationPoint_Element()
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement#getVariationPoints
	 * @model opposite="variationPoints" transient="false"
	 * @generated
	 */
	VariableElement getElement();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint#getElement <em>Element</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Element</em>' container reference.
	 * @see #getElement()
	 * @generated
	 */
	void setElement(VariableElement value);

	/**
	 * Returns the value of the '<em><b>Binding Mode</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.decision.binding.BindingMode}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Binding Mode</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingMode
	 * @see #setBindingMode(BindingMode)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getVariationPoint_BindingMode()
	 * @model unique="false"
	 * @generated
	 */
	BindingMode getBindingMode();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint#getBindingMode <em>Binding Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Binding Mode</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingMode
	 * @see #getBindingMode()
	 * @generated
	 */
	void setBindingMode(BindingMode value);

	/**
	 * Returns the value of the '<em><b>Binding Time</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.decision.binding.BindingTime}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Binding Time</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingTime
	 * @see #setBindingTime(BindingTime)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getVariationPoint_BindingTime()
	 * @model unique="false"
	 * @generated
	 */
	BindingTime getBindingTime();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint#getBindingTime <em>Binding Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Binding Time</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingTime
	 * @see #getBindingTime()
	 * @generated
	 */
	void setBindingTime(BindingTime value);

	/**
	 * Returns the value of the '<em><b>Binding Trigger</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What has to be known first, such as "the results of the load test".
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Binding Trigger</em>' attribute.
	 * @see #setBindingTrigger(String)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getVariationPoint_BindingTrigger()
	 * @model unique="false"
	 * @generated
	 */
	String getBindingTrigger();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint#getBindingTrigger <em>Binding Trigger</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Binding Trigger</em>' attribute.
	 * @see #getBindingTrigger()
	 * @generated
	 */
	void setBindingTrigger(String value);

	/**
	 * Returns the value of the '<em><b>Criteria</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What to choose by. The criteria are kept in the design space, in an analysis or in a catalog.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Criteria</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getVariationPoint_Criteria()
	 * @model
	 * @generated
	 */
	EList<AbstractCriterion> getCriteria();

} // VariationPoint
