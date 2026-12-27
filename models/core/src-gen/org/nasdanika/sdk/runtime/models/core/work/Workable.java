/**
 */
package org.nasdanika.sdk.runtime.models.core.work;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Workable</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something there can be work on: an account, an entry, an element of a diagram, a policy, or work
 * itself.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.Workable#getWork <em>Work</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getWorkable()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface Workable extends StringIdentity {
	/**
	 * Returns the value of the '<em><b>Work</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.work.AbstractWork}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.work.AbstractWork#getSubject <em>Subject</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What there is to do on this element, and what has been done.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Work</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getWorkable_Work()
	 * @see org.nasdanika.sdk.runtime.models.core.work.AbstractWork#getSubject
	 * @model opposite="subject" containment="true" resolveProxies="true"
	 * @generated
	 */
	EList<AbstractWork> getWork();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The work on this element and the work it is made of, at any depth: each work before its
	 * parts, in the order they are kept. References to work that is somewhere else are not followed.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Work> getAllWork();

} // Workable
