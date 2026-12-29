/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.ResultEntry;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Result Entry</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultEntryImpl#getComparand <em>Comparand</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultEntryImpl#getCriterion <em>Criterion</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.impl.ResultEntryImpl#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ResultEntryImpl extends MinimalEObjectImpl.Container implements ResultEntry {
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
	protected ResultEntryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AnalysisPackage.Literals.RESULT_ENTRY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected int eStaticFeatureCount() {
		return 0;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand getComparand() {
		return (Comparand)eDynamicGet(AnalysisPackage.RESULT_ENTRY__COMPARAND, AnalysisPackage.Literals.RESULT_ENTRY__COMPARAND, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparand basicGetComparand() {
		return (Comparand)eDynamicGet(AnalysisPackage.RESULT_ENTRY__COMPARAND, AnalysisPackage.Literals.RESULT_ENTRY__COMPARAND, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setComparand(Comparand newComparand) {
		eDynamicSet(AnalysisPackage.RESULT_ENTRY__COMPARAND, AnalysisPackage.Literals.RESULT_ENTRY__COMPARAND, newComparand);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractCriterion getCriterion() {
		return (AbstractCriterion)eDynamicGet(AnalysisPackage.RESULT_ENTRY__CRITERION, AnalysisPackage.Literals.RESULT_ENTRY__CRITERION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractCriterion basicGetCriterion() {
		return (AbstractCriterion)eDynamicGet(AnalysisPackage.RESULT_ENTRY__CRITERION, AnalysisPackage.Literals.RESULT_ENTRY__CRITERION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCriterion(AbstractCriterion newCriterion) {
		eDynamicSet(AnalysisPackage.RESULT_ENTRY__CRITERION, AnalysisPackage.Literals.RESULT_ENTRY__CRITERION, newCriterion);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getValue() {
		return (String)eDynamicGet(AnalysisPackage.RESULT_ENTRY__VALUE, AnalysisPackage.Literals.RESULT_ENTRY__VALUE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setValue(String newValue) {
		eDynamicSet(AnalysisPackage.RESULT_ENTRY__VALUE, AnalysisPackage.Literals.RESULT_ENTRY__VALUE, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case AnalysisPackage.RESULT_ENTRY__COMPARAND:
				if (resolve) return getComparand();
				return basicGetComparand();
			case AnalysisPackage.RESULT_ENTRY__CRITERION:
				if (resolve) return getCriterion();
				return basicGetCriterion();
			case AnalysisPackage.RESULT_ENTRY__VALUE:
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
			case AnalysisPackage.RESULT_ENTRY__COMPARAND:
				setComparand((Comparand)newValue);
				return;
			case AnalysisPackage.RESULT_ENTRY__CRITERION:
				setCriterion((AbstractCriterion)newValue);
				return;
			case AnalysisPackage.RESULT_ENTRY__VALUE:
				setValue((String)newValue);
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
			case AnalysisPackage.RESULT_ENTRY__COMPARAND:
				setComparand((Comparand)null);
				return;
			case AnalysisPackage.RESULT_ENTRY__CRITERION:
				setCriterion((AbstractCriterion)null);
				return;
			case AnalysisPackage.RESULT_ENTRY__VALUE:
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
			case AnalysisPackage.RESULT_ENTRY__COMPARAND:
				return basicGetComparand() != null;
			case AnalysisPackage.RESULT_ENTRY__CRITERION:
				return basicGetCriterion() != null;
			case AnalysisPackage.RESULT_ENTRY__VALUE:
				return VALUE_EDEFAULT == null ? getValue() != null : !VALUE_EDEFAULT.equals(getValue());
		}
		return super.eIsSet(featureID);
	}

} //ResultEntryImpl
