/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine;
import org.nasdanika.sdk.runtime.models.core.chart.YAxis;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Reference Line</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ReferenceLineImpl#getX <em>X</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ReferenceLineImpl#getY <em>Y</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ReferenceLineImpl#getYAxis <em>YAxis</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ReferenceLineImpl#getLabel <em>Label</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ReferenceLineImpl#getStroke <em>Stroke</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ReferenceLineImpl#getStrokeDasharray <em>Stroke Dasharray</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ReferenceLineImpl extends MinimalEObjectImpl.Container implements ReferenceLine {
	/**
	 * The default value of the '{@link #getX() <em>X</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getX()
	 * @generated
	 * @ordered
	 */
	protected static final String X_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getY() <em>Y</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getY()
	 * @generated
	 * @ordered
	 */
	protected static final String Y_EDEFAULT = null;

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
	 * The default value of the '{@link #getStroke() <em>Stroke</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStroke()
	 * @generated
	 * @ordered
	 */
	protected static final String STROKE_EDEFAULT = null;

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
	protected ReferenceLineImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.REFERENCE_LINE;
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
	public String getX() {
		return (String)eDynamicGet(ChartPackage.REFERENCE_LINE__X, ChartPackage.Literals.REFERENCE_LINE__X, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setX(String newX) {
		eDynamicSet(ChartPackage.REFERENCE_LINE__X, ChartPackage.Literals.REFERENCE_LINE__X, newX);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getY() {
		return (String)eDynamicGet(ChartPackage.REFERENCE_LINE__Y, ChartPackage.Literals.REFERENCE_LINE__Y, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setY(String newY) {
		eDynamicSet(ChartPackage.REFERENCE_LINE__Y, ChartPackage.Literals.REFERENCE_LINE__Y, newY);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public YAxis getYAxis() {
		return (YAxis)eDynamicGet(ChartPackage.REFERENCE_LINE__YAXIS, ChartPackage.Literals.REFERENCE_LINE__YAXIS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public YAxis basicGetYAxis() {
		return (YAxis)eDynamicGet(ChartPackage.REFERENCE_LINE__YAXIS, ChartPackage.Literals.REFERENCE_LINE__YAXIS, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setYAxis(YAxis newYAxis) {
		eDynamicSet(ChartPackage.REFERENCE_LINE__YAXIS, ChartPackage.Literals.REFERENCE_LINE__YAXIS, newYAxis);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getLabel() {
		return (String)eDynamicGet(ChartPackage.REFERENCE_LINE__LABEL, ChartPackage.Literals.REFERENCE_LINE__LABEL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLabel(String newLabel) {
		eDynamicSet(ChartPackage.REFERENCE_LINE__LABEL, ChartPackage.Literals.REFERENCE_LINE__LABEL, newLabel);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getStroke() {
		return (String)eDynamicGet(ChartPackage.REFERENCE_LINE__STROKE, ChartPackage.Literals.REFERENCE_LINE__STROKE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStroke(String newStroke) {
		eDynamicSet(ChartPackage.REFERENCE_LINE__STROKE, ChartPackage.Literals.REFERENCE_LINE__STROKE, newStroke);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getStrokeDasharray() {
		return (String)eDynamicGet(ChartPackage.REFERENCE_LINE__STROKE_DASHARRAY, ChartPackage.Literals.REFERENCE_LINE__STROKE_DASHARRAY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStrokeDasharray(String newStrokeDasharray) {
		eDynamicSet(ChartPackage.REFERENCE_LINE__STROKE_DASHARRAY, ChartPackage.Literals.REFERENCE_LINE__STROKE_DASHARRAY, newStrokeDasharray);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.REFERENCE_LINE__X:
				return getX();
			case ChartPackage.REFERENCE_LINE__Y:
				return getY();
			case ChartPackage.REFERENCE_LINE__YAXIS:
				if (resolve) return getYAxis();
				return basicGetYAxis();
			case ChartPackage.REFERENCE_LINE__LABEL:
				return getLabel();
			case ChartPackage.REFERENCE_LINE__STROKE:
				return getStroke();
			case ChartPackage.REFERENCE_LINE__STROKE_DASHARRAY:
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
			case ChartPackage.REFERENCE_LINE__X:
				setX((String)newValue);
				return;
			case ChartPackage.REFERENCE_LINE__Y:
				setY((String)newValue);
				return;
			case ChartPackage.REFERENCE_LINE__YAXIS:
				setYAxis((YAxis)newValue);
				return;
			case ChartPackage.REFERENCE_LINE__LABEL:
				setLabel((String)newValue);
				return;
			case ChartPackage.REFERENCE_LINE__STROKE:
				setStroke((String)newValue);
				return;
			case ChartPackage.REFERENCE_LINE__STROKE_DASHARRAY:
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
			case ChartPackage.REFERENCE_LINE__X:
				setX(X_EDEFAULT);
				return;
			case ChartPackage.REFERENCE_LINE__Y:
				setY(Y_EDEFAULT);
				return;
			case ChartPackage.REFERENCE_LINE__YAXIS:
				setYAxis((YAxis)null);
				return;
			case ChartPackage.REFERENCE_LINE__LABEL:
				setLabel(LABEL_EDEFAULT);
				return;
			case ChartPackage.REFERENCE_LINE__STROKE:
				setStroke(STROKE_EDEFAULT);
				return;
			case ChartPackage.REFERENCE_LINE__STROKE_DASHARRAY:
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
			case ChartPackage.REFERENCE_LINE__X:
				return X_EDEFAULT == null ? getX() != null : !X_EDEFAULT.equals(getX());
			case ChartPackage.REFERENCE_LINE__Y:
				return Y_EDEFAULT == null ? getY() != null : !Y_EDEFAULT.equals(getY());
			case ChartPackage.REFERENCE_LINE__YAXIS:
				return basicGetYAxis() != null;
			case ChartPackage.REFERENCE_LINE__LABEL:
				return LABEL_EDEFAULT == null ? getLabel() != null : !LABEL_EDEFAULT.equals(getLabel());
			case ChartPackage.REFERENCE_LINE__STROKE:
				return STROKE_EDEFAULT == null ? getStroke() != null : !STROKE_EDEFAULT.equals(getStroke());
			case ChartPackage.REFERENCE_LINE__STROKE_DASHARRAY:
				return STROKE_DASHARRAY_EDEFAULT == null ? getStrokeDasharray() != null : !STROKE_DASHARRAY_EDEFAULT.equals(getStrokeDasharray());
		}
		return super.eIsSet(featureID);
	}

} //ReferenceLineImpl
