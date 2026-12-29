/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Alternative Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * Alternatives kept together: those of an analysis, or those of a variation point.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.AlternativeCatalog#getAlternatives <em>Alternatives</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAlternativeCatalog()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface AlternativeCatalog extends StringIdentity {
	/**
	 * Returns the value of the '<em><b>Alternatives</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Alternatives</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAlternativeCatalog_Alternatives()
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.Alternative#getCatalog
	 * @model opposite="catalog" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<Alternative> getAlternatives();

} // AlternativeCatalog
