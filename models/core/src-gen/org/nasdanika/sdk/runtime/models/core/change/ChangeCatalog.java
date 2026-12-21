/**
 */
package org.nasdanika.sdk.runtime.models.core.change;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Changes published together, to be referenced.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.ChangeCatalog#getChanges <em>Changes</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.ChangeCatalog#getCatalogs <em>Catalogs</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getChangeCatalog()
 * @model
 * @generated
 */
public interface ChangeCatalog extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Changes</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.change.AbstractChange}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Changes</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getChangeCatalog_Changes()
	 * @model containment="true"
	 * @generated
	 */
	EList<AbstractChange> getChanges();

	/**
	 * Returns the value of the '<em><b>Catalogs</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.change.ChangeCatalog}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Catalogs</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getChangeCatalog_Catalogs()
	 * @model containment="true"
	 * @generated
	 */
	EList<ChangeCatalog> getCatalogs();

} // ChangeCatalog
