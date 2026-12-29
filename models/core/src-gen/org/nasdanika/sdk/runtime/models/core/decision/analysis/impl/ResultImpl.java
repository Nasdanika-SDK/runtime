/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

import java.util.Collection;
import java.util.Date;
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

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Judgment;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Result;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.ResultEntry;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage.Literals;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.seal.EncryptedFeature;
import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;
import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;
import org.nasdanika.sdk.runtime.models.core.seal.Signature;
import org.nasdanika.sdk.runtime.models.core.seal.VariantFeature;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Result</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#getAttributes <em>Attributes</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#getComputed <em>Computed</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#getBasis <em>Basis</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#isConverged <em>Converged</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultImpl#getEntries <em>Entries</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ResultImpl extends NamedElementImpl implements Result {
	/**
	 * The default value of the '{@link #getComputed() <em>Computed</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getComputed()
	 * @generated
	 * @ordered
	 */
	protected static final Date COMPUTED_EDEFAULT = null;

	/**
	 * The default value of the '{@link #isConverged() <em>Converged</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isConverged()
	 * @generated
	 * @ordered
	 */
	protected static final boolean CONVERGED_EDEFAULT = true;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResultImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AnalysisPackage.Literals.RESULT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EMap<String, String> getAttributes() {
		return (EMap<String, String>)eDynamicGet(AnalysisPackage.RESULT__ATTRIBUTES, BasePackage.Literals.ATTRIBUTED__ATTRIBUTES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(AnalysisPackage.RESULT__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(AnalysisPackage.RESULT__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(AnalysisPackage.RESULT__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(AnalysisPackage.RESULT__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(AnalysisPackage.RESULT__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(AnalysisPackage.RESULT__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
	public Date getComputed() {
		return (Date)eDynamicGet(AnalysisPackage.RESULT__COMPUTED, AnalysisPackage.Literals.RESULT__COMPUTED, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setComputed(Date newComputed) {
		eDynamicSet(AnalysisPackage.RESULT__COMPUTED, AnalysisPackage.Literals.RESULT__COMPUTED, newComputed);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Judgment> getBasis() {
		return (EList<Judgment>)eDynamicGet(AnalysisPackage.RESULT__BASIS, AnalysisPackage.Literals.RESULT__BASIS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isConverged() {
		return (Boolean)eDynamicGet(AnalysisPackage.RESULT__CONVERGED, AnalysisPackage.Literals.RESULT__CONVERGED, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setConverged(boolean newConverged) {
		eDynamicSet(AnalysisPackage.RESULT__CONVERGED, AnalysisPackage.Literals.RESULT__CONVERGED, newConverged);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<ResultEntry> getEntries() {
		return (EList<ResultEntry>)eDynamicGet(AnalysisPackage.RESULT__ENTRIES, AnalysisPackage.Literals.RESULT__ENTRIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case AnalysisPackage.RESULT__ATTRIBUTES:
				return ((InternalEList<?>)getAttributes()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.RESULT__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.RESULT__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.RESULT__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.RESULT__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.RESULT__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.RESULT__ENTRIES:
				return ((InternalEList<?>)getEntries()).basicRemove(otherEnd, msgs);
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
			case AnalysisPackage.RESULT__ATTRIBUTES:
				if (coreType) return getAttributes();
				else return getAttributes().map();
			case AnalysisPackage.RESULT__ACCESS_CONTROL:
				return getAccessControl();
			case AnalysisPackage.RESULT__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case AnalysisPackage.RESULT__VARIANT_FEATURES:
				return getVariantFeatures();
			case AnalysisPackage.RESULT__SIGNATURES:
				return getSignatures();
			case AnalysisPackage.RESULT__LIFECYCLES:
				return getLifecycles();
			case AnalysisPackage.RESULT__SOJOURNS:
				return getSojourns();
			case AnalysisPackage.RESULT__CURRENT:
				return getCurrent();
			case AnalysisPackage.RESULT__COMPUTED:
				return getComputed();
			case AnalysisPackage.RESULT__BASIS:
				return getBasis();
			case AnalysisPackage.RESULT__CONVERGED:
				return isConverged();
			case AnalysisPackage.RESULT__ENTRIES:
				return getEntries();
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
			case AnalysisPackage.RESULT__ATTRIBUTES:
				((EStructuralFeature.Setting)getAttributes()).set(newValue);
				return;
			case AnalysisPackage.RESULT__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case AnalysisPackage.RESULT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case AnalysisPackage.RESULT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case AnalysisPackage.RESULT__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case AnalysisPackage.RESULT__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case AnalysisPackage.RESULT__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case AnalysisPackage.RESULT__COMPUTED:
				setComputed((Date)newValue);
				return;
			case AnalysisPackage.RESULT__BASIS:
				getBasis().clear();
				getBasis().addAll((Collection<? extends Judgment>)newValue);
				return;
			case AnalysisPackage.RESULT__CONVERGED:
				setConverged((Boolean)newValue);
				return;
			case AnalysisPackage.RESULT__ENTRIES:
				getEntries().clear();
				getEntries().addAll((Collection<? extends ResultEntry>)newValue);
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
			case AnalysisPackage.RESULT__ATTRIBUTES:
				getAttributes().clear();
				return;
			case AnalysisPackage.RESULT__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case AnalysisPackage.RESULT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case AnalysisPackage.RESULT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case AnalysisPackage.RESULT__SIGNATURES:
				getSignatures().clear();
				return;
			case AnalysisPackage.RESULT__LIFECYCLES:
				getLifecycles().clear();
				return;
			case AnalysisPackage.RESULT__SOJOURNS:
				getSojourns().clear();
				return;
			case AnalysisPackage.RESULT__COMPUTED:
				setComputed(COMPUTED_EDEFAULT);
				return;
			case AnalysisPackage.RESULT__BASIS:
				getBasis().clear();
				return;
			case AnalysisPackage.RESULT__CONVERGED:
				setConverged(CONVERGED_EDEFAULT);
				return;
			case AnalysisPackage.RESULT__ENTRIES:
				getEntries().clear();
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
			case AnalysisPackage.RESULT__ATTRIBUTES:
				return !getAttributes().isEmpty();
			case AnalysisPackage.RESULT__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case AnalysisPackage.RESULT__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case AnalysisPackage.RESULT__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case AnalysisPackage.RESULT__SIGNATURES:
				return !getSignatures().isEmpty();
			case AnalysisPackage.RESULT__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case AnalysisPackage.RESULT__SOJOURNS:
				return !getSojourns().isEmpty();
			case AnalysisPackage.RESULT__CURRENT:
				return !getCurrent().isEmpty();
			case AnalysisPackage.RESULT__COMPUTED:
				return COMPUTED_EDEFAULT == null ? getComputed() != null : !COMPUTED_EDEFAULT.equals(getComputed());
			case AnalysisPackage.RESULT__BASIS:
				return !getBasis().isEmpty();
			case AnalysisPackage.RESULT__CONVERGED:
				return isConverged() != CONVERGED_EDEFAULT;
			case AnalysisPackage.RESULT__ENTRIES:
				return !getEntries().isEmpty();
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
		if (baseClass == Attributed.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.RESULT__ATTRIBUTES: return BasePackage.ATTRIBUTED__ATTRIBUTES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.RESULT__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.RESULT__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case AnalysisPackage.RESULT__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case AnalysisPackage.RESULT__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.RESULT__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case AnalysisPackage.RESULT__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case AnalysisPackage.RESULT__CURRENT: return LifecyclePackage.STAGED__CURRENT;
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
		if (baseClass == Attributed.class) {
			switch (baseFeatureID) {
				case BasePackage.ATTRIBUTED__ATTRIBUTES: return AnalysisPackage.RESULT__ATTRIBUTES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return AnalysisPackage.RESULT__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return AnalysisPackage.RESULT__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return AnalysisPackage.RESULT__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return AnalysisPackage.RESULT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return AnalysisPackage.RESULT__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return AnalysisPackage.RESULT__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return AnalysisPackage.RESULT__CURRENT;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //ResultImpl
