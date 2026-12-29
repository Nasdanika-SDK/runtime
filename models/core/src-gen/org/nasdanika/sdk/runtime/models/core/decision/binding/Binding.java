/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding;

import java.time.LocalDate;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Binding</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A commitment to an alternative: an architecture decision record that is a part of what it is about.
 * Its occupancies are where and when it holds, and its signatures are those of who approved it.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getVariationPoint <em>Variation Point</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getSelected <em>Selected</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getParameterValues <em>Parameter Values</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getBoundBy <em>Bound By</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getBoundOn <em>Bound On</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getRationale <em>Rationale</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getAnalysis <em>Analysis</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getRevisitTrigger <em>Revisit Trigger</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getSupersedes <em>Supersedes</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getBinding()
 * @model
 * @generated
 */
public interface Binding extends ModelElement, Related, Situated, Staged, Undergoer, Workable {
	/**
	 * Returns the value of the '<em><b>Variation Point</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What was decided.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Variation Point</em>' reference.
	 * @see #setVariationPoint(VariationPoint)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getBinding_VariationPoint()
	 * @model
	 * @generated
	 */
	VariationPoint getVariationPoint();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getVariationPoint <em>Variation Point</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Variation Point</em>' reference.
	 * @see #getVariationPoint()
	 * @generated
	 */
	void setVariationPoint(VariationPoint value);

	/**
	 * Returns the value of the '<em><b>Selected</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What was chosen.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Selected</em>' reference.
	 * @see #setSelected(Alternative)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getBinding_Selected()
	 * @model
	 * @generated
	 */
	Alternative getSelected();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getSelected <em>Selected</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Selected</em>' reference.
	 * @see #getSelected()
	 * @generated
	 */
	void setSelected(Alternative value);

	/**
	 * Returns the value of the '<em><b>Parameter Values</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.binding.ParameterValue}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Parameter Values</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getBinding_ParameterValues()
	 * @model containment="true"
	 * @generated
	 */
	EList<ParameterValue> getParameterValues();

	/**
	 * Returns the value of the '<em><b>Bound By</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Who committed: a person, a board, an agent.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Bound By</em>' reference.
	 * @see #setBoundBy(AbstractActor)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getBinding_BoundBy()
	 * @model
	 * @generated
	 */
	AbstractActor getBoundBy();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getBoundBy <em>Bound By</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bound By</em>' reference.
	 * @see #getBoundBy()
	 * @generated
	 */
	void setBoundBy(AbstractActor value);

	/**
	 * Returns the value of the '<em><b>Bound On</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bound On</em>' attribute.
	 * @see #setBoundOn(LocalDate)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getBinding_BoundOn()
	 * @model unique="false" dataType="org.nasdanika.sdk.runtime.models.core.occupancy.LocalDate"
	 * @generated
	 */
	LocalDate getBoundOn();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getBoundOn <em>Bound On</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bound On</em>' attribute.
	 * @see #getBoundOn()
	 * @generated
	 */
	void setBoundOn(LocalDate value);

	/**
	 * Returns the value of the '<em><b>Rationale</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Why. Markdown.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Rationale</em>' attribute.
	 * @see #setRationale(String)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getBinding_Rationale()
	 * @model unique="false"
	 * @generated
	 */
	String getRationale();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getRationale <em>Rationale</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Rationale</em>' attribute.
	 * @see #getRationale()
	 * @generated
	 */
	void setRationale(String value);

	/**
	 * Returns the value of the '<em><b>Analysis</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The analysis it is based on. Unset is a decision without one, which is fine, and visible.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Analysis</em>' reference.
	 * @see #setAnalysis(Analysis)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getBinding_Analysis()
	 * @model
	 * @generated
	 */
	Analysis getAnalysis();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getAnalysis <em>Analysis</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Analysis</em>' reference.
	 * @see #getAnalysis()
	 * @generated
	 */
	void setAnalysis(Analysis value);

	/**
	 * Returns the value of the '<em><b>Revisit Trigger</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * When to decide again, such as "a model that costs half as much".
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Revisit Trigger</em>' attribute.
	 * @see #setRevisitTrigger(String)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getBinding_RevisitTrigger()
	 * @model unique="false"
	 * @generated
	 */
	String getRevisitTrigger();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getRevisitTrigger <em>Revisit Trigger</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Revisit Trigger</em>' attribute.
	 * @see #getRevisitTrigger()
	 * @generated
	 */
	void setRevisitTrigger(String value);

	/**
	 * Returns the value of the '<em><b>Supersedes</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The binding that this one takes the place of.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Supersedes</em>' reference.
	 * @see #setSupersedes(Binding)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getBinding_Supersedes()
	 * @model
	 * @generated
	 */
	Binding getSupersedes();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding#getSupersedes <em>Supersedes</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Supersedes</em>' reference.
	 * @see #getSupersedes()
	 * @generated
	 */
	void setSupersedes(Binding value);

} // Binding
