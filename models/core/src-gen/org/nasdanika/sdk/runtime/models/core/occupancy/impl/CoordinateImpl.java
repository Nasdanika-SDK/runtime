/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl;

import org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Indeterminacy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Position;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Coordinate</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.CoordinateImpl#getDimension <em>Dimension</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.CoordinateImpl#getValue <em>Value</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.CoordinateImpl#getPosition <em>Position</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.occupancy.impl.CoordinateImpl#getIndeterminacy <em>Indeterminacy</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CoordinateImpl extends ModelElementImpl implements Coordinate {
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
	 * The default value of the '{@link #getIndeterminacy() <em>Indeterminacy</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIndeterminacy()
	 * @generated
	 * @ordered
	 */
	protected static final Indeterminacy INDETERMINACY_EDEFAULT = Indeterminacy.EXACT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CoordinateImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return OccupancyPackage.Literals.COORDINATE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractDimension getDimension() {
		return (AbstractDimension)eDynamicGet(OccupancyPackage.COORDINATE__DIMENSION, OccupancyPackage.Literals.COORDINATE__DIMENSION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractDimension basicGetDimension() {
		return (AbstractDimension)eDynamicGet(OccupancyPackage.COORDINATE__DIMENSION, OccupancyPackage.Literals.COORDINATE__DIMENSION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDimension(AbstractDimension newDimension) {
		eDynamicSet(OccupancyPackage.COORDINATE__DIMENSION, OccupancyPackage.Literals.COORDINATE__DIMENSION, newDimension);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getValue() {
		return (String)eDynamicGet(OccupancyPackage.COORDINATE__VALUE, OccupancyPackage.Literals.COORDINATE__VALUE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setValue(String newValue) {
		eDynamicSet(OccupancyPackage.COORDINATE__VALUE, OccupancyPackage.Literals.COORDINATE__VALUE, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Position getPosition() {
		return (Position)eDynamicGet(OccupancyPackage.COORDINATE__POSITION, OccupancyPackage.Literals.COORDINATE__POSITION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Position basicGetPosition() {
		return (Position)eDynamicGet(OccupancyPackage.COORDINATE__POSITION, OccupancyPackage.Literals.COORDINATE__POSITION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPosition(Position newPosition) {
		eDynamicSet(OccupancyPackage.COORDINATE__POSITION, OccupancyPackage.Literals.COORDINATE__POSITION, newPosition);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Indeterminacy getIndeterminacy() {
		return (Indeterminacy)eDynamicGet(OccupancyPackage.COORDINATE__INDETERMINACY, OccupancyPackage.Literals.COORDINATE__INDETERMINACY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setIndeterminacy(Indeterminacy newIndeterminacy) {
		eDynamicSet(OccupancyPackage.COORDINATE__INDETERMINACY, OccupancyPackage.Literals.COORDINATE__INDETERMINACY, newIndeterminacy);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case OccupancyPackage.COORDINATE__DIMENSION:
				if (resolve) return getDimension();
				return basicGetDimension();
			case OccupancyPackage.COORDINATE__VALUE:
				return getValue();
			case OccupancyPackage.COORDINATE__POSITION:
				if (resolve) return getPosition();
				return basicGetPosition();
			case OccupancyPackage.COORDINATE__INDETERMINACY:
				return getIndeterminacy();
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
			case OccupancyPackage.COORDINATE__DIMENSION:
				setDimension((AbstractDimension)newValue);
				return;
			case OccupancyPackage.COORDINATE__VALUE:
				setValue((String)newValue);
				return;
			case OccupancyPackage.COORDINATE__POSITION:
				setPosition((Position)newValue);
				return;
			case OccupancyPackage.COORDINATE__INDETERMINACY:
				setIndeterminacy((Indeterminacy)newValue);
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
			case OccupancyPackage.COORDINATE__DIMENSION:
				setDimension((AbstractDimension)null);
				return;
			case OccupancyPackage.COORDINATE__VALUE:
				setValue(VALUE_EDEFAULT);
				return;
			case OccupancyPackage.COORDINATE__POSITION:
				setPosition((Position)null);
				return;
			case OccupancyPackage.COORDINATE__INDETERMINACY:
				setIndeterminacy(INDETERMINACY_EDEFAULT);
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
			case OccupancyPackage.COORDINATE__DIMENSION:
				return basicGetDimension() != null;
			case OccupancyPackage.COORDINATE__VALUE:
				return VALUE_EDEFAULT == null ? getValue() != null : !VALUE_EDEFAULT.equals(getValue());
			case OccupancyPackage.COORDINATE__POSITION:
				return basicGetPosition() != null;
			case OccupancyPackage.COORDINATE__INDETERMINACY:
				return getIndeterminacy() != INDETERMINACY_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //CoordinateImpl
