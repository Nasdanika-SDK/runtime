/**
 */
package org.nasdanika.sdk.runtime.models.core.iam.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl;

import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;
import org.nasdanika.sdk.runtime.models.core.iam.Permission;
import org.nasdanika.sdk.runtime.models.core.iam.Role;
import org.nasdanika.sdk.runtime.models.core.iam.Subject;

import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Subject</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.impl.SubjectImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.impl.SubjectImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.impl.SubjectImpl#getPermissions <em>Permissions</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class SubjectImpl extends ModelElementImpl implements Subject {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SubjectImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return IamPackage.Literals.SUBJECT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(IamPackage.SUBJECT__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(IamPackage.SUBJECT__ROLES, IamPackage.Literals.SUBJECT__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Permission> getPermissions() {
		return (EList<Permission>)eDynamicGet(IamPackage.SUBJECT__PERMISSIONS, IamPackage.Literals.SUBJECT__PERMISSIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case IamPackage.SUBJECT__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case IamPackage.SUBJECT__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case IamPackage.SUBJECT__PERMISSIONS:
				return ((InternalEList<?>)getPermissions()).basicRemove(otherEnd, msgs);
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
			case IamPackage.SUBJECT__OCCUPANCIES:
				return getOccupancies();
			case IamPackage.SUBJECT__ROLES:
				return getRoles();
			case IamPackage.SUBJECT__PERMISSIONS:
				return getPermissions();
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
			case IamPackage.SUBJECT__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case IamPackage.SUBJECT__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case IamPackage.SUBJECT__PERMISSIONS:
				getPermissions().clear();
				getPermissions().addAll((Collection<? extends Permission>)newValue);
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
			case IamPackage.SUBJECT__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case IamPackage.SUBJECT__ROLES:
				getRoles().clear();
				return;
			case IamPackage.SUBJECT__PERMISSIONS:
				getPermissions().clear();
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
			case IamPackage.SUBJECT__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case IamPackage.SUBJECT__ROLES:
				return !getRoles().isEmpty();
			case IamPackage.SUBJECT__PERMISSIONS:
				return !getPermissions().isEmpty();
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
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case IamPackage.SUBJECT__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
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
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return IamPackage.SUBJECT__OCCUPANCIES;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //SubjectImpl
