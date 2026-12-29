/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.related.impl.RelationshipImpl;

import org.nasdanika.sdk.runtime.models.core.requirement.Derivation;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Derivation</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class DerivationImpl extends RelationshipImpl implements Derivation {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DerivationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RequirementPackage.Literals.DERIVATION;
	}

} //DerivationImpl
