/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.chart.AxisType;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.Side;
import org.nasdanika.sdk.runtime.models.core.chart.YAxis;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>YAxis</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.YAxisImpl#getType <em>Type</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.YAxisImpl#getOrientation <em>Orientation</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.YAxisImpl#getWidth <em>Width</em>}</li>
 * </ul>
 *
 * @generated
 */
public class YAxisImpl extends AxisImpl implements YAxis {
	/**
	 * The default value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected static final AxisType TYPE_EDEFAULT = AxisType.NUMBER;

	/**
	 * The default value of the '{@link #getOrientation() <em>Orientation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrientation()
	 * @generated
	 * @ordered
	 */
	protected static final Side ORIENTATION_EDEFAULT = Side.LEFT;

	/**
	 * The default value of the '{@link #getWidth() <em>Width</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWidth()
	 * @generated
	 * @ordered
	 */
	protected static final int WIDTH_EDEFAULT = 0;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected YAxisImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.YAXIS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AxisType getType() {
		return (AxisType)eDynamicGet(ChartPackage.YAXIS__TYPE, ChartPackage.Literals.YAXIS__TYPE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setType(AxisType newType) {
		eDynamicSet(ChartPackage.YAXIS__TYPE, ChartPackage.Literals.YAXIS__TYPE, newType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Side getOrientation() {
		return (Side)eDynamicGet(ChartPackage.YAXIS__ORIENTATION, ChartPackage.Literals.YAXIS__ORIENTATION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setOrientation(Side newOrientation) {
		eDynamicSet(ChartPackage.YAXIS__ORIENTATION, ChartPackage.Literals.YAXIS__ORIENTATION, newOrientation);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getWidth() {
		return (Integer)eDynamicGet(ChartPackage.YAXIS__WIDTH, ChartPackage.Literals.YAXIS__WIDTH, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setWidth(int newWidth) {
		eDynamicSet(ChartPackage.YAXIS__WIDTH, ChartPackage.Literals.YAXIS__WIDTH, newWidth);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.YAXIS__TYPE:
				return getType();
			case ChartPackage.YAXIS__ORIENTATION:
				return getOrientation();
			case ChartPackage.YAXIS__WIDTH:
				return getWidth();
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
			case ChartPackage.YAXIS__TYPE:
				setType((AxisType)newValue);
				return;
			case ChartPackage.YAXIS__ORIENTATION:
				setOrientation((Side)newValue);
				return;
			case ChartPackage.YAXIS__WIDTH:
				setWidth((Integer)newValue);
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
			case ChartPackage.YAXIS__TYPE:
				setType(TYPE_EDEFAULT);
				return;
			case ChartPackage.YAXIS__ORIENTATION:
				setOrientation(ORIENTATION_EDEFAULT);
				return;
			case ChartPackage.YAXIS__WIDTH:
				setWidth(WIDTH_EDEFAULT);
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
			case ChartPackage.YAXIS__TYPE:
				return getType() != TYPE_EDEFAULT;
			case ChartPackage.YAXIS__ORIENTATION:
				return getOrientation() != ORIENTATION_EDEFAULT;
			case ChartPackage.YAXIS__WIDTH:
				return getWidth() != WIDTH_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //YAxisImpl
