/**
 */
package org.nasdanika.sdk.runtime.models.core.document.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.document.DocumentPackage;
import org.nasdanika.sdk.runtime.models.core.document.Figure;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Figure</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.impl.FigureImpl#getLocation <em>Location</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.impl.FigureImpl#getTitle <em>Title</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.impl.FigureImpl#getAlternativeText <em>Alternative Text</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FigureImpl extends BlockImpl implements Figure {
	/**
	 * The default value of the '{@link #getLocation() <em>Location</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLocation()
	 * @generated
	 * @ordered
	 */
	protected static final String LOCATION_EDEFAULT = null;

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
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected FigureImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return DocumentPackage.Literals.FIGURE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getLocation() {
		return (String)eDynamicGet(DocumentPackage.FIGURE__LOCATION, DocumentPackage.Literals.FIGURE__LOCATION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLocation(String newLocation) {
		eDynamicSet(DocumentPackage.FIGURE__LOCATION, DocumentPackage.Literals.FIGURE__LOCATION, newLocation);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getTitle() {
		return (String)eDynamicGet(DocumentPackage.FIGURE__TITLE, DocumentPackage.Literals.FIGURE__TITLE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTitle(String newTitle) {
		eDynamicSet(DocumentPackage.FIGURE__TITLE, DocumentPackage.Literals.FIGURE__TITLE, newTitle);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getAlternativeText() {
		return (String)eDynamicGet(DocumentPackage.FIGURE__ALTERNATIVE_TEXT, DocumentPackage.Literals.FIGURE__ALTERNATIVE_TEXT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setAlternativeText(String newAlternativeText) {
		eDynamicSet(DocumentPackage.FIGURE__ALTERNATIVE_TEXT, DocumentPackage.Literals.FIGURE__ALTERNATIVE_TEXT, newAlternativeText);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case DocumentPackage.FIGURE__LOCATION:
				return getLocation();
			case DocumentPackage.FIGURE__TITLE:
				return getTitle();
			case DocumentPackage.FIGURE__ALTERNATIVE_TEXT:
				return getAlternativeText();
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
			case DocumentPackage.FIGURE__LOCATION:
				setLocation((String)newValue);
				return;
			case DocumentPackage.FIGURE__TITLE:
				setTitle((String)newValue);
				return;
			case DocumentPackage.FIGURE__ALTERNATIVE_TEXT:
				setAlternativeText((String)newValue);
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
			case DocumentPackage.FIGURE__LOCATION:
				setLocation(LOCATION_EDEFAULT);
				return;
			case DocumentPackage.FIGURE__TITLE:
				setTitle(TITLE_EDEFAULT);
				return;
			case DocumentPackage.FIGURE__ALTERNATIVE_TEXT:
				setAlternativeText(ALTERNATIVE_TEXT_EDEFAULT);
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
			case DocumentPackage.FIGURE__LOCATION:
				return LOCATION_EDEFAULT == null ? getLocation() != null : !LOCATION_EDEFAULT.equals(getLocation());
			case DocumentPackage.FIGURE__TITLE:
				return TITLE_EDEFAULT == null ? getTitle() != null : !TITLE_EDEFAULT.equals(getTitle());
			case DocumentPackage.FIGURE__ALTERNATIVE_TEXT:
				return ALTERNATIVE_TEXT_EDEFAULT == null ? getAlternativeText() != null : !ALTERNATIVE_TEXT_EDEFAULT.equals(getAlternativeText());
		}
		return super.eIsSet(featureID);
	}

} //FigureImpl
