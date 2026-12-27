/**
 */
package org.nasdanika.sdk.runtime.models.core.work.impl;

import java.lang.reflect.InvocationTargetException;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.related.impl.RelationshipImpl;

import org.nasdanika.sdk.runtime.models.core.work.Dependency;
import org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint;
import org.nasdanika.sdk.runtime.models.core.work.Work;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Dependency</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.DependencyImpl#getConstraint <em>Constraint</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.impl.DependencyImpl#getLag <em>Lag</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DependencyImpl extends RelationshipImpl implements Dependency {
	/**
	 * The default value of the '{@link #getConstraint() <em>Constraint</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getConstraint()
	 * @generated
	 * @ordered
	 */
	protected static final TemporalConstraint CONSTRAINT_EDEFAULT = TemporalConstraint.FINISH_TO_START;

	/**
	 * The default value of the '{@link #getLag() <em>Lag</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLag()
	 * @generated
	 * @ordered
	 */
	protected static final String LAG_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DependencyImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return WorkPackage.Literals.DEPENDENCY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TemporalConstraint getConstraint() {
		return (TemporalConstraint)eDynamicGet(WorkPackage.DEPENDENCY__CONSTRAINT, WorkPackage.Literals.DEPENDENCY__CONSTRAINT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setConstraint(TemporalConstraint newConstraint) {
		eDynamicSet(WorkPackage.DEPENDENCY__CONSTRAINT, WorkPackage.Literals.DEPENDENCY__CONSTRAINT, newConstraint);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getLag() {
		return (String)eDynamicGet(WorkPackage.DEPENDENCY__LAG, WorkPackage.Literals.DEPENDENCY__LAG, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setLag(String newLag) {
		eDynamicSet(WorkPackage.DEPENDENCY__LAG, WorkPackage.Literals.DEPENDENCY__LAG, newLag);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Work getPredecessor() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getPredecessor(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean isSatisfied() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.isSatisfied(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case WorkPackage.DEPENDENCY__CONSTRAINT:
				return getConstraint();
			case WorkPackage.DEPENDENCY__LAG:
				return getLag();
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
			case WorkPackage.DEPENDENCY__CONSTRAINT:
				setConstraint((TemporalConstraint)newValue);
				return;
			case WorkPackage.DEPENDENCY__LAG:
				setLag((String)newValue);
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
			case WorkPackage.DEPENDENCY__CONSTRAINT:
				setConstraint(CONSTRAINT_EDEFAULT);
				return;
			case WorkPackage.DEPENDENCY__LAG:
				setLag(LAG_EDEFAULT);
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
			case WorkPackage.DEPENDENCY__CONSTRAINT:
				return getConstraint() != CONSTRAINT_EDEFAULT;
			case WorkPackage.DEPENDENCY__LAG:
				return LAG_EDEFAULT == null ? getLag() != null : !LAG_EDEFAULT.equals(getLag());
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case WorkPackage.DEPENDENCY___GET_PREDECESSOR:
				return getPredecessor();
			case WorkPackage.DEPENDENCY___IS_SATISFIED:
				return isSatisfied();
		}
		return super.eInvoke(operationID, arguments);
	}

} //DependencyImpl
