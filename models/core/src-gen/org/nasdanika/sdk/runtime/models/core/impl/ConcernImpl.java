/**
 */
package org.nasdanika.sdk.runtime.models.core.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.LinkedHashSet;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EcoreEList.UnmodifiableEList;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.Concern;
import org.nasdanika.sdk.runtime.models.core.CorePackage;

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

import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;
import org.nasdanika.sdk.runtime.models.core.requirement.Verifiable;
import org.nasdanika.sdk.runtime.models.core.requirement.Verification;

import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.seal.EncryptedFeature;
import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;
import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;
import org.nasdanika.sdk.runtime.models.core.seal.Signature;
import org.nasdanika.sdk.runtime.models.core.seal.VariantFeature;

import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Work;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Concern</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getVerifications <em>Verifications</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ConcernImpl#getWork <em>Work</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ConcernImpl extends org.nasdanika.sdk.runtime.models.core.enterprise.impl.ConcernImpl implements Concern {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ConcernImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CorePackage.Literals.CONCERN;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(CorePackage.CONCERN__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(CorePackage.CONCERN__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(CorePackage.CONCERN__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(CorePackage.CONCERN__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(CorePackage.CONCERN__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(CorePackage.CONCERN__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(CorePackage.CONCERN__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(CorePackage.CONCERN__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(CorePackage.CONCERN__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
	@SuppressWarnings("unchecked")
	public EList<Verification> getVerifications() {
		return (EList<Verification>)eDynamicGet(CorePackage.CONCERN__VERIFICATIONS, RequirementPackage.Literals.VERIFIABLE__VERIFICATIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(CorePackage.CONCERN__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Work> getAllWork() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getAllWork(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Boolean getVerdict() {
		return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getVerdict(this);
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
			case CorePackage.CONCERN__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case CorePackage.CONCERN__WORK:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getWork()).basicAdd(otherEnd, msgs);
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
			case CorePackage.CONCERN__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case CorePackage.CONCERN__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case CorePackage.CONCERN__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case CorePackage.CONCERN__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case CorePackage.CONCERN__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case CorePackage.CONCERN__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case CorePackage.CONCERN__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case CorePackage.CONCERN__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case CorePackage.CONCERN__VERIFICATIONS:
				return ((InternalEList<?>)getVerifications()).basicRemove(otherEnd, msgs);
			case CorePackage.CONCERN__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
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
			case CorePackage.CONCERN__KINDS:
				return getKinds();
			case CorePackage.CONCERN__ROLES:
				return getRoles();
			case CorePackage.CONCERN__OCCUPANCIES:
				return getOccupancies();
			case CorePackage.CONCERN__ACCESS_CONTROL:
				return getAccessControl();
			case CorePackage.CONCERN__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case CorePackage.CONCERN__VARIANT_FEATURES:
				return getVariantFeatures();
			case CorePackage.CONCERN__SIGNATURES:
				return getSignatures();
			case CorePackage.CONCERN__LIFECYCLES:
				return getLifecycles();
			case CorePackage.CONCERN__SOJOURNS:
				return getSojourns();
			case CorePackage.CONCERN__CURRENT:
				return getCurrent();
			case CorePackage.CONCERN__VERIFICATIONS:
				return getVerifications();
			case CorePackage.CONCERN__WORK:
				return getWork();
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
			case CorePackage.CONCERN__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case CorePackage.CONCERN__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case CorePackage.CONCERN__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case CorePackage.CONCERN__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case CorePackage.CONCERN__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case CorePackage.CONCERN__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case CorePackage.CONCERN__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case CorePackage.CONCERN__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case CorePackage.CONCERN__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case CorePackage.CONCERN__VERIFICATIONS:
				getVerifications().clear();
				getVerifications().addAll((Collection<? extends Verification>)newValue);
				return;
			case CorePackage.CONCERN__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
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
			case CorePackage.CONCERN__KINDS:
				getKinds().clear();
				return;
			case CorePackage.CONCERN__ROLES:
				getRoles().clear();
				return;
			case CorePackage.CONCERN__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case CorePackage.CONCERN__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case CorePackage.CONCERN__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case CorePackage.CONCERN__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case CorePackage.CONCERN__SIGNATURES:
				getSignatures().clear();
				return;
			case CorePackage.CONCERN__LIFECYCLES:
				getLifecycles().clear();
				return;
			case CorePackage.CONCERN__SOJOURNS:
				getSojourns().clear();
				return;
			case CorePackage.CONCERN__VERIFICATIONS:
				getVerifications().clear();
				return;
			case CorePackage.CONCERN__WORK:
				getWork().clear();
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
			case CorePackage.CONCERN__KINDS:
				return !getKinds().isEmpty();
			case CorePackage.CONCERN__ROLES:
				return !getRoles().isEmpty();
			case CorePackage.CONCERN__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case CorePackage.CONCERN__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case CorePackage.CONCERN__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case CorePackage.CONCERN__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case CorePackage.CONCERN__SIGNATURES:
				return !getSignatures().isEmpty();
			case CorePackage.CONCERN__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case CorePackage.CONCERN__SOJOURNS:
				return !getSojourns().isEmpty();
			case CorePackage.CONCERN__CURRENT:
				return !getCurrent().isEmpty();
			case CorePackage.CONCERN__VERIFICATIONS:
				return !getVerifications().isEmpty();
			case CorePackage.CONCERN__WORK:
				return !getWork().isEmpty();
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
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case CorePackage.CONCERN__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case CorePackage.CONCERN__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case CorePackage.CONCERN__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case CorePackage.CONCERN__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case CorePackage.CONCERN__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case CorePackage.CONCERN__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case CorePackage.CONCERN__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case CorePackage.CONCERN__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case CorePackage.CONCERN__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case CorePackage.CONCERN__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Verifiable.class) {
			switch (derivedFeatureID) {
				case CorePackage.CONCERN__VERIFICATIONS: return RequirementPackage.VERIFIABLE__VERIFICATIONS;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case CorePackage.CONCERN__WORK: return WorkPackage.WORKABLE__WORK;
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
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return CorePackage.CONCERN__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return CorePackage.CONCERN__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return CorePackage.CONCERN__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return CorePackage.CONCERN__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return CorePackage.CONCERN__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return CorePackage.CONCERN__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return CorePackage.CONCERN__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return CorePackage.CONCERN__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return CorePackage.CONCERN__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return CorePackage.CONCERN__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Verifiable.class) {
			switch (baseFeatureID) {
				case RequirementPackage.VERIFIABLE__VERIFICATIONS: return CorePackage.CONCERN__VERIFICATIONS;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return CorePackage.CONCERN__WORK;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedOperationID(int baseOperationID, Class<?> baseClass) {
		if (baseClass == Kinded.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Verifiable.class) {
			switch (baseOperationID) {
				case RequirementPackage.VERIFIABLE___GET_VERDICT: return CorePackage.CONCERN___GET_VERDICT;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return CorePackage.CONCERN___GET_ALL_WORK;
				default: return -1;
			}
		}
		return super.eDerivedOperationID(baseOperationID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case CorePackage.CONCERN___GET_ALL_WORK:
				return getAllWork();
			case CorePackage.CONCERN___GET_VERDICT:
				return getVerdict();
		}
		return super.eInvoke(operationID, arguments);
	}

} //ConcernImpl
