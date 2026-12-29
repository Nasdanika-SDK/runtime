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
import org.nasdanika.sdk.runtime.models.core.enterprise.Concern;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterpriseCatalog;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.Format;
import org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Stakeholder</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.StakeholderImpl#getCatalog <em>Catalog</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.StakeholderImpl#getConcerns <em>Concerns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.StakeholderImpl#getFormats <em>Formats</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.StakeholderImpl#getChannels <em>Channels</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class StakeholderImpl extends NamedElementImpl implements Stakeholder {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected StakeholderImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EnterprisePackage.Literals.STAKEHOLDER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EnterpriseCatalog getCatalog() {
		return (EnterpriseCatalog)eDynamicGet(EnterprisePackage.STAKEHOLDER__CATALOG, EnterprisePackage.Literals.STAKEHOLDER__CATALOG, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EnterpriseCatalog basicGetCatalog() {
		return (EnterpriseCatalog)eDynamicGet(EnterprisePackage.STAKEHOLDER__CATALOG, EnterprisePackage.Literals.STAKEHOLDER__CATALOG, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCatalog(EnterpriseCatalog newCatalog, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newCatalog, EnterprisePackage.STAKEHOLDER__CATALOG, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCatalog(EnterpriseCatalog newCatalog) {
		eDynamicSet(EnterprisePackage.STAKEHOLDER__CATALOG, EnterprisePackage.Literals.STAKEHOLDER__CATALOG, newCatalog);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Concern> getConcerns() {
		return (EList<Concern>)eDynamicGet(EnterprisePackage.STAKEHOLDER__CONCERNS, EnterprisePackage.Literals.STAKEHOLDER__CONCERNS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Format> getFormats() {
		return (EList<Format>)eDynamicGet(EnterprisePackage.STAKEHOLDER__FORMATS, EnterprisePackage.Literals.STAKEHOLDER__FORMATS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Channel> getChannels() {
		return (EList<Channel>)eDynamicGet(EnterprisePackage.STAKEHOLDER__CHANNELS, EnterprisePackage.Literals.STAKEHOLDER__CHANNELS, true, true);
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
			case EnterprisePackage.STAKEHOLDER__CATALOG:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetCatalog((EnterpriseCatalog)otherEnd, msgs);
			case EnterprisePackage.STAKEHOLDER__CONCERNS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getConcerns()).basicAdd(otherEnd, msgs);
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
			case EnterprisePackage.STAKEHOLDER__CATALOG:
				return basicSetCatalog(null, msgs);
			case EnterprisePackage.STAKEHOLDER__CONCERNS:
				return ((InternalEList<?>)getConcerns()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
			case EnterprisePackage.STAKEHOLDER__CATALOG:
				return eInternalContainer().eInverseRemove(this, EnterprisePackage.ENTERPRISE_CATALOG__STAKEHOLDERS, EnterpriseCatalog.class, msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case EnterprisePackage.STAKEHOLDER__CATALOG:
				if (resolve) return getCatalog();
				return basicGetCatalog();
			case EnterprisePackage.STAKEHOLDER__CONCERNS:
				return getConcerns();
			case EnterprisePackage.STAKEHOLDER__FORMATS:
				return getFormats();
			case EnterprisePackage.STAKEHOLDER__CHANNELS:
				return getChannels();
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
			case EnterprisePackage.STAKEHOLDER__CATALOG:
				setCatalog((EnterpriseCatalog)newValue);
				return;
			case EnterprisePackage.STAKEHOLDER__CONCERNS:
				getConcerns().clear();
				getConcerns().addAll((Collection<? extends Concern>)newValue);
				return;
			case EnterprisePackage.STAKEHOLDER__FORMATS:
				getFormats().clear();
				getFormats().addAll((Collection<? extends Format>)newValue);
				return;
			case EnterprisePackage.STAKEHOLDER__CHANNELS:
				getChannels().clear();
				getChannels().addAll((Collection<? extends Channel>)newValue);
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
			case EnterprisePackage.STAKEHOLDER__CATALOG:
				setCatalog((EnterpriseCatalog)null);
				return;
			case EnterprisePackage.STAKEHOLDER__CONCERNS:
				getConcerns().clear();
				return;
			case EnterprisePackage.STAKEHOLDER__FORMATS:
				getFormats().clear();
				return;
			case EnterprisePackage.STAKEHOLDER__CHANNELS:
				getChannels().clear();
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
			case EnterprisePackage.STAKEHOLDER__CATALOG:
				return basicGetCatalog() != null;
			case EnterprisePackage.STAKEHOLDER__CONCERNS:
				return !getConcerns().isEmpty();
			case EnterprisePackage.STAKEHOLDER__FORMATS:
				return !getFormats().isEmpty();
			case EnterprisePackage.STAKEHOLDER__CHANNELS:
				return !getChannels().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //StakeholderImpl
