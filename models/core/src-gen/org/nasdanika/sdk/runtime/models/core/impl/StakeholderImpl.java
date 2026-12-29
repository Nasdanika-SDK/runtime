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

import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.Stakeholder;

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

import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Work;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Stakeholder</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.StakeholderImpl#getWork <em>Work</em>}</li>
 * </ul>
 *
 * @generated
 */
public class StakeholderImpl extends org.nasdanika.sdk.runtime.models.core.enterprise.impl.StakeholderImpl implements Stakeholder {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected StakeholderImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CorePackage.Literals.STAKEHOLDER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(CorePackage.STAKEHOLDER__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(CorePackage.STAKEHOLDER__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(CorePackage.STAKEHOLDER__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(CorePackage.STAKEHOLDER__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(CorePackage.STAKEHOLDER__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(CorePackage.STAKEHOLDER__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(CorePackage.STAKEHOLDER__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(CorePackage.STAKEHOLDER__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(CorePackage.STAKEHOLDER__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(CorePackage.STAKEHOLDER__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(CorePackage.STAKEHOLDER__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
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
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case CorePackage.STAKEHOLDER__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case CorePackage.STAKEHOLDER__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case CorePackage.STAKEHOLDER__WORK:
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
			case CorePackage.STAKEHOLDER__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case CorePackage.STAKEHOLDER__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case CorePackage.STAKEHOLDER__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case CorePackage.STAKEHOLDER__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case CorePackage.STAKEHOLDER__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case CorePackage.STAKEHOLDER__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case CorePackage.STAKEHOLDER__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case CorePackage.STAKEHOLDER__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case CorePackage.STAKEHOLDER__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case CorePackage.STAKEHOLDER__WORK:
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
			case CorePackage.STAKEHOLDER__KINDS:
				return getKinds();
			case CorePackage.STAKEHOLDER__RELATIONSHIPS:
				return getRelationships();
			case CorePackage.STAKEHOLDER__ROLES:
				return getRoles();
			case CorePackage.STAKEHOLDER__OCCUPANCIES:
				return getOccupancies();
			case CorePackage.STAKEHOLDER__ACCESS_CONTROL:
				return getAccessControl();
			case CorePackage.STAKEHOLDER__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case CorePackage.STAKEHOLDER__VARIANT_FEATURES:
				return getVariantFeatures();
			case CorePackage.STAKEHOLDER__SIGNATURES:
				return getSignatures();
			case CorePackage.STAKEHOLDER__LIFECYCLES:
				return getLifecycles();
			case CorePackage.STAKEHOLDER__SOJOURNS:
				return getSojourns();
			case CorePackage.STAKEHOLDER__CURRENT:
				return getCurrent();
			case CorePackage.STAKEHOLDER__WORK:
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
			case CorePackage.STAKEHOLDER__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case CorePackage.STAKEHOLDER__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case CorePackage.STAKEHOLDER__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case CorePackage.STAKEHOLDER__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case CorePackage.STAKEHOLDER__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case CorePackage.STAKEHOLDER__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case CorePackage.STAKEHOLDER__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case CorePackage.STAKEHOLDER__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case CorePackage.STAKEHOLDER__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case CorePackage.STAKEHOLDER__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case CorePackage.STAKEHOLDER__WORK:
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
			case CorePackage.STAKEHOLDER__KINDS:
				getKinds().clear();
				return;
			case CorePackage.STAKEHOLDER__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case CorePackage.STAKEHOLDER__ROLES:
				getRoles().clear();
				return;
			case CorePackage.STAKEHOLDER__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case CorePackage.STAKEHOLDER__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case CorePackage.STAKEHOLDER__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case CorePackage.STAKEHOLDER__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case CorePackage.STAKEHOLDER__SIGNATURES:
				getSignatures().clear();
				return;
			case CorePackage.STAKEHOLDER__LIFECYCLES:
				getLifecycles().clear();
				return;
			case CorePackage.STAKEHOLDER__SOJOURNS:
				getSojourns().clear();
				return;
			case CorePackage.STAKEHOLDER__WORK:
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
			case CorePackage.STAKEHOLDER__KINDS:
				return !getKinds().isEmpty();
			case CorePackage.STAKEHOLDER__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case CorePackage.STAKEHOLDER__ROLES:
				return !getRoles().isEmpty();
			case CorePackage.STAKEHOLDER__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case CorePackage.STAKEHOLDER__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case CorePackage.STAKEHOLDER__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case CorePackage.STAKEHOLDER__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case CorePackage.STAKEHOLDER__SIGNATURES:
				return !getSignatures().isEmpty();
			case CorePackage.STAKEHOLDER__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case CorePackage.STAKEHOLDER__SOJOURNS:
				return !getSojourns().isEmpty();
			case CorePackage.STAKEHOLDER__CURRENT:
				return !getCurrent().isEmpty();
			case CorePackage.STAKEHOLDER__WORK:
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
				case CorePackage.STAKEHOLDER__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case CorePackage.STAKEHOLDER__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case CorePackage.STAKEHOLDER__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case CorePackage.STAKEHOLDER__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case CorePackage.STAKEHOLDER__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case CorePackage.STAKEHOLDER__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case CorePackage.STAKEHOLDER__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case CorePackage.STAKEHOLDER__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case CorePackage.STAKEHOLDER__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case CorePackage.STAKEHOLDER__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case CorePackage.STAKEHOLDER__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case CorePackage.STAKEHOLDER__WORK: return WorkPackage.WORKABLE__WORK;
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
				case KindPackage.KINDED__KINDS: return CorePackage.STAKEHOLDER__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return CorePackage.STAKEHOLDER__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return CorePackage.STAKEHOLDER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return CorePackage.STAKEHOLDER__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return CorePackage.STAKEHOLDER__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return CorePackage.STAKEHOLDER__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return CorePackage.STAKEHOLDER__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return CorePackage.STAKEHOLDER__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return CorePackage.STAKEHOLDER__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return CorePackage.STAKEHOLDER__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return CorePackage.STAKEHOLDER__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return CorePackage.STAKEHOLDER__WORK;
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
		if (baseClass == Related.class) {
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
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return CorePackage.STAKEHOLDER___GET_ALL_WORK;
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
			case CorePackage.STAKEHOLDER___GET_ALL_WORK:
				return getAllWork();
		}
		return super.eInvoke(operationID, arguments);
	}

} //StakeholderImpl
