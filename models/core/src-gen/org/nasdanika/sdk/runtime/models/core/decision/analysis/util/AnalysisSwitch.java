/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.nasdanika.sdk.runtime.models.core.base.Attributed;
import org.nasdanika.sdk.runtime.models.core.base.Documented;
import org.nasdanika.sdk.runtime.models.core.base.Marked;
import org.nasdanika.sdk.runtime.models.core.base.ModelElement;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.base.NamedElement;
import org.nasdanika.sdk.runtime.models.core.base.Referrable;
import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.*;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage
 * @generated
 */
public class AnalysisSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static AnalysisPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AnalysisSwitch() {
		if (modelPackage == null) {
			modelPackage = AnalysisPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case AnalysisPackage.COMPARAND: {
				Comparand comparand = (Comparand)theEObject;
				T result = caseComparand(comparand);
				if (result == null) result = caseStringIdentity(comparand);
				if (result == null) result = caseReferrable(comparand);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.ALTERNATIVE_CATALOG: {
				AlternativeCatalog alternativeCatalog = (AlternativeCatalog)theEObject;
				T result = caseAlternativeCatalog(alternativeCatalog);
				if (result == null) result = caseStringIdentity(alternativeCatalog);
				if (result == null) result = caseReferrable(alternativeCatalog);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.ALTERNATIVE: {
				Alternative alternative = (Alternative)theEObject;
				T result = caseAlternative(alternative);
				if (result == null) result = caseNamedElement(alternative);
				if (result == null) result = caseComparand(alternative);
				if (result == null) result = caseKinded(alternative);
				if (result == null) result = caseRelated(alternative);
				if (result == null) result = caseSituated(alternative);
				if (result == null) result = caseStaged(alternative);
				if (result == null) result = caseUndergoer(alternative);
				if (result == null) result = caseWorkable(alternative);
				if (result == null) result = caseModelElement(alternative);
				if (result == null) result = caseNamed(alternative);
				if (result == null) result = caseSealedElement(alternative);
				if (result == null) result = caseStringIdentity(alternative);
				if (result == null) result = caseDocumented(alternative);
				if (result == null) result = caseMarked(alternative);
				if (result == null) result = caseAccessControlled(alternative);
				if (result == null) result = caseReferrable(alternative);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.PARAMETER: {
				Parameter parameter = (Parameter)theEObject;
				T result = caseParameter(parameter);
				if (result == null) result = caseNamedElement(parameter);
				if (result == null) result = caseModelElement(parameter);
				if (result == null) result = caseNamed(parameter);
				if (result == null) result = caseStringIdentity(parameter);
				if (result == null) result = caseDocumented(parameter);
				if (result == null) result = caseMarked(parameter);
				if (result == null) result = caseReferrable(parameter);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.CRITERION_CATALOG: {
				CriterionCatalog criterionCatalog = (CriterionCatalog)theEObject;
				T result = caseCriterionCatalog(criterionCatalog);
				if (result == null) result = caseStringIdentity(criterionCatalog);
				if (result == null) result = caseReferrable(criterionCatalog);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.ABSTRACT_CRITERION: {
				AbstractCriterion abstractCriterion = (AbstractCriterion)theEObject;
				T result = caseAbstractCriterion(abstractCriterion);
				if (result == null) result = caseAbstractDimension(abstractCriterion);
				if (result == null) result = caseComparand(abstractCriterion);
				if (result == null) result = caseNamedElement(abstractCriterion);
				if (result == null) result = caseModelElement(abstractCriterion);
				if (result == null) result = caseNamed(abstractCriterion);
				if (result == null) result = caseStringIdentity(abstractCriterion);
				if (result == null) result = caseDocumented(abstractCriterion);
				if (result == null) result = caseMarked(abstractCriterion);
				if (result == null) result = caseReferrable(abstractCriterion);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.CRITERION: {
				Criterion criterion = (Criterion)theEObject;
				T result = caseCriterion(criterion);
				if (result == null) result = caseAbstractCriterion(criterion);
				if (result == null) result = caseDimension(criterion);
				if (result == null) result = caseCriterionCatalog(criterion);
				if (result == null) result = caseKinded(criterion);
				if (result == null) result = caseRelated(criterion);
				if (result == null) result = caseStaged(criterion);
				if (result == null) result = caseUndergoer(criterion);
				if (result == null) result = caseWorkable(criterion);
				if (result == null) result = caseAbstractDimension(criterion);
				if (result == null) result = caseComparand(criterion);
				if (result == null) result = caseSealedElement(criterion);
				if (result == null) result = caseNamedElement(criterion);
				if (result == null) result = caseAccessControlled(criterion);
				if (result == null) result = caseModelElement(criterion);
				if (result == null) result = caseNamed(criterion);
				if (result == null) result = caseStringIdentity(criterion);
				if (result == null) result = caseDocumented(criterion);
				if (result == null) result = caseMarked(criterion);
				if (result == null) result = caseReferrable(criterion);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.CRITERION_GROUP: {
				CriterionGroup criterionGroup = (CriterionGroup)theEObject;
				T result = caseCriterionGroup(criterionGroup);
				if (result == null) result = caseAbstractCriterion(criterionGroup);
				if (result == null) result = caseCriterionCatalog(criterionGroup);
				if (result == null) result = caseAbstractDimension(criterionGroup);
				if (result == null) result = caseComparand(criterionGroup);
				if (result == null) result = caseNamedElement(criterionGroup);
				if (result == null) result = caseModelElement(criterionGroup);
				if (result == null) result = caseNamed(criterionGroup);
				if (result == null) result = caseStringIdentity(criterionGroup);
				if (result == null) result = caseDocumented(criterionGroup);
				if (result == null) result = caseMarked(criterionGroup);
				if (result == null) result = caseReferrable(criterionGroup);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.CRITERION_REFERENCE: {
				CriterionReference criterionReference = (CriterionReference)theEObject;
				T result = caseCriterionReference(criterionReference);
				if (result == null) result = caseAbstractCriterion(criterionReference);
				if (result == null) result = caseAbstractDimension(criterionReference);
				if (result == null) result = caseComparand(criterionReference);
				if (result == null) result = caseNamedElement(criterionReference);
				if (result == null) result = caseModelElement(criterionReference);
				if (result == null) result = caseNamed(criterionReference);
				if (result == null) result = caseStringIdentity(criterionReference);
				if (result == null) result = caseDocumented(criterionReference);
				if (result == null) result = caseMarked(criterionReference);
				if (result == null) result = caseReferrable(criterionReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.JUDGMENT: {
				Judgment judgment = (Judgment)theEObject;
				T result = caseJudgment(judgment);
				if (result == null) result = caseModelElement(judgment);
				if (result == null) result = caseStaged(judgment);
				if (result == null) result = caseWorkable(judgment);
				if (result == null) result = caseStringIdentity(judgment);
				if (result == null) result = caseDocumented(judgment);
				if (result == null) result = caseMarked(judgment);
				if (result == null) result = caseSealedElement(judgment);
				if (result == null) result = caseReferrable(judgment);
				if (result == null) result = caseAccessControlled(judgment);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.DIRECT_WEIGHT: {
				DirectWeight directWeight = (DirectWeight)theEObject;
				T result = caseDirectWeight(directWeight);
				if (result == null) result = caseJudgment(directWeight);
				if (result == null) result = caseModelElement(directWeight);
				if (result == null) result = caseStaged(directWeight);
				if (result == null) result = caseWorkable(directWeight);
				if (result == null) result = caseStringIdentity(directWeight);
				if (result == null) result = caseDocumented(directWeight);
				if (result == null) result = caseMarked(directWeight);
				if (result == null) result = caseSealedElement(directWeight);
				if (result == null) result = caseReferrable(directWeight);
				if (result == null) result = caseAccessControlled(directWeight);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.COMPARISON: {
				Comparison comparison = (Comparison)theEObject;
				T result = caseComparison(comparison);
				if (result == null) result = caseJudgment(comparison);
				if (result == null) result = caseModelElement(comparison);
				if (result == null) result = caseStaged(comparison);
				if (result == null) result = caseWorkable(comparison);
				if (result == null) result = caseStringIdentity(comparison);
				if (result == null) result = caseDocumented(comparison);
				if (result == null) result = caseMarked(comparison);
				if (result == null) result = caseSealedElement(comparison);
				if (result == null) result = caseReferrable(comparison);
				if (result == null) result = caseAccessControlled(comparison);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.PAIRWISE_COMPARISON: {
				PairwiseComparison pairwiseComparison = (PairwiseComparison)theEObject;
				T result = casePairwiseComparison(pairwiseComparison);
				if (result == null) result = caseComparison(pairwiseComparison);
				if (result == null) result = caseJudgment(pairwiseComparison);
				if (result == null) result = caseModelElement(pairwiseComparison);
				if (result == null) result = caseStaged(pairwiseComparison);
				if (result == null) result = caseWorkable(pairwiseComparison);
				if (result == null) result = caseStringIdentity(pairwiseComparison);
				if (result == null) result = caseDocumented(pairwiseComparison);
				if (result == null) result = caseMarked(pairwiseComparison);
				if (result == null) result = caseSealedElement(pairwiseComparison);
				if (result == null) result = caseReferrable(pairwiseComparison);
				if (result == null) result = caseAccessControlled(pairwiseComparison);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.NWISE_COMPARISON: {
				NWiseComparison nWiseComparison = (NWiseComparison)theEObject;
				T result = caseNWiseComparison(nWiseComparison);
				if (result == null) result = caseComparison(nWiseComparison);
				if (result == null) result = caseJudgment(nWiseComparison);
				if (result == null) result = caseModelElement(nWiseComparison);
				if (result == null) result = caseStaged(nWiseComparison);
				if (result == null) result = caseWorkable(nWiseComparison);
				if (result == null) result = caseStringIdentity(nWiseComparison);
				if (result == null) result = caseDocumented(nWiseComparison);
				if (result == null) result = caseMarked(nWiseComparison);
				if (result == null) result = caseSealedElement(nWiseComparison);
				if (result == null) result = caseReferrable(nWiseComparison);
				if (result == null) result = caseAccessControlled(nWiseComparison);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.EVALUATION: {
				Evaluation evaluation = (Evaluation)theEObject;
				T result = caseEvaluation(evaluation);
				if (result == null) result = caseJudgment(evaluation);
				if (result == null) result = caseModelElement(evaluation);
				if (result == null) result = caseStaged(evaluation);
				if (result == null) result = caseWorkable(evaluation);
				if (result == null) result = caseStringIdentity(evaluation);
				if (result == null) result = caseDocumented(evaluation);
				if (result == null) result = caseMarked(evaluation);
				if (result == null) result = caseSealedElement(evaluation);
				if (result == null) result = caseReferrable(evaluation);
				if (result == null) result = caseAccessControlled(evaluation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.NARRATIVE: {
				Narrative narrative = (Narrative)theEObject;
				T result = caseNarrative(narrative);
				if (result == null) result = caseJudgment(narrative);
				if (result == null) result = caseModelElement(narrative);
				if (result == null) result = caseStaged(narrative);
				if (result == null) result = caseWorkable(narrative);
				if (result == null) result = caseStringIdentity(narrative);
				if (result == null) result = caseDocumented(narrative);
				if (result == null) result = caseMarked(narrative);
				if (result == null) result = caseSealedElement(narrative);
				if (result == null) result = caseReferrable(narrative);
				if (result == null) result = caseAccessControlled(narrative);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.RESULT: {
				Result result = (Result)theEObject;
				T theResult = caseResult(result);
				if (theResult == null) theResult = caseNamedElement(result);
				if (theResult == null) theResult = caseAttributed(result);
				if (theResult == null) theResult = caseStaged(result);
				if (theResult == null) theResult = caseModelElement(result);
				if (theResult == null) theResult = caseNamed(result);
				if (theResult == null) theResult = caseSealedElement(result);
				if (theResult == null) theResult = caseStringIdentity(result);
				if (theResult == null) theResult = caseDocumented(result);
				if (theResult == null) theResult = caseMarked(result);
				if (theResult == null) theResult = caseAccessControlled(result);
				if (theResult == null) theResult = caseReferrable(result);
				if (theResult == null) theResult = defaultCase(theEObject);
				return theResult;
			}
			case AnalysisPackage.RESULT_ENTRY: {
				ResultEntry resultEntry = (ResultEntry)theEObject;
				T result = caseResultEntry(resultEntry);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AnalysisPackage.ANALYSIS: {
				Analysis analysis = (Analysis)theEObject;
				T result = caseAnalysis(analysis);
				if (result == null) result = caseNamedElement(analysis);
				if (result == null) result = caseAlternativeCatalog(analysis);
				if (result == null) result = caseCriterionCatalog(analysis);
				if (result == null) result = caseAttributed(analysis);
				if (result == null) result = caseKinded(analysis);
				if (result == null) result = caseRelated(analysis);
				if (result == null) result = caseSituated(analysis);
				if (result == null) result = caseStaged(analysis);
				if (result == null) result = caseUndergoer(analysis);
				if (result == null) result = caseWorkable(analysis);
				if (result == null) result = caseModelElement(analysis);
				if (result == null) result = caseNamed(analysis);
				if (result == null) result = caseSealedElement(analysis);
				if (result == null) result = caseStringIdentity(analysis);
				if (result == null) result = caseDocumented(analysis);
				if (result == null) result = caseMarked(analysis);
				if (result == null) result = caseAccessControlled(analysis);
				if (result == null) result = caseReferrable(analysis);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Comparand</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Comparand</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseComparand(Comparand object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Alternative Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Alternative Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAlternativeCatalog(AlternativeCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Alternative</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Alternative</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAlternative(Alternative object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Parameter</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Parameter</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseParameter(Parameter object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Criterion Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Criterion Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCriterionCatalog(CriterionCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Criterion</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Criterion</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAbstractCriterion(AbstractCriterion object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Criterion</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Criterion</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCriterion(Criterion object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Criterion Group</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Criterion Group</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCriterionGroup(CriterionGroup object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Criterion Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Criterion Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCriterionReference(CriterionReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Judgment</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Judgment</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseJudgment(Judgment object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Direct Weight</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Direct Weight</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDirectWeight(DirectWeight object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Comparison</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Comparison</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseComparison(Comparison object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Pairwise Comparison</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Pairwise Comparison</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePairwiseComparison(PairwiseComparison object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>NWise Comparison</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>NWise Comparison</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNWiseComparison(NWiseComparison object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Evaluation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Evaluation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEvaluation(Evaluation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Narrative</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Narrative</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNarrative(Narrative object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Result</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Result</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseResult(Result object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Result Entry</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Result Entry</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseResultEntry(ResultEntry object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Analysis</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Analysis</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAnalysis(Analysis object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseReferrable(Referrable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStringIdentity(StringIdentity object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDocumented(Documented object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMarked(Marked object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseModelElement(ModelElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamed(Named object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamedElement(NamedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Kinded</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Kinded</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseKinded(Kinded object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Related</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Related</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRelated(Related object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Situated</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Situated</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSituated(Situated object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Access Controlled</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Access Controlled</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAccessControlled(AccessControlled object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Sealed Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Sealed Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSealedElement(SealedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Staged</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Staged</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStaged(Staged object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUndergoer(Undergoer object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Workable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Workable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseWorkable(Workable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Dimension</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Dimension</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAbstractDimension(AbstractDimension object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Dimension</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Dimension</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDimension(Dimension object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Attributed</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Attributed</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAttributed(Attributed object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //AnalysisSwitch
