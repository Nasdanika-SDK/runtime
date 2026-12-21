/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.Curve;
import org.nasdanika.sdk.runtime.models.core.chart.Line;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Line</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.LineImpl#getStroke <em>Stroke</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.LineImpl#getStrokeWidth <em>Stroke Width</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.LineImpl#getCurve <em>Curve</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.LineImpl#isDot <em>Dot</em>}</li>
 * </ul>
 *
 * @generated
 */
public class LineImpl extends CartesianSeriesImpl implements Line {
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
	 * The default value of the '{@link #getCurve() <em>Curve</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCurve()
	 * @generated
	 * @ordered
	 */
	protected static final Curve CURVE_EDEFAULT = Curve.LINEAR;

	/**
	 * The default value of the '{@link #isDot() <em>Dot</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDot()
	 * @generated
	 * @ordered
	 */
	protected static final boolean DOT_EDEFAULT = true;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected LineImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.LINE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getStroke() {
		return (String)eDynamicGet(ChartPackage.LINE__STROKE, ChartPackage.Literals.LINE__STROKE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStroke(String newStroke) {
		eDynamicSet(ChartPackage.LINE__STROKE, ChartPackage.Literals.LINE__STROKE, newStroke);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getStrokeWidth() {
		return (Integer)eDynamicGet(ChartPackage.LINE__STROKE_WIDTH, ChartPackage.Literals.LINE__STROKE_WIDTH, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStrokeWidth(int newStrokeWidth) {
		eDynamicSet(ChartPackage.LINE__STROKE_WIDTH, ChartPackage.Literals.LINE__STROKE_WIDTH, newStrokeWidth);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Curve getCurve() {
		return (Curve)eDynamicGet(ChartPackage.LINE__CURVE, ChartPackage.Literals.LINE__CURVE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCurve(Curve newCurve) {
		eDynamicSet(ChartPackage.LINE__CURVE, ChartPackage.Literals.LINE__CURVE, newCurve);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isDot() {
		return (Boolean)eDynamicGet(ChartPackage.LINE__DOT, ChartPackage.Literals.LINE__DOT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDot(boolean newDot) {
		eDynamicSet(ChartPackage.LINE__DOT, ChartPackage.Literals.LINE__DOT, newDot);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.LINE__STROKE:
				return getStroke();
			case ChartPackage.LINE__STROKE_WIDTH:
				return getStrokeWidth();
			case ChartPackage.LINE__CURVE:
				return getCurve();
			case ChartPackage.LINE__DOT:
				return isDot();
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
			case ChartPackage.LINE__STROKE:
				setStroke((String)newValue);
				return;
			case ChartPackage.LINE__STROKE_WIDTH:
				setStrokeWidth((Integer)newValue);
				return;
			case ChartPackage.LINE__CURVE:
				setCurve((Curve)newValue);
				return;
			case ChartPackage.LINE__DOT:
				setDot((Boolean)newValue);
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
			case ChartPackage.LINE__STROKE:
				setStroke(STROKE_EDEFAULT);
				return;
			case ChartPackage.LINE__STROKE_WIDTH:
				setStrokeWidth(STROKE_WIDTH_EDEFAULT);
				return;
			case ChartPackage.LINE__CURVE:
				setCurve(CURVE_EDEFAULT);
				return;
			case ChartPackage.LINE__DOT:
				setDot(DOT_EDEFAULT);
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
			case ChartPackage.LINE__STROKE:
				return STROKE_EDEFAULT == null ? getStroke() != null : !STROKE_EDEFAULT.equals(getStroke());
			case ChartPackage.LINE__STROKE_WIDTH:
				return getStrokeWidth() != STROKE_WIDTH_EDEFAULT;
			case ChartPackage.LINE__CURVE:
				return getCurve() != CURVE_EDEFAULT;
			case ChartPackage.LINE__DOT:
				return isDot() != DOT_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //LineImpl
