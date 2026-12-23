/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Abstract Source</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractSourceImpl#getCatalog <em>Catalog</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class AbstractSourceImpl extends NamedElementImpl implements AbstractSource {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AbstractSourceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AccountingPackage.Literals.ABSTRACT_SOURCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SourceCatalog getCatalog() {
		return (SourceCatalog)eDynamicGet(AccountingPackage.ABSTRACT_SOURCE__CATALOG, AccountingPackage.Literals.ABSTRACT_SOURCE__CATALOG, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SourceCatalog basicGetCatalog() {
		return (SourceCatalog)eDynamicGet(AccountingPackage.ABSTRACT_SOURCE__CATALOG, AccountingPackage.Literals.ABSTRACT_SOURCE__CATALOG, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCatalog(SourceCatalog newCatalog, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newCatalog, AccountingPackage.ABSTRACT_SOURCE__CATALOG, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCatalog(SourceCatalog newCatalog) {
		eDynamicSet(AccountingPackage.ABSTRACT_SOURCE__CATALOG, AccountingPackage.Literals.ABSTRACT_SOURCE__CATALOG, newCatalog);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case AccountingPackage.ABSTRACT_SOURCE__CATALOG:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetCatalog((SourceCatalog)otherEnd, msgs);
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
			case AccountingPackage.ABSTRACT_SOURCE__CATALOG:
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
			case AccountingPackage.ABSTRACT_SOURCE__CATALOG:
				return eInternalContainer().eInverseRemove(this, AccountingPackage.SOURCE_CATALOG__SOURCES, SourceCatalog.class, msgs);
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
			case AccountingPackage.ABSTRACT_SOURCE__CATALOG:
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
			case AccountingPackage.ABSTRACT_SOURCE__CATALOG:
				setCatalog((SourceCatalog)newValue);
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
			case AccountingPackage.ABSTRACT_SOURCE__CATALOG:
				setCatalog((SourceCatalog)null);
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
			case AccountingPackage.ABSTRACT_SOURCE__CATALOG:
				return basicGetCatalog() != null;
		}
		return super.eIsSet(featureID);
	}

} //AbstractSourceImpl
