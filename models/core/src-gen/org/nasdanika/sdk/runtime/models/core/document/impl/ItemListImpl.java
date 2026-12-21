/**
 */
package org.nasdanika.sdk.runtime.models.core.document.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.document.DocumentPackage;
import org.nasdanika.sdk.runtime.models.core.document.ItemList;

import org.nasdanika.sdk.runtime.models.core.enterprise.Representation;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Item List</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.impl.ItemListImpl#isOrdered <em>Ordered</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.impl.ItemListImpl#getItems <em>Items</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ItemListImpl extends BlockImpl implements ItemList {
	/**
	 * The default value of the '{@link #isOrdered() <em>Ordered</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isOrdered()
	 * @generated
	 * @ordered
	 */
	protected static final boolean ORDERED_EDEFAULT = false;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ItemListImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return DocumentPackage.Literals.ITEM_LIST;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isOrdered() {
		return (Boolean)eDynamicGet(DocumentPackage.ITEM_LIST__ORDERED, DocumentPackage.Literals.ITEM_LIST__ORDERED, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setOrdered(boolean newOrdered) {
		eDynamicSet(DocumentPackage.ITEM_LIST__ORDERED, DocumentPackage.Literals.ITEM_LIST__ORDERED, newOrdered);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Representation> getItems() {
		return (EList<Representation>)eDynamicGet(DocumentPackage.ITEM_LIST__ITEMS, DocumentPackage.Literals.ITEM_LIST__ITEMS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case DocumentPackage.ITEM_LIST__ITEMS:
				return ((InternalEList<?>)getItems()).basicRemove(otherEnd, msgs);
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
			case DocumentPackage.ITEM_LIST__ORDERED:
				return isOrdered();
			case DocumentPackage.ITEM_LIST__ITEMS:
				return getItems();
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
			case DocumentPackage.ITEM_LIST__ORDERED:
				setOrdered((Boolean)newValue);
				return;
			case DocumentPackage.ITEM_LIST__ITEMS:
				getItems().clear();
				getItems().addAll((Collection<? extends Representation>)newValue);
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
			case DocumentPackage.ITEM_LIST__ORDERED:
				setOrdered(ORDERED_EDEFAULT);
				return;
			case DocumentPackage.ITEM_LIST__ITEMS:
				getItems().clear();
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
			case DocumentPackage.ITEM_LIST__ORDERED:
				return isOrdered() != ORDERED_EDEFAULT;
			case DocumentPackage.ITEM_LIST__ITEMS:
				return !getItems().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ItemListImpl
