/**
 */
package org.nasdanika.sdk.runtime.models.core.role.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Role</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.role.impl.RoleImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.role.impl.RoleImpl#getAssignments <em>Assignments</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RoleImpl extends NamedElementImpl implements Role {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RoleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RolePackage.Literals.ROLE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(RolePackage.ROLE__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<RoleAssignment> getAssignments() {
		return (EList<RoleAssignment>)eDynamicGet(RolePackage.ROLE__ASSIGNMENTS, RolePackage.Literals.ROLE__ASSIGNMENTS, true, true);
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
			case RolePackage.ROLE__OCCUPANCIES:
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
			case RolePackage.ROLE__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case RolePackage.ROLE__ASSIGNMENTS:
				return ((InternalEList<?>)getAssignments()).basicRemove(otherEnd, msgs);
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
			case RolePackage.ROLE__OCCUPANCIES:
				return getOccupancies();
			case RolePackage.ROLE__ASSIGNMENTS:
				return getAssignments();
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
			case RolePackage.ROLE__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case RolePackage.ROLE__ASSIGNMENTS:
				getAssignments().clear();
				getAssignments().addAll((Collection<? extends RoleAssignment>)newValue);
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
			case RolePackage.ROLE__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case RolePackage.ROLE__ASSIGNMENTS:
				getAssignments().clear();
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
			case RolePackage.ROLE__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case RolePackage.ROLE__ASSIGNMENTS:
				return !getAssignments().isEmpty();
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
				case RolePackage.ROLE__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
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
				case OccupancyPackage.SITUATED__OCCUPANCIES: return RolePackage.ROLE__OCCUPANCIES;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //RoleImpl
