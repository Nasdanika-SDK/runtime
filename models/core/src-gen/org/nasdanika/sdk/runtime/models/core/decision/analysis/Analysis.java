/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.Attributed;
import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Analysis</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A question, what there is to choose from, what to choose by, and what everybody said. Its
 * attributes are the configuration of its method.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis#getQuestion <em>Question</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis#getMethod <em>Method</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis#getComparands <em>Comparands</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis#getJudgments <em>Judgments</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis#getResults <em>Results</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAnalysis()
 * @model
 * @generated
 */
public interface Analysis extends NamedElement, AlternativeCatalog, CriterionCatalog, Attributed, Kinded, Related, Situated, Staged, Undergoer, Workable {
	/**
	 * Returns the value of the '<em><b>Question</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What is to be decided.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Question</em>' attribute.
	 * @see #setQuestion(String)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAnalysis_Question()
	 * @model unique="false"
	 * @generated
	 */
	String getQuestion();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis#getQuestion <em>Question</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Question</em>' attribute.
	 * @see #getQuestion()
	 * @generated
	 */
	void setQuestion(String value);

	/**
	 * Returns the value of the '<em><b>Method</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The method to use where a criterion does not say otherwise. Unset is a weighted sum.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Method</em>' attribute.
	 * @see #setMethod(String)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAnalysis_Method()
	 * @model unique="false"
	 * @generated
	 */
	String getMethod();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis#getMethod <em>Method</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Method</em>' attribute.
	 * @see #getMethod()
	 * @generated
	 */
	void setMethod(String value);

	/**
	 * Returns the value of the '<em><b>Comparands</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What is compared, if that is not only the alternatives of this analysis: those of a variation point, embodiments, elements of other models.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Comparands</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAnalysis_Comparands()
	 * @model
	 * @generated
	 */
	EList<Comparand> getComparands();

	/**
	 * Returns the value of the '<em><b>Judgments</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Judgment}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Judgments</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAnalysis_Judgments()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<Judgment> getJudgments();

	/**
	 * Returns the value of the '<em><b>Results</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Result}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Results</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAnalysis_Results()
	 * @model containment="true"
	 * @generated
	 */
	EList<Result> getResults();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The judgments that nothing overrides, with those found in narratives.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Judgment> getCurrentJudgments();

} // Analysis
