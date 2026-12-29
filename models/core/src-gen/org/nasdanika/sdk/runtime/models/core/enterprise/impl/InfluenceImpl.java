/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.Influence;

import org.nasdanika.sdk.runtime.models.core.related.impl.RelationshipImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Influence</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.InfluenceImpl#isHinders <em>Hinders</em>}</li>
 * </ul>
 *
 * @generated
 */
public class InfluenceImpl extends RelationshipImpl implements Influence {
	/**
	 * The default value of the '{@link #isHinders() <em>Hinders</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isHinders()
	 * @generated
	 * @ordered
	 */
	protected static final boolean HINDERS_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected InfluenceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EnterprisePackage.Literals.INFLUENCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isHinders() {
		return (Boolean)eDynamicGet(EnterprisePackage.INFLUENCE__HINDERS, EnterprisePackage.Literals.INFLUENCE__HINDERS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setHinders(boolean newHinders) {
		eDynamicSet(EnterprisePackage.INFLUENCE__HINDERS, EnterprisePackage.Literals.INFLUENCE__HINDERS, newHinders);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case EnterprisePackage.INFLUENCE__HINDERS:
				return isHinders();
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
			case EnterprisePackage.INFLUENCE__HINDERS:
				setHinders((Boolean)newValue);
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
			case EnterprisePackage.INFLUENCE__HINDERS:
				setHinders(HINDERS_EDEFAULT);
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
			case EnterprisePackage.INFLUENCE__HINDERS:
				return isHinders() != HINDERS_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //InfluenceImpl
