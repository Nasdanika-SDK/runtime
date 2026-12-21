/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise.impl;

import java.util.Collection;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.enterprise.Concern;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.Viewpoint;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Viewpoint</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.ViewpointImpl#getFrames <em>Frames</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.ViewpointImpl#getElementKinds <em>Element Kinds</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ViewpointImpl extends NamedElementImpl implements Viewpoint {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ViewpointImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EnterprisePackage.Literals.VIEWPOINT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Concern> getFrames() {
		return (EList<Concern>)eDynamicGet(EnterprisePackage.VIEWPOINT__FRAMES, EnterprisePackage.Literals.VIEWPOINT__FRAMES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EClass> getElementKinds() {
		return (EList<EClass>)eDynamicGet(EnterprisePackage.VIEWPOINT__ELEMENT_KINDS, EnterprisePackage.Literals.VIEWPOINT__ELEMENT_KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case EnterprisePackage.VIEWPOINT__FRAMES:
				return getFrames();
			case EnterprisePackage.VIEWPOINT__ELEMENT_KINDS:
				return getElementKinds();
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
			case EnterprisePackage.VIEWPOINT__FRAMES:
				getFrames().clear();
				getFrames().addAll((Collection<? extends Concern>)newValue);
				return;
			case EnterprisePackage.VIEWPOINT__ELEMENT_KINDS:
				getElementKinds().clear();
				getElementKinds().addAll((Collection<? extends EClass>)newValue);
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
			case EnterprisePackage.VIEWPOINT__FRAMES:
				getFrames().clear();
				return;
			case EnterprisePackage.VIEWPOINT__ELEMENT_KINDS:
				getElementKinds().clear();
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
			case EnterprisePackage.VIEWPOINT__FRAMES:
				return !getFrames().isEmpty();
			case EnterprisePackage.VIEWPOINT__ELEMENT_KINDS:
				return !getElementKinds().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ViewpointImpl
