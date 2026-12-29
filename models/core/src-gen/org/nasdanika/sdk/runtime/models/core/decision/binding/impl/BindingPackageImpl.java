/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding.impl;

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

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;

import org.nasdanika.sdk.runtime.models.core.decision.binding.Binding;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingFactory;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingMode;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingTime;
import org.nasdanika.sdk.runtime.models.core.decision.binding.DecisionSpace;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Embodiment;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration;
import org.nasdanika.sdk.runtime.models.core.decision.binding.ExplorationStrategy;
import org.nasdanika.sdk.runtime.models.core.decision.binding.Opening;
import org.nasdanika.sdk.runtime.models.core.decision.binding.ParameterValue;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint;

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
public class BindingPackageImpl extends EPackageImpl implements BindingPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass variableElementEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass decisionSpaceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass variationPointEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass openingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass bindingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass parameterValueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass embodimentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass explorationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum bindingModeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum bindingTimeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum explorationStrategyEEnum = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private BindingPackageImpl() {
		super(eNS_URI, BindingFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link BindingPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static BindingPackage init() {
		if (isInited) return (BindingPackage)EPackage.Registry.INSTANCE.getEPackage(BindingPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredBindingPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		BindingPackageImpl theBindingPackage = registeredBindingPackage instanceof BindingPackageImpl ? (BindingPackageImpl)registeredBindingPackage : new BindingPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		AnalysisPackage.eINSTANCE.eClass();
		BasePackage.eINSTANCE.eClass();
		KindPackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();
		OccupancyPackage.eINSTANCE.eClass();
		LifecyclePackage.eINSTANCE.eClass();
		RolePackage.eINSTANCE.eClass();
		WorkPackage.eINSTANCE.eClass();
		IamPackage.eINSTANCE.eClass();
		SealPackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		ChangePackage.eINSTANCE.eClass();
		RequirementPackage.eINSTANCE.eClass();
		FlowPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theBindingPackage.createPackageContents();

		// Initialize created meta-data
		theBindingPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theBindingPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(BindingPackage.eNS_URI, theBindingPackage);
		return theBindingPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getVariableElement() {
		return variableElementEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVariableElement_VariationPoints() {
		return (EReference)variableElementEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVariableElement_Analyses() {
		return (EReference)variableElementEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVariableElement_Bindings() {
		return (EReference)variableElementEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getVariableElement__GetCurrentBindings() {
		return variableElementEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getVariableElement__GetOpenVariationPoints() {
		return variableElementEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDecisionSpace() {
		return decisionSpaceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDecisionSpace_Embodiments() {
		return (EReference)decisionSpaceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDecisionSpace_Explorations() {
		return (EReference)decisionSpaceEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getVariationPoint() {
		return variationPointEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVariationPoint_Element() {
		return (EReference)variationPointEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getVariationPoint_BindingMode() {
		return (EAttribute)variationPointEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getVariationPoint_BindingTime() {
		return (EAttribute)variationPointEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getVariationPoint_BindingTrigger() {
		return (EAttribute)variationPointEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getVariationPoint_Criteria() {
		return (EReference)variationPointEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getOpening() {
		return openingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getOpening_Condition() {
		return (EReference)openingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getBinding() {
		return bindingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getBinding_VariationPoint() {
		return (EReference)bindingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getBinding_Selected() {
		return (EReference)bindingEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getBinding_ParameterValues() {
		return (EReference)bindingEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getBinding_BoundBy() {
		return (EReference)bindingEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBinding_BoundOn() {
		return (EAttribute)bindingEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBinding_Rationale() {
		return (EAttribute)bindingEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getBinding_Analysis() {
		return (EReference)bindingEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBinding_RevisitTrigger() {
		return (EAttribute)bindingEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getBinding_Supersedes() {
		return (EReference)bindingEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getParameterValue() {
		return parameterValueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getParameterValue_Parameter() {
		return (EReference)parameterValueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getParameterValue_Value() {
		return (EAttribute)parameterValueEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getEmbodiment() {
		return embodimentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEmbodiment_Bindings() {
		return (EReference)embodimentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getExploration() {
		return explorationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getExploration_Strategy() {
		return (EAttribute)explorationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getExploration_Region() {
		return (EReference)explorationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getExploration_Budget() {
		return (EAttribute)explorationEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getExploration_Produced() {
		return (EReference)explorationEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getBindingMode() {
		return bindingModeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getBindingTime() {
		return bindingTimeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getExplorationStrategy() {
		return explorationStrategyEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BindingFactory getBindingFactory() {
		return (BindingFactory)getEFactoryInstance();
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
		variableElementEClass = createEClass(VARIABLE_ELEMENT);
		createEReference(variableElementEClass, VARIABLE_ELEMENT__VARIATION_POINTS);
		createEReference(variableElementEClass, VARIABLE_ELEMENT__ANALYSES);
		createEReference(variableElementEClass, VARIABLE_ELEMENT__BINDINGS);
		createEOperation(variableElementEClass, VARIABLE_ELEMENT___GET_CURRENT_BINDINGS);
		createEOperation(variableElementEClass, VARIABLE_ELEMENT___GET_OPEN_VARIATION_POINTS);

		decisionSpaceEClass = createEClass(DECISION_SPACE);
		createEReference(decisionSpaceEClass, DECISION_SPACE__EMBODIMENTS);
		createEReference(decisionSpaceEClass, DECISION_SPACE__EXPLORATIONS);

		variationPointEClass = createEClass(VARIATION_POINT);
		createEReference(variationPointEClass, VARIATION_POINT__ELEMENT);
		createEAttribute(variationPointEClass, VARIATION_POINT__BINDING_MODE);
		createEAttribute(variationPointEClass, VARIATION_POINT__BINDING_TIME);
		createEAttribute(variationPointEClass, VARIATION_POINT__BINDING_TRIGGER);
		createEReference(variationPointEClass, VARIATION_POINT__CRITERIA);

		openingEClass = createEClass(OPENING);
		createEReference(openingEClass, OPENING__CONDITION);

		bindingEClass = createEClass(BINDING);
		createEReference(bindingEClass, BINDING__VARIATION_POINT);
		createEReference(bindingEClass, BINDING__SELECTED);
		createEReference(bindingEClass, BINDING__PARAMETER_VALUES);
		createEReference(bindingEClass, BINDING__BOUND_BY);
		createEAttribute(bindingEClass, BINDING__BOUND_ON);
		createEAttribute(bindingEClass, BINDING__RATIONALE);
		createEReference(bindingEClass, BINDING__ANALYSIS);
		createEAttribute(bindingEClass, BINDING__REVISIT_TRIGGER);
		createEReference(bindingEClass, BINDING__SUPERSEDES);

		parameterValueEClass = createEClass(PARAMETER_VALUE);
		createEReference(parameterValueEClass, PARAMETER_VALUE__PARAMETER);
		createEAttribute(parameterValueEClass, PARAMETER_VALUE__VALUE);

		embodimentEClass = createEClass(EMBODIMENT);
		createEReference(embodimentEClass, EMBODIMENT__BINDINGS);

		explorationEClass = createEClass(EXPLORATION);
		createEAttribute(explorationEClass, EXPLORATION__STRATEGY);
		createEReference(explorationEClass, EXPLORATION__REGION);
		createEAttribute(explorationEClass, EXPLORATION__BUDGET);
		createEReference(explorationEClass, EXPLORATION__PRODUCED);

		// Create enums
		bindingModeEEnum = createEEnum(BINDING_MODE);
		bindingTimeEEnum = createEEnum(BINDING_TIME);
		explorationStrategyEEnum = createEEnum(EXPLORATION_STRATEGY);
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
		AnalysisPackage theAnalysisPackage = (AnalysisPackage)EPackage.Registry.INSTANCE.getEPackage(AnalysisPackage.eNS_URI);
		BasePackage theBasePackage = (BasePackage)EPackage.Registry.INSTANCE.getEPackage(BasePackage.eNS_URI);
		KindPackage theKindPackage = (KindPackage)EPackage.Registry.INSTANCE.getEPackage(KindPackage.eNS_URI);
		RelatedPackage theRelatedPackage = (RelatedPackage)EPackage.Registry.INSTANCE.getEPackage(RelatedPackage.eNS_URI);
		OccupancyPackage theOccupancyPackage = (OccupancyPackage)EPackage.Registry.INSTANCE.getEPackage(OccupancyPackage.eNS_URI);
		LifecyclePackage theLifecyclePackage = (LifecyclePackage)EPackage.Registry.INSTANCE.getEPackage(LifecyclePackage.eNS_URI);
		RolePackage theRolePackage = (RolePackage)EPackage.Registry.INSTANCE.getEPackage(RolePackage.eNS_URI);
		WorkPackage theWorkPackage = (WorkPackage)EPackage.Registry.INSTANCE.getEPackage(WorkPackage.eNS_URI);
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		variableElementEClass.getESuperTypes().add(theAnalysisPackage.getComparand());
		decisionSpaceEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		decisionSpaceEClass.getESuperTypes().add(this.getVariableElement());
		decisionSpaceEClass.getESuperTypes().add(theAnalysisPackage.getCriterionCatalog());
		decisionSpaceEClass.getESuperTypes().add(theKindPackage.getKinded());
		decisionSpaceEClass.getESuperTypes().add(theRelatedPackage.getRelated());
		decisionSpaceEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		decisionSpaceEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		decisionSpaceEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		decisionSpaceEClass.getESuperTypes().add(theWorkPackage.getWorkable());
		variationPointEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		variationPointEClass.getESuperTypes().add(theAnalysisPackage.getAlternativeCatalog());
		variationPointEClass.getESuperTypes().add(theKindPackage.getKinded());
		variationPointEClass.getESuperTypes().add(theRelatedPackage.getRelated());
		variationPointEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		variationPointEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		variationPointEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		variationPointEClass.getESuperTypes().add(theWorkPackage.getWorkable());
		openingEClass.getESuperTypes().add(theRelatedPackage.getRelationship());
		bindingEClass.getESuperTypes().add(theBasePackage.getModelElement());
		bindingEClass.getESuperTypes().add(theRelatedPackage.getRelated());
		bindingEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		bindingEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		bindingEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		bindingEClass.getESuperTypes().add(theWorkPackage.getWorkable());
		embodimentEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		embodimentEClass.getESuperTypes().add(theAnalysisPackage.getComparand());
		embodimentEClass.getESuperTypes().add(theKindPackage.getKinded());
		embodimentEClass.getESuperTypes().add(theRelatedPackage.getRelated());
		embodimentEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		embodimentEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		embodimentEClass.getESuperTypes().add(theWorkPackage.getWorkable());
		explorationEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		explorationEClass.getESuperTypes().add(theWorkPackage.getWorkable());

		// Initialize classes, features, and operations; add parameters
		initEClass(variableElementEClass, VariableElement.class, "VariableElement", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getVariableElement_VariationPoints(), this.getVariationPoint(), this.getVariationPoint_Element(), "variationPoints", null, 0, -1, VariableElement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getVariableElement_Analyses(), theAnalysisPackage.getAnalysis(), null, "analyses", null, 0, -1, VariableElement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getVariableElement_Bindings(), this.getBinding(), null, "bindings", null, 0, -1, VariableElement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getVariableElement__GetCurrentBindings(), this.getBinding(), "getCurrentBindings", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getVariableElement__GetOpenVariationPoints(), this.getVariationPoint(), "getOpenVariationPoints", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEClass(decisionSpaceEClass, DecisionSpace.class, "DecisionSpace", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getDecisionSpace_Embodiments(), this.getEmbodiment(), null, "embodiments", null, 0, -1, DecisionSpace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getDecisionSpace_Explorations(), this.getExploration(), null, "explorations", null, 0, -1, DecisionSpace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(variationPointEClass, VariationPoint.class, "VariationPoint", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getVariationPoint_Element(), this.getVariableElement(), this.getVariableElement_VariationPoints(), "element", null, 0, 1, VariationPoint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getVariationPoint_BindingMode(), this.getBindingMode(), "bindingMode", null, 0, 1, VariationPoint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getVariationPoint_BindingTime(), this.getBindingTime(), "bindingTime", null, 0, 1, VariationPoint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getVariationPoint_BindingTrigger(), theEcorePackage.getEString(), "bindingTrigger", null, 0, 1, VariationPoint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getVariationPoint_Criteria(), theAnalysisPackage.getAbstractCriterion(), null, "criteria", null, 0, -1, VariationPoint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(openingEClass, Opening.class, "Opening", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getOpening_Condition(), theBasePackage.getEvaluator(), null, "condition", null, 0, 1, Opening.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(bindingEClass, Binding.class, "Binding", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getBinding_VariationPoint(), this.getVariationPoint(), null, "variationPoint", null, 0, 1, Binding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getBinding_Selected(), theAnalysisPackage.getAlternative(), null, "selected", null, 0, 1, Binding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getBinding_ParameterValues(), this.getParameterValue(), null, "parameterValues", null, 0, -1, Binding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getBinding_BoundBy(), theRolePackage.getAbstractActor(), null, "boundBy", null, 0, 1, Binding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getBinding_BoundOn(), theOccupancyPackage.getLocalDate(), "boundOn", null, 0, 1, Binding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getBinding_Rationale(), theEcorePackage.getEString(), "rationale", null, 0, 1, Binding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getBinding_Analysis(), theAnalysisPackage.getAnalysis(), null, "analysis", null, 0, 1, Binding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getBinding_RevisitTrigger(), theEcorePackage.getEString(), "revisitTrigger", null, 0, 1, Binding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getBinding_Supersedes(), this.getBinding(), null, "supersedes", null, 0, 1, Binding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(parameterValueEClass, ParameterValue.class, "ParameterValue", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getParameterValue_Parameter(), theAnalysisPackage.getParameter(), null, "parameter", null, 0, 1, ParameterValue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getParameterValue_Value(), theEcorePackage.getEString(), "value", null, 0, 1, ParameterValue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(embodimentEClass, Embodiment.class, "Embodiment", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getEmbodiment_Bindings(), this.getBinding(), null, "bindings", null, 0, -1, Embodiment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(explorationEClass, Exploration.class, "Exploration", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getExploration_Strategy(), this.getExplorationStrategy(), "strategy", null, 0, 1, Exploration.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getExploration_Region(), theOccupancyPackage.getRegion(), null, "region", null, 0, 1, Exploration.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getExploration_Budget(), theEcorePackage.getEString(), "budget", null, 0, 1, Exploration.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getExploration_Produced(), this.getEmbodiment(), null, "produced", null, 0, -1, Exploration.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(bindingModeEEnum, BindingMode.class, "BindingMode");
		addEEnumLiteral(bindingModeEEnum, BindingMode.NOW);
		addEEnumLiteral(bindingModeEEnum, BindingMode.ON_TRIGGER);
		addEEnumLiteral(bindingModeEEnum, BindingMode.BY_MEASUREMENT);

		initEEnum(bindingTimeEEnum, BindingTime.class, "BindingTime");
		addEEnumLiteral(bindingTimeEEnum, BindingTime.DESIGN);
		addEEnumLiteral(bindingTimeEEnum, BindingTime.BUILD);
		addEEnumLiteral(bindingTimeEEnum, BindingTime.DEPLOYMENT);
		addEEnumLiteral(bindingTimeEEnum, BindingTime.RUN);

		initEEnum(explorationStrategyEEnum, ExplorationStrategy.class, "ExplorationStrategy");
		addEEnumLiteral(explorationStrategyEEnum, ExplorationStrategy.EXHAUSTIVE);
		addEEnumLiteral(explorationStrategyEEnum, ExplorationStrategy.SAMPLE);
		addEEnumLiteral(explorationStrategyEEnum, ExplorationStrategy.SWEEP);
		addEEnumLiteral(explorationStrategyEEnum, ExplorationStrategy.ADAPTIVE);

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
			   "documentation", "Decision binding: what was chosen, by whom, on what grounds, and what is still open.\n\nA variation point is a decision to make: which database, which plan, build or buy. It has\nalternatives, and a binding commits to one of them. Bindings are contained in the element that the\ndecision is about, or in a design space, so \"why is it so?\" is a question to the element. An\narchitecture decision record in a folder of documents answers it too, until the system changes and\nthe document does not.\n\nA binding is a record. A decision that is made again is a new binding that supersedes the old one,\nand the old one stays with its reasons. When a new alternative turns up, there is no need to start\nover: the criteria and the judgments are there, and one alternative is added.\n\nAn alternative can open further variation points: a cloud provider opens the choice of a region,\nand running on premises does not. So a design space is a graph, and what there is to decide now\ndepends on what was chosen before.\n\nEmbodiments are different sets of bindings of one design space: the standard and the premium\nedition of a product, or two candidates that are compared before anybody commits.\n\nWho is responsible for a decision, who has to be asked, and who is told are roles of the variation\npoint. Whether it is open, tentative or bound is a stage of a lifecycle.",
			   "modelDirectory", "/org.nasdanika.sdk.runtime.models.core/src-gen",
			   "featureDelegation", "Dynamic",
			   "rootExtendsClass", "org.eclipse.emf.internal.cdo.CDOObjectImpl",
			   "complianceLevel", "25",
			   "suppressGenModelAnnotations", "false",
			   "copyrightFields", "false",
			   "operationReflection", "true",
			   "importOrganizing", "true",
			   "basePackage", "org.nasdanika.sdk.runtime.models.core.decision"
		   });
		addAnnotation
		  (variableElementEClass,
		   source,
		   new String[] {
			   "documentation", "*\nAn element with decisions: a system, a capability, a design space. The decisions, the analyses\nthey are based on, and what was chosen are kept with it."
		   });
		addAnnotation
		  (getVariableElement__GetCurrentBindings(),
		   source,
		   new String[] {
			   "documentation", "* The bindings that no other one supersedes.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.DecisionSupport.getCurrentBindings(this);"
		   });
		addAnnotation
		  (getVariableElement__GetOpenVariationPoints(),
		   source,
		   new String[] {
			   "documentation", "*\nWhat there is to decide now: the variation points without a current binding, of those that\nnothing opens and those that what was chosen has opened. One that only an alternative\nwhich was not chosen would open is not there, since nobody has to decide it.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.DecisionSupport.getOpenVariationPoints(this);"
		   });
		addAnnotation
		  (getVariableElement_VariationPoints(),
		   source,
		   new String[] {
			   "documentation", "* What there is to decide about this element, and what has been decided."
		   });
		addAnnotation
		  (getVariableElement_Bindings(),
		   source,
		   new String[] {
			   "documentation", "* What was chosen, and what had been chosen before."
		   });
		addAnnotation
		  (decisionSpaceEClass,
		   source,
		   new String[] {
			   "documentation", "* The decisions of an effort, with the criteria that they share, and the candidates that are explored."
		   });
		addAnnotation
		  (bindingModeEEnum,
		   source,
		   new String[] {
			   "documentation", "* How a decision can be made."
		   });
		addAnnotation
		  (bindingModeEEnum.getELiterals().get(0),
		   source,
		   new String[] {
			   "documentation", "* With what is known: there is no reason to wait."
		   });
		addAnnotation
		  (bindingModeEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", "* When something is known that is not known yet."
		   });
		addAnnotation
		  (bindingModeEEnum.getELiterals().get(2),
		   source,
		   new String[] {
			   "documentation", "* By trying: the alternatives are run and measured."
		   });
		addAnnotation
		  (bindingTimeEEnum,
		   source,
		   new String[] {
			   "documentation", "* When what was decided takes effect. When to decide is a decision too."
		   });
		addAnnotation
		  (bindingTimeEEnum.getELiterals().get(0),
		   source,
		   new String[] {
			   "documentation", "* In the design: another choice is another design."
		   });
		addAnnotation
		  (bindingTimeEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", "* When it is built, by a dependency or a flag."
		   });
		addAnnotation
		  (bindingTimeEEnum.getELiterals().get(2),
		   source,
		   new String[] {
			   "documentation", "* When it is deployed, by its configuration."
		   });
		addAnnotation
		  (bindingTimeEEnum.getELiterals().get(3),
		   source,
		   new String[] {
			   "documentation", "* While it runs: a request can be served one way and the next one another way."
		   });
		addAnnotation
		  (variationPointEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA decision to make: its name is what is decided, such as \"Database\", and its documentation is why\nthere is something to decide. Its roles are who is accountable, who has to be asked and who is told."
		   });
		addAnnotation
		  (getVariationPoint_Element(),
		   source,
		   new String[] {
			   "documentation", "* What the decision is about. A variation point in a file of its own names it there."
		   });
		addAnnotation
		  (getVariationPoint_BindingTrigger(),
		   source,
		   new String[] {
			   "documentation", "* What has to be known first, such as \"the results of the load test\"."
		   });
		addAnnotation
		  (getVariationPoint_Criteria(),
		   source,
		   new String[] {
			   "documentation", "* What to choose by. The criteria are kept in the design space, in an analysis or in a catalog."
		   });
		addAnnotation
		  (openingEClass,
		   source,
		   new String[] {
			   "documentation", "*\nIts source, an alternative, opens its target, a variation point: choosing the one raises the\nquestion of the other. Several alternatives, also of different variation points, can open one."
		   });
		addAnnotation
		  (getOpening_Condition(),
		   source,
		   new String[] {
			   "documentation", "* Whether it does, where that depends on parameters or on something outside. Unset is always."
		   });
		addAnnotation
		  (bindingEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA commitment to an alternative: an architecture decision record that is a part of what it is about.\nIts occupancies are where and when it holds, and its signatures are those of who approved it."
		   });
		addAnnotation
		  (getBinding_VariationPoint(),
		   source,
		   new String[] {
			   "documentation", "* What was decided."
		   });
		addAnnotation
		  (getBinding_Selected(),
		   source,
		   new String[] {
			   "documentation", "* What was chosen."
		   });
		addAnnotation
		  (getBinding_BoundBy(),
		   source,
		   new String[] {
			   "documentation", "* Who committed: a person, a board, an agent."
		   });
		addAnnotation
		  (getBinding_Rationale(),
		   source,
		   new String[] {
			   "documentation", "* Why. Markdown."
		   });
		addAnnotation
		  (getBinding_Analysis(),
		   source,
		   new String[] {
			   "documentation", "* The analysis it is based on. Unset is a decision without one, which is fine, and visible."
		   });
		addAnnotation
		  (getBinding_RevisitTrigger(),
		   source,
		   new String[] {
			   "documentation", "* When to decide again, such as \"a model that costs half as much\"."
		   });
		addAnnotation
		  (getBinding_Supersedes(),
		   source,
		   new String[] {
			   "documentation", "* The binding that this one takes the place of."
		   });
		addAnnotation
		  (embodimentEClass,
		   source,
		   new String[] {
			   "documentation", "*\nOne way through a design space: a binding for each of its variation points, or for some of them. The\nmembers of a product line are embodiments of one design space, and so are the candidates that an\nanalysis compares."
		   });
		addAnnotation
		  (explorationStrategyEEnum,
		   source,
		   new String[] {
			   "documentation", "* How candidates are found."
		   });
		addAnnotation
		  (explorationStrategyEEnum.getELiterals().get(0),
		   source,
		   new String[] {
			   "documentation", "* Every combination that is possible."
		   });
		addAnnotation
		  (explorationStrategyEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", "* Some of them, at random."
		   });
		addAnnotation
		  (explorationStrategyEEnum.getELiterals().get(2),
		   source,
		   new String[] {
			   "documentation", "* Along the values of parameters, step by step."
		   });
		addAnnotation
		  (explorationStrategyEEnum.getELiterals().get(3),
		   source,
		   new String[] {
			   "documentation", "* Where the results so far are good."
		   });
		addAnnotation
		  (explorationEClass,
		   source,
		   new String[] {
			   "documentation", "* Embodiments made by a program to be evaluated, as many as the budget allows."
		   });
		addAnnotation
		  (getExploration_Region(),
		   source,
		   new String[] {
			   "documentation", "* The part of the design space that is of interest: extents on criteria, such as cost up to 2000 a month."
		   });
		addAnnotation
		  (getExploration_Budget(),
		   source,
		   new String[] {
			   "documentation", "* When to stop: a number of runs, an amount, a time."
		   });
		addAnnotation
		  (getExploration_Produced(),
		   source,
		   new String[] {
			   "documentation", "* What came out. The embodiments are in the design space."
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

} //BindingPackageImpl
