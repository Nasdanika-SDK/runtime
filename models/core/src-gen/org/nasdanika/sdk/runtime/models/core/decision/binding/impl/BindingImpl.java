/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding.impl;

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

import org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis;

import org.nasdanika.sdk.runtime.models.core.decision.binding.Binding;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage;
import org.nasdanika.sdk.runtime.models.core.decision.binding.ParameterValue;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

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

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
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
 * An implementation of the model object '<em><b>Binding</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getVariationPoint <em>Variation Point</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getSelected <em>Selected</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getParameterValues <em>Parameter Values</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getBoundBy <em>Bound By</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getBoundOn <em>Bound On</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getRationale <em>Rationale</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getAnalysis <em>Analysis</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getRevisitTrigger <em>Revisit Trigger</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.BindingImpl#getSupersedes <em>Supersedes</em>}</li>
 * </ul>
 *
 * @generated
 */
public class BindingImpl extends ModelElementImpl implements Binding {
	/**
	 * The default value of the '{@link #getBoundOn() <em>Bound On</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBoundOn()
	 * @generated
	 * @ordered
	 */
	protected static final LocalDate BOUND_ON_EDEFAULT = null;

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
	 * The default value of the '{@link #getRevisitTrigger() <em>Revisit Trigger</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRevisitTrigger()
	 * @generated
	 * @ordered
	 */
	protected static final String REVISIT_TRIGGER_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected BindingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BindingPackage.Literals.BINDING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(BindingPackage.BINDING__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(BindingPackage.BINDING__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(BindingPackage.BINDING__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(BindingPackage.BINDING__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(BindingPackage.BINDING__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(BindingPackage.BINDING__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(BindingPackage.BINDING__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(BindingPackage.BINDING__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
		return (EList<Role>)eDynamicGet(BindingPackage.BINDING__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(BindingPackage.BINDING__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VariationPoint getVariationPoint() {
		return (VariationPoint)eDynamicGet(BindingPackage.BINDING__VARIATION_POINT, BindingPackage.Literals.BINDING__VARIATION_POINT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VariationPoint basicGetVariationPoint() {
		return (VariationPoint)eDynamicGet(BindingPackage.BINDING__VARIATION_POINT, BindingPackage.Literals.BINDING__VARIATION_POINT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setVariationPoint(VariationPoint newVariationPoint) {
		eDynamicSet(BindingPackage.BINDING__VARIATION_POINT, BindingPackage.Literals.BINDING__VARIATION_POINT, newVariationPoint);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Alternative getSelected() {
		return (Alternative)eDynamicGet(BindingPackage.BINDING__SELECTED, BindingPackage.Literals.BINDING__SELECTED, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Alternative basicGetSelected() {
		return (Alternative)eDynamicGet(BindingPackage.BINDING__SELECTED, BindingPackage.Literals.BINDING__SELECTED, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSelected(Alternative newSelected) {
		eDynamicSet(BindingPackage.BINDING__SELECTED, BindingPackage.Literals.BINDING__SELECTED, newSelected);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<ParameterValue> getParameterValues() {
		return (EList<ParameterValue>)eDynamicGet(BindingPackage.BINDING__PARAMETER_VALUES, BindingPackage.Literals.BINDING__PARAMETER_VALUES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractActor getBoundBy() {
		return (AbstractActor)eDynamicGet(BindingPackage.BINDING__BOUND_BY, BindingPackage.Literals.BINDING__BOUND_BY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractActor basicGetBoundBy() {
		return (AbstractActor)eDynamicGet(BindingPackage.BINDING__BOUND_BY, BindingPackage.Literals.BINDING__BOUND_BY, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBoundBy(AbstractActor newBoundBy) {
		eDynamicSet(BindingPackage.BINDING__BOUND_BY, BindingPackage.Literals.BINDING__BOUND_BY, newBoundBy);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalDate getBoundOn() {
		return (LocalDate)eDynamicGet(BindingPackage.BINDING__BOUND_ON, BindingPackage.Literals.BINDING__BOUND_ON, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBoundOn(LocalDate newBoundOn) {
		eDynamicSet(BindingPackage.BINDING__BOUND_ON, BindingPackage.Literals.BINDING__BOUND_ON, newBoundOn);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getRationale() {
		return (String)eDynamicGet(BindingPackage.BINDING__RATIONALE, BindingPackage.Literals.BINDING__RATIONALE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setRationale(String newRationale) {
		eDynamicSet(BindingPackage.BINDING__RATIONALE, BindingPackage.Literals.BINDING__RATIONALE, newRationale);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Analysis getAnalysis() {
		return (Analysis)eDynamicGet(BindingPackage.BINDING__ANALYSIS, BindingPackage.Literals.BINDING__ANALYSIS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Analysis basicGetAnalysis() {
		return (Analysis)eDynamicGet(BindingPackage.BINDING__ANALYSIS, BindingPackage.Literals.BINDING__ANALYSIS, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setAnalysis(Analysis newAnalysis) {
		eDynamicSet(BindingPackage.BINDING__ANALYSIS, BindingPackage.Literals.BINDING__ANALYSIS, newAnalysis);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getRevisitTrigger() {
		return (String)eDynamicGet(BindingPackage.BINDING__REVISIT_TRIGGER, BindingPackage.Literals.BINDING__REVISIT_TRIGGER, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setRevisitTrigger(String newRevisitTrigger) {
		eDynamicSet(BindingPackage.BINDING__REVISIT_TRIGGER, BindingPackage.Literals.BINDING__REVISIT_TRIGGER, newRevisitTrigger);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Binding getSupersedes() {
		return (Binding)eDynamicGet(BindingPackage.BINDING__SUPERSEDES, BindingPackage.Literals.BINDING__SUPERSEDES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Binding basicGetSupersedes() {
		return (Binding)eDynamicGet(BindingPackage.BINDING__SUPERSEDES, BindingPackage.Literals.BINDING__SUPERSEDES, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSupersedes(Binding newSupersedes) {
		eDynamicSet(BindingPackage.BINDING__SUPERSEDES, BindingPackage.Literals.BINDING__SUPERSEDES, newSupersedes);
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
			case BindingPackage.BINDING__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case BindingPackage.BINDING__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case BindingPackage.BINDING__WORK:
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
			case BindingPackage.BINDING__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case BindingPackage.BINDING__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case BindingPackage.BINDING__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case BindingPackage.BINDING__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case BindingPackage.BINDING__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case BindingPackage.BINDING__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case BindingPackage.BINDING__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case BindingPackage.BINDING__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case BindingPackage.BINDING__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case BindingPackage.BINDING__PARAMETER_VALUES:
				return ((InternalEList<?>)getParameterValues()).basicRemove(otherEnd, msgs);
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
			case BindingPackage.BINDING__RELATIONSHIPS:
				return getRelationships();
			case BindingPackage.BINDING__OCCUPANCIES:
				return getOccupancies();
			case BindingPackage.BINDING__ACCESS_CONTROL:
				return getAccessControl();
			case BindingPackage.BINDING__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case BindingPackage.BINDING__VARIANT_FEATURES:
				return getVariantFeatures();
			case BindingPackage.BINDING__SIGNATURES:
				return getSignatures();
			case BindingPackage.BINDING__LIFECYCLES:
				return getLifecycles();
			case BindingPackage.BINDING__SOJOURNS:
				return getSojourns();
			case BindingPackage.BINDING__CURRENT:
				return getCurrent();
			case BindingPackage.BINDING__ROLES:
				return getRoles();
			case BindingPackage.BINDING__WORK:
				return getWork();
			case BindingPackage.BINDING__VARIATION_POINT:
				if (resolve) return getVariationPoint();
				return basicGetVariationPoint();
			case BindingPackage.BINDING__SELECTED:
				if (resolve) return getSelected();
				return basicGetSelected();
			case BindingPackage.BINDING__PARAMETER_VALUES:
				return getParameterValues();
			case BindingPackage.BINDING__BOUND_BY:
				if (resolve) return getBoundBy();
				return basicGetBoundBy();
			case BindingPackage.BINDING__BOUND_ON:
				return getBoundOn();
			case BindingPackage.BINDING__RATIONALE:
				return getRationale();
			case BindingPackage.BINDING__ANALYSIS:
				if (resolve) return getAnalysis();
				return basicGetAnalysis();
			case BindingPackage.BINDING__REVISIT_TRIGGER:
				return getRevisitTrigger();
			case BindingPackage.BINDING__SUPERSEDES:
				if (resolve) return getSupersedes();
				return basicGetSupersedes();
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
			case BindingPackage.BINDING__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case BindingPackage.BINDING__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case BindingPackage.BINDING__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case BindingPackage.BINDING__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case BindingPackage.BINDING__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case BindingPackage.BINDING__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case BindingPackage.BINDING__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case BindingPackage.BINDING__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case BindingPackage.BINDING__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case BindingPackage.BINDING__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case BindingPackage.BINDING__VARIATION_POINT:
				setVariationPoint((VariationPoint)newValue);
				return;
			case BindingPackage.BINDING__SELECTED:
				setSelected((Alternative)newValue);
				return;
			case BindingPackage.BINDING__PARAMETER_VALUES:
				getParameterValues().clear();
				getParameterValues().addAll((Collection<? extends ParameterValue>)newValue);
				return;
			case BindingPackage.BINDING__BOUND_BY:
				setBoundBy((AbstractActor)newValue);
				return;
			case BindingPackage.BINDING__BOUND_ON:
				setBoundOn((LocalDate)newValue);
				return;
			case BindingPackage.BINDING__RATIONALE:
				setRationale((String)newValue);
				return;
			case BindingPackage.BINDING__ANALYSIS:
				setAnalysis((Analysis)newValue);
				return;
			case BindingPackage.BINDING__REVISIT_TRIGGER:
				setRevisitTrigger((String)newValue);
				return;
			case BindingPackage.BINDING__SUPERSEDES:
				setSupersedes((Binding)newValue);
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
			case BindingPackage.BINDING__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case BindingPackage.BINDING__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case BindingPackage.BINDING__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case BindingPackage.BINDING__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case BindingPackage.BINDING__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case BindingPackage.BINDING__SIGNATURES:
				getSignatures().clear();
				return;
			case BindingPackage.BINDING__LIFECYCLES:
				getLifecycles().clear();
				return;
			case BindingPackage.BINDING__SOJOURNS:
				getSojourns().clear();
				return;
			case BindingPackage.BINDING__ROLES:
				getRoles().clear();
				return;
			case BindingPackage.BINDING__WORK:
				getWork().clear();
				return;
			case BindingPackage.BINDING__VARIATION_POINT:
				setVariationPoint((VariationPoint)null);
				return;
			case BindingPackage.BINDING__SELECTED:
				setSelected((Alternative)null);
				return;
			case BindingPackage.BINDING__PARAMETER_VALUES:
				getParameterValues().clear();
				return;
			case BindingPackage.BINDING__BOUND_BY:
				setBoundBy((AbstractActor)null);
				return;
			case BindingPackage.BINDING__BOUND_ON:
				setBoundOn(BOUND_ON_EDEFAULT);
				return;
			case BindingPackage.BINDING__RATIONALE:
				setRationale(RATIONALE_EDEFAULT);
				return;
			case BindingPackage.BINDING__ANALYSIS:
				setAnalysis((Analysis)null);
				return;
			case BindingPackage.BINDING__REVISIT_TRIGGER:
				setRevisitTrigger(REVISIT_TRIGGER_EDEFAULT);
				return;
			case BindingPackage.BINDING__SUPERSEDES:
				setSupersedes((Binding)null);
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
			case BindingPackage.BINDING__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case BindingPackage.BINDING__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case BindingPackage.BINDING__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case BindingPackage.BINDING__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case BindingPackage.BINDING__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case BindingPackage.BINDING__SIGNATURES:
				return !getSignatures().isEmpty();
			case BindingPackage.BINDING__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case BindingPackage.BINDING__SOJOURNS:
				return !getSojourns().isEmpty();
			case BindingPackage.BINDING__CURRENT:
				return !getCurrent().isEmpty();
			case BindingPackage.BINDING__ROLES:
				return !getRoles().isEmpty();
			case BindingPackage.BINDING__WORK:
				return !getWork().isEmpty();
			case BindingPackage.BINDING__VARIATION_POINT:
				return basicGetVariationPoint() != null;
			case BindingPackage.BINDING__SELECTED:
				return basicGetSelected() != null;
			case BindingPackage.BINDING__PARAMETER_VALUES:
				return !getParameterValues().isEmpty();
			case BindingPackage.BINDING__BOUND_BY:
				return basicGetBoundBy() != null;
			case BindingPackage.BINDING__BOUND_ON:
				return BOUND_ON_EDEFAULT == null ? getBoundOn() != null : !BOUND_ON_EDEFAULT.equals(getBoundOn());
			case BindingPackage.BINDING__RATIONALE:
				return RATIONALE_EDEFAULT == null ? getRationale() != null : !RATIONALE_EDEFAULT.equals(getRationale());
			case BindingPackage.BINDING__ANALYSIS:
				return basicGetAnalysis() != null;
			case BindingPackage.BINDING__REVISIT_TRIGGER:
				return REVISIT_TRIGGER_EDEFAULT == null ? getRevisitTrigger() != null : !REVISIT_TRIGGER_EDEFAULT.equals(getRevisitTrigger());
			case BindingPackage.BINDING__SUPERSEDES:
				return basicGetSupersedes() != null;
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
				case BindingPackage.BINDING__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case BindingPackage.BINDING__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case BindingPackage.BINDING__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case BindingPackage.BINDING__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case BindingPackage.BINDING__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case BindingPackage.BINDING__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case BindingPackage.BINDING__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case BindingPackage.BINDING__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case BindingPackage.BINDING__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case BindingPackage.BINDING__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case BindingPackage.BINDING__WORK: return WorkPackage.WORKABLE__WORK;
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
				case RelatedPackage.RELATED__RELATIONSHIPS: return BindingPackage.BINDING__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return BindingPackage.BINDING__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return BindingPackage.BINDING__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return BindingPackage.BINDING__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return BindingPackage.BINDING__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return BindingPackage.BINDING__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return BindingPackage.BINDING__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return BindingPackage.BINDING__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return BindingPackage.BINDING__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return BindingPackage.BINDING__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return BindingPackage.BINDING__WORK;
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
				case WorkPackage.WORKABLE___GET_ALL_WORK: return BindingPackage.BINDING___GET_ALL_WORK;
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
			case BindingPackage.BINDING___GET_ALL_WORK:
				return getAllWork();
		}
		return super.eInvoke(operationID, arguments);
	}

} //BindingImpl
