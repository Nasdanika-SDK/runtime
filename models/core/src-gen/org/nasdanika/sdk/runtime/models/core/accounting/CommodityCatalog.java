/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Commodity Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Commodities kept together: a ledger, or a group such as currencies or securities.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog#getCommodities <em>Commodities</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getCommodityCatalog()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface CommodityCatalog extends StringIdentity {
	/**
	 * Returns the value of the '<em><b>Commodities</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Commodities</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getCommodityCatalog_Commodities()
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity#getCatalog
	 * @model opposite="catalog" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractCommodity> getCommodities();

} // CommodityCatalog
