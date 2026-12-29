/**
 */
package org.nasdanika.sdk.runtime.models.meta.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;

import org.nasdanika.sdk.runtime.models.core.occupancy.impl.DimensionCatalogImpl;

import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;

import org.nasdanika.sdk.runtime.models.meta.AspectCatalog;
import org.nasdanika.sdk.runtime.models.meta.MetaPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Aspect Catalog</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.AspectCatalogImpl#getElementLifecycles <em>Element Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.AspectCatalogImpl#getActors <em>Actors</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.AspectCatalogImpl#getKindCatalogs <em>Kind Catalogs</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.AspectCatalogImpl#getVerificationMethodCatalogs <em>Verification Method Catalogs</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class AspectCatalogImpl extends DimensionCatalogImpl implements AspectCatalog {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AspectCatalogImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MetaPackage.Literals.ASPECT_CATALOG;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getElementLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(MetaPackage.ASPECT_CATALOG__ELEMENT_LIFECYCLES, MetaPackage.Literals.ASPECT_CATALOG__ELEMENT_LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractActor> getActors() {
		return (EList<AbstractActor>)eDynamicGet(MetaPackage.ASPECT_CATALOG__ACTORS, MetaPackage.Literals.ASPECT_CATALOG__ACTORS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<KindCatalog> getKindCatalogs() {
		return (EList<KindCatalog>)eDynamicGet(MetaPackage.ASPECT_CATALOG__KIND_CATALOGS, MetaPackage.Literals.ASPECT_CATALOG__KIND_CATALOGS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VerificationMethodCatalog> getVerificationMethodCatalogs() {
		return (EList<VerificationMethodCatalog>)eDynamicGet(MetaPackage.ASPECT_CATALOG__VERIFICATION_METHOD_CATALOGS, MetaPackage.Literals.ASPECT_CATALOG__VERIFICATION_METHOD_CATALOGS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MetaPackage.ASPECT_CATALOG__ELEMENT_LIFECYCLES:
				return ((InternalEList<?>)getElementLifecycles()).basicRemove(otherEnd, msgs);
			case MetaPackage.ASPECT_CATALOG__ACTORS:
				return ((InternalEList<?>)getActors()).basicRemove(otherEnd, msgs);
			case MetaPackage.ASPECT_CATALOG__KIND_CATALOGS:
				return ((InternalEList<?>)getKindCatalogs()).basicRemove(otherEnd, msgs);
			case MetaPackage.ASPECT_CATALOG__VERIFICATION_METHOD_CATALOGS:
				return ((InternalEList<?>)getVerificationMethodCatalogs()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MetaPackage.ASPECT_CATALOG__ELEMENT_LIFECYCLES:
				return getElementLifecycles();
			case MetaPackage.ASPECT_CATALOG__ACTORS:
				return getActors();
			case MetaPackage.ASPECT_CATALOG__KIND_CATALOGS:
				return getKindCatalogs();
			case MetaPackage.ASPECT_CATALOG__VERIFICATION_METHOD_CATALOGS:
				return getVerificationMethodCatalogs();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case MetaPackage.ASPECT_CATALOG__ELEMENT_LIFECYCLES:
				getElementLifecycles().clear();
				getElementLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case MetaPackage.ASPECT_CATALOG__ACTORS:
				getActors().clear();
				getActors().addAll((Collection<? extends AbstractActor>)newValue);
				return;
			case MetaPackage.ASPECT_CATALOG__KIND_CATALOGS:
				getKindCatalogs().clear();
				getKindCatalogs().addAll((Collection<? extends KindCatalog>)newValue);
				return;
			case MetaPackage.ASPECT_CATALOG__VERIFICATION_METHOD_CATALOGS:
				getVerificationMethodCatalogs().clear();
				getVerificationMethodCatalogs().addAll((Collection<? extends VerificationMethodCatalog>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case MetaPackage.ASPECT_CATALOG__ELEMENT_LIFECYCLES:
				getElementLifecycles().clear();
				return;
			case MetaPackage.ASPECT_CATALOG__ACTORS:
				getActors().clear();
				return;
			case MetaPackage.ASPECT_CATALOG__KIND_CATALOGS:
				getKindCatalogs().clear();
				return;
			case MetaPackage.ASPECT_CATALOG__VERIFICATION_METHOD_CATALOGS:
				getVerificationMethodCatalogs().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case MetaPackage.ASPECT_CATALOG__ELEMENT_LIFECYCLES:
				return !getElementLifecycles().isEmpty();
			case MetaPackage.ASPECT_CATALOG__ACTORS:
				return !getActors().isEmpty();
			case MetaPackage.ASPECT_CATALOG__KIND_CATALOGS:
				return !getKindCatalogs().isEmpty();
			case MetaPackage.ASPECT_CATALOG__VERIFICATION_METHOD_CATALOGS:
				return !getVerificationMethodCatalogs().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //AspectCatalogImpl
