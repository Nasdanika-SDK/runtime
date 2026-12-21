/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.nasdanika.sdk.runtime.models.core.chart.Axis;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Axis</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AxisImpl#getLabel <em>Label</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AxisImpl#getUnit <em>Unit</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AxisImpl#getMin <em>Min</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AxisImpl#getMax <em>Max</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AxisImpl#isLogarithmic <em>Logarithmic</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AxisImpl#isHidden <em>Hidden</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class AxisImpl extends MinimalEObjectImpl.Container implements Axis {
	/**
	 * The default value of the '{@link #getLabel() <em>Label</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLabel()
	 * @generated
	 * @ordered
	 */
	protected static final String LABEL_EDEFAULT = null;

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
	 * The default value of the '{@link #getMin() <em>Min</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMin()
	 * @generated
	 * @ordered
	 */
	protected static final String MIN_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getMax() <em>Max</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMax()
	 * @generated
	 * @ordered
	 */
	protected static final String MAX_EDEFAULT = null;

	/**
	 * The default value of the '{@link #isLogarithmic() <em>Logarithmic</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isLogarithmic()
	 * @generated
	 * @ordered
	 */
	protected static final boolean LOGARITHMIC_EDEFAULT = false;

	/**
	 * The default value of the '{@link #isHidden() <em>Hidden</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isHidden()
	 * @generated
	 * @ordered
	 */
	protected static final boolean HIDDEN_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AxisImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.AXIS;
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
	public String getLabel() {
		return (String)eDynamicGet(ChartPackage.AXIS__LABEL, ChartPackage.Literals.AXIS__LABEL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLabel(String newLabel) {
		eDynamicSet(ChartPackage.AXIS__LABEL, ChartPackage.Literals.AXIS__LABEL, newLabel);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getUnit() {
		return (String)eDynamicGet(ChartPackage.AXIS__UNIT, ChartPackage.Literals.AXIS__UNIT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setUnit(String newUnit) {
		eDynamicSet(ChartPackage.AXIS__UNIT, ChartPackage.Literals.AXIS__UNIT, newUnit);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getMin() {
		return (String)eDynamicGet(ChartPackage.AXIS__MIN, ChartPackage.Literals.AXIS__MIN, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMin(String newMin) {
		eDynamicSet(ChartPackage.AXIS__MIN, ChartPackage.Literals.AXIS__MIN, newMin);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getMax() {
		return (String)eDynamicGet(ChartPackage.AXIS__MAX, ChartPackage.Literals.AXIS__MAX, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMax(String newMax) {
		eDynamicSet(ChartPackage.AXIS__MAX, ChartPackage.Literals.AXIS__MAX, newMax);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isLogarithmic() {
		return (Boolean)eDynamicGet(ChartPackage.AXIS__LOGARITHMIC, ChartPackage.Literals.AXIS__LOGARITHMIC, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLogarithmic(boolean newLogarithmic) {
		eDynamicSet(ChartPackage.AXIS__LOGARITHMIC, ChartPackage.Literals.AXIS__LOGARITHMIC, newLogarithmic);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isHidden() {
		return (Boolean)eDynamicGet(ChartPackage.AXIS__HIDDEN, ChartPackage.Literals.AXIS__HIDDEN, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setHidden(boolean newHidden) {
		eDynamicSet(ChartPackage.AXIS__HIDDEN, ChartPackage.Literals.AXIS__HIDDEN, newHidden);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.AXIS__LABEL:
				return getLabel();
			case ChartPackage.AXIS__UNIT:
				return getUnit();
			case ChartPackage.AXIS__MIN:
				return getMin();
			case ChartPackage.AXIS__MAX:
				return getMax();
			case ChartPackage.AXIS__LOGARITHMIC:
				return isLogarithmic();
			case ChartPackage.AXIS__HIDDEN:
				return isHidden();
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
			case ChartPackage.AXIS__LABEL:
				setLabel((String)newValue);
				return;
			case ChartPackage.AXIS__UNIT:
				setUnit((String)newValue);
				return;
			case ChartPackage.AXIS__MIN:
				setMin((String)newValue);
				return;
			case ChartPackage.AXIS__MAX:
				setMax((String)newValue);
				return;
			case ChartPackage.AXIS__LOGARITHMIC:
				setLogarithmic((Boolean)newValue);
				return;
			case ChartPackage.AXIS__HIDDEN:
				setHidden((Boolean)newValue);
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
			case ChartPackage.AXIS__LABEL:
				setLabel(LABEL_EDEFAULT);
				return;
			case ChartPackage.AXIS__UNIT:
				setUnit(UNIT_EDEFAULT);
				return;
			case ChartPackage.AXIS__MIN:
				setMin(MIN_EDEFAULT);
				return;
			case ChartPackage.AXIS__MAX:
				setMax(MAX_EDEFAULT);
				return;
			case ChartPackage.AXIS__LOGARITHMIC:
				setLogarithmic(LOGARITHMIC_EDEFAULT);
				return;
			case ChartPackage.AXIS__HIDDEN:
				setHidden(HIDDEN_EDEFAULT);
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
			case ChartPackage.AXIS__LABEL:
				return LABEL_EDEFAULT == null ? getLabel() != null : !LABEL_EDEFAULT.equals(getLabel());
			case ChartPackage.AXIS__UNIT:
				return UNIT_EDEFAULT == null ? getUnit() != null : !UNIT_EDEFAULT.equals(getUnit());
			case ChartPackage.AXIS__MIN:
				return MIN_EDEFAULT == null ? getMin() != null : !MIN_EDEFAULT.equals(getMin());
			case ChartPackage.AXIS__MAX:
				return MAX_EDEFAULT == null ? getMax() != null : !MAX_EDEFAULT.equals(getMax());
			case ChartPackage.AXIS__LOGARITHMIC:
				return isLogarithmic() != LOGARITHMIC_EDEFAULT;
			case ChartPackage.AXIS__HIDDEN:
				return isHidden() != HIDDEN_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //AxisImpl
