/**
 */
package org.nasdanika.sdk.runtime.models.core.flow;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Call</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Its source needs a result from its target, and waits for it: a review that asks for an opinion.
 * The target is a part of doing the source, and is not in the way of what comes next. It can be an
 * activity of the same flow, or of any other flow or catalog.
 * 
 * A request can leave by an output too. It is not an outcome, so a call without a condition is
 * expected, whichever output that is.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.Call#getReplyPort <em>Reply Port</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getCall()
 * @model
 * @generated
 */
public interface Call extends Transition {
	/**
	 * Returns the value of the '<em><b>Reply Port</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The input of the source at which the result arrives.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Reply Port</em>' reference.
	 * @see #setReplyPort(Port)
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getCall_ReplyPort()
	 * @model
	 * @generated
	 */
	Port getReplyPort();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.flow.Call#getReplyPort <em>Reply Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Reply Port</em>' reference.
	 * @see #getReplyPort()
	 * @generated
	 */
	void setReplyPort(Port value);

} // Call
