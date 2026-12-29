/**
 */
package org.nasdanika.sdk.runtime.models.meta.impl;

import java.lang.Object;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.LinkedHashSet;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EcoreEList.UnmodifiableEList;

import org.eclipse.emf.ecore.util.InternalEList;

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

import org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement;
import org.nasdanika.sdk.runtime.models.core.requirement.Requirement;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;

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

import org.nasdanika.sdk.runtime.models.meta.Annotation;
import org.nasdanika.sdk.runtime.models.meta.MetaPackage;
import org.nasdanika.sdk.runtime.models.meta.ModelElement;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Model Element</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getRequirements <em>Requirements</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.ModelElementImpl#getAnnotations <em>Annotations</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class ModelElementImpl extends NamedElementImpl implements ModelElement {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ModelElementImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MetaPackage.Literals.MODEL_ELEMENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(MetaPackage.MODEL_ELEMENT__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(MetaPackage.MODEL_ELEMENT__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(MetaPackage.MODEL_ELEMENT__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(MetaPackage.MODEL_ELEMENT__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(MetaPackage.MODEL_ELEMENT__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(MetaPackage.MODEL_ELEMENT__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(MetaPackage.MODEL_ELEMENT__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(MetaPackage.MODEL_ELEMENT__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(MetaPackage.MODEL_ELEMENT__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(MetaPackage.MODEL_ELEMENT__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractRequirement> getRequirements() {
		return (EList<AbstractRequirement>)eDynamicGet(MetaPackage.MODEL_ELEMENT__REQUIREMENTS, RequirementPackage.Literals.SATISFIER__REQUIREMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(MetaPackage.MODEL_ELEMENT__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Annotation> getAnnotations() {
		return (EList<Annotation>)eDynamicGet(MetaPackage.MODEL_ELEMENT__ANNOTATIONS, MetaPackage.Literals.MODEL_ELEMENT__ANNOTATIONS, true, true);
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
	public EList<Satisfaction> getSatisfactions() {
		return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getSatisfactions(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Requirement> getAllRequirements() {
		return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getAllRequirements(this);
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
			case MetaPackage.MODEL_ELEMENT__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__REQUIREMENTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRequirements()).basicAdd(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__WORK:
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
			case MetaPackage.MODEL_ELEMENT__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__REQUIREMENTS:
				return ((InternalEList<?>)getRequirements()).basicRemove(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case MetaPackage.MODEL_ELEMENT__ANNOTATIONS:
				return ((InternalEList<?>)getAnnotations()).basicRemove(otherEnd, msgs);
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
			case MetaPackage.MODEL_ELEMENT__ROLES:
				return getRoles();
			case MetaPackage.MODEL_ELEMENT__OCCUPANCIES:
				return getOccupancies();
			case MetaPackage.MODEL_ELEMENT__ACCESS_CONTROL:
				return getAccessControl();
			case MetaPackage.MODEL_ELEMENT__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case MetaPackage.MODEL_ELEMENT__VARIANT_FEATURES:
				return getVariantFeatures();
			case MetaPackage.MODEL_ELEMENT__SIGNATURES:
				return getSignatures();
			case MetaPackage.MODEL_ELEMENT__LIFECYCLES:
				return getLifecycles();
			case MetaPackage.MODEL_ELEMENT__SOJOURNS:
				return getSojourns();
			case MetaPackage.MODEL_ELEMENT__CURRENT:
				return getCurrent();
			case MetaPackage.MODEL_ELEMENT__KINDS:
				return getKinds();
			case MetaPackage.MODEL_ELEMENT__RELATIONSHIPS:
				return getRelationships();
			case MetaPackage.MODEL_ELEMENT__REQUIREMENTS:
				return getRequirements();
			case MetaPackage.MODEL_ELEMENT__WORK:
				return getWork();
			case MetaPackage.MODEL_ELEMENT__ANNOTATIONS:
				return getAnnotations();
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
			case MetaPackage.MODEL_ELEMENT__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__REQUIREMENTS:
				getRequirements().clear();
				getRequirements().addAll((Collection<? extends AbstractRequirement>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case MetaPackage.MODEL_ELEMENT__ANNOTATIONS:
				getAnnotations().clear();
				getAnnotations().addAll((Collection<? extends Annotation>)newValue);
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
			case MetaPackage.MODEL_ELEMENT__ROLES:
				getRoles().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__SIGNATURES:
				getSignatures().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__LIFECYCLES:
				getLifecycles().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__SOJOURNS:
				getSojourns().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__KINDS:
				getKinds().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__REQUIREMENTS:
				getRequirements().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__WORK:
				getWork().clear();
				return;
			case MetaPackage.MODEL_ELEMENT__ANNOTATIONS:
				getAnnotations().clear();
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
			case MetaPackage.MODEL_ELEMENT__ROLES:
				return !getRoles().isEmpty();
			case MetaPackage.MODEL_ELEMENT__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case MetaPackage.MODEL_ELEMENT__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case MetaPackage.MODEL_ELEMENT__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case MetaPackage.MODEL_ELEMENT__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case MetaPackage.MODEL_ELEMENT__SIGNATURES:
				return !getSignatures().isEmpty();
			case MetaPackage.MODEL_ELEMENT__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case MetaPackage.MODEL_ELEMENT__SOJOURNS:
				return !getSojourns().isEmpty();
			case MetaPackage.MODEL_ELEMENT__CURRENT:
				return !getCurrent().isEmpty();
			case MetaPackage.MODEL_ELEMENT__KINDS:
				return !getKinds().isEmpty();
			case MetaPackage.MODEL_ELEMENT__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case MetaPackage.MODEL_ELEMENT__REQUIREMENTS:
				return !getRequirements().isEmpty();
			case MetaPackage.MODEL_ELEMENT__WORK:
				return !getWork().isEmpty();
			case MetaPackage.MODEL_ELEMENT__ANNOTATIONS:
				return !getAnnotations().isEmpty();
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
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case MetaPackage.MODEL_ELEMENT__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case MetaPackage.MODEL_ELEMENT__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case MetaPackage.MODEL_ELEMENT__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case MetaPackage.MODEL_ELEMENT__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case MetaPackage.MODEL_ELEMENT__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case MetaPackage.MODEL_ELEMENT__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case MetaPackage.MODEL_ELEMENT__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case MetaPackage.MODEL_ELEMENT__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case MetaPackage.MODEL_ELEMENT__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case MetaPackage.MODEL_ELEMENT__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case MetaPackage.MODEL_ELEMENT__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (derivedFeatureID) {
				case MetaPackage.MODEL_ELEMENT__REQUIREMENTS: return RequirementPackage.SATISFIER__REQUIREMENTS;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case MetaPackage.MODEL_ELEMENT__WORK: return WorkPackage.WORKABLE__WORK;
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
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return MetaPackage.MODEL_ELEMENT__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return MetaPackage.MODEL_ELEMENT__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return MetaPackage.MODEL_ELEMENT__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return MetaPackage.MODEL_ELEMENT__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return MetaPackage.MODEL_ELEMENT__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return MetaPackage.MODEL_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return MetaPackage.MODEL_ELEMENT__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return MetaPackage.MODEL_ELEMENT__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return MetaPackage.MODEL_ELEMENT__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return MetaPackage.MODEL_ELEMENT__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return MetaPackage.MODEL_ELEMENT__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (baseFeatureID) {
				case RequirementPackage.SATISFIER__REQUIREMENTS: return MetaPackage.MODEL_ELEMENT__REQUIREMENTS;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return MetaPackage.MODEL_ELEMENT__WORK;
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
		if (baseClass == Satisfier.class) {
			switch (baseOperationID) {
				case RequirementPackage.SATISFIER___GET_SATISFACTIONS: return MetaPackage.MODEL_ELEMENT___GET_SATISFACTIONS;
				case RequirementPackage.SATISFIER___GET_ALL_REQUIREMENTS: return MetaPackage.MODEL_ELEMENT___GET_ALL_REQUIREMENTS;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return MetaPackage.MODEL_ELEMENT___GET_ALL_WORK;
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
			case MetaPackage.MODEL_ELEMENT___GET_ALL_WORK:
				return getAllWork();
			case MetaPackage.MODEL_ELEMENT___GET_SATISFACTIONS:
				return getSatisfactions();
			case MetaPackage.MODEL_ELEMENT___GET_ALL_REQUIREMENTS:
				return getAllRequirements();
		}
		return super.eInvoke(operationID, arguments);
	}

} //ModelElementImpl
