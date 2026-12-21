/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.chart.Area;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.Curve;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Area</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AreaImpl#getStroke <em>Stroke</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AreaImpl#getFill <em>Fill</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AreaImpl#getFillOpacity <em>Fill Opacity</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AreaImpl#getCurve <em>Curve</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AreaImpl#isDot <em>Dot</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AreaImpl#getStackId <em>Stack Id</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AreaImpl extends CartesianSeriesImpl implements Area {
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
	 * The default value of the '{@link #getFill() <em>Fill</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFill()
	 * @generated
	 * @ordered
	 */
	protected static final String FILL_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getFillOpacity() <em>Fill Opacity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFillOpacity()
	 * @generated
	 * @ordered
	 */
	protected static final double FILL_OPACITY_EDEFAULT = 0.6;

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
	protected static final boolean DOT_EDEFAULT = false;

	/**
	 * The default value of the '{@link #getStackId() <em>Stack Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStackId()
	 * @generated
	 * @ordered
	 */
	protected static final String STACK_ID_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AreaImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.AREA;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getStroke() {
		return (String)eDynamicGet(ChartPackage.AREA__STROKE, ChartPackage.Literals.AREA__STROKE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStroke(String newStroke) {
		eDynamicSet(ChartPackage.AREA__STROKE, ChartPackage.Literals.AREA__STROKE, newStroke);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getFill() {
		return (String)eDynamicGet(ChartPackage.AREA__FILL, ChartPackage.Literals.AREA__FILL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setFill(String newFill) {
		eDynamicSet(ChartPackage.AREA__FILL, ChartPackage.Literals.AREA__FILL, newFill);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public double getFillOpacity() {
		return (Double)eDynamicGet(ChartPackage.AREA__FILL_OPACITY, ChartPackage.Literals.AREA__FILL_OPACITY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setFillOpacity(double newFillOpacity) {
		eDynamicSet(ChartPackage.AREA__FILL_OPACITY, ChartPackage.Literals.AREA__FILL_OPACITY, newFillOpacity);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Curve getCurve() {
		return (Curve)eDynamicGet(ChartPackage.AREA__CURVE, ChartPackage.Literals.AREA__CURVE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCurve(Curve newCurve) {
		eDynamicSet(ChartPackage.AREA__CURVE, ChartPackage.Literals.AREA__CURVE, newCurve);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isDot() {
		return (Boolean)eDynamicGet(ChartPackage.AREA__DOT, ChartPackage.Literals.AREA__DOT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDot(boolean newDot) {
		eDynamicSet(ChartPackage.AREA__DOT, ChartPackage.Literals.AREA__DOT, newDot);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getStackId() {
		return (String)eDynamicGet(ChartPackage.AREA__STACK_ID, ChartPackage.Literals.AREA__STACK_ID, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStackId(String newStackId) {
		eDynamicSet(ChartPackage.AREA__STACK_ID, ChartPackage.Literals.AREA__STACK_ID, newStackId);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.AREA__STROKE:
				return getStroke();
			case ChartPackage.AREA__FILL:
				return getFill();
			case ChartPackage.AREA__FILL_OPACITY:
				return getFillOpacity();
			case ChartPackage.AREA__CURVE:
				return getCurve();
			case ChartPackage.AREA__DOT:
				return isDot();
			case ChartPackage.AREA__STACK_ID:
				return getStackId();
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
			case ChartPackage.AREA__STROKE:
				setStroke((String)newValue);
				return;
			case ChartPackage.AREA__FILL:
				setFill((String)newValue);
				return;
			case ChartPackage.AREA__FILL_OPACITY:
				setFillOpacity((Double)newValue);
				return;
			case ChartPackage.AREA__CURVE:
				setCurve((Curve)newValue);
				return;
			case ChartPackage.AREA__DOT:
				setDot((Boolean)newValue);
				return;
			case ChartPackage.AREA__STACK_ID:
				setStackId((String)newValue);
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
			case ChartPackage.AREA__STROKE:
				setStroke(STROKE_EDEFAULT);
				return;
			case ChartPackage.AREA__FILL:
				setFill(FILL_EDEFAULT);
				return;
			case ChartPackage.AREA__FILL_OPACITY:
				setFillOpacity(FILL_OPACITY_EDEFAULT);
				return;
			case ChartPackage.AREA__CURVE:
				setCurve(CURVE_EDEFAULT);
				return;
			case ChartPackage.AREA__DOT:
				setDot(DOT_EDEFAULT);
				return;
			case ChartPackage.AREA__STACK_ID:
				setStackId(STACK_ID_EDEFAULT);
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
			case ChartPackage.AREA__STROKE:
				return STROKE_EDEFAULT == null ? getStroke() != null : !STROKE_EDEFAULT.equals(getStroke());
			case ChartPackage.AREA__FILL:
				return FILL_EDEFAULT == null ? getFill() != null : !FILL_EDEFAULT.equals(getFill());
			case ChartPackage.AREA__FILL_OPACITY:
				return getFillOpacity() != FILL_OPACITY_EDEFAULT;
			case ChartPackage.AREA__CURVE:
				return getCurve() != CURVE_EDEFAULT;
			case ChartPackage.AREA__DOT:
				return isDot() != DOT_EDEFAULT;
			case ChartPackage.AREA__STACK_ID:
				return STACK_ID_EDEFAULT == null ? getStackId() != null : !STACK_ID_EDEFAULT.equals(getStackId());
		}
		return super.eIsSet(featureID);
	}

} //AreaImpl
