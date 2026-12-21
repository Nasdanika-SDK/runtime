/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.chart.Border;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Border</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BorderImpl#getStroke <em>Stroke</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BorderImpl#getStrokeWidth <em>Stroke Width</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BorderImpl#getStrokeDasharray <em>Stroke Dasharray</em>}</li>
 * </ul>
 *
 * @generated
 */
public class BorderImpl extends EncodingImpl implements Border {
	/**
	 * The default value of the '{@link #getStroke() <em>Stroke</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStroke()
	 * @generated
	 * @ordered
	 */
	protected static final String STROKE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getStrokeWidth() <em>Stroke Width</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStrokeWidth()
	 * @generated
	 * @ordered
	 */
	protected static final int STROKE_WIDTH_EDEFAULT = 2;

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
	protected BorderImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.BORDER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getStroke() {
		return (String)eDynamicGet(ChartPackage.BORDER__STROKE, ChartPackage.Literals.BORDER__STROKE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStroke(String newStroke) {
		eDynamicSet(ChartPackage.BORDER__STROKE, ChartPackage.Literals.BORDER__STROKE, newStroke);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getStrokeWidth() {
		return (Integer)eDynamicGet(ChartPackage.BORDER__STROKE_WIDTH, ChartPackage.Literals.BORDER__STROKE_WIDTH, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStrokeWidth(int newStrokeWidth) {
		eDynamicSet(ChartPackage.BORDER__STROKE_WIDTH, ChartPackage.Literals.BORDER__STROKE_WIDTH, newStrokeWidth);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getStrokeDasharray() {
		return (String)eDynamicGet(ChartPackage.BORDER__STROKE_DASHARRAY, ChartPackage.Literals.BORDER__STROKE_DASHARRAY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStrokeDasharray(String newStrokeDasharray) {
		eDynamicSet(ChartPackage.BORDER__STROKE_DASHARRAY, ChartPackage.Literals.BORDER__STROKE_DASHARRAY, newStrokeDasharray);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.BORDER__STROKE:
				return getStroke();
			case ChartPackage.BORDER__STROKE_WIDTH:
				return getStrokeWidth();
			case ChartPackage.BORDER__STROKE_DASHARRAY:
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
			case ChartPackage.BORDER__STROKE:
				setStroke((String)newValue);
				return;
			case ChartPackage.BORDER__STROKE_WIDTH:
				setStrokeWidth((Integer)newValue);
				return;
			case ChartPackage.BORDER__STROKE_DASHARRAY:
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
			case ChartPackage.BORDER__STROKE:
				setStroke(STROKE_EDEFAULT);
				return;
			case ChartPackage.BORDER__STROKE_WIDTH:
				setStrokeWidth(STROKE_WIDTH_EDEFAULT);
				return;
			case ChartPackage.BORDER__STROKE_DASHARRAY:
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
			case ChartPackage.BORDER__STROKE:
				return STROKE_EDEFAULT == null ? getStroke() != null : !STROKE_EDEFAULT.equals(getStroke());
			case ChartPackage.BORDER__STROKE_WIDTH:
				return getStrokeWidth() != STROKE_WIDTH_EDEFAULT;
			case ChartPackage.BORDER__STROKE_DASHARRAY:
				return STROKE_DASHARRAY_EDEFAULT == null ? getStrokeDasharray() != null : !STROKE_DASHARRAY_EDEFAULT.equals(getStrokeDasharray());
		}
		return super.eIsSet(featureID);
	}

} //BorderImpl
