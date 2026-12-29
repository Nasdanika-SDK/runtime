/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Embodiment;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration;
import org.nasdanika.sdk.runtime.models.core.decision.binding.ExplorationStrategy;

import org.nasdanika.sdk.runtime.models.core.occupancy.Region;

import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Work;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Exploration</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.ExplorationImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.ExplorationImpl#getStrategy <em>Strategy</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.ExplorationImpl#getRegion <em>Region</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.ExplorationImpl#getBudget <em>Budget</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.impl.ExplorationImpl#getProduced <em>Produced</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ExplorationImpl extends NamedElementImpl implements Exploration {
	/**
	 * The default value of the '{@link #getStrategy() <em>Strategy</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStrategy()
	 * @generated
	 * @ordered
	 */
	protected static final ExplorationStrategy STRATEGY_EDEFAULT = ExplorationStrategy.EXHAUSTIVE;

	/**
	 * The default value of the '{@link #getBudget() <em>Budget</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBudget()
	 * @generated
	 * @ordered
	 */
	protected static final String BUDGET_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ExplorationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BindingPackage.Literals.EXPLORATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(BindingPackage.EXPLORATION__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ExplorationStrategy getStrategy() {
		return (ExplorationStrategy)eDynamicGet(BindingPackage.EXPLORATION__STRATEGY, BindingPackage.Literals.EXPLORATION__STRATEGY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setStrategy(ExplorationStrategy newStrategy) {
		eDynamicSet(BindingPackage.EXPLORATION__STRATEGY, BindingPackage.Literals.EXPLORATION__STRATEGY, newStrategy);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Region getRegion() {
		return (Region)eDynamicGet(BindingPackage.EXPLORATION__REGION, BindingPackage.Literals.EXPLORATION__REGION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetRegion(Region newRegion, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newRegion, BindingPackage.EXPLORATION__REGION, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setRegion(Region newRegion) {
		eDynamicSet(BindingPackage.EXPLORATION__REGION, BindingPackage.Literals.EXPLORATION__REGION, newRegion);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getBudget() {
		return (String)eDynamicGet(BindingPackage.EXPLORATION__BUDGET, BindingPackage.Literals.EXPLORATION__BUDGET, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setBudget(String newBudget) {
		eDynamicSet(BindingPackage.EXPLORATION__BUDGET, BindingPackage.Literals.EXPLORATION__BUDGET, newBudget);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Embodiment> getProduced() {
		return (EList<Embodiment>)eDynamicGet(BindingPackage.EXPLORATION__PRODUCED, BindingPackage.Literals.EXPLORATION__PRODUCED, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Work> getAllWork() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getAllWork(this);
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
			case BindingPackage.EXPLORATION__WORK:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getWork()).basicAdd(otherEnd, msgs);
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
			case BindingPackage.EXPLORATION__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case BindingPackage.EXPLORATION__REGION:
				return basicSetRegion(null, msgs);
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
			case BindingPackage.EXPLORATION__WORK:
				return getWork();
			case BindingPackage.EXPLORATION__STRATEGY:
				return getStrategy();
			case BindingPackage.EXPLORATION__REGION:
				return getRegion();
			case BindingPackage.EXPLORATION__BUDGET:
				return getBudget();
			case BindingPackage.EXPLORATION__PRODUCED:
				return getProduced();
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
			case BindingPackage.EXPLORATION__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case BindingPackage.EXPLORATION__STRATEGY:
				setStrategy((ExplorationStrategy)newValue);
				return;
			case BindingPackage.EXPLORATION__REGION:
				setRegion((Region)newValue);
				return;
			case BindingPackage.EXPLORATION__BUDGET:
				setBudget((String)newValue);
				return;
			case BindingPackage.EXPLORATION__PRODUCED:
				getProduced().clear();
				getProduced().addAll((Collection<? extends Embodiment>)newValue);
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
			case BindingPackage.EXPLORATION__WORK:
				getWork().clear();
				return;
			case BindingPackage.EXPLORATION__STRATEGY:
				setStrategy(STRATEGY_EDEFAULT);
				return;
			case BindingPackage.EXPLORATION__REGION:
				setRegion((Region)null);
				return;
			case BindingPackage.EXPLORATION__BUDGET:
				setBudget(BUDGET_EDEFAULT);
				return;
			case BindingPackage.EXPLORATION__PRODUCED:
				getProduced().clear();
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
			case BindingPackage.EXPLORATION__WORK:
				return !getWork().isEmpty();
			case BindingPackage.EXPLORATION__STRATEGY:
				return getStrategy() != STRATEGY_EDEFAULT;
			case BindingPackage.EXPLORATION__REGION:
				return getRegion() != null;
			case BindingPackage.EXPLORATION__BUDGET:
				return BUDGET_EDEFAULT == null ? getBudget() != null : !BUDGET_EDEFAULT.equals(getBudget());
			case BindingPackage.EXPLORATION__PRODUCED:
				return !getProduced().isEmpty();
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
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case BindingPackage.EXPLORATION__WORK: return WorkPackage.WORKABLE__WORK;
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
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return BindingPackage.EXPLORATION__WORK;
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
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return BindingPackage.EXPLORATION___GET_ALL_WORK;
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
			case BindingPackage.EXPLORATION___GET_ALL_WORK:
				return getAllWork();
		}
		return super.eInvoke(operationID, arguments);
	}

} //ExplorationImpl
