/**
 */
package org.nasdanika.sdk.runtime.models.core.flow.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity;
import org.nasdanika.sdk.runtime.models.core.flow.ActivityCatalog;
import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Activity Catalog</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.impl.ActivityCatalogImpl#getActivities <em>Activities</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.impl.ActivityCatalogImpl#getActors <em>Actors</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ActivityCatalogImpl extends NamedElementImpl implements ActivityCatalog {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ActivityCatalogImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FlowPackage.Literals.ACTIVITY_CATALOG;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractActivity> getActivities() {
		return (EList<AbstractActivity>)eDynamicGet(FlowPackage.ACTIVITY_CATALOG__ACTIVITIES, FlowPackage.Literals.ACTIVITY_CATALOG__ACTIVITIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractActor> getActors() {
		return (EList<AbstractActor>)eDynamicGet(FlowPackage.ACTIVITY_CATALOG__ACTORS, FlowPackage.Literals.ACTIVITY_CATALOG__ACTORS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case FlowPackage.ACTIVITY_CATALOG__ACTIVITIES:
				return ((InternalEList<?>)getActivities()).basicRemove(otherEnd, msgs);
			case FlowPackage.ACTIVITY_CATALOG__ACTORS:
				return ((InternalEList<?>)getActors()).basicRemove(otherEnd, msgs);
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
			case FlowPackage.ACTIVITY_CATALOG__ACTIVITIES:
				return getActivities();
			case FlowPackage.ACTIVITY_CATALOG__ACTORS:
				return getActors();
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
			case FlowPackage.ACTIVITY_CATALOG__ACTIVITIES:
				getActivities().clear();
				getActivities().addAll((Collection<? extends AbstractActivity>)newValue);
				return;
			case FlowPackage.ACTIVITY_CATALOG__ACTORS:
				getActors().clear();
				getActors().addAll((Collection<? extends AbstractActor>)newValue);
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
			case FlowPackage.ACTIVITY_CATALOG__ACTIVITIES:
				getActivities().clear();
				return;
			case FlowPackage.ACTIVITY_CATALOG__ACTORS:
				getActors().clear();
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
			case FlowPackage.ACTIVITY_CATALOG__ACTIVITIES:
				return !getActivities().isEmpty();
			case FlowPackage.ACTIVITY_CATALOG__ACTORS:
				return !getActors().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ActivityCatalogImpl
