/**
 */
package org.nasdanika.sdk.runtime.models.core.example;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.ExampleCatalog#getExamples <em>Examples</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.ExampleCatalog#getCatalogs <em>Catalogs</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExampleCatalog()
 * @model
 * @generated
 */
public interface ExampleCatalog extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Examples</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.example.Example}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Examples</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExampleCatalog_Examples()
	 * @model containment="true"
	 * @generated
	 */
	EList<Example> getExamples();

	/**
	 * Returns the value of the '<em><b>Catalogs</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.example.ExampleCatalog}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Catalogs</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExamplePackage#getExampleCatalog_Catalogs()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExampleCatalog> getCatalogs();

} // ExampleCatalog
