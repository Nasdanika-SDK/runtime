/**
 */
package org.nasdanika.sdk.runtime.models.core.flow;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Flow</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * An activity that is made of activities, to any depth. It starts with those that nothing in it
 * leads to.
 * 
 * Transitions of a flow to activities in it carry its inputs to them, and transitions of these
 * activities to the flow carry its outputs from them.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.flow.FlowPackage#getFlow()
 * @model
 * @generated
 */
public interface Flow extends Activity, ActivityCatalog {
} // Flow
