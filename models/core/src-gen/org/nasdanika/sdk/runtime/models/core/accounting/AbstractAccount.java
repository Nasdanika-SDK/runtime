/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Account</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What a list of accounts holds: an account, or a reference to one that is in another place of
 * the hierarchy or in another ledger. A reference rolls up into the catalog that holds it, so an
 * account can be counted in two views; counting it twice in one is the modeler's call.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount#getCatalog <em>Catalog</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAbstractAccount()
 * @model abstract="true"
 * @generated
 */
public interface AbstractAccount extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Catalog</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog#getAccounts <em>Accounts</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The catalog that holds this account. An account in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Catalog</em>' container reference.
	 * @see #setCatalog(AccountCatalog)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAbstractAccount_Catalog()
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog#getAccounts
	 * @model opposite="accounts" transient="false"
	 * @generated
	 */
	AccountCatalog getCatalog();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount#getCatalog <em>Catalog</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Catalog</em>' container reference.
	 * @see #getCatalog()
	 * @generated
	 */
	void setCatalog(AccountCatalog value);

} // AbstractAccount
