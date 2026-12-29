/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

import org.nasdanika.sdk.runtime.models.core.requirement.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class RequirementFactoryImpl extends EFactoryImpl implements RequirementFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static RequirementFactory init() {
		try {
			RequirementFactory theRequirementFactory = (RequirementFactory)EPackage.Registry.INSTANCE.getEFactory(RequirementPackage.eNS_URI);
			if (theRequirementFactory != null) {
				return theRequirementFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new RequirementFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequirementFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case RequirementPackage.REQUIREMENT_CATALOG: return createRequirementCatalog();
			case RequirementPackage.REQUIREMENT_REFERENCE: return createRequirementReference();
			case RequirementPackage.ACCEPTANCE_CRITERION: return createAcceptanceCriterion();
			case RequirementPackage.DERIVATION: return createDerivation();
			case RequirementPackage.SATISFACTION: return createSatisfaction();
			case RequirementPackage.VERIFICATION: return createVerification();
			case RequirementPackage.VERIFICATION_METHOD: return createVerificationMethod();
			case RequirementPackage.VERIFICATION_METHOD_CATALOG: return createVerificationMethodCatalog();
			case RequirementPackage.VERIFICATION_METHOD_REFERENCE: return createVerificationMethodReference();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequirementCatalog createRequirementCatalog() {
		RequirementCatalogImpl requirementCatalog = new RequirementCatalogImpl();
		return requirementCatalog;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequirementReference createRequirementReference() {
		RequirementReferenceImpl requirementReference = new RequirementReferenceImpl();
		return requirementReference;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AcceptanceCriterion createAcceptanceCriterion() {
		AcceptanceCriterionImpl acceptanceCriterion = new AcceptanceCriterionImpl();
		return acceptanceCriterion;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Derivation createDerivation() {
		DerivationImpl derivation = new DerivationImpl();
		return derivation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Satisfaction createSatisfaction() {
		SatisfactionImpl satisfaction = new SatisfactionImpl();
		return satisfaction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Verification createVerification() {
		VerificationImpl verification = new VerificationImpl();
		return verification;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VerificationMethod createVerificationMethod() {
		VerificationMethodImpl verificationMethod = new VerificationMethodImpl();
		return verificationMethod;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VerificationMethodCatalog createVerificationMethodCatalog() {
		VerificationMethodCatalogImpl verificationMethodCatalog = new VerificationMethodCatalogImpl();
		return verificationMethodCatalog;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VerificationMethodReference createVerificationMethodReference() {
		VerificationMethodReferenceImpl verificationMethodReference = new VerificationMethodReferenceImpl();
		return verificationMethodReference;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequirementPackage getRequirementPackage() {
		return (RequirementPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static RequirementPackage getPackage() {
		return RequirementPackage.eINSTANCE;
	}

} //RequirementFactoryImpl
