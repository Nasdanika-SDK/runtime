/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.chart.Chart;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.Legend;
import org.nasdanika.sdk.runtime.models.core.chart.Series;
import org.nasdanika.sdk.runtime.models.core.chart.Tooltip;

import org.nasdanika.sdk.runtime.models.core.document.AbstractFrame;

import org.nasdanika.sdk.runtime.models.core.document.impl.BlockImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Chart</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl#getTitle <em>Title</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl#getAlternativeText <em>Alternative Text</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl#getData <em>Data</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl#getSeries <em>Series</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl#getLegend <em>Legend</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl#getTooltip <em>Tooltip</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl#getColors <em>Colors</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl#getWidth <em>Width</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl#getHeight <em>Height</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class ChartImpl<S extends Series> extends BlockImpl implements Chart<S> {
	/**
	 * The default value of the '{@link #getTitle() <em>Title</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitle()
	 * @generated
	 * @ordered
	 */
	protected static final String TITLE_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getAlternativeText() <em>Alternative Text</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAlternativeText()
	 * @generated
	 * @ordered
	 */
	protected static final String ALTERNATIVE_TEXT_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getWidth() <em>Width</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWidth()
	 * @generated
	 * @ordered
	 */
	protected static final int WIDTH_EDEFAULT = 640;

	/**
	 * The default value of the '{@link #getHeight() <em>Height</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHeight()
	 * @generated
	 * @ordered
	 */
	protected static final int HEIGHT_EDEFAULT = 360;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ChartImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.CHART;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getTitle() {
		return (String)eDynamicGet(ChartPackage.CHART__TITLE, ChartPackage.Literals.CHART__TITLE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTitle(String newTitle) {
		eDynamicSet(ChartPackage.CHART__TITLE, ChartPackage.Literals.CHART__TITLE, newTitle);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getAlternativeText() {
		return (String)eDynamicGet(ChartPackage.CHART__ALTERNATIVE_TEXT, ChartPackage.Literals.CHART__ALTERNATIVE_TEXT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setAlternativeText(String newAlternativeText) {
		eDynamicSet(ChartPackage.CHART__ALTERNATIVE_TEXT, ChartPackage.Literals.CHART__ALTERNATIVE_TEXT, newAlternativeText);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractFrame getData() {
		return (AbstractFrame)eDynamicGet(ChartPackage.CHART__DATA, ChartPackage.Literals.CHART__DATA, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractFrame basicGetData() {
		return (AbstractFrame)eDynamicGet(ChartPackage.CHART__DATA, ChartPackage.Literals.CHART__DATA, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetData(AbstractFrame newData, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newData, ChartPackage.CHART__DATA, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setData(AbstractFrame newData) {
		eDynamicSet(ChartPackage.CHART__DATA, ChartPackage.Literals.CHART__DATA, newData);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<S> getSeries() {
		return (EList<S>)eDynamicGet(ChartPackage.CHART__SERIES, ChartPackage.Literals.CHART__SERIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Legend getLegend() {
		return (Legend)eDynamicGet(ChartPackage.CHART__LEGEND, ChartPackage.Literals.CHART__LEGEND, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetLegend(Legend newLegend, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newLegend, ChartPackage.CHART__LEGEND, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLegend(Legend newLegend) {
		eDynamicSet(ChartPackage.CHART__LEGEND, ChartPackage.Literals.CHART__LEGEND, newLegend);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Tooltip getTooltip() {
		return (Tooltip)eDynamicGet(ChartPackage.CHART__TOOLTIP, ChartPackage.Literals.CHART__TOOLTIP, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTooltip(Tooltip newTooltip, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newTooltip, ChartPackage.CHART__TOOLTIP, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTooltip(Tooltip newTooltip) {
		eDynamicSet(ChartPackage.CHART__TOOLTIP, ChartPackage.Literals.CHART__TOOLTIP, newTooltip);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<String> getColors() {
		return (EList<String>)eDynamicGet(ChartPackage.CHART__COLORS, ChartPackage.Literals.CHART__COLORS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getWidth() {
		return (Integer)eDynamicGet(ChartPackage.CHART__WIDTH, ChartPackage.Literals.CHART__WIDTH, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setWidth(int newWidth) {
		eDynamicSet(ChartPackage.CHART__WIDTH, ChartPackage.Literals.CHART__WIDTH, newWidth);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getHeight() {
		return (Integer)eDynamicGet(ChartPackage.CHART__HEIGHT, ChartPackage.Literals.CHART__HEIGHT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setHeight(int newHeight) {
		eDynamicSet(ChartPackage.CHART__HEIGHT, ChartPackage.Literals.CHART__HEIGHT, newHeight);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ChartPackage.CHART__DATA:
				return basicSetData(null, msgs);
			case ChartPackage.CHART__SERIES:
				return ((InternalEList<?>)getSeries()).basicRemove(otherEnd, msgs);
			case ChartPackage.CHART__LEGEND:
				return basicSetLegend(null, msgs);
			case ChartPackage.CHART__TOOLTIP:
				return basicSetTooltip(null, msgs);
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
			case ChartPackage.CHART__TITLE:
				return getTitle();
			case ChartPackage.CHART__ALTERNATIVE_TEXT:
				return getAlternativeText();
			case ChartPackage.CHART__DATA:
				if (resolve) return getData();
				return basicGetData();
			case ChartPackage.CHART__SERIES:
				return getSeries();
			case ChartPackage.CHART__LEGEND:
				return getLegend();
			case ChartPackage.CHART__TOOLTIP:
				return getTooltip();
			case ChartPackage.CHART__COLORS:
				return getColors();
			case ChartPackage.CHART__WIDTH:
				return getWidth();
			case ChartPackage.CHART__HEIGHT:
				return getHeight();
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
			case ChartPackage.CHART__TITLE:
				setTitle((String)newValue);
				return;
			case ChartPackage.CHART__ALTERNATIVE_TEXT:
				setAlternativeText((String)newValue);
				return;
			case ChartPackage.CHART__DATA:
				setData((AbstractFrame)newValue);
				return;
			case ChartPackage.CHART__SERIES:
				getSeries().clear();
				getSeries().addAll((Collection<? extends S>)newValue);
				return;
			case ChartPackage.CHART__LEGEND:
				setLegend((Legend)newValue);
				return;
			case ChartPackage.CHART__TOOLTIP:
				setTooltip((Tooltip)newValue);
				return;
			case ChartPackage.CHART__COLORS:
				getColors().clear();
				getColors().addAll((Collection<? extends String>)newValue);
				return;
			case ChartPackage.CHART__WIDTH:
				setWidth((Integer)newValue);
				return;
			case ChartPackage.CHART__HEIGHT:
				setHeight((Integer)newValue);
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
			case ChartPackage.CHART__TITLE:
				setTitle(TITLE_EDEFAULT);
				return;
			case ChartPackage.CHART__ALTERNATIVE_TEXT:
				setAlternativeText(ALTERNATIVE_TEXT_EDEFAULT);
				return;
			case ChartPackage.CHART__DATA:
				setData((AbstractFrame)null);
				return;
			case ChartPackage.CHART__SERIES:
				getSeries().clear();
				return;
			case ChartPackage.CHART__LEGEND:
				setLegend((Legend)null);
				return;
			case ChartPackage.CHART__TOOLTIP:
				setTooltip((Tooltip)null);
				return;
			case ChartPackage.CHART__COLORS:
				getColors().clear();
				return;
			case ChartPackage.CHART__WIDTH:
				setWidth(WIDTH_EDEFAULT);
				return;
			case ChartPackage.CHART__HEIGHT:
				setHeight(HEIGHT_EDEFAULT);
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
			case ChartPackage.CHART__TITLE:
				return TITLE_EDEFAULT == null ? getTitle() != null : !TITLE_EDEFAULT.equals(getTitle());
			case ChartPackage.CHART__ALTERNATIVE_TEXT:
				return ALTERNATIVE_TEXT_EDEFAULT == null ? getAlternativeText() != null : !ALTERNATIVE_TEXT_EDEFAULT.equals(getAlternativeText());
			case ChartPackage.CHART__DATA:
				return basicGetData() != null;
			case ChartPackage.CHART__SERIES:
				return !getSeries().isEmpty();
			case ChartPackage.CHART__LEGEND:
				return getLegend() != null;
			case ChartPackage.CHART__TOOLTIP:
				return getTooltip() != null;
			case ChartPackage.CHART__COLORS:
				return !getColors().isEmpty();
			case ChartPackage.CHART__WIDTH:
				return getWidth() != WIDTH_EDEFAULT;
			case ChartPackage.CHART__HEIGHT:
				return getHeight() != HEIGHT_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //ChartImpl
