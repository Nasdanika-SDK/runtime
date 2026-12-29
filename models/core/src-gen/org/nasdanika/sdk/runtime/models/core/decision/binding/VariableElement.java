/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Variable Element</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * An element with decisions: a system, a capability, a design space. The decisions, the analyses
 * they are based on, and what was chosen are kept with it.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement#getVariationPoints <em>Variation Points</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement#getAnalyses <em>Analyses</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement#getBindings <em>Bindings</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getVariableElement()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface VariableElement extends Comparand {
	/**
	 * Returns the value of the '<em><b>Variation Points</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint#getElement <em>Element</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What there is to decide about this element, and what has been decided.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Variation Points</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getVariableElement_VariationPoints()
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint#getElement
	 * @model opposite="element" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<VariationPoint> getVariationPoints();

	/**
	 * Returns the value of the '<em><b>Analyses</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Analyses</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getVariableElement_Analyses()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<Analysis> getAnalyses();

	/**
	 * Returns the value of the '<em><b>Bindings</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.binding.Binding}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What was chosen, and what had been chosen before.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Bindings</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getVariableElement_Bindings()
	 * @model containment="true"
	 * @generated
	 */
	EList<Binding> getBindings();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The bindings that no other one supersedes.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Binding> getCurrentBindings();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * What there is to decide now: the variation points without a current binding, of those that
	 * nothing opens and those that what was chosen has opened. One that only an alternative
	 * which was not chosen would open is not there, since nobody has to decide it.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<VariationPoint> getOpenVariationPoints();

} // VariableElement
