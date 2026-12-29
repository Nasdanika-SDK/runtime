/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.DirectWeight;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Direct Weight</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.DirectWeightImpl#getCriterion <em>Criterion</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.DirectWeightImpl#getWeight <em>Weight</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DirectWeightImpl extends JudgmentImpl implements DirectWeight {
	/**
	 * The default value of the '{@link #getWeight() <em>Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWeight()
	 * @generated
	 * @ordered
	 */
	protected static final double WEIGHT_EDEFAULT = 0.0;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DirectWeightImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AnalysisPackage.Literals.DIRECT_WEIGHT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractCriterion getCriterion() {
		return (AbstractCriterion)eDynamicGet(AnalysisPackage.DIRECT_WEIGHT__CRITERION, AnalysisPackage.Literals.DIRECT_WEIGHT__CRITERION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractCriterion basicGetCriterion() {
		return (AbstractCriterion)eDynamicGet(AnalysisPackage.DIRECT_WEIGHT__CRITERION, AnalysisPackage.Literals.DIRECT_WEIGHT__CRITERION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCriterion(AbstractCriterion newCriterion) {
		eDynamicSet(AnalysisPackage.DIRECT_WEIGHT__CRITERION, AnalysisPackage.Literals.DIRECT_WEIGHT__CRITERION, newCriterion);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public double getWeight() {
		return (Double)eDynamicGet(AnalysisPackage.DIRECT_WEIGHT__WEIGHT, AnalysisPackage.Literals.DIRECT_WEIGHT__WEIGHT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setWeight(double newWeight) {
		eDynamicSet(AnalysisPackage.DIRECT_WEIGHT__WEIGHT, AnalysisPackage.Literals.DIRECT_WEIGHT__WEIGHT, newWeight);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AnalysisPackage.DIRECT_WEIGHT__CRITERION:
				if (resolve) return getCriterion();
				return basicGetCriterion();
			case AnalysisPackage.DIRECT_WEIGHT__WEIGHT:
				return getWeight();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case AnalysisPackage.DIRECT_WEIGHT__CRITERION:
				setCriterion((AbstractCriterion)newValue);
				return;
			case AnalysisPackage.DIRECT_WEIGHT__WEIGHT:
				setWeight((Double)newValue);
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
			case AnalysisPackage.DIRECT_WEIGHT__CRITERION:
				setCriterion((AbstractCriterion)null);
				return;
			case AnalysisPackage.DIRECT_WEIGHT__WEIGHT:
				setWeight(WEIGHT_EDEFAULT);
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
			case AnalysisPackage.DIRECT_WEIGHT__CRITERION:
				return basicGetCriterion() != null;
			case AnalysisPackage.DIRECT_WEIGHT__WEIGHT:
				return getWeight() != WEIGHT_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //DirectWeightImpl
