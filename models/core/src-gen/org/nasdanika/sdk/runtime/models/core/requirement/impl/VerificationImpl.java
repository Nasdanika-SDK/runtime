/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement.impl;

import java.time.LocalDate;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;
import org.nasdanika.sdk.runtime.models.core.requirement.Verification;
import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethod;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;

import org.nasdanika.sdk.runtime.models.core.seal.EncryptedFeature;
import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;
import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;
import org.nasdanika.sdk.runtime.models.core.seal.Signature;
import org.nasdanika.sdk.runtime.models.core.seal.VariantFeature;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Verification</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl#getMethod <em>Method</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl#getCriteria <em>Criteria</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl#getDate <em>Date</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl#getBy <em>By</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl#getPassed <em>Passed</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl#getEvidence <em>Evidence</em>}</li>
 * </ul>
 *
 * @generated
 */
public class VerificationImpl extends ModelElementImpl implements Verification {
	/**
	 * The default value of the '{@link #getDate() <em>Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDate()
	 * @generated
	 * @ordered
	 */
	protected static final LocalDate DATE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getPassed() <em>Passed</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPassed()
	 * @generated
	 * @ordered
	 */
	protected static final Boolean PASSED_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected VerificationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RequirementPackage.Literals.VERIFICATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(RequirementPackage.VERIFICATION__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(RequirementPackage.VERIFICATION__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(RequirementPackage.VERIFICATION__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(RequirementPackage.VERIFICATION__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VerificationMethod getMethod() {
		return (VerificationMethod)eDynamicGet(RequirementPackage.VERIFICATION__METHOD, RequirementPackage.Literals.VERIFICATION__METHOD, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VerificationMethod basicGetMethod() {
		return (VerificationMethod)eDynamicGet(RequirementPackage.VERIFICATION__METHOD, RequirementPackage.Literals.VERIFICATION__METHOD, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMethod(VerificationMethod newMethod) {
		eDynamicSet(RequirementPackage.VERIFICATION__METHOD, RequirementPackage.Literals.VERIFICATION__METHOD, newMethod);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AcceptanceCriterion> getCriteria() {
		return (EList<AcceptanceCriterion>)eDynamicGet(RequirementPackage.VERIFICATION__CRITERIA, RequirementPackage.Literals.VERIFICATION__CRITERIA, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalDate getDate() {
		return (LocalDate)eDynamicGet(RequirementPackage.VERIFICATION__DATE, RequirementPackage.Literals.VERIFICATION__DATE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDate(LocalDate newDate) {
		eDynamicSet(RequirementPackage.VERIFICATION__DATE, RequirementPackage.Literals.VERIFICATION__DATE, newDate);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractActor getBy() {
		return (AbstractActor)eDynamicGet(RequirementPackage.VERIFICATION__BY, RequirementPackage.Literals.VERIFICATION__BY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractActor basicGetBy() {
		return (AbstractActor)eDynamicGet(RequirementPackage.VERIFICATION__BY, RequirementPackage.Literals.VERIFICATION__BY, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBy(AbstractActor newBy) {
		eDynamicSet(RequirementPackage.VERIFICATION__BY, RequirementPackage.Literals.VERIFICATION__BY, newBy);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Boolean getPassed() {
		return (Boolean)eDynamicGet(RequirementPackage.VERIFICATION__PASSED, RequirementPackage.Literals.VERIFICATION__PASSED, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPassed(Boolean newPassed) {
		eDynamicSet(RequirementPackage.VERIFICATION__PASSED, RequirementPackage.Literals.VERIFICATION__PASSED, newPassed);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EObject> getEvidence() {
		return (EList<EObject>)eDynamicGet(RequirementPackage.VERIFICATION__EVIDENCE, RequirementPackage.Literals.VERIFICATION__EVIDENCE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case RequirementPackage.VERIFICATION__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case RequirementPackage.VERIFICATION__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case RequirementPackage.VERIFICATION__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case RequirementPackage.VERIFICATION__SIGNATURES:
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
			case RequirementPackage.VERIFICATION__ACCESS_CONTROL:
				return getAccessControl();
			case RequirementPackage.VERIFICATION__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case RequirementPackage.VERIFICATION__VARIANT_FEATURES:
				return getVariantFeatures();
			case RequirementPackage.VERIFICATION__SIGNATURES:
				return getSignatures();
			case RequirementPackage.VERIFICATION__METHOD:
				if (resolve) return getMethod();
				return basicGetMethod();
			case RequirementPackage.VERIFICATION__CRITERIA:
				return getCriteria();
			case RequirementPackage.VERIFICATION__DATE:
				return getDate();
			case RequirementPackage.VERIFICATION__BY:
				if (resolve) return getBy();
				return basicGetBy();
			case RequirementPackage.VERIFICATION__PASSED:
				return getPassed();
			case RequirementPackage.VERIFICATION__EVIDENCE:
				return getEvidence();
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
			case RequirementPackage.VERIFICATION__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case RequirementPackage.VERIFICATION__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case RequirementPackage.VERIFICATION__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case RequirementPackage.VERIFICATION__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case RequirementPackage.VERIFICATION__METHOD:
				setMethod((VerificationMethod)newValue);
				return;
			case RequirementPackage.VERIFICATION__CRITERIA:
				getCriteria().clear();
				getCriteria().addAll((Collection<? extends AcceptanceCriterion>)newValue);
				return;
			case RequirementPackage.VERIFICATION__DATE:
				setDate((LocalDate)newValue);
				return;
			case RequirementPackage.VERIFICATION__BY:
				setBy((AbstractActor)newValue);
				return;
			case RequirementPackage.VERIFICATION__PASSED:
				setPassed((Boolean)newValue);
				return;
			case RequirementPackage.VERIFICATION__EVIDENCE:
				getEvidence().clear();
				getEvidence().addAll((Collection<? extends EObject>)newValue);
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
			case RequirementPackage.VERIFICATION__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case RequirementPackage.VERIFICATION__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case RequirementPackage.VERIFICATION__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case RequirementPackage.VERIFICATION__SIGNATURES:
				getSignatures().clear();
				return;
			case RequirementPackage.VERIFICATION__METHOD:
				setMethod((VerificationMethod)null);
				return;
			case RequirementPackage.VERIFICATION__CRITERIA:
				getCriteria().clear();
				return;
			case RequirementPackage.VERIFICATION__DATE:
				setDate(DATE_EDEFAULT);
				return;
			case RequirementPackage.VERIFICATION__BY:
				setBy((AbstractActor)null);
				return;
			case RequirementPackage.VERIFICATION__PASSED:
				setPassed(PASSED_EDEFAULT);
				return;
			case RequirementPackage.VERIFICATION__EVIDENCE:
				getEvidence().clear();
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
			case RequirementPackage.VERIFICATION__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case RequirementPackage.VERIFICATION__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case RequirementPackage.VERIFICATION__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case RequirementPackage.VERIFICATION__SIGNATURES:
				return !getSignatures().isEmpty();
			case RequirementPackage.VERIFICATION__METHOD:
				return basicGetMethod() != null;
			case RequirementPackage.VERIFICATION__CRITERIA:
				return !getCriteria().isEmpty();
			case RequirementPackage.VERIFICATION__DATE:
				return DATE_EDEFAULT == null ? getDate() != null : !DATE_EDEFAULT.equals(getDate());
			case RequirementPackage.VERIFICATION__BY:
				return basicGetBy() != null;
			case RequirementPackage.VERIFICATION__PASSED:
				return PASSED_EDEFAULT == null ? getPassed() != null : !PASSED_EDEFAULT.equals(getPassed());
			case RequirementPackage.VERIFICATION__EVIDENCE:
				return !getEvidence().isEmpty();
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
				case RequirementPackage.VERIFICATION__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case RequirementPackage.VERIFICATION__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case RequirementPackage.VERIFICATION__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case RequirementPackage.VERIFICATION__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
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
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return RequirementPackage.VERIFICATION__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return RequirementPackage.VERIFICATION__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return RequirementPackage.VERIFICATION__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return RequirementPackage.VERIFICATION__SIGNATURES;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //VerificationImpl
