/**
 */
package org.nasdanika.sdk.runtime.models.core.work.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;

import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;

import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;

import org.nasdanika.sdk.runtime.models.core.role.RolePackage;

import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;

import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Dependency;
import org.nasdanika.sdk.runtime.models.core.work.Payload;
import org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint;
import org.nasdanika.sdk.runtime.models.core.work.Work;
import org.nasdanika.sdk.runtime.models.core.work.WorkFactory;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;
import org.nasdanika.sdk.runtime.models.core.work.WorkReference;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class WorkPackageImpl extends EPackageImpl implements WorkPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass workableEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractWorkEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass workEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass workReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass dependencyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass payloadEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum temporalConstraintEEnum = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private WorkPackageImpl() {
		super(eNS_URI, WorkFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link WorkPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static WorkPackage init() {
		if (isInited) return (WorkPackage)EPackage.Registry.INSTANCE.getEPackage(WorkPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredWorkPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		WorkPackageImpl theWorkPackage = registeredWorkPackage instanceof WorkPackageImpl ? (WorkPackageImpl)registeredWorkPackage : new WorkPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		BasePackage.eINSTANCE.eClass();
		KindPackage.eINSTANCE.eClass();
		LifecyclePackage.eINSTANCE.eClass();
		OccupancyPackage.eINSTANCE.eClass();
		RolePackage.eINSTANCE.eClass();
		RequirementPackage.eINSTANCE.eClass();
		IamPackage.eINSTANCE.eClass();
		SealPackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		FlowPackage.eINSTANCE.eClass();
		ChangePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theWorkPackage.createPackageContents();

		// Initialize created meta-data
		theWorkPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theWorkPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(WorkPackage.eNS_URI, theWorkPackage);
		return theWorkPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getWorkable() {
		return workableEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getWorkable_Work() {
		return (EReference)workableEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getWorkable__GetAllWork() {
		return workableEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractWork() {
		return abstractWorkEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractWork_Subject() {
		return (EReference)abstractWorkEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getWork() {
		return workEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getWork_Definition() {
		return (EReference)workEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getWork_Priority() {
		return (EAttribute)workEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getWork_Deadline() {
		return (EAttribute)workEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getWork__IsWithinDeadline() {
		return workEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getWork__GetStage() {
		return workEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getWork__GetStart() {
		return workEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getWork__GetEnd() {
		return workEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getWork__GetDependencies() {
		return workEClass.getEOperations().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getWork__GetInputs() {
		return workEClass.getEOperations().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getWork__GetOutputs() {
		return workEClass.getEOperations().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getWorkReference() {
		return workReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getWorkReference_Target() {
		return (EReference)workReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDependency() {
		return dependencyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getDependency_Constraint() {
		return (EAttribute)dependencyEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getDependency_Lag() {
		return (EAttribute)dependencyEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getDependency__GetPredecessor() {
		return dependencyEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getDependency__IsSatisfied() {
		return dependencyEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPayload() {
		return payloadEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPayload_Output() {
		return (EAttribute)payloadEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPayload_Port() {
		return (EReference)payloadEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getTemporalConstraint() {
		return temporalConstraintEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public WorkFactory getWorkFactory() {
		return (WorkFactory)getEFactoryInstance();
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
		workableEClass = createEClass(WORKABLE);
		createEReference(workableEClass, WORKABLE__WORK);
		createEOperation(workableEClass, WORKABLE___GET_ALL_WORK);

		abstractWorkEClass = createEClass(ABSTRACT_WORK);
		createEReference(abstractWorkEClass, ABSTRACT_WORK__SUBJECT);

		workEClass = createEClass(WORK);
		createEReference(workEClass, WORK__DEFINITION);
		createEAttribute(workEClass, WORK__PRIORITY);
		createEAttribute(workEClass, WORK__DEADLINE);
		createEOperation(workEClass, WORK___IS_WITHIN_DEADLINE);
		createEOperation(workEClass, WORK___GET_STAGE);
		createEOperation(workEClass, WORK___GET_START);
		createEOperation(workEClass, WORK___GET_END);
		createEOperation(workEClass, WORK___GET_DEPENDENCIES);
		createEOperation(workEClass, WORK___GET_INPUTS);
		createEOperation(workEClass, WORK___GET_OUTPUTS);

		workReferenceEClass = createEClass(WORK_REFERENCE);
		createEReference(workReferenceEClass, WORK_REFERENCE__TARGET);

		dependencyEClass = createEClass(DEPENDENCY);
		createEAttribute(dependencyEClass, DEPENDENCY__CONSTRAINT);
		createEAttribute(dependencyEClass, DEPENDENCY__LAG);
		createEOperation(dependencyEClass, DEPENDENCY___GET_PREDECESSOR);
		createEOperation(dependencyEClass, DEPENDENCY___IS_SATISFIED);

		payloadEClass = createEClass(PAYLOAD);
		createEAttribute(payloadEClass, PAYLOAD__OUTPUT);
		createEReference(payloadEClass, PAYLOAD__PORT);

		// Create enums
		temporalConstraintEEnum = createEEnum(TEMPORAL_CONSTRAINT);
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
		KindPackage theKindPackage = (KindPackage)EPackage.Registry.INSTANCE.getEPackage(KindPackage.eNS_URI);
		LifecyclePackage theLifecyclePackage = (LifecyclePackage)EPackage.Registry.INSTANCE.getEPackage(LifecyclePackage.eNS_URI);
		OccupancyPackage theOccupancyPackage = (OccupancyPackage)EPackage.Registry.INSTANCE.getEPackage(OccupancyPackage.eNS_URI);
		RolePackage theRolePackage = (RolePackage)EPackage.Registry.INSTANCE.getEPackage(RolePackage.eNS_URI);
		RequirementPackage theRequirementPackage = (RequirementPackage)EPackage.Registry.INSTANCE.getEPackage(RequirementPackage.eNS_URI);
		FlowPackage theFlowPackage = (FlowPackage)EPackage.Registry.INSTANCE.getEPackage(FlowPackage.eNS_URI);
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);
		RelatedPackage theRelatedPackage = (RelatedPackage)EPackage.Registry.INSTANCE.getEPackage(RelatedPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		workableEClass.getESuperTypes().add(theBasePackage.getStringIdentity());
		abstractWorkEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		workEClass.getESuperTypes().add(this.getAbstractWork());
		workEClass.getESuperTypes().add(this.getWorkable());
		workEClass.getESuperTypes().add(theKindPackage.getKinded());
		workEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		workEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		workEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		workEClass.getESuperTypes().add(theRequirementPackage.getSatisfier());
		workReferenceEClass.getESuperTypes().add(this.getAbstractWork());
		dependencyEClass.getESuperTypes().add(theRelatedPackage.getRelationship());
		payloadEClass.getESuperTypes().add(theRelatedPackage.getRelationship());

		// Initialize classes, features, and operations; add parameters
		initEClass(workableEClass, Workable.class, "Workable", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getWorkable_Work(), this.getAbstractWork(), this.getAbstractWork_Subject(), "work", null, 0, -1, Workable.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getWorkable__GetAllWork(), this.getWork(), "getAllWork", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEClass(abstractWorkEClass, AbstractWork.class, "AbstractWork", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAbstractWork_Subject(), this.getWorkable(), this.getWorkable_Work(), "subject", null, 0, 1, AbstractWork.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(workEClass, Work.class, "Work", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getWork_Definition(), theFlowPackage.getAbstractActivity(), null, "definition", null, 0, 1, Work.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getWork_Priority(), theEcorePackage.getEIntegerObject(), "priority", null, 0, 1, Work.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getWork_Deadline(), theOccupancyPackage.getLocalDate(), "deadline", null, 0, 1, Work.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getWork__IsWithinDeadline(), theEcorePackage.getEBoolean(), "isWithinDeadline", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getWork__GetStage(), theLifecyclePackage.getStage(), "getStage", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getWork__GetStart(), theOccupancyPackage.getLocalDate(), "getStart", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getWork__GetEnd(), theOccupancyPackage.getLocalDate(), "getEnd", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getWork__GetDependencies(), this.getDependency(), "getDependencies", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getWork__GetInputs(), this.getPayload(), "getInputs", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getWork__GetOutputs(), this.getPayload(), "getOutputs", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEClass(workReferenceEClass, WorkReference.class, "WorkReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getWorkReference_Target(), this.getWork(), null, "target", null, 0, 1, WorkReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(dependencyEClass, Dependency.class, "Dependency", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getDependency_Constraint(), this.getTemporalConstraint(), "constraint", null, 0, 1, Dependency.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getDependency_Lag(), theEcorePackage.getEString(), "lag", null, 0, 1, Dependency.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getDependency__GetPredecessor(), this.getWork(), "getPredecessor", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getDependency__IsSatisfied(), theEcorePackage.getEBoolean(), "isSatisfied", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(payloadEClass, Payload.class, "Payload", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getPayload_Output(), theEcorePackage.getEBoolean(), "output", null, 0, 1, Payload.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPayload_Port(), theFlowPackage.getPort(), null, "port", null, 0, 1, Payload.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(temporalConstraintEEnum, TemporalConstraint.class, "TemporalConstraint");
		addEEnumLiteral(temporalConstraintEEnum, TemporalConstraint.FINISH_TO_START);
		addEEnumLiteral(temporalConstraintEEnum, TemporalConstraint.START_TO_START);
		addEEnumLiteral(temporalConstraintEEnum, TemporalConstraint.FINISH_TO_FINISH);
		addEEnumLiteral(temporalConstraintEEnum, TemporalConstraint.START_TO_FINISH);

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
			   "documentation", "Work: what there is to do, on what, in what order, and who does it.\n\nWork is on something. Reconciling is work on a transaction, closing is work on a period, and\nwriting a decision down is work on a system. So work is contained in what it is on, which is\nworkable, and \"what is there to do on this element\" and \"what is this work about\" are questions\nto the model, and not a link in a tracker.\n\nWork is workable too, so work is made of work, to any depth: a work breakdown structure, with\nphases, deliverables and work packages, or epics, stories and tasks.\n\nThe model is small, because the other nano-models do most of what a tracker does:\n  - Kind: what sort of work it is, such as an epic, a story or a work package. Kinds are data, so\n    every organization has its own.\n  - Lifecycle: where the work is - planned, in progress, done - and how it got there. The history\n    is what happened, and its dates are the actual ones.\n  - Occupancy: when the work is planned to start and to end, and where it holds. A plan that\n    changes is a new occupancy, and the old one stays as the baseline.\n  - Role: who is responsible, accountable, consulted and informed, and since when. A RACI matrix\n    is the work down, the actors across, and the names of the roles in the cells.\n  - Related: what the work depends on, and what it affects without being on it.\n  - Requirement: what the result has to be, and which requirements of others the work satisfies.\n  - Flow, which this model is built on: how such work is done every time. Work that is not a one-off\n    refers to the step it is an instance of.\n  - Accounting, which is built on this model: what the work takes. The work of the core model is\n    a ledger, so estimates and time spent are entries in accounts, and not two numbers.\n\nWhat is left for this model is the containment, the priority, the deadline, the constraint that a\ndependency puts on a plan, and what the work was given and what it made.\n\nWork is abstract here, and the one to create is in the core model.",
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
		  (workableEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething there can be work on: an account, an entry, an element of a diagram, a policy, or work\nitself."
		   });
		addAnnotation
		  (getWorkable__GetAllWork(),
		   source,
		   new String[] {
			   "documentation", "*\nThe work on this element and the work it is made of, at any depth: each work before its\nparts, in the order they are kept. References to work that is somewhere else are not followed.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getAllWork(this);"
		   });
		addAnnotation
		  (getWorkable_Work(),
		   source,
		   new String[] {
			   "documentation", "* What there is to do on this element, and what has been done."
		   });
		addAnnotation
		  (abstractWorkEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a list of work holds: work, or a reference to work that is somewhere else."
		   });
		addAnnotation
		  (getAbstractWork_Subject(),
		   source,
		   new String[] {
			   "documentation", "*\nWhat the work is on: an element, or the work this is a part of. Work in a file of its own\nnames it there."
		   });
		addAnnotation
		  (workEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething to do. Work made of other work is a project, a phase, an epic or a work package, and\nits kind says which. A change to work is recorded in the aspects: a new stage, a new occupancy, a\nnew assignment of a role."
		   });
		addAnnotation
		  (getWork__IsWithinDeadline(),
		   source,
		   new String[] {
			   "documentation", "*\nWhether the work ends by its deadline, as planned: neither the work nor any of its parts is\nplanned to end after it. True if there is no deadline, and if no end is known, since there is\nnothing to object to. What happened, and not what was planned, is in the history of the stages.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.isWithinDeadline(this);"
		   });
		addAnnotation
		  (getWork__GetStage(),
		   source,
		   new String[] {
			   "documentation", "* The current stage, or the first of them if the work is in several lifecycles. Null before the first sojourn.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getStage(this);"
		   });
		addAnnotation
		  (getWork__GetStart(),
		   source,
		   new String[] {
			   "documentation", "*\nThe day the work is planned to start: the start of its current occupancy on the calendar, or\nthe earliest start of its parts if it has no start of its own. Null if there is no plan.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getStart(this);"
		   });
		addAnnotation
		  (getWork__GetEnd(),
		   source,
		   new String[] {
			   "documentation", "*\nThe last day of the work by the plan: the end of its current occupancy on the calendar, or\nthe latest end of its parts if it has no end of its own. Null if there is no plan, and if the\nplan does not say.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getEnd(this);"
		   });
		addAnnotation
		  (getWork__GetDependencies(),
		   source,
		   new String[] {
			   "documentation", "* The relationships of this work that are dependencies: what has to happen before it can.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getDependencies(this);"
		   });
		addAnnotation
		  (getWork__GetInputs(),
		   source,
		   new String[] {
			   "documentation", "* What the work was given: the relationships that are payloads, and not outputs.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getInputs(this);"
		   });
		addAnnotation
		  (getWork__GetOutputs(),
		   source,
		   new String[] {
			   "documentation", "* What the work made: the relationships that are payloads and outputs.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getOutputs(this);"
		   });
		addAnnotation
		  (getWork_Definition(),
		   source,
		   new String[] {
			   "documentation", "*\nWhat this work is an instance of: a flow, or a step of one. It says how such work is done, who\ndoes it, what it needs and what can come out of it. Unset for work that is done once."
		   });
		addAnnotation
		  (getWork_Priority(),
		   source,
		   new String[] {
			   "documentation", "* What to do first: smaller is more important. Unset means that nobody has said."
		   });
		addAnnotation
		  (getWork_Deadline(),
		   source,
		   new String[] {
			   "documentation", "*\nThe last day the work may end on, whatever the plan is: a date from a contract, a regulation or\na promise. A new plan does not move it, and neither does the start of the work above. Null if\nthere is none."
		   });
		addAnnotation
		  (workReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWork that is somewhere else, used in this place: the work of another team in the plan of a\nprogram. It says that the work belongs in this list too. What the work takes, and when it is, is\ncounted where the work is, and not here."
		   });
		addAnnotation
		  (temporalConstraintEEnum,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a dependency says about a plan. The first part is about the work that is depended on, and\nthe second about the work that depends on it."
		   });
		addAnnotation
		  (temporalConstraintEEnum.getELiterals().get(0),
		   source,
		   new String[] {
			   "documentation", "* This work starts after the other one ends. The usual one."
		   });
		addAnnotation
		  (temporalConstraintEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", "* This work starts when the other one starts, or later."
		   });
		addAnnotation
		  (temporalConstraintEEnum.getELiterals().get(2),
		   source,
		   new String[] {
			   "documentation", "* This work ends when the other one ends, or later."
		   });
		addAnnotation
		  (temporalConstraintEEnum.getELiterals().get(3),
		   source,
		   new String[] {
			   "documentation", "* This work ends when the other one starts, or later, as a shift ends when the next one is there."
		   });
		addAnnotation
		  (dependencyEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA dependency of the work that contains it on its target, which is work or a reference to work. A\nrelationship that says nothing about a plan, such as \"duplicates\" or \"affects\", is a plain\nrelationship, to any element."
		   });
		addAnnotation
		  (getDependency__GetPredecessor(),
		   source,
		   new String[] {
			   "documentation", "* The work the target is, or the work it refers to. Null if it is not work.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getPredecessor(this);"
		   });
		addAnnotation
		  (getDependency__IsSatisfied(),
		   source,
		   new String[] {
			   "documentation", "*\nWhether the plan of the work that contains this dependency is as the constraint says. True if\none of the dates is not known, since there is nothing to object to.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.isSatisfied(this);"
		   });
		addAnnotation
		  (getDependency_Lag(),
		   source,
		   new String[] {
			   "documentation", "*\nHow long after what the constraint says, as an ISO-8601 period: P2D for two days later, and\n-P1W for up to a week earlier. Unset is no time at all."
		   });
		addAnnotation
		  (payloadEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat work was given, or what it made. Its target is the thing itself: a document, a claim, or\nother work. It needs no definition, so work that is done once has inputs and outputs too."
		   });
		addAnnotation
		  (getPayload_Output(),
		   source,
		   new String[] {
			   "documentation", "* Whether the work made it. If not, the work was given it."
		   });
		addAnnotation
		  (getPayload_Port(),
		   source,
		   new String[] {
			   "documentation", "* Which port of the definition of the work this is at, if there is a definition."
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

} //WorkPackageImpl
