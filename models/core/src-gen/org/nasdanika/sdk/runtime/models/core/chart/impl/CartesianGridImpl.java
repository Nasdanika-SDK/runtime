/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Cartesian Grid</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianGridImpl#isHorizontal <em>Horizontal</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianGridImpl#isVertical <em>Vertical</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianGridImpl#getStrokeDasharray <em>Stroke Dasharray</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CartesianGridImpl extends MinimalEObjectImpl.Container implements CartesianGrid {
	/**
	 * The default value of the '{@link #isHorizontal() <em>Horizontal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isHorizontal()
	 * @generated
	 * @ordered
	 */
	protected static final boolean HORIZONTAL_EDEFAULT = true;

	/**
	 * The default value of the '{@link #isVertical() <em>Vertical</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isVertical()
	 * @generated
	 * @ordered
	 */
	protected static final boolean VERTICAL_EDEFAULT = true;

	/**
	 * The default value of the '{@link #getStrokeDasharray() <em>Stroke Dasharray</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStrokeDasharray()
	 * @generated
	 * @ordered
	 */
	protected static final String STROKE_DASHARRAY_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CartesianGridImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.CARTESIAN_GRID;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected int eStaticFeatureCount() {
		return 0;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isHorizontal() {
		return (Boolean)eDynamicGet(ChartPackage.CARTESIAN_GRID__HORIZONTAL, ChartPackage.Literals.CARTESIAN_GRID__HORIZONTAL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setHorizontal(boolean newHorizontal) {
		eDynamicSet(ChartPackage.CARTESIAN_GRID__HORIZONTAL, ChartPackage.Literals.CARTESIAN_GRID__HORIZONTAL, newHorizontal);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isVertical() {
		return (Boolean)eDynamicGet(ChartPackage.CARTESIAN_GRID__VERTICAL, ChartPackage.Literals.CARTESIAN_GRID__VERTICAL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setVertical(boolean newVertical) {
		eDynamicSet(ChartPackage.CARTESIAN_GRID__VERTICAL, ChartPackage.Literals.CARTESIAN_GRID__VERTICAL, newVertical);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getStrokeDasharray() {
		return (String)eDynamicGet(ChartPackage.CARTESIAN_GRID__STROKE_DASHARRAY, ChartPackage.Literals.CARTESIAN_GRID__STROKE_DASHARRAY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStrokeDasharray(String newStrokeDasharray) {
		eDynamicSet(ChartPackage.CARTESIAN_GRID__STROKE_DASHARRAY, ChartPackage.Literals.CARTESIAN_GRID__STROKE_DASHARRAY, newStrokeDasharray);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.CARTESIAN_GRID__HORIZONTAL:
				return isHorizontal();
			case ChartPackage.CARTESIAN_GRID__VERTICAL:
				return isVertical();
			case ChartPackage.CARTESIAN_GRID__STROKE_DASHARRAY:
				return getStrokeDasharray();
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
			case ChartPackage.CARTESIAN_GRID__HORIZONTAL:
				setHorizontal((Boolean)newValue);
				return;
			case ChartPackage.CARTESIAN_GRID__VERTICAL:
				setVertical((Boolean)newValue);
				return;
			case ChartPackage.CARTESIAN_GRID__STROKE_DASHARRAY:
				setStrokeDasharray((String)newValue);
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
			case ChartPackage.CARTESIAN_GRID__HORIZONTAL:
				setHorizontal(HORIZONTAL_EDEFAULT);
				return;
			case ChartPackage.CARTESIAN_GRID__VERTICAL:
				setVertical(VERTICAL_EDEFAULT);
				return;
			case ChartPackage.CARTESIAN_GRID__STROKE_DASHARRAY:
				setStrokeDasharray(STROKE_DASHARRAY_EDEFAULT);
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
			case ChartPackage.CARTESIAN_GRID__HORIZONTAL:
				return isHorizontal() != HORIZONTAL_EDEFAULT;
			case ChartPackage.CARTESIAN_GRID__VERTICAL:
				return isVertical() != VERTICAL_EDEFAULT;
			case ChartPackage.CARTESIAN_GRID__STROKE_DASHARRAY:
				return STROKE_DASHARRAY_EDEFAULT == null ? getStrokeDasharray() != null : !STROKE_DASHARRAY_EDEFAULT.equals(getStrokeDasharray());
		}
		return super.eIsSet(featureID);
	}

} //CartesianGridImpl
