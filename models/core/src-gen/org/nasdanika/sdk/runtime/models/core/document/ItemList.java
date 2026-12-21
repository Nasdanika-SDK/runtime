/**
 */
package org.nasdanika.sdk.runtime.models.core.document;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.enterprise.Representation;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Item List</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.ItemList#isOrdered <em>Ordered</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.ItemList#getItems <em>Items</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getItemList()
 * @model
 * @generated
 */
public interface ItemList extends Block {
	/**
	 * Returns the value of the '<em><b>Ordered</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ordered</em>' attribute.
	 * @see #setOrdered(boolean)
	 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getItemList_Ordered()
	 * @model unique="false"
	 * @generated
	 */
	boolean isOrdered();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.document.ItemList#isOrdered <em>Ordered</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ordered</em>' attribute.
	 * @see #isOrdered()
	 * @generated
	 */
	void setOrdered(boolean value);

	/**
	 * Returns the value of the '<em><b>Items</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.enterprise.Representation}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Items</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getItemList_Items()
	 * @model containment="true"
	 * @generated
	 */
	EList<Representation> getItems();

} // ItemList
