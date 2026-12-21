/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise.impl;

import java.util.Collection;
import java.util.Date;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl;

import org.nasdanika.sdk.runtime.models.core.enterprise.Delivery;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.Message;
import org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Delivery</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.DeliveryImpl#getMessage <em>Message</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.DeliveryImpl#getRecipients <em>Recipients</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.DeliveryImpl#getAt <em>At</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DeliveryImpl extends ModelElementImpl implements Delivery {
	/**
	 * The default value of the '{@link #getAt() <em>At</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAt()
	 * @generated
	 * @ordered
	 */
	protected static final Date AT_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DeliveryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EnterprisePackage.Literals.DELIVERY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Message getMessage() {
		return (Message)eDynamicGet(EnterprisePackage.DELIVERY__MESSAGE, EnterprisePackage.Literals.DELIVERY__MESSAGE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Message basicGetMessage() {
		return (Message)eDynamicGet(EnterprisePackage.DELIVERY__MESSAGE, EnterprisePackage.Literals.DELIVERY__MESSAGE, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetMessage(Message newMessage, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newMessage, EnterprisePackage.DELIVERY__MESSAGE, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMessage(Message newMessage) {
		eDynamicSet(EnterprisePackage.DELIVERY__MESSAGE, EnterprisePackage.Literals.DELIVERY__MESSAGE, newMessage);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Stakeholder> getRecipients() {
		return (EList<Stakeholder>)eDynamicGet(EnterprisePackage.DELIVERY__RECIPIENTS, EnterprisePackage.Literals.DELIVERY__RECIPIENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Date getAt() {
		return (Date)eDynamicGet(EnterprisePackage.DELIVERY__AT, EnterprisePackage.Literals.DELIVERY__AT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setAt(Date newAt) {
		eDynamicSet(EnterprisePackage.DELIVERY__AT, EnterprisePackage.Literals.DELIVERY__AT, newAt);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case EnterprisePackage.DELIVERY__MESSAGE:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetMessage((Message)otherEnd, msgs);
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
			case EnterprisePackage.DELIVERY__MESSAGE:
				return basicSetMessage(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
			case EnterprisePackage.DELIVERY__MESSAGE:
				return eInternalContainer().eInverseRemove(this, EnterprisePackage.MESSAGE__DELIVERIES, Message.class, msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case EnterprisePackage.DELIVERY__MESSAGE:
				if (resolve) return getMessage();
				return basicGetMessage();
			case EnterprisePackage.DELIVERY__RECIPIENTS:
				return getRecipients();
			case EnterprisePackage.DELIVERY__AT:
				return getAt();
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
			case EnterprisePackage.DELIVERY__MESSAGE:
				setMessage((Message)newValue);
				return;
			case EnterprisePackage.DELIVERY__RECIPIENTS:
				getRecipients().clear();
				getRecipients().addAll((Collection<? extends Stakeholder>)newValue);
				return;
			case EnterprisePackage.DELIVERY__AT:
				setAt((Date)newValue);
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
			case EnterprisePackage.DELIVERY__MESSAGE:
				setMessage((Message)null);
				return;
			case EnterprisePackage.DELIVERY__RECIPIENTS:
				getRecipients().clear();
				return;
			case EnterprisePackage.DELIVERY__AT:
				setAt(AT_EDEFAULT);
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
			case EnterprisePackage.DELIVERY__MESSAGE:
				return basicGetMessage() != null;
			case EnterprisePackage.DELIVERY__RECIPIENTS:
				return !getRecipients().isEmpty();
			case EnterprisePackage.DELIVERY__AT:
				return AT_EDEFAULT == null ? getAt() != null : !AT_EDEFAULT.equals(getAt());
		}
		return super.eIsSet(featureID);
	}

} //DeliveryImpl
