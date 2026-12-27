/**
 */
package org.nasdanika.sdk.runtime.models.core.flow;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Activity Reference</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A use of an activity that is defined somewhere else, in a catalog or in another flow. It has a
 * name and transitions of its own, and the ports and roles of its target.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.flow.ActivityReference#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getActivityReference()
 * @model
 * @generated
 */
public interface ActivityReference extends AbstractActivity {
	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(Activity)
	 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getActivityReference_Target()
	 * @model
	 * @generated
	 */
	Activity getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.flow.ActivityReference#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(Activity value);

} // ActivityReference
