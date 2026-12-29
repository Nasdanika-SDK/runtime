/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Verification Method</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What a catalog of verification methods holds: a method, a catalog, or a reference to either.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod#getCatalog <em>Catalog</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getAbstractVerificationMethod()
 * @model abstract="true"
 * @generated
 */
public interface AbstractVerificationMethod extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Catalog</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog#getMethods <em>Methods</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The catalog that holds this. A method in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Catalog</em>' container reference.
	 * @see #setCatalog(VerificationMethodCatalog)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getAbstractVerificationMethod_Catalog()
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog#getMethods
	 * @model opposite="methods" transient="false"
	 * @generated
	 */
	VerificationMethodCatalog getCatalog();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod#getCatalog <em>Catalog</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Catalog</em>' container reference.
	 * @see #getCatalog()
	 * @generated
	 */
	void setCatalog(VerificationMethodCatalog value);

} // AbstractVerificationMethod
