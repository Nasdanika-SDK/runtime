/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;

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

import org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AlternativeCatalog;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisFactory;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparison;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Criterion;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionCatalog;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionGroup;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionReference;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.DirectWeight;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.EvidenceKind;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Judgment;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.NWiseComparison;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Narrative;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.PairwiseComparison;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Parameter;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Result;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.ResultEntry;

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
public class AnalysisPackageImpl extends EPackageImpl implements AnalysisPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass comparandEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass alternativeCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass alternativeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass parameterEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass criterionCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractCriterionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass criterionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass criterionGroupEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass criterionReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass judgmentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass directWeightEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass comparisonEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass pairwiseComparisonEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass nWiseComparisonEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass evaluationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass narrativeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass resultEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass resultEntryEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass analysisEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum evidenceKindEEnum = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private AnalysisPackageImpl() {
		super(eNS_URI, AnalysisFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link AnalysisPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static AnalysisPackage init() {
		if (isInited) return (AnalysisPackage)EPackage.Registry.INSTANCE.getEPackage(AnalysisPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredAnalysisPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		AnalysisPackageImpl theAnalysisPackage = registeredAnalysisPackage instanceof AnalysisPackageImpl ? (AnalysisPackageImpl)registeredAnalysisPackage : new AnalysisPackageImpl();

		isInited = true;

		// Initialize simple dependencies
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
		theAnalysisPackage.createPackageContents();

		// Initialize created meta-data
		theAnalysisPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theAnalysisPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(AnalysisPackage.eNS_URI, theAnalysisPackage);
		return theAnalysisPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getComparand() {
		return comparandEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAlternativeCatalog() {
		return alternativeCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAlternativeCatalog_Alternatives() {
		return (EReference)alternativeCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAlternative() {
		return alternativeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAlternative_Catalog() {
		return (EReference)alternativeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAlternative_Represents() {
		return (EReference)alternativeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAlternative_Parameters() {
		return (EReference)alternativeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getParameter() {
		return parameterEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getParameter_Type() {
		return (EAttribute)parameterEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getParameter_DefaultValue() {
		return (EAttribute)parameterEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCriterionCatalog() {
		return criterionCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCriterionCatalog_Criteria() {
		return (EReference)criterionCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractCriterion() {
		return abstractCriterionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractCriterion_Catalog() {
		return (EReference)abstractCriterionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCriterion() {
		return criterionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCriterion_Method() {
		return (EAttribute)criterionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCriterion_InfluencedBy() {
		return (EReference)criterionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCriterionGroup() {
		return criterionGroupEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCriterionReference() {
		return criterionReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCriterionReference_Target() {
		return (EReference)criterionReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getJudgment() {
		return judgmentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getJudgment_Expert() {
		return (EReference)judgmentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getJudgment_Date() {
		return (EAttribute)judgmentEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getJudgment_Confidence() {
		return (EAttribute)judgmentEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getJudgment_Rationale() {
		return (EAttribute)judgmentEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getJudgment_Overrides() {
		return (EReference)judgmentEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDirectWeight() {
		return directWeightEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDirectWeight_Criterion() {
		return (EReference)directWeightEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getDirectWeight_Weight() {
		return (EAttribute)directWeightEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getComparison() {
		return comparisonEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getComparison_Context() {
		return (EReference)comparisonEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPairwiseComparison() {
		return pairwiseComparisonEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPairwiseComparison_First() {
		return (EReference)pairwiseComparisonEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPairwiseComparison_Second() {
		return (EReference)pairwiseComparisonEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPairwiseComparison_Value() {
		return (EAttribute)pairwiseComparisonEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getNWiseComparison() {
		return nWiseComparisonEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getNWiseComparison_Items() {
		return (EReference)nWiseComparisonEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getNWiseComparison_Best() {
		return (EReference)nWiseComparisonEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getNWiseComparison_Worst() {
		return (EReference)nWiseComparisonEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getEvaluation() {
		return evaluationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEvaluation_Evaluated() {
		return (EReference)evaluationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEvaluation_Criterion() {
		return (EReference)evaluationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getEvaluation_Kind() {
		return (EAttribute)evaluationEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getEvaluation_Value() {
		return (EAttribute)evaluationEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEvaluation_Evidence() {
		return (EReference)evaluationEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getNarrative() {
		return narrativeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getNarrative_Elicited() {
		return (EReference)narrativeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getResult() {
		return resultEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getResult_Computed() {
		return (EAttribute)resultEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getResult_Basis() {
		return (EReference)resultEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getResult_Converged() {
		return (EAttribute)resultEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getResult_Entries() {
		return (EReference)resultEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getResultEntry() {
		return resultEntryEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getResultEntry_Comparand() {
		return (EReference)resultEntryEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getResultEntry_Criterion() {
		return (EReference)resultEntryEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getResultEntry_Value() {
		return (EAttribute)resultEntryEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAnalysis() {
		return analysisEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAnalysis_Question() {
		return (EAttribute)analysisEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAnalysis_Method() {
		return (EAttribute)analysisEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAnalysis_Comparands() {
		return (EReference)analysisEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAnalysis_Judgments() {
		return (EReference)analysisEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAnalysis_Results() {
		return (EReference)analysisEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getAnalysis__GetCurrentJudgments() {
		return analysisEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getEvidenceKind() {
		return evidenceKindEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AnalysisFactory getAnalysisFactory() {
		return (AnalysisFactory)getEFactoryInstance();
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
		comparandEClass = createEClass(COMPARAND);

		alternativeCatalogEClass = createEClass(ALTERNATIVE_CATALOG);
		createEReference(alternativeCatalogEClass, ALTERNATIVE_CATALOG__ALTERNATIVES);

		alternativeEClass = createEClass(ALTERNATIVE);
		createEReference(alternativeEClass, ALTERNATIVE__CATALOG);
		createEReference(alternativeEClass, ALTERNATIVE__REPRESENTS);
		createEReference(alternativeEClass, ALTERNATIVE__PARAMETERS);

		parameterEClass = createEClass(PARAMETER);
		createEAttribute(parameterEClass, PARAMETER__TYPE);
		createEAttribute(parameterEClass, PARAMETER__DEFAULT_VALUE);

		criterionCatalogEClass = createEClass(CRITERION_CATALOG);
		createEReference(criterionCatalogEClass, CRITERION_CATALOG__CRITERIA);

		abstractCriterionEClass = createEClass(ABSTRACT_CRITERION);
		createEReference(abstractCriterionEClass, ABSTRACT_CRITERION__CATALOG);

		criterionEClass = createEClass(CRITERION);
		createEAttribute(criterionEClass, CRITERION__METHOD);
		createEReference(criterionEClass, CRITERION__INFLUENCED_BY);

		criterionGroupEClass = createEClass(CRITERION_GROUP);

		criterionReferenceEClass = createEClass(CRITERION_REFERENCE);
		createEReference(criterionReferenceEClass, CRITERION_REFERENCE__TARGET);

		judgmentEClass = createEClass(JUDGMENT);
		createEReference(judgmentEClass, JUDGMENT__EXPERT);
		createEAttribute(judgmentEClass, JUDGMENT__DATE);
		createEAttribute(judgmentEClass, JUDGMENT__CONFIDENCE);
		createEAttribute(judgmentEClass, JUDGMENT__RATIONALE);
		createEReference(judgmentEClass, JUDGMENT__OVERRIDES);

		directWeightEClass = createEClass(DIRECT_WEIGHT);
		createEReference(directWeightEClass, DIRECT_WEIGHT__CRITERION);
		createEAttribute(directWeightEClass, DIRECT_WEIGHT__WEIGHT);

		comparisonEClass = createEClass(COMPARISON);
		createEReference(comparisonEClass, COMPARISON__CONTEXT);

		pairwiseComparisonEClass = createEClass(PAIRWISE_COMPARISON);
		createEReference(pairwiseComparisonEClass, PAIRWISE_COMPARISON__FIRST);
		createEReference(pairwiseComparisonEClass, PAIRWISE_COMPARISON__SECOND);
		createEAttribute(pairwiseComparisonEClass, PAIRWISE_COMPARISON__VALUE);

		nWiseComparisonEClass = createEClass(NWISE_COMPARISON);
		createEReference(nWiseComparisonEClass, NWISE_COMPARISON__ITEMS);
		createEReference(nWiseComparisonEClass, NWISE_COMPARISON__BEST);
		createEReference(nWiseComparisonEClass, NWISE_COMPARISON__WORST);

		evaluationEClass = createEClass(EVALUATION);
		createEReference(evaluationEClass, EVALUATION__EVALUATED);
		createEReference(evaluationEClass, EVALUATION__CRITERION);
		createEAttribute(evaluationEClass, EVALUATION__KIND);
		createEAttribute(evaluationEClass, EVALUATION__VALUE);
		createEReference(evaluationEClass, EVALUATION__EVIDENCE);

		narrativeEClass = createEClass(NARRATIVE);
		createEReference(narrativeEClass, NARRATIVE__ELICITED);

		resultEClass = createEClass(RESULT);
		createEAttribute(resultEClass, RESULT__COMPUTED);
		createEReference(resultEClass, RESULT__BASIS);
		createEAttribute(resultEClass, RESULT__CONVERGED);
		createEReference(resultEClass, RESULT__ENTRIES);

		resultEntryEClass = createEClass(RESULT_ENTRY);
		createEReference(resultEntryEClass, RESULT_ENTRY__COMPARAND);
		createEReference(resultEntryEClass, RESULT_ENTRY__CRITERION);
		createEAttribute(resultEntryEClass, RESULT_ENTRY__VALUE);

		analysisEClass = createEClass(ANALYSIS);
		createEAttribute(analysisEClass, ANALYSIS__QUESTION);
		createEAttribute(analysisEClass, ANALYSIS__METHOD);
		createEReference(analysisEClass, ANALYSIS__COMPARANDS);
		createEReference(analysisEClass, ANALYSIS__JUDGMENTS);
		createEReference(analysisEClass, ANALYSIS__RESULTS);
		createEOperation(analysisEClass, ANALYSIS___GET_CURRENT_JUDGMENTS);

		// Create enums
		evidenceKindEEnum = createEEnum(EVIDENCE_KIND);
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
		RelatedPackage theRelatedPackage = (RelatedPackage)EPackage.Registry.INSTANCE.getEPackage(RelatedPackage.eNS_URI);
		OccupancyPackage theOccupancyPackage = (OccupancyPackage)EPackage.Registry.INSTANCE.getEPackage(OccupancyPackage.eNS_URI);
		LifecyclePackage theLifecyclePackage = (LifecyclePackage)EPackage.Registry.INSTANCE.getEPackage(LifecyclePackage.eNS_URI);
		RolePackage theRolePackage = (RolePackage)EPackage.Registry.INSTANCE.getEPackage(RolePackage.eNS_URI);
		WorkPackage theWorkPackage = (WorkPackage)EPackage.Registry.INSTANCE.getEPackage(WorkPackage.eNS_URI);
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		comparandEClass.getESuperTypes().add(theBasePackage.getStringIdentity());
		alternativeCatalogEClass.getESuperTypes().add(theBasePackage.getStringIdentity());
		alternativeEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		alternativeEClass.getESuperTypes().add(this.getComparand());
		alternativeEClass.getESuperTypes().add(theKindPackage.getKinded());
		alternativeEClass.getESuperTypes().add(theRelatedPackage.getRelated());
		alternativeEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		alternativeEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		alternativeEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		alternativeEClass.getESuperTypes().add(theWorkPackage.getWorkable());
		parameterEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		criterionCatalogEClass.getESuperTypes().add(theBasePackage.getStringIdentity());
		abstractCriterionEClass.getESuperTypes().add(theOccupancyPackage.getAbstractDimension());
		abstractCriterionEClass.getESuperTypes().add(this.getComparand());
		criterionEClass.getESuperTypes().add(this.getAbstractCriterion());
		criterionEClass.getESuperTypes().add(theOccupancyPackage.getDimension());
		criterionEClass.getESuperTypes().add(this.getCriterionCatalog());
		criterionEClass.getESuperTypes().add(theKindPackage.getKinded());
		criterionEClass.getESuperTypes().add(theRelatedPackage.getRelated());
		criterionEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		criterionEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		criterionEClass.getESuperTypes().add(theWorkPackage.getWorkable());
		criterionGroupEClass.getESuperTypes().add(this.getAbstractCriterion());
		criterionGroupEClass.getESuperTypes().add(this.getCriterionCatalog());
		criterionReferenceEClass.getESuperTypes().add(this.getAbstractCriterion());
		judgmentEClass.getESuperTypes().add(theBasePackage.getModelElement());
		judgmentEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		judgmentEClass.getESuperTypes().add(theWorkPackage.getWorkable());
		directWeightEClass.getESuperTypes().add(this.getJudgment());
		comparisonEClass.getESuperTypes().add(this.getJudgment());
		pairwiseComparisonEClass.getESuperTypes().add(this.getComparison());
		nWiseComparisonEClass.getESuperTypes().add(this.getComparison());
		evaluationEClass.getESuperTypes().add(this.getJudgment());
		narrativeEClass.getESuperTypes().add(this.getJudgment());
		resultEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		resultEClass.getESuperTypes().add(theBasePackage.getAttributed());
		resultEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		analysisEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		analysisEClass.getESuperTypes().add(this.getAlternativeCatalog());
		analysisEClass.getESuperTypes().add(this.getCriterionCatalog());
		analysisEClass.getESuperTypes().add(theBasePackage.getAttributed());
		analysisEClass.getESuperTypes().add(theKindPackage.getKinded());
		analysisEClass.getESuperTypes().add(theRelatedPackage.getRelated());
		analysisEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		analysisEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		analysisEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		analysisEClass.getESuperTypes().add(theWorkPackage.getWorkable());

		// Initialize classes, features, and operations; add parameters
		initEClass(comparandEClass, Comparand.class, "Comparand", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(alternativeCatalogEClass, AlternativeCatalog.class, "AlternativeCatalog", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAlternativeCatalog_Alternatives(), this.getAlternative(), this.getAlternative_Catalog(), "alternatives", null, 0, -1, AlternativeCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(alternativeEClass, Alternative.class, "Alternative", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAlternative_Catalog(), this.getAlternativeCatalog(), this.getAlternativeCatalog_Alternatives(), "catalog", null, 0, 1, Alternative.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAlternative_Represents(), theEcorePackage.getEObject(), null, "represents", null, 0, 1, Alternative.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAlternative_Parameters(), this.getParameter(), null, "parameters", null, 0, -1, Alternative.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(parameterEClass, Parameter.class, "Parameter", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getParameter_Type(), theEcorePackage.getEString(), "type", null, 0, 1, Parameter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getParameter_DefaultValue(), theEcorePackage.getEString(), "defaultValue", null, 0, 1, Parameter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(criterionCatalogEClass, CriterionCatalog.class, "CriterionCatalog", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCriterionCatalog_Criteria(), this.getAbstractCriterion(), this.getAbstractCriterion_Catalog(), "criteria", null, 0, -1, CriterionCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractCriterionEClass, AbstractCriterion.class, "AbstractCriterion", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAbstractCriterion_Catalog(), this.getCriterionCatalog(), this.getCriterionCatalog_Criteria(), "catalog", null, 0, 1, AbstractCriterion.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(criterionEClass, Criterion.class, "Criterion", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getCriterion_Method(), theEcorePackage.getEString(), "method", null, 0, 1, Criterion.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCriterion_InfluencedBy(), this.getAbstractCriterion(), null, "influencedBy", null, 0, -1, Criterion.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(criterionGroupEClass, CriterionGroup.class, "CriterionGroup", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(criterionReferenceEClass, CriterionReference.class, "CriterionReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCriterionReference_Target(), this.getAbstractCriterion(), null, "target", null, 0, 1, CriterionReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(judgmentEClass, Judgment.class, "Judgment", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getJudgment_Expert(), theRolePackage.getAbstractActor(), null, "expert", null, 0, 1, Judgment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getJudgment_Date(), theOccupancyPackage.getLocalDate(), "date", null, 0, 1, Judgment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getJudgment_Confidence(), theEcorePackage.getEDoubleObject(), "confidence", null, 0, 1, Judgment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getJudgment_Rationale(), theEcorePackage.getEString(), "rationale", null, 0, 1, Judgment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getJudgment_Overrides(), this.getJudgment(), null, "overrides", null, 0, 1, Judgment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(directWeightEClass, DirectWeight.class, "DirectWeight", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getDirectWeight_Criterion(), this.getAbstractCriterion(), null, "criterion", null, 0, 1, DirectWeight.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getDirectWeight_Weight(), theEcorePackage.getEDouble(), "weight", null, 0, 1, DirectWeight.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(comparisonEClass, Comparison.class, "Comparison", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getComparison_Context(), this.getAbstractCriterion(), null, "context", null, 0, 1, Comparison.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(pairwiseComparisonEClass, PairwiseComparison.class, "PairwiseComparison", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getPairwiseComparison_First(), this.getComparand(), null, "first", null, 0, 1, PairwiseComparison.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPairwiseComparison_Second(), this.getComparand(), null, "second", null, 0, 1, PairwiseComparison.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPairwiseComparison_Value(), theEcorePackage.getEDouble(), "value", null, 0, 1, PairwiseComparison.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(nWiseComparisonEClass, NWiseComparison.class, "NWiseComparison", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getNWiseComparison_Items(), this.getComparand(), null, "items", null, 0, -1, NWiseComparison.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getNWiseComparison_Best(), this.getComparand(), null, "best", null, 0, 1, NWiseComparison.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getNWiseComparison_Worst(), this.getComparand(), null, "worst", null, 0, 1, NWiseComparison.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(evaluationEClass, Evaluation.class, "Evaluation", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getEvaluation_Evaluated(), this.getComparand(), null, "evaluated", null, 0, 1, Evaluation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getEvaluation_Criterion(), this.getAbstractCriterion(), null, "criterion", null, 0, 1, Evaluation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEvaluation_Kind(), this.getEvidenceKind(), "kind", null, 0, 1, Evaluation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEvaluation_Value(), theEcorePackage.getEString(), "value", null, 0, 1, Evaluation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getEvaluation_Evidence(), theEcorePackage.getEObject(), null, "evidence", null, 0, -1, Evaluation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(narrativeEClass, Narrative.class, "Narrative", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getNarrative_Elicited(), this.getJudgment(), null, "elicited", null, 0, -1, Narrative.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(resultEClass, Result.class, "Result", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getResult_Computed(), theEcorePackage.getEDate(), "computed", null, 0, 1, Result.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getResult_Basis(), this.getJudgment(), null, "basis", null, 0, -1, Result.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResult_Converged(), theEcorePackage.getEBoolean(), "converged", "true", 0, 1, Result.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getResult_Entries(), this.getResultEntry(), null, "entries", null, 0, -1, Result.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(resultEntryEClass, ResultEntry.class, "ResultEntry", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getResultEntry_Comparand(), this.getComparand(), null, "comparand", null, 0, 1, ResultEntry.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getResultEntry_Criterion(), this.getAbstractCriterion(), null, "criterion", null, 0, 1, ResultEntry.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResultEntry_Value(), theEcorePackage.getEString(), "value", null, 0, 1, ResultEntry.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(analysisEClass, Analysis.class, "Analysis", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAnalysis_Question(), theEcorePackage.getEString(), "question", null, 0, 1, Analysis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAnalysis_Method(), theEcorePackage.getEString(), "method", null, 0, 1, Analysis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAnalysis_Comparands(), this.getComparand(), null, "comparands", null, 0, -1, Analysis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAnalysis_Judgments(), this.getJudgment(), null, "judgments", null, 0, -1, Analysis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAnalysis_Results(), this.getResult(), null, "results", null, 0, -1, Analysis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getAnalysis__GetCurrentJudgments(), this.getJudgment(), "getCurrentJudgments", 0, -1, !IS_UNIQUE, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(evidenceKindEEnum, EvidenceKind.class, "EvidenceKind");
		addEEnumLiteral(evidenceKindEEnum, EvidenceKind.JUDGED);
		addEEnumLiteral(evidenceKindEEnum, EvidenceKind.MEASURED);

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
			   "documentation", "Decision analysis: which of these is better, by what, according to whom.\n\nAn analysis has a question, alternatives, criteria, and judgments of people, agents and\nmeasurements about how the alternatives do by the criteria. The judgments are the record: each is\ndated, has somebody who made it, and can be signed. Who disagrees makes another one, and none is\nerased. A result is computed from them, and can be computed again when one is added.\n\nA single number for each alternative is rarely the point. A result says how each does by each\ncriterion, which is few enough numbers for people to decide, and it does not decide for them.\n\nAn analysis does not commit anybody. The binding model, which is built on this one, says what was\nchosen, by whom, and on which analysis.\n\nWhat the other models do:\n  - Occupancy: a criterion is a dimension, with a unit or with named positions, so a region of the\n    design space, such as \"less than 2000 dollars a month and answers within two seconds\", is a\n    region of the occupancy model.\n  - Role: who judges, who runs the analysis and who owns the decision are roles. A role on a\n    criterion, and not on the analysis, is for an expert who judges by that criterion only.\n  - IAM: who sees which judgments. Experts who judge without seeing each other\'s judgments, as in\n    the Delphi method, are a matter of access.\n  - Lifecycle and work: where the analysis is, and what there is to do on it. Deciding is work.\n  - Requirement: a criterion can come from the concern of a stakeholder, by a derivation.\n\nMethods that compute results are not here. A method is a name, resolved by what computes.",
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
		  (comparandEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething that can be judged by criteria and compared: an alternative, a criterion, whose weight\nis a comparison with others, and any element of another model that takes this aspect."
		   });
		addAnnotation
		  (alternativeCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "* Alternatives kept together: those of an analysis, or those of a variation point."
		   });
		addAnnotation
		  (alternativeEClass,
		   source,
		   new String[] {
			   "documentation", "*\nOne of the things to choose from. It can be described here, as three restaurants would be, or\nstand for an element that is described somewhere else, such as a product or a team."
		   });
		addAnnotation
		  (getAlternative_Catalog(),
		   source,
		   new String[] {
			   "documentation", "* What the alternative is one of. An alternative in a file of its own names it there."
		   });
		addAnnotation
		  (getAlternative_Represents(),
		   source,
		   new String[] {
			   "documentation", "* The element this alternative stands for, if there is one."
		   });
		addAnnotation
		  (getAlternative_Parameters(),
		   source,
		   new String[] {
			   "documentation", "* What is still open if this is chosen: the size of a cluster, a temperature. With parameters, one alternative is a family of them."
		   });
		addAnnotation
		  (getParameter_Type(),
		   source,
		   new String[] {
			   "documentation", "* What the values are: \"integer\", \"a region of the provider\"."
		   });
		addAnnotation
		  (criterionCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "* Criteria kept together: those of an analysis, of a design space, or under another criterion."
		   });
		addAnnotation
		  (abstractCriterionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a list of criteria holds: a criterion, a group, or a reference to either. A criterion is a\ndimension that alternatives are placed on."
		   });
		addAnnotation
		  (getAbstractCriterion_Catalog(),
		   source,
		   new String[] {
			   "documentation", "* What holds this criterion. A criterion in a file of its own names it there."
		   });
		addAnnotation
		  (criterionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat to judge by: cost, latency, how hard it is to leave. A criterion can be made of others, and\nthen a judgment about it follows from those about them.\n\nIt has no weight. A weight is somebody\'s judgment too, so who thinks that cost matters twice as\nmuch as latency, and since when, is a part of the record."
		   });
		addAnnotation
		  (getCriterion_Method(),
		   source,
		   new String[] {
			   "documentation", "*\nHow judgments by the criteria under this one are put together: \"wsm\" for a weighted sum,\n\"ahp-eigenvalue\". Unset is as the criterion above, or the analysis, says."
		   });
		addAnnotation
		  (getCriterion_InfluencedBy(),
		   source,
		   new String[] {
			   "documentation", "*\nCriteria outside this hierarchy that have an effect on this one. They can make a circle, which\nfew methods can compute."
		   });
		addAnnotation
		  (criterionGroupEClass,
		   source,
		   new String[] {
			   "documentation", "* Criteria published together, such as those that an organization selects vendors by. It is not a criterion itself."
		   });
		addAnnotation
		  (criterionReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA criterion or a group that is defined somewhere else, used here. Judgments about its weight can\nbe about the reference, so that the same criterion weighs differently in two analyses."
		   });
		addAnnotation
		  (judgmentEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat somebody says, on the record. It is not changed afterwards: who changes their mind, or\noverrules another, makes a new judgment that overrides the old one, and the old one stays."
		   });
		addAnnotation
		  (getJudgment_Expert(),
		   source,
		   new String[] {
			   "documentation", "* Who says so: a person, a team, an agent."
		   });
		addAnnotation
		  (getJudgment_Confidence(),
		   source,
		   new String[] {
			   "documentation", "* How sure they are, from 0 to 1. Unset means that nobody has asked."
		   });
		addAnnotation
		  (getJudgment_Rationale(),
		   source,
		   new String[] {
			   "documentation", "* Why. Markdown."
		   });
		addAnnotation
		  (getJudgment_Overrides(),
		   source,
		   new String[] {
			   "documentation", "* The judgment that this one takes the place of."
		   });
		addAnnotation
		  (directWeightEClass,
		   source,
		   new String[] {
			   "documentation", "* The weight of a criterion next to its siblings, said directly. The simplest way to have weights."
		   });
		addAnnotation
		  (comparisonEClass,
		   source,
		   new String[] {
			   "documentation", "* Things compared with each other, and not with a scale."
		   });
		addAnnotation
		  (getComparison_Context(),
		   source,
		   new String[] {
			   "documentation", "* By which criterion. For criteria compared with each other, the one they are under, and unset at the top."
		   });
		addAnnotation
		  (pairwiseComparisonEClass,
		   source,
		   new String[] {
			   "documentation", "*\nHow many times better one is than the other, or how many times more it matters: 3 is three times.\nThat the second is a third of the first follows, and is not said again."
		   });
		addAnnotation
		  (nWiseComparisonEClass,
		   source,
		   new String[] {
			   "documentation", "* The best and the worst of several. People find it easier than a number for every pair."
		   });
		addAnnotation
		  (evidenceKindEEnum,
		   source,
		   new String[] {
			   "documentation", "* What an evaluation is based on."
		   });
		addAnnotation
		  (evidenceKindEEnum.getELiterals().get(0),
		   source,
		   new String[] {
			   "documentation", "* What somebody thinks."
		   });
		addAnnotation
		  (evidenceKindEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", "* What came out when it was run: an evaluation of a model, a load test, a bill."
		   });
		addAnnotation
		  (evaluationEClass,
		   source,
		   new String[] {
			   "documentation", "* How something does by a criterion."
		   });
		addAnnotation
		  (getEvaluation_Value(),
		   source,
		   new String[] {
			   "documentation", "* The value, in the unit of the criterion or as the id of one of its positions."
		   });
		addAnnotation
		  (getEvaluation_Evidence(),
		   source,
		   new String[] {
			   "documentation", "* What it is based on, where that is in a model. A report that is kept elsewhere is among the documents."
		   });
		addAnnotation
		  (narrativeEClass,
		   source,
		   new String[] {
			   "documentation", "*\nAn opinion in words, and the judgments that somebody, or a language model, found in it. The words\nare its documentation. What they do not say is not in the judgments, and is not made up."
		   });
		addAnnotation
		  (resultEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a method made of the judgments. It is a record too: an analysis with more judgments gets\nanother result, and the old one says what was known before. Its attributes are what the method has\nto say about itself, such as a consistency ratio or the number of iterations."
		   });
		addAnnotation
		  (getResult_Basis(),
		   source,
		   new String[] {
			   "documentation", "* The judgments it was computed from. Empty means those that nothing had overridden by then."
		   });
		addAnnotation
		  (getResult_Converged(),
		   source,
		   new String[] {
			   "documentation", "* Whether the method came to an end. If not, the values are where it stopped."
		   });
		addAnnotation
		  (resultEntryEClass,
		   source,
		   new String[] {
			   "documentation", "* How one of the alternatives does by one of the criteria, or altogether if no criterion is named."
		   });
		addAnnotation
		  (analysisEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA question, what there is to choose from, what to choose by, and what everybody said. Its\nattributes are the configuration of its method."
		   });
		addAnnotation
		  (getAnalysis__GetCurrentJudgments(),
		   source,
		   new String[] {
			   "documentation", "* The judgments that nothing overrides, with those found in narratives.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.DecisionSupport.getCurrentJudgments(this);"
		   });
		addAnnotation
		  (getAnalysis_Question(),
		   source,
		   new String[] {
			   "documentation", "* What is to be decided."
		   });
		addAnnotation
		  (getAnalysis_Method(),
		   source,
		   new String[] {
			   "documentation", "* The method to use where a criterion does not say otherwise. Unset is a weighted sum."
		   });
		addAnnotation
		  (getAnalysis_Comparands(),
		   source,
		   new String[] {
			   "documentation", "* What is compared, if that is not only the alternatives of this analysis: those of a variation point, embodiments, elements of other models."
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

} //AnalysisPackageImpl
