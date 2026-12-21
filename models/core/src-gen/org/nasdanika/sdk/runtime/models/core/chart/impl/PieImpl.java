/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.chart.Cell;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.Pie;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Pie</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl#getNameKey <em>Name Key</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl#getInnerRadius <em>Inner Radius</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl#getOuterRadius <em>Outer Radius</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl#getStartAngle <em>Start Angle</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl#getEndAngle <em>End Angle</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl#getPaddingAngle <em>Padding Angle</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl#isLabel <em>Label</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl#getCells <em>Cells</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PieImpl extends SeriesImpl implements Pie {
	/**
	 * The default value of the '{@link #getNameKey() <em>Name Key</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNameKey()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_KEY_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getInnerRadius() <em>Inner Radius</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInnerRadius()
	 * @generated
	 * @ordered
	 */
	protected static final String INNER_RADIUS_EDEFAULT = "0";

	/**
	 * The default value of the '{@link #getOuterRadius() <em>Outer Radius</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOuterRadius()
	 * @generated
	 * @ordered
	 */
	protected static final String OUTER_RADIUS_EDEFAULT = "80%";

	/**
	 * The default value of the '{@link #getStartAngle() <em>Start Angle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStartAngle()
	 * @generated
	 * @ordered
	 */
	protected static final int START_ANGLE_EDEFAULT = 0;

	/**
	 * The default value of the '{@link #getEndAngle() <em>End Angle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEndAngle()
	 * @generated
	 * @ordered
	 */
	protected static final int END_ANGLE_EDEFAULT = 360;

	/**
	 * The default value of the '{@link #getPaddingAngle() <em>Padding Angle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPaddingAngle()
	 * @generated
	 * @ordered
	 */
	protected static final int PADDING_ANGLE_EDEFAULT = 0;

	/**
	 * The default value of the '{@link #isLabel() <em>Label</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isLabel()
	 * @generated
	 * @ordered
	 */
	protected static final boolean LABEL_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PieImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.PIE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getNameKey() {
		return (String)eDynamicGet(ChartPackage.PIE__NAME_KEY, ChartPackage.Literals.PIE__NAME_KEY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setNameKey(String newNameKey) {
		eDynamicSet(ChartPackage.PIE__NAME_KEY, ChartPackage.Literals.PIE__NAME_KEY, newNameKey);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getInnerRadius() {
		return (String)eDynamicGet(ChartPackage.PIE__INNER_RADIUS, ChartPackage.Literals.PIE__INNER_RADIUS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setInnerRadius(String newInnerRadius) {
		eDynamicSet(ChartPackage.PIE__INNER_RADIUS, ChartPackage.Literals.PIE__INNER_RADIUS, newInnerRadius);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getOuterRadius() {
		return (String)eDynamicGet(ChartPackage.PIE__OUTER_RADIUS, ChartPackage.Literals.PIE__OUTER_RADIUS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setOuterRadius(String newOuterRadius) {
		eDynamicSet(ChartPackage.PIE__OUTER_RADIUS, ChartPackage.Literals.PIE__OUTER_RADIUS, newOuterRadius);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getStartAngle() {
		return (Integer)eDynamicGet(ChartPackage.PIE__START_ANGLE, ChartPackage.Literals.PIE__START_ANGLE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStartAngle(int newStartAngle) {
		eDynamicSet(ChartPackage.PIE__START_ANGLE, ChartPackage.Literals.PIE__START_ANGLE, newStartAngle);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getEndAngle() {
		return (Integer)eDynamicGet(ChartPackage.PIE__END_ANGLE, ChartPackage.Literals.PIE__END_ANGLE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setEndAngle(int newEndAngle) {
		eDynamicSet(ChartPackage.PIE__END_ANGLE, ChartPackage.Literals.PIE__END_ANGLE, newEndAngle);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getPaddingAngle() {
		return (Integer)eDynamicGet(ChartPackage.PIE__PADDING_ANGLE, ChartPackage.Literals.PIE__PADDING_ANGLE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPaddingAngle(int newPaddingAngle) {
		eDynamicSet(ChartPackage.PIE__PADDING_ANGLE, ChartPackage.Literals.PIE__PADDING_ANGLE, newPaddingAngle);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isLabel() {
		return (Boolean)eDynamicGet(ChartPackage.PIE__LABEL, ChartPackage.Literals.PIE__LABEL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLabel(boolean newLabel) {
		eDynamicSet(ChartPackage.PIE__LABEL, ChartPackage.Literals.PIE__LABEL, newLabel);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Cell> getCells() {
		return (EList<Cell>)eDynamicGet(ChartPackage.PIE__CELLS, ChartPackage.Literals.PIE__CELLS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ChartPackage.PIE__CELLS:
				return ((InternalEList<?>)getCells()).basicRemove(otherEnd, msgs);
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
			case ChartPackage.PIE__NAME_KEY:
				return getNameKey();
			case ChartPackage.PIE__INNER_RADIUS:
				return getInnerRadius();
			case ChartPackage.PIE__OUTER_RADIUS:
				return getOuterRadius();
			case ChartPackage.PIE__START_ANGLE:
				return getStartAngle();
			case ChartPackage.PIE__END_ANGLE:
				return getEndAngle();
			case ChartPackage.PIE__PADDING_ANGLE:
				return getPaddingAngle();
			case ChartPackage.PIE__LABEL:
				return isLabel();
			case ChartPackage.PIE__CELLS:
				return getCells();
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
			case ChartPackage.PIE__NAME_KEY:
				setNameKey((String)newValue);
				return;
			case ChartPackage.PIE__INNER_RADIUS:
				setInnerRadius((String)newValue);
				return;
			case ChartPackage.PIE__OUTER_RADIUS:
				setOuterRadius((String)newValue);
				return;
			case ChartPackage.PIE__START_ANGLE:
				setStartAngle((Integer)newValue);
				return;
			case ChartPackage.PIE__END_ANGLE:
				setEndAngle((Integer)newValue);
				return;
			case ChartPackage.PIE__PADDING_ANGLE:
				setPaddingAngle((Integer)newValue);
				return;
			case ChartPackage.PIE__LABEL:
				setLabel((Boolean)newValue);
				return;
			case ChartPackage.PIE__CELLS:
				getCells().clear();
				getCells().addAll((Collection<? extends Cell>)newValue);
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
			case ChartPackage.PIE__NAME_KEY:
				setNameKey(NAME_KEY_EDEFAULT);
				return;
			case ChartPackage.PIE__INNER_RADIUS:
				setInnerRadius(INNER_RADIUS_EDEFAULT);
				return;
			case ChartPackage.PIE__OUTER_RADIUS:
				setOuterRadius(OUTER_RADIUS_EDEFAULT);
				return;
			case ChartPackage.PIE__START_ANGLE:
				setStartAngle(START_ANGLE_EDEFAULT);
				return;
			case ChartPackage.PIE__END_ANGLE:
				setEndAngle(END_ANGLE_EDEFAULT);
				return;
			case ChartPackage.PIE__PADDING_ANGLE:
				setPaddingAngle(PADDING_ANGLE_EDEFAULT);
				return;
			case ChartPackage.PIE__LABEL:
				setLabel(LABEL_EDEFAULT);
				return;
			case ChartPackage.PIE__CELLS:
				getCells().clear();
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
			case ChartPackage.PIE__NAME_KEY:
				return NAME_KEY_EDEFAULT == null ? getNameKey() != null : !NAME_KEY_EDEFAULT.equals(getNameKey());
			case ChartPackage.PIE__INNER_RADIUS:
				return INNER_RADIUS_EDEFAULT == null ? getInnerRadius() != null : !INNER_RADIUS_EDEFAULT.equals(getInnerRadius());
			case ChartPackage.PIE__OUTER_RADIUS:
				return OUTER_RADIUS_EDEFAULT == null ? getOuterRadius() != null : !OUTER_RADIUS_EDEFAULT.equals(getOuterRadius());
			case ChartPackage.PIE__START_ANGLE:
				return getStartAngle() != START_ANGLE_EDEFAULT;
			case ChartPackage.PIE__END_ANGLE:
				return getEndAngle() != END_ANGLE_EDEFAULT;
			case ChartPackage.PIE__PADDING_ANGLE:
				return getPaddingAngle() != PADDING_ANGLE_EDEFAULT;
			case ChartPackage.PIE__LABEL:
				return isLabel() != LABEL_EDEFAULT;
			case ChartPackage.PIE__CELLS:
				return !getCells().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //PieImpl
