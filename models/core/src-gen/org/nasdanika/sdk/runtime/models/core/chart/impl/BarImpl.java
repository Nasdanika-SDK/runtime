/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.chart.Bar;
import org.nasdanika.sdk.runtime.models.core.chart.Cell;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Bar</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BarImpl#getFill <em>Fill</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BarImpl#getStackId <em>Stack Id</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BarImpl#getCells <em>Cells</em>}</li>
 * </ul>
 *
 * @generated
 */
public class BarImpl extends CartesianSeriesImpl implements Bar {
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
	protected BarImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.BAR;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getFill() {
		return (String)eDynamicGet(ChartPackage.BAR__FILL, ChartPackage.Literals.BAR__FILL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setFill(String newFill) {
		eDynamicSet(ChartPackage.BAR__FILL, ChartPackage.Literals.BAR__FILL, newFill);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getStackId() {
		return (String)eDynamicGet(ChartPackage.BAR__STACK_ID, ChartPackage.Literals.BAR__STACK_ID, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStackId(String newStackId) {
		eDynamicSet(ChartPackage.BAR__STACK_ID, ChartPackage.Literals.BAR__STACK_ID, newStackId);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Cell> getCells() {
		return (EList<Cell>)eDynamicGet(ChartPackage.BAR__CELLS, ChartPackage.Literals.BAR__CELLS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ChartPackage.BAR__CELLS:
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
			case ChartPackage.BAR__FILL:
				return getFill();
			case ChartPackage.BAR__STACK_ID:
				return getStackId();
			case ChartPackage.BAR__CELLS:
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
			case ChartPackage.BAR__FILL:
				setFill((String)newValue);
				return;
			case ChartPackage.BAR__STACK_ID:
				setStackId((String)newValue);
				return;
			case ChartPackage.BAR__CELLS:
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
			case ChartPackage.BAR__FILL:
				setFill(FILL_EDEFAULT);
				return;
			case ChartPackage.BAR__STACK_ID:
				setStackId(STACK_ID_EDEFAULT);
				return;
			case ChartPackage.BAR__CELLS:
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
			case ChartPackage.BAR__FILL:
				return FILL_EDEFAULT == null ? getFill() != null : !FILL_EDEFAULT.equals(getFill());
			case ChartPackage.BAR__STACK_ID:
				return STACK_ID_EDEFAULT == null ? getStackId() != null : !STACK_ID_EDEFAULT.equals(getStackId());
			case ChartPackage.BAR__CELLS:
				return !getCells().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //BarImpl
