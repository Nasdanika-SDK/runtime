/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Direct Weight</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * The weight of a criterion next to its siblings, said directly. The simplest way to have weights.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.DirectWeight#getCriterion <em>Criterion</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.DirectWeight#getWeight <em>Weight</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getDirectWeight()
 * @model
 * @generated
 */
public interface DirectWeight extends Judgment {
	/**
	 * Returns the value of the '<em><b>Criterion</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Criterion</em>' reference.
	 * @see #setCriterion(AbstractCriterion)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getDirectWeight_Criterion()
	 * @model
	 * @generated
	 */
	AbstractCriterion getCriterion();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.DirectWeight#getCriterion <em>Criterion</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Criterion</em>' reference.
	 * @see #getCriterion()
	 * @generated
	 */
	void setCriterion(AbstractCriterion value);

	/**
	 * Returns the value of the '<em><b>Weight</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Weight</em>' attribute.
	 * @see #setWeight(double)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getDirectWeight_Weight()
	 * @model unique="false"
	 * @generated
	 */
	double getWeight();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.DirectWeight#getWeight <em>Weight</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Weight</em>' attribute.
	 * @see #getWeight()
	 * @generated
	 */
	void setWeight(double value);

} // DirectWeight
