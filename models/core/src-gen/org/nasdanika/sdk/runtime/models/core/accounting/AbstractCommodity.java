/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Commodity</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What a list of commodities holds: a commodity, a group of them, or a reference to one that is
 * defined somewhere else, for example in a shared catalog of currencies.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity#getCatalog <em>Catalog</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAbstractCommodity()
 * @model abstract="true"
 * @generated
 */
public interface AbstractCommodity extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Catalog</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog#getCommodities <em>Commodities</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The catalog that holds this commodity. A commodity in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Catalog</em>' container reference.
	 * @see #setCatalog(CommodityCatalog)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getAbstractCommodity_Catalog()
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog#getCommodities
	 * @model opposite="commodities" transient="false"
	 * @generated
	 */
	CommodityCatalog getCatalog();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity#getCatalog <em>Catalog</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Catalog</em>' container reference.
	 * @see #getCatalog()
	 * @generated
	 */
	void setCatalog(CommodityCatalog value);

} // AbstractCommodity
