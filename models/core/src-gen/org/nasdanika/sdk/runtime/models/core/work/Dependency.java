/**
 */
package org.nasdanika.sdk.runtime.models.core.work;

import org.nasdanika.sdk.runtime.models.core.related.Relationship;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Dependency</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A dependency of the work that contains it on its target, which is work or a reference to work. A
 * relationship that says nothing about a plan, such as "duplicates" or "affects", is a plain
 * relationship, to any element.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.Dependency#getConstraint <em>Constraint</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.Dependency#getLag <em>Lag</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getDependency()
 * @model
 * @generated
 */
public interface Dependency extends Relationship {
	/**
	 * Returns the value of the '<em><b>Constraint</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Constraint</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint
	 * @see #setConstraint(TemporalConstraint)
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getDependency_Constraint()
	 * @model unique="false"
	 * @generated
	 */
	TemporalConstraint getConstraint();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.work.Dependency#getConstraint <em>Constraint</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Constraint</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint
	 * @see #getConstraint()
	 * @generated
	 */
	void setConstraint(TemporalConstraint value);

	/**
	 * Returns the value of the '<em><b>Lag</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * How long after what the constraint says, as an ISO-8601 period: P2D for two days later, and
	 * -P1W for up to a week earlier. Unset is no time at all.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Lag</em>' attribute.
	 * @see #setLag(String)
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getDependency_Lag()
	 * @model unique="false"
	 * @generated
	 */
	String getLag();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.work.Dependency#getLag <em>Lag</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Lag</em>' attribute.
	 * @see #getLag()
	 * @generated
	 */
	void setLag(String value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The work the target is, or the work it refers to. Null if it is not work.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	Work getPredecessor();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * Whether the plan of the work that contains this dependency is as the constraint says. True if
	 * one of the dates is not known, since there is nothing to object to.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	boolean isSatisfied();

} // Dependency
