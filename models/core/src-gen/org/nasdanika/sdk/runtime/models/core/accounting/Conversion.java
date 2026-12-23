/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import java.math.BigDecimal;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Conversion</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What a unit of a commodity is worth in a target commodity, as of a day: a share of an ETF in US
 * dollars at the close, a credit of a membership in US dollars, a million tokens of a model in US
 * dollars. Occupancies say where else it holds, such as on which exchange.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getTarget <em>Target</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getBuy <em>Buy</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getSell <em>Sell</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getPer <em>Per</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getConversion()
 * @model
 * @generated
 */
public interface Conversion extends ModelElement, Dated {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Commodity)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getConversion_Target()
	 * @model
	 * @generated
	 */
	Commodity getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Commodity value);

	/**
	 * Returns the value of the '<em><b>Buy</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What a unit costs in the target.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Buy</em>' attribute.
	 * @see #setBuy(BigDecimal)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getConversion_Buy()
	 * @model unique="false"
	 * @generated
	 */
	BigDecimal getBuy();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getBuy <em>Buy</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Buy</em>' attribute.
	 * @see #getBuy()
	 * @generated
	 */
	void setBuy(BigDecimal value);

	/**
	 * Returns the value of the '<em><b>Sell</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What a unit fetches in the target. Unset where only one rate is known.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Sell</em>' attribute.
	 * @see #setSell(BigDecimal)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getConversion_Sell()
	 * @model unique="false"
	 * @generated
	 */
	BigDecimal getSell();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getSell <em>Sell</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Sell</em>' attribute.
	 * @see #getSell()
	 * @generated
	 */
	void setSell(BigDecimal value);

	/**
	 * Returns the value of the '<em><b>Per</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * How many units the rates are for, such as a million tokens. One if unset.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Per</em>' attribute.
	 * @see #setPer(BigDecimal)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getConversion_Per()
	 * @model unique="false"
	 * @generated
	 */
	BigDecimal getPer();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getPer <em>Per</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Per</em>' attribute.
	 * @see #getPer()
	 * @generated
	 */
	void setPer(BigDecimal value);

} // Conversion
