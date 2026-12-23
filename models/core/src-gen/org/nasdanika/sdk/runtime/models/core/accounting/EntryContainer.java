/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Entry Container</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something that contains entries: an account, and a composite entry.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer#getEntries <em>Entries</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getEntryContainer()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface EntryContainer extends StringIdentity {
	/**
	 * Returns the value of the '<em><b>Entries</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.accounting.Entry}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getContainer <em>Container</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Entries</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getEntryContainer_Entries()
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Entry#getContainer
	 * @model opposite="container" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<Entry> getEntries();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The entries in this container and in the composite entries among them, at any depth, by date, the composite entries included.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Entry> getAllEntries();

} // EntryContainer
