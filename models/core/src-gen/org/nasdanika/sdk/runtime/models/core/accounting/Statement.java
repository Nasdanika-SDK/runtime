/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Statement</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A period as an institution reports it: a bank statement, a quarterly report of a retirement
 * plan. Its source is the file it came from.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Statement#getNumber <em>Number</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getStatement()
 * @model
 * @generated
 */
public interface Statement extends CompositeAssertion {
	/**
	 * Returns the value of the '<em><b>Number</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The number the institution gives the statement.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Number</em>' attribute.
	 * @see #setNumber(String)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getStatement_Number()
	 * @model unique="false"
	 * @generated
	 */
	String getNumber();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Statement#getNumber <em>Number</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Number</em>' attribute.
	 * @see #getNumber()
	 * @generated
	 */
	void setNumber(String value);

} // Statement
