/**
 */
package org.nasdanika.sdk.runtime.models.core.change.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;
import org.nasdanika.sdk.runtime.models.core.change.DeleteChange;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Delete Change</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class DeleteChangeImpl extends ChangeImpl implements DeleteChange {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DeleteChangeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ChangePackage.Literals.DELETE_CHANGE;
	}

} //DeleteChangeImpl
