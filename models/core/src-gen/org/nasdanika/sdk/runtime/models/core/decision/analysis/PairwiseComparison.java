/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Pairwise Comparison</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * How many times better one is than the other, or how many times more it matters: 3 is three times.
 * That the second is a third of the first follows, and is not said again.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.PairwiseComparison#getFirst <em>First</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.PairwiseComparison#getSecond <em>Second</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.PairwiseComparison#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getPairwiseComparison()
 * @model
 * @generated
 */
public interface PairwiseComparison extends Comparison {
	/**
	 * Returns the value of the '<em><b>First</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>First</em>' reference.
	 * @see #setFirst(Comparand)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getPairwiseComparison_First()
	 * @model
	 * @generated
	 */
	Comparand getFirst();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.PairwiseComparison#getFirst <em>First</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>First</em>' reference.
	 * @see #getFirst()
	 * @generated
	 */
	void setFirst(Comparand value);

	/**
	 * Returns the value of the '<em><b>Second</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Second</em>' reference.
	 * @see #setSecond(Comparand)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getPairwiseComparison_Second()
	 * @model
	 * @generated
	 */
	Comparand getSecond();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.PairwiseComparison#getSecond <em>Second</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Second</em>' reference.
	 * @see #getSecond()
	 * @generated
	 */
	void setSecond(Comparand value);

	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see #setValue(double)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getPairwiseComparison_Value()
	 * @model unique="false"
	 * @generated
	 */
	double getValue();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.PairwiseComparison#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(double value);

} // PairwiseComparison
