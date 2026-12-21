/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise.impl;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl;

import org.nasdanika.sdk.runtime.models.core.enterprise.AbstractView;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.Format;
import org.nasdanika.sdk.runtime.models.core.enterprise.Message;
import org.nasdanika.sdk.runtime.models.core.enterprise.Part;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Part</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.PartImpl#getMessage <em>Message</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.PartImpl#getView <em>View</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.impl.PartImpl#getFormat <em>Format</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PartImpl extends ModelElementImpl implements Part {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PartImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EnterprisePackage.Literals.PART;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Message getMessage() {
		return (Message)eDynamicGet(EnterprisePackage.PART__MESSAGE, EnterprisePackage.Literals.PART__MESSAGE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Message basicGetMessage() {
		return (Message)eDynamicGet(EnterprisePackage.PART__MESSAGE, EnterprisePackage.Literals.PART__MESSAGE, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetMessage(Message newMessage, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newMessage, EnterprisePackage.PART__MESSAGE, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setMessage(Message newMessage) {
		eDynamicSet(EnterprisePackage.PART__MESSAGE, EnterprisePackage.Literals.PART__MESSAGE, newMessage);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractView getView() {
		return (AbstractView)eDynamicGet(EnterprisePackage.PART__VIEW, EnterprisePackage.Literals.PART__VIEW, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractView basicGetView() {
		return (AbstractView)eDynamicGet(EnterprisePackage.PART__VIEW, EnterprisePackage.Literals.PART__VIEW, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetView(AbstractView newView, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newView, EnterprisePackage.PART__VIEW, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setView(AbstractView newView) {
		eDynamicSet(EnterprisePackage.PART__VIEW, EnterprisePackage.Literals.PART__VIEW, newView);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Format getFormat() {
		return (Format)eDynamicGet(EnterprisePackage.PART__FORMAT, EnterprisePackage.Literals.PART__FORMAT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Format basicGetFormat() {
		return (Format)eDynamicGet(EnterprisePackage.PART__FORMAT, EnterprisePackage.Literals.PART__FORMAT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setFormat(Format newFormat) {
		eDynamicSet(EnterprisePackage.PART__FORMAT, EnterprisePackage.Literals.PART__FORMAT, newFormat);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case EnterprisePackage.PART__MESSAGE:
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
			case EnterprisePackage.PART__MESSAGE:
				return basicSetMessage(null, msgs);
			case EnterprisePackage.PART__VIEW:
				return basicSetView(null, msgs);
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
			case EnterprisePackage.PART__MESSAGE:
				return eInternalContainer().eInverseRemove(this, EnterprisePackage.MESSAGE__PARTS, Message.class, msgs);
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
			case EnterprisePackage.PART__MESSAGE:
				if (resolve) return getMessage();
				return basicGetMessage();
			case EnterprisePackage.PART__VIEW:
				if (resolve) return getView();
				return basicGetView();
			case EnterprisePackage.PART__FORMAT:
				if (resolve) return getFormat();
				return basicGetFormat();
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
			case EnterprisePackage.PART__MESSAGE:
				setMessage((Message)newValue);
				return;
			case EnterprisePackage.PART__VIEW:
				setView((AbstractView)newValue);
				return;
			case EnterprisePackage.PART__FORMAT:
				setFormat((Format)newValue);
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
			case EnterprisePackage.PART__MESSAGE:
				setMessage((Message)null);
				return;
			case EnterprisePackage.PART__VIEW:
				setView((AbstractView)null);
				return;
			case EnterprisePackage.PART__FORMAT:
				setFormat((Format)null);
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
			case EnterprisePackage.PART__MESSAGE:
				return basicGetMessage() != null;
			case EnterprisePackage.PART__VIEW:
				return basicGetView() != null;
			case EnterprisePackage.PART__FORMAT:
				return basicGetFormat() != null;
		}
		return super.eIsSet(featureID);
	}

} //PartImpl
