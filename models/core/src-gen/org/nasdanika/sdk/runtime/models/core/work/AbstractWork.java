/**
 */
package org.nasdanika.sdk.runtime.models.core.work;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Abstract Work</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * What a list of work holds: work, or a reference to work that is somewhere else.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.AbstractWork#getSubject <em>Subject</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getAbstractWork()
 * @model abstract="true"
 * @generated
 */
public interface AbstractWork extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Subject</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.work.Workable#getWork <em>Work</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * What the work is on: an element, or the work this is a part of. Work in a file of its own
	 * names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Subject</em>' container reference.
	 * @see #setSubject(Workable)
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getAbstractWork_Subject()
	 * @see org.nasdanika.sdk.runtime.models.core.work.Workable#getWork
	 * @model opposite="work" transient="false"
	 * @generated
	 */
	Workable getSubject();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.work.AbstractWork#getSubject <em>Subject</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Subject</em>' container reference.
	 * @see #getSubject()
	 * @generated
	 */
	void setSubject(Workable value);

} // AbstractWork
