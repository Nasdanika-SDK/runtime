/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparison;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Comparison</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ComparisonImpl#getContext <em>Context</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class ComparisonImpl extends JudgmentImpl implements Comparison {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ComparisonImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AnalysisPackage.Literals.COMPARISON;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractCriterion getContext() {
		return (AbstractCriterion)eDynamicGet(AnalysisPackage.COMPARISON__CONTEXT, AnalysisPackage.Literals.COMPARISON__CONTEXT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractCriterion basicGetContext() {
		return (AbstractCriterion)eDynamicGet(AnalysisPackage.COMPARISON__CONTEXT, AnalysisPackage.Literals.COMPARISON__CONTEXT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setContext(AbstractCriterion newContext) {
		eDynamicSet(AnalysisPackage.COMPARISON__CONTEXT, AnalysisPackage.Literals.COMPARISON__CONTEXT, newContext);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AnalysisPackage.COMPARISON__CONTEXT:
				if (resolve) return getContext();
				return basicGetContext();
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
			case AnalysisPackage.COMPARISON__CONTEXT:
				setContext((AbstractCriterion)newValue);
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
			case AnalysisPackage.COMPARISON__CONTEXT:
				setContext((AbstractCriterion)null);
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
			case AnalysisPackage.COMPARISON__CONTEXT:
				return basicGetContext() != null;
		}
		return super.eIsSet(featureID);
	}

} //ComparisonImpl
