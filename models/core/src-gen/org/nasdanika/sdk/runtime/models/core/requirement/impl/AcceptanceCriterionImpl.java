/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl;

import org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;
import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethod;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Acceptance Criterion</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AcceptanceCriterionImpl#getStatement <em>Statement</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AcceptanceCriterionImpl#getMethod <em>Method</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AcceptanceCriterionImpl extends ModelElementImpl implements AcceptanceCriterion {
	/**
	 * The default value of the '{@link #getStatement() <em>Statement</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStatement()
	 * @generated
	 * @ordered
	 */
	protected static final String STATEMENT_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AcceptanceCriterionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RequirementPackage.Literals.ACCEPTANCE_CRITERION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getStatement() {
		return (String)eDynamicGet(RequirementPackage.ACCEPTANCE_CRITERION__STATEMENT, RequirementPackage.Literals.ACCEPTANCE_CRITERION__STATEMENT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStatement(String newStatement) {
		eDynamicSet(RequirementPackage.ACCEPTANCE_CRITERION__STATEMENT, RequirementPackage.Literals.ACCEPTANCE_CRITERION__STATEMENT, newStatement);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VerificationMethod getMethod() {
		return (VerificationMethod)eDynamicGet(RequirementPackage.ACCEPTANCE_CRITERION__METHOD, RequirementPackage.Literals.ACCEPTANCE_CRITERION__METHOD, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VerificationMethod basicGetMethod() {
		return (VerificationMethod)eDynamicGet(RequirementPackage.ACCEPTANCE_CRITERION__METHOD, RequirementPackage.Literals.ACCEPTANCE_CRITERION__METHOD, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMethod(VerificationMethod newMethod) {
		eDynamicSet(RequirementPackage.ACCEPTANCE_CRITERION__METHOD, RequirementPackage.Literals.ACCEPTANCE_CRITERION__METHOD, newMethod);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case RequirementPackage.ACCEPTANCE_CRITERION__STATEMENT:
				return getStatement();
			case RequirementPackage.ACCEPTANCE_CRITERION__METHOD:
				if (resolve) return getMethod();
				return basicGetMethod();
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
			case RequirementPackage.ACCEPTANCE_CRITERION__STATEMENT:
				setStatement((String)newValue);
				return;
			case RequirementPackage.ACCEPTANCE_CRITERION__METHOD:
				setMethod((VerificationMethod)newValue);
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
			case RequirementPackage.ACCEPTANCE_CRITERION__STATEMENT:
				setStatement(STATEMENT_EDEFAULT);
				return;
			case RequirementPackage.ACCEPTANCE_CRITERION__METHOD:
				setMethod((VerificationMethod)null);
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
			case RequirementPackage.ACCEPTANCE_CRITERION__STATEMENT:
				return STATEMENT_EDEFAULT == null ? getStatement() != null : !STATEMENT_EDEFAULT.equals(getStatement());
			case RequirementPackage.ACCEPTANCE_CRITERION__METHOD:
				return basicGetMethod() != null;
		}
		return super.eIsSet(featureID);
	}

} //AcceptanceCriterionImpl
