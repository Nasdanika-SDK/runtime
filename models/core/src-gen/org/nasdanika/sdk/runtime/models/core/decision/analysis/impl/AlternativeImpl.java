/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.LinkedHashSet;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EcoreEList.UnmodifiableEList;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AlternativeCatalog;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Parameter;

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
 * An implementation of the model object '<em><b>Alternative</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getCatalog <em>Catalog</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getRepresents <em>Represents</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.AlternativeImpl#getParameters <em>Parameters</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AlternativeImpl extends NamedElementImpl implements Alternative {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AlternativeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AnalysisPackage.Literals.ALTERNATIVE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(AnalysisPackage.ALTERNATIVE__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(AnalysisPackage.ALTERNATIVE__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(AnalysisPackage.ALTERNATIVE__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(AnalysisPackage.ALTERNATIVE__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(AnalysisPackage.ALTERNATIVE__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(AnalysisPackage.ALTERNATIVE__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(AnalysisPackage.ALTERNATIVE__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(AnalysisPackage.ALTERNATIVE__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(AnalysisPackage.ALTERNATIVE__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
		return (EList<Role>)eDynamicGet(AnalysisPackage.ALTERNATIVE__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(AnalysisPackage.ALTERNATIVE__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AlternativeCatalog getCatalog() {
		return (AlternativeCatalog)eDynamicGet(AnalysisPackage.ALTERNATIVE__CATALOG, AnalysisPackage.Literals.ALTERNATIVE__CATALOG, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AlternativeCatalog basicGetCatalog() {
		return (AlternativeCatalog)eDynamicGet(AnalysisPackage.ALTERNATIVE__CATALOG, AnalysisPackage.Literals.ALTERNATIVE__CATALOG, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCatalog(AlternativeCatalog newCatalog, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newCatalog, AnalysisPackage.ALTERNATIVE__CATALOG, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCatalog(AlternativeCatalog newCatalog) {
		eDynamicSet(AnalysisPackage.ALTERNATIVE__CATALOG, AnalysisPackage.Literals.ALTERNATIVE__CATALOG, newCatalog);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EObject getRepresents() {
		return (EObject)eDynamicGet(AnalysisPackage.ALTERNATIVE__REPRESENTS, AnalysisPackage.Literals.ALTERNATIVE__REPRESENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EObject basicGetRepresents() {
		return (EObject)eDynamicGet(AnalysisPackage.ALTERNATIVE__REPRESENTS, AnalysisPackage.Literals.ALTERNATIVE__REPRESENTS, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setRepresents(EObject newRepresents) {
		eDynamicSet(AnalysisPackage.ALTERNATIVE__REPRESENTS, AnalysisPackage.Literals.ALTERNATIVE__REPRESENTS, newRepresents);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Parameter> getParameters() {
		return (EList<Parameter>)eDynamicGet(AnalysisPackage.ALTERNATIVE__PARAMETERS, AnalysisPackage.Literals.ALTERNATIVE__PARAMETERS, true, true);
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
			case AnalysisPackage.ALTERNATIVE__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__WORK:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getWork()).basicAdd(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__CATALOG:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetCatalog((AlternativeCatalog)otherEnd, msgs);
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
			case AnalysisPackage.ALTERNATIVE__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.ALTERNATIVE__CATALOG:
				return basicSetCatalog(null, msgs);
			case AnalysisPackage.ALTERNATIVE__PARAMETERS:
				return ((InternalEList<?>)getParameters()).basicRemove(otherEnd, msgs);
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
			case AnalysisPackage.ALTERNATIVE__CATALOG:
				return eInternalContainer().eInverseRemove(this, AnalysisPackage.ALTERNATIVE_CATALOG__ALTERNATIVES, AlternativeCatalog.class, msgs);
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
			case AnalysisPackage.ALTERNATIVE__KINDS:
				return getKinds();
			case AnalysisPackage.ALTERNATIVE__RELATIONSHIPS:
				return getRelationships();
			case AnalysisPackage.ALTERNATIVE__OCCUPANCIES:
				return getOccupancies();
			case AnalysisPackage.ALTERNATIVE__ACCESS_CONTROL:
				return getAccessControl();
			case AnalysisPackage.ALTERNATIVE__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case AnalysisPackage.ALTERNATIVE__VARIANT_FEATURES:
				return getVariantFeatures();
			case AnalysisPackage.ALTERNATIVE__SIGNATURES:
				return getSignatures();
			case AnalysisPackage.ALTERNATIVE__LIFECYCLES:
				return getLifecycles();
			case AnalysisPackage.ALTERNATIVE__SOJOURNS:
				return getSojourns();
			case AnalysisPackage.ALTERNATIVE__CURRENT:
				return getCurrent();
			case AnalysisPackage.ALTERNATIVE__ROLES:
				return getRoles();
			case AnalysisPackage.ALTERNATIVE__WORK:
				return getWork();
			case AnalysisPackage.ALTERNATIVE__CATALOG:
				if (resolve) return getCatalog();
				return basicGetCatalog();
			case AnalysisPackage.ALTERNATIVE__REPRESENTS:
				if (resolve) return getRepresents();
				return basicGetRepresents();
			case AnalysisPackage.ALTERNATIVE__PARAMETERS:
				return getParameters();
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
			case AnalysisPackage.ALTERNATIVE__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__CATALOG:
				setCatalog((AlternativeCatalog)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__REPRESENTS:
				setRepresents((EObject)newValue);
				return;
			case AnalysisPackage.ALTERNATIVE__PARAMETERS:
				getParameters().clear();
				getParameters().addAll((Collection<? extends Parameter>)newValue);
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
			case AnalysisPackage.ALTERNATIVE__KINDS:
				getKinds().clear();
				return;
			case AnalysisPackage.ALTERNATIVE__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case AnalysisPackage.ALTERNATIVE__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case AnalysisPackage.ALTERNATIVE__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case AnalysisPackage.ALTERNATIVE__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case AnalysisPackage.ALTERNATIVE__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case AnalysisPackage.ALTERNATIVE__SIGNATURES:
				getSignatures().clear();
				return;
			case AnalysisPackage.ALTERNATIVE__LIFECYCLES:
				getLifecycles().clear();
				return;
			case AnalysisPackage.ALTERNATIVE__SOJOURNS:
				getSojourns().clear();
				return;
			case AnalysisPackage.ALTERNATIVE__ROLES:
				getRoles().clear();
				return;
			case AnalysisPackage.ALTERNATIVE__WORK:
				getWork().clear();
				return;
			case AnalysisPackage.ALTERNATIVE__CATALOG:
				setCatalog((AlternativeCatalog)null);
				return;
			case AnalysisPackage.ALTERNATIVE__REPRESENTS:
				setRepresents((EObject)null);
				return;
			case AnalysisPackage.ALTERNATIVE__PARAMETERS:
				getParameters().clear();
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
			case AnalysisPackage.ALTERNATIVE__KINDS:
				return !getKinds().isEmpty();
			case AnalysisPackage.ALTERNATIVE__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case AnalysisPackage.ALTERNATIVE__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case AnalysisPackage.ALTERNATIVE__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case AnalysisPackage.ALTERNATIVE__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case AnalysisPackage.ALTERNATIVE__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case AnalysisPackage.ALTERNATIVE__SIGNATURES:
				return !getSignatures().isEmpty();
			case AnalysisPackage.ALTERNATIVE__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case AnalysisPackage.ALTERNATIVE__SOJOURNS:
				return !getSojourns().isEmpty();
			case AnalysisPackage.ALTERNATIVE__CURRENT:
				return !getCurrent().isEmpty();
			case AnalysisPackage.ALTERNATIVE__ROLES:
				return !getRoles().isEmpty();
			case AnalysisPackage.ALTERNATIVE__WORK:
				return !getWork().isEmpty();
			case AnalysisPackage.ALTERNATIVE__CATALOG:
				return basicGetCatalog() != null;
			case AnalysisPackage.ALTERNATIVE__REPRESENTS:
				return basicGetRepresents() != null;
			case AnalysisPackage.ALTERNATIVE__PARAMETERS:
				return !getParameters().isEmpty();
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
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ALTERNATIVE__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ALTERNATIVE__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ALTERNATIVE__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ALTERNATIVE__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ALTERNATIVE__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case AnalysisPackage.ALTERNATIVE__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case AnalysisPackage.ALTERNATIVE__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ALTERNATIVE__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case AnalysisPackage.ALTERNATIVE__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case AnalysisPackage.ALTERNATIVE__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ALTERNATIVE__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.ALTERNATIVE__WORK: return WorkPackage.WORKABLE__WORK;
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
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return AnalysisPackage.ALTERNATIVE__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return AnalysisPackage.ALTERNATIVE__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return AnalysisPackage.ALTERNATIVE__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return AnalysisPackage.ALTERNATIVE__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return AnalysisPackage.ALTERNATIVE__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return AnalysisPackage.ALTERNATIVE__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return AnalysisPackage.ALTERNATIVE__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return AnalysisPackage.ALTERNATIVE__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return AnalysisPackage.ALTERNATIVE__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return AnalysisPackage.ALTERNATIVE__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return AnalysisPackage.ALTERNATIVE__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return AnalysisPackage.ALTERNATIVE__WORK;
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
				case WorkPackage.WORKABLE___GET_ALL_WORK: return AnalysisPackage.ALTERNATIVE___GET_ALL_WORK;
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
			case AnalysisPackage.ALTERNATIVE___GET_ALL_WORK:
				return getAllWork();
		}
		return super.eInvoke(operationID, arguments);
	}

} //AlternativeImpl
