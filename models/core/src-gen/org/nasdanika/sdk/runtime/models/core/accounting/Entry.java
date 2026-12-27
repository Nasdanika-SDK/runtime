/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Entry</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A record in an account: an assertion, a statement of fact about the account at a date, or a
 * transaction, a movement. A transaction can also be an assertion.
 * 
 * The stage is a sojourn in a stage of a lifecycle, such as scheduled, estimated, imported,
 * reviewed or reconciled, with the history of how the entry got there.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getContainer <em>Container</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getSource <em>Source</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getCommodity <em>Commodity</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getCounterparty <em>Counterparty</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getEntry()
 * @model abstract="true"
 * @generated
 */
public interface Entry extends NamedElement, Dated, Staged, Workable {
	/**
	 * Returns the value of the '<em><b>Container</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer#getEntries <em>Entries</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The account or the composite entry that contains this one. An entry in a file of its own names it there.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Container</em>' container reference.
	 * @see #setContainer(EntryContainer)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getEntry_Container()
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer#getEntries
	 * @model opposite="entries" transient="false"
	 * @generated
	 */
	EntryContainer getContainer();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getContainer <em>Container</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Container</em>' container reference.
	 * @see #getContainer()
	 * @generated
	 */
	void setContainer(EntryContainer value);

	/**
	 * Returns the value of the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Which import, statement or observation produced this entry.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Source</em>' reference.
	 * @see #setSource(Source)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getEntry_Source()
	 * @model
	 * @generated
	 */
	Source getSource();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getSource <em>Source</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source</em>' reference.
	 * @see #getSource()
	 * @generated
	 */
	void setSource(Source value);

	/**
	 * Returns the value of the '<em><b>Commodity</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The commodity. Unset means the default commodity of the account.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Commodity</em>' reference.
	 * @see #setCommodity(Commodity)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getEntry_Commodity()
	 * @model
	 * @generated
	 */
	Commodity getCommodity();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getCommodity <em>Commodity</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Commodity</em>' reference.
	 * @see #getCommodity()
	 * @generated
	 */
	void setCommodity(Commodity value);

	/**
	 * Returns the value of the '<em><b>Counterparty</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Who is on the other side: a store, an employer, a bank.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Counterparty</em>' reference.
	 * @see #setCounterparty(AbstractActor)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getEntry_Counterparty()
	 * @model
	 * @generated
	 */
	AbstractActor getCounterparty();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getCounterparty <em>Counterparty</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Counterparty</em>' reference.
	 * @see #getCounterparty()
	 * @generated
	 */
	void setCounterparty(AbstractActor value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The account of the entry, through the composite entries that contain it.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	Account getAccount();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The current stage, or the first of them if the entry is in several lifecycles. Null before the first sojourn.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	Stage getStage();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The commodity, or the default commodity of the account.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	Commodity getEffectiveCommodity();

} // Entry
