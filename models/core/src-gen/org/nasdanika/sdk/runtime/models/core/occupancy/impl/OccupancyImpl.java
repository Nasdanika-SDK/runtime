/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;
import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Occupancy</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.OccupancyImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.OccupancyImpl#getSubject <em>Subject</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.OccupancyImpl#getPredecessors <em>Predecessors</em>}</li>
 * </ul>
 *
 * @generated
 */
public class OccupancyImpl extends RegionImpl implements Occupancy {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected OccupancyImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return OccupancyPackage.Literals.OCCUPANCY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(OccupancyPackage.OCCUPANCY__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Situated getSubject() {
		return (Situated)eDynamicGet(OccupancyPackage.OCCUPANCY__SUBJECT, OccupancyPackage.Literals.OCCUPANCY__SUBJECT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Situated basicGetSubject() {
		return (Situated)eDynamicGet(OccupancyPackage.OCCUPANCY__SUBJECT, OccupancyPackage.Literals.OCCUPANCY__SUBJECT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetSubject(Situated newSubject, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newSubject, OccupancyPackage.OCCUPANCY__SUBJECT, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSubject(Situated newSubject) {
		eDynamicSet(OccupancyPackage.OCCUPANCY__SUBJECT, OccupancyPackage.Literals.OCCUPANCY__SUBJECT, newSubject);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getPredecessors() {
		return (EList<Occupancy>)eDynamicGet(OccupancyPackage.OCCUPANCY__PREDECESSORS, OccupancyPackage.Literals.OCCUPANCY__PREDECESSORS, true, true);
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
			case OccupancyPackage.OCCUPANCY__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case OccupancyPackage.OCCUPANCY__SUBJECT:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetSubject((Situated)otherEnd, msgs);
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
			case OccupancyPackage.OCCUPANCY__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case OccupancyPackage.OCCUPANCY__SUBJECT:
				return basicSetSubject(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
			case OccupancyPackage.OCCUPANCY__SUBJECT:
				return eInternalContainer().eInverseRemove(this, OccupancyPackage.SITUATED__OCCUPANCIES, Situated.class, msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case OccupancyPackage.OCCUPANCY__RELATIONSHIPS:
				return getRelationships();
			case OccupancyPackage.OCCUPANCY__SUBJECT:
				if (resolve) return getSubject();
				return basicGetSubject();
			case OccupancyPackage.OCCUPANCY__PREDECESSORS:
				return getPredecessors();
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
			case OccupancyPackage.OCCUPANCY__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case OccupancyPackage.OCCUPANCY__SUBJECT:
				setSubject((Situated)newValue);
				return;
			case OccupancyPackage.OCCUPANCY__PREDECESSORS:
				getPredecessors().clear();
				getPredecessors().addAll((Collection<? extends Occupancy>)newValue);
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
			case OccupancyPackage.OCCUPANCY__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case OccupancyPackage.OCCUPANCY__SUBJECT:
				setSubject((Situated)null);
				return;
			case OccupancyPackage.OCCUPANCY__PREDECESSORS:
				getPredecessors().clear();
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
			case OccupancyPackage.OCCUPANCY__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case OccupancyPackage.OCCUPANCY__SUBJECT:
				return basicGetSubject() != null;
			case OccupancyPackage.OCCUPANCY__PREDECESSORS:
				return !getPredecessors().isEmpty();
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
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case OccupancyPackage.OCCUPANCY__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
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
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return OccupancyPackage.OCCUPANCY__RELATIONSHIPS;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //OccupancyImpl
