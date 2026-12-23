/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Source Catalog</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Sources kept together: a ledger, or a group such as the downloads of one institution.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog#getSources <em>Sources</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getSourceCatalog()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface SourceCatalog extends StringIdentity {
	/**
	 * Returns the value of the '<em><b>Sources</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sources</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getSourceCatalog_Sources()
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource#getCatalog
	 * @model opposite="catalog" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractSource> getSources();

} // SourceCatalog
