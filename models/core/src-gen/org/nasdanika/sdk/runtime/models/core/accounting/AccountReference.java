/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Account Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * An account used in another place of the hierarchy, or from another ledger.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.AccountReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAccountReference()
 * @model
 * @generated
 */
public interface AccountReference extends AbstractAccount {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Account)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAccountReference_Target()
	 * @model
	 * @generated
	 */
	Account getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.AccountReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Account value);

} // AccountReference
