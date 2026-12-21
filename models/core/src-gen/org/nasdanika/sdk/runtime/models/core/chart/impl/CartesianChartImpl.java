/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.chart.CartesianChart;
import org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid;
import org.nasdanika.sdk.runtime.models.core.chart.CartesianSeries;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.Layout;
import org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine;
import org.nasdanika.sdk.runtime.models.core.chart.XAxis;
import org.nasdanika.sdk.runtime.models.core.chart.YAxis;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Cartesian Chart</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianChartImpl#getXAxis <em>XAxis</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianChartImpl#getYAxes <em>YAxes</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianChartImpl#getGrid <em>Grid</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianChartImpl#getReferenceLines <em>Reference Lines</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianChartImpl#getLayout <em>Layout</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class CartesianChartImpl<S extends CartesianSeries> extends ChartImpl<S> implements CartesianChart<S> {
	/**
	 * The default value of the '{@link #getLayout() <em>Layout</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLayout()
	 * @generated
	 * @ordered
	 */
	protected static final Layout LAYOUT_EDEFAULT = Layout.HORIZONTAL;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CartesianChartImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.CARTESIAN_CHART;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public XAxis getXAxis() {
		return (XAxis)eDynamicGet(ChartPackage.CARTESIAN_CHART__XAXIS, ChartPackage.Literals.CARTESIAN_CHART__XAXIS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetXAxis(XAxis newXAxis, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newXAxis, ChartPackage.CARTESIAN_CHART__XAXIS, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setXAxis(XAxis newXAxis) {
		eDynamicSet(ChartPackage.CARTESIAN_CHART__XAXIS, ChartPackage.Literals.CARTESIAN_CHART__XAXIS, newXAxis);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<YAxis> getYAxes() {
		return (EList<YAxis>)eDynamicGet(ChartPackage.CARTESIAN_CHART__YAXES, ChartPackage.Literals.CARTESIAN_CHART__YAXES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CartesianGrid getGrid() {
		return (CartesianGrid)eDynamicGet(ChartPackage.CARTESIAN_CHART__GRID, ChartPackage.Literals.CARTESIAN_CHART__GRID, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetGrid(CartesianGrid newGrid, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newGrid, ChartPackage.CARTESIAN_CHART__GRID, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setGrid(CartesianGrid newGrid) {
		eDynamicSet(ChartPackage.CARTESIAN_CHART__GRID, ChartPackage.Literals.CARTESIAN_CHART__GRID, newGrid);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<ReferenceLine> getReferenceLines() {
		return (EList<ReferenceLine>)eDynamicGet(ChartPackage.CARTESIAN_CHART__REFERENCE_LINES, ChartPackage.Literals.CARTESIAN_CHART__REFERENCE_LINES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Layout getLayout() {
		return (Layout)eDynamicGet(ChartPackage.CARTESIAN_CHART__LAYOUT, ChartPackage.Literals.CARTESIAN_CHART__LAYOUT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLayout(Layout newLayout) {
		eDynamicSet(ChartPackage.CARTESIAN_CHART__LAYOUT, ChartPackage.Literals.CARTESIAN_CHART__LAYOUT, newLayout);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ChartPackage.CARTESIAN_CHART__XAXIS:
				return basicSetXAxis(null, msgs);
			case ChartPackage.CARTESIAN_CHART__YAXES:
				return ((InternalEList<?>)getYAxes()).basicRemove(otherEnd, msgs);
			case ChartPackage.CARTESIAN_CHART__GRID:
				return basicSetGrid(null, msgs);
			case ChartPackage.CARTESIAN_CHART__REFERENCE_LINES:
				return ((InternalEList<?>)getReferenceLines()).basicRemove(otherEnd, msgs);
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
			case ChartPackage.CARTESIAN_CHART__XAXIS:
				return getXAxis();
			case ChartPackage.CARTESIAN_CHART__YAXES:
				return getYAxes();
			case ChartPackage.CARTESIAN_CHART__GRID:
				return getGrid();
			case ChartPackage.CARTESIAN_CHART__REFERENCE_LINES:
				return getReferenceLines();
			case ChartPackage.CARTESIAN_CHART__LAYOUT:
				return getLayout();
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
			case ChartPackage.CARTESIAN_CHART__XAXIS:
				setXAxis((XAxis)newValue);
				return;
			case ChartPackage.CARTESIAN_CHART__YAXES:
				getYAxes().clear();
				getYAxes().addAll((Collection<? extends YAxis>)newValue);
				return;
			case ChartPackage.CARTESIAN_CHART__GRID:
				setGrid((CartesianGrid)newValue);
				return;
			case ChartPackage.CARTESIAN_CHART__REFERENCE_LINES:
				getReferenceLines().clear();
				getReferenceLines().addAll((Collection<? extends ReferenceLine>)newValue);
				return;
			case ChartPackage.CARTESIAN_CHART__LAYOUT:
				setLayout((Layout)newValue);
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
			case ChartPackage.CARTESIAN_CHART__XAXIS:
				setXAxis((XAxis)null);
				return;
			case ChartPackage.CARTESIAN_CHART__YAXES:
				getYAxes().clear();
				return;
			case ChartPackage.CARTESIAN_CHART__GRID:
				setGrid((CartesianGrid)null);
				return;
			case ChartPackage.CARTESIAN_CHART__REFERENCE_LINES:
				getReferenceLines().clear();
				return;
			case ChartPackage.CARTESIAN_CHART__LAYOUT:
				setLayout(LAYOUT_EDEFAULT);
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
			case ChartPackage.CARTESIAN_CHART__XAXIS:
				return getXAxis() != null;
			case ChartPackage.CARTESIAN_CHART__YAXES:
				return !getYAxes().isEmpty();
			case ChartPackage.CARTESIAN_CHART__GRID:
				return getGrid() != null;
			case ChartPackage.CARTESIAN_CHART__REFERENCE_LINES:
				return !getReferenceLines().isEmpty();
			case ChartPackage.CARTESIAN_CHART__LAYOUT:
				return getLayout() != LAYOUT_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //CartesianChartImpl
