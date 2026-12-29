/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.enterprise.Channel;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterpriseCatalog;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.Format;
import org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder;
import org.nasdanika.sdk.runtime.models.core.enterprise.Viewpoint;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Catalog</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.EnterpriseCatalogImpl#getStakeholders <em>Stakeholders</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.EnterpriseCatalogImpl#getViewpoints <em>Viewpoints</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.EnterpriseCatalogImpl#getFormats <em>Formats</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.EnterpriseCatalogImpl#getChannels <em>Channels</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.EnterpriseCatalogImpl#getCatalogs <em>Catalogs</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EnterpriseCatalogImpl extends NamedElementImpl implements EnterpriseCatalog {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EnterpriseCatalogImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EnterprisePackage.Literals.ENTERPRISE_CATALOG;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Stakeholder> getStakeholders() {
		return (EList<Stakeholder>)eDynamicGet(EnterprisePackage.ENTERPRISE_CATALOG__STAKEHOLDERS, EnterprisePackage.Literals.ENTERPRISE_CATALOG__STAKEHOLDERS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Viewpoint> getViewpoints() {
		return (EList<Viewpoint>)eDynamicGet(EnterprisePackage.ENTERPRISE_CATALOG__VIEWPOINTS, EnterprisePackage.Literals.ENTERPRISE_CATALOG__VIEWPOINTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Format> getFormats() {
		return (EList<Format>)eDynamicGet(EnterprisePackage.ENTERPRISE_CATALOG__FORMATS, EnterprisePackage.Literals.ENTERPRISE_CATALOG__FORMATS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Channel> getChannels() {
		return (EList<Channel>)eDynamicGet(EnterprisePackage.ENTERPRISE_CATALOG__CHANNELS, EnterprisePackage.Literals.ENTERPRISE_CATALOG__CHANNELS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EnterpriseCatalog> getCatalogs() {
		return (EList<EnterpriseCatalog>)eDynamicGet(EnterprisePackage.ENTERPRISE_CATALOG__CATALOGS, EnterprisePackage.Literals.ENTERPRISE_CATALOG__CATALOGS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case EnterprisePackage.ENTERPRISE_CATALOG__STAKEHOLDERS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getStakeholders()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case EnterprisePackage.ENTERPRISE_CATALOG__STAKEHOLDERS:
				return ((InternalEList<?>)getStakeholders()).basicRemove(otherEnd, msgs);
			case EnterprisePackage.ENTERPRISE_CATALOG__VIEWPOINTS:
				return ((InternalEList<?>)getViewpoints()).basicRemove(otherEnd, msgs);
			case EnterprisePackage.ENTERPRISE_CATALOG__FORMATS:
				return ((InternalEList<?>)getFormats()).basicRemove(otherEnd, msgs);
			case EnterprisePackage.ENTERPRISE_CATALOG__CHANNELS:
				return ((InternalEList<?>)getChannels()).basicRemove(otherEnd, msgs);
			case EnterprisePackage.ENTERPRISE_CATALOG__CATALOGS:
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
			case EnterprisePackage.ENTERPRISE_CATALOG__STAKEHOLDERS:
				return getStakeholders();
			case EnterprisePackage.ENTERPRISE_CATALOG__VIEWPOINTS:
				return getViewpoints();
			case EnterprisePackage.ENTERPRISE_CATALOG__FORMATS:
				return getFormats();
			case EnterprisePackage.ENTERPRISE_CATALOG__CHANNELS:
				return getChannels();
			case EnterprisePackage.ENTERPRISE_CATALOG__CATALOGS:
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
			case EnterprisePackage.ENTERPRISE_CATALOG__STAKEHOLDERS:
				getStakeholders().clear();
				getStakeholders().addAll((Collection<? extends Stakeholder>)newValue);
				return;
			case EnterprisePackage.ENTERPRISE_CATALOG__VIEWPOINTS:
				getViewpoints().clear();
				getViewpoints().addAll((Collection<? extends Viewpoint>)newValue);
				return;
			case EnterprisePackage.ENTERPRISE_CATALOG__FORMATS:
				getFormats().clear();
				getFormats().addAll((Collection<? extends Format>)newValue);
				return;
			case EnterprisePackage.ENTERPRISE_CATALOG__CHANNELS:
				getChannels().clear();
				getChannels().addAll((Collection<? extends Channel>)newValue);
				return;
			case EnterprisePackage.ENTERPRISE_CATALOG__CATALOGS:
				getCatalogs().clear();
				getCatalogs().addAll((Collection<? extends EnterpriseCatalog>)newValue);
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
			case EnterprisePackage.ENTERPRISE_CATALOG__STAKEHOLDERS:
				getStakeholders().clear();
				return;
			case EnterprisePackage.ENTERPRISE_CATALOG__VIEWPOINTS:
				getViewpoints().clear();
				return;
			case EnterprisePackage.ENTERPRISE_CATALOG__FORMATS:
				getFormats().clear();
				return;
			case EnterprisePackage.ENTERPRISE_CATALOG__CHANNELS:
				getChannels().clear();
				return;
			case EnterprisePackage.ENTERPRISE_CATALOG__CATALOGS:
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
			case EnterprisePackage.ENTERPRISE_CATALOG__STAKEHOLDERS:
				return !getStakeholders().isEmpty();
			case EnterprisePackage.ENTERPRISE_CATALOG__VIEWPOINTS:
				return !getViewpoints().isEmpty();
			case EnterprisePackage.ENTERPRISE_CATALOG__FORMATS:
				return !getFormats().isEmpty();
			case EnterprisePackage.ENTERPRISE_CATALOG__CHANNELS:
				return !getChannels().isEmpty();
			case EnterprisePackage.ENTERPRISE_CATALOG__CATALOGS:
				return !getCatalogs().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //EnterpriseCatalogImpl
