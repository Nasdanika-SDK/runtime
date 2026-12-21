/**
 */
package org.example.policy.impl;

import java.util.Collection;
import java.util.LinkedHashSet;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EcoreEList.UnmodifiableEList;

import org.eclipse.emf.ecore.util.InternalEList;

import org.example.policy.Policy;
import org.example.policy.PolicyPackage;
import org.example.policy.Rule;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.kind.AbstractKind;
import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;
import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage.Literals;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;
import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;

import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.seal.EncryptedFeature;
import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;
import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;
import org.nasdanika.sdk.runtime.models.core.seal.Signature;
import org.nasdanika.sdk.runtime.models.core.seal.VariantFeature;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Policy</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getReviewMonths <em>Review Months</em>}</li>
 *   <li>{@link org.example.policy.impl.PolicyImpl#getRules <em>Rules</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PolicyImpl extends NamedElementImpl implements Policy {
	/**
	 * The default value of the '{@link #getReviewMonths() <em>Review Months</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getReviewMonths()
	 * @generated
	 * @ordered
	 */
	protected static final int REVIEW_MONTHS_EDEFAULT = 0;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PolicyImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PolicyPackage.Literals.POLICY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(PolicyPackage.POLICY__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(PolicyPackage.POLICY__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(PolicyPackage.POLICY__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(PolicyPackage.POLICY__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(PolicyPackage.POLICY__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(PolicyPackage.POLICY__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(PolicyPackage.POLICY__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(PolicyPackage.POLICY__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(PolicyPackage.POLICY__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(PolicyPackage.POLICY__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Stage> getCurrent() {
		UnmodifiableEList<Stage> _xblockexpression = null;
		{
			final LinkedHashSet<Stage> stages = new LinkedHashSet<Stage>();
			EList<Sojourn> _sojourns = this.getSojourns();
			for (final Sojourn sojourn : _sojourns) {
				if (((sojourn.getEnd() == null) && (sojourn.getStage() != null))) {
					stages.add(sojourn.getStage());
				}
			}
			int _size = stages.size();
			Object[] _array = stages.toArray();
			_xblockexpression = new UnmodifiableEList<Stage>(((InternalEObject) this), Literals.STAGED__CURRENT, _size, _array);
		}
		return _xblockexpression;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getReviewMonths() {
		return (Integer)eDynamicGet(PolicyPackage.POLICY__REVIEW_MONTHS, PolicyPackage.Literals.POLICY__REVIEW_MONTHS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setReviewMonths(int newReviewMonths) {
		eDynamicSet(PolicyPackage.POLICY__REVIEW_MONTHS, PolicyPackage.Literals.POLICY__REVIEW_MONTHS, newReviewMonths);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Rule> getRules() {
		return (EList<Rule>)eDynamicGet(PolicyPackage.POLICY__RULES, PolicyPackage.Literals.POLICY__RULES, true, true);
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
			case PolicyPackage.POLICY__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case PolicyPackage.POLICY__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case PolicyPackage.POLICY__RULES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRules()).basicAdd(otherEnd, msgs);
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
			case PolicyPackage.POLICY__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case PolicyPackage.POLICY__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case PolicyPackage.POLICY__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case PolicyPackage.POLICY__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case PolicyPackage.POLICY__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case PolicyPackage.POLICY__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case PolicyPackage.POLICY__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case PolicyPackage.POLICY__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case PolicyPackage.POLICY__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case PolicyPackage.POLICY__RULES:
				return ((InternalEList<?>)getRules()).basicRemove(otherEnd, msgs);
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
			case PolicyPackage.POLICY__RELATIONSHIPS:
				return getRelationships();
			case PolicyPackage.POLICY__OCCUPANCIES:
				return getOccupancies();
			case PolicyPackage.POLICY__KINDS:
				return getKinds();
			case PolicyPackage.POLICY__ROLES:
				return getRoles();
			case PolicyPackage.POLICY__ACCESS_CONTROL:
				return getAccessControl();
			case PolicyPackage.POLICY__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case PolicyPackage.POLICY__VARIANT_FEATURES:
				return getVariantFeatures();
			case PolicyPackage.POLICY__SIGNATURES:
				return getSignatures();
			case PolicyPackage.POLICY__LIFECYCLES:
				return getLifecycles();
			case PolicyPackage.POLICY__SOJOURNS:
				return getSojourns();
			case PolicyPackage.POLICY__CURRENT:
				return getCurrent();
			case PolicyPackage.POLICY__REVIEW_MONTHS:
				return getReviewMonths();
			case PolicyPackage.POLICY__RULES:
				return getRules();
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
			case PolicyPackage.POLICY__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case PolicyPackage.POLICY__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case PolicyPackage.POLICY__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case PolicyPackage.POLICY__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case PolicyPackage.POLICY__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case PolicyPackage.POLICY__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case PolicyPackage.POLICY__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case PolicyPackage.POLICY__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case PolicyPackage.POLICY__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case PolicyPackage.POLICY__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case PolicyPackage.POLICY__REVIEW_MONTHS:
				setReviewMonths((Integer)newValue);
				return;
			case PolicyPackage.POLICY__RULES:
				getRules().clear();
				getRules().addAll((Collection<? extends Rule>)newValue);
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
			case PolicyPackage.POLICY__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case PolicyPackage.POLICY__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case PolicyPackage.POLICY__KINDS:
				getKinds().clear();
				return;
			case PolicyPackage.POLICY__ROLES:
				getRoles().clear();
				return;
			case PolicyPackage.POLICY__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case PolicyPackage.POLICY__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case PolicyPackage.POLICY__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case PolicyPackage.POLICY__SIGNATURES:
				getSignatures().clear();
				return;
			case PolicyPackage.POLICY__LIFECYCLES:
				getLifecycles().clear();
				return;
			case PolicyPackage.POLICY__SOJOURNS:
				getSojourns().clear();
				return;
			case PolicyPackage.POLICY__REVIEW_MONTHS:
				setReviewMonths(REVIEW_MONTHS_EDEFAULT);
				return;
			case PolicyPackage.POLICY__RULES:
				getRules().clear();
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
			case PolicyPackage.POLICY__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case PolicyPackage.POLICY__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case PolicyPackage.POLICY__KINDS:
				return !getKinds().isEmpty();
			case PolicyPackage.POLICY__ROLES:
				return !getRoles().isEmpty();
			case PolicyPackage.POLICY__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case PolicyPackage.POLICY__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case PolicyPackage.POLICY__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case PolicyPackage.POLICY__SIGNATURES:
				return !getSignatures().isEmpty();
			case PolicyPackage.POLICY__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case PolicyPackage.POLICY__SOJOURNS:
				return !getSojourns().isEmpty();
			case PolicyPackage.POLICY__CURRENT:
				return !getCurrent().isEmpty();
			case PolicyPackage.POLICY__REVIEW_MONTHS:
				return getReviewMonths() != REVIEW_MONTHS_EDEFAULT;
			case PolicyPackage.POLICY__RULES:
				return !getRules().isEmpty();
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
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case PolicyPackage.POLICY__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case PolicyPackage.POLICY__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case PolicyPackage.POLICY__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case PolicyPackage.POLICY__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case PolicyPackage.POLICY__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case PolicyPackage.POLICY__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case PolicyPackage.POLICY__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case PolicyPackage.POLICY__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case PolicyPackage.POLICY__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case PolicyPackage.POLICY__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case PolicyPackage.POLICY__CURRENT: return LifecyclePackage.STAGED__CURRENT;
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
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return PolicyPackage.POLICY__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return PolicyPackage.POLICY__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return PolicyPackage.POLICY__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return PolicyPackage.POLICY__ROLES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return PolicyPackage.POLICY__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return PolicyPackage.POLICY__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return PolicyPackage.POLICY__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return PolicyPackage.POLICY__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return PolicyPackage.POLICY__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return PolicyPackage.POLICY__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return PolicyPackage.POLICY__CURRENT;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //PolicyImpl
