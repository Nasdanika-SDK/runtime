/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Criterion Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A criterion or a group that is defined somewhere else, used here. Judgments about its weight can
 * be about the reference, so that the same criterion weighs differently in two analyses.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getCriterionReference()
 * @model
 * @generated
 */
public interface CriterionReference extends AbstractCriterion {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(AbstractCriterion)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getCriterionReference_Target()
	 * @model
	 * @generated
	 */
	AbstractCriterion getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(AbstractCriterion value);

} // CriterionReference
