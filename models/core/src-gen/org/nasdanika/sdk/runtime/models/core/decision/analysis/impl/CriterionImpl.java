/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.LinkedHashSet;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EcoreEList.UnmodifiableEList;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Criterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionCatalog;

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

import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Position;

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
 * An implementation of the model object '<em><b>Criterion</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getUnit <em>Unit</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getComparator <em>Comparator</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getPositions <em>Positions</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getComparison <em>Comparison</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getCriteria <em>Criteria</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getMethod <em>Method</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.CriterionImpl#getInfluencedBy <em>Influenced By</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CriterionImpl extends AbstractCriterionImpl implements Criterion {
	/**
	 * The default value of the '{@link #getUnit() <em>Unit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUnit()
	 * @generated
	 * @ordered
	 */
	protected static final String UNIT_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getComparator() <em>Comparator</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getComparator()
	 * @generated
	 * @ordered
	 */
	protected static final String COMPARATOR_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getMethod() <em>Method</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMethod()
	 * @generated
	 * @ordered
	 */
	protected static final String METHOD_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CriterionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AnalysisPackage.Literals.CRITERION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getUnit() {
		return (String)eDynamicGet(AnalysisPackage.CRITERION__UNIT, OccupancyPackage.Literals.DIMENSION__UNIT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setUnit(String newUnit) {
		eDynamicSet(AnalysisPackage.CRITERION__UNIT, OccupancyPackage.Literals.DIMENSION__UNIT, newUnit);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getComparator() {
		return (String)eDynamicGet(AnalysisPackage.CRITERION__COMPARATOR, OccupancyPackage.Literals.DIMENSION__COMPARATOR, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setComparator(String newComparator) {
		eDynamicSet(AnalysisPackage.CRITERION__COMPARATOR, OccupancyPackage.Literals.DIMENSION__COMPARATOR, newComparator);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Position> getPositions() {
		return (EList<Position>)eDynamicGet(AnalysisPackage.CRITERION__POSITIONS, OccupancyPackage.Literals.DIMENSION__POSITIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Evaluator getComparison() {
		return (Evaluator)eDynamicGet(AnalysisPackage.CRITERION__COMPARISON, OccupancyPackage.Literals.DIMENSION__COMPARISON, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetComparison(Evaluator newComparison, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newComparison, AnalysisPackage.CRITERION__COMPARISON, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setComparison(Evaluator newComparison) {
		eDynamicSet(AnalysisPackage.CRITERION__COMPARISON, OccupancyPackage.Literals.DIMENSION__COMPARISON, newComparison);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCriterion> getCriteria() {
		return (EList<AbstractCriterion>)eDynamicGet(AnalysisPackage.CRITERION__CRITERIA, AnalysisPackage.Literals.CRITERION_CATALOG__CRITERIA, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(AnalysisPackage.CRITERION__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(AnalysisPackage.CRITERION__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(AnalysisPackage.CRITERION__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(AnalysisPackage.CRITERION__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(AnalysisPackage.CRITERION__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(AnalysisPackage.CRITERION__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(AnalysisPackage.CRITERION__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(AnalysisPackage.CRITERION__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(AnalysisPackage.CRITERION__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(AnalysisPackage.CRITERION__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getMethod() {
		return (String)eDynamicGet(AnalysisPackage.CRITERION__METHOD, AnalysisPackage.Literals.CRITERION__METHOD, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMethod(String newMethod) {
		eDynamicSet(AnalysisPackage.CRITERION__METHOD, AnalysisPackage.Literals.CRITERION__METHOD, newMethod);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCriterion> getInfluencedBy() {
		return (EList<AbstractCriterion>)eDynamicGet(AnalysisPackage.CRITERION__INFLUENCED_BY, AnalysisPackage.Literals.CRITERION__INFLUENCED_BY, true, true);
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
			case AnalysisPackage.CRITERION__CRITERIA:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getCriteria()).basicAdd(otherEnd, msgs);
			case AnalysisPackage.CRITERION__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case AnalysisPackage.CRITERION__WORK:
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
			case AnalysisPackage.CRITERION__POSITIONS:
				return ((InternalEList<?>)getPositions()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.CRITERION__COMPARISON:
				return basicSetComparison(null, msgs);
			case AnalysisPackage.CRITERION__CRITERIA:
				return ((InternalEList<?>)getCriteria()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.CRITERION__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.CRITERION__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.CRITERION__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.CRITERION__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.CRITERION__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.CRITERION__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.CRITERION__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.CRITERION__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.CRITERION__WORK:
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
			case AnalysisPackage.CRITERION__UNIT:
				return getUnit();
			case AnalysisPackage.CRITERION__COMPARATOR:
				return getComparator();
			case AnalysisPackage.CRITERION__POSITIONS:
				return getPositions();
			case AnalysisPackage.CRITERION__COMPARISON:
				return getComparison();
			case AnalysisPackage.CRITERION__CRITERIA:
				return getCriteria();
			case AnalysisPackage.CRITERION__KINDS:
				return getKinds();
			case AnalysisPackage.CRITERION__RELATIONSHIPS:
				return getRelationships();
			case AnalysisPackage.CRITERION__ACCESS_CONTROL:
				return getAccessControl();
			case AnalysisPackage.CRITERION__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case AnalysisPackage.CRITERION__VARIANT_FEATURES:
				return getVariantFeatures();
			case AnalysisPackage.CRITERION__SIGNATURES:
				return getSignatures();
			case AnalysisPackage.CRITERION__LIFECYCLES:
				return getLifecycles();
			case AnalysisPackage.CRITERION__SOJOURNS:
				return getSojourns();
			case AnalysisPackage.CRITERION__CURRENT:
				return getCurrent();
			case AnalysisPackage.CRITERION__ROLES:
				return getRoles();
			case AnalysisPackage.CRITERION__WORK:
				return getWork();
			case AnalysisPackage.CRITERION__METHOD:
				return getMethod();
			case AnalysisPackage.CRITERION__INFLUENCED_BY:
				return getInfluencedBy();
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
			case AnalysisPackage.CRITERION__UNIT:
				setUnit((String)newValue);
				return;
			case AnalysisPackage.CRITERION__COMPARATOR:
				setComparator((String)newValue);
				return;
			case AnalysisPackage.CRITERION__POSITIONS:
				getPositions().clear();
				getPositions().addAll((Collection<? extends Position>)newValue);
				return;
			case AnalysisPackage.CRITERION__COMPARISON:
				setComparison((Evaluator)newValue);
				return;
			case AnalysisPackage.CRITERION__CRITERIA:
				getCriteria().clear();
				getCriteria().addAll((Collection<? extends AbstractCriterion>)newValue);
				return;
			case AnalysisPackage.CRITERION__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case AnalysisPackage.CRITERION__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case AnalysisPackage.CRITERION__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case AnalysisPackage.CRITERION__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case AnalysisPackage.CRITERION__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case AnalysisPackage.CRITERION__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case AnalysisPackage.CRITERION__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case AnalysisPackage.CRITERION__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case AnalysisPackage.CRITERION__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case AnalysisPackage.CRITERION__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case AnalysisPackage.CRITERION__METHOD:
				setMethod((String)newValue);
				return;
			case AnalysisPackage.CRITERION__INFLUENCED_BY:
				getInfluencedBy().clear();
				getInfluencedBy().addAll((Collection<? extends AbstractCriterion>)newValue);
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
			case AnalysisPackage.CRITERION__UNIT:
				setUnit(UNIT_EDEFAULT);
				return;
			case AnalysisPackage.CRITERION__COMPARATOR:
				setComparator(COMPARATOR_EDEFAULT);
				return;
			case AnalysisPackage.CRITERION__POSITIONS:
				getPositions().clear();
				return;
			case AnalysisPackage.CRITERION__COMPARISON:
				setComparison((Evaluator)null);
				return;
			case AnalysisPackage.CRITERION__CRITERIA:
				getCriteria().clear();
				return;
			case AnalysisPackage.CRITERION__KINDS:
				getKinds().clear();
				return;
			case AnalysisPackage.CRITERION__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case AnalysisPackage.CRITERION__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case AnalysisPackage.CRITERION__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case AnalysisPackage.CRITERION__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case AnalysisPackage.CRITERION__SIGNATURES:
				getSignatures().clear();
				return;
			case AnalysisPackage.CRITERION__LIFECYCLES:
				getLifecycles().clear();
				return;
			case AnalysisPackage.CRITERION__SOJOURNS:
				getSojourns().clear();
				return;
			case AnalysisPackage.CRITERION__ROLES:
				getRoles().clear();
				return;
			case AnalysisPackage.CRITERION__WORK:
				getWork().clear();
				return;
			case AnalysisPackage.CRITERION__METHOD:
				setMethod(METHOD_EDEFAULT);
				return;
			case AnalysisPackage.CRITERION__INFLUENCED_BY:
				getInfluencedBy().clear();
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
			case AnalysisPackage.CRITERION__UNIT:
				return UNIT_EDEFAULT == null ? getUnit() != null : !UNIT_EDEFAULT.equals(getUnit());
			case AnalysisPackage.CRITERION__COMPARATOR:
				return COMPARATOR_EDEFAULT == null ? getComparator() != null : !COMPARATOR_EDEFAULT.equals(getComparator());
			case AnalysisPackage.CRITERION__POSITIONS:
				return !getPositions().isEmpty();
			case AnalysisPackage.CRITERION__COMPARISON:
				return getComparison() != null;
			case AnalysisPackage.CRITERION__CRITERIA:
				return !getCriteria().isEmpty();
			case AnalysisPackage.CRITERION__KINDS:
				return !getKinds().isEmpty();
			case AnalysisPackage.CRITERION__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case AnalysisPackage.CRITERION__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case AnalysisPackage.CRITERION__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case AnalysisPackage.CRITERION__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case AnalysisPackage.CRITERION__SIGNATURES:
				return !getSignatures().isEmpty();
			case AnalysisPackage.CRITERION__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case AnalysisPackage.CRITERION__SOJOURNS:
				return !getSojourns().isEmpty();
			case AnalysisPackage.CRITERION__CURRENT:
				return !getCurrent().isEmpty();
			case AnalysisPackage.CRITERION__ROLES:
				return !getRoles().isEmpty();
			case AnalysisPackage.CRITERION__WORK:
				return !getWork().isEmpty();
			case AnalysisPackage.CRITERION__METHOD:
				return METHOD_EDEFAULT == null ? getMethod() != null : !METHOD_EDEFAULT.equals(getMethod());
			case AnalysisPackage.CRITERION__INFLUENCED_BY:
				return !getInfluencedBy().isEmpty();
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
		if (baseClass == Dimension.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.CRITERION__UNIT: return OccupancyPackage.DIMENSION__UNIT;
				case AnalysisPackage.CRITERION__COMPARATOR: return OccupancyPackage.DIMENSION__COMPARATOR;
				case AnalysisPackage.CRITERION__POSITIONS: return OccupancyPackage.DIMENSION__POSITIONS;
				case AnalysisPackage.CRITERION__COMPARISON: return OccupancyPackage.DIMENSION__COMPARISON;
				default: return -1;
			}
		}
		if (baseClass == CriterionCatalog.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.CRITERION__CRITERIA: return AnalysisPackage.CRITERION_CATALOG__CRITERIA;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.CRITERION__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.CRITERION__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.CRITERION__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.CRITERION__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case AnalysisPackage.CRITERION__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case AnalysisPackage.CRITERION__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.CRITERION__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case AnalysisPackage.CRITERION__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case AnalysisPackage.CRITERION__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.CRITERION__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.CRITERION__WORK: return WorkPackage.WORKABLE__WORK;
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
		if (baseClass == Dimension.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.DIMENSION__UNIT: return AnalysisPackage.CRITERION__UNIT;
				case OccupancyPackage.DIMENSION__COMPARATOR: return AnalysisPackage.CRITERION__COMPARATOR;
				case OccupancyPackage.DIMENSION__POSITIONS: return AnalysisPackage.CRITERION__POSITIONS;
				case OccupancyPackage.DIMENSION__COMPARISON: return AnalysisPackage.CRITERION__COMPARISON;
				default: return -1;
			}
		}
		if (baseClass == CriterionCatalog.class) {
			switch (baseFeatureID) {
				case AnalysisPackage.CRITERION_CATALOG__CRITERIA: return AnalysisPackage.CRITERION__CRITERIA;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return AnalysisPackage.CRITERION__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return AnalysisPackage.CRITERION__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return AnalysisPackage.CRITERION__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return AnalysisPackage.CRITERION__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return AnalysisPackage.CRITERION__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return AnalysisPackage.CRITERION__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return AnalysisPackage.CRITERION__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return AnalysisPackage.CRITERION__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return AnalysisPackage.CRITERION__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return AnalysisPackage.CRITERION__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return AnalysisPackage.CRITERION__WORK;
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
		if (baseClass == Dimension.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == CriterionCatalog.class) {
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
		if (baseClass == Undergoer.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return AnalysisPackage.CRITERION___GET_ALL_WORK;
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
			case AnalysisPackage.CRITERION___GET_ALL_WORK:
				return getAllWork();
		}
		return super.eInvoke(operationID, arguments);
	}

} //CriterionImpl
