/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;
import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodReference;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Verification Method Reference</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodReferenceImpl#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @generated
 */
public class VerificationMethodReferenceImpl extends AbstractVerificationMethodImpl implements VerificationMethodReference {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected VerificationMethodReferenceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RequirementPackage.Literals.VERIFICATION_METHOD_REFERENCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractVerificationMethod getTarget() {
		return (AbstractVerificationMethod)eDynamicGet(RequirementPackage.VERIFICATION_METHOD_REFERENCE__TARGET, RequirementPackage.Literals.VERIFICATION_METHOD_REFERENCE__TARGET, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractVerificationMethod basicGetTarget() {
		return (AbstractVerificationMethod)eDynamicGet(RequirementPackage.VERIFICATION_METHOD_REFERENCE__TARGET, RequirementPackage.Literals.VERIFICATION_METHOD_REFERENCE__TARGET, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTarget(AbstractVerificationMethod newTarget) {
		eDynamicSet(RequirementPackage.VERIFICATION_METHOD_REFERENCE__TARGET, RequirementPackage.Literals.VERIFICATION_METHOD_REFERENCE__TARGET, newTarget);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case RequirementPackage.VERIFICATION_METHOD_REFERENCE__TARGET:
				if (resolve) return getTarget();
				return basicGetTarget();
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
			case RequirementPackage.VERIFICATION_METHOD_REFERENCE__TARGET:
				setTarget((AbstractVerificationMethod)newValue);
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
			case RequirementPackage.VERIFICATION_METHOD_REFERENCE__TARGET:
				setTarget((AbstractVerificationMethod)null);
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
			case RequirementPackage.VERIFICATION_METHOD_REFERENCE__TARGET:
				return basicGetTarget() != null;
		}
		return super.eIsSet(featureID);
	}

} //VerificationMethodReferenceImpl
