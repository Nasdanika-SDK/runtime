/**
 */
package org.nasdanika.sdk.runtime.models.meta.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.meta.AbstractPackage;
import org.nasdanika.sdk.runtime.models.meta.MetaPackage;
import org.nasdanika.sdk.runtime.models.meta.PackageCatalog;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Abstract Package</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.AbstractPackageImpl#getPackageCatalog <em>Package Catalog</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class AbstractPackageImpl extends ModelElementImpl implements AbstractPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AbstractPackageImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MetaPackage.Literals.ABSTRACT_PACKAGE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PackageCatalog getPackageCatalog() {
		return (PackageCatalog)eDynamicGet(MetaPackage.ABSTRACT_PACKAGE__PACKAGE_CATALOG, MetaPackage.Literals.ABSTRACT_PACKAGE__PACKAGE_CATALOG, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PackageCatalog basicGetPackageCatalog() {
		return (PackageCatalog)eDynamicGet(MetaPackage.ABSTRACT_PACKAGE__PACKAGE_CATALOG, MetaPackage.Literals.ABSTRACT_PACKAGE__PACKAGE_CATALOG, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetPackageCatalog(PackageCatalog newPackageCatalog, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newPackageCatalog, MetaPackage.ABSTRACT_PACKAGE__PACKAGE_CATALOG, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPackageCatalog(PackageCatalog newPackageCatalog) {
		eDynamicSet(MetaPackage.ABSTRACT_PACKAGE__PACKAGE_CATALOG, MetaPackage.Literals.ABSTRACT_PACKAGE__PACKAGE_CATALOG, newPackageCatalog);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MetaPackage.ABSTRACT_PACKAGE__PACKAGE_CATALOG:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetPackageCatalog((PackageCatalog)otherEnd, msgs);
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
			case MetaPackage.ABSTRACT_PACKAGE__PACKAGE_CATALOG:
				return basicSetPackageCatalog(null, msgs);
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
			case MetaPackage.ABSTRACT_PACKAGE__PACKAGE_CATALOG:
				return eInternalContainer().eInverseRemove(this, MetaPackage.PACKAGE_CATALOG__PACKAGES, PackageCatalog.class, msgs);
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
			case MetaPackage.ABSTRACT_PACKAGE__PACKAGE_CATALOG:
				if (resolve) return getPackageCatalog();
				return basicGetPackageCatalog();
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
			case MetaPackage.ABSTRACT_PACKAGE__PACKAGE_CATALOG:
				setPackageCatalog((PackageCatalog)newValue);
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
			case MetaPackage.ABSTRACT_PACKAGE__PACKAGE_CATALOG:
				setPackageCatalog((PackageCatalog)null);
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
			case MetaPackage.ABSTRACT_PACKAGE__PACKAGE_CATALOG:
				return basicGetPackageCatalog() != null;
		}
		return super.eIsSet(featureID);
	}

} //AbstractPackageImpl
