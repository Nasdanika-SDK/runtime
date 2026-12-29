/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

import java.util.Collection;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.EvidenceKind;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Evaluation</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.EvaluationImpl#getEvaluated <em>Evaluated</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.EvaluationImpl#getCriterion <em>Criterion</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.EvaluationImpl#getKind <em>Kind</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.EvaluationImpl#getValue <em>Value</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.EvaluationImpl#getEvidence <em>Evidence</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EvaluationImpl extends JudgmentImpl implements Evaluation {
	/**
	 * The default value of the '{@link #getKind() <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKind()
	 * @generated
	 * @ordered
	 */
	protected static final EvidenceKind KIND_EDEFAULT = EvidenceKind.JUDGED;

	/**
	 * The default value of the '{@link #getValue() <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValue()
	 * @generated
	 * @ordered
	 */
	protected static final String VALUE_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EvaluationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AnalysisPackage.Literals.EVALUATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand getEvaluated() {
		return (Comparand)eDynamicGet(AnalysisPackage.EVALUATION__EVALUATED, AnalysisPackage.Literals.EVALUATION__EVALUATED, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand basicGetEvaluated() {
		return (Comparand)eDynamicGet(AnalysisPackage.EVALUATION__EVALUATED, AnalysisPackage.Literals.EVALUATION__EVALUATED, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setEvaluated(Comparand newEvaluated) {
		eDynamicSet(AnalysisPackage.EVALUATION__EVALUATED, AnalysisPackage.Literals.EVALUATION__EVALUATED, newEvaluated);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractCriterion getCriterion() {
		return (AbstractCriterion)eDynamicGet(AnalysisPackage.EVALUATION__CRITERION, AnalysisPackage.Literals.EVALUATION__CRITERION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractCriterion basicGetCriterion() {
		return (AbstractCriterion)eDynamicGet(AnalysisPackage.EVALUATION__CRITERION, AnalysisPackage.Literals.EVALUATION__CRITERION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCriterion(AbstractCriterion newCriterion) {
		eDynamicSet(AnalysisPackage.EVALUATION__CRITERION, AnalysisPackage.Literals.EVALUATION__CRITERION, newCriterion);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EvidenceKind getKind() {
		return (EvidenceKind)eDynamicGet(AnalysisPackage.EVALUATION__KIND, AnalysisPackage.Literals.EVALUATION__KIND, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setKind(EvidenceKind newKind) {
		eDynamicSet(AnalysisPackage.EVALUATION__KIND, AnalysisPackage.Literals.EVALUATION__KIND, newKind);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getValue() {
		return (String)eDynamicGet(AnalysisPackage.EVALUATION__VALUE, AnalysisPackage.Literals.EVALUATION__VALUE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setValue(String newValue) {
		eDynamicSet(AnalysisPackage.EVALUATION__VALUE, AnalysisPackage.Literals.EVALUATION__VALUE, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EObject> getEvidence() {
		return (EList<EObject>)eDynamicGet(AnalysisPackage.EVALUATION__EVIDENCE, AnalysisPackage.Literals.EVALUATION__EVIDENCE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AnalysisPackage.EVALUATION__EVALUATED:
				if (resolve) return getEvaluated();
				return basicGetEvaluated();
			case AnalysisPackage.EVALUATION__CRITERION:
				if (resolve) return getCriterion();
				return basicGetCriterion();
			case AnalysisPackage.EVALUATION__KIND:
				return getKind();
			case AnalysisPackage.EVALUATION__VALUE:
				return getValue();
			case AnalysisPackage.EVALUATION__EVIDENCE:
				return getEvidence();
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
			case AnalysisPackage.EVALUATION__EVALUATED:
				setEvaluated((Comparand)newValue);
				return;
			case AnalysisPackage.EVALUATION__CRITERION:
				setCriterion((AbstractCriterion)newValue);
				return;
			case AnalysisPackage.EVALUATION__KIND:
				setKind((EvidenceKind)newValue);
				return;
			case AnalysisPackage.EVALUATION__VALUE:
				setValue((String)newValue);
				return;
			case AnalysisPackage.EVALUATION__EVIDENCE:
				getEvidence().clear();
				getEvidence().addAll((Collection<? extends EObject>)newValue);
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
			case AnalysisPackage.EVALUATION__EVALUATED:
				setEvaluated((Comparand)null);
				return;
			case AnalysisPackage.EVALUATION__CRITERION:
				setCriterion((AbstractCriterion)null);
				return;
			case AnalysisPackage.EVALUATION__KIND:
				setKind(KIND_EDEFAULT);
				return;
			case AnalysisPackage.EVALUATION__VALUE:
				setValue(VALUE_EDEFAULT);
				return;
			case AnalysisPackage.EVALUATION__EVIDENCE:
				getEvidence().clear();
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
			case AnalysisPackage.EVALUATION__EVALUATED:
				return basicGetEvaluated() != null;
			case AnalysisPackage.EVALUATION__CRITERION:
				return basicGetCriterion() != null;
			case AnalysisPackage.EVALUATION__KIND:
				return getKind() != KIND_EDEFAULT;
			case AnalysisPackage.EVALUATION__VALUE:
				return VALUE_EDEFAULT == null ? getValue() != null : !VALUE_EDEFAULT.equals(getValue());
			case AnalysisPackage.EVALUATION__EVIDENCE:
				return !getEvidence().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //EvaluationImpl
