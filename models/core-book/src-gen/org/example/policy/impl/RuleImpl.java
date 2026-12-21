/**
 */
package org.example.policy.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.example.policy.Policy;
import org.example.policy.PolicyPackage;
import org.example.policy.Rule;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.example.AbstractExample;
import org.nasdanika.sdk.runtime.models.core.example.ExamplePackage;
import org.nasdanika.sdk.runtime.models.core.example.Exemplified;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Rule</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.example.policy.impl.RuleImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.example.policy.impl.RuleImpl#getExamples <em>Examples</em>}</li>
 *   <li>{@link org.example.policy.impl.RuleImpl#getPolicy <em>Policy</em>}</li>
 *   <li>{@link org.example.policy.impl.RuleImpl#getRetention <em>Retention</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RuleImpl extends NamedElementImpl implements Rule {
	/**
	 * The default value of the '{@link #getRetention() <em>Retention</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRetention()
	 * @generated
	 * @ordered
	 */
	protected static final String RETENTION_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RuleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return PolicyPackage.Literals.RULE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(PolicyPackage.RULE__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractExample> getExamples() {
		return (EList<AbstractExample>)eDynamicGet(PolicyPackage.RULE__EXAMPLES, ExamplePackage.Literals.EXEMPLIFIED__EXAMPLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Policy getPolicy() {
		return (Policy)eDynamicGet(PolicyPackage.RULE__POLICY, PolicyPackage.Literals.RULE__POLICY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Policy basicGetPolicy() {
		return (Policy)eDynamicGet(PolicyPackage.RULE__POLICY, PolicyPackage.Literals.RULE__POLICY, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetPolicy(Policy newPolicy, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newPolicy, PolicyPackage.RULE__POLICY, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPolicy(Policy newPolicy) {
		eDynamicSet(PolicyPackage.RULE__POLICY, PolicyPackage.Literals.RULE__POLICY, newPolicy);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getRetention() {
		return (String)eDynamicGet(PolicyPackage.RULE__RETENTION, PolicyPackage.Literals.RULE__RETENTION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setRetention(String newRetention) {
		eDynamicSet(PolicyPackage.RULE__RETENTION, PolicyPackage.Literals.RULE__RETENTION, newRetention);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case PolicyPackage.RULE__POLICY:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetPolicy((Policy)otherEnd, msgs);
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
			case PolicyPackage.RULE__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case PolicyPackage.RULE__EXAMPLES:
				return ((InternalEList<?>)getExamples()).basicRemove(otherEnd, msgs);
			case PolicyPackage.RULE__POLICY:
				return basicSetPolicy(null, msgs);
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
			case PolicyPackage.RULE__POLICY:
				return eInternalContainer().eInverseRemove(this, PolicyPackage.POLICY__RULES, Policy.class, msgs);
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
			case PolicyPackage.RULE__ACCESS_CONTROL:
				return getAccessControl();
			case PolicyPackage.RULE__EXAMPLES:
				return getExamples();
			case PolicyPackage.RULE__POLICY:
				if (resolve) return getPolicy();
				return basicGetPolicy();
			case PolicyPackage.RULE__RETENTION:
				return getRetention();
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
			case PolicyPackage.RULE__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case PolicyPackage.RULE__EXAMPLES:
				getExamples().clear();
				getExamples().addAll((Collection<? extends AbstractExample>)newValue);
				return;
			case PolicyPackage.RULE__POLICY:
				setPolicy((Policy)newValue);
				return;
			case PolicyPackage.RULE__RETENTION:
				setRetention((String)newValue);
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
			case PolicyPackage.RULE__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case PolicyPackage.RULE__EXAMPLES:
				getExamples().clear();
				return;
			case PolicyPackage.RULE__POLICY:
				setPolicy((Policy)null);
				return;
			case PolicyPackage.RULE__RETENTION:
				setRetention(RETENTION_EDEFAULT);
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
			case PolicyPackage.RULE__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case PolicyPackage.RULE__EXAMPLES:
				return !getExamples().isEmpty();
			case PolicyPackage.RULE__POLICY:
				return basicGetPolicy() != null;
			case PolicyPackage.RULE__RETENTION:
				return RETENTION_EDEFAULT == null ? getRetention() != null : !RETENTION_EDEFAULT.equals(getRetention());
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
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case PolicyPackage.RULE__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == Exemplified.class) {
			switch (derivedFeatureID) {
				case PolicyPackage.RULE__EXAMPLES: return ExamplePackage.EXEMPLIFIED__EXAMPLES;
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
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return PolicyPackage.RULE__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == Exemplified.class) {
			switch (baseFeatureID) {
				case ExamplePackage.EXEMPLIFIED__EXAMPLES: return PolicyPackage.RULE__EXAMPLES;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //RuleImpl
