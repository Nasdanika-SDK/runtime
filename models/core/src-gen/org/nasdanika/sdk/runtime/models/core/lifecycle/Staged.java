/**
 */
package org.nasdanika.sdk.runtime.models.core.lifecycle;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Staged</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * The aspect extension point: anything with a lifecycle. A domain class
 * extends this to acquire stage occupancy alongside access control,
 * sealing, and signatures. One element may participate in several
 * lifecycles (a document with an editorial and a compliance lifecycle);
 * its sojourn history is one list, its current stages one per lifecycle.
 * A Staged element with no sojourns simply has no lifecycle record yet,
 * so the aspect costs nothing until the first transition.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.Staged#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.Staged#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.lifecycle.Staged#getCurrent <em>Current</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage#getStaged()
 * @model abstract="true"
 * @generated
 */
public interface Staged extends SealedElement {
	/**
	 * Returns the value of the '<em><b>Lifecycles</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  The lifecycles this element participates in.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Lifecycles</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage#getStaged_Lifecycles()
	 * @model
	 * @generated
	 */
	EList<Lifecycle> getLifecycles();

	/**
	 * Returns the value of the '<em><b>Sojourns</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sojourns</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage#getStaged_Sojourns()
	 * @model containment="true"
	 * @generated
	 */
	EList<Sojourn> getSojourns();

	/**
	 * Returns the value of the '<em><b>Current</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.lifecycle.Stage}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * The stages the element is in: those of its sojourns that have no end, in the order of the
	 * sojourns. Computed each time it is asked for, and read-only: an element moves by a change
	 * of its sojourns. There is at most one stage for each lifecycle when the sojourns are well
	 * formed, and none before the first sojourn.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Current</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage#getStaged_Current()
	 * @model transient="true" changeable="false" volatile="true" derived="true"
	 * @generated
	 */
	EList<Stage> getCurrent();

} // Staged
