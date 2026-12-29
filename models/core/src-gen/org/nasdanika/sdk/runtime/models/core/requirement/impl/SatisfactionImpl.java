/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.related.impl.RelationshipImpl;

import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction;
import org.nasdanika.sdk.runtime.models.core.requirement.Verifiable;
import org.nasdanika.sdk.runtime.models.core.requirement.Verification;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Satisfaction</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.SatisfactionImpl#getVerifications <em>Verifications</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.SatisfactionImpl#isPartial <em>Partial</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SatisfactionImpl extends RelationshipImpl implements Satisfaction {
	/**
	 * The default value of the '{@link #isPartial() <em>Partial</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isPartial()
	 * @generated
	 * @ordered
	 */
	protected static final boolean PARTIAL_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SatisfactionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RequirementPackage.Literals.SATISFACTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Verification> getVerifications() {
		return (EList<Verification>)eDynamicGet(RequirementPackage.SATISFACTION__VERIFICATIONS, RequirementPackage.Literals.VERIFIABLE__VERIFICATIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isPartial() {
		return (Boolean)eDynamicGet(RequirementPackage.SATISFACTION__PARTIAL, RequirementPackage.Literals.SATISFACTION__PARTIAL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPartial(boolean newPartial) {
		eDynamicSet(RequirementPackage.SATISFACTION__PARTIAL, RequirementPackage.Literals.SATISFACTION__PARTIAL, newPartial);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Boolean getVerdict() {
		return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getVerdict(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case RequirementPackage.SATISFACTION__VERIFICATIONS:
				return ((InternalEList<?>)getVerifications()).basicRemove(otherEnd, msgs);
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
			case RequirementPackage.SATISFACTION__VERIFICATIONS:
				return getVerifications();
			case RequirementPackage.SATISFACTION__PARTIAL:
				return isPartial();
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
			case RequirementPackage.SATISFACTION__VERIFICATIONS:
				getVerifications().clear();
				getVerifications().addAll((Collection<? extends Verification>)newValue);
				return;
			case RequirementPackage.SATISFACTION__PARTIAL:
				setPartial((Boolean)newValue);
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
			case RequirementPackage.SATISFACTION__VERIFICATIONS:
				getVerifications().clear();
				return;
			case RequirementPackage.SATISFACTION__PARTIAL:
				setPartial(PARTIAL_EDEFAULT);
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
			case RequirementPackage.SATISFACTION__VERIFICATIONS:
				return !getVerifications().isEmpty();
			case RequirementPackage.SATISFACTION__PARTIAL:
				return isPartial() != PARTIAL_EDEFAULT;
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
		if (baseClass == Verifiable.class) {
			switch (derivedFeatureID) {
				case RequirementPackage.SATISFACTION__VERIFICATIONS: return RequirementPackage.VERIFIABLE__VERIFICATIONS;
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
		if (baseClass == Verifiable.class) {
			switch (baseFeatureID) {
				case RequirementPackage.VERIFIABLE__VERIFICATIONS: return RequirementPackage.SATISFACTION__VERIFICATIONS;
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
		if (baseClass == Verifiable.class) {
			switch (baseOperationID) {
				case RequirementPackage.VERIFIABLE___GET_VERDICT: return RequirementPackage.SATISFACTION___GET_VERDICT;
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
			case RequirementPackage.SATISFACTION___GET_VERDICT:
				return getVerdict();
		}
		return super.eInvoke(operationID, arguments);
	}

} //SatisfactionImpl
