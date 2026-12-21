/**
 */
package org.nasdanika.sdk.runtime.models.core.document;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.enterprise.Representation;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Table</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Rows of cells, or a frame. A table with data and no rows is made from the frame: a header of the
 * labels of its columns and a row for each index of their values.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.Table#getTitle <em>Title</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.Table#getHeader <em>Header</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.Table#getRows <em>Rows</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.Table#getData <em>Data</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getTable()
 * @model
 * @generated
 */
public interface Table extends Block {
	/**
	 * Returns the value of the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Title</em>' attribute.
	 * @see #setTitle(String)
	 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getTable_Title()
	 * @model unique="false"
	 * @generated
	 */
	String getTitle();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.document.Table#getTitle <em>Title</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Title</em>' attribute.
	 * @see #getTitle()
	 * @generated
	 */
	void setTitle(String value);

	/**
	 * Returns the value of the '<em><b>Header</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.enterprise.Representation}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Header</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getTable_Header()
	 * @model containment="true"
	 * @generated
	 */
	EList<Representation> getHeader();

	/**
	 * Returns the value of the '<em><b>Rows</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.document.Row}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Rows</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getTable_Rows()
	 * @model containment="true"
	 * @generated
	 */
	EList<Row> getRows();

	/**
	 * Returns the value of the '<em><b>Data</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Data</em>' containment reference.
	 * @see #setData(AbstractFrame)
	 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getTable_Data()
	 * @model containment="true" resolveProxies="true"
	 * @generated
	 */
	AbstractFrame getData();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.document.Table#getData <em>Data</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Data</em>' containment reference.
	 * @see #getData()
	 * @generated
	 */
	void setData(AbstractFrame value);

} // Table
