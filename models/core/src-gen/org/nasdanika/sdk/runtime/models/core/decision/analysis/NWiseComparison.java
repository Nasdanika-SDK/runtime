/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>NWise Comparison</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * The best and the worst of several. People find it easier than a number for every pair.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.NWiseComparison#getItems <em>Items</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.NWiseComparison#getBest <em>Best</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.NWiseComparison#getWorst <em>Worst</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getNWiseComparison()
 * @model
 * @generated
 */
public interface NWiseComparison extends Comparison {
	/**
	 * Returns the value of the '<em><b>Items</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Items</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getNWiseComparison_Items()
	 * @model
	 * @generated
	 */
	EList<Comparand> getItems();

	/**
	 * Returns the value of the '<em><b>Best</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Best</em>' reference.
	 * @see #setBest(Comparand)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getNWiseComparison_Best()
	 * @model
	 * @generated
	 */
	Comparand getBest();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.NWiseComparison#getBest <em>Best</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Best</em>' reference.
	 * @see #getBest()
	 * @generated
	 */
	void setBest(Comparand value);

	/**
	 * Returns the value of the '<em><b>Worst</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Worst</em>' reference.
	 * @see #setWorst(Comparand)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getNWiseComparison_Worst()
	 * @model
	 * @generated
	 */
	Comparand getWorst();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.NWiseComparison#getWorst <em>Worst</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Worst</em>' reference.
	 * @see #getWorst()
	 * @generated
	 */
	void setWorst(Comparand value);

} // NWiseComparison
