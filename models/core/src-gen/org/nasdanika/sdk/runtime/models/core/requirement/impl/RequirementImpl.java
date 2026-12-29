/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.LinkedHashSet;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EcoreEList.UnmodifiableEList;

import org.eclipse.emf.ecore.util.InternalEList;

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
import org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion;
import org.nasdanika.sdk.runtime.models.core.requirement.Derivation;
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

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Requirement</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getRequirements <em>Requirements</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getStatement <em>Statement</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getRationale <em>Rationale</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getPriority <em>Priority</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl#getAcceptanceCriteria <em>Acceptance Criteria</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class RequirementImpl extends AbstractRequirementImpl implements Requirement {
	/**
	 * The default value of the '{@link #getStatement() <em>Statement</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStatement()
	 * @generated
	 * @ordered
	 */
	protected static final String STATEMENT_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getRationale() <em>Rationale</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRationale()
	 * @generated
	 * @ordered
	 */
	protected static final String RATIONALE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getPriority() <em>Priority</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPriority()
	 * @generated
	 * @ordered
	 */
	protected static final Integer PRIORITY_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RequirementImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RequirementPackage.Literals.REQUIREMENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(RequirementPackage.REQUIREMENT__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractRequirement> getRequirements() {
		return (EList<AbstractRequirement>)eDynamicGet(RequirementPackage.REQUIREMENT__REQUIREMENTS, RequirementPackage.Literals.SATISFIER__REQUIREMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(RequirementPackage.REQUIREMENT__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(RequirementPackage.REQUIREMENT__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(RequirementPackage.REQUIREMENT__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(RequirementPackage.REQUIREMENT__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(RequirementPackage.REQUIREMENT__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(RequirementPackage.REQUIREMENT__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(RequirementPackage.REQUIREMENT__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(RequirementPackage.REQUIREMENT__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(RequirementPackage.REQUIREMENT__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getStatement() {
		return (String)eDynamicGet(RequirementPackage.REQUIREMENT__STATEMENT, RequirementPackage.Literals.REQUIREMENT__STATEMENT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStatement(String newStatement) {
		eDynamicSet(RequirementPackage.REQUIREMENT__STATEMENT, RequirementPackage.Literals.REQUIREMENT__STATEMENT, newStatement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getRationale() {
		return (String)eDynamicGet(RequirementPackage.REQUIREMENT__RATIONALE, RequirementPackage.Literals.REQUIREMENT__RATIONALE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setRationale(String newRationale) {
		eDynamicSet(RequirementPackage.REQUIREMENT__RATIONALE, RequirementPackage.Literals.REQUIREMENT__RATIONALE, newRationale);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Integer getPriority() {
		return (Integer)eDynamicGet(RequirementPackage.REQUIREMENT__PRIORITY, RequirementPackage.Literals.REQUIREMENT__PRIORITY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPriority(Integer newPriority) {
		eDynamicSet(RequirementPackage.REQUIREMENT__PRIORITY, RequirementPackage.Literals.REQUIREMENT__PRIORITY, newPriority);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AcceptanceCriterion> getAcceptanceCriteria() {
		return (EList<AcceptanceCriterion>)eDynamicGet(RequirementPackage.REQUIREMENT__ACCEPTANCE_CRITERIA, RequirementPackage.Literals.REQUIREMENT__ACCEPTANCE_CRITERIA, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Derivation> getDerivations() {
		return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getDerivations(this);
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
			case RequirementPackage.REQUIREMENT__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__REQUIREMENTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRequirements()).basicAdd(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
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
			case RequirementPackage.REQUIREMENT__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__REQUIREMENTS:
				return ((InternalEList<?>)getRequirements()).basicRemove(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case RequirementPackage.REQUIREMENT__ACCEPTANCE_CRITERIA:
				return ((InternalEList<?>)getAcceptanceCriteria()).basicRemove(otherEnd, msgs);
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
			case RequirementPackage.REQUIREMENT__RELATIONSHIPS:
				return getRelationships();
			case RequirementPackage.REQUIREMENT__REQUIREMENTS:
				return getRequirements();
			case RequirementPackage.REQUIREMENT__KINDS:
				return getKinds();
			case RequirementPackage.REQUIREMENT__ACCESS_CONTROL:
				return getAccessControl();
			case RequirementPackage.REQUIREMENT__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case RequirementPackage.REQUIREMENT__VARIANT_FEATURES:
				return getVariantFeatures();
			case RequirementPackage.REQUIREMENT__SIGNATURES:
				return getSignatures();
			case RequirementPackage.REQUIREMENT__LIFECYCLES:
				return getLifecycles();
			case RequirementPackage.REQUIREMENT__SOJOURNS:
				return getSojourns();
			case RequirementPackage.REQUIREMENT__CURRENT:
				return getCurrent();
			case RequirementPackage.REQUIREMENT__OCCUPANCIES:
				return getOccupancies();
			case RequirementPackage.REQUIREMENT__ROLES:
				return getRoles();
			case RequirementPackage.REQUIREMENT__STATEMENT:
				return getStatement();
			case RequirementPackage.REQUIREMENT__RATIONALE:
				return getRationale();
			case RequirementPackage.REQUIREMENT__PRIORITY:
				return getPriority();
			case RequirementPackage.REQUIREMENT__ACCEPTANCE_CRITERIA:
				return getAcceptanceCriteria();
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
			case RequirementPackage.REQUIREMENT__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case RequirementPackage.REQUIREMENT__REQUIREMENTS:
				getRequirements().clear();
				getRequirements().addAll((Collection<? extends AbstractRequirement>)newValue);
				return;
			case RequirementPackage.REQUIREMENT__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case RequirementPackage.REQUIREMENT__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case RequirementPackage.REQUIREMENT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case RequirementPackage.REQUIREMENT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case RequirementPackage.REQUIREMENT__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case RequirementPackage.REQUIREMENT__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case RequirementPackage.REQUIREMENT__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case RequirementPackage.REQUIREMENT__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case RequirementPackage.REQUIREMENT__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case RequirementPackage.REQUIREMENT__STATEMENT:
				setStatement((String)newValue);
				return;
			case RequirementPackage.REQUIREMENT__RATIONALE:
				setRationale((String)newValue);
				return;
			case RequirementPackage.REQUIREMENT__PRIORITY:
				setPriority((Integer)newValue);
				return;
			case RequirementPackage.REQUIREMENT__ACCEPTANCE_CRITERIA:
				getAcceptanceCriteria().clear();
				getAcceptanceCriteria().addAll((Collection<? extends AcceptanceCriterion>)newValue);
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
			case RequirementPackage.REQUIREMENT__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case RequirementPackage.REQUIREMENT__REQUIREMENTS:
				getRequirements().clear();
				return;
			case RequirementPackage.REQUIREMENT__KINDS:
				getKinds().clear();
				return;
			case RequirementPackage.REQUIREMENT__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case RequirementPackage.REQUIREMENT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case RequirementPackage.REQUIREMENT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case RequirementPackage.REQUIREMENT__SIGNATURES:
				getSignatures().clear();
				return;
			case RequirementPackage.REQUIREMENT__LIFECYCLES:
				getLifecycles().clear();
				return;
			case RequirementPackage.REQUIREMENT__SOJOURNS:
				getSojourns().clear();
				return;
			case RequirementPackage.REQUIREMENT__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case RequirementPackage.REQUIREMENT__ROLES:
				getRoles().clear();
				return;
			case RequirementPackage.REQUIREMENT__STATEMENT:
				setStatement(STATEMENT_EDEFAULT);
				return;
			case RequirementPackage.REQUIREMENT__RATIONALE:
				setRationale(RATIONALE_EDEFAULT);
				return;
			case RequirementPackage.REQUIREMENT__PRIORITY:
				setPriority(PRIORITY_EDEFAULT);
				return;
			case RequirementPackage.REQUIREMENT__ACCEPTANCE_CRITERIA:
				getAcceptanceCriteria().clear();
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
			case RequirementPackage.REQUIREMENT__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case RequirementPackage.REQUIREMENT__REQUIREMENTS:
				return !getRequirements().isEmpty();
			case RequirementPackage.REQUIREMENT__KINDS:
				return !getKinds().isEmpty();
			case RequirementPackage.REQUIREMENT__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case RequirementPackage.REQUIREMENT__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case RequirementPackage.REQUIREMENT__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case RequirementPackage.REQUIREMENT__SIGNATURES:
				return !getSignatures().isEmpty();
			case RequirementPackage.REQUIREMENT__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case RequirementPackage.REQUIREMENT__SOJOURNS:
				return !getSojourns().isEmpty();
			case RequirementPackage.REQUIREMENT__CURRENT:
				return !getCurrent().isEmpty();
			case RequirementPackage.REQUIREMENT__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case RequirementPackage.REQUIREMENT__ROLES:
				return !getRoles().isEmpty();
			case RequirementPackage.REQUIREMENT__STATEMENT:
				return STATEMENT_EDEFAULT == null ? getStatement() != null : !STATEMENT_EDEFAULT.equals(getStatement());
			case RequirementPackage.REQUIREMENT__RATIONALE:
				return RATIONALE_EDEFAULT == null ? getRationale() != null : !RATIONALE_EDEFAULT.equals(getRationale());
			case RequirementPackage.REQUIREMENT__PRIORITY:
				return PRIORITY_EDEFAULT == null ? getPriority() != null : !PRIORITY_EDEFAULT.equals(getPriority());
			case RequirementPackage.REQUIREMENT__ACCEPTANCE_CRITERIA:
				return !getAcceptanceCriteria().isEmpty();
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
				case RequirementPackage.REQUIREMENT__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (derivedFeatureID) {
				case RequirementPackage.REQUIREMENT__REQUIREMENTS: return RequirementPackage.SATISFIER__REQUIREMENTS;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case RequirementPackage.REQUIREMENT__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case RequirementPackage.REQUIREMENT__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case RequirementPackage.REQUIREMENT__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case RequirementPackage.REQUIREMENT__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case RequirementPackage.REQUIREMENT__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case RequirementPackage.REQUIREMENT__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case RequirementPackage.REQUIREMENT__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case RequirementPackage.REQUIREMENT__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case RequirementPackage.REQUIREMENT__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case RequirementPackage.REQUIREMENT__ROLES: return RolePackage.UNDERGOER__ROLES;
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
				case RelatedPackage.RELATED__RELATIONSHIPS: return RequirementPackage.REQUIREMENT__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (baseFeatureID) {
				case RequirementPackage.SATISFIER__REQUIREMENTS: return RequirementPackage.REQUIREMENT__REQUIREMENTS;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return RequirementPackage.REQUIREMENT__KINDS;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return RequirementPackage.REQUIREMENT__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return RequirementPackage.REQUIREMENT__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return RequirementPackage.REQUIREMENT__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return RequirementPackage.REQUIREMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return RequirementPackage.REQUIREMENT__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return RequirementPackage.REQUIREMENT__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return RequirementPackage.REQUIREMENT__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return RequirementPackage.REQUIREMENT__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return RequirementPackage.REQUIREMENT__ROLES;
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
		if (baseClass == Related.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (baseOperationID) {
				case RequirementPackage.SATISFIER___GET_SATISFACTIONS: return RequirementPackage.REQUIREMENT___GET_SATISFACTIONS;
				case RequirementPackage.SATISFIER___GET_ALL_REQUIREMENTS: return RequirementPackage.REQUIREMENT___GET_ALL_REQUIREMENTS;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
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
		if (baseClass == Situated.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseOperationID) {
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
			case RequirementPackage.REQUIREMENT___GET_DERIVATIONS:
				return getDerivations();
			case RequirementPackage.REQUIREMENT___GET_SATISFACTIONS:
				return getSatisfactions();
			case RequirementPackage.REQUIREMENT___GET_ALL_REQUIREMENTS:
				return getAllRequirements();
		}
		return super.eInvoke(operationID, arguments);
	}

} //RequirementImpl
