/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding.impl;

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

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionCatalog;

import org.nasdanika.sdk.runtime.models.core.decision.binding.Binding;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage;
import org.nasdanika.sdk.runtime.models.core.decision.binding.DecisionSpace;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Embodiment;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint;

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
 * An implementation of the model object '<em><b>Decision Space</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getVariationPoints <em>Variation Points</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getAnalyses <em>Analyses</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getBindings <em>Bindings</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getCriteria <em>Criteria</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getEmbodiments <em>Embodiments</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.DecisionSpaceImpl#getExplorations <em>Explorations</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DecisionSpaceImpl extends NamedElementImpl implements DecisionSpace {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DecisionSpaceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BindingPackage.Literals.DECISION_SPACE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariationPoint> getVariationPoints() {
		return (EList<VariationPoint>)eDynamicGet(BindingPackage.DECISION_SPACE__VARIATION_POINTS, BindingPackage.Literals.VARIABLE_ELEMENT__VARIATION_POINTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Analysis> getAnalyses() {
		return (EList<Analysis>)eDynamicGet(BindingPackage.DECISION_SPACE__ANALYSES, BindingPackage.Literals.VARIABLE_ELEMENT__ANALYSES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Binding> getBindings() {
		return (EList<Binding>)eDynamicGet(BindingPackage.DECISION_SPACE__BINDINGS, BindingPackage.Literals.VARIABLE_ELEMENT__BINDINGS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCriterion> getCriteria() {
		return (EList<AbstractCriterion>)eDynamicGet(BindingPackage.DECISION_SPACE__CRITERIA, AnalysisPackage.Literals.CRITERION_CATALOG__CRITERIA, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(BindingPackage.DECISION_SPACE__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(BindingPackage.DECISION_SPACE__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(BindingPackage.DECISION_SPACE__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(BindingPackage.DECISION_SPACE__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(BindingPackage.DECISION_SPACE__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(BindingPackage.DECISION_SPACE__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(BindingPackage.DECISION_SPACE__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(BindingPackage.DECISION_SPACE__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(BindingPackage.DECISION_SPACE__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
		return (EList<Role>)eDynamicGet(BindingPackage.DECISION_SPACE__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(BindingPackage.DECISION_SPACE__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Embodiment> getEmbodiments() {
		return (EList<Embodiment>)eDynamicGet(BindingPackage.DECISION_SPACE__EMBODIMENTS, BindingPackage.Literals.DECISION_SPACE__EMBODIMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Exploration> getExplorations() {
		return (EList<Exploration>)eDynamicGet(BindingPackage.DECISION_SPACE__EXPLORATIONS, BindingPackage.Literals.DECISION_SPACE__EXPLORATIONS, true, true);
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
	public EList<Binding> getCurrentBindings() {
		return org.nasdanika.sdk.runtime.models.core.util.DecisionSupport.getCurrentBindings(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<VariationPoint> getOpenVariationPoints() {
		return org.nasdanika.sdk.runtime.models.core.util.DecisionSupport.getOpenVariationPoints(this);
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
			case BindingPackage.DECISION_SPACE__VARIATION_POINTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getVariationPoints()).basicAdd(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__CRITERIA:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getCriteria()).basicAdd(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__WORK:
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
			case BindingPackage.DECISION_SPACE__VARIATION_POINTS:
				return ((InternalEList<?>)getVariationPoints()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__ANALYSES:
				return ((InternalEList<?>)getAnalyses()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__BINDINGS:
				return ((InternalEList<?>)getBindings()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__CRITERIA:
				return ((InternalEList<?>)getCriteria()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__EMBODIMENTS:
				return ((InternalEList<?>)getEmbodiments()).basicRemove(otherEnd, msgs);
			case BindingPackage.DECISION_SPACE__EXPLORATIONS:
				return ((InternalEList<?>)getExplorations()).basicRemove(otherEnd, msgs);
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
			case BindingPackage.DECISION_SPACE__VARIATION_POINTS:
				return getVariationPoints();
			case BindingPackage.DECISION_SPACE__ANALYSES:
				return getAnalyses();
			case BindingPackage.DECISION_SPACE__BINDINGS:
				return getBindings();
			case BindingPackage.DECISION_SPACE__CRITERIA:
				return getCriteria();
			case BindingPackage.DECISION_SPACE__KINDS:
				return getKinds();
			case BindingPackage.DECISION_SPACE__RELATIONSHIPS:
				return getRelationships();
			case BindingPackage.DECISION_SPACE__OCCUPANCIES:
				return getOccupancies();
			case BindingPackage.DECISION_SPACE__ACCESS_CONTROL:
				return getAccessControl();
			case BindingPackage.DECISION_SPACE__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case BindingPackage.DECISION_SPACE__VARIANT_FEATURES:
				return getVariantFeatures();
			case BindingPackage.DECISION_SPACE__SIGNATURES:
				return getSignatures();
			case BindingPackage.DECISION_SPACE__LIFECYCLES:
				return getLifecycles();
			case BindingPackage.DECISION_SPACE__SOJOURNS:
				return getSojourns();
			case BindingPackage.DECISION_SPACE__CURRENT:
				return getCurrent();
			case BindingPackage.DECISION_SPACE__ROLES:
				return getRoles();
			case BindingPackage.DECISION_SPACE__WORK:
				return getWork();
			case BindingPackage.DECISION_SPACE__EMBODIMENTS:
				return getEmbodiments();
			case BindingPackage.DECISION_SPACE__EXPLORATIONS:
				return getExplorations();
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
			case BindingPackage.DECISION_SPACE__VARIATION_POINTS:
				getVariationPoints().clear();
				getVariationPoints().addAll((Collection<? extends VariationPoint>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__ANALYSES:
				getAnalyses().clear();
				getAnalyses().addAll((Collection<? extends Analysis>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__BINDINGS:
				getBindings().clear();
				getBindings().addAll((Collection<? extends Binding>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__CRITERIA:
				getCriteria().clear();
				getCriteria().addAll((Collection<? extends AbstractCriterion>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__EMBODIMENTS:
				getEmbodiments().clear();
				getEmbodiments().addAll((Collection<? extends Embodiment>)newValue);
				return;
			case BindingPackage.DECISION_SPACE__EXPLORATIONS:
				getExplorations().clear();
				getExplorations().addAll((Collection<? extends Exploration>)newValue);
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
			case BindingPackage.DECISION_SPACE__VARIATION_POINTS:
				getVariationPoints().clear();
				return;
			case BindingPackage.DECISION_SPACE__ANALYSES:
				getAnalyses().clear();
				return;
			case BindingPackage.DECISION_SPACE__BINDINGS:
				getBindings().clear();
				return;
			case BindingPackage.DECISION_SPACE__CRITERIA:
				getCriteria().clear();
				return;
			case BindingPackage.DECISION_SPACE__KINDS:
				getKinds().clear();
				return;
			case BindingPackage.DECISION_SPACE__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case BindingPackage.DECISION_SPACE__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case BindingPackage.DECISION_SPACE__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case BindingPackage.DECISION_SPACE__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case BindingPackage.DECISION_SPACE__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case BindingPackage.DECISION_SPACE__SIGNATURES:
				getSignatures().clear();
				return;
			case BindingPackage.DECISION_SPACE__LIFECYCLES:
				getLifecycles().clear();
				return;
			case BindingPackage.DECISION_SPACE__SOJOURNS:
				getSojourns().clear();
				return;
			case BindingPackage.DECISION_SPACE__ROLES:
				getRoles().clear();
				return;
			case BindingPackage.DECISION_SPACE__WORK:
				getWork().clear();
				return;
			case BindingPackage.DECISION_SPACE__EMBODIMENTS:
				getEmbodiments().clear();
				return;
			case BindingPackage.DECISION_SPACE__EXPLORATIONS:
				getExplorations().clear();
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
			case BindingPackage.DECISION_SPACE__VARIATION_POINTS:
				return !getVariationPoints().isEmpty();
			case BindingPackage.DECISION_SPACE__ANALYSES:
				return !getAnalyses().isEmpty();
			case BindingPackage.DECISION_SPACE__BINDINGS:
				return !getBindings().isEmpty();
			case BindingPackage.DECISION_SPACE__CRITERIA:
				return !getCriteria().isEmpty();
			case BindingPackage.DECISION_SPACE__KINDS:
				return !getKinds().isEmpty();
			case BindingPackage.DECISION_SPACE__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case BindingPackage.DECISION_SPACE__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case BindingPackage.DECISION_SPACE__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case BindingPackage.DECISION_SPACE__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case BindingPackage.DECISION_SPACE__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case BindingPackage.DECISION_SPACE__SIGNATURES:
				return !getSignatures().isEmpty();
			case BindingPackage.DECISION_SPACE__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case BindingPackage.DECISION_SPACE__SOJOURNS:
				return !getSojourns().isEmpty();
			case BindingPackage.DECISION_SPACE__CURRENT:
				return !getCurrent().isEmpty();
			case BindingPackage.DECISION_SPACE__ROLES:
				return !getRoles().isEmpty();
			case BindingPackage.DECISION_SPACE__WORK:
				return !getWork().isEmpty();
			case BindingPackage.DECISION_SPACE__EMBODIMENTS:
				return !getEmbodiments().isEmpty();
			case BindingPackage.DECISION_SPACE__EXPLORATIONS:
				return !getExplorations().isEmpty();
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
		if (baseClass == Comparand.class) {
			switch (derivedFeatureID) {
				default: return -1;
			}
		}
		if (baseClass == VariableElement.class) {
			switch (derivedFeatureID) {
				case BindingPackage.DECISION_SPACE__VARIATION_POINTS: return BindingPackage.VARIABLE_ELEMENT__VARIATION_POINTS;
				case BindingPackage.DECISION_SPACE__ANALYSES: return BindingPackage.VARIABLE_ELEMENT__ANALYSES;
				case BindingPackage.DECISION_SPACE__BINDINGS: return BindingPackage.VARIABLE_ELEMENT__BINDINGS;
				default: return -1;
			}
		}
		if (baseClass == CriterionCatalog.class) {
			switch (derivedFeatureID) {
				case BindingPackage.DECISION_SPACE__CRITERIA: return AnalysisPackage.CRITERION_CATALOG__CRITERIA;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case BindingPackage.DECISION_SPACE__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case BindingPackage.DECISION_SPACE__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case BindingPackage.DECISION_SPACE__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case BindingPackage.DECISION_SPACE__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case BindingPackage.DECISION_SPACE__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case BindingPackage.DECISION_SPACE__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case BindingPackage.DECISION_SPACE__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case BindingPackage.DECISION_SPACE__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case BindingPackage.DECISION_SPACE__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case BindingPackage.DECISION_SPACE__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case BindingPackage.DECISION_SPACE__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case BindingPackage.DECISION_SPACE__WORK: return WorkPackage.WORKABLE__WORK;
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
		if (baseClass == Comparand.class) {
			switch (baseFeatureID) {
				default: return -1;
			}
		}
		if (baseClass == VariableElement.class) {
			switch (baseFeatureID) {
				case BindingPackage.VARIABLE_ELEMENT__VARIATION_POINTS: return BindingPackage.DECISION_SPACE__VARIATION_POINTS;
				case BindingPackage.VARIABLE_ELEMENT__ANALYSES: return BindingPackage.DECISION_SPACE__ANALYSES;
				case BindingPackage.VARIABLE_ELEMENT__BINDINGS: return BindingPackage.DECISION_SPACE__BINDINGS;
				default: return -1;
			}
		}
		if (baseClass == CriterionCatalog.class) {
			switch (baseFeatureID) {
				case AnalysisPackage.CRITERION_CATALOG__CRITERIA: return BindingPackage.DECISION_SPACE__CRITERIA;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return BindingPackage.DECISION_SPACE__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return BindingPackage.DECISION_SPACE__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return BindingPackage.DECISION_SPACE__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return BindingPackage.DECISION_SPACE__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return BindingPackage.DECISION_SPACE__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return BindingPackage.DECISION_SPACE__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return BindingPackage.DECISION_SPACE__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return BindingPackage.DECISION_SPACE__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return BindingPackage.DECISION_SPACE__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return BindingPackage.DECISION_SPACE__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return BindingPackage.DECISION_SPACE__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return BindingPackage.DECISION_SPACE__WORK;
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
		if (baseClass == Comparand.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == VariableElement.class) {
			switch (baseOperationID) {
				case BindingPackage.VARIABLE_ELEMENT___GET_CURRENT_BINDINGS: return BindingPackage.DECISION_SPACE___GET_CURRENT_BINDINGS;
				case BindingPackage.VARIABLE_ELEMENT___GET_OPEN_VARIATION_POINTS: return BindingPackage.DECISION_SPACE___GET_OPEN_VARIATION_POINTS;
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
		if (baseClass == Undergoer.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return BindingPackage.DECISION_SPACE___GET_ALL_WORK;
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
			case BindingPackage.DECISION_SPACE___GET_ALL_WORK:
				return getAllWork();
			case BindingPackage.DECISION_SPACE___GET_CURRENT_BINDINGS:
				return getCurrentBindings();
			case BindingPackage.DECISION_SPACE___GET_OPEN_VARIATION_POINTS:
				return getOpenVariationPoints();
		}
		return super.eInvoke(operationID, arguments);
	}

} //DecisionSpaceImpl
