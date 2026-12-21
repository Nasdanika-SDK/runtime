/**
 */
package org.nasdanika.sdk.runtime.models.core.kind;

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
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.kind.KindCatalog#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.kind.KindCatalog#getCatalogs <em>Catalogs</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getKindCatalog()
 * @model
 * @generated
 */
public interface KindCatalog extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Kinds</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.kind.Kind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kinds</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getKindCatalog_Kinds()
	 * @model containment="true"
	 * @generated
	 */
	EList<Kind> getKinds();

	/**
	 * Returns the value of the '<em><b>Catalogs</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.kind.KindCatalog}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Catalogs</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getKindCatalog_Catalogs()
	 * @model containment="true"
	 * @generated
	 */
	EList<KindCatalog> getCatalogs();

} // KindCatalog
