/**
 */
package org.nasdanika.sdk.runtime.models.core.iam.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.Evaluator;

import org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl;

import org.nasdanika.sdk.runtime.models.core.iam.Action;
import org.nasdanika.sdk.runtime.models.core.iam.Effect;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;
import org.nasdanika.sdk.runtime.models.core.iam.Permission;

import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Permission</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.impl.PermissionImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.impl.PermissionImpl#getEffect <em>Effect</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.impl.PermissionImpl#getActions <em>Actions</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.impl.PermissionImpl#getResources <em>Resources</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.impl.PermissionImpl#getFeatures <em>Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.impl.PermissionImpl#getOperations <em>Operations</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.impl.PermissionImpl#getCondition <em>Condition</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PermissionImpl extends ModelElementImpl implements Permission {
	/**
	 * The default value of the '{@link #getEffect() <em>Effect</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEffect()
	 * @generated
	 * @ordered
	 */
	protected static final Effect EFFECT_EDEFAULT = Effect.ALLOW;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PermissionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return IamPackage.Literals.PERMISSION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(IamPackage.PERMISSION__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Effect getEffect() {
		return (Effect)eDynamicGet(IamPackage.PERMISSION__EFFECT, IamPackage.Literals.PERMISSION__EFFECT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setEffect(Effect newEffect) {
		eDynamicSet(IamPackage.PERMISSION__EFFECT, IamPackage.Literals.PERMISSION__EFFECT, newEffect);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Action> getActions() {
		return (EList<Action>)eDynamicGet(IamPackage.PERMISSION__ACTIONS, IamPackage.Literals.PERMISSION__ACTIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Evaluator getResources() {
		return (Evaluator)eDynamicGet(IamPackage.PERMISSION__RESOURCES, IamPackage.Literals.PERMISSION__RESOURCES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetResources(Evaluator newResources, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newResources, IamPackage.PERMISSION__RESOURCES, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setResources(Evaluator newResources) {
		eDynamicSet(IamPackage.PERMISSION__RESOURCES, IamPackage.Literals.PERMISSION__RESOURCES, newResources);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<String> getFeatures() {
		return (EList<String>)eDynamicGet(IamPackage.PERMISSION__FEATURES, IamPackage.Literals.PERMISSION__FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<String> getOperations() {
		return (EList<String>)eDynamicGet(IamPackage.PERMISSION__OPERATIONS, IamPackage.Literals.PERMISSION__OPERATIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Evaluator getCondition() {
		return (Evaluator)eDynamicGet(IamPackage.PERMISSION__CONDITION, IamPackage.Literals.PERMISSION__CONDITION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetCondition(Evaluator newCondition, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newCondition, IamPackage.PERMISSION__CONDITION, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCondition(Evaluator newCondition) {
		eDynamicSet(IamPackage.PERMISSION__CONDITION, IamPackage.Literals.PERMISSION__CONDITION, newCondition);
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
			case IamPackage.PERMISSION__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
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
			case IamPackage.PERMISSION__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case IamPackage.PERMISSION__RESOURCES:
				return basicSetResources(null, msgs);
			case IamPackage.PERMISSION__CONDITION:
				return basicSetCondition(null, msgs);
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
			case IamPackage.PERMISSION__OCCUPANCIES:
				return getOccupancies();
			case IamPackage.PERMISSION__EFFECT:
				return getEffect();
			case IamPackage.PERMISSION__ACTIONS:
				return getActions();
			case IamPackage.PERMISSION__RESOURCES:
				return getResources();
			case IamPackage.PERMISSION__FEATURES:
				return getFeatures();
			case IamPackage.PERMISSION__OPERATIONS:
				return getOperations();
			case IamPackage.PERMISSION__CONDITION:
				return getCondition();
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
			case IamPackage.PERMISSION__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case IamPackage.PERMISSION__EFFECT:
				setEffect((Effect)newValue);
				return;
			case IamPackage.PERMISSION__ACTIONS:
				getActions().clear();
				getActions().addAll((Collection<? extends Action>)newValue);
				return;
			case IamPackage.PERMISSION__RESOURCES:
				setResources((Evaluator)newValue);
				return;
			case IamPackage.PERMISSION__FEATURES:
				getFeatures().clear();
				getFeatures().addAll((Collection<? extends String>)newValue);
				return;
			case IamPackage.PERMISSION__OPERATIONS:
				getOperations().clear();
				getOperations().addAll((Collection<? extends String>)newValue);
				return;
			case IamPackage.PERMISSION__CONDITION:
				setCondition((Evaluator)newValue);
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
			case IamPackage.PERMISSION__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case IamPackage.PERMISSION__EFFECT:
				setEffect(EFFECT_EDEFAULT);
				return;
			case IamPackage.PERMISSION__ACTIONS:
				getActions().clear();
				return;
			case IamPackage.PERMISSION__RESOURCES:
				setResources((Evaluator)null);
				return;
			case IamPackage.PERMISSION__FEATURES:
				getFeatures().clear();
				return;
			case IamPackage.PERMISSION__OPERATIONS:
				getOperations().clear();
				return;
			case IamPackage.PERMISSION__CONDITION:
				setCondition((Evaluator)null);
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
			case IamPackage.PERMISSION__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case IamPackage.PERMISSION__EFFECT:
				return getEffect() != EFFECT_EDEFAULT;
			case IamPackage.PERMISSION__ACTIONS:
				return !getActions().isEmpty();
			case IamPackage.PERMISSION__RESOURCES:
				return getResources() != null;
			case IamPackage.PERMISSION__FEATURES:
				return !getFeatures().isEmpty();
			case IamPackage.PERMISSION__OPERATIONS:
				return !getOperations().isEmpty();
			case IamPackage.PERMISSION__CONDITION:
				return getCondition() != null;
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
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case IamPackage.PERMISSION__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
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
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return IamPackage.PERMISSION__OCCUPANCIES;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //PermissionImpl
