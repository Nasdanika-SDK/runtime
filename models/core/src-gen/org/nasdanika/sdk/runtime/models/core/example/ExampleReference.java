/**
 */
package org.nasdanika.sdk.runtime.models.core.example;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.ExampleReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExampleReference()
 * @model
 * @generated
 */
public interface ExampleReference extends AbstractExample {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Example)
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExampleReference_Target()
	 * @model
	 * @generated
	 */
	Example getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.example.ExampleReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Example value);

} // ExampleReference
