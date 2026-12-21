/**
 */
package org.nasdanika.sdk.runtime.models.core.example;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Exemplified</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * An element that has examples.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.Exemplified#getExamples <em>Examples</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExemplified()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface Exemplified extends EObject {
	/**
	 * Returns the value of the '<em><b>Examples</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.example.AbstractExample}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Examples</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExemplified_Examples()
	 * @model containment="true"
	 * @generated
	 */
	EList<AbstractExample> getExamples();

} // Exemplified
