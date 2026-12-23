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

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Transition;

import org.nasdanika.sdk.runtime.models.core.seal.EncryptedFeature;
import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;
import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;
import org.nasdanika.sdk.runtime.models.core.seal.Signature;
import org.nasdanika.sdk.runtime.models.core.seal.VariantFeature;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Lifecycle</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.LifecycleImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.LifecycleImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.LifecycleImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.LifecycleImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.LifecycleImpl#getStages <em>Stages</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.LifecycleImpl#getTransitions <em>Transitions</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.LifecycleImpl#getInitial <em>Initial</em>}</li>
 * </ul>
 *
 * @generated
 */
public class LifecycleImpl extends NamedElementImpl implements Lifecycle {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected LifecycleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LifecyclePackage.Literals.LIFECYCLE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(LifecyclePackage.LIFECYCLE__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(LifecyclePackage.LIFECYCLE__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(LifecyclePackage.LIFECYCLE__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(LifecyclePackage.LIFECYCLE__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Stage> getStages() {
		return (EList<Stage>)eDynamicGet(LifecyclePackage.LIFECYCLE__STAGES, LifecyclePackage.Literals.LIFECYCLE__STAGES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Transition> getTransitions() {
		return (EList<Transition>)eDynamicGet(LifecyclePackage.LIFECYCLE__TRANSITIONS, LifecyclePackage.Literals.LIFECYCLE__TRANSITIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Stage> getInitial() {
		return (EList<Stage>)eDynamicGet(LifecyclePackage.LIFECYCLE__INITIAL, LifecyclePackage.Literals.LIFECYCLE__INITIAL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case LifecyclePackage.LIFECYCLE__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.LIFECYCLE__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.LIFECYCLE__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.LIFECYCLE__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.LIFECYCLE__STAGES:
				return ((InternalEList<?>)getStages()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.LIFECYCLE__TRANSITIONS:
				return ((InternalEList<?>)getTransitions()).basicRemove(otherEnd, msgs);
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
			case LifecyclePackage.LIFECYCLE__ACCESS_CONTROL:
				return getAccessControl();
			case LifecyclePackage.LIFECYCLE__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case LifecyclePackage.LIFECYCLE__VARIANT_FEATURES:
				return getVariantFeatures();
			case LifecyclePackage.LIFECYCLE__SIGNATURES:
				return getSignatures();
			case LifecyclePackage.LIFECYCLE__STAGES:
				return getStages();
			case LifecyclePackage.LIFECYCLE__TRANSITIONS:
				return getTransitions();
			case LifecyclePackage.LIFECYCLE__INITIAL:
				return getInitial();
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
			case LifecyclePackage.LIFECYCLE__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case LifecyclePackage.LIFECYCLE__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case LifecyclePackage.LIFECYCLE__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case LifecyclePackage.LIFECYCLE__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case LifecyclePackage.LIFECYCLE__STAGES:
				getStages().clear();
				getStages().addAll((Collection<? extends Stage>)newValue);
				return;
			case LifecyclePackage.LIFECYCLE__TRANSITIONS:
				getTransitions().clear();
				getTransitions().addAll((Collection<? extends Transition>)newValue);
				return;
			case LifecyclePackage.LIFECYCLE__INITIAL:
				getInitial().clear();
				getInitial().addAll((Collection<? extends Stage>)newValue);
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
			case LifecyclePackage.LIFECYCLE__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case LifecyclePackage.LIFECYCLE__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case LifecyclePackage.LIFECYCLE__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case LifecyclePackage.LIFECYCLE__SIGNATURES:
				getSignatures().clear();
				return;
			case LifecyclePackage.LIFECYCLE__STAGES:
				getStages().clear();
				return;
			case LifecyclePackage.LIFECYCLE__TRANSITIONS:
				getTransitions().clear();
				return;
			case LifecyclePackage.LIFECYCLE__INITIAL:
				getInitial().clear();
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
			case LifecyclePackage.LIFECYCLE__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case LifecyclePackage.LIFECYCLE__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case LifecyclePackage.LIFECYCLE__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case LifecyclePackage.LIFECYCLE__SIGNATURES:
				return !getSignatures().isEmpty();
			case LifecyclePackage.LIFECYCLE__STAGES:
				return !getStages().isEmpty();
			case LifecyclePackage.LIFECYCLE__TRANSITIONS:
				return !getTransitions().isEmpty();
			case LifecyclePackage.LIFECYCLE__INITIAL:
				return !getInitial().isEmpty();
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
				case LifecyclePackage.LIFECYCLE__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case LifecyclePackage.LIFECYCLE__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case LifecyclePackage.LIFECYCLE__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case LifecyclePackage.LIFECYCLE__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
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
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return LifecyclePackage.LIFECYCLE__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return LifecyclePackage.LIFECYCLE__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return LifecyclePackage.LIFECYCLE__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return LifecyclePackage.LIFECYCLE__SIGNATURES;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //LifecycleImpl
