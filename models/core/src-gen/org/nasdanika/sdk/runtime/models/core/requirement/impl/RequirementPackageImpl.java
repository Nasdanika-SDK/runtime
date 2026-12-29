/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;

import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

import org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement;
import org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod;
import org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion;
import org.nasdanika.sdk.runtime.models.core.requirement.Derivation;
import org.nasdanika.sdk.runtime.models.core.requirement.Requirement;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementFactory;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementReference;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;
import org.nasdanika.sdk.runtime.models.core.requirement.Verifiable;
import org.nasdanika.sdk.runtime.models.core.requirement.Verification;
import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethod;
import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog;
import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodReference;

import org.nasdanika.sdk.runtime.models.core.role.RolePackage;

import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class RequirementPackageImpl extends EPackageImpl implements RequirementPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass satisfierEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractRequirementEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass requirementEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass requirementCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass requirementReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass acceptanceCriterionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass derivationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass satisfactionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass verifiableEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass verificationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractVerificationMethodEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass verificationMethodEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass verificationMethodCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass verificationMethodReferenceEClass = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private RequirementPackageImpl() {
		super(eNS_URI, RequirementFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link RequirementPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static RequirementPackage init() {
		if (isInited) return (RequirementPackage)EPackage.Registry.INSTANCE.getEPackage(RequirementPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredRequirementPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		RequirementPackageImpl theRequirementPackage = registeredRequirementPackage instanceof RequirementPackageImpl ? (RequirementPackageImpl)registeredRequirementPackage : new RequirementPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		BasePackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();
		KindPackage.eINSTANCE.eClass();
		LifecyclePackage.eINSTANCE.eClass();
		OccupancyPackage.eINSTANCE.eClass();
		RolePackage.eINSTANCE.eClass();
		IamPackage.eINSTANCE.eClass();
		SealPackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		ChangePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theRequirementPackage.createPackageContents();

		// Initialize created meta-data
		theRequirementPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theRequirementPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(RequirementPackage.eNS_URI, theRequirementPackage);
		return theRequirementPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSatisfier() {
		return satisfierEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getSatisfier_Requirements() {
		return (EReference)satisfierEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getSatisfier__GetSatisfactions() {
		return satisfierEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getSatisfier__GetAllRequirements() {
		return satisfierEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractRequirement() {
		return abstractRequirementEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractRequirement_Subject() {
		return (EReference)abstractRequirementEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractRequirement_Catalog() {
		return (EReference)abstractRequirementEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getRequirement() {
		return requirementEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getRequirement_Statement() {
		return (EAttribute)requirementEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getRequirement_Rationale() {
		return (EAttribute)requirementEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getRequirement_Priority() {
		return (EAttribute)requirementEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getRequirement_AcceptanceCriteria() {
		return (EReference)requirementEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getRequirement__GetDerivations() {
		return requirementEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getRequirementCatalog() {
		return requirementCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getRequirementCatalog_Requirements() {
		return (EReference)requirementCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getRequirementReference() {
		return requirementReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getRequirementReference_Target() {
		return (EReference)requirementReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAcceptanceCriterion() {
		return acceptanceCriterionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAcceptanceCriterion_Statement() {
		return (EAttribute)acceptanceCriterionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAcceptanceCriterion_Method() {
		return (EReference)acceptanceCriterionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDerivation() {
		return derivationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSatisfaction() {
		return satisfactionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSatisfaction_Partial() {
		return (EAttribute)satisfactionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getVerifiable() {
		return verifiableEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVerifiable_Verifications() {
		return (EReference)verifiableEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getVerifiable__GetVerdict() {
		return verifiableEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getVerification() {
		return verificationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVerification_Method() {
		return (EReference)verificationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVerification_Criteria() {
		return (EReference)verificationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getVerification_Date() {
		return (EAttribute)verificationEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVerification_By() {
		return (EReference)verificationEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getVerification_Passed() {
		return (EAttribute)verificationEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVerification_Evidence() {
		return (EReference)verificationEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractVerificationMethod() {
		return abstractVerificationMethodEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractVerificationMethod_Catalog() {
		return (EReference)abstractVerificationMethodEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getVerificationMethod() {
		return verificationMethodEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getVerificationMethodCatalog() {
		return verificationMethodCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVerificationMethodCatalog_Methods() {
		return (EReference)verificationMethodCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getVerificationMethodReference() {
		return verificationMethodReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVerificationMethodReference_Target() {
		return (EReference)verificationMethodReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequirementFactory getRequirementFactory() {
		return (RequirementFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		satisfierEClass = createEClass(SATISFIER);
		createEReference(satisfierEClass, SATISFIER__REQUIREMENTS);
		createEOperation(satisfierEClass, SATISFIER___GET_SATISFACTIONS);
		createEOperation(satisfierEClass, SATISFIER___GET_ALL_REQUIREMENTS);

		abstractRequirementEClass = createEClass(ABSTRACT_REQUIREMENT);
		createEReference(abstractRequirementEClass, ABSTRACT_REQUIREMENT__SUBJECT);
		createEReference(abstractRequirementEClass, ABSTRACT_REQUIREMENT__CATALOG);

		requirementEClass = createEClass(REQUIREMENT);
		createEAttribute(requirementEClass, REQUIREMENT__STATEMENT);
		createEAttribute(requirementEClass, REQUIREMENT__RATIONALE);
		createEAttribute(requirementEClass, REQUIREMENT__PRIORITY);
		createEReference(requirementEClass, REQUIREMENT__ACCEPTANCE_CRITERIA);
		createEOperation(requirementEClass, REQUIREMENT___GET_DERIVATIONS);

		requirementCatalogEClass = createEClass(REQUIREMENT_CATALOG);
		createEReference(requirementCatalogEClass, REQUIREMENT_CATALOG__REQUIREMENTS);

		requirementReferenceEClass = createEClass(REQUIREMENT_REFERENCE);
		createEReference(requirementReferenceEClass, REQUIREMENT_REFERENCE__TARGET);

		acceptanceCriterionEClass = createEClass(ACCEPTANCE_CRITERION);
		createEAttribute(acceptanceCriterionEClass, ACCEPTANCE_CRITERION__STATEMENT);
		createEReference(acceptanceCriterionEClass, ACCEPTANCE_CRITERION__METHOD);

		derivationEClass = createEClass(DERIVATION);

		satisfactionEClass = createEClass(SATISFACTION);
		createEAttribute(satisfactionEClass, SATISFACTION__PARTIAL);

		verifiableEClass = createEClass(VERIFIABLE);
		createEReference(verifiableEClass, VERIFIABLE__VERIFICATIONS);
		createEOperation(verifiableEClass, VERIFIABLE___GET_VERDICT);

		verificationEClass = createEClass(VERIFICATION);
		createEReference(verificationEClass, VERIFICATION__METHOD);
		createEReference(verificationEClass, VERIFICATION__CRITERIA);
		createEAttribute(verificationEClass, VERIFICATION__DATE);
		createEReference(verificationEClass, VERIFICATION__BY);
		createEAttribute(verificationEClass, VERIFICATION__PASSED);
		createEReference(verificationEClass, VERIFICATION__EVIDENCE);

		abstractVerificationMethodEClass = createEClass(ABSTRACT_VERIFICATION_METHOD);
		createEReference(abstractVerificationMethodEClass, ABSTRACT_VERIFICATION_METHOD__CATALOG);

		verificationMethodEClass = createEClass(VERIFICATION_METHOD);

		verificationMethodCatalogEClass = createEClass(VERIFICATION_METHOD_CATALOG);
		createEReference(verificationMethodCatalogEClass, VERIFICATION_METHOD_CATALOG__METHODS);

		verificationMethodReferenceEClass = createEClass(VERIFICATION_METHOD_REFERENCE);
		createEReference(verificationMethodReferenceEClass, VERIFICATION_METHOD_REFERENCE__TARGET);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		BasePackage theBasePackage = (BasePackage)EPackage.Registry.INSTANCE.getEPackage(BasePackage.eNS_URI);
		RelatedPackage theRelatedPackage = (RelatedPackage)EPackage.Registry.INSTANCE.getEPackage(RelatedPackage.eNS_URI);
		KindPackage theKindPackage = (KindPackage)EPackage.Registry.INSTANCE.getEPackage(KindPackage.eNS_URI);
		LifecyclePackage theLifecyclePackage = (LifecyclePackage)EPackage.Registry.INSTANCE.getEPackage(LifecyclePackage.eNS_URI);
		OccupancyPackage theOccupancyPackage = (OccupancyPackage)EPackage.Registry.INSTANCE.getEPackage(OccupancyPackage.eNS_URI);
		RolePackage theRolePackage = (RolePackage)EPackage.Registry.INSTANCE.getEPackage(RolePackage.eNS_URI);
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);
		SealPackage theSealPackage = (SealPackage)EPackage.Registry.INSTANCE.getEPackage(SealPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		satisfierEClass.getESuperTypes().add(theBasePackage.getStringIdentity());
		satisfierEClass.getESuperTypes().add(theRelatedPackage.getRelated());
		abstractRequirementEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		abstractRequirementEClass.getESuperTypes().add(this.getVerifiable());
		requirementEClass.getESuperTypes().add(this.getAbstractRequirement());
		requirementEClass.getESuperTypes().add(this.getSatisfier());
		requirementEClass.getESuperTypes().add(theKindPackage.getKinded());
		requirementEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		requirementEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		requirementEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		requirementCatalogEClass.getESuperTypes().add(this.getAbstractRequirement());
		requirementReferenceEClass.getESuperTypes().add(this.getAbstractRequirement());
		acceptanceCriterionEClass.getESuperTypes().add(theBasePackage.getModelElement());
		derivationEClass.getESuperTypes().add(theRelatedPackage.getRelationship());
		satisfactionEClass.getESuperTypes().add(theRelatedPackage.getRelationship());
		satisfactionEClass.getESuperTypes().add(this.getVerifiable());
		verificationEClass.getESuperTypes().add(theBasePackage.getModelElement());
		verificationEClass.getESuperTypes().add(theSealPackage.getSealedElement());
		abstractVerificationMethodEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		verificationMethodEClass.getESuperTypes().add(this.getAbstractVerificationMethod());
		verificationMethodEClass.getESuperTypes().add(theKindPackage.getKinded());
		verificationMethodCatalogEClass.getESuperTypes().add(this.getAbstractVerificationMethod());
		verificationMethodReferenceEClass.getESuperTypes().add(this.getAbstractVerificationMethod());

		// Initialize classes, features, and operations; add parameters
		initEClass(satisfierEClass, Satisfier.class, "Satisfier", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getSatisfier_Requirements(), this.getAbstractRequirement(), this.getAbstractRequirement_Subject(), "requirements", null, 0, -1, Satisfier.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getSatisfier__GetSatisfactions(), this.getSatisfaction(), "getSatisfactions", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getSatisfier__GetAllRequirements(), this.getRequirement(), "getAllRequirements", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEClass(abstractRequirementEClass, AbstractRequirement.class, "AbstractRequirement", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAbstractRequirement_Subject(), this.getSatisfier(), this.getSatisfier_Requirements(), "subject", null, 0, 1, AbstractRequirement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAbstractRequirement_Catalog(), this.getRequirementCatalog(), this.getRequirementCatalog_Requirements(), "catalog", null, 0, 1, AbstractRequirement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(requirementEClass, Requirement.class, "Requirement", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRequirement_Statement(), theEcorePackage.getEString(), "statement", null, 0, 1, Requirement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRequirement_Rationale(), theEcorePackage.getEString(), "rationale", null, 0, 1, Requirement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRequirement_Priority(), theEcorePackage.getEIntegerObject(), "priority", null, 0, 1, Requirement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getRequirement_AcceptanceCriteria(), this.getAcceptanceCriterion(), null, "acceptanceCriteria", null, 0, -1, Requirement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getRequirement__GetDerivations(), this.getDerivation(), "getDerivations", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEClass(requirementCatalogEClass, RequirementCatalog.class, "RequirementCatalog", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRequirementCatalog_Requirements(), this.getAbstractRequirement(), this.getAbstractRequirement_Catalog(), "requirements", null, 0, -1, RequirementCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(requirementReferenceEClass, RequirementReference.class, "RequirementReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRequirementReference_Target(), this.getAbstractRequirement(), null, "target", null, 0, 1, RequirementReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(acceptanceCriterionEClass, AcceptanceCriterion.class, "AcceptanceCriterion", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAcceptanceCriterion_Statement(), theEcorePackage.getEString(), "statement", null, 0, 1, AcceptanceCriterion.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAcceptanceCriterion_Method(), this.getVerificationMethod(), null, "method", null, 0, 1, AcceptanceCriterion.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(derivationEClass, Derivation.class, "Derivation", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(satisfactionEClass, Satisfaction.class, "Satisfaction", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSatisfaction_Partial(), theEcorePackage.getEBoolean(), "partial", null, 0, 1, Satisfaction.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(verifiableEClass, Verifiable.class, "Verifiable", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getVerifiable_Verifications(), this.getVerification(), null, "verifications", null, 0, -1, Verifiable.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getVerifiable__GetVerdict(), theEcorePackage.getEBooleanObject(), "getVerdict", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(verificationEClass, Verification.class, "Verification", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getVerification_Method(), this.getVerificationMethod(), null, "method", null, 0, 1, Verification.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getVerification_Criteria(), this.getAcceptanceCriterion(), null, "criteria", null, 0, -1, Verification.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getVerification_Date(), theOccupancyPackage.getLocalDate(), "date", null, 0, 1, Verification.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getVerification_By(), theRolePackage.getAbstractActor(), null, "by", null, 0, 1, Verification.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getVerification_Passed(), theEcorePackage.getEBooleanObject(), "passed", null, 0, 1, Verification.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getVerification_Evidence(), theEcorePackage.getEObject(), null, "evidence", null, 0, -1, Verification.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractVerificationMethodEClass, AbstractVerificationMethod.class, "AbstractVerificationMethod", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAbstractVerificationMethod_Catalog(), this.getVerificationMethodCatalog(), this.getVerificationMethodCatalog_Methods(), "catalog", null, 0, 1, AbstractVerificationMethod.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(verificationMethodEClass, VerificationMethod.class, "VerificationMethod", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(verificationMethodCatalogEClass, VerificationMethodCatalog.class, "VerificationMethodCatalog", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getVerificationMethodCatalog_Methods(), this.getAbstractVerificationMethod(), this.getAbstractVerificationMethod_Catalog(), "methods", null, 0, -1, VerificationMethodCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(verificationMethodReferenceEClass, VerificationMethodReference.class, "VerificationMethodReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getVerificationMethodReference_Target(), this.getAbstractVerificationMethod(), null, "target", null, 0, 1, VerificationMethodReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/GenModel
		createGenModelAnnotations();
		// http://www.eclipse.org/emf/2011/Xcore
		createXcoreAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/GenModel</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createGenModelAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/GenModel";
		addAnnotation
		  (this,
		   source,
		   new String[] {
			   "documentation", "Requirements: what has to be true of something, what makes it true, and how anybody knows.\n\nA requirement is on something: a system, a step of a process, a class of a vocabulary, a work\npackage. So requirements are contained in what they are on, which is a satisfier, as work is\ncontained in what it is on. Requirements that many elements share, such as those of a regulation,\nare in catalogs, and an element takes them on with a reference.\n\nFour questions, which a list of requirements in a document cannot answer:\n  - Where does it come from? A derivation leads to the concern of a stakeholder, a clause, a\n    decision, or another requirement.\n  - What makes it true? A satisfaction leads from an element to a requirement. It is a claim.\n  - Is it true? A verification is a record of somebody having checked, by a method, on a day. It\n    is a proof, or the opposite of one, and there can be a claim without any.\n  - What breaks if it changes? The same relationships, read the other way. The class\n    Traceability of the util package does that.\n\nClaims are made where the element is, and never where the requirement is: a catalog that others\npublish does not change when somebody satisfies what is in it.\n\nThe model is small, because the other nano-models do most of what a requirements tool does:\n  - Kind: functional, performance, a constraint, a user story. Kinds are data and specialize each\n    other, so a taxonomy of quality attributes is a catalog of kinds.\n  - Lifecycle: proposed, agreed, dropped, with signatures of those who agreed.\n  - Occupancy: where and when it holds, such as in one country and from July.\n  - Role: who owns it and who has to be asked.\n  - Related: derivations and satisfactions are relationships.\n\nIt is below flow and work, so that activities and work have requirements too. A requirement is\nabstract here. The one to create is in the core model, and there can be work on it.",
			   "modelDirectory", "/org.nasdanika.sdk.runtime.models.core/src-gen",
			   "featureDelegation", "Dynamic",
			   "rootExtendsClass", "org.eclipse.emf.internal.cdo.CDOObjectImpl",
			   "complianceLevel", "25",
			   "suppressGenModelAnnotations", "false",
			   "copyrightFields", "false",
			   "operationReflection", "true",
			   "importOrganizing", "true",
			   "basePackage", "org.nasdanika.sdk.runtime.models.core"
		   });
		addAnnotation
		  (satisfierEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething with requirements on it, and something that can satisfy requirements: a system, an\nactivity, work, an element of a diagram, a capability. The two are different. A portal has a\nrequirement to be available, and it is the cluster it runs on that satisfies it."
		   });
		addAnnotation
		  (getSatisfier__GetSatisfactions(),
		   source,
		   new String[] {
			   "documentation", "* The relationships of this element that are satisfactions: what it claims to satisfy.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getSatisfactions(this);"
		   });
		addAnnotation
		  (getSatisfier__GetAllRequirements(),
		   source,
		   new String[] {
			   "documentation", "*\nThe requirements on this element at any depth, each once and before its parts: with those in\nthe catalogs it has, and with those that its references lead to.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getAllRequirements(this);"
		   });
		addAnnotation
		  (getSatisfier_Requirements(),
		   source,
		   new String[] {
			   "documentation", "* What has to be true of this element."
		   });
		addAnnotation
		  (abstractRequirementEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a list of requirements holds: a requirement, a catalog of them, or a reference to either.\n\nAll three can be verified. The verifications of a reference are about the element that has the\nreference, and not about the others that take on the same requirement."
		   });
		addAnnotation
		  (getAbstractRequirement_Subject(),
		   source,
		   new String[] {
			   "documentation", "* What the requirement is on. Null for one in a catalog. A requirement in a file of its own names it there."
		   });
		addAnnotation
		  (getAbstractRequirement_Catalog(),
		   source,
		   new String[] {
			   "documentation", "* The catalog that holds this. A requirement in a file of its own names it there."
		   });
		addAnnotation
		  (requirementEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething that has to be true. Its name is a title, its statement says it in a sentence that can\nbe tested, and its documentation is the discussion.\n\nA requirement is a satisfier too, in two ways. Those it contains refine it: it holds if all of\nthem do. And one that was derived from another can claim to satisfy it."
		   });
		addAnnotation
		  (getRequirement__GetDerivations(),
		   source,
		   new String[] {
			   "documentation", "* The relationships of this requirement that are derivations: what it comes from.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getDerivations(this);"
		   });
		addAnnotation
		  (getRequirement_Statement(),
		   source,
		   new String[] {
			   "documentation", "*\nThe requirement itself, in one sentence, such as \"When a customer opens a claim, the portal\nshall show its status within two seconds\"."
		   });
		addAnnotation
		  (getRequirement_Rationale(),
		   source,
		   new String[] {
			   "documentation", "* Why there is this requirement. Where it comes from is said by its derivations."
		   });
		addAnnotation
		  (getRequirement_Priority(),
		   source,
		   new String[] {
			   "documentation", "* What matters most: smaller is more important. Unset means that nobody has said."
		   });
		addAnnotation
		  (getRequirement_AcceptanceCriteria(),
		   source,
		   new String[] {
			   "documentation", "* How to tell that it is satisfied: conditions that can be tested one by one."
		   });
		addAnnotation
		  (requirementCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "*\nRequirements kept together: those of a regulation, of a program, or a chapter of either. Catalogs\nnest. An element that has a reference to a catalog takes on everything in it."
		   });
		addAnnotation
		  (requirementReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA requirement or a catalog that is defined somewhere else, taken on here: a clause of a\nregulation on a system, or the requirement of a customer in the model of a supplier."
		   });
		addAnnotation
		  (acceptanceCriterionEClass,
		   source,
		   new String[] {
			   "documentation", "* A condition that can be tested, on its own and by itself."
		   });
		addAnnotation
		  (getAcceptanceCriterion_Statement(),
		   source,
		   new String[] {
			   "documentation", "* What to see if it is met, such as \"A claim of today is on the page\"."
		   });
		addAnnotation
		  (getAcceptanceCriterion_Method(),
		   source,
		   new String[] {
			   "documentation", "* How to test it."
		   });
		addAnnotation
		  (derivationEClass,
		   source,
		   new String[] {
			   "documentation", "*\nIts source comes from its target: a requirement from the concern of a stakeholder, a clause, a\ndecision or a requirement one level up. A criterion of a decision can come from a concern too.\nThe documentation of a derivation says how the one follows from the other."
		   });
		addAnnotation
		  (satisfactionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nIts source claims to satisfy its target, which is a requirement, a catalog of them, or a concern\nthat nobody has written requirements for yet. Its documentation says how. It can be verified by\nitself, which is of use where many elements satisfy one requirement, and one has been tested."
		   });
		addAnnotation
		  (getSatisfaction_Partial(),
		   source,
		   new String[] {
			   "documentation", "* Whether something else is needed too. If not, this is enough."
		   });
		addAnnotation
		  (verifiableEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething that somebody can check: a requirement, a claim to satisfy one, a concern of a\nstakeholder that has been assumed so far."
		   });
		addAnnotation
		  (getVerifiable__GetVerdict(),
		   source,
		   new String[] {
			   "documentation", "*\nWhat the verifications say together, the last one on each thing: true if it holds as a whole,\nor by each of its criteria, false if any of these has failed, and null if that is not known.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getVerdict(this);"
		   });
		addAnnotation
		  (getVerifiable_Verifications(),
		   source,
		   new String[] {
			   "documentation", "* Every time it was checked. A new check is a new verification, and the old ones stay."
		   });
		addAnnotation
		  (verificationEClass,
		   source,
		   new String[] {
			   "documentation", "*\nThe record of a check: by which method, when, by whom, and what came out. It can be signed, as an\napproval can. Reports and recordings are among its documents, wherever they are kept."
		   });
		addAnnotation
		  (getVerification_Criteria(),
		   source,
		   new String[] {
			   "documentation", "* What was checked, of the criteria of the requirement. Empty is the whole of it."
		   });
		addAnnotation
		  (getVerification_By(),
		   source,
		   new String[] {
			   "documentation", "* Who checked: a person, a team, an agent, an authority that certifies."
		   });
		addAnnotation
		  (getVerification_Passed(),
		   source,
		   new String[] {
			   "documentation", "* Whether it holds. Unset means that the check did not tell."
		   });
		addAnnotation
		  (getVerification_Evidence(),
		   source,
		   new String[] {
			   "documentation", "* What the verdict is based on, where that is in a model: a run of tests, an entry of a ledger, an analysis."
		   });
		addAnnotation
		  (abstractVerificationMethodEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a catalog of verification methods holds: a method, a catalog, or a reference to either."
		   });
		addAnnotation
		  (getAbstractVerificationMethod_Catalog(),
		   source,
		   new String[] {
			   "documentation", "* The catalog that holds this. A method in a file of its own names it there."
		   });
		addAnnotation
		  (verificationMethodEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA way to check: a test, an inspection, an analysis or a demonstration, which are the usual four,\nand an interview, a certification or an evaluation of a language model. Its documentation says how\nit is done here."
		   });
		addAnnotation
		  (verificationMethodCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "* Methods published together. Catalogs nest."
		   });
		addAnnotation
		  (verificationMethodReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "* A method or a catalog that is defined somewhere else, listed in this catalog too."
		   });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2011/Xcore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createXcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2011/Xcore";
		addAnnotation
		  (this,
		   source,
		   new String[] {
			   "Ecore", "http://www.eclipse.org/emf/2002/Ecore",
			   "GenModel", "http://www.eclipse.org/emf/2002/GenModel",
			   "Nasdanika", "urn:org.nasdanika"
		   });
	}

} //RequirementPackageImpl
