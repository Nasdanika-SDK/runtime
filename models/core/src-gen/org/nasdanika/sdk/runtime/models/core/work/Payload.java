/**
 */
package org.nasdanika.sdk.runtime.models.core.work;

import org.nasdanika.sdk.runtime.models.core.flow.Port;

import org.nasdanika.sdk.runtime.models.core.related.Relationship;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Payload</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What work was given, or what it made. Its target is the thing itself: a document, a claim, or
 * other work. It needs no definition, so work that is done once has inputs and outputs too.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.Payload#isOutput <em>Output</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.Payload#getPort <em>Port</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getPayload()
 * @model
 * @generated
 */
public interface Payload extends Relationship {
	/**
	 * Returns the value of the '<em><b>Output</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Whether the work made it. If not, the work was given it.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Output</em>' attribute.
	 * @see #setOutput(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getPayload_Output()
	 * @model unique="false"
	 * @generated
	 */
	boolean isOutput();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.work.Payload#isOutput <em>Output</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Output</em>' attribute.
	 * @see #isOutput()
	 * @generated
	 */
	void setOutput(boolean value);

	/**
	 * Returns the value of the '<em><b>Port</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Which port of the definition of the work this is at, if there is a definition.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Port</em>' reference.
	 * @see #setPort(Port)
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getPayload_Port()
	 * @model
	 * @generated
	 */
	Port getPort();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.work.Payload#getPort <em>Port</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Port</em>' reference.
	 * @see #getPort()
	 * @generated
	 */
	void setPort(Port value);

} // Payload
