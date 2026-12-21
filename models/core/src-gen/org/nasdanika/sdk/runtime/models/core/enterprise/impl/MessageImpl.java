/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.enterprise.Channel;
import org.nasdanika.sdk.runtime.models.core.enterprise.Delivery;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.Message;
import org.nasdanika.sdk.runtime.models.core.enterprise.Part;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Message</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.MessageImpl#getParts <em>Parts</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.MessageImpl#getChannel <em>Channel</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.MessageImpl#getOriginal <em>Original</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.MessageImpl#getDeliveries <em>Deliveries</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MessageImpl extends NamedElementImpl implements Message {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MessageImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EnterprisePackage.Literals.MESSAGE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Part> getParts() {
		return (EList<Part>)eDynamicGet(EnterprisePackage.MESSAGE__PARTS, EnterprisePackage.Literals.MESSAGE__PARTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Channel getChannel() {
		return (Channel)eDynamicGet(EnterprisePackage.MESSAGE__CHANNEL, EnterprisePackage.Literals.MESSAGE__CHANNEL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Channel basicGetChannel() {
		return (Channel)eDynamicGet(EnterprisePackage.MESSAGE__CHANNEL, EnterprisePackage.Literals.MESSAGE__CHANNEL, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setChannel(Channel newChannel) {
		eDynamicSet(EnterprisePackage.MESSAGE__CHANNEL, EnterprisePackage.Literals.MESSAGE__CHANNEL, newChannel);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Message getOriginal() {
		return (Message)eDynamicGet(EnterprisePackage.MESSAGE__ORIGINAL, EnterprisePackage.Literals.MESSAGE__ORIGINAL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Message basicGetOriginal() {
		return (Message)eDynamicGet(EnterprisePackage.MESSAGE__ORIGINAL, EnterprisePackage.Literals.MESSAGE__ORIGINAL, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setOriginal(Message newOriginal) {
		eDynamicSet(EnterprisePackage.MESSAGE__ORIGINAL, EnterprisePackage.Literals.MESSAGE__ORIGINAL, newOriginal);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Delivery> getDeliveries() {
		return (EList<Delivery>)eDynamicGet(EnterprisePackage.MESSAGE__DELIVERIES, EnterprisePackage.Literals.MESSAGE__DELIVERIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case EnterprisePackage.MESSAGE__PARTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getParts()).basicAdd(otherEnd, msgs);
			case EnterprisePackage.MESSAGE__DELIVERIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getDeliveries()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case EnterprisePackage.MESSAGE__PARTS:
				return ((InternalEList<?>)getParts()).basicRemove(otherEnd, msgs);
			case EnterprisePackage.MESSAGE__DELIVERIES:
				return ((InternalEList<?>)getDeliveries()).basicRemove(otherEnd, msgs);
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
			case EnterprisePackage.MESSAGE__PARTS:
				return getParts();
			case EnterprisePackage.MESSAGE__CHANNEL:
				if (resolve) return getChannel();
				return basicGetChannel();
			case EnterprisePackage.MESSAGE__ORIGINAL:
				if (resolve) return getOriginal();
				return basicGetOriginal();
			case EnterprisePackage.MESSAGE__DELIVERIES:
				return getDeliveries();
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
			case EnterprisePackage.MESSAGE__PARTS:
				getParts().clear();
				getParts().addAll((Collection<? extends Part>)newValue);
				return;
			case EnterprisePackage.MESSAGE__CHANNEL:
				setChannel((Channel)newValue);
				return;
			case EnterprisePackage.MESSAGE__ORIGINAL:
				setOriginal((Message)newValue);
				return;
			case EnterprisePackage.MESSAGE__DELIVERIES:
				getDeliveries().clear();
				getDeliveries().addAll((Collection<? extends Delivery>)newValue);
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
			case EnterprisePackage.MESSAGE__PARTS:
				getParts().clear();
				return;
			case EnterprisePackage.MESSAGE__CHANNEL:
				setChannel((Channel)null);
				return;
			case EnterprisePackage.MESSAGE__ORIGINAL:
				setOriginal((Message)null);
				return;
			case EnterprisePackage.MESSAGE__DELIVERIES:
				getDeliveries().clear();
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
			case EnterprisePackage.MESSAGE__PARTS:
				return !getParts().isEmpty();
			case EnterprisePackage.MESSAGE__CHANNEL:
				return basicGetChannel() != null;
			case EnterprisePackage.MESSAGE__ORIGINAL:
				return basicGetOriginal() != null;
			case EnterprisePackage.MESSAGE__DELIVERIES:
				return !getDeliveries().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //MessageImpl
