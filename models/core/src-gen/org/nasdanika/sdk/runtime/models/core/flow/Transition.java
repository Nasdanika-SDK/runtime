/**
 */
package org.nasdanika.sdk.runtime.models.core.flow;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

import org.nasdanika.sdk.runtime.models.core.related.Relationship;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Transition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Its source is done, and its target goes on. The two are activities of one flow, or one of them is
 * that flow. Several transitions from one port, or from none, all happen. Several that arrive at one
 * port are alternatives, as from a first draft and from a correction of it.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.Transition#getSourcePort <em>Source Port</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.Transition#getTargetPort <em>Target Port</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.Transition#getCondition <em>Condition</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getTransition()
 * @model
 * @generated
 */
public interface Transition extends Relationship {
	/**
	 * Returns the value of the '<em><b>Source Port</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The port it leaves by: an output of its source, one of its errors, or a part of either. For a
	 * transition from a flow into it, an input of the flow. Unset is any outcome.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Source Port</em>' reference.
	 * @see #setSourcePort(Port)
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getTransition_SourcePort()
	 * @model
	 * @generated
	 */
	Port getSourcePort();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.flow.Transition#getSourcePort <em>Source Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source Port</em>' reference.
	 * @see #getSourcePort()
	 * @generated
	 */
	void setSourcePort(Port value);

	/**
	 * Returns the value of the '<em><b>Target Port</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The port it arrives at: an input of its target, or a part of one. For a transition to the flow
	 * it is in, an output or an error of the flow. Unset says what comes after what, and nothing
	 * about what is passed.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Target Port</em>' reference.
	 * @see #setTargetPort(Port)
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getTransition_TargetPort()
	 * @model
	 * @generated
	 */
	Port getTargetPort();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.flow.Transition#getTargetPort <em>Target Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target Port</em>' reference.
	 * @see #getTargetPort()
	 * @generated
	 */
	void setTargetPort(Port value);

	/**
	 * Returns the value of the '<em><b>Condition</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Whether to go this way. Unset is always.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Condition</em>' containment reference.
	 * @see #setCondition(Evaluator)
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getTransition_Condition()
	 * @model containment="true"
	 * @generated
	 */
	Evaluator getCondition();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.flow.Transition#getCondition <em>Condition</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Condition</em>' containment reference.
	 * @see #getCondition()
	 * @generated
	 */
	void setCondition(Evaluator value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * Whether this happens if everything goes as expected: there is no condition, and the port it
	 * leaves by, if any, is the first output of its source. A plan is made of these.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	boolean isExpected();

} // Transition
