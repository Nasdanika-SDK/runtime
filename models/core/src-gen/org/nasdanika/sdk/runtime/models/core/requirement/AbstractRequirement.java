/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Requirement</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What a list of requirements holds: a requirement, a catalog of them, or a reference to either.
 * 
 * All three can be verified. The verifications of a reference are about the element that has the
 * reference, and not about the others that take on the same requirement.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getSubject <em>Subject</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getCatalog <em>Catalog</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getAbstractRequirement()
 * @model abstract="true"
 * @generated
 */
public interface AbstractRequirement extends NamedElement, Verifiable {
	/**
	 * Returns the value of the '<em><b>Subject</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfier#getRequirements <em>Requirements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What the requirement is on. Null for one in a catalog. A requirement in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Subject</em>' container reference.
	 * @see #setSubject(Satisfier)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getAbstractRequirement_Subject()
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Satisfier#getRequirements
	 * @model opposite="requirements" transient="false"
	 * @generated
	 */
	Satisfier getSubject();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getSubject <em>Subject</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Subject</em>' container reference.
	 * @see #getSubject()
	 * @generated
	 */
	void setSubject(Satisfier value);

	/**
	 * Returns the value of the '<em><b>Catalog</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog#getRequirements <em>Requirements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The catalog that holds this. A requirement in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Catalog</em>' container reference.
	 * @see #setCatalog(RequirementCatalog)
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage#getAbstractRequirement_Catalog()
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog#getRequirements
	 * @model opposite="requirements" transient="false"
	 * @generated
	 */
	RequirementCatalog getCatalog();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getCatalog <em>Catalog</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Catalog</em>' container reference.
	 * @see #getCatalog()
	 * @generated
	 */
	void setCatalog(RequirementCatalog value);

} // AbstractRequirement
