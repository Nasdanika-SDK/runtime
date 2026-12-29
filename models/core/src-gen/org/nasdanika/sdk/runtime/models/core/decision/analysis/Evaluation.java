/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Evaluation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * How something does by a criterion.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation#getEvaluated <em>Evaluated</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation#getCriterion <em>Criterion</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation#getKind <em>Kind</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation#getValue <em>Value</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation#getEvidence <em>Evidence</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getEvaluation()
 * @model
 * @generated
 */
public interface Evaluation extends Judgment {
	/**
	 * Returns the value of the '<em><b>Evaluated</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Evaluated</em>' reference.
	 * @see #setEvaluated(Comparand)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getEvaluation_Evaluated()
	 * @model
	 * @generated
	 */
	Comparand getEvaluated();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation#getEvaluated <em>Evaluated</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Evaluated</em>' reference.
	 * @see #getEvaluated()
	 * @generated
	 */
	void setEvaluated(Comparand value);

	/**
	 * Returns the value of the '<em><b>Criterion</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Criterion</em>' reference.
	 * @see #setCriterion(AbstractCriterion)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getEvaluation_Criterion()
	 * @model
	 * @generated
	 */
	AbstractCriterion getCriterion();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation#getCriterion <em>Criterion</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Criterion</em>' reference.
	 * @see #getCriterion()
	 * @generated
	 */
	void setCriterion(AbstractCriterion value);

	/**
	 * Returns the value of the '<em><b>Kind</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.EvidenceKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kind</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.EvidenceKind
	 * @see #setKind(EvidenceKind)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getEvaluation_Kind()
	 * @model unique="false"
	 * @generated
	 */
	EvidenceKind getKind();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation#getKind <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kind</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.EvidenceKind
	 * @see #getKind()
	 * @generated
	 */
	void setKind(EvidenceKind value);

	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The value, in the unit of the criterion or as the id of one of its positions.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see #setValue(String)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getEvaluation_Value()
	 * @model unique="false"
	 * @generated
	 */
	String getValue();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Evaluation#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(String value);

	/**
	 * Returns the value of the '<em><b>Evidence</b></em>' reference list.
	 * The list contents are of type {@link org.eclipse.emf.ecore.EObject}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What it is based on, where that is in a model. A report that is kept elsewhere is among the documents.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Evidence</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getEvaluation_Evidence()
	 * @model
	 * @generated
	 */
	EList<EObject> getEvidence();

} // Evaluation
