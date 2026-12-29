/**
 */
package org.nasdanika.sdk.runtime.models.core.work.impl;

import java.lang.reflect.InvocationTargetException;

import java.time.LocalDate;

import java.util.Collection;
import java.util.LinkedHashSet;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EcoreEList.UnmodifiableEList;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity;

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
import org.nasdanika.sdk.runtime.models.core.work.Dependency;
import org.nasdanika.sdk.runtime.models.core.work.Payload;
import org.nasdanika.sdk.runtime.models.core.work.Work;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Work</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getRequirements <em>Requirements</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getDefinition <em>Definition</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getPriority <em>Priority</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl#getDeadline <em>Deadline</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class WorkImpl extends AbstractWorkImpl implements Work {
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
	 * The default value of the '{@link #getDeadline() <em>Deadline</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDeadline()
	 * @generated
	 * @ordered
	 */
	protected static final LocalDate DEADLINE_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected WorkImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return WorkPackage.Literals.WORK;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(WorkPackage.WORK__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(WorkPackage.WORK__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(WorkPackage.WORK__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(WorkPackage.WORK__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(WorkPackage.WORK__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(WorkPackage.WORK__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(WorkPackage.WORK__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(WorkPackage.WORK__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
		return (EList<Occupancy>)eDynamicGet(WorkPackage.WORK__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(WorkPackage.WORK__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(WorkPackage.WORK__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractRequirement> getRequirements() {
		return (EList<AbstractRequirement>)eDynamicGet(WorkPackage.WORK__REQUIREMENTS, RequirementPackage.Literals.SATISFIER__REQUIREMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractActivity getDefinition() {
		return (AbstractActivity)eDynamicGet(WorkPackage.WORK__DEFINITION, WorkPackage.Literals.WORK__DEFINITION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractActivity basicGetDefinition() {
		return (AbstractActivity)eDynamicGet(WorkPackage.WORK__DEFINITION, WorkPackage.Literals.WORK__DEFINITION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDefinition(AbstractActivity newDefinition) {
		eDynamicSet(WorkPackage.WORK__DEFINITION, WorkPackage.Literals.WORK__DEFINITION, newDefinition);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Integer getPriority() {
		return (Integer)eDynamicGet(WorkPackage.WORK__PRIORITY, WorkPackage.Literals.WORK__PRIORITY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPriority(Integer newPriority) {
		eDynamicSet(WorkPackage.WORK__PRIORITY, WorkPackage.Literals.WORK__PRIORITY, newPriority);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalDate getDeadline() {
		return (LocalDate)eDynamicGet(WorkPackage.WORK__DEADLINE, WorkPackage.Literals.WORK__DEADLINE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDeadline(LocalDate newDeadline) {
		eDynamicSet(WorkPackage.WORK__DEADLINE, WorkPackage.Literals.WORK__DEADLINE, newDeadline);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isWithinDeadline() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.isWithinDeadline(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Stage getStage() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getStage(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalDate getStart() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getStart(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalDate getEnd() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getEnd(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Dependency> getDependencies() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getDependencies(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Payload> getInputs() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getInputs(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Payload> getOutputs() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getOutputs(this);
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
			case WorkPackage.WORK__WORK:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getWork()).basicAdd(otherEnd, msgs);
			case WorkPackage.WORK__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case WorkPackage.WORK__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case WorkPackage.WORK__REQUIREMENTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRequirements()).basicAdd(otherEnd, msgs);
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
			case WorkPackage.WORK__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case WorkPackage.WORK__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case WorkPackage.WORK__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case WorkPackage.WORK__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case WorkPackage.WORK__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case WorkPackage.WORK__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case WorkPackage.WORK__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case WorkPackage.WORK__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case WorkPackage.WORK__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case WorkPackage.WORK__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case WorkPackage.WORK__REQUIREMENTS:
				return ((InternalEList<?>)getRequirements()).basicRemove(otherEnd, msgs);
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
			case WorkPackage.WORK__WORK:
				return getWork();
			case WorkPackage.WORK__KINDS:
				return getKinds();
			case WorkPackage.WORK__ACCESS_CONTROL:
				return getAccessControl();
			case WorkPackage.WORK__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case WorkPackage.WORK__VARIANT_FEATURES:
				return getVariantFeatures();
			case WorkPackage.WORK__SIGNATURES:
				return getSignatures();
			case WorkPackage.WORK__LIFECYCLES:
				return getLifecycles();
			case WorkPackage.WORK__SOJOURNS:
				return getSojourns();
			case WorkPackage.WORK__CURRENT:
				return getCurrent();
			case WorkPackage.WORK__OCCUPANCIES:
				return getOccupancies();
			case WorkPackage.WORK__ROLES:
				return getRoles();
			case WorkPackage.WORK__RELATIONSHIPS:
				return getRelationships();
			case WorkPackage.WORK__REQUIREMENTS:
				return getRequirements();
			case WorkPackage.WORK__DEFINITION:
				if (resolve) return getDefinition();
				return basicGetDefinition();
			case WorkPackage.WORK__PRIORITY:
				return getPriority();
			case WorkPackage.WORK__DEADLINE:
				return getDeadline();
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
			case WorkPackage.WORK__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case WorkPackage.WORK__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case WorkPackage.WORK__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case WorkPackage.WORK__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case WorkPackage.WORK__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case WorkPackage.WORK__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case WorkPackage.WORK__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case WorkPackage.WORK__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case WorkPackage.WORK__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case WorkPackage.WORK__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case WorkPackage.WORK__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case WorkPackage.WORK__REQUIREMENTS:
				getRequirements().clear();
				getRequirements().addAll((Collection<? extends AbstractRequirement>)newValue);
				return;
			case WorkPackage.WORK__DEFINITION:
				setDefinition((AbstractActivity)newValue);
				return;
			case WorkPackage.WORK__PRIORITY:
				setPriority((Integer)newValue);
				return;
			case WorkPackage.WORK__DEADLINE:
				setDeadline((LocalDate)newValue);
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
			case WorkPackage.WORK__WORK:
				getWork().clear();
				return;
			case WorkPackage.WORK__KINDS:
				getKinds().clear();
				return;
			case WorkPackage.WORK__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case WorkPackage.WORK__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case WorkPackage.WORK__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case WorkPackage.WORK__SIGNATURES:
				getSignatures().clear();
				return;
			case WorkPackage.WORK__LIFECYCLES:
				getLifecycles().clear();
				return;
			case WorkPackage.WORK__SOJOURNS:
				getSojourns().clear();
				return;
			case WorkPackage.WORK__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case WorkPackage.WORK__ROLES:
				getRoles().clear();
				return;
			case WorkPackage.WORK__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case WorkPackage.WORK__REQUIREMENTS:
				getRequirements().clear();
				return;
			case WorkPackage.WORK__DEFINITION:
				setDefinition((AbstractActivity)null);
				return;
			case WorkPackage.WORK__PRIORITY:
				setPriority(PRIORITY_EDEFAULT);
				return;
			case WorkPackage.WORK__DEADLINE:
				setDeadline(DEADLINE_EDEFAULT);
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
			case WorkPackage.WORK__WORK:
				return !getWork().isEmpty();
			case WorkPackage.WORK__KINDS:
				return !getKinds().isEmpty();
			case WorkPackage.WORK__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case WorkPackage.WORK__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case WorkPackage.WORK__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case WorkPackage.WORK__SIGNATURES:
				return !getSignatures().isEmpty();
			case WorkPackage.WORK__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case WorkPackage.WORK__SOJOURNS:
				return !getSojourns().isEmpty();
			case WorkPackage.WORK__CURRENT:
				return !getCurrent().isEmpty();
			case WorkPackage.WORK__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case WorkPackage.WORK__ROLES:
				return !getRoles().isEmpty();
			case WorkPackage.WORK__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case WorkPackage.WORK__REQUIREMENTS:
				return !getRequirements().isEmpty();
			case WorkPackage.WORK__DEFINITION:
				return basicGetDefinition() != null;
			case WorkPackage.WORK__PRIORITY:
				return PRIORITY_EDEFAULT == null ? getPriority() != null : !PRIORITY_EDEFAULT.equals(getPriority());
			case WorkPackage.WORK__DEADLINE:
				return DEADLINE_EDEFAULT == null ? getDeadline() != null : !DEADLINE_EDEFAULT.equals(getDeadline());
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
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case WorkPackage.WORK__WORK: return WorkPackage.WORKABLE__WORK;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case WorkPackage.WORK__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case WorkPackage.WORK__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case WorkPackage.WORK__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case WorkPackage.WORK__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case WorkPackage.WORK__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case WorkPackage.WORK__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case WorkPackage.WORK__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case WorkPackage.WORK__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case WorkPackage.WORK__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case WorkPackage.WORK__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case WorkPackage.WORK__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (derivedFeatureID) {
				case WorkPackage.WORK__REQUIREMENTS: return RequirementPackage.SATISFIER__REQUIREMENTS;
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
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return WorkPackage.WORK__WORK;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return WorkPackage.WORK__KINDS;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return WorkPackage.WORK__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return WorkPackage.WORK__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return WorkPackage.WORK__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return WorkPackage.WORK__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return WorkPackage.WORK__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return WorkPackage.WORK__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return WorkPackage.WORK__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return WorkPackage.WORK__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return WorkPackage.WORK__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return WorkPackage.WORK__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (baseFeatureID) {
				case RequirementPackage.SATISFIER__REQUIREMENTS: return WorkPackage.WORK__REQUIREMENTS;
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
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return WorkPackage.WORK___GET_ALL_WORK;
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
		if (baseClass == Related.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (baseOperationID) {
				case RequirementPackage.SATISFIER___GET_SATISFACTIONS: return WorkPackage.WORK___GET_SATISFACTIONS;
				case RequirementPackage.SATISFIER___GET_ALL_REQUIREMENTS: return WorkPackage.WORK___GET_ALL_REQUIREMENTS;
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
			case WorkPackage.WORK___IS_WITHIN_DEADLINE:
				return isWithinDeadline();
			case WorkPackage.WORK___GET_STAGE:
				return getStage();
			case WorkPackage.WORK___GET_START:
				return getStart();
			case WorkPackage.WORK___GET_END:
				return getEnd();
			case WorkPackage.WORK___GET_DEPENDENCIES:
				return getDependencies();
			case WorkPackage.WORK___GET_INPUTS:
				return getInputs();
			case WorkPackage.WORK___GET_OUTPUTS:
				return getOutputs();
			case WorkPackage.WORK___GET_SATISFACTIONS:
				return getSatisfactions();
			case WorkPackage.WORK___GET_ALL_REQUIREMENTS:
				return getAllRequirements();
			case WorkPackage.WORK___GET_ALL_WORK:
				return getAllWork();
		}
		return super.eInvoke(operationID, arguments);
	}

} //WorkImpl
