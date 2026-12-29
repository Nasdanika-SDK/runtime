/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

import java.util.Collection;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.NWiseComparison;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>NWise Comparison</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.NWiseComparisonImpl#getItems <em>Items</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.NWiseComparisonImpl#getBest <em>Best</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.NWiseComparisonImpl#getWorst <em>Worst</em>}</li>
 * </ul>
 *
 * @generated
 */
public class NWiseComparisonImpl extends ComparisonImpl implements NWiseComparison {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected NWiseComparisonImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AnalysisPackage.Literals.NWISE_COMPARISON;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Comparand> getItems() {
		return (EList<Comparand>)eDynamicGet(AnalysisPackage.NWISE_COMPARISON__ITEMS, AnalysisPackage.Literals.NWISE_COMPARISON__ITEMS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand getBest() {
		return (Comparand)eDynamicGet(AnalysisPackage.NWISE_COMPARISON__BEST, AnalysisPackage.Literals.NWISE_COMPARISON__BEST, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand basicGetBest() {
		return (Comparand)eDynamicGet(AnalysisPackage.NWISE_COMPARISON__BEST, AnalysisPackage.Literals.NWISE_COMPARISON__BEST, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBest(Comparand newBest) {
		eDynamicSet(AnalysisPackage.NWISE_COMPARISON__BEST, AnalysisPackage.Literals.NWISE_COMPARISON__BEST, newBest);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand getWorst() {
		return (Comparand)eDynamicGet(AnalysisPackage.NWISE_COMPARISON__WORST, AnalysisPackage.Literals.NWISE_COMPARISON__WORST, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand basicGetWorst() {
		return (Comparand)eDynamicGet(AnalysisPackage.NWISE_COMPARISON__WORST, AnalysisPackage.Literals.NWISE_COMPARISON__WORST, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setWorst(Comparand newWorst) {
		eDynamicSet(AnalysisPackage.NWISE_COMPARISON__WORST, AnalysisPackage.Literals.NWISE_COMPARISON__WORST, newWorst);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AnalysisPackage.NWISE_COMPARISON__ITEMS:
				return getItems();
			case AnalysisPackage.NWISE_COMPARISON__BEST:
				if (resolve) return getBest();
				return basicGetBest();
			case AnalysisPackage.NWISE_COMPARISON__WORST:
				if (resolve) return getWorst();
				return basicGetWorst();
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
			case AnalysisPackage.NWISE_COMPARISON__ITEMS:
				getItems().clear();
				getItems().addAll((Collection<? extends Comparand>)newValue);
				return;
			case AnalysisPackage.NWISE_COMPARISON__BEST:
				setBest((Comparand)newValue);
				return;
			case AnalysisPackage.NWISE_COMPARISON__WORST:
				setWorst((Comparand)newValue);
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
			case AnalysisPackage.NWISE_COMPARISON__ITEMS:
				getItems().clear();
				return;
			case AnalysisPackage.NWISE_COMPARISON__BEST:
				setBest((Comparand)null);
				return;
			case AnalysisPackage.NWISE_COMPARISON__WORST:
				setWorst((Comparand)null);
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
			case AnalysisPackage.NWISE_COMPARISON__ITEMS:
				return !getItems().isEmpty();
			case AnalysisPackage.NWISE_COMPARISON__BEST:
				return basicGetBest() != null;
			case AnalysisPackage.NWISE_COMPARISON__WORST:
				return basicGetWorst() != null;
		}
		return super.eIsSet(featureID);
	}

} //NWiseComparisonImpl
