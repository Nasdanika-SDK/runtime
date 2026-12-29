/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;

import java.util.Date;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.Attributed;
import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Result</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What a method made of the judgments. It is a record too: an analysis with more judgments gets
 * another result, and the old one says what was known before. Its attributes are what the method has
 * to say about itself, such as a consistency ratio or the number of iterations.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Result#getComputed <em>Computed</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Result#getBasis <em>Basis</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Result#isConverged <em>Converged</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Result#getEntries <em>Entries</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getResult()
 * @model
 * @generated
 */
public interface Result extends NamedElement, Attributed, Staged {
	/**
	 * Returns the value of the '<em><b>Computed</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Computed</em>' attribute.
	 * @see #setComputed(Date)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getResult_Computed()
	 * @model unique="false"
	 * @generated
	 */
	Date getComputed();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Result#getComputed <em>Computed</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Computed</em>' attribute.
	 * @see #getComputed()
	 * @generated
	 */
	void setComputed(Date value);

	/**
	 * Returns the value of the '<em><b>Basis</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Judgment}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The judgments it was computed from. Empty means those that nothing had overridden by then.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Basis</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getResult_Basis()
	 * @model
	 * @generated
	 */
	EList<Judgment> getBasis();

	/**
	 * Returns the value of the '<em><b>Converged</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Whether the method came to an end. If not, the values are where it stopped.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Converged</em>' attribute.
	 * @see #setConverged(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getResult_Converged()
	 * @model default="true" unique="false"
	 * @generated
	 */
	boolean isConverged();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Result#isConverged <em>Converged</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Converged</em>' attribute.
	 * @see #isConverged()
	 * @generated
	 */
	void setConverged(boolean value);

	/**
	 * Returns the value of the '<em><b>Entries</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.ResultEntry}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Entries</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getResult_Entries()
	 * @model containment="true"
	 * @generated
	 */
	EList<ResultEntry> getEntries();

} // Result
