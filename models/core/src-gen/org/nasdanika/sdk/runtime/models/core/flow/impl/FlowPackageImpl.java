/**
 */
package org.nasdanika.sdk.runtime.models.core.flow.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

import org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity;
import org.nasdanika.sdk.runtime.models.core.flow.Activity;
import org.nasdanika.sdk.runtime.models.core.flow.ActivityCatalog;
import org.nasdanika.sdk.runtime.models.core.flow.ActivityReference;
import org.nasdanika.sdk.runtime.models.core.flow.Call;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.flow.FlowFactory;
import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;
import org.nasdanika.sdk.runtime.models.core.flow.Port;
import org.nasdanika.sdk.runtime.models.core.flow.Transition;

import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;

import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;

import org.nasdanika.sdk.runtime.models.core.role.RolePackage;

import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class FlowPackageImpl extends EPackageImpl implements FlowPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass portEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractActivityEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass activityEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass activityReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass activityCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass flowEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass transitionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass callEClass = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private FlowPackageImpl() {
		super(eNS_URI, FlowFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link FlowPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static FlowPackage init() {
		if (isInited) return (FlowPackage)EPackage.Registry.INSTANCE.getEPackage(FlowPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredFlowPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		FlowPackageImpl theFlowPackage = registeredFlowPackage instanceof FlowPackageImpl ? (FlowPackageImpl)registeredFlowPackage : new FlowPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		BasePackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		RequirementPackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();
		KindPackage.eINSTANCE.eClass();
		RolePackage.eINSTANCE.eClass();
		LifecyclePackage.eINSTANCE.eClass();
		OccupancyPackage.eINSTANCE.eClass();
		IamPackage.eINSTANCE.eClass();
		SealPackage.eINSTANCE.eClass();
		ChangePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theFlowPackage.createPackageContents();

		// Initialize created meta-data
		theFlowPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theFlowPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(FlowPackage.eNS_URI, theFlowPackage);
		return theFlowPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPort() {
		return portEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPort_Type() {
		return (EReference)portEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPort_LowerBound() {
		return (EAttribute)portEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPort_UpperBound() {
		return (EAttribute)portEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPort_Parts() {
		return (EReference)portEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractActivity() {
		return abstractActivityEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getAbstractActivity__GetTransitions() {
		return abstractActivityEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getActivity() {
		return activityEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getActivity_Inputs() {
		return (EReference)activityEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getActivity_Outputs() {
		return (EReference)activityEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getActivity_Errors() {
		return (EReference)activityEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getActivityReference() {
		return activityReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getActivityReference_Target() {
		return (EReference)activityReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getActivityCatalog() {
		return activityCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getActivityCatalog_Activities() {
		return (EReference)activityCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getActivityCatalog_Actors() {
		return (EReference)activityCatalogEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getFlow() {
		return flowEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTransition() {
		return transitionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getTransition_SourcePort() {
		return (EReference)transitionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getTransition_TargetPort() {
		return (EReference)transitionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getTransition_Condition() {
		return (EReference)transitionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTransition__IsExpected() {
		return transitionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCall() {
		return callEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCall_ReplyPort() {
		return (EReference)callEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public FlowFactory getFlowFactory() {
		return (FlowFactory)getEFactoryInstance();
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
		portEClass = createEClass(PORT);
		createEReference(portEClass, PORT__TYPE);
		createEAttribute(portEClass, PORT__LOWER_BOUND);
		createEAttribute(portEClass, PORT__UPPER_BOUND);
		createEReference(portEClass, PORT__PARTS);

		abstractActivityEClass = createEClass(ABSTRACT_ACTIVITY);
		createEOperation(abstractActivityEClass, ABSTRACT_ACTIVITY___GET_TRANSITIONS);

		activityEClass = createEClass(ACTIVITY);
		createEReference(activityEClass, ACTIVITY__INPUTS);
		createEReference(activityEClass, ACTIVITY__OUTPUTS);
		createEReference(activityEClass, ACTIVITY__ERRORS);

		activityReferenceEClass = createEClass(ACTIVITY_REFERENCE);
		createEReference(activityReferenceEClass, ACTIVITY_REFERENCE__TARGET);

		activityCatalogEClass = createEClass(ACTIVITY_CATALOG);
		createEReference(activityCatalogEClass, ACTIVITY_CATALOG__ACTIVITIES);
		createEReference(activityCatalogEClass, ACTIVITY_CATALOG__ACTORS);

		flowEClass = createEClass(FLOW);

		transitionEClass = createEClass(TRANSITION);
		createEReference(transitionEClass, TRANSITION__SOURCE_PORT);
		createEReference(transitionEClass, TRANSITION__TARGET_PORT);
		createEReference(transitionEClass, TRANSITION__CONDITION);
		createEOperation(transitionEClass, TRANSITION___IS_EXPECTED);

		callEClass = createEClass(CALL);
		createEReference(callEClass, CALL__REPLY_PORT);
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
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);
		RequirementPackage theRequirementPackage = (RequirementPackage)EPackage.Registry.INSTANCE.getEPackage(RequirementPackage.eNS_URI);
		KindPackage theKindPackage = (KindPackage)EPackage.Registry.INSTANCE.getEPackage(KindPackage.eNS_URI);
		RolePackage theRolePackage = (RolePackage)EPackage.Registry.INSTANCE.getEPackage(RolePackage.eNS_URI);
		RelatedPackage theRelatedPackage = (RelatedPackage)EPackage.Registry.INSTANCE.getEPackage(RelatedPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		portEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		abstractActivityEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		abstractActivityEClass.getESuperTypes().add(theRequirementPackage.getSatisfier());
		activityEClass.getESuperTypes().add(this.getAbstractActivity());
		activityEClass.getESuperTypes().add(theKindPackage.getKinded());
		activityEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		activityEClass.getESuperTypes().add(theBasePackage.getAttributed());
		activityReferenceEClass.getESuperTypes().add(this.getAbstractActivity());
		activityCatalogEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		flowEClass.getESuperTypes().add(this.getActivity());
		flowEClass.getESuperTypes().add(this.getActivityCatalog());
		transitionEClass.getESuperTypes().add(theRelatedPackage.getRelationship());
		callEClass.getESuperTypes().add(this.getTransition());

		// Initialize classes, features, and operations; add parameters
		initEClass(portEClass, Port.class, "Port", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getPort_Type(), theEcorePackage.getEClassifier(), null, "type", null, 0, 1, Port.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPort_LowerBound(), theEcorePackage.getEInt(), "lowerBound", "1", 0, 1, Port.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPort_UpperBound(), theEcorePackage.getEInt(), "upperBound", "1", 0, 1, Port.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPort_Parts(), this.getPort(), null, "parts", null, 0, -1, Port.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractActivityEClass, AbstractActivity.class, "AbstractActivity", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEOperation(getAbstractActivity__GetTransitions(), this.getTransition(), "getTransitions", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEClass(activityEClass, Activity.class, "Activity", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getActivity_Inputs(), this.getPort(), null, "inputs", null, 0, -1, Activity.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getActivity_Outputs(), this.getPort(), null, "outputs", null, 0, -1, Activity.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getActivity_Errors(), this.getPort(), null, "errors", null, 0, -1, Activity.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(activityReferenceEClass, ActivityReference.class, "ActivityReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getActivityReference_Target(), this.getActivity(), null, "target", null, 0, 1, ActivityReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(activityCatalogEClass, ActivityCatalog.class, "ActivityCatalog", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getActivityCatalog_Activities(), this.getAbstractActivity(), null, "activities", null, 0, -1, ActivityCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getActivityCatalog_Actors(), theRolePackage.getAbstractActor(), null, "actors", null, 0, -1, ActivityCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(flowEClass, Flow.class, "Flow", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(transitionEClass, Transition.class, "Transition", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getTransition_SourcePort(), this.getPort(), null, "sourcePort", null, 0, 1, Transition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTransition_TargetPort(), this.getPort(), null, "targetPort", null, 0, 1, Transition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTransition_Condition(), theBasePackage.getEvaluator(), null, "condition", null, 0, 1, Transition.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getTransition__IsExpected(), theEcorePackage.getEBoolean(), "isExpected", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(callEClass, Call.class, "Call", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCall_ReplyPort(), this.getPort(), null, "replyPort", null, 0, 1, Call.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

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
			   "documentation", "Flow: how something is done every time, step by step.\n\nWork is done once: this release, this claim, by these people and by this day. A flow is what such\nwork has in common, so it is to work what a class is to an object. Work can refer to the\nactivity it is an instance of, and a flow knows nothing of its instances.\n\nA flow is made of activities. A transition says that one is done and another goes on. A call says\nthat one needs a result from another and waits for it. Work that is made from a flow has the\nactivities of the flow and what they call as its parts, and the transitions as dependencies.\n\nWhat goes into an activity and what comes out of it are ports, with a type where there is one. A\nport is optional: a transition can lead from activity to activity, as an arrow does on a\ndrawing. Ports are those of an operator of the runtime, and take the place of other things:\n  - Outputs are alternatives, so a decision is an activity with several of them, and not a gateway.\n  - An activity starts when it has all the inputs it needs, which is a join.\n  - A transition from an error is what to do if the activity fails.\n  - The inputs and the outputs of a flow are where it starts and where it ends.\n\nThe model is small, because the other nano-models do most of what a process model does:\n  - Kind: what sort of step it is, such as a review, an approval or a call of a service. What\n    executes a step, if something does, can be found by its kinds.\n  - Role: who does it. The actors of a flow are positions, such as a Java developer, and work\n    made from it has people, teams and agents in their place.\n  - Related: what a step needs besides its inputs, such as a system or a tool.\n  - Requirement: what has to be true of a step every time, such as a second pair of eyes, and\n    which requirements it satisfies.\n\nWhat is left for this model is the activities, their ports, and what leads from one to another.",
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
		  (portEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat goes into an activity, or what comes out of it: a claim, an approval, a set of interfaces."
		   });
		addAnnotation
		  (getPort_Type(),
		   source,
		   new String[] {
			   "documentation", "* What goes through the port: a class of a model, or a data type. Unset means that nobody has said, which is the usual start."
		   });
		addAnnotation
		  (getPort_LowerBound(),
		   source,
		   new String[] {
			   "documentation", "* The fewest values. An activity does not start without an input whose lower bound is 1 or more, and starts without one whose is 0."
		   });
		addAnnotation
		  (getPort_UpperBound(),
		   source,
		   new String[] {
			   "documentation", "* The most values, and -1 for any number of them."
		   });
		addAnnotation
		  (getPort_Parts(),
		   source,
		   new String[] {
			   "documentation", "*\nWhat goes together through the port, where that is several things and there is no type that\nsays so. The outputs of an activity are alternatives, so three deliverables of one step are\none output with three parts."
		   });
		addAnnotation
		  (abstractActivityEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a flow is made of: an activity, or a use of one that is somewhere else. What it leads to is\namong its relationships. A relationship that is not a transition says something else, such as\nwhich system it needs."
		   });
		addAnnotation
		  (getAbstractActivity__GetTransitions(),
		   source,
		   new String[] {
			   "documentation", "* The relationships that are transitions, calls included.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.FlowSupport.getTransitions(this);"
		   });
		addAnnotation
		  (activityEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething that is done: a step, which its kinds say more about. Its roles are who does it, every\ntime. Its attributes are its configuration, where something executes it."
		   });
		addAnnotation
		  (getActivity_Inputs(),
		   source,
		   new String[] {
			   "documentation", "* What goes in. All that are needed have to be there."
		   });
		addAnnotation
		  (getActivity_Outputs(),
		   source,
		   new String[] {
			   "documentation", "* What can come out: alternatives, of which one happens, such as approved and rejected. The first is the expected one."
		   });
		addAnnotation
		  (getActivity_Errors(),
		   source,
		   new String[] {
			   "documentation", "* What comes out if the activity fails."
		   });
		addAnnotation
		  (activityReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA use of an activity that is defined somewhere else, in a catalog or in another flow. It has a\nname and transitions of its own, and the ports and roles of its target."
		   });
		addAnnotation
		  (activityCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "*\nActivities published together, in a file that others refer to."
		   });
		addAnnotation
		  (getActivityCatalog_Actors(),
		   source,
		   new String[] {
			   "documentation", "*\nWho the roles of the activities name: positions, as a rule, and not people. \"Java developer\"\nis an actor here, or a domain of actors, and somebody is found for it when there is work."
		   });
		addAnnotation
		  (flowEClass,
		   source,
		   new String[] {
			   "documentation", "*\nAn activity that is made of activities, to any depth. It starts with those that nothing in it\nleads to.\n\nTransitions of a flow to activities in it carry its inputs to them, and transitions of these\nactivities to the flow carry its outputs from them."
		   });
		addAnnotation
		  (transitionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nIts source is done, and its target goes on. The two are activities of one flow, or one of them is\nthat flow. Several transitions from one port, or from none, all happen. Several that arrive at one\nport are alternatives, as from a first draft and from a correction of it."
		   });
		addAnnotation
		  (getTransition__IsExpected(),
		   source,
		   new String[] {
			   "documentation", "*\nWhether this happens if everything goes as expected: there is no condition, and the port it\nleaves by, if any, is the first output of its source. A plan is made of these.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.FlowSupport.isExpected(this);"
		   });
		addAnnotation
		  (getTransition_SourcePort(),
		   source,
		   new String[] {
			   "documentation", "*\nThe port it leaves by: an output of its source, one of its errors, or a part of either. For a\ntransition from a flow into it, an input of the flow. Unset is any outcome."
		   });
		addAnnotation
		  (getTransition_TargetPort(),
		   source,
		   new String[] {
			   "documentation", "*\nThe port it arrives at: an input of its target, or a part of one. For a transition to the flow\nit is in, an output or an error of the flow. Unset says what comes after what, and nothing\nabout what is passed."
		   });
		addAnnotation
		  (getTransition_Condition(),
		   source,
		   new String[] {
			   "documentation", "* Whether to go this way. Unset is always."
		   });
		addAnnotation
		  (callEClass,
		   source,
		   new String[] {
			   "documentation", "*\nIts source needs a result from its target, and waits for it: a review that asks for an opinion.\nThe target is a part of doing the source, and is not in the way of what comes next. It can be an\nactivity of the same flow, or of any other flow or catalog.\n\nA request can leave by an output too. It is not an outcome, so a call without a condition is\nexpected, whichever output that is."
		   });
		addAnnotation
		  (getCall_ReplyPort(),
		   source,
		   new String[] {
			   "documentation", "* The input of the source at which the result arrives."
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

} //FlowPackageImpl
