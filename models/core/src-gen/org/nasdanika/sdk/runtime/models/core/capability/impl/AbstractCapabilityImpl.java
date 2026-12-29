/**
 */
package org.nasdanika.sdk.runtime.models.core.capability.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.capability.AbstractCapability;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityCatalog;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Abstract Capability</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.AbstractCapabilityImpl#getCatalog <em>Catalog</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class AbstractCapabilityImpl extends NamedElementImpl implements AbstractCapability {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AbstractCapabilityImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CapabilityPackage.Literals.ABSTRACT_CAPABILITY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CapabilityCatalog getCatalog() {
		return (CapabilityCatalog)eDynamicGet(CapabilityPackage.ABSTRACT_CAPABILITY__CATALOG, CapabilityPackage.Literals.ABSTRACT_CAPABILITY__CATALOG, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CapabilityCatalog basicGetCatalog() {
		return (CapabilityCatalog)eDynamicGet(CapabilityPackage.ABSTRACT_CAPABILITY__CATALOG, CapabilityPackage.Literals.ABSTRACT_CAPABILITY__CATALOG, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCatalog(CapabilityCatalog newCatalog, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newCatalog, CapabilityPackage.ABSTRACT_CAPABILITY__CATALOG, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCatalog(CapabilityCatalog newCatalog) {
		eDynamicSet(CapabilityPackage.ABSTRACT_CAPABILITY__CATALOG, CapabilityPackage.Literals.ABSTRACT_CAPABILITY__CATALOG, newCatalog);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case CapabilityPackage.ABSTRACT_CAPABILITY__CATALOG:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetCatalog((CapabilityCatalog)otherEnd, msgs);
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
			case CapabilityPackage.ABSTRACT_CAPABILITY__CATALOG:
				return basicSetCatalog(null, msgs);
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
			case CapabilityPackage.ABSTRACT_CAPABILITY__CATALOG:
				return eInternalContainer().eInverseRemove(this, CapabilityPackage.CAPABILITY_CATALOG__CAPABILITIES, CapabilityCatalog.class, msgs);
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
			case CapabilityPackage.ABSTRACT_CAPABILITY__CATALOG:
				if (resolve) return getCatalog();
				return basicGetCatalog();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case CapabilityPackage.ABSTRACT_CAPABILITY__CATALOG:
				setCatalog((CapabilityCatalog)newValue);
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
			case CapabilityPackage.ABSTRACT_CAPABILITY__CATALOG:
				setCatalog((CapabilityCatalog)null);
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
			case CapabilityPackage.ABSTRACT_CAPABILITY__CATALOG:
				return basicGetCatalog() != null;
		}
		return super.eIsSet(featureID);
	}

} //AbstractCapabilityImpl
