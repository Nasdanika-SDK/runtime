/**
 */
package org.nasdanika.sdk.runtime.models.core.change.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;
import org.nasdanika.sdk.runtime.models.core.change.UnsetChange;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Unset Change</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class UnsetChangeImpl extends FeatureChangeImpl implements UnsetChange {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected UnsetChangeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChangePackage.Literals.UNSET_CHANGE;
	}

} //UnsetChangeImpl
