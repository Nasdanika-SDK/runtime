/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.LinkedHashSet;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.EMap;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EcoreEList.UnmodifiableEList;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.Attributed;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AlternativeCatalog;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionCatalog;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Judgment;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Result;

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
 * An implementation of the model object '<em><b>Analysis</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getAlternatives <em>Alternatives</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getCriteria <em>Criteria</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getAttributes <em>Attributes</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getQuestion <em>Question</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getMethod <em>Method</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getComparands <em>Comparands</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getJudgments <em>Judgments</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AnalysisImpl#getResults <em>Results</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AnalysisImpl extends NamedElementImpl implements Analysis {
	/**
	 * The default value of the '{@link #getQuestion() <em>Question</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getQuestion()
	 * @generated
	 * @ordered
	 */
	protected static final String QUESTION_EDEFAULT = null;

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
	protected AnalysisImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AnalysisPackage.Literals.ANALYSIS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Alternative> getAlternatives() {
		return (EList<Alternative>)eDynamicGet(AnalysisPackage.ANALYSIS__ALTERNATIVES, AnalysisPackage.Literals.ALTERNATIVE_CATALOG__ALTERNATIVES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCriterion> getCriteria() {
		return (EList<AbstractCriterion>)eDynamicGet(AnalysisPackage.ANALYSIS__CRITERIA, AnalysisPackage.Literals.CRITERION_CATALOG__CRITERIA, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EMap<String, String> getAttributes() {
		return (EMap<String, String>)eDynamicGet(AnalysisPackage.ANALYSIS__ATTRIBUTES, BasePackage.Literals.ATTRIBUTED__ATTRIBUTES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(AnalysisPackage.ANALYSIS__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(AnalysisPackage.ANALYSIS__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(AnalysisPackage.ANALYSIS__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(AnalysisPackage.ANALYSIS__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(AnalysisPackage.ANALYSIS__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(AnalysisPackage.ANALYSIS__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(AnalysisPackage.ANALYSIS__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(AnalysisPackage.ANALYSIS__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(AnalysisPackage.ANALYSIS__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
		return (EList<Role>)eDynamicGet(AnalysisPackage.ANALYSIS__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(AnalysisPackage.ANALYSIS__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getQuestion() {
		return (String)eDynamicGet(AnalysisPackage.ANALYSIS__QUESTION, AnalysisPackage.Literals.ANALYSIS__QUESTION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setQuestion(String newQuestion) {
		eDynamicSet(AnalysisPackage.ANALYSIS__QUESTION, AnalysisPackage.Literals.ANALYSIS__QUESTION, newQuestion);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getMethod() {
		return (String)eDynamicGet(AnalysisPackage.ANALYSIS__METHOD, AnalysisPackage.Literals.ANALYSIS__METHOD, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMethod(String newMethod) {
		eDynamicSet(AnalysisPackage.ANALYSIS__METHOD, AnalysisPackage.Literals.ANALYSIS__METHOD, newMethod);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Comparand> getComparands() {
		return (EList<Comparand>)eDynamicGet(AnalysisPackage.ANALYSIS__COMPARANDS, AnalysisPackage.Literals.ANALYSIS__COMPARANDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Judgment> getJudgments() {
		return (EList<Judgment>)eDynamicGet(AnalysisPackage.ANALYSIS__JUDGMENTS, AnalysisPackage.Literals.ANALYSIS__JUDGMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Result> getResults() {
		return (EList<Result>)eDynamicGet(AnalysisPackage.ANALYSIS__RESULTS, AnalysisPackage.Literals.ANALYSIS__RESULTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Judgment> getCurrentJudgments() {
		return org.nasdanika.sdk.runtime.models.core.util.DecisionSupport.getCurrentJudgments(this);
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
			case AnalysisPackage.ANALYSIS__ALTERNATIVES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getAlternatives()).basicAdd(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__CRITERIA:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getCriteria()).basicAdd(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__WORK:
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
			case AnalysisPackage.ANALYSIS__ALTERNATIVES:
				return ((InternalEList<?>)getAlternatives()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__CRITERIA:
				return ((InternalEList<?>)getCriteria()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__ATTRIBUTES:
				return ((InternalEList<?>)getAttributes()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__JUDGMENTS:
				return ((InternalEList<?>)getJudgments()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ANALYSIS__RESULTS:
				return ((InternalEList<?>)getResults()).basicRemove(otherEnd, msgs);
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
			case AnalysisPackage.ANALYSIS__ALTERNATIVES:
				return getAlternatives();
			case AnalysisPackage.ANALYSIS__CRITERIA:
				return getCriteria();
			case AnalysisPackage.ANALYSIS__ATTRIBUTES:
				if (coreType) return getAttributes();
				else return getAttributes().map();
			case AnalysisPackage.ANALYSIS__KINDS:
				return getKinds();
			case AnalysisPackage.ANALYSIS__RELATIONSHIPS:
				return getRelationships();
			case AnalysisPackage.ANALYSIS__OCCUPANCIES:
				return getOccupancies();
			case AnalysisPackage.ANALYSIS__ACCESS_CONTROL:
				return getAccessControl();
			case AnalysisPackage.ANALYSIS__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case AnalysisPackage.ANALYSIS__VARIANT_FEATURES:
				return getVariantFeatures();
			case AnalysisPackage.ANALYSIS__SIGNATURES:
				return getSignatures();
			case AnalysisPackage.ANALYSIS__LIFECYCLES:
				return getLifecycles();
			case AnalysisPackage.ANALYSIS__SOJOURNS:
				return getSojourns();
			case AnalysisPackage.ANALYSIS__CURRENT:
				return getCurrent();
			case AnalysisPackage.ANALYSIS__ROLES:
				return getRoles();
			case AnalysisPackage.ANALYSIS__WORK:
				return getWork();
			case AnalysisPackage.ANALYSIS__QUESTION:
				return getQuestion();
			case AnalysisPackage.ANALYSIS__METHOD:
				return getMethod();
			case AnalysisPackage.ANALYSIS__COMPARANDS:
				return getComparands();
			case AnalysisPackage.ANALYSIS__JUDGMENTS:
				return getJudgments();
			case AnalysisPackage.ANALYSIS__RESULTS:
				return getResults();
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
			case AnalysisPackage.ANALYSIS__ALTERNATIVES:
				getAlternatives().clear();
				getAlternatives().addAll((Collection<? extends Alternative>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__CRITERIA:
				getCriteria().clear();
				getCriteria().addAll((Collection<? extends AbstractCriterion>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__ATTRIBUTES:
				((EStructuralFeature.Setting)getAttributes()).set(newValue);
				return;
			case AnalysisPackage.ANALYSIS__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__QUESTION:
				setQuestion((String)newValue);
				return;
			case AnalysisPackage.ANALYSIS__METHOD:
				setMethod((String)newValue);
				return;
			case AnalysisPackage.ANALYSIS__COMPARANDS:
				getComparands().clear();
				getComparands().addAll((Collection<? extends Comparand>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__JUDGMENTS:
				getJudgments().clear();
				getJudgments().addAll((Collection<? extends Judgment>)newValue);
				return;
			case AnalysisPackage.ANALYSIS__RESULTS:
				getResults().clear();
				getResults().addAll((Collection<? extends Result>)newValue);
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
			case AnalysisPackage.ANALYSIS__ALTERNATIVES:
				getAlternatives().clear();
				return;
			case AnalysisPackage.ANALYSIS__CRITERIA:
				getCriteria().clear();
				return;
			case AnalysisPackage.ANALYSIS__ATTRIBUTES:
				getAttributes().clear();
				return;
			case AnalysisPackage.ANALYSIS__KINDS:
				getKinds().clear();
				return;
			case AnalysisPackage.ANALYSIS__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case AnalysisPackage.ANALYSIS__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case AnalysisPackage.ANALYSIS__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case AnalysisPackage.ANALYSIS__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case AnalysisPackage.ANALYSIS__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case AnalysisPackage.ANALYSIS__SIGNATURES:
				getSignatures().clear();
				return;
			case AnalysisPackage.ANALYSIS__LIFECYCLES:
				getLifecycles().clear();
				return;
			case AnalysisPackage.ANALYSIS__SOJOURNS:
				getSojourns().clear();
				return;
			case AnalysisPackage.ANALYSIS__ROLES:
				getRoles().clear();
				return;
			case AnalysisPackage.ANALYSIS__WORK:
				getWork().clear();
				return;
			case AnalysisPackage.ANALYSIS__QUESTION:
				setQuestion(QUESTION_EDEFAULT);
				return;
			case AnalysisPackage.ANALYSIS__METHOD:
				setMethod(METHOD_EDEFAULT);
				return;
			case AnalysisPackage.ANALYSIS__COMPARANDS:
				getComparands().clear();
				return;
			case AnalysisPackage.ANALYSIS__JUDGMENTS:
				getJudgments().clear();
				return;
			case AnalysisPackage.ANALYSIS__RESULTS:
				getResults().clear();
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
			case AnalysisPackage.ANALYSIS__ALTERNATIVES:
				return !getAlternatives().isEmpty();
			case AnalysisPackage.ANALYSIS__CRITERIA:
				return !getCriteria().isEmpty();
			case AnalysisPackage.ANALYSIS__ATTRIBUTES:
				return !getAttributes().isEmpty();
			case AnalysisPackage.ANALYSIS__KINDS:
				return !getKinds().isEmpty();
			case AnalysisPackage.ANALYSIS__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case AnalysisPackage.ANALYSIS__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case AnalysisPackage.ANALYSIS__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case AnalysisPackage.ANALYSIS__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case AnalysisPackage.ANALYSIS__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case AnalysisPackage.ANALYSIS__SIGNATURES:
				return !getSignatures().isEmpty();
			case AnalysisPackage.ANALYSIS__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case AnalysisPackage.ANALYSIS__SOJOURNS:
				return !getSojourns().isEmpty();
			case AnalysisPackage.ANALYSIS__CURRENT:
				return !getCurrent().isEmpty();
			case AnalysisPackage.ANALYSIS__ROLES:
				return !getRoles().isEmpty();
			case AnalysisPackage.ANALYSIS__WORK:
				return !getWork().isEmpty();
			case AnalysisPackage.ANALYSIS__QUESTION:
				return QUESTION_EDEFAULT == null ? getQuestion() != null : !QUESTION_EDEFAULT.equals(getQuestion());
			case AnalysisPackage.ANALYSIS__METHOD:
				return METHOD_EDEFAULT == null ? getMethod() != null : !METHOD_EDEFAULT.equals(getMethod());
			case AnalysisPackage.ANALYSIS__COMPARANDS:
				return !getComparands().isEmpty();
			case AnalysisPackage.ANALYSIS__JUDGMENTS:
				return !getJudgments().isEmpty();
			case AnalysisPackage.ANALYSIS__RESULTS:
				return !getResults().isEmpty();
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
		if (baseClass == AlternativeCatalog.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ANALYSIS__ALTERNATIVES: return AnalysisPackage.ALTERNATIVE_CATALOG__ALTERNATIVES;
				default: return -1;
			}
		}
		if (baseClass == CriterionCatalog.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ANALYSIS__CRITERIA: return AnalysisPackage.CRITERION_CATALOG__CRITERIA;
				default: return -1;
			}
		}
		if (baseClass == Attributed.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ANALYSIS__ATTRIBUTES: return BasePackage.ATTRIBUTED__ATTRIBUTES;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ANALYSIS__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ANALYSIS__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ANALYSIS__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ANALYSIS__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ANALYSIS__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case AnalysisPackage.ANALYSIS__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case AnalysisPackage.ANALYSIS__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ANALYSIS__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case AnalysisPackage.ANALYSIS__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case AnalysisPackage.ANALYSIS__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ANALYSIS__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ANALYSIS__WORK: return WorkPackage.WORKABLE__WORK;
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
		if (baseClass == AlternativeCatalog.class) {
			switch (baseFeatureID) {
				case AnalysisPackage.ALTERNATIVE_CATALOG__ALTERNATIVES: return AnalysisPackage.ANALYSIS__ALTERNATIVES;
				default: return -1;
			}
		}
		if (baseClass == CriterionCatalog.class) {
			switch (baseFeatureID) {
				case AnalysisPackage.CRITERION_CATALOG__CRITERIA: return AnalysisPackage.ANALYSIS__CRITERIA;
				default: return -1;
			}
		}
		if (baseClass == Attributed.class) {
			switch (baseFeatureID) {
				case BasePackage.ATTRIBUTED__ATTRIBUTES: return AnalysisPackage.ANALYSIS__ATTRIBUTES;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return AnalysisPackage.ANALYSIS__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return AnalysisPackage.ANALYSIS__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return AnalysisPackage.ANALYSIS__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return AnalysisPackage.ANALYSIS__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return AnalysisPackage.ANALYSIS__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return AnalysisPackage.ANALYSIS__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return AnalysisPackage.ANALYSIS__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return AnalysisPackage.ANALYSIS__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return AnalysisPackage.ANALYSIS__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return AnalysisPackage.ANALYSIS__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return AnalysisPackage.ANALYSIS__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return AnalysisPackage.ANALYSIS__WORK;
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
		if (baseClass == AlternativeCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == CriterionCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Attributed.class) {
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
				case WorkPackage.WORKABLE___GET_ALL_WORK: return AnalysisPackage.ANALYSIS___GET_ALL_WORK;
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
			case AnalysisPackage.ANALYSIS___GET_CURRENT_JUDGMENTS:
				return getCurrentJudgments();
			case AnalysisPackage.ANALYSIS___GET_ALL_WORK:
				return getAllWork();
		}
		return super.eInvoke(operationID, arguments);
	}

} //AnalysisImpl
