/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;

import org.nasdanika.sdk.runtime.models.core.related.Related;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Criterion</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What to judge by: cost, latency, how hard it is to leave. A criterion can be made of others, and
 * then a judgment about it follows from those about them.
 * 
 * It has no weight. A weight is somebody's judgment too, so who thinks that cost matters twice as
 * much as latency, and since when, is a part of the record.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Criterion#getMethod <em>Method</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Criterion#getInfluencedBy <em>Influenced By</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getCriterion()
 * @model
 * @generated
 */
public interface Criterion extends AbstractCriterion, Dimension, CriterionCatalog, Kinded, Related, Staged, Undergoer, Workable {
	/**
	 * Returns the value of the '<em><b>Method</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * How judgments by the criteria under this one are put together: "wsm" for a weighted sum,
	 * "ahp-eigenvalue". Unset is as the criterion above, or the analysis, says.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Method</em>' attribute.
	 * @see #setMethod(String)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getCriterion_Method()
	 * @model unique="false"
	 * @generated
	 */
	String getMethod();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Criterion#getMethod <em>Method</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Method</em>' attribute.
	 * @see #getMethod()
	 * @generated
	 */
	void setMethod(String value);

	/**
	 * Returns the value of the '<em><b>Influenced By</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * Criteria outside this hierarchy that have an effect on this one. They can make a circle, which
	 * few methods can compute.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Influenced By</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getCriterion_InfluencedBy()
	 * @model
	 * @generated
	 */
	EList<AbstractCriterion> getInfluencedBy();

} // Criterion
