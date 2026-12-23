/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Source Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.SourceReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getSourceReference()
 * @model
 * @generated
 */
public interface SourceReference extends AbstractSource {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Source)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getSourceReference_Target()
	 * @model
	 * @generated
	 */
	Source getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.SourceReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Source value);

} // SourceReference
