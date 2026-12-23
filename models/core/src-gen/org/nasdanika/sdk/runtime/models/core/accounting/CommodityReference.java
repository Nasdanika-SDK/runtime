/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Commodity Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A commodity defined somewhere else.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.CommodityReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getCommodityReference()
 * @model
 * @generated
 */
public interface CommodityReference extends AbstractCommodity {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Commodity)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getCommodityReference_Target()
	 * @model
	 * @generated
	 */
	Commodity getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.CommodityReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Commodity value);

} // CommodityReference
