/**
 */
package org.nasdanika.sdk.runtime.models.meta;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;

import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionCatalog;

import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Aspect Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * What the aspects of elements refer to, kept in one place: a package has its
 * own, and packages in a catalog can share those of the catalog. The dimensions
 * are those that the occupancies of elements are in, such as jurisdictions.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.AspectCatalog#getElementLifecycles <em>Element Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.AspectCatalog#getActors <em>Actors</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.AspectCatalog#getKindCatalogs <em>Kind Catalogs</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.AspectCatalog#getVerificationMethodCatalogs <em>Verification Method Catalogs</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getAspectCatalog()
 * @model abstract="true"
 * @generated
 */
public interface AspectCatalog extends DimensionCatalog {
	/**
	 * Returns the value of the '<em><b>Element Lifecycles</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * The lifecycles of elements, such as from a draft to approved to deprecated.
	 * Those that the package or the catalog itself goes through are lifecycles.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Element Lifecycles</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getAspectCatalog_ElementLifecycles()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<Lifecycle> getElementLifecycles();

	/**
	 * Returns the value of the '<em><b>Actors</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.role.AbstractActor}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Who can be in a role: people, teams, and domains of them.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Actors</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getAspectCatalog_Actors()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractActor> getActors();

	/**
	 * Returns the value of the '<em><b>Kind Catalogs</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.kind.KindCatalog}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  What elements are classified as. The kinds of the package or the catalog itself are kinds.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Kind Catalogs</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getAspectCatalog_KindCatalogs()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<KindCatalog> getKindCatalogs();

	/**
	 * Returns the value of the '<em><b>Verification Method Catalogs</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  How requirements on elements are verified, such as by a review or by a rule of a validator.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Verification Method Catalogs</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage#getAspectCatalog_VerificationMethodCatalogs()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<VerificationMethodCatalog> getVerificationMethodCatalogs();

} // AspectCatalog
