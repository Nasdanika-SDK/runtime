/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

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

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Judgment;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage.Literals;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;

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
 * An implementation of the model object '<em><b>Judgment</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getExpert <em>Expert</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getDate <em>Date</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getConfidence <em>Confidence</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getRationale <em>Rationale</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.JudgmentImpl#getOverrides <em>Overrides</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class JudgmentImpl extends ModelElementImpl implements Judgment {
	/**
	 * The default value of the '{@link #getDate() <em>Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDate()
	 * @generated
	 * @ordered
	 */
	protected static final LocalDate DATE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getConfidence() <em>Confidence</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConfidence()
	 * @generated
	 * @ordered
	 */
	protected static final Double CONFIDENCE_EDEFAULT = null;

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
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected JudgmentImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AnalysisPackage.Literals.JUDGMENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(AnalysisPackage.JUDGMENT__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(AnalysisPackage.JUDGMENT__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(AnalysisPackage.JUDGMENT__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(AnalysisPackage.JUDGMENT__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(AnalysisPackage.JUDGMENT__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(AnalysisPackage.JUDGMENT__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(AnalysisPackage.JUDGMENT__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractActor getExpert() {
		return (AbstractActor)eDynamicGet(AnalysisPackage.JUDGMENT__EXPERT, AnalysisPackage.Literals.JUDGMENT__EXPERT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractActor basicGetExpert() {
		return (AbstractActor)eDynamicGet(AnalysisPackage.JUDGMENT__EXPERT, AnalysisPackage.Literals.JUDGMENT__EXPERT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setExpert(AbstractActor newExpert) {
		eDynamicSet(AnalysisPackage.JUDGMENT__EXPERT, AnalysisPackage.Literals.JUDGMENT__EXPERT, newExpert);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalDate getDate() {
		return (LocalDate)eDynamicGet(AnalysisPackage.JUDGMENT__DATE, AnalysisPackage.Literals.JUDGMENT__DATE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDate(LocalDate newDate) {
		eDynamicSet(AnalysisPackage.JUDGMENT__DATE, AnalysisPackage.Literals.JUDGMENT__DATE, newDate);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Double getConfidence() {
		return (Double)eDynamicGet(AnalysisPackage.JUDGMENT__CONFIDENCE, AnalysisPackage.Literals.JUDGMENT__CONFIDENCE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setConfidence(Double newConfidence) {
		eDynamicSet(AnalysisPackage.JUDGMENT__CONFIDENCE, AnalysisPackage.Literals.JUDGMENT__CONFIDENCE, newConfidence);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getRationale() {
		return (String)eDynamicGet(AnalysisPackage.JUDGMENT__RATIONALE, AnalysisPackage.Literals.JUDGMENT__RATIONALE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setRationale(String newRationale) {
		eDynamicSet(AnalysisPackage.JUDGMENT__RATIONALE, AnalysisPackage.Literals.JUDGMENT__RATIONALE, newRationale);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Judgment getOverrides() {
		return (Judgment)eDynamicGet(AnalysisPackage.JUDGMENT__OVERRIDES, AnalysisPackage.Literals.JUDGMENT__OVERRIDES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Judgment basicGetOverrides() {
		return (Judgment)eDynamicGet(AnalysisPackage.JUDGMENT__OVERRIDES, AnalysisPackage.Literals.JUDGMENT__OVERRIDES, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setOverrides(Judgment newOverrides) {
		eDynamicSet(AnalysisPackage.JUDGMENT__OVERRIDES, AnalysisPackage.Literals.JUDGMENT__OVERRIDES, newOverrides);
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
			case AnalysisPackage.JUDGMENT__WORK:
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
			case AnalysisPackage.JUDGMENT__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.JUDGMENT__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.JUDGMENT__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.JUDGMENT__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.JUDGMENT__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case AnalysisPackage.JUDGMENT__WORK:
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
			case AnalysisPackage.JUDGMENT__ACCESS_CONTROL:
				return getAccessControl();
			case AnalysisPackage.JUDGMENT__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case AnalysisPackage.JUDGMENT__VARIANT_FEATURES:
				return getVariantFeatures();
			case AnalysisPackage.JUDGMENT__SIGNATURES:
				return getSignatures();
			case AnalysisPackage.JUDGMENT__LIFECYCLES:
				return getLifecycles();
			case AnalysisPackage.JUDGMENT__SOJOURNS:
				return getSojourns();
			case AnalysisPackage.JUDGMENT__CURRENT:
				return getCurrent();
			case AnalysisPackage.JUDGMENT__WORK:
				return getWork();
			case AnalysisPackage.JUDGMENT__EXPERT:
				if (resolve) return getExpert();
				return basicGetExpert();
			case AnalysisPackage.JUDGMENT__DATE:
				return getDate();
			case AnalysisPackage.JUDGMENT__CONFIDENCE:
				return getConfidence();
			case AnalysisPackage.JUDGMENT__RATIONALE:
				return getRationale();
			case AnalysisPackage.JUDGMENT__OVERRIDES:
				if (resolve) return getOverrides();
				return basicGetOverrides();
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
			case AnalysisPackage.JUDGMENT__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case AnalysisPackage.JUDGMENT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case AnalysisPackage.JUDGMENT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case AnalysisPackage.JUDGMENT__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case AnalysisPackage.JUDGMENT__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case AnalysisPackage.JUDGMENT__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case AnalysisPackage.JUDGMENT__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case AnalysisPackage.JUDGMENT__EXPERT:
				setExpert((AbstractActor)newValue);
				return;
			case AnalysisPackage.JUDGMENT__DATE:
				setDate((LocalDate)newValue);
				return;
			case AnalysisPackage.JUDGMENT__CONFIDENCE:
				setConfidence((Double)newValue);
				return;
			case AnalysisPackage.JUDGMENT__RATIONALE:
				setRationale((String)newValue);
				return;
			case AnalysisPackage.JUDGMENT__OVERRIDES:
				setOverrides((Judgment)newValue);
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
			case AnalysisPackage.JUDGMENT__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case AnalysisPackage.JUDGMENT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case AnalysisPackage.JUDGMENT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case AnalysisPackage.JUDGMENT__SIGNATURES:
				getSignatures().clear();
				return;
			case AnalysisPackage.JUDGMENT__LIFECYCLES:
				getLifecycles().clear();
				return;
			case AnalysisPackage.JUDGMENT__SOJOURNS:
				getSojourns().clear();
				return;
			case AnalysisPackage.JUDGMENT__WORK:
				getWork().clear();
				return;
			case AnalysisPackage.JUDGMENT__EXPERT:
				setExpert((AbstractActor)null);
				return;
			case AnalysisPackage.JUDGMENT__DATE:
				setDate(DATE_EDEFAULT);
				return;
			case AnalysisPackage.JUDGMENT__CONFIDENCE:
				setConfidence(CONFIDENCE_EDEFAULT);
				return;
			case AnalysisPackage.JUDGMENT__RATIONALE:
				setRationale(RATIONALE_EDEFAULT);
				return;
			case AnalysisPackage.JUDGMENT__OVERRIDES:
				setOverrides((Judgment)null);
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
			case AnalysisPackage.JUDGMENT__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case AnalysisPackage.JUDGMENT__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case AnalysisPackage.JUDGMENT__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case AnalysisPackage.JUDGMENT__SIGNATURES:
				return !getSignatures().isEmpty();
			case AnalysisPackage.JUDGMENT__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case AnalysisPackage.JUDGMENT__SOJOURNS:
				return !getSojourns().isEmpty();
			case AnalysisPackage.JUDGMENT__CURRENT:
				return !getCurrent().isEmpty();
			case AnalysisPackage.JUDGMENT__WORK:
				return !getWork().isEmpty();
			case AnalysisPackage.JUDGMENT__EXPERT:
				return basicGetExpert() != null;
			case AnalysisPackage.JUDGMENT__DATE:
				return DATE_EDEFAULT == null ? getDate() != null : !DATE_EDEFAULT.equals(getDate());
			case AnalysisPackage.JUDGMENT__CONFIDENCE:
				return CONFIDENCE_EDEFAULT == null ? getConfidence() != null : !CONFIDENCE_EDEFAULT.equals(getConfidence());
			case AnalysisPackage.JUDGMENT__RATIONALE:
				return RATIONALE_EDEFAULT == null ? getRationale() != null : !RATIONALE_EDEFAULT.equals(getRationale());
			case AnalysisPackage.JUDGMENT__OVERRIDES:
				return basicGetOverrides() != null;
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
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.JUDGMENT__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.JUDGMENT__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case AnalysisPackage.JUDGMENT__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case AnalysisPackage.JUDGMENT__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.JUDGMENT__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case AnalysisPackage.JUDGMENT__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case AnalysisPackage.JUDGMENT__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case AnalysisPackage.JUDGMENT__WORK: return WorkPackage.WORKABLE__WORK;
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
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return AnalysisPackage.JUDGMENT__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return AnalysisPackage.JUDGMENT__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return AnalysisPackage.JUDGMENT__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return AnalysisPackage.JUDGMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return AnalysisPackage.JUDGMENT__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return AnalysisPackage.JUDGMENT__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return AnalysisPackage.JUDGMENT__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return AnalysisPackage.JUDGMENT__WORK;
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
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return AnalysisPackage.JUDGMENT___GET_ALL_WORK;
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
			case AnalysisPackage.JUDGMENT___GET_ALL_WORK:
				return getAllWork();
		}
		return super.eInvoke(operationID, arguments);
	}

} //JudgmentImpl
