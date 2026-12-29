/**
 */
package org.nasdanika.sdk.runtime.models.core.work;

import java.time.LocalDate;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Work</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something to do. Work made of other work is a project, a phase, an epic or a work package, and
 * its kind says which. A change to work is recorded in the aspects: a new stage, a new occupancy, a
 * new assignment of a role.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.Work#getDefinition <em>Definition</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.Work#getPriority <em>Priority</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.work.Work#getDeadline <em>Deadline</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getWork()
 * @model abstract="true"
 * @generated
 */
public interface Work extends AbstractWork, Workable, Kinded, Staged, Situated, Undergoer, Satisfier {
	/**
	 * Returns the value of the '<em><b>Definition</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * What this work is an instance of: a flow, or a step of one. It says how such work is done, who
	 * does it, what it needs and what can come out of it. Unset for work that is done once.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Definition</em>' reference.
	 * @see #setDefinition(AbstractActivity)
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getWork_Definition()
	 * @model
	 * @generated
	 */
	AbstractActivity getDefinition();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getDefinition <em>Definition</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Definition</em>' reference.
	 * @see #getDefinition()
	 * @generated
	 */
	void setDefinition(AbstractActivity value);

	/**
	 * Returns the value of the '<em><b>Priority</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What to do first: smaller is more important. Unset means that nobody has said.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Priority</em>' attribute.
	 * @see #setPriority(Integer)
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getWork_Priority()
	 * @model unique="false"
	 * @generated
	 */
	Integer getPriority();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getPriority <em>Priority</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Priority</em>' attribute.
	 * @see #getPriority()
	 * @generated
	 */
	void setPriority(Integer value);

	/**
	 * Returns the value of the '<em><b>Deadline</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The last day the work may end on, whatever the plan is: a date from a contract, a regulation or
	 * a promise. A new plan does not move it, and neither does the start of the work above. Null if
	 * there is none.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Deadline</em>' attribute.
	 * @see #setDeadline(LocalDate)
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkPackage#getWork_Deadline()
	 * @model unique="false" dataType="org.nasdanika.sdk.runtime.models.core.occupancy.LocalDate"
	 * @generated
	 */
	LocalDate getDeadline();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getDeadline <em>Deadline</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Deadline</em>' attribute.
	 * @see #getDeadline()
	 * @generated
	 */
	void setDeadline(LocalDate value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * Whether the work ends by its deadline, as planned: neither the work nor any of its parts is
	 * planned to end after it. True if there is no deadline, and if no end is known, since there is
	 * nothing to object to. What happened, and not what was planned, is in the history of the stages.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	boolean isWithinDeadline();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The current stage, or the first of them if the work is in several lifecycles. Null before the first sojourn.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	Stage getStage();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The day the work is planned to start: the start of its current occupancy on the calendar, or
	 * the earliest start of its parts if it has no start of its own. Null if there is no plan.
	 * <!-- end-model-doc -->
	 * @model kind="operation" dataType="org.nasdanika.sdk.runtime.models.core.occupancy.LocalDate" unique="false"
	 * @generated
	 */
	LocalDate getStart();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The last day of the work by the plan: the end of its current occupancy on the calendar, or
	 * the latest end of its parts if it has no end of its own. Null if there is no plan, and if the
	 * plan does not say.
	 * <!-- end-model-doc -->
	 * @model kind="operation" dataType="org.nasdanika.sdk.runtime.models.core.occupancy.LocalDate" unique="false"
	 * @generated
	 */
	LocalDate getEnd();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The relationships of this work that are dependencies: what has to happen before it can.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Dependency> getDependencies();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What the work was given: the relationships that are payloads, and not outputs.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Payload> getInputs();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What the work made: the relationships that are payloads and outputs.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	EList<Payload> getOutputs();

} // Work
