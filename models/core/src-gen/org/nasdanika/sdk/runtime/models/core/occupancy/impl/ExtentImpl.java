/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl;

import org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Extent</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.ExtentImpl#getDimension <em>Dimension</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.ExtentImpl#getStart <em>Start</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.ExtentImpl#getEnd <em>End</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.ExtentImpl#isStartExclusive <em>Start Exclusive</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.ExtentImpl#isEndExclusive <em>End Exclusive</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ExtentImpl extends ModelElementImpl implements Extent {
	/**
	 * The default value of the '{@link #isStartExclusive() <em>Start Exclusive</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isStartExclusive()
	 * @generated
	 * @ordered
	 */
	protected static final boolean START_EXCLUSIVE_EDEFAULT = false;

	/**
	 * The default value of the '{@link #isEndExclusive() <em>End Exclusive</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isEndExclusive()
	 * @generated
	 * @ordered
	 */
	protected static final boolean END_EXCLUSIVE_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ExtentImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return OccupancyPackage.Literals.EXTENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractDimension getDimension() {
		return (AbstractDimension)eDynamicGet(OccupancyPackage.EXTENT__DIMENSION, OccupancyPackage.Literals.EXTENT__DIMENSION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractDimension basicGetDimension() {
		return (AbstractDimension)eDynamicGet(OccupancyPackage.EXTENT__DIMENSION, OccupancyPackage.Literals.EXTENT__DIMENSION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDimension(AbstractDimension newDimension) {
		eDynamicSet(OccupancyPackage.EXTENT__DIMENSION, OccupancyPackage.Literals.EXTENT__DIMENSION, newDimension);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Coordinate getStart() {
		return (Coordinate)eDynamicGet(OccupancyPackage.EXTENT__START, OccupancyPackage.Literals.EXTENT__START, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetStart(Coordinate newStart, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newStart, OccupancyPackage.EXTENT__START, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStart(Coordinate newStart) {
		eDynamicSet(OccupancyPackage.EXTENT__START, OccupancyPackage.Literals.EXTENT__START, newStart);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Coordinate getEnd() {
		return (Coordinate)eDynamicGet(OccupancyPackage.EXTENT__END, OccupancyPackage.Literals.EXTENT__END, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetEnd(Coordinate newEnd, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newEnd, OccupancyPackage.EXTENT__END, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setEnd(Coordinate newEnd) {
		eDynamicSet(OccupancyPackage.EXTENT__END, OccupancyPackage.Literals.EXTENT__END, newEnd);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isStartExclusive() {
		return (Boolean)eDynamicGet(OccupancyPackage.EXTENT__START_EXCLUSIVE, OccupancyPackage.Literals.EXTENT__START_EXCLUSIVE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStartExclusive(boolean newStartExclusive) {
		eDynamicSet(OccupancyPackage.EXTENT__START_EXCLUSIVE, OccupancyPackage.Literals.EXTENT__START_EXCLUSIVE, newStartExclusive);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isEndExclusive() {
		return (Boolean)eDynamicGet(OccupancyPackage.EXTENT__END_EXCLUSIVE, OccupancyPackage.Literals.EXTENT__END_EXCLUSIVE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setEndExclusive(boolean newEndExclusive) {
		eDynamicSet(OccupancyPackage.EXTENT__END_EXCLUSIVE, OccupancyPackage.Literals.EXTENT__END_EXCLUSIVE, newEndExclusive);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case OccupancyPackage.EXTENT__START:
				return basicSetStart(null, msgs);
			case OccupancyPackage.EXTENT__END:
				return basicSetEnd(null, msgs);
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
			case OccupancyPackage.EXTENT__DIMENSION:
				if (resolve) return getDimension();
				return basicGetDimension();
			case OccupancyPackage.EXTENT__START:
				return getStart();
			case OccupancyPackage.EXTENT__END:
				return getEnd();
			case OccupancyPackage.EXTENT__START_EXCLUSIVE:
				return isStartExclusive();
			case OccupancyPackage.EXTENT__END_EXCLUSIVE:
				return isEndExclusive();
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
			case OccupancyPackage.EXTENT__DIMENSION:
				setDimension((AbstractDimension)newValue);
				return;
			case OccupancyPackage.EXTENT__START:
				setStart((Coordinate)newValue);
				return;
			case OccupancyPackage.EXTENT__END:
				setEnd((Coordinate)newValue);
				return;
			case OccupancyPackage.EXTENT__START_EXCLUSIVE:
				setStartExclusive((Boolean)newValue);
				return;
			case OccupancyPackage.EXTENT__END_EXCLUSIVE:
				setEndExclusive((Boolean)newValue);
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
			case OccupancyPackage.EXTENT__DIMENSION:
				setDimension((AbstractDimension)null);
				return;
			case OccupancyPackage.EXTENT__START:
				setStart((Coordinate)null);
				return;
			case OccupancyPackage.EXTENT__END:
				setEnd((Coordinate)null);
				return;
			case OccupancyPackage.EXTENT__START_EXCLUSIVE:
				setStartExclusive(START_EXCLUSIVE_EDEFAULT);
				return;
			case OccupancyPackage.EXTENT__END_EXCLUSIVE:
				setEndExclusive(END_EXCLUSIVE_EDEFAULT);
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
			case OccupancyPackage.EXTENT__DIMENSION:
				return basicGetDimension() != null;
			case OccupancyPackage.EXTENT__START:
				return getStart() != null;
			case OccupancyPackage.EXTENT__END:
				return getEnd() != null;
			case OccupancyPackage.EXTENT__START_EXCLUSIVE:
				return isStartExclusive() != START_EXCLUSIVE_EDEFAULT;
			case OccupancyPackage.EXTENT__END_EXCLUSIVE:
				return isEndExclusive() != END_EXCLUSIVE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //ExtentImpl
