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
import org.nasdanika.sdk.runtime.models.core.lifecycle.Transition;

import org.nasdanika.sdk.runtime.models.core.seal.EncryptedFeature;
import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;
import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;
import org.nasdanika.sdk.runtime.models.core.seal.Signature;
import org.nasdanika.sdk.runtime.models.core.seal.VariantFeature;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Transition</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.TransitionImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.TransitionImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.TransitionImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.TransitionImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.TransitionImpl#getFrom <em>From</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.TransitionImpl#getTo <em>To</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.impl.TransitionImpl#getGuard <em>Guard</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TransitionImpl extends NamedElementImpl implements Transition {
	/**
	 * The default value of the '{@link #getGuard() <em>Guard</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGuard()
	 * @generated
	 * @ordered
	 */
	protected static final String GUARD_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TransitionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LifecyclePackage.Literals.TRANSITION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(LifecyclePackage.TRANSITION__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(LifecyclePackage.TRANSITION__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(LifecyclePackage.TRANSITION__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(LifecyclePackage.TRANSITION__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Stage> getFrom() {
		return (EList<Stage>)eDynamicGet(LifecyclePackage.TRANSITION__FROM, LifecyclePackage.Literals.TRANSITION__FROM, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Stage getTo() {
		return (Stage)eDynamicGet(LifecyclePackage.TRANSITION__TO, LifecyclePackage.Literals.TRANSITION__TO, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Stage basicGetTo() {
		return (Stage)eDynamicGet(LifecyclePackage.TRANSITION__TO, LifecyclePackage.Literals.TRANSITION__TO, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTo(Stage newTo) {
		eDynamicSet(LifecyclePackage.TRANSITION__TO, LifecyclePackage.Literals.TRANSITION__TO, newTo);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getGuard() {
		return (String)eDynamicGet(LifecyclePackage.TRANSITION__GUARD, LifecyclePackage.Literals.TRANSITION__GUARD, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setGuard(String newGuard) {
		eDynamicSet(LifecyclePackage.TRANSITION__GUARD, LifecyclePackage.Literals.TRANSITION__GUARD, newGuard);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case LifecyclePackage.TRANSITION__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.TRANSITION__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.TRANSITION__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case LifecyclePackage.TRANSITION__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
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
			case LifecyclePackage.TRANSITION__ACCESS_CONTROL:
				return getAccessControl();
			case LifecyclePackage.TRANSITION__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case LifecyclePackage.TRANSITION__VARIANT_FEATURES:
				return getVariantFeatures();
			case LifecyclePackage.TRANSITION__SIGNATURES:
				return getSignatures();
			case LifecyclePackage.TRANSITION__FROM:
				return getFrom();
			case LifecyclePackage.TRANSITION__TO:
				if (resolve) return getTo();
				return basicGetTo();
			case LifecyclePackage.TRANSITION__GUARD:
				return getGuard();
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
			case LifecyclePackage.TRANSITION__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case LifecyclePackage.TRANSITION__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case LifecyclePackage.TRANSITION__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case LifecyclePackage.TRANSITION__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case LifecyclePackage.TRANSITION__FROM:
				getFrom().clear();
				getFrom().addAll((Collection<? extends Stage>)newValue);
				return;
			case LifecyclePackage.TRANSITION__TO:
				setTo((Stage)newValue);
				return;
			case LifecyclePackage.TRANSITION__GUARD:
				setGuard((String)newValue);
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
			case LifecyclePackage.TRANSITION__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case LifecyclePackage.TRANSITION__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case LifecyclePackage.TRANSITION__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case LifecyclePackage.TRANSITION__SIGNATURES:
				getSignatures().clear();
				return;
			case LifecyclePackage.TRANSITION__FROM:
				getFrom().clear();
				return;
			case LifecyclePackage.TRANSITION__TO:
				setTo((Stage)null);
				return;
			case LifecyclePackage.TRANSITION__GUARD:
				setGuard(GUARD_EDEFAULT);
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
			case LifecyclePackage.TRANSITION__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case LifecyclePackage.TRANSITION__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case LifecyclePackage.TRANSITION__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case LifecyclePackage.TRANSITION__SIGNATURES:
				return !getSignatures().isEmpty();
			case LifecyclePackage.TRANSITION__FROM:
				return !getFrom().isEmpty();
			case LifecyclePackage.TRANSITION__TO:
				return basicGetTo() != null;
			case LifecyclePackage.TRANSITION__GUARD:
				return GUARD_EDEFAULT == null ? getGuard() != null : !GUARD_EDEFAULT.equals(getGuard());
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
				case LifecyclePackage.TRANSITION__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case LifecyclePackage.TRANSITION__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case LifecyclePackage.TRANSITION__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case LifecyclePackage.TRANSITION__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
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
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return LifecyclePackage.TRANSITION__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return LifecyclePackage.TRANSITION__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return LifecyclePackage.TRANSITION__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return LifecyclePackage.TRANSITION__SIGNATURES;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //TransitionImpl
