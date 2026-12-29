/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;
import org.nasdanika.sdk.runtime.models.core.requirement.Verifiable;
import org.nasdanika.sdk.runtime.models.core.requirement.Verification;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Abstract Requirement</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractRequirementImpl#getVerifications <em>Verifications</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractRequirementImpl#getSubject <em>Subject</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractRequirementImpl#getCatalog <em>Catalog</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class AbstractRequirementImpl extends NamedElementImpl implements AbstractRequirement {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AbstractRequirementImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RequirementPackage.Literals.ABSTRACT_REQUIREMENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Verification> getVerifications() {
		return (EList<Verification>)eDynamicGet(RequirementPackage.ABSTRACT_REQUIREMENT__VERIFICATIONS, RequirementPackage.Literals.VERIFIABLE__VERIFICATIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Satisfier getSubject() {
		return (Satisfier)eDynamicGet(RequirementPackage.ABSTRACT_REQUIREMENT__SUBJECT, RequirementPackage.Literals.ABSTRACT_REQUIREMENT__SUBJECT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Satisfier basicGetSubject() {
		return (Satisfier)eDynamicGet(RequirementPackage.ABSTRACT_REQUIREMENT__SUBJECT, RequirementPackage.Literals.ABSTRACT_REQUIREMENT__SUBJECT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetSubject(Satisfier newSubject, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newSubject, RequirementPackage.ABSTRACT_REQUIREMENT__SUBJECT, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSubject(Satisfier newSubject) {
		eDynamicSet(RequirementPackage.ABSTRACT_REQUIREMENT__SUBJECT, RequirementPackage.Literals.ABSTRACT_REQUIREMENT__SUBJECT, newSubject);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequirementCatalog getCatalog() {
		return (RequirementCatalog)eDynamicGet(RequirementPackage.ABSTRACT_REQUIREMENT__CATALOG, RequirementPackage.Literals.ABSTRACT_REQUIREMENT__CATALOG, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequirementCatalog basicGetCatalog() {
		return (RequirementCatalog)eDynamicGet(RequirementPackage.ABSTRACT_REQUIREMENT__CATALOG, RequirementPackage.Literals.ABSTRACT_REQUIREMENT__CATALOG, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCatalog(RequirementCatalog newCatalog, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newCatalog, RequirementPackage.ABSTRACT_REQUIREMENT__CATALOG, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCatalog(RequirementCatalog newCatalog) {
		eDynamicSet(RequirementPackage.ABSTRACT_REQUIREMENT__CATALOG, RequirementPackage.Literals.ABSTRACT_REQUIREMENT__CATALOG, newCatalog);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Boolean getVerdict() {
		return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getVerdict(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case RequirementPackage.ABSTRACT_REQUIREMENT__SUBJECT:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetSubject((Satisfier)otherEnd, msgs);
			case RequirementPackage.ABSTRACT_REQUIREMENT__CATALOG:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetCatalog((RequirementCatalog)otherEnd, msgs);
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
			case RequirementPackage.ABSTRACT_REQUIREMENT__VERIFICATIONS:
				return ((InternalEList<?>)getVerifications()).basicRemove(otherEnd, msgs);
			case RequirementPackage.ABSTRACT_REQUIREMENT__SUBJECT:
				return basicSetSubject(null, msgs);
			case RequirementPackage.ABSTRACT_REQUIREMENT__CATALOG:
				return basicSetCatalog(null, msgs);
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
			case RequirementPackage.ABSTRACT_REQUIREMENT__SUBJECT:
				return eInternalContainer().eInverseRemove(this, RequirementPackage.SATISFIER__REQUIREMENTS, Satisfier.class, msgs);
			case RequirementPackage.ABSTRACT_REQUIREMENT__CATALOG:
				return eInternalContainer().eInverseRemove(this, RequirementPackage.REQUIREMENT_CATALOG__REQUIREMENTS, RequirementCatalog.class, msgs);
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
			case RequirementPackage.ABSTRACT_REQUIREMENT__VERIFICATIONS:
				return getVerifications();
			case RequirementPackage.ABSTRACT_REQUIREMENT__SUBJECT:
				if (resolve) return getSubject();
				return basicGetSubject();
			case RequirementPackage.ABSTRACT_REQUIREMENT__CATALOG:
				if (resolve) return getCatalog();
				return basicGetCatalog();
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
			case RequirementPackage.ABSTRACT_REQUIREMENT__VERIFICATIONS:
				getVerifications().clear();
				getVerifications().addAll((Collection<? extends Verification>)newValue);
				return;
			case RequirementPackage.ABSTRACT_REQUIREMENT__SUBJECT:
				setSubject((Satisfier)newValue);
				return;
			case RequirementPackage.ABSTRACT_REQUIREMENT__CATALOG:
				setCatalog((RequirementCatalog)newValue);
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
			case RequirementPackage.ABSTRACT_REQUIREMENT__VERIFICATIONS:
				getVerifications().clear();
				return;
			case RequirementPackage.ABSTRACT_REQUIREMENT__SUBJECT:
				setSubject((Satisfier)null);
				return;
			case RequirementPackage.ABSTRACT_REQUIREMENT__CATALOG:
				setCatalog((RequirementCatalog)null);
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
			case RequirementPackage.ABSTRACT_REQUIREMENT__VERIFICATIONS:
				return !getVerifications().isEmpty();
			case RequirementPackage.ABSTRACT_REQUIREMENT__SUBJECT:
				return basicGetSubject() != null;
			case RequirementPackage.ABSTRACT_REQUIREMENT__CATALOG:
				return basicGetCatalog() != null;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == Verifiable.class) {
			switch (derivedFeatureID) {
				case RequirementPackage.ABSTRACT_REQUIREMENT__VERIFICATIONS: return RequirementPackage.VERIFIABLE__VERIFICATIONS;
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == Verifiable.class) {
			switch (baseFeatureID) {
				case RequirementPackage.VERIFIABLE__VERIFICATIONS: return RequirementPackage.ABSTRACT_REQUIREMENT__VERIFICATIONS;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedOperationID(int baseOperationID, Class<?> baseClass) {
		if (baseClass == Verifiable.class) {
			switch (baseOperationID) {
				case RequirementPackage.VERIFIABLE___GET_VERDICT: return RequirementPackage.ABSTRACT_REQUIREMENT___GET_VERDICT;
				default: return -1;
			}
		}
		return super.eDerivedOperationID(baseOperationID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case RequirementPackage.ABSTRACT_REQUIREMENT___GET_VERDICT:
				return getVerdict();
		}
		return super.eInvoke(operationID, arguments);
	}

} //AbstractRequirementImpl
