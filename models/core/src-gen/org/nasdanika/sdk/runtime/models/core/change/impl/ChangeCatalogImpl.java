/**
 */
package org.nasdanika.sdk.runtime.models.core.change.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.change.AbstractChange;
import org.nasdanika.sdk.runtime.models.core.change.ChangeCatalog;
import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Catalog</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.impl.ChangeCatalogImpl#getChanges <em>Changes</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.impl.ChangeCatalogImpl#getCatalogs <em>Catalogs</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ChangeCatalogImpl extends NamedElementImpl implements ChangeCatalog {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ChangeCatalogImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChangePackage.Literals.CHANGE_CATALOG;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractChange> getChanges() {
		return (EList<AbstractChange>)eDynamicGet(ChangePackage.CHANGE_CATALOG__CHANGES, ChangePackage.Literals.CHANGE_CATALOG__CHANGES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<ChangeCatalog> getCatalogs() {
		return (EList<ChangeCatalog>)eDynamicGet(ChangePackage.CHANGE_CATALOG__CATALOGS, ChangePackage.Literals.CHANGE_CATALOG__CATALOGS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ChangePackage.CHANGE_CATALOG__CHANGES:
				return ((InternalEList<?>)getChanges()).basicRemove(otherEnd, msgs);
			case ChangePackage.CHANGE_CATALOG__CATALOGS:
				return ((InternalEList<?>)getCatalogs()).basicRemove(otherEnd, msgs);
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
			case ChangePackage.CHANGE_CATALOG__CHANGES:
				return getChanges();
			case ChangePackage.CHANGE_CATALOG__CATALOGS:
				return getCatalogs();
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
			case ChangePackage.CHANGE_CATALOG__CHANGES:
				getChanges().clear();
				getChanges().addAll((Collection<? extends AbstractChange>)newValue);
				return;
			case ChangePackage.CHANGE_CATALOG__CATALOGS:
				getCatalogs().clear();
				getCatalogs().addAll((Collection<? extends ChangeCatalog>)newValue);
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
			case ChangePackage.CHANGE_CATALOG__CHANGES:
				getChanges().clear();
				return;
			case ChangePackage.CHANGE_CATALOG__CATALOGS:
				getCatalogs().clear();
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
			case ChangePackage.CHANGE_CATALOG__CHANGES:
				return !getChanges().isEmpty();
			case ChangePackage.CHANGE_CATALOG__CATALOGS:
				return !getCatalogs().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ChangeCatalogImpl
