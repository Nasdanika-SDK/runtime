/**
 */
package org.nasdanika.sdk.runtime.models.core.work;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Work that is somewhere else, used in this place: the work of another team in the plan of a
 * program. It says that the work belongs in this list too. What the work takes, and when it is, is
 * counted where the work is, and not here.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.WorkReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getWorkReference()
 * @model
 * @generated
 */
public interface WorkReference extends AbstractWork {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Work)
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getWorkReference_Target()
	 * @model
	 * @generated
	 */
	Work getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.work.WorkReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Work value);

} // WorkReference
