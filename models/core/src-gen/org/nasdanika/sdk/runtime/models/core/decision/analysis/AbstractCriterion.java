/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.analysis;

import org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Criterion</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What a list of criteria holds: a criterion, a group, or a reference to either. A criterion is a
 * dimension that alternatives are placed on.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion#getCatalog <em>Catalog</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAbstractCriterion()
 * @model abstract="true"
 * @generated
 */
public interface AbstractCriterion extends AbstractDimension, Comparand {
	/**
	 * Returns the value of the '<em><b>Catalog</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionCatalog#getCriteria <em>Criteria</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What holds this criterion. A criterion in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Catalog</em>' container reference.
	 * @see #setCatalog(CriterionCatalog)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.AnalysisPackage#getAbstractCriterion_Catalog()
	 * @see org.nasdanika.sdk.runtime.models.core.decision.analysis.CriterionCatalog#getCriteria
	 * @model opposite="criteria" transient="false"
	 * @generated
	 */
	CriterionCatalog getCatalog();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.analysis.AbstractCriterion#getCatalog <em>Catalog</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Catalog</em>' container reference.
	 * @see #getCatalog()
	 * @generated
	 */
	void setCatalog(CriterionCatalog value);

} // AbstractCriterion
