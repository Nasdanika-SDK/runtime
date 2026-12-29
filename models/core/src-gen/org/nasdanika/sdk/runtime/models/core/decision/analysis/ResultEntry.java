/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Result Entry</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * How one of the alternatives does by one of the criteria, or altogether if no criterion is named.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.ResultEntry#getComparand <em>Comparand</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.ResultEntry#getCriterion <em>Criterion</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.ResultEntry#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getResultEntry()
 * @model
 * @generated
 */
public interface ResultEntry extends EObject {
	/**
	 * Returns the value of the '<em><b>Comparand</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Comparand</em>' reference.
	 * @see #setComparand(Comparand)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getResultEntry_Comparand()
	 * @model
	 * @generated
	 */
	Comparand getComparand();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.ResultEntry#getComparand <em>Comparand</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Comparand</em>' reference.
	 * @see #getComparand()
	 * @generated
	 */
	void setComparand(Comparand value);

	/**
	 * Returns the value of the '<em><b>Criterion</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Criterion</em>' reference.
	 * @see #setCriterion(AbstractCriterion)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getResultEntry_Criterion()
	 * @model
	 * @generated
	 */
	AbstractCriterion getCriterion();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.ResultEntry#getCriterion <em>Criterion</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Criterion</em>' reference.
	 * @see #getCriterion()
	 * @generated
	 */
	void setCriterion(AbstractCriterion value);

	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see #setValue(String)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getResultEntry_Value()
	 * @model unique="false"
	 * @generated
	 */
	String getValue();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.ResultEntry#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(String value);

} // ResultEntry
