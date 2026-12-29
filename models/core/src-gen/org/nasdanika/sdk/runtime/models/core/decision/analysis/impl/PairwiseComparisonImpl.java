/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.PairwiseComparison;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Pairwise Comparison</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.PairwiseComparisonImpl#getFirst <em>First</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.PairwiseComparisonImpl#getSecond <em>Second</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.PairwiseComparisonImpl#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PairwiseComparisonImpl extends ComparisonImpl implements PairwiseComparison {
	/**
	 * The default value of the '{@link #getValue() <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValue()
	 * @generated
	 * @ordered
	 */
	protected static final double VALUE_EDEFAULT = 0.0;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PairwiseComparisonImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AnalysisPackage.Literals.PAIRWISE_COMPARISON;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand getFirst() {
		return (Comparand)eDynamicGet(AnalysisPackage.PAIRWISE_COMPARISON__FIRST, AnalysisPackage.Literals.PAIRWISE_COMPARISON__FIRST, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand basicGetFirst() {
		return (Comparand)eDynamicGet(AnalysisPackage.PAIRWISE_COMPARISON__FIRST, AnalysisPackage.Literals.PAIRWISE_COMPARISON__FIRST, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setFirst(Comparand newFirst) {
		eDynamicSet(AnalysisPackage.PAIRWISE_COMPARISON__FIRST, AnalysisPackage.Literals.PAIRWISE_COMPARISON__FIRST, newFirst);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand getSecond() {
		return (Comparand)eDynamicGet(AnalysisPackage.PAIRWISE_COMPARISON__SECOND, AnalysisPackage.Literals.PAIRWISE_COMPARISON__SECOND, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand basicGetSecond() {
		return (Comparand)eDynamicGet(AnalysisPackage.PAIRWISE_COMPARISON__SECOND, AnalysisPackage.Literals.PAIRWISE_COMPARISON__SECOND, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSecond(Comparand newSecond) {
		eDynamicSet(AnalysisPackage.PAIRWISE_COMPARISON__SECOND, AnalysisPackage.Literals.PAIRWISE_COMPARISON__SECOND, newSecond);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public double getValue() {
		return (Double)eDynamicGet(AnalysisPackage.PAIRWISE_COMPARISON__VALUE, AnalysisPackage.Literals.PAIRWISE_COMPARISON__VALUE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setValue(double newValue) {
		eDynamicSet(AnalysisPackage.PAIRWISE_COMPARISON__VALUE, AnalysisPackage.Literals.PAIRWISE_COMPARISON__VALUE, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AnalysisPackage.PAIRWISE_COMPARISON__FIRST:
				if (resolve) return getFirst();
				return basicGetFirst();
			case AnalysisPackage.PAIRWISE_COMPARISON__SECOND:
				if (resolve) return getSecond();
				return basicGetSecond();
			case AnalysisPackage.PAIRWISE_COMPARISON__VALUE:
				return getValue();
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
			case AnalysisPackage.PAIRWISE_COMPARISON__FIRST:
				setFirst((Comparand)newValue);
				return;
			case AnalysisPackage.PAIRWISE_COMPARISON__SECOND:
				setSecond((Comparand)newValue);
				return;
			case AnalysisPackage.PAIRWISE_COMPARISON__VALUE:
				setValue((Double)newValue);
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
			case AnalysisPackage.PAIRWISE_COMPARISON__FIRST:
				setFirst((Comparand)null);
				return;
			case AnalysisPackage.PAIRWISE_COMPARISON__SECOND:
				setSecond((Comparand)null);
				return;
			case AnalysisPackage.PAIRWISE_COMPARISON__VALUE:
				setValue(VALUE_EDEFAULT);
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
			case AnalysisPackage.PAIRWISE_COMPARISON__FIRST:
				return basicGetFirst() != null;
			case AnalysisPackage.PAIRWISE_COMPARISON__SECOND:
				return basicGetSecond() != null;
			case AnalysisPackage.PAIRWISE_COMPARISON__VALUE:
				return getValue() != VALUE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //PairwiseComparisonImpl
