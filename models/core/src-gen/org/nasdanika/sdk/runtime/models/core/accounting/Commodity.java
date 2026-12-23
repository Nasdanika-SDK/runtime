/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import java.math.BigDecimal;

import java.time.LocalDate;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Commodity</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Anything countable: currencies, securities, points, miles, credits of a membership, tokens of a
 * model, retries, milliseconds, page visits.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getCode <em>Code</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getSymbol <em>Symbol</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getFractionDigits <em>Fraction Digits</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getConversions <em>Conversions</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getCommodity()
 * @model
 * @generated
 */
public interface Commodity extends AbstractCommodity {
	/**
	 * Returns the value of the '<em><b>Code</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * ISO 4217 code of a currency, ticker of a security, or a code of one's own.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Code</em>' attribute.
	 * @see #setCode(String)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getCommodity_Code()
	 * @model unique="false"
	 * @generated
	 */
	String getCode();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getCode <em>Code</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Code</em>' attribute.
	 * @see #getCode()
	 * @generated
	 */
	void setCode(String value);

	/**
	 * Returns the value of the '<em><b>Symbol</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What amounts are shown with, such as $.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Symbol</em>' attribute.
	 * @see #setSymbol(String)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getCommodity_Symbol()
	 * @model unique="false"
	 * @generated
	 */
	String getSymbol();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getSymbol <em>Symbol</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Symbol</em>' attribute.
	 * @see #getSymbol()
	 * @generated
	 */
	void setSymbol(String value);

	/**
	 * Returns the value of the '<em><b>Fraction Digits</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Digits after the decimal point: 2 for US dollars, 4 for fractional shares.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Fraction Digits</em>' attribute.
	 * @see #setFractionDigits(int)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getCommodity_FractionDigits()
	 * @model unique="false"
	 * @generated
	 */
	int getFractionDigits();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getFractionDigits <em>Fraction Digits</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Fraction Digits</em>' attribute.
	 * @see #getFractionDigits()
	 * @generated
	 */
	void setFractionDigits(int value);

	/**
	 * Returns the value of the '<em><b>Conversions</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What a unit is worth in other commodities, where and when.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Conversions</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getCommodity_Conversions()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<Conversion> getConversions();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The conversion to a target that holds on a date: the latest one at or before the date, or
	 * the earliest one if there is none before it. Null if there is no conversion to the target.
	 * <!-- end-model-doc -->
	 * @model unique="false" targetUnique="false" dateDataType="org.nasdanika.sdk.runtime.models.core.accounting.LocalDate" dateUnique="false"
	 * @generated
	 */
	Conversion getConversion(Commodity target, LocalDate date);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * A quantity of this commodity in a target commodity, on a date. The quantity itself if the
	 * target is this commodity, and null if there is no conversion.
	 * <!-- end-model-doc -->
	 * @model unique="false" quantityUnique="false" targetUnique="false" dateDataType="org.nasdanika.sdk.runtime.models.core.accounting.LocalDate" dateUnique="false"
	 * @generated
	 */
	BigDecimal convert(BigDecimal quantity, Commodity target, LocalDate date);

} // Commodity
