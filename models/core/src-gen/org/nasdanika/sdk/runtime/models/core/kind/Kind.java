/**
 */
package org.nasdanika.sdk.runtime.models.core.kind;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.change.Changing;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Kind</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.kind.Kind#getName <em>Name</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.kind.Kind#getSpecializes <em>Specializes</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getKind()
 * @model
 * @generated
 */
public interface Kind extends AbstractKind, Changing {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getKind_Name()
	 * @model unique="false"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.kind.Kind#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Specializes</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.kind.Kind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The more general kinds. Several are allowed.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Specializes</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getKind_Specializes()
	 * @model
	 * @generated
	 */
	EList<Kind> getSpecializes();

} // Kind
