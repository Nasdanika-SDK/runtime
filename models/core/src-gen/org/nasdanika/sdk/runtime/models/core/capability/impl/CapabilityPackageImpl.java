/**
 */
package org.nasdanika.sdk.runtime.models.core.capability.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.capability.AbstractCapability;
import org.nasdanika.sdk.runtime.models.core.capability.AbstractCapabilityProvider;
import org.nasdanika.sdk.runtime.models.core.capability.Capability;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityCatalog;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityDependency;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityFactory;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityGroup;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProvider;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderCatalog;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderGroup;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderReference;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityReference;
import org.nasdanika.sdk.runtime.models.core.capability.DependencyKind;
import org.nasdanika.sdk.runtime.models.core.capability.Provision;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;

import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage;

import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;

import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;

import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;

import org.nasdanika.sdk.runtime.models.core.role.RolePackage;

import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;

import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class CapabilityPackageImpl extends EPackageImpl implements CapabilityPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass capabilityCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractCapabilityEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass capabilityEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass capabilityGroupEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass capabilityReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass capabilityDependencyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass capabilityProviderCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractCapabilityProviderEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass capabilityProviderEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass capabilityProviderGroupEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass capabilityProviderReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass provisionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum dependencyKindEEnum = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private CapabilityPackageImpl() {
		super(eNS_URI, CapabilityFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link CapabilityPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static CapabilityPackage init() {
		if (isInited) return (CapabilityPackage)EPackage.Registry.INSTANCE.getEPackage(CapabilityPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredCapabilityPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		CapabilityPackageImpl theCapabilityPackage = registeredCapabilityPackage instanceof CapabilityPackageImpl ? (CapabilityPackageImpl)registeredCapabilityPackage : new CapabilityPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		BasePackage.eINSTANCE.eClass();
		RequirementPackage.eINSTANCE.eClass();
		BindingPackage.eINSTANCE.eClass();
		KindPackage.eINSTANCE.eClass();
		OccupancyPackage.eINSTANCE.eClass();
		LifecyclePackage.eINSTANCE.eClass();
		AccountingPackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();
		IamPackage.eINSTANCE.eClass();
		SealPackage.eINSTANCE.eClass();
		RolePackage.eINSTANCE.eClass();
		WorkPackage.eINSTANCE.eClass();
		AnalysisPackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		ChangePackage.eINSTANCE.eClass();
		FlowPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theCapabilityPackage.createPackageContents();

		// Initialize created meta-data
		theCapabilityPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theCapabilityPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(CapabilityPackage.eNS_URI, theCapabilityPackage);
		return theCapabilityPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCapabilityCatalog() {
		return capabilityCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCapabilityCatalog_Capabilities() {
		return (EReference)capabilityCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractCapability() {
		return abstractCapabilityEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractCapability_Catalog() {
		return (EReference)abstractCapabilityEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCapability() {
		return capabilityEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getCapability__GetDependencies() {
		return capabilityEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCapabilityGroup() {
		return capabilityGroupEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCapabilityReference() {
		return capabilityReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCapabilityReference_Target() {
		return (EReference)capabilityReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCapabilityDependency() {
		return capabilityDependencyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCapabilityDependency_Kind() {
		return (EAttribute)capabilityDependencyEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCapabilityProviderCatalog() {
		return capabilityProviderCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCapabilityProviderCatalog_Providers() {
		return (EReference)capabilityProviderCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractCapabilityProvider() {
		return abstractCapabilityProviderEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractCapabilityProvider_Catalog() {
		return (EReference)abstractCapabilityProviderEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCapabilityProvider() {
		return capabilityProviderEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCapabilityProviderGroup() {
		return capabilityProviderGroupEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCapabilityProviderReference() {
		return capabilityProviderReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCapabilityProviderReference_Target() {
		return (EReference)capabilityProviderReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getProvision() {
		return provisionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getDependencyKind() {
		return dependencyKindEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CapabilityFactory getCapabilityFactory() {
		return (CapabilityFactory)getEFactoryInstance();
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
		capabilityCatalogEClass = createEClass(CAPABILITY_CATALOG);
		createEReference(capabilityCatalogEClass, CAPABILITY_CATALOG__CAPABILITIES);

		abstractCapabilityEClass = createEClass(ABSTRACT_CAPABILITY);
		createEReference(abstractCapabilityEClass, ABSTRACT_CAPABILITY__CATALOG);

		capabilityEClass = createEClass(CAPABILITY);
		createEOperation(capabilityEClass, CAPABILITY___GET_DEPENDENCIES);

		capabilityGroupEClass = createEClass(CAPABILITY_GROUP);

		capabilityReferenceEClass = createEClass(CAPABILITY_REFERENCE);
		createEReference(capabilityReferenceEClass, CAPABILITY_REFERENCE__TARGET);

		capabilityDependencyEClass = createEClass(CAPABILITY_DEPENDENCY);
		createEAttribute(capabilityDependencyEClass, CAPABILITY_DEPENDENCY__KIND);

		capabilityProviderCatalogEClass = createEClass(CAPABILITY_PROVIDER_CATALOG);
		createEReference(capabilityProviderCatalogEClass, CAPABILITY_PROVIDER_CATALOG__PROVIDERS);

		abstractCapabilityProviderEClass = createEClass(ABSTRACT_CAPABILITY_PROVIDER);
		createEReference(abstractCapabilityProviderEClass, ABSTRACT_CAPABILITY_PROVIDER__CATALOG);

		capabilityProviderEClass = createEClass(CAPABILITY_PROVIDER);

		capabilityProviderGroupEClass = createEClass(CAPABILITY_PROVIDER_GROUP);

		capabilityProviderReferenceEClass = createEClass(CAPABILITY_PROVIDER_REFERENCE);
		createEReference(capabilityProviderReferenceEClass, CAPABILITY_PROVIDER_REFERENCE__TARGET);

		provisionEClass = createEClass(PROVISION);

		// Create enums
		dependencyKindEEnum = createEEnum(DEPENDENCY_KIND);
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
		RequirementPackage theRequirementPackage = (RequirementPackage)EPackage.Registry.INSTANCE.getEPackage(RequirementPackage.eNS_URI);
		BindingPackage theBindingPackage = (BindingPackage)EPackage.Registry.INSTANCE.getEPackage(BindingPackage.eNS_URI);
		KindPackage theKindPackage = (KindPackage)EPackage.Registry.INSTANCE.getEPackage(KindPackage.eNS_URI);
		OccupancyPackage theOccupancyPackage = (OccupancyPackage)EPackage.Registry.INSTANCE.getEPackage(OccupancyPackage.eNS_URI);
		LifecyclePackage theLifecyclePackage = (LifecyclePackage)EPackage.Registry.INSTANCE.getEPackage(LifecyclePackage.eNS_URI);
		AccountingPackage theAccountingPackage = (AccountingPackage)EPackage.Registry.INSTANCE.getEPackage(AccountingPackage.eNS_URI);
		RelatedPackage theRelatedPackage = (RelatedPackage)EPackage.Registry.INSTANCE.getEPackage(RelatedPackage.eNS_URI);
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		capabilityCatalogEClass.getESuperTypes().add(theBasePackage.getStringIdentity());
		abstractCapabilityEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		capabilityEClass.getESuperTypes().add(this.getAbstractCapability());
		capabilityEClass.getESuperTypes().add(this.getCapabilityCatalog());
		capabilityEClass.getESuperTypes().add(this.getCapabilityProviderCatalog());
		capabilityEClass.getESuperTypes().add(theRequirementPackage.getSatisfier());
		capabilityEClass.getESuperTypes().add(theBindingPackage.getVariableElement());
		capabilityEClass.getESuperTypes().add(theKindPackage.getKinded());
		capabilityEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		capabilityEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		capabilityEClass.getESuperTypes().add(theAccountingPackage.getLedger());
		capabilityGroupEClass.getESuperTypes().add(this.getAbstractCapability());
		capabilityGroupEClass.getESuperTypes().add(this.getCapabilityCatalog());
		capabilityReferenceEClass.getESuperTypes().add(this.getAbstractCapability());
		capabilityDependencyEClass.getESuperTypes().add(theRelatedPackage.getRelationship());
		capabilityProviderCatalogEClass.getESuperTypes().add(theBasePackage.getStringIdentity());
		abstractCapabilityProviderEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		capabilityProviderEClass.getESuperTypes().add(this.getAbstractCapabilityProvider());
		capabilityProviderEClass.getESuperTypes().add(theRequirementPackage.getSatisfier());
		capabilityProviderEClass.getESuperTypes().add(theBindingPackage.getVariableElement());
		capabilityProviderEClass.getESuperTypes().add(theKindPackage.getKinded());
		capabilityProviderEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		capabilityProviderEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		capabilityProviderEClass.getESuperTypes().add(theAccountingPackage.getLedger());
		capabilityProviderGroupEClass.getESuperTypes().add(this.getAbstractCapabilityProvider());
		capabilityProviderGroupEClass.getESuperTypes().add(this.getCapabilityProviderCatalog());
		capabilityProviderReferenceEClass.getESuperTypes().add(this.getAbstractCapabilityProvider());
		provisionEClass.getESuperTypes().add(theRequirementPackage.getSatisfaction());
		provisionEClass.getESuperTypes().add(theOccupancyPackage.getSituated());

		// Initialize classes, features, and operations; add parameters
		initEClass(capabilityCatalogEClass, CapabilityCatalog.class, "CapabilityCatalog", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCapabilityCatalog_Capabilities(), this.getAbstractCapability(), this.getAbstractCapability_Catalog(), "capabilities", null, 0, -1, CapabilityCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractCapabilityEClass, AbstractCapability.class, "AbstractCapability", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAbstractCapability_Catalog(), this.getCapabilityCatalog(), this.getCapabilityCatalog_Capabilities(), "catalog", null, 0, 1, AbstractCapability.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(capabilityEClass, Capability.class, "Capability", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEOperation(getCapability__GetDependencies(), this.getCapabilityDependency(), "getDependencies", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEClass(capabilityGroupEClass, CapabilityGroup.class, "CapabilityGroup", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(capabilityReferenceEClass, CapabilityReference.class, "CapabilityReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCapabilityReference_Target(), this.getAbstractCapability(), null, "target", null, 0, 1, CapabilityReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(capabilityDependencyEClass, CapabilityDependency.class, "CapabilityDependency", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getCapabilityDependency_Kind(), this.getDependencyKind(), "kind", null, 0, 1, CapabilityDependency.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(capabilityProviderCatalogEClass, CapabilityProviderCatalog.class, "CapabilityProviderCatalog", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCapabilityProviderCatalog_Providers(), this.getAbstractCapabilityProvider(), this.getAbstractCapabilityProvider_Catalog(), "providers", null, 0, -1, CapabilityProviderCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractCapabilityProviderEClass, AbstractCapabilityProvider.class, "AbstractCapabilityProvider", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAbstractCapabilityProvider_Catalog(), this.getCapabilityProviderCatalog(), this.getCapabilityProviderCatalog_Providers(), "catalog", null, 0, 1, AbstractCapabilityProvider.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(capabilityProviderEClass, CapabilityProvider.class, "CapabilityProvider", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(capabilityProviderGroupEClass, CapabilityProviderGroup.class, "CapabilityProviderGroup", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(capabilityProviderReferenceEClass, CapabilityProviderReference.class, "CapabilityProviderReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCapabilityProviderReference_Target(), theEcorePackage.getEObject(), null, "target", null, 0, 1, CapabilityProviderReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(provisionEClass, Provision.class, "Provision", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		// Initialize enums and add enum literals
		initEEnum(dependencyKindEEnum, DependencyKind.class, "DependencyKind");
		addEEnumLiteral(dependencyKindEEnum, DependencyKind.REQUIRES);
		addEEnumLiteral(dependencyKindEEnum, DependencyKind.ENHANCES);
		addEEnumLiteral(dependencyKindEEnum, DependencyKind.CONFLICTS);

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
			   "documentation", "Capabilities: what an organization, a team or a system is able to do, for whom, and who does it.\n\nA capability is a \"what\" and not a \"how\": \"know who the customer is\", and not the product that does\nit. It is the common ground on which solutions can be compared. Of two tools for expense reports,\nlists of features do not tell whether one is redundant. The capabilities that each provides do,\ntogether with the concerns that these capabilities address: what both do, what only one does, and\nwhat neither does although somebody needs it.\n\nThe parts of this chain are in several models:\n  - Enterprise: stakeholders, or personas, with goals, needs and pain points.\n  - Requirement: a capability satisfies concerns, and requirements that come from them.\n  - Here: capabilities, what they depend on, and who provides them.\n  - Decision: a capability has variation points, so \"which of the providers do we use\" and \"do we\n    build or buy\" are decisions about it, with their reasons.\n  - Accounting: capabilities and providers are ledgers, so what each takes can be compared with\n    what it is good for.\n\nNothing here has to do with the capability framework of the runtime, where programs ask for\nservices and factories provide them.",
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
		  (capabilityCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "* Capabilities kept together: a group of them, or a capability with those it is made of."
		   });
		addAnnotation
		  (abstractCapabilityEClass,
		   source,
		   new String[] {
			   "documentation", "* What a list of capabilities holds: a capability, a group, or a reference to either."
		   });
		addAnnotation
		  (getAbstractCapability_Catalog(),
		   source,
		   new String[] {
			   "documentation", "* What holds this. A capability in a file of its own names it there."
		   });
		addAnnotation
		  (capabilityEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething that can be done. A capability is made of others, to any depth, as on a capability map.\n\nIts satisfactions say which concerns and requirements it is for. One that is for nobody is worth a\nquestion. Its requirements are how well it has to be done. Its providers are who does it, and there\ncan be several, or none yet. Its occupancies are where and when there is, or is to be, such a\ncapability."
		   });
		addAnnotation
		  (getCapability__GetDependencies(),
		   source,
		   new String[] {
			   "documentation", "* The relationships of this capability that are dependencies: on what other capabilities it depends, and how.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.CapabilitySupport.getDependencies(this);"
		   });
		addAnnotation
		  (capabilityGroupEClass,
		   source,
		   new String[] {
			   "documentation", "* Capabilities that are published together, or that belong together without being one."
		   });
		addAnnotation
		  (capabilityReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "* A capability or a group that is defined somewhere else: a shared capability in the map of a unit."
		   });
		addAnnotation
		  (dependencyKindEEnum,
		   source,
		   new String[] {
			   "documentation", "* What a dependency on a capability means."
		   });
		addAnnotation
		  (dependencyKindEEnum.getELiterals().get(0),
		   source,
		   new String[] {
			   "documentation", "* It does not work without the other one."
		   });
		addAnnotation
		  (dependencyKindEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", "* It works better with the other one."
		   });
		addAnnotation
		  (dependencyKindEEnum.getELiterals().get(2),
		   source,
		   new String[] {
			   "documentation", "* It does not work together with the other one."
		   });
		addAnnotation
		  (capabilityDependencyEClass,
		   source,
		   new String[] {
			   "documentation", "*\nIts source depends on its target, which is a capability or a reference to one. The source is a\ncapability, or a provider that needs something that others provide. A dependency of another sort is\na plain relationship with a name."
		   });
		addAnnotation
		  (capabilityProviderCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "*\nProviders kept together: a group of them, or the capability that they provide. A provider that is\nkept with a capability, directly or in a group, provides it, and nothing else has to say so."
		   });
		addAnnotation
		  (abstractCapabilityProviderEClass,
		   source,
		   new String[] {
			   "documentation", "* What a list of providers holds: a provider, a group, or a reference."
		   });
		addAnnotation
		  (getAbstractCapabilityProvider_Catalog(),
		   source,
		   new String[] {
			   "documentation", "* What holds this. A provider in a file of its own names it there."
		   });
		addAnnotation
		  (capabilityProviderEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomebody or something that provides capabilities: a product, a team, a person with a skill, a\nservice of a vendor, an agent. The one it is kept with it provides by being there, and others by\nprovisions.\n\nIt has requirements and decisions of its own, and since it is a ledger, what it costs is booked to\nit."
		   });
		addAnnotation
		  (capabilityProviderGroupEClass,
		   source,
		   new String[] {
			   "documentation", "* Providers that belong together: those of a vendor, those built in house."
		   });
		addAnnotation
		  (capabilityProviderReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA provider that is defined somewhere else, listed here too: a provider or a group, and also an\nelement of another model, such as a system of an architecture, which does not have to be described\na second time to be a provider."
		   });
		addAnnotation
		  (provisionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nIts source provides its target, a capability. It is a satisfaction, so it can be partial, and it can\nbe verified: a certificate of a person, a demonstration of a product, or a reference project is a\nverification with a method, a date and somebody who did it. Its occupancies are where and when the\ncapability is provided: since July, and not in Asia.\n\nAny related element can have provisions, and not only a provider."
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

} //CapabilityPackageImpl
