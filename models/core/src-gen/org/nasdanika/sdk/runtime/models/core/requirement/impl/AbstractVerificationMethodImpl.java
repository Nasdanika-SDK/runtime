/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;
import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Abstract Verification Method</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractVerificationMethodImpl#getCatalog <em>Catalog</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class AbstractVerificationMethodImpl extends NamedElementImpl implements AbstractVerificationMethod {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AbstractVerificationMethodImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RequirementPackage.Literals.ABSTRACT_VERIFICATION_METHOD;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VerificationMethodCatalog getCatalog() {
		return (VerificationMethodCatalog)eDynamicGet(RequirementPackage.ABSTRACT_VERIFICATION_METHOD__CATALOG, RequirementPackage.Literals.ABSTRACT_VERIFICATION_METHOD__CATALOG, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VerificationMethodCatalog basicGetCatalog() {
		return (VerificationMethodCatalog)eDynamicGet(RequirementPackage.ABSTRACT_VERIFICATION_METHOD__CATALOG, RequirementPackage.Literals.ABSTRACT_VERIFICATION_METHOD__CATALOG, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCatalog(VerificationMethodCatalog newCatalog, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newCatalog, RequirementPackage.ABSTRACT_VERIFICATION_METHOD__CATALOG, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCatalog(VerificationMethodCatalog newCatalog) {
		eDynamicSet(RequirementPackage.ABSTRACT_VERIFICATION_METHOD__CATALOG, RequirementPackage.Literals.ABSTRACT_VERIFICATION_METHOD__CATALOG, newCatalog);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case RequirementPackage.ABSTRACT_VERIFICATION_METHOD__CATALOG:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetCatalog((VerificationMethodCatalog)otherEnd, msgs);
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
			case RequirementPackage.ABSTRACT_VERIFICATION_METHOD__CATALOG:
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
			case RequirementPackage.ABSTRACT_VERIFICATION_METHOD__CATALOG:
				return eInternalContainer().eInverseRemove(this, RequirementPackage.VERIFICATION_METHOD_CATALOG__METHODS, VerificationMethodCatalog.class, msgs);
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
			case RequirementPackage.ABSTRACT_VERIFICATION_METHOD__CATALOG:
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
			case RequirementPackage.ABSTRACT_VERIFICATION_METHOD__CATALOG:
				setCatalog((VerificationMethodCatalog)newValue);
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
			case RequirementPackage.ABSTRACT_VERIFICATION_METHOD__CATALOG:
				setCatalog((VerificationMethodCatalog)null);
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
			case RequirementPackage.ABSTRACT_VERIFICATION_METHOD__CATALOG:
				return basicGetCatalog() != null;
		}
		return super.eIsSet(featureID);
	}

} //AbstractVerificationMethodImpl
