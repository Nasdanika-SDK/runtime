/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Narrative</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * An opinion in words, and the judgments that somebody, or a language model, found in it. The words
 * are its documentation. What they do not say is not in the judgments, and is not made up.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Narrative#getElicited <em>Elicited</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getNarrative()
 * @model
 * @generated
 */
public interface Narrative extends Judgment {
	/**
	 * Returns the value of the '<em><b>Elicited</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Judgment}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Elicited</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getNarrative_Elicited()
	 * @model containment="true"
	 * @generated
	 */
	EList<Judgment> getElicited();

} // Narrative
