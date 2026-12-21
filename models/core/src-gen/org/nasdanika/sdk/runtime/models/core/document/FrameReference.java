/**
 */
package org.nasdanika.sdk.runtime.models.core.document;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Frame Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A frame shown again: by a table and a chart, or by two charts.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.FrameReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getFrameReference()
 * @model
 * @generated
 */
public interface FrameReference extends AbstractFrame {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Frame)
	 * @see org.nasdanika.sdk.runtime.models.core.document.DocumentPackage#getFrameReference_Target()
	 * @model
	 * @generated
	 */
	Frame getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.document.FrameReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Frame value);

} // FrameReference
