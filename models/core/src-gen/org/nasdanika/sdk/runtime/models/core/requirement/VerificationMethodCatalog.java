/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Verification Method Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * Methods published together. Catalogs nest.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog#getMethods <em>Methods</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerificationMethodCatalog()
 * @model
 * @generated
 */
public interface VerificationMethodCatalog extends AbstractVerificationMethod {
	/**
	 * Returns the value of the '<em><b>Methods</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Methods</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getVerificationMethodCatalog_Methods()
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod#getCatalog
	 * @model opposite="catalog" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractVerificationMethod> getMethods();

} // VerificationMethodCatalog
