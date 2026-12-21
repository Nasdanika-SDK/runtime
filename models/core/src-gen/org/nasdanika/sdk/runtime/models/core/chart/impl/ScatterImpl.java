/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.chart.Border;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.Scatter;
import org.nasdanika.sdk.runtime.models.core.chart.Shade;
import org.nasdanika.sdk.runtime.models.core.chart.Shape;
import org.nasdanika.sdk.runtime.models.core.chart.ZAxis;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Scatter</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterImpl#getFill <em>Fill</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterImpl#getShape <em>Shape</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterImpl#getNameKey <em>Name Key</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterImpl#isLabel <em>Label</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterImpl#getZAxis <em>ZAxis</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterImpl#getShade <em>Shade</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterImpl#getBorder <em>Border</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ScatterImpl extends CartesianSeriesImpl implements Scatter {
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
	 * The default value of the '{@link #getShape() <em>Shape</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getShape()
	 * @generated
	 * @ordered
	 */
	protected static final Shape SHAPE_EDEFAULT = Shape.CIRCLE;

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
	protected ScatterImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.SCATTER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getFill() {
		return (String)eDynamicGet(ChartPackage.SCATTER__FILL, ChartPackage.Literals.SCATTER__FILL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setFill(String newFill) {
		eDynamicSet(ChartPackage.SCATTER__FILL, ChartPackage.Literals.SCATTER__FILL, newFill);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Shape getShape() {
		return (Shape)eDynamicGet(ChartPackage.SCATTER__SHAPE, ChartPackage.Literals.SCATTER__SHAPE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setShape(Shape newShape) {
		eDynamicSet(ChartPackage.SCATTER__SHAPE, ChartPackage.Literals.SCATTER__SHAPE, newShape);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getNameKey() {
		return (String)eDynamicGet(ChartPackage.SCATTER__NAME_KEY, ChartPackage.Literals.SCATTER__NAME_KEY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setNameKey(String newNameKey) {
		eDynamicSet(ChartPackage.SCATTER__NAME_KEY, ChartPackage.Literals.SCATTER__NAME_KEY, newNameKey);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isLabel() {
		return (Boolean)eDynamicGet(ChartPackage.SCATTER__LABEL, ChartPackage.Literals.SCATTER__LABEL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLabel(boolean newLabel) {
		eDynamicSet(ChartPackage.SCATTER__LABEL, ChartPackage.Literals.SCATTER__LABEL, newLabel);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ZAxis getZAxis() {
		return (ZAxis)eDynamicGet(ChartPackage.SCATTER__ZAXIS, ChartPackage.Literals.SCATTER__ZAXIS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetZAxis(ZAxis newZAxis, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newZAxis, ChartPackage.SCATTER__ZAXIS, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setZAxis(ZAxis newZAxis) {
		eDynamicSet(ChartPackage.SCATTER__ZAXIS, ChartPackage.Literals.SCATTER__ZAXIS, newZAxis);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Shade getShade() {
		return (Shade)eDynamicGet(ChartPackage.SCATTER__SHADE, ChartPackage.Literals.SCATTER__SHADE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetShade(Shade newShade, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newShade, ChartPackage.SCATTER__SHADE, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setShade(Shade newShade) {
		eDynamicSet(ChartPackage.SCATTER__SHADE, ChartPackage.Literals.SCATTER__SHADE, newShade);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Border getBorder() {
		return (Border)eDynamicGet(ChartPackage.SCATTER__BORDER, ChartPackage.Literals.SCATTER__BORDER, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetBorder(Border newBorder, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newBorder, ChartPackage.SCATTER__BORDER, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBorder(Border newBorder) {
		eDynamicSet(ChartPackage.SCATTER__BORDER, ChartPackage.Literals.SCATTER__BORDER, newBorder);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ChartPackage.SCATTER__ZAXIS:
				return basicSetZAxis(null, msgs);
			case ChartPackage.SCATTER__SHADE:
				return basicSetShade(null, msgs);
			case ChartPackage.SCATTER__BORDER:
				return basicSetBorder(null, msgs);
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
			case ChartPackage.SCATTER__FILL:
				return getFill();
			case ChartPackage.SCATTER__SHAPE:
				return getShape();
			case ChartPackage.SCATTER__NAME_KEY:
				return getNameKey();
			case ChartPackage.SCATTER__LABEL:
				return isLabel();
			case ChartPackage.SCATTER__ZAXIS:
				return getZAxis();
			case ChartPackage.SCATTER__SHADE:
				return getShade();
			case ChartPackage.SCATTER__BORDER:
				return getBorder();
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
			case ChartPackage.SCATTER__FILL:
				setFill((String)newValue);
				return;
			case ChartPackage.SCATTER__SHAPE:
				setShape((Shape)newValue);
				return;
			case ChartPackage.SCATTER__NAME_KEY:
				setNameKey((String)newValue);
				return;
			case ChartPackage.SCATTER__LABEL:
				setLabel((Boolean)newValue);
				return;
			case ChartPackage.SCATTER__ZAXIS:
				setZAxis((ZAxis)newValue);
				return;
			case ChartPackage.SCATTER__SHADE:
				setShade((Shade)newValue);
				return;
			case ChartPackage.SCATTER__BORDER:
				setBorder((Border)newValue);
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
			case ChartPackage.SCATTER__FILL:
				setFill(FILL_EDEFAULT);
				return;
			case ChartPackage.SCATTER__SHAPE:
				setShape(SHAPE_EDEFAULT);
				return;
			case ChartPackage.SCATTER__NAME_KEY:
				setNameKey(NAME_KEY_EDEFAULT);
				return;
			case ChartPackage.SCATTER__LABEL:
				setLabel(LABEL_EDEFAULT);
				return;
			case ChartPackage.SCATTER__ZAXIS:
				setZAxis((ZAxis)null);
				return;
			case ChartPackage.SCATTER__SHADE:
				setShade((Shade)null);
				return;
			case ChartPackage.SCATTER__BORDER:
				setBorder((Border)null);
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
			case ChartPackage.SCATTER__FILL:
				return FILL_EDEFAULT == null ? getFill() != null : !FILL_EDEFAULT.equals(getFill());
			case ChartPackage.SCATTER__SHAPE:
				return getShape() != SHAPE_EDEFAULT;
			case ChartPackage.SCATTER__NAME_KEY:
				return NAME_KEY_EDEFAULT == null ? getNameKey() != null : !NAME_KEY_EDEFAULT.equals(getNameKey());
			case ChartPackage.SCATTER__LABEL:
				return isLabel() != LABEL_EDEFAULT;
			case ChartPackage.SCATTER__ZAXIS:
				return getZAxis() != null;
			case ChartPackage.SCATTER__SHADE:
				return getShade() != null;
			case ChartPackage.SCATTER__BORDER:
				return getBorder() != null;
		}
		return super.eIsSet(featureID);
	}

} //ScatterImpl
