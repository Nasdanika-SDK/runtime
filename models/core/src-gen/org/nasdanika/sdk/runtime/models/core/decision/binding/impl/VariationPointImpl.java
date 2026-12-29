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
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AlternativeCatalog;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;

import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingMode;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingTime;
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
 * An implementation of the model object '<em><b>Variation Point</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getAlternatives <em>Alternatives</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getElement <em>Element</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getBindingMode <em>Binding Mode</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getBindingTime <em>Binding Time</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getBindingTrigger <em>Binding Trigger</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.VariationPointImpl#getCriteria <em>Criteria</em>}</li>
 * </ul>
 *
 * @generated
 */
public class VariationPointImpl extends NamedElementImpl implements VariationPoint {
	/**
	 * The default value of the '{@link #getBindingMode() <em>Binding Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBindingMode()
	 * @generated
	 * @ordered
	 */
	protected static final BindingMode BINDING_MODE_EDEFAULT = BindingMode.NOW;

	/**
	 * The default value of the '{@link #getBindingTime() <em>Binding Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBindingTime()
	 * @generated
	 * @ordered
	 */
	protected static final BindingTime BINDING_TIME_EDEFAULT = BindingTime.DESIGN;

	/**
	 * The default value of the '{@link #getBindingTrigger() <em>Binding Trigger</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBindingTrigger()
	 * @generated
	 * @ordered
	 */
	protected static final String BINDING_TRIGGER_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected VariationPointImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BindingPackage.Literals.VARIATION_POINT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Alternative> getAlternatives() {
		return (EList<Alternative>)eDynamicGet(BindingPackage.VARIATION_POINT__ALTERNATIVES, AnalysisPackage.Literals.ALTERNATIVE_CATALOG__ALTERNATIVES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(BindingPackage.VARIATION_POINT__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(BindingPackage.VARIATION_POINT__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(BindingPackage.VARIATION_POINT__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(BindingPackage.VARIATION_POINT__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(BindingPackage.VARIATION_POINT__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(BindingPackage.VARIATION_POINT__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(BindingPackage.VARIATION_POINT__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(BindingPackage.VARIATION_POINT__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(BindingPackage.VARIATION_POINT__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
		return (EList<Role>)eDynamicGet(BindingPackage.VARIATION_POINT__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(BindingPackage.VARIATION_POINT__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VariableElement getElement() {
		return (VariableElement)eDynamicGet(BindingPackage.VARIATION_POINT__ELEMENT, BindingPackage.Literals.VARIATION_POINT__ELEMENT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VariableElement basicGetElement() {
		return (VariableElement)eDynamicGet(BindingPackage.VARIATION_POINT__ELEMENT, BindingPackage.Literals.VARIATION_POINT__ELEMENT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetElement(VariableElement newElement, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newElement, BindingPackage.VARIATION_POINT__ELEMENT, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setElement(VariableElement newElement) {
		eDynamicSet(BindingPackage.VARIATION_POINT__ELEMENT, BindingPackage.Literals.VARIATION_POINT__ELEMENT, newElement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BindingMode getBindingMode() {
		return (BindingMode)eDynamicGet(BindingPackage.VARIATION_POINT__BINDING_MODE, BindingPackage.Literals.VARIATION_POINT__BINDING_MODE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBindingMode(BindingMode newBindingMode) {
		eDynamicSet(BindingPackage.VARIATION_POINT__BINDING_MODE, BindingPackage.Literals.VARIATION_POINT__BINDING_MODE, newBindingMode);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BindingTime getBindingTime() {
		return (BindingTime)eDynamicGet(BindingPackage.VARIATION_POINT__BINDING_TIME, BindingPackage.Literals.VARIATION_POINT__BINDING_TIME, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBindingTime(BindingTime newBindingTime) {
		eDynamicSet(BindingPackage.VARIATION_POINT__BINDING_TIME, BindingPackage.Literals.VARIATION_POINT__BINDING_TIME, newBindingTime);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getBindingTrigger() {
		return (String)eDynamicGet(BindingPackage.VARIATION_POINT__BINDING_TRIGGER, BindingPackage.Literals.VARIATION_POINT__BINDING_TRIGGER, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBindingTrigger(String newBindingTrigger) {
		eDynamicSet(BindingPackage.VARIATION_POINT__BINDING_TRIGGER, BindingPackage.Literals.VARIATION_POINT__BINDING_TRIGGER, newBindingTrigger);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCriterion> getCriteria() {
		return (EList<AbstractCriterion>)eDynamicGet(BindingPackage.VARIATION_POINT__CRITERIA, BindingPackage.Literals.VARIATION_POINT__CRITERIA, true, true);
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
			case BindingPackage.VARIATION_POINT__ALTERNATIVES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getAlternatives()).basicAdd(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__WORK:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getWork()).basicAdd(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__ELEMENT:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetElement((VariableElement)otherEnd, msgs);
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
			case BindingPackage.VARIATION_POINT__ALTERNATIVES:
				return ((InternalEList<?>)getAlternatives()).basicRemove(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case BindingPackage.VARIATION_POINT__ELEMENT:
				return basicSetElement(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
			case BindingPackage.VARIATION_POINT__ELEMENT:
				return eInternalContainer().eInverseRemove(this, BindingPackage.VARIABLE_ELEMENT__VARIATION_POINTS, VariableElement.class, msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case BindingPackage.VARIATION_POINT__ALTERNATIVES:
				return getAlternatives();
			case BindingPackage.VARIATION_POINT__KINDS:
				return getKinds();
			case BindingPackage.VARIATION_POINT__RELATIONSHIPS:
				return getRelationships();
			case BindingPackage.VARIATION_POINT__OCCUPANCIES:
				return getOccupancies();
			case BindingPackage.VARIATION_POINT__ACCESS_CONTROL:
				return getAccessControl();
			case BindingPackage.VARIATION_POINT__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case BindingPackage.VARIATION_POINT__VARIANT_FEATURES:
				return getVariantFeatures();
			case BindingPackage.VARIATION_POINT__SIGNATURES:
				return getSignatures();
			case BindingPackage.VARIATION_POINT__LIFECYCLES:
				return getLifecycles();
			case BindingPackage.VARIATION_POINT__SOJOURNS:
				return getSojourns();
			case BindingPackage.VARIATION_POINT__CURRENT:
				return getCurrent();
			case BindingPackage.VARIATION_POINT__ROLES:
				return getRoles();
			case BindingPackage.VARIATION_POINT__WORK:
				return getWork();
			case BindingPackage.VARIATION_POINT__ELEMENT:
				if (resolve) return getElement();
				return basicGetElement();
			case BindingPackage.VARIATION_POINT__BINDING_MODE:
				return getBindingMode();
			case BindingPackage.VARIATION_POINT__BINDING_TIME:
				return getBindingTime();
			case BindingPackage.VARIATION_POINT__BINDING_TRIGGER:
				return getBindingTrigger();
			case BindingPackage.VARIATION_POINT__CRITERIA:
				return getCriteria();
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
			case BindingPackage.VARIATION_POINT__ALTERNATIVES:
				getAlternatives().clear();
				getAlternatives().addAll((Collection<? extends Alternative>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case BindingPackage.VARIATION_POINT__ELEMENT:
				setElement((VariableElement)newValue);
				return;
			case BindingPackage.VARIATION_POINT__BINDING_MODE:
				setBindingMode((BindingMode)newValue);
				return;
			case BindingPackage.VARIATION_POINT__BINDING_TIME:
				setBindingTime((BindingTime)newValue);
				return;
			case BindingPackage.VARIATION_POINT__BINDING_TRIGGER:
				setBindingTrigger((String)newValue);
				return;
			case BindingPackage.VARIATION_POINT__CRITERIA:
				getCriteria().clear();
				getCriteria().addAll((Collection<? extends AbstractCriterion>)newValue);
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
			case BindingPackage.VARIATION_POINT__ALTERNATIVES:
				getAlternatives().clear();
				return;
			case BindingPackage.VARIATION_POINT__KINDS:
				getKinds().clear();
				return;
			case BindingPackage.VARIATION_POINT__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case BindingPackage.VARIATION_POINT__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case BindingPackage.VARIATION_POINT__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case BindingPackage.VARIATION_POINT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case BindingPackage.VARIATION_POINT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case BindingPackage.VARIATION_POINT__SIGNATURES:
				getSignatures().clear();
				return;
			case BindingPackage.VARIATION_POINT__LIFECYCLES:
				getLifecycles().clear();
				return;
			case BindingPackage.VARIATION_POINT__SOJOURNS:
				getSojourns().clear();
				return;
			case BindingPackage.VARIATION_POINT__ROLES:
				getRoles().clear();
				return;
			case BindingPackage.VARIATION_POINT__WORK:
				getWork().clear();
				return;
			case BindingPackage.VARIATION_POINT__ELEMENT:
				setElement((VariableElement)null);
				return;
			case BindingPackage.VARIATION_POINT__BINDING_MODE:
				setBindingMode(BINDING_MODE_EDEFAULT);
				return;
			case BindingPackage.VARIATION_POINT__BINDING_TIME:
				setBindingTime(BINDING_TIME_EDEFAULT);
				return;
			case BindingPackage.VARIATION_POINT__BINDING_TRIGGER:
				setBindingTrigger(BINDING_TRIGGER_EDEFAULT);
				return;
			case BindingPackage.VARIATION_POINT__CRITERIA:
				getCriteria().clear();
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
			case BindingPackage.VARIATION_POINT__ALTERNATIVES:
				return !getAlternatives().isEmpty();
			case BindingPackage.VARIATION_POINT__KINDS:
				return !getKinds().isEmpty();
			case BindingPackage.VARIATION_POINT__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case BindingPackage.VARIATION_POINT__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case BindingPackage.VARIATION_POINT__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case BindingPackage.VARIATION_POINT__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case BindingPackage.VARIATION_POINT__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case BindingPackage.VARIATION_POINT__SIGNATURES:
				return !getSignatures().isEmpty();
			case BindingPackage.VARIATION_POINT__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case BindingPackage.VARIATION_POINT__SOJOURNS:
				return !getSojourns().isEmpty();
			case BindingPackage.VARIATION_POINT__CURRENT:
				return !getCurrent().isEmpty();
			case BindingPackage.VARIATION_POINT__ROLES:
				return !getRoles().isEmpty();
			case BindingPackage.VARIATION_POINT__WORK:
				return !getWork().isEmpty();
			case BindingPackage.VARIATION_POINT__ELEMENT:
				return basicGetElement() != null;
			case BindingPackage.VARIATION_POINT__BINDING_MODE:
				return getBindingMode() != BINDING_MODE_EDEFAULT;
			case BindingPackage.VARIATION_POINT__BINDING_TIME:
				return getBindingTime() != BINDING_TIME_EDEFAULT;
			case BindingPackage.VARIATION_POINT__BINDING_TRIGGER:
				return BINDING_TRIGGER_EDEFAULT == null ? getBindingTrigger() != null : !BINDING_TRIGGER_EDEFAULT.equals(getBindingTrigger());
			case BindingPackage.VARIATION_POINT__CRITERIA:
				return !getCriteria().isEmpty();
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
				case BindingPackage.VARIATION_POINT__ALTERNATIVES: return AnalysisPackage.ALTERNATIVE_CATALOG__ALTERNATIVES;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case BindingPackage.VARIATION_POINT__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case BindingPackage.VARIATION_POINT__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case BindingPackage.VARIATION_POINT__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case BindingPackage.VARIATION_POINT__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case BindingPackage.VARIATION_POINT__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case BindingPackage.VARIATION_POINT__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case BindingPackage.VARIATION_POINT__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case BindingPackage.VARIATION_POINT__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case BindingPackage.VARIATION_POINT__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case BindingPackage.VARIATION_POINT__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case BindingPackage.VARIATION_POINT__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case BindingPackage.VARIATION_POINT__WORK: return WorkPackage.WORKABLE__WORK;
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
				case AnalysisPackage.ALTERNATIVE_CATALOG__ALTERNATIVES: return BindingPackage.VARIATION_POINT__ALTERNATIVES;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return BindingPackage.VARIATION_POINT__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return BindingPackage.VARIATION_POINT__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return BindingPackage.VARIATION_POINT__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return BindingPackage.VARIATION_POINT__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return BindingPackage.VARIATION_POINT__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return BindingPackage.VARIATION_POINT__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return BindingPackage.VARIATION_POINT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return BindingPackage.VARIATION_POINT__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return BindingPackage.VARIATION_POINT__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return BindingPackage.VARIATION_POINT__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return BindingPackage.VARIATION_POINT__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return BindingPackage.VARIATION_POINT__WORK;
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
				case WorkPackage.WORKABLE___GET_ALL_WORK: return BindingPackage.VARIATION_POINT___GET_ALL_WORK;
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
			case BindingPackage.VARIATION_POINT___GET_ALL_WORK:
				return getAllWork();
		}
		return super.eInvoke(operationID, arguments);
	}

} //VariationPointImpl
