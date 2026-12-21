/**
 */
package org.nasdanika.sdk.runtime.models.core.example;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Example</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.Example#getName <em>Name</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.Example#getInput <em>Input</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.Example#getOutput <em>Output</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.Example#getRationale <em>Rationale</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.Example#isNegative <em>Negative</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExample()
 * @model
 * @generated
 */
public interface Example extends AbstractExample {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExample_Name()
	 * @model unique="false"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.example.Example#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Input</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The input, as text in a format such as json.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Input</em>' containment reference.
	 * @see #setInput(Payload)
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExample_Input()
	 * @model containment="true"
	 * @generated
	 */
	Payload getInput();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.example.Example#getInput <em>Input</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Input</em>' containment reference.
	 * @see #getInput()
	 * @generated
	 */
	void setInput(Payload value);

	/**
	 * Returns the value of the '<em><b>Output</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The output expected for the input.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Output</em>' containment reference.
	 * @see #setOutput(Payload)
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExample_Output()
	 * @model containment="true"
	 * @generated
	 */
	Payload getOutput();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.example.Example#getOutput <em>Output</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Output</em>' containment reference.
	 * @see #getOutput()
	 * @generated
	 */
	void setOutput(Payload value);

	/**
	 * Returns the value of the '<em><b>Rationale</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Why this output: what the example teaches.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Rationale</em>' attribute.
	 * @see #setRationale(String)
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExample_Rationale()
	 * @model unique="false"
	 * @generated
	 */
	String getRationale();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.example.Example#getRationale <em>Rationale</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Rationale</em>' attribute.
	 * @see #getRationale()
	 * @generated
	 */
	void setRationale(String value);

	/**
	 * Returns the value of the '<em><b>Negative</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * A counter-example: an output that is wrong, shown so that it is not produced.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Negative</em>' attribute.
	 * @see #setNegative(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExample_Negative()
	 * @model unique="false"
	 * @generated
	 */
	boolean isNegative();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.example.Example#isNegative <em>Negative</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Negative</em>' attribute.
	 * @see #isNegative()
	 * @generated
	 */
	void setNegative(boolean value);

} // Example
