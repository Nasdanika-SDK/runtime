/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Position;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Dimension</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.DimensionImpl#getUnit <em>Unit</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.DimensionImpl#getComparator <em>Comparator</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.DimensionImpl#getPositions <em>Positions</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.DimensionImpl#getComparison <em>Comparison</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DimensionImpl extends AbstractDimensionImpl implements Dimension {
	/**
	 * The default value of the '{@link #getUnit() <em>Unit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getUnit()
	 * @generated
	 * @ordered
	 */
	protected static final String UNIT_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getComparator() <em>Comparator</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getComparator()
	 * @generated
	 * @ordered
	 */
	protected static final String COMPARATOR_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DimensionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return OccupancyPackage.Literals.DIMENSION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getUnit() {
		return (String)eDynamicGet(OccupancyPackage.DIMENSION__UNIT, OccupancyPackage.Literals.DIMENSION__UNIT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setUnit(String newUnit) {
		eDynamicSet(OccupancyPackage.DIMENSION__UNIT, OccupancyPackage.Literals.DIMENSION__UNIT, newUnit);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getComparator() {
		return (String)eDynamicGet(OccupancyPackage.DIMENSION__COMPARATOR, OccupancyPackage.Literals.DIMENSION__COMPARATOR, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setComparator(String newComparator) {
		eDynamicSet(OccupancyPackage.DIMENSION__COMPARATOR, OccupancyPackage.Literals.DIMENSION__COMPARATOR, newComparator);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Position> getPositions() {
		return (EList<Position>)eDynamicGet(OccupancyPackage.DIMENSION__POSITIONS, OccupancyPackage.Literals.DIMENSION__POSITIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Evaluator getComparison() {
		return (Evaluator)eDynamicGet(OccupancyPackage.DIMENSION__COMPARISON, OccupancyPackage.Literals.DIMENSION__COMPARISON, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetComparison(Evaluator newComparison, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newComparison, OccupancyPackage.DIMENSION__COMPARISON, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setComparison(Evaluator newComparison) {
		eDynamicSet(OccupancyPackage.DIMENSION__COMPARISON, OccupancyPackage.Literals.DIMENSION__COMPARISON, newComparison);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case OccupancyPackage.DIMENSION__POSITIONS:
				return ((InternalEList<?>)getPositions()).basicRemove(otherEnd, msgs);
			case OccupancyPackage.DIMENSION__COMPARISON:
				return basicSetComparison(null, msgs);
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
			case OccupancyPackage.DIMENSION__UNIT:
				return getUnit();
			case OccupancyPackage.DIMENSION__COMPARATOR:
				return getComparator();
			case OccupancyPackage.DIMENSION__POSITIONS:
				return getPositions();
			case OccupancyPackage.DIMENSION__COMPARISON:
				return getComparison();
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
			case OccupancyPackage.DIMENSION__UNIT:
				setUnit((String)newValue);
				return;
			case OccupancyPackage.DIMENSION__COMPARATOR:
				setComparator((String)newValue);
				return;
			case OccupancyPackage.DIMENSION__POSITIONS:
				getPositions().clear();
				getPositions().addAll((Collection<? extends Position>)newValue);
				return;
			case OccupancyPackage.DIMENSION__COMPARISON:
				setComparison((Evaluator)newValue);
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
			case OccupancyPackage.DIMENSION__UNIT:
				setUnit(UNIT_EDEFAULT);
				return;
			case OccupancyPackage.DIMENSION__COMPARATOR:
				setComparator(COMPARATOR_EDEFAULT);
				return;
			case OccupancyPackage.DIMENSION__POSITIONS:
				getPositions().clear();
				return;
			case OccupancyPackage.DIMENSION__COMPARISON:
				setComparison((Evaluator)null);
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
			case OccupancyPackage.DIMENSION__UNIT:
				return UNIT_EDEFAULT == null ? getUnit() != null : !UNIT_EDEFAULT.equals(getUnit());
			case OccupancyPackage.DIMENSION__COMPARATOR:
				return COMPARATOR_EDEFAULT == null ? getComparator() != null : !COMPARATOR_EDEFAULT.equals(getComparator());
			case OccupancyPackage.DIMENSION__POSITIONS:
				return !getPositions().isEmpty();
			case OccupancyPackage.DIMENSION__COMPARISON:
				return getComparison() != null;
		}
		return super.eIsSet(featureID);
	}

} //DimensionImpl
