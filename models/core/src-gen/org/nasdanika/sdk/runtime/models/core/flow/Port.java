/**
 */
package org.nasdanika.sdk.runtime.models.core.flow;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClassifier;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Port</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What goes into an activity, or what comes out of it: a claim, an approval, a set of interfaces.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.Port#getType <em>Type</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.Port#getLowerBound <em>Lower Bound</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.Port#getUpperBound <em>Upper Bound</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.Port#getParts <em>Parts</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getPort()
 * @model
 * @generated
 */
public interface Port extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Type</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What goes through the port: a class of a model, or a data type. Unset means that nobody has said, which is the usual start.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Type</em>' reference.
	 * @see #setType(EClassifier)
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getPort_Type()
	 * @model
	 * @generated
	 */
	EClassifier getType();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.flow.Port#getType <em>Type</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' reference.
	 * @see #getType()
	 * @generated
	 */
	void setType(EClassifier value);

	/**
	 * Returns the value of the '<em><b>Lower Bound</b></em>' attribute.
	 * The default value is <code>"1"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The fewest values. An activity does not start without an input whose lower bound is 1 or more, and starts without one whose is 0.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Lower Bound</em>' attribute.
	 * @see #setLowerBound(int)
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getPort_LowerBound()
	 * @model default="1" unique="false"
	 * @generated
	 */
	int getLowerBound();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.flow.Port#getLowerBound <em>Lower Bound</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Lower Bound</em>' attribute.
	 * @see #getLowerBound()
	 * @generated
	 */
	void setLowerBound(int value);

	/**
	 * Returns the value of the '<em><b>Upper Bound</b></em>' attribute.
	 * The default value is <code>"1"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The most values, and -1 for any number of them.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Upper Bound</em>' attribute.
	 * @see #setUpperBound(int)
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getPort_UpperBound()
	 * @model default="1" unique="false"
	 * @generated
	 */
	int getUpperBound();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.flow.Port#getUpperBound <em>Upper Bound</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Upper Bound</em>' attribute.
	 * @see #getUpperBound()
	 * @generated
	 */
	void setUpperBound(int value);

	/**
	 * Returns the value of the '<em><b>Parts</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.flow.Port}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * What goes together through the port, where that is several things and there is no type that
	 * says so. The outputs of an activity are alternatives, so three deliverables of one step are
	 * one output with three parts.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Parts</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getPort_Parts()
	 * @model containment="true"
	 * @generated
	 */
	EList<Port> getParts();

} // Port
