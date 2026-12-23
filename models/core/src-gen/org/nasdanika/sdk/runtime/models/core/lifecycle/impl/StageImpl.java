/**
 */
package org.nasdanika.sdk.runtime.models.core.lifecycle.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;

import org.nasdanika.sdk.runtime.models.core.seal.EncryptedFeature;
import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;
import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;
import org.nasdanika.sdk.runtime.models.core.seal.Signature;
import org.nasdanika.sdk.runtime.models.core.seal.VariantFeature;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Stage</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.StageImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.StageImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.StageImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.StageImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.StageImpl#getChildren <em>Children</em>}</li>
 * </ul>
 *
 * @generated
 */
public class StageImpl extends NamedElementImpl implements Stage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected StageImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LifecyclePackage.Literals.STAGE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(LifecyclePackage.STAGE__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(LifecyclePackage.STAGE__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(LifecyclePackage.STAGE__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(LifecyclePackage.STAGE__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Stage> getChildren() {
		return (EList<Stage>)eDynamicGet(LifecyclePackage.STAGE__CHILDREN, LifecyclePackage.Literals.STAGE__CHILDREN, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case LifecyclePackage.STAGE__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.STAGE__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.STAGE__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.STAGE__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.STAGE__CHILDREN:
				return ((InternalEList<?>)getChildren()).basicRemove(otherEnd, msgs);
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
			case LifecyclePackage.STAGE__ACCESS_CONTROL:
				return getAccessControl();
			case LifecyclePackage.STAGE__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case LifecyclePackage.STAGE__VARIANT_FEATURES:
				return getVariantFeatures();
			case LifecyclePackage.STAGE__SIGNATURES:
				return getSignatures();
			case LifecyclePackage.STAGE__CHILDREN:
				return getChildren();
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
			case LifecyclePackage.STAGE__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case LifecyclePackage.STAGE__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case LifecyclePackage.STAGE__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case LifecyclePackage.STAGE__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case LifecyclePackage.STAGE__CHILDREN:
				getChildren().clear();
				getChildren().addAll((Collection<? extends Stage>)newValue);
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
			case LifecyclePackage.STAGE__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case LifecyclePackage.STAGE__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case LifecyclePackage.STAGE__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case LifecyclePackage.STAGE__SIGNATURES:
				getSignatures().clear();
				return;
			case LifecyclePackage.STAGE__CHILDREN:
				getChildren().clear();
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
			case LifecyclePackage.STAGE__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case LifecyclePackage.STAGE__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case LifecyclePackage.STAGE__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case LifecyclePackage.STAGE__SIGNATURES:
				return !getSignatures().isEmpty();
			case LifecyclePackage.STAGE__CHILDREN:
				return !getChildren().isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case LifecyclePackage.STAGE__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case LifecyclePackage.STAGE__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case LifecyclePackage.STAGE__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case LifecyclePackage.STAGE__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return LifecyclePackage.STAGE__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return LifecyclePackage.STAGE__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return LifecyclePackage.STAGE__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return LifecyclePackage.STAGE__SIGNATURES;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //StageImpl
