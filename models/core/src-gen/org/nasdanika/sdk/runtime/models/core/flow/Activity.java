/**
 */
package org.nasdanika.sdk.runtime.models.core.flow;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.Attributed;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Activity</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something that is done: a step, which its kinds say more about. Its roles are who does it, every
 * time. Its attributes are its configuration, where something executes it.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.Activity#getInputs <em>Inputs</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.Activity#getOutputs <em>Outputs</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.Activity#getErrors <em>Errors</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getActivity()
 * @model
 * @generated
 */
public interface Activity extends AbstractActivity, Kinded, Undergoer, Attributed {
	/**
	 * Returns the value of the '<em><b>Inputs</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.flow.Port}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What goes in. All that are needed have to be there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Inputs</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getActivity_Inputs()
	 * @model containment="true"
	 * @generated
	 */
	EList<Port> getInputs();

	/**
	 * Returns the value of the '<em><b>Outputs</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.flow.Port}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What can come out: alternatives, of which one happens, such as approved and rejected. The first is the expected one.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Outputs</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getActivity_Outputs()
	 * @model containment="true"
	 * @generated
	 */
	EList<Port> getOutputs();

	/**
	 * Returns the value of the '<em><b>Errors</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.flow.Port}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What comes out if the activity fails.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Errors</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getActivity_Errors()
	 * @model containment="true"
	 * @generated
	 */
	EList<Port> getErrors();

} // Activity
