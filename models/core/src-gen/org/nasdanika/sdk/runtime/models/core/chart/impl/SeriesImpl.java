/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.Series;

import org.nasdanika.sdk.runtime.models.core.enterprise.impl.RepresentationElementImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Series</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.SeriesImpl#getName <em>Name</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.chart.impl.SeriesImpl#getDataKey <em>Data Key</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class SeriesImpl extends RepresentationElementImpl implements Series {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getDataKey() <em>Data Key</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDataKey()
	 * @generated
	 * @ordered
	 */
	protected static final String DATA_KEY_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SeriesImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChartPackage.Literals.SERIES;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getName() {
		return (String)eDynamicGet(ChartPackage.SERIES__NAME, ChartPackage.Literals.SERIES__NAME, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setName(String newName) {
		eDynamicSet(ChartPackage.SERIES__NAME, ChartPackage.Literals.SERIES__NAME, newName);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getDataKey() {
		return (String)eDynamicGet(ChartPackage.SERIES__DATA_KEY, ChartPackage.Literals.SERIES__DATA_KEY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDataKey(String newDataKey) {
		eDynamicSet(ChartPackage.SERIES__DATA_KEY, ChartPackage.Literals.SERIES__DATA_KEY, newDataKey);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ChartPackage.SERIES__NAME:
				return getName();
			case ChartPackage.SERIES__DATA_KEY:
				return getDataKey();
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
			case ChartPackage.SERIES__NAME:
				setName((String)newValue);
				return;
			case ChartPackage.SERIES__DATA_KEY:
				setDataKey((String)newValue);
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
			case ChartPackage.SERIES__NAME:
				setName(NAME_EDEFAULT);
				return;
			case ChartPackage.SERIES__DATA_KEY:
				setDataKey(DATA_KEY_EDEFAULT);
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
			case ChartPackage.SERIES__NAME:
				return NAME_EDEFAULT == null ? getName() != null : !NAME_EDEFAULT.equals(getName());
			case ChartPackage.SERIES__DATA_KEY:
				return DATA_KEY_EDEFAULT == null ? getDataKey() != null : !DATA_KEY_EDEFAULT.equals(getDataKey());
		}
		return super.eIsSet(featureID);
	}

} //SeriesImpl
