/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Requirements kept together: those of a regulation, of a program, or a chapter of either. Catalogs
 * nest. An element that has a reference to a catalog takes on everything in it.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog#getRequirements <em>Requirements</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getRequirementCatalog()
 * @model
 * @generated
 */
public interface RequirementCatalog extends AbstractRequirement {
	/**
	 * Returns the value of the '<em><b>Requirements</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Requirements</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getRequirementCatalog_Requirements()
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getCatalog
	 * @model opposite="catalog" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractRequirement> getRequirements();

} // RequirementCatalog
