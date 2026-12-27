/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.nasdanika.sdk.runtime.models.core.accounting.*;

import org.nasdanika.sdk.runtime.models.core.base.Documented;
import org.nasdanika.sdk.runtime.models.core.base.Marked;
import org.nasdanika.sdk.runtime.models.core.base.ModelElement;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.base.NamedElement;
import org.nasdanika.sdk.runtime.models.core.base.Referrable;
import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionCatalog;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage
 * @generated
 */
public class AccountingSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static AccountingPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AccountingSwitch() {
		if (modelPackage == null) {
			modelPackage = AccountingPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case AccountingPackage.LEDGER: {
				Ledger ledger = (Ledger)theEObject;
				T result = caseLedger(ledger);
				if (result == null) result = caseDimensionCatalog(ledger);
				if (result == null) result = caseCommodityCatalog(ledger);
				if (result == null) result = caseAccountCatalog(ledger);
				if (result == null) result = caseSourceCatalog(ledger);
				if (result == null) result = caseUndergoer(ledger);
				if (result == null) result = caseWorkable(ledger);
				if (result == null) result = caseNamedElement(ledger);
				if (result == null) result = caseModelElement(ledger);
				if (result == null) result = caseNamed(ledger);
				if (result == null) result = caseStringIdentity(ledger);
				if (result == null) result = caseDocumented(ledger);
				if (result == null) result = caseMarked(ledger);
				if (result == null) result = caseReferrable(ledger);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.DATED: {
				Dated dated = (Dated)theEObject;
				T result = caseDated(dated);
				if (result == null) result = caseSituated(dated);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.COMMODITY_CATALOG: {
				CommodityCatalog commodityCatalog = (CommodityCatalog)theEObject;
				T result = caseCommodityCatalog(commodityCatalog);
				if (result == null) result = caseStringIdentity(commodityCatalog);
				if (result == null) result = caseReferrable(commodityCatalog);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.ABSTRACT_COMMODITY: {
				AbstractCommodity abstractCommodity = (AbstractCommodity)theEObject;
				T result = caseAbstractCommodity(abstractCommodity);
				if (result == null) result = caseNamedElement(abstractCommodity);
				if (result == null) result = caseModelElement(abstractCommodity);
				if (result == null) result = caseNamed(abstractCommodity);
				if (result == null) result = caseStringIdentity(abstractCommodity);
				if (result == null) result = caseDocumented(abstractCommodity);
				if (result == null) result = caseMarked(abstractCommodity);
				if (result == null) result = caseReferrable(abstractCommodity);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.COMMODITY: {
				Commodity commodity = (Commodity)theEObject;
				T result = caseCommodity(commodity);
				if (result == null) result = caseAbstractCommodity(commodity);
				if (result == null) result = caseNamedElement(commodity);
				if (result == null) result = caseModelElement(commodity);
				if (result == null) result = caseNamed(commodity);
				if (result == null) result = caseStringIdentity(commodity);
				if (result == null) result = caseDocumented(commodity);
				if (result == null) result = caseMarked(commodity);
				if (result == null) result = caseReferrable(commodity);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.COMMODITY_GROUP: {
				CommodityGroup commodityGroup = (CommodityGroup)theEObject;
				T result = caseCommodityGroup(commodityGroup);
				if (result == null) result = caseAbstractCommodity(commodityGroup);
				if (result == null) result = caseCommodityCatalog(commodityGroup);
				if (result == null) result = caseNamedElement(commodityGroup);
				if (result == null) result = caseModelElement(commodityGroup);
				if (result == null) result = caseNamed(commodityGroup);
				if (result == null) result = caseStringIdentity(commodityGroup);
				if (result == null) result = caseDocumented(commodityGroup);
				if (result == null) result = caseMarked(commodityGroup);
				if (result == null) result = caseReferrable(commodityGroup);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.COMMODITY_REFERENCE: {
				CommodityReference commodityReference = (CommodityReference)theEObject;
				T result = caseCommodityReference(commodityReference);
				if (result == null) result = caseAbstractCommodity(commodityReference);
				if (result == null) result = caseNamedElement(commodityReference);
				if (result == null) result = caseModelElement(commodityReference);
				if (result == null) result = caseNamed(commodityReference);
				if (result == null) result = caseStringIdentity(commodityReference);
				if (result == null) result = caseDocumented(commodityReference);
				if (result == null) result = caseMarked(commodityReference);
				if (result == null) result = caseReferrable(commodityReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.CONVERSION: {
				Conversion conversion = (Conversion)theEObject;
				T result = caseConversion(conversion);
				if (result == null) result = caseModelElement(conversion);
				if (result == null) result = caseDated(conversion);
				if (result == null) result = caseStringIdentity(conversion);
				if (result == null) result = caseDocumented(conversion);
				if (result == null) result = caseMarked(conversion);
				if (result == null) result = caseSituated(conversion);
				if (result == null) result = caseReferrable(conversion);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.ACCOUNT_CATALOG: {
				AccountCatalog accountCatalog = (AccountCatalog)theEObject;
				T result = caseAccountCatalog(accountCatalog);
				if (result == null) result = caseStringIdentity(accountCatalog);
				if (result == null) result = caseReferrable(accountCatalog);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.ABSTRACT_ACCOUNT: {
				AbstractAccount abstractAccount = (AbstractAccount)theEObject;
				T result = caseAbstractAccount(abstractAccount);
				if (result == null) result = caseNamedElement(abstractAccount);
				if (result == null) result = caseModelElement(abstractAccount);
				if (result == null) result = caseNamed(abstractAccount);
				if (result == null) result = caseStringIdentity(abstractAccount);
				if (result == null) result = caseDocumented(abstractAccount);
				if (result == null) result = caseMarked(abstractAccount);
				if (result == null) result = caseReferrable(abstractAccount);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.ACCOUNT: {
				Account account = (Account)theEObject;
				T result = caseAccount(account);
				if (result == null) result = caseAbstractAccount(account);
				if (result == null) result = caseAccountCatalog(account);
				if (result == null) result = caseEntryContainer(account);
				if (result == null) result = caseSituated(account);
				if (result == null) result = caseUndergoer(account);
				if (result == null) result = caseKinded(account);
				if (result == null) result = caseWorkable(account);
				if (result == null) result = caseNamedElement(account);
				if (result == null) result = caseModelElement(account);
				if (result == null) result = caseNamed(account);
				if (result == null) result = caseStringIdentity(account);
				if (result == null) result = caseDocumented(account);
				if (result == null) result = caseMarked(account);
				if (result == null) result = caseReferrable(account);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.ACCOUNT_REFERENCE: {
				AccountReference accountReference = (AccountReference)theEObject;
				T result = caseAccountReference(accountReference);
				if (result == null) result = caseAbstractAccount(accountReference);
				if (result == null) result = caseNamedElement(accountReference);
				if (result == null) result = caseModelElement(accountReference);
				if (result == null) result = caseNamed(accountReference);
				if (result == null) result = caseStringIdentity(accountReference);
				if (result == null) result = caseDocumented(accountReference);
				if (result == null) result = caseMarked(accountReference);
				if (result == null) result = caseReferrable(accountReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.SOURCE_CATALOG: {
				SourceCatalog sourceCatalog = (SourceCatalog)theEObject;
				T result = caseSourceCatalog(sourceCatalog);
				if (result == null) result = caseStringIdentity(sourceCatalog);
				if (result == null) result = caseReferrable(sourceCatalog);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.ABSTRACT_SOURCE: {
				AbstractSource abstractSource = (AbstractSource)theEObject;
				T result = caseAbstractSource(abstractSource);
				if (result == null) result = caseNamedElement(abstractSource);
				if (result == null) result = caseModelElement(abstractSource);
				if (result == null) result = caseNamed(abstractSource);
				if (result == null) result = caseStringIdentity(abstractSource);
				if (result == null) result = caseDocumented(abstractSource);
				if (result == null) result = caseMarked(abstractSource);
				if (result == null) result = caseReferrable(abstractSource);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.SOURCE: {
				Source source = (Source)theEObject;
				T result = caseSource(source);
				if (result == null) result = caseAbstractSource(source);
				if (result == null) result = caseNamedElement(source);
				if (result == null) result = caseModelElement(source);
				if (result == null) result = caseNamed(source);
				if (result == null) result = caseStringIdentity(source);
				if (result == null) result = caseDocumented(source);
				if (result == null) result = caseMarked(source);
				if (result == null) result = caseReferrable(source);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.SOURCE_GROUP: {
				SourceGroup sourceGroup = (SourceGroup)theEObject;
				T result = caseSourceGroup(sourceGroup);
				if (result == null) result = caseAbstractSource(sourceGroup);
				if (result == null) result = caseSourceCatalog(sourceGroup);
				if (result == null) result = caseNamedElement(sourceGroup);
				if (result == null) result = caseModelElement(sourceGroup);
				if (result == null) result = caseNamed(sourceGroup);
				if (result == null) result = caseStringIdentity(sourceGroup);
				if (result == null) result = caseDocumented(sourceGroup);
				if (result == null) result = caseMarked(sourceGroup);
				if (result == null) result = caseReferrable(sourceGroup);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.SOURCE_REFERENCE: {
				SourceReference sourceReference = (SourceReference)theEObject;
				T result = caseSourceReference(sourceReference);
				if (result == null) result = caseAbstractSource(sourceReference);
				if (result == null) result = caseNamedElement(sourceReference);
				if (result == null) result = caseModelElement(sourceReference);
				if (result == null) result = caseNamed(sourceReference);
				if (result == null) result = caseStringIdentity(sourceReference);
				if (result == null) result = caseDocumented(sourceReference);
				if (result == null) result = caseMarked(sourceReference);
				if (result == null) result = caseReferrable(sourceReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.ENTRY_CONTAINER: {
				EntryContainer entryContainer = (EntryContainer)theEObject;
				T result = caseEntryContainer(entryContainer);
				if (result == null) result = caseStringIdentity(entryContainer);
				if (result == null) result = caseReferrable(entryContainer);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.ENTRY: {
				Entry entry = (Entry)theEObject;
				T result = caseEntry(entry);
				if (result == null) result = caseNamedElement(entry);
				if (result == null) result = caseDated(entry);
				if (result == null) result = caseStaged(entry);
				if (result == null) result = caseWorkable(entry);
				if (result == null) result = caseModelElement(entry);
				if (result == null) result = caseNamed(entry);
				if (result == null) result = caseSituated(entry);
				if (result == null) result = caseSealedElement(entry);
				if (result == null) result = caseStringIdentity(entry);
				if (result == null) result = caseDocumented(entry);
				if (result == null) result = caseMarked(entry);
				if (result == null) result = caseAccessControlled(entry);
				if (result == null) result = caseReferrable(entry);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.ASSERTION: {
				Assertion assertion = (Assertion)theEObject;
				T result = caseAssertion(assertion);
				if (result == null) result = caseEntry(assertion);
				if (result == null) result = caseNamedElement(assertion);
				if (result == null) result = caseDated(assertion);
				if (result == null) result = caseStaged(assertion);
				if (result == null) result = caseWorkable(assertion);
				if (result == null) result = caseModelElement(assertion);
				if (result == null) result = caseNamed(assertion);
				if (result == null) result = caseSituated(assertion);
				if (result == null) result = caseSealedElement(assertion);
				if (result == null) result = caseStringIdentity(assertion);
				if (result == null) result = caseDocumented(assertion);
				if (result == null) result = caseMarked(assertion);
				if (result == null) result = caseAccessControlled(assertion);
				if (result == null) result = caseReferrable(assertion);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.TRANSACTION: {
				Transaction transaction = (Transaction)theEObject;
				T result = caseTransaction(transaction);
				if (result == null) result = caseEntry(transaction);
				if (result == null) result = caseNamedElement(transaction);
				if (result == null) result = caseDated(transaction);
				if (result == null) result = caseStaged(transaction);
				if (result == null) result = caseWorkable(transaction);
				if (result == null) result = caseModelElement(transaction);
				if (result == null) result = caseNamed(transaction);
				if (result == null) result = caseSituated(transaction);
				if (result == null) result = caseSealedElement(transaction);
				if (result == null) result = caseStringIdentity(transaction);
				if (result == null) result = caseDocumented(transaction);
				if (result == null) result = caseMarked(transaction);
				if (result == null) result = caseAccessControlled(transaction);
				if (result == null) result = caseReferrable(transaction);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.TRANSACTION_ASSERTION: {
				TransactionAssertion transactionAssertion = (TransactionAssertion)theEObject;
				T result = caseTransactionAssertion(transactionAssertion);
				if (result == null) result = caseTransaction(transactionAssertion);
				if (result == null) result = caseAssertion(transactionAssertion);
				if (result == null) result = caseEntry(transactionAssertion);
				if (result == null) result = caseNamedElement(transactionAssertion);
				if (result == null) result = caseDated(transactionAssertion);
				if (result == null) result = caseStaged(transactionAssertion);
				if (result == null) result = caseWorkable(transactionAssertion);
				if (result == null) result = caseModelElement(transactionAssertion);
				if (result == null) result = caseNamed(transactionAssertion);
				if (result == null) result = caseSituated(transactionAssertion);
				if (result == null) result = caseSealedElement(transactionAssertion);
				if (result == null) result = caseStringIdentity(transactionAssertion);
				if (result == null) result = caseDocumented(transactionAssertion);
				if (result == null) result = caseMarked(transactionAssertion);
				if (result == null) result = caseAccessControlled(transactionAssertion);
				if (result == null) result = caseReferrable(transactionAssertion);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.COMPOSITE_ASSERTION: {
				CompositeAssertion compositeAssertion = (CompositeAssertion)theEObject;
				T result = caseCompositeAssertion(compositeAssertion);
				if (result == null) result = caseAssertion(compositeAssertion);
				if (result == null) result = caseEntryContainer(compositeAssertion);
				if (result == null) result = caseEntry(compositeAssertion);
				if (result == null) result = caseNamedElement(compositeAssertion);
				if (result == null) result = caseDated(compositeAssertion);
				if (result == null) result = caseStaged(compositeAssertion);
				if (result == null) result = caseWorkable(compositeAssertion);
				if (result == null) result = caseModelElement(compositeAssertion);
				if (result == null) result = caseNamed(compositeAssertion);
				if (result == null) result = caseSituated(compositeAssertion);
				if (result == null) result = caseSealedElement(compositeAssertion);
				if (result == null) result = caseStringIdentity(compositeAssertion);
				if (result == null) result = caseDocumented(compositeAssertion);
				if (result == null) result = caseMarked(compositeAssertion);
				if (result == null) result = caseAccessControlled(compositeAssertion);
				if (result == null) result = caseReferrable(compositeAssertion);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.STATEMENT: {
				Statement statement = (Statement)theEObject;
				T result = caseStatement(statement);
				if (result == null) result = caseCompositeAssertion(statement);
				if (result == null) result = caseAssertion(statement);
				if (result == null) result = caseEntryContainer(statement);
				if (result == null) result = caseEntry(statement);
				if (result == null) result = caseNamedElement(statement);
				if (result == null) result = caseDated(statement);
				if (result == null) result = caseStaged(statement);
				if (result == null) result = caseWorkable(statement);
				if (result == null) result = caseModelElement(statement);
				if (result == null) result = caseNamed(statement);
				if (result == null) result = caseSituated(statement);
				if (result == null) result = caseSealedElement(statement);
				if (result == null) result = caseStringIdentity(statement);
				if (result == null) result = caseDocumented(statement);
				if (result == null) result = caseMarked(statement);
				if (result == null) result = caseAccessControlled(statement);
				if (result == null) result = caseReferrable(statement);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case AccountingPackage.COMPOSITE_TRANSACTION: {
				CompositeTransaction compositeTransaction = (CompositeTransaction)theEObject;
				T result = caseCompositeTransaction(compositeTransaction);
				if (result == null) result = caseTransaction(compositeTransaction);
				if (result == null) result = caseEntryContainer(compositeTransaction);
				if (result == null) result = caseEntry(compositeTransaction);
				if (result == null) result = caseNamedElement(compositeTransaction);
				if (result == null) result = caseDated(compositeTransaction);
				if (result == null) result = caseStaged(compositeTransaction);
				if (result == null) result = caseWorkable(compositeTransaction);
				if (result == null) result = caseModelElement(compositeTransaction);
				if (result == null) result = caseNamed(compositeTransaction);
				if (result == null) result = caseSituated(compositeTransaction);
				if (result == null) result = caseSealedElement(compositeTransaction);
				if (result == null) result = caseStringIdentity(compositeTransaction);
				if (result == null) result = caseDocumented(compositeTransaction);
				if (result == null) result = caseMarked(compositeTransaction);
				if (result == null) result = caseAccessControlled(compositeTransaction);
				if (result == null) result = caseReferrable(compositeTransaction);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Ledger</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Ledger</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLedger(Ledger object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Dated</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Dated</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDated(Dated object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Commodity Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Commodity Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCommodityCatalog(CommodityCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Commodity</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Commodity</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAbstractCommodity(AbstractCommodity object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Commodity</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Commodity</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCommodity(Commodity object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Commodity Group</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Commodity Group</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCommodityGroup(CommodityGroup object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Commodity Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Commodity Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCommodityReference(CommodityReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Conversion</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Conversion</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseConversion(Conversion object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Account Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Account Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAccountCatalog(AccountCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Account</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Account</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAbstractAccount(AbstractAccount object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Account</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Account</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAccount(Account object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Account Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Account Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAccountReference(AccountReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Source Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Source Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSourceCatalog(SourceCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Source</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Source</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAbstractSource(AbstractSource object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Source</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Source</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSource(Source object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Source Group</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Source Group</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSourceGroup(SourceGroup object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Source Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Source Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSourceReference(SourceReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Entry Container</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Entry Container</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEntryContainer(EntryContainer object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Entry</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Entry</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEntry(Entry object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Assertion</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Assertion</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAssertion(Assertion object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Transaction</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Transaction</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTransaction(Transaction object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Transaction Assertion</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Transaction Assertion</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTransactionAssertion(TransactionAssertion object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Composite Assertion</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Composite Assertion</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCompositeAssertion(CompositeAssertion object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Statement</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Statement</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStatement(Statement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Composite Transaction</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Composite Transaction</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCompositeTransaction(CompositeTransaction object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseReferrable(Referrable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStringIdentity(StringIdentity object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDocumented(Documented object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMarked(Marked object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseModelElement(ModelElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamed(Named object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamedElement(NamedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Dimension Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Dimension Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDimensionCatalog(DimensionCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUndergoer(Undergoer object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Workable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Workable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseWorkable(Workable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Situated</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Situated</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSituated(Situated object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Kinded</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Kinded</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseKinded(Kinded object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Access Controlled</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Access Controlled</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAccessControlled(AccessControlled object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Sealed Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Sealed Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSealedElement(SealedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Staged</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Staged</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStaged(Staged object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //AccountingSwitch
