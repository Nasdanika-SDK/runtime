/**
 */
package org.nasdanika.sdk.runtime.models.core.kind;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.kind.KindReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getKindReference()
 * @model
 * @generated
 */
public interface KindReference extends AbstractKind {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Kind)
	 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#getKindReference_Target()
	 * @model
	 * @generated
	 */
	Kind getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.kind.KindReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Kind value);

} // KindReference
