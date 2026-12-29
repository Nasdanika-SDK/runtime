/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Comparison</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * Things compared with each other, and not with a scale.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparison#getContext <em>Context</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getComparison()
 * @model abstract="true"
 * @generated
 */
public interface Comparison extends Judgment {
	/**
	 * Returns the value of the '<em><b>Context</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * By which criterion. For criteria compared with each other, the one they are under, and unset at the top.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Context</em>' reference.
	 * @see #setContext(AbstractCriterion)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getComparison_Context()
	 * @model
	 * @generated
	 */
	AbstractCriterion getContext();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparison#getContext <em>Context</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Context</em>' reference.
	 * @see #getContext()
	 * @generated
	 */
	void setContext(AbstractCriterion value);

} // Comparison
