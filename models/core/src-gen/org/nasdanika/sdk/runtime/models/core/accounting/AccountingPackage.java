/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * <!-- begin-model-doc -->
 * Accounting: ledgers of accounts, and entries in commodities that add up to balances.
 * 
 * Accounting is a foundational model. Metrics are accounting: time spent at a step, tokens burned,
 * storage used, errors and retries are amounts booked to the components that spent them. An
 * evaluation of an AI system is accounting too: retries, tokens in and out, and latency are booked
 * at the points of a design space where they were measured, such as a large model and a small
 * one, and the balances at those points are what is compared. An architecture element is a ledger
 * with roll-ups: its build cost and running cost are the balances of its accounts, and the
 * balances of its parts roll up to it. Personal finances are the same model at the size of a
 * household, which is easy to check.
 * 
 * A ledger contains commodities, accounts and sources. An account contains entries: transactions,
 * which move amounts, and assertions, which state balances. Composite entries contain entries. A
 * statement is a composite assertion: it states the closing balance, and contains the opening
 * balance and the transactions. A year is a composite assertion that contains statements and
 * states nothing. A composite transaction is one amount made of parts, such as a receipt made of
 * line items, or a request made of calls.
 * 
 * The other nano-models do the rest:
 *   - Occupancy: an entry has a date, and can have occupancies too, for what a date does not say:
 *     the point of a design space it was measured at, or a date relative to the start of the
 *     composite entry that contains it, such as P14D. The date wins over the occupancies on the
 *     calendar.
 *   - Lifecycle: an entry is staged - scheduled, estimated, imported, reviewed, reconciled - with
 *     the history of how it got there. Entries at future dates in the scheduled and estimated
 *     stages are a forecast, and a budget.
 *   - Role: who answers for an account, such as its owners.
 *   - Kind: what an account is classified as, such as an asset or a liability.
 *   - Work: what there is to do on a ledger, an account or an entry, such as reconciling a
 *     transaction or closing a period. The work of the core model is a ledger itself, so what
 *     the work takes is booked to it, and rolls up to the ledger that the work is in.
 *   - Base: an amount or a balance can be computed by an evaluator, as a cell of a spreadsheet is
 *     computed by its formula.
 * 
 * Contained elements are resolving and know their containers, so that a ledger can be kept in many
 * files: an account in a file of its own, each statement in a file of its own, and so on down to
 * one file per transaction. A file loaded alone, such as the statement that a leg of a paycheck
 * is in, names its container, so its entries know their account. A statement is loaded when it is
 * read.
 * 
 * References are by id. Every list of contained elements is keyed by id, so a reference in a file
 * reads @accounts[id='checking'] and not @accounts.0, and survives elements added, removed and
 * reordered by hand. An id is required, and unique among the elements of its list: EMF resolves a
 * fragment whose id is missing or shared to the first element that matches, which is the wrong
 * element and no error. AccountingSupport.identify sets the missing ids, and KeySupport.check
 * reports the missing and the shared ones.
 * 
 * Rules:
 *   - Amounts are signed. Debits are positive and credits are negative, so the legs of a balanced
 *     transaction add up to zero in each commodity. Assets and expenses have positive balances,
 *     income and liabilities negative ones. The normal balance of an account says how to show it.
 *   - An entry is a record. A correction is a new entry, and the old one moves to another stage.
 *   - A transaction can have one leg. The legs on other accounts can be added later, which is how
 *     staged reconciliation works.
 *   - What is booked is the transactions that contain no transactions: the parts of a composite
 *     transaction are booked, and the composite is what they are checked against.
 *   - An assertion states the balance at the end of its day. The opening balance of November is
 *     stated on the 31st of October.
 * <!-- end-model-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/GenModel modelDirectory='/org.nasdanika.sdk.runtime.models.core/src-gen' featureDelegation='Dynamic' rootExtendsClass='org.eclipse.emf.internal.cdo.CDOObjectImpl' complianceLevel='25' suppressGenModelAnnotations='false' copyrightFields='false' operationReflection='true' importOrganizing='true' basePackage='org.nasdanika.sdk.runtime.models.core'"
 *        annotation="http://www.eclipse.org/emf/2011/Xcore Ecore='http://www.eclipse.org/emf/2002/Ecore' GenModel='http://www.eclipse.org/emf/2002/GenModel' Nasdanika='urn:org.nasdanika'"
 * @generated
 */
public interface AccountingPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "accounting";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "https://runtime.sdk.nasdanika.org/models/core/accounting";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "org.nasdanika.sdk.runtime.models.core.accounting";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	AccountingPackage eINSTANCE = org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl <em>Ledger</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getLedger()
	 * @generated
	 */
	int LEDGER = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__ID = OccupancyPackage.DIMENSION_CATALOG__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__DOCUMENTATION = OccupancyPackage.DIMENSION_CATALOG__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__DOCUMENTS = OccupancyPackage.DIMENSION_CATALOG__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__MARKERS = OccupancyPackage.DIMENSION_CATALOG__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__ICON = OccupancyPackage.DIMENSION_CATALOG__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__URIS = OccupancyPackage.DIMENSION_CATALOG__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__NAME = OccupancyPackage.DIMENSION_CATALOG__NAME;

	/**
	 * The feature id for the '<em><b>Dimensions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__DIMENSIONS = OccupancyPackage.DIMENSION_CATALOG__DIMENSIONS;

	/**
	 * The feature id for the '<em><b>Commodities</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__COMMODITIES = OccupancyPackage.DIMENSION_CATALOG_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Accounts</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__ACCOUNTS = OccupancyPackage.DIMENSION_CATALOG_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Sources</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__SOURCES = OccupancyPackage.DIMENSION_CATALOG_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Roles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__ROLES = OccupancyPackage.DIMENSION_CATALOG_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Work</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__WORK = OccupancyPackage.DIMENSION_CATALOG_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Currency</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__CURRENCY = OccupancyPackage.DIMENSION_CATALOG_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Entry Lifecycles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__ENTRY_LIFECYCLES = OccupancyPackage.DIMENSION_CATALOG_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Actors</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER__ACTORS = OccupancyPackage.DIMENSION_CATALOG_FEATURE_COUNT + 7;

	/**
	 * The number of structural features of the '<em>Ledger</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER_FEATURE_COUNT = OccupancyPackage.DIMENSION_CATALOG_FEATURE_COUNT + 8;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER___COLLECT__OBJECT_EREFERENCE_ELIST = OccupancyPackage.DIMENSION_CATALOG___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER___GET_REFERRERS__EREFERENCE = OccupancyPackage.DIMENSION_CATALOG___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER___GET_DOCUMENTATION_TEXT = OccupancyPackage.DIMENSION_CATALOG___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER___SET_DOCUMENTATION__STRING = OccupancyPackage.DIMENSION_CATALOG___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get All Work</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER___GET_ALL_WORK = OccupancyPackage.DIMENSION_CATALOG_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Balance</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER___BALANCE__STRING_COMMODITY_LOCALDATE = OccupancyPackage.DIMENSION_CATALOG_OPERATION_COUNT + 1;

	/**
	 * The number of operations of the '<em>Ledger</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEDGER_OPERATION_COUNT = OccupancyPackage.DIMENSION_CATALOG_OPERATION_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Dated <em>Dated</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Dated
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getDated()
	 * @generated
	 */
	int DATED = 1;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATED__OCCUPANCIES = OccupancyPackage.SITUATED__OCCUPANCIES;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATED__DATE = OccupancyPackage.SITUATED_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Dated</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATED_FEATURE_COUNT = OccupancyPackage.SITUATED_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Get Effective Date</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATED___GET_EFFECTIVE_DATE = OccupancyPackage.SITUATED_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Effective Occupancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATED___GET_EFFECTIVE_OCCUPANCY = OccupancyPackage.SITUATED_OPERATION_COUNT + 1;

	/**
	 * The number of operations of the '<em>Dated</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATED_OPERATION_COUNT = OccupancyPackage.SITUATED_OPERATION_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog <em>Commodity Catalog</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCommodityCatalog()
	 * @generated
	 */
	int COMMODITY_CATALOG = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_CATALOG__ID = BasePackage.STRING_IDENTITY__ID;

	/**
	 * The feature id for the '<em><b>Commodities</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_CATALOG__COMMODITIES = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Commodity Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_CATALOG_FEATURE_COUNT = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_CATALOG___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.STRING_IDENTITY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_CATALOG___GET_REFERRERS__EREFERENCE = BasePackage.STRING_IDENTITY___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Commodity Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_CATALOG_OPERATION_COUNT = BasePackage.STRING_IDENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractCommodityImpl <em>Abstract Commodity</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractCommodityImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAbstractCommodity()
	 * @generated
	 */
	int ABSTRACT_COMMODITY = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY__ID = BasePackage.NAMED_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY__DOCUMENTATION = BasePackage.NAMED_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY__DOCUMENTS = BasePackage.NAMED_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY__MARKERS = BasePackage.NAMED_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY__ICON = BasePackage.NAMED_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY__URIS = BasePackage.NAMED_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY__NAME = BasePackage.NAMED_ELEMENT__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY__CATALOG = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Abstract Commodity</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY_FEATURE_COUNT = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.NAMED_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY___GET_REFERRERS__EREFERENCE = BasePackage.NAMED_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY___GET_DOCUMENTATION_TEXT = BasePackage.NAMED_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY___SET_DOCUMENTATION__STRING = BasePackage.NAMED_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Abstract Commodity</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_COMMODITY_OPERATION_COUNT = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityImpl <em>Commodity</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCommodity()
	 * @generated
	 */
	int COMMODITY = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__ID = ABSTRACT_COMMODITY__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__DOCUMENTATION = ABSTRACT_COMMODITY__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__DOCUMENTS = ABSTRACT_COMMODITY__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__MARKERS = ABSTRACT_COMMODITY__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__ICON = ABSTRACT_COMMODITY__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__URIS = ABSTRACT_COMMODITY__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__NAME = ABSTRACT_COMMODITY__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__CATALOG = ABSTRACT_COMMODITY__CATALOG;

	/**
	 * The feature id for the '<em><b>Code</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__CODE = ABSTRACT_COMMODITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Symbol</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__SYMBOL = ABSTRACT_COMMODITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Fraction Digits</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__FRACTION_DIGITS = ABSTRACT_COMMODITY_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Conversions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY__CONVERSIONS = ABSTRACT_COMMODITY_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Commodity</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_FEATURE_COUNT = ABSTRACT_COMMODITY_FEATURE_COUNT + 4;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_COMMODITY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY___GET_REFERRERS__EREFERENCE = ABSTRACT_COMMODITY___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY___GET_DOCUMENTATION_TEXT = ABSTRACT_COMMODITY___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY___SET_DOCUMENTATION__STRING = ABSTRACT_COMMODITY___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Conversion</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY___GET_CONVERSION__COMMODITY_LOCALDATE = ABSTRACT_COMMODITY_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Convert</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY___CONVERT__BIGDECIMAL_COMMODITY_LOCALDATE = ABSTRACT_COMMODITY_OPERATION_COUNT + 1;

	/**
	 * The number of operations of the '<em>Commodity</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_OPERATION_COUNT = ABSTRACT_COMMODITY_OPERATION_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityGroupImpl <em>Commodity Group</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityGroupImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCommodityGroup()
	 * @generated
	 */
	int COMMODITY_GROUP = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP__ID = ABSTRACT_COMMODITY__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP__DOCUMENTATION = ABSTRACT_COMMODITY__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP__DOCUMENTS = ABSTRACT_COMMODITY__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP__MARKERS = ABSTRACT_COMMODITY__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP__ICON = ABSTRACT_COMMODITY__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP__URIS = ABSTRACT_COMMODITY__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP__NAME = ABSTRACT_COMMODITY__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP__CATALOG = ABSTRACT_COMMODITY__CATALOG;

	/**
	 * The feature id for the '<em><b>Commodities</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP__COMMODITIES = ABSTRACT_COMMODITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Commodity Group</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP_FEATURE_COUNT = ABSTRACT_COMMODITY_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_COMMODITY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP___GET_REFERRERS__EREFERENCE = ABSTRACT_COMMODITY___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP___GET_DOCUMENTATION_TEXT = ABSTRACT_COMMODITY___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP___SET_DOCUMENTATION__STRING = ABSTRACT_COMMODITY___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Commodity Group</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_GROUP_OPERATION_COUNT = ABSTRACT_COMMODITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityReferenceImpl <em>Commodity Reference</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityReferenceImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCommodityReference()
	 * @generated
	 */
	int COMMODITY_REFERENCE = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE__ID = ABSTRACT_COMMODITY__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE__DOCUMENTATION = ABSTRACT_COMMODITY__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE__DOCUMENTS = ABSTRACT_COMMODITY__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE__MARKERS = ABSTRACT_COMMODITY__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE__ICON = ABSTRACT_COMMODITY__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE__URIS = ABSTRACT_COMMODITY__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE__NAME = ABSTRACT_COMMODITY__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE__CATALOG = ABSTRACT_COMMODITY__CATALOG;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE__TARGET = ABSTRACT_COMMODITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Commodity Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE_FEATURE_COUNT = ABSTRACT_COMMODITY_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_COMMODITY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE___GET_REFERRERS__EREFERENCE = ABSTRACT_COMMODITY___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE___GET_DOCUMENTATION_TEXT = ABSTRACT_COMMODITY___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE___SET_DOCUMENTATION__STRING = ABSTRACT_COMMODITY___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Commodity Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMMODITY_REFERENCE_OPERATION_COUNT = ABSTRACT_COMMODITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.ConversionImpl <em>Conversion</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.ConversionImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getConversion()
	 * @generated
	 */
	int CONVERSION = 7;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__ID = BasePackage.MODEL_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__DOCUMENTATION = BasePackage.MODEL_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__DOCUMENTS = BasePackage.MODEL_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__MARKERS = BasePackage.MODEL_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__ICON = BasePackage.MODEL_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__URIS = BasePackage.MODEL_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__OCCUPANCIES = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__DATE = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__TARGET = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Buy</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__BUY = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Sell</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__SELL = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Per</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION__PER = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 5;

	/**
	 * The number of structural features of the '<em>Conversion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION_FEATURE_COUNT = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 6;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.MODEL_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION___GET_REFERRERS__EREFERENCE = BasePackage.MODEL_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION___GET_DOCUMENTATION_TEXT = BasePackage.MODEL_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION___SET_DOCUMENTATION__STRING = BasePackage.MODEL_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Effective Date</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION___GET_EFFECTIVE_DATE = BasePackage.MODEL_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Effective Occupancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION___GET_EFFECTIVE_OCCUPANCY = BasePackage.MODEL_ELEMENT_OPERATION_COUNT + 1;

	/**
	 * The number of operations of the '<em>Conversion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONVERSION_OPERATION_COUNT = BasePackage.MODEL_ELEMENT_OPERATION_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog <em>Account Catalog</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAccountCatalog()
	 * @generated
	 */
	int ACCOUNT_CATALOG = 8;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_CATALOG__ID = BasePackage.STRING_IDENTITY__ID;

	/**
	 * The feature id for the '<em><b>Accounts</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_CATALOG__ACCOUNTS = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Account Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_CATALOG_FEATURE_COUNT = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_CATALOG___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.STRING_IDENTITY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_CATALOG___GET_REFERRERS__EREFERENCE = BasePackage.STRING_IDENTITY___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Account Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_CATALOG_OPERATION_COUNT = BasePackage.STRING_IDENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractAccountImpl <em>Abstract Account</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractAccountImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAbstractAccount()
	 * @generated
	 */
	int ABSTRACT_ACCOUNT = 9;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT__ID = BasePackage.NAMED_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT__DOCUMENTATION = BasePackage.NAMED_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT__DOCUMENTS = BasePackage.NAMED_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT__MARKERS = BasePackage.NAMED_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT__ICON = BasePackage.NAMED_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT__URIS = BasePackage.NAMED_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT__NAME = BasePackage.NAMED_ELEMENT__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT__CATALOG = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Abstract Account</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT_FEATURE_COUNT = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.NAMED_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT___GET_REFERRERS__EREFERENCE = BasePackage.NAMED_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT___GET_DOCUMENTATION_TEXT = BasePackage.NAMED_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT___SET_DOCUMENTATION__STRING = BasePackage.NAMED_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Abstract Account</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_ACCOUNT_OPERATION_COUNT = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl <em>Account</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAccount()
	 * @generated
	 */
	int ACCOUNT = 10;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__ID = ABSTRACT_ACCOUNT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__DOCUMENTATION = ABSTRACT_ACCOUNT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__DOCUMENTS = ABSTRACT_ACCOUNT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__MARKERS = ABSTRACT_ACCOUNT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__ICON = ABSTRACT_ACCOUNT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__URIS = ABSTRACT_ACCOUNT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__NAME = ABSTRACT_ACCOUNT__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__CATALOG = ABSTRACT_ACCOUNT__CATALOG;

	/**
	 * The feature id for the '<em><b>Accounts</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__ACCOUNTS = ABSTRACT_ACCOUNT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Entries</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__ENTRIES = ABSTRACT_ACCOUNT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__OCCUPANCIES = ABSTRACT_ACCOUNT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Roles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__ROLES = ABSTRACT_ACCOUNT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Kinds</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__KINDS = ABSTRACT_ACCOUNT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Work</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__WORK = ABSTRACT_ACCOUNT_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Commodities</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__COMMODITIES = ABSTRACT_ACCOUNT_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Normal Balance</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT__NORMAL_BALANCE = ABSTRACT_ACCOUNT_FEATURE_COUNT + 7;

	/**
	 * The number of structural features of the '<em>Account</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_FEATURE_COUNT = ABSTRACT_ACCOUNT_FEATURE_COUNT + 8;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_ACCOUNT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT___GET_REFERRERS__EREFERENCE = ABSTRACT_ACCOUNT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT___GET_DOCUMENTATION_TEXT = ABSTRACT_ACCOUNT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT___SET_DOCUMENTATION__STRING = ABSTRACT_ACCOUNT___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get All Entries</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT___GET_ALL_ENTRIES = ABSTRACT_ACCOUNT_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get All Work</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT___GET_ALL_WORK = ABSTRACT_ACCOUNT_OPERATION_COUNT + 1;

	/**
	 * The operation id for the '<em>Get Ledger</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT___GET_LEDGER = ABSTRACT_ACCOUNT_OPERATION_COUNT + 2;

	/**
	 * The operation id for the '<em>Get Default Commodity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT___GET_DEFAULT_COMMODITY = ABSTRACT_ACCOUNT_OPERATION_COUNT + 3;

	/**
	 * The operation id for the '<em>Get Effective Normal Balance</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT___GET_EFFECTIVE_NORMAL_BALANCE = ABSTRACT_ACCOUNT_OPERATION_COUNT + 4;

	/**
	 * The operation id for the '<em>Balance</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT___BALANCE__COMMODITY_LOCALDATE = ABSTRACT_ACCOUNT_OPERATION_COUNT + 5;

	/**
	 * The number of operations of the '<em>Account</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_OPERATION_COUNT = ABSTRACT_ACCOUNT_OPERATION_COUNT + 6;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountReferenceImpl <em>Account Reference</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountReferenceImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAccountReference()
	 * @generated
	 */
	int ACCOUNT_REFERENCE = 11;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE__ID = ABSTRACT_ACCOUNT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE__DOCUMENTATION = ABSTRACT_ACCOUNT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE__DOCUMENTS = ABSTRACT_ACCOUNT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE__MARKERS = ABSTRACT_ACCOUNT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE__ICON = ABSTRACT_ACCOUNT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE__URIS = ABSTRACT_ACCOUNT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE__NAME = ABSTRACT_ACCOUNT__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE__CATALOG = ABSTRACT_ACCOUNT__CATALOG;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE__TARGET = ABSTRACT_ACCOUNT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Account Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE_FEATURE_COUNT = ABSTRACT_ACCOUNT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_ACCOUNT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE___GET_REFERRERS__EREFERENCE = ABSTRACT_ACCOUNT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE___GET_DOCUMENTATION_TEXT = ABSTRACT_ACCOUNT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE___SET_DOCUMENTATION__STRING = ABSTRACT_ACCOUNT___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Account Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCOUNT_REFERENCE_OPERATION_COUNT = ABSTRACT_ACCOUNT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog <em>Source Catalog</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getSourceCatalog()
	 * @generated
	 */
	int SOURCE_CATALOG = 12;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_CATALOG__ID = BasePackage.STRING_IDENTITY__ID;

	/**
	 * The feature id for the '<em><b>Sources</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_CATALOG__SOURCES = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Source Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_CATALOG_FEATURE_COUNT = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_CATALOG___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.STRING_IDENTITY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_CATALOG___GET_REFERRERS__EREFERENCE = BasePackage.STRING_IDENTITY___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Source Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_CATALOG_OPERATION_COUNT = BasePackage.STRING_IDENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractSourceImpl <em>Abstract Source</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractSourceImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAbstractSource()
	 * @generated
	 */
	int ABSTRACT_SOURCE = 13;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE__ID = BasePackage.NAMED_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE__DOCUMENTATION = BasePackage.NAMED_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE__DOCUMENTS = BasePackage.NAMED_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE__MARKERS = BasePackage.NAMED_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE__ICON = BasePackage.NAMED_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE__URIS = BasePackage.NAMED_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE__NAME = BasePackage.NAMED_ELEMENT__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE__CATALOG = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Abstract Source</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE_FEATURE_COUNT = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.NAMED_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE___GET_REFERRERS__EREFERENCE = BasePackage.NAMED_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE___GET_DOCUMENTATION_TEXT = BasePackage.NAMED_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE___SET_DOCUMENTATION__STRING = BasePackage.NAMED_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Abstract Source</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_SOURCE_OPERATION_COUNT = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceImpl <em>Source</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getSource()
	 * @generated
	 */
	int SOURCE = 14;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE__ID = ABSTRACT_SOURCE__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE__DOCUMENTATION = ABSTRACT_SOURCE__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE__DOCUMENTS = ABSTRACT_SOURCE__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE__MARKERS = ABSTRACT_SOURCE__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE__ICON = ABSTRACT_SOURCE__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE__URIS = ABSTRACT_SOURCE__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE__NAME = ABSTRACT_SOURCE__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE__CATALOG = ABSTRACT_SOURCE__CATALOG;

	/**
	 * The feature id for the '<em><b>Location</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE__LOCATION = ABSTRACT_SOURCE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE__FORMAT = ABSTRACT_SOURCE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Imported At</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE__IMPORTED_AT = ABSTRACT_SOURCE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Source</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_FEATURE_COUNT = ABSTRACT_SOURCE_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_SOURCE___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE___GET_REFERRERS__EREFERENCE = ABSTRACT_SOURCE___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE___GET_DOCUMENTATION_TEXT = ABSTRACT_SOURCE___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE___SET_DOCUMENTATION__STRING = ABSTRACT_SOURCE___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Source</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_OPERATION_COUNT = ABSTRACT_SOURCE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceGroupImpl <em>Source Group</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceGroupImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getSourceGroup()
	 * @generated
	 */
	int SOURCE_GROUP = 15;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP__ID = ABSTRACT_SOURCE__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP__DOCUMENTATION = ABSTRACT_SOURCE__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP__DOCUMENTS = ABSTRACT_SOURCE__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP__MARKERS = ABSTRACT_SOURCE__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP__ICON = ABSTRACT_SOURCE__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP__URIS = ABSTRACT_SOURCE__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP__NAME = ABSTRACT_SOURCE__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP__CATALOG = ABSTRACT_SOURCE__CATALOG;

	/**
	 * The feature id for the '<em><b>Sources</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP__SOURCES = ABSTRACT_SOURCE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Source Group</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP_FEATURE_COUNT = ABSTRACT_SOURCE_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_SOURCE___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP___GET_REFERRERS__EREFERENCE = ABSTRACT_SOURCE___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP___GET_DOCUMENTATION_TEXT = ABSTRACT_SOURCE___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP___SET_DOCUMENTATION__STRING = ABSTRACT_SOURCE___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Source Group</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_GROUP_OPERATION_COUNT = ABSTRACT_SOURCE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceReferenceImpl <em>Source Reference</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceReferenceImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getSourceReference()
	 * @generated
	 */
	int SOURCE_REFERENCE = 16;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE__ID = ABSTRACT_SOURCE__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE__DOCUMENTATION = ABSTRACT_SOURCE__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE__DOCUMENTS = ABSTRACT_SOURCE__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE__MARKERS = ABSTRACT_SOURCE__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE__ICON = ABSTRACT_SOURCE__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE__URIS = ABSTRACT_SOURCE__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE__NAME = ABSTRACT_SOURCE__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE__CATALOG = ABSTRACT_SOURCE__CATALOG;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE__TARGET = ABSTRACT_SOURCE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Source Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE_FEATURE_COUNT = ABSTRACT_SOURCE_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_SOURCE___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE___GET_REFERRERS__EREFERENCE = ABSTRACT_SOURCE___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE___GET_DOCUMENTATION_TEXT = ABSTRACT_SOURCE___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE___SET_DOCUMENTATION__STRING = ABSTRACT_SOURCE___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Source Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_REFERENCE_OPERATION_COUNT = ABSTRACT_SOURCE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer <em>Entry Container</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getEntryContainer()
	 * @generated
	 */
	int ENTRY_CONTAINER = 17;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_CONTAINER__ID = BasePackage.STRING_IDENTITY__ID;

	/**
	 * The feature id for the '<em><b>Entries</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_CONTAINER__ENTRIES = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Entry Container</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_CONTAINER_FEATURE_COUNT = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_CONTAINER___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.STRING_IDENTITY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_CONTAINER___GET_REFERRERS__EREFERENCE = BasePackage.STRING_IDENTITY___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get All Entries</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_CONTAINER___GET_ALL_ENTRIES = BasePackage.STRING_IDENTITY_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Entry Container</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_CONTAINER_OPERATION_COUNT = BasePackage.STRING_IDENTITY_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl <em>Entry</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getEntry()
	 * @generated
	 */
	int ENTRY = 18;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__ID = BasePackage.NAMED_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__DOCUMENTATION = BasePackage.NAMED_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__DOCUMENTS = BasePackage.NAMED_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__MARKERS = BasePackage.NAMED_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__ICON = BasePackage.NAMED_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__URIS = BasePackage.NAMED_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__NAME = BasePackage.NAMED_ELEMENT__NAME;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__OCCUPANCIES = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__DATE = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Access Control</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__ACCESS_CONTROL = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Encrypted Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__ENCRYPTED_FEATURES = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Variant Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__VARIANT_FEATURES = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Signatures</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__SIGNATURES = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Lifecycles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__LIFECYCLES = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Sojourns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__SOJOURNS = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 7;

	/**
	 * The feature id for the '<em><b>Current</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__CURRENT = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 8;

	/**
	 * The feature id for the '<em><b>Work</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__WORK = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 9;

	/**
	 * The feature id for the '<em><b>Container</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__CONTAINER = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 10;

	/**
	 * The feature id for the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__SOURCE = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 11;

	/**
	 * The feature id for the '<em><b>Commodity</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__COMMODITY = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 12;

	/**
	 * The feature id for the '<em><b>Counterparty</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY__COUNTERPARTY = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 13;

	/**
	 * The number of structural features of the '<em>Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_FEATURE_COUNT = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 14;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.NAMED_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY___GET_REFERRERS__EREFERENCE = BasePackage.NAMED_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY___GET_DOCUMENTATION_TEXT = BasePackage.NAMED_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY___SET_DOCUMENTATION__STRING = BasePackage.NAMED_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Effective Date</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY___GET_EFFECTIVE_DATE = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Effective Occupancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY___GET_EFFECTIVE_OCCUPANCY = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 1;

	/**
	 * The operation id for the '<em>Get All Work</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY___GET_ALL_WORK = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 2;

	/**
	 * The operation id for the '<em>Get Account</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY___GET_ACCOUNT = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 3;

	/**
	 * The operation id for the '<em>Get Stage</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY___GET_STAGE = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 4;

	/**
	 * The operation id for the '<em>Get Effective Commodity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY___GET_EFFECTIVE_COMMODITY = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 5;

	/**
	 * The number of operations of the '<em>Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_OPERATION_COUNT = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 6;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AssertionImpl <em>Assertion</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AssertionImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAssertion()
	 * @generated
	 */
	int ASSERTION = 19;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__ID = ENTRY__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__DOCUMENTATION = ENTRY__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__DOCUMENTS = ENTRY__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__MARKERS = ENTRY__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__ICON = ENTRY__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__URIS = ENTRY__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__NAME = ENTRY__NAME;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__OCCUPANCIES = ENTRY__OCCUPANCIES;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__DATE = ENTRY__DATE;

	/**
	 * The feature id for the '<em><b>Access Control</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__ACCESS_CONTROL = ENTRY__ACCESS_CONTROL;

	/**
	 * The feature id for the '<em><b>Encrypted Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__ENCRYPTED_FEATURES = ENTRY__ENCRYPTED_FEATURES;

	/**
	 * The feature id for the '<em><b>Variant Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__VARIANT_FEATURES = ENTRY__VARIANT_FEATURES;

	/**
	 * The feature id for the '<em><b>Signatures</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__SIGNATURES = ENTRY__SIGNATURES;

	/**
	 * The feature id for the '<em><b>Lifecycles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__LIFECYCLES = ENTRY__LIFECYCLES;

	/**
	 * The feature id for the '<em><b>Sojourns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__SOJOURNS = ENTRY__SOJOURNS;

	/**
	 * The feature id for the '<em><b>Current</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__CURRENT = ENTRY__CURRENT;

	/**
	 * The feature id for the '<em><b>Work</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__WORK = ENTRY__WORK;

	/**
	 * The feature id for the '<em><b>Container</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__CONTAINER = ENTRY__CONTAINER;

	/**
	 * The feature id for the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__SOURCE = ENTRY__SOURCE;

	/**
	 * The feature id for the '<em><b>Commodity</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__COMMODITY = ENTRY__COMMODITY;

	/**
	 * The feature id for the '<em><b>Counterparty</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__COUNTERPARTY = ENTRY__COUNTERPARTY;

	/**
	 * The feature id for the '<em><b>Balance</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__BALANCE = ENTRY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Balance Evaluator</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION__BALANCE_EVALUATOR = ENTRY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Assertion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION_FEATURE_COUNT = ENTRY_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION___COLLECT__OBJECT_EREFERENCE_ELIST = ENTRY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION___GET_REFERRERS__EREFERENCE = ENTRY___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION___GET_DOCUMENTATION_TEXT = ENTRY___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION___SET_DOCUMENTATION__STRING = ENTRY___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Effective Date</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION___GET_EFFECTIVE_DATE = ENTRY___GET_EFFECTIVE_DATE;

	/**
	 * The operation id for the '<em>Get Effective Occupancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION___GET_EFFECTIVE_OCCUPANCY = ENTRY___GET_EFFECTIVE_OCCUPANCY;

	/**
	 * The operation id for the '<em>Get All Work</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION___GET_ALL_WORK = ENTRY___GET_ALL_WORK;

	/**
	 * The operation id for the '<em>Get Account</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION___GET_ACCOUNT = ENTRY___GET_ACCOUNT;

	/**
	 * The operation id for the '<em>Get Stage</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION___GET_STAGE = ENTRY___GET_STAGE;

	/**
	 * The operation id for the '<em>Get Effective Commodity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION___GET_EFFECTIVE_COMMODITY = ENTRY___GET_EFFECTIVE_COMMODITY;

	/**
	 * The operation id for the '<em>Get Effective Balance</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION___GET_EFFECTIVE_BALANCE = ENTRY_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Assertion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERTION_OPERATION_COUNT = ENTRY_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionImpl <em>Transaction</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getTransaction()
	 * @generated
	 */
	int TRANSACTION = 20;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__ID = ENTRY__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__DOCUMENTATION = ENTRY__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__DOCUMENTS = ENTRY__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__MARKERS = ENTRY__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__ICON = ENTRY__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__URIS = ENTRY__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__NAME = ENTRY__NAME;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__OCCUPANCIES = ENTRY__OCCUPANCIES;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__DATE = ENTRY__DATE;

	/**
	 * The feature id for the '<em><b>Access Control</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__ACCESS_CONTROL = ENTRY__ACCESS_CONTROL;

	/**
	 * The feature id for the '<em><b>Encrypted Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__ENCRYPTED_FEATURES = ENTRY__ENCRYPTED_FEATURES;

	/**
	 * The feature id for the '<em><b>Variant Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__VARIANT_FEATURES = ENTRY__VARIANT_FEATURES;

	/**
	 * The feature id for the '<em><b>Signatures</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__SIGNATURES = ENTRY__SIGNATURES;

	/**
	 * The feature id for the '<em><b>Lifecycles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__LIFECYCLES = ENTRY__LIFECYCLES;

	/**
	 * The feature id for the '<em><b>Sojourns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__SOJOURNS = ENTRY__SOJOURNS;

	/**
	 * The feature id for the '<em><b>Current</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__CURRENT = ENTRY__CURRENT;

	/**
	 * The feature id for the '<em><b>Work</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__WORK = ENTRY__WORK;

	/**
	 * The feature id for the '<em><b>Container</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__CONTAINER = ENTRY__CONTAINER;

	/**
	 * The feature id for the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__SOURCE = ENTRY__SOURCE;

	/**
	 * The feature id for the '<em><b>Commodity</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__COMMODITY = ENTRY__COMMODITY;

	/**
	 * The feature id for the '<em><b>Counterparty</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__COUNTERPARTY = ENTRY__COUNTERPARTY;

	/**
	 * The feature id for the '<em><b>Amount</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__AMOUNT = ENTRY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Amount Evaluator</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__AMOUNT_EVALUATOR = ENTRY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Correspondents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION__CORRESPONDENTS = ENTRY_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Transaction</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_FEATURE_COUNT = ENTRY_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___COLLECT__OBJECT_EREFERENCE_ELIST = ENTRY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___GET_REFERRERS__EREFERENCE = ENTRY___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___GET_DOCUMENTATION_TEXT = ENTRY___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___SET_DOCUMENTATION__STRING = ENTRY___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Effective Date</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___GET_EFFECTIVE_DATE = ENTRY___GET_EFFECTIVE_DATE;

	/**
	 * The operation id for the '<em>Get Effective Occupancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___GET_EFFECTIVE_OCCUPANCY = ENTRY___GET_EFFECTIVE_OCCUPANCY;

	/**
	 * The operation id for the '<em>Get All Work</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___GET_ALL_WORK = ENTRY___GET_ALL_WORK;

	/**
	 * The operation id for the '<em>Get Account</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___GET_ACCOUNT = ENTRY___GET_ACCOUNT;

	/**
	 * The operation id for the '<em>Get Stage</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___GET_STAGE = ENTRY___GET_STAGE;

	/**
	 * The operation id for the '<em>Get Effective Commodity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___GET_EFFECTIVE_COMMODITY = ENTRY___GET_EFFECTIVE_COMMODITY;

	/**
	 * The operation id for the '<em>Get Effective Amount</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___GET_EFFECTIVE_AMOUNT = ENTRY_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Legs</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION___GET_LEGS = ENTRY_OPERATION_COUNT + 1;

	/**
	 * The number of operations of the '<em>Transaction</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_OPERATION_COUNT = ENTRY_OPERATION_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionAssertionImpl <em>Transaction Assertion</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionAssertionImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getTransactionAssertion()
	 * @generated
	 */
	int TRANSACTION_ASSERTION = 21;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__ID = TRANSACTION__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__DOCUMENTATION = TRANSACTION__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__DOCUMENTS = TRANSACTION__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__MARKERS = TRANSACTION__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__ICON = TRANSACTION__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__URIS = TRANSACTION__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__NAME = TRANSACTION__NAME;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__OCCUPANCIES = TRANSACTION__OCCUPANCIES;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__DATE = TRANSACTION__DATE;

	/**
	 * The feature id for the '<em><b>Access Control</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__ACCESS_CONTROL = TRANSACTION__ACCESS_CONTROL;

	/**
	 * The feature id for the '<em><b>Encrypted Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__ENCRYPTED_FEATURES = TRANSACTION__ENCRYPTED_FEATURES;

	/**
	 * The feature id for the '<em><b>Variant Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__VARIANT_FEATURES = TRANSACTION__VARIANT_FEATURES;

	/**
	 * The feature id for the '<em><b>Signatures</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__SIGNATURES = TRANSACTION__SIGNATURES;

	/**
	 * The feature id for the '<em><b>Lifecycles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__LIFECYCLES = TRANSACTION__LIFECYCLES;

	/**
	 * The feature id for the '<em><b>Sojourns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__SOJOURNS = TRANSACTION__SOJOURNS;

	/**
	 * The feature id for the '<em><b>Current</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__CURRENT = TRANSACTION__CURRENT;

	/**
	 * The feature id for the '<em><b>Work</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__WORK = TRANSACTION__WORK;

	/**
	 * The feature id for the '<em><b>Container</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__CONTAINER = TRANSACTION__CONTAINER;

	/**
	 * The feature id for the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__SOURCE = TRANSACTION__SOURCE;

	/**
	 * The feature id for the '<em><b>Commodity</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__COMMODITY = TRANSACTION__COMMODITY;

	/**
	 * The feature id for the '<em><b>Counterparty</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__COUNTERPARTY = TRANSACTION__COUNTERPARTY;

	/**
	 * The feature id for the '<em><b>Amount</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__AMOUNT = TRANSACTION__AMOUNT;

	/**
	 * The feature id for the '<em><b>Amount Evaluator</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__AMOUNT_EVALUATOR = TRANSACTION__AMOUNT_EVALUATOR;

	/**
	 * The feature id for the '<em><b>Correspondents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__CORRESPONDENTS = TRANSACTION__CORRESPONDENTS;

	/**
	 * The feature id for the '<em><b>Balance</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__BALANCE = TRANSACTION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Balance Evaluator</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION__BALANCE_EVALUATOR = TRANSACTION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Transaction Assertion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION_FEATURE_COUNT = TRANSACTION_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___COLLECT__OBJECT_EREFERENCE_ELIST = TRANSACTION___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___GET_REFERRERS__EREFERENCE = TRANSACTION___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___GET_DOCUMENTATION_TEXT = TRANSACTION___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___SET_DOCUMENTATION__STRING = TRANSACTION___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Effective Date</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___GET_EFFECTIVE_DATE = TRANSACTION___GET_EFFECTIVE_DATE;

	/**
	 * The operation id for the '<em>Get Effective Occupancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___GET_EFFECTIVE_OCCUPANCY = TRANSACTION___GET_EFFECTIVE_OCCUPANCY;

	/**
	 * The operation id for the '<em>Get All Work</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___GET_ALL_WORK = TRANSACTION___GET_ALL_WORK;

	/**
	 * The operation id for the '<em>Get Account</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___GET_ACCOUNT = TRANSACTION___GET_ACCOUNT;

	/**
	 * The operation id for the '<em>Get Stage</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___GET_STAGE = TRANSACTION___GET_STAGE;

	/**
	 * The operation id for the '<em>Get Effective Commodity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___GET_EFFECTIVE_COMMODITY = TRANSACTION___GET_EFFECTIVE_COMMODITY;

	/**
	 * The operation id for the '<em>Get Effective Amount</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___GET_EFFECTIVE_AMOUNT = TRANSACTION___GET_EFFECTIVE_AMOUNT;

	/**
	 * The operation id for the '<em>Get Legs</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___GET_LEGS = TRANSACTION___GET_LEGS;

	/**
	 * The operation id for the '<em>Get Effective Balance</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION___GET_EFFECTIVE_BALANCE = TRANSACTION_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Transaction Assertion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRANSACTION_ASSERTION_OPERATION_COUNT = TRANSACTION_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CompositeAssertionImpl <em>Composite Assertion</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.CompositeAssertionImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCompositeAssertion()
	 * @generated
	 */
	int COMPOSITE_ASSERTION = 22;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__ID = ASSERTION__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__DOCUMENTATION = ASSERTION__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__DOCUMENTS = ASSERTION__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__MARKERS = ASSERTION__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__ICON = ASSERTION__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__URIS = ASSERTION__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__NAME = ASSERTION__NAME;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__OCCUPANCIES = ASSERTION__OCCUPANCIES;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__DATE = ASSERTION__DATE;

	/**
	 * The feature id for the '<em><b>Access Control</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__ACCESS_CONTROL = ASSERTION__ACCESS_CONTROL;

	/**
	 * The feature id for the '<em><b>Encrypted Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__ENCRYPTED_FEATURES = ASSERTION__ENCRYPTED_FEATURES;

	/**
	 * The feature id for the '<em><b>Variant Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__VARIANT_FEATURES = ASSERTION__VARIANT_FEATURES;

	/**
	 * The feature id for the '<em><b>Signatures</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__SIGNATURES = ASSERTION__SIGNATURES;

	/**
	 * The feature id for the '<em><b>Lifecycles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__LIFECYCLES = ASSERTION__LIFECYCLES;

	/**
	 * The feature id for the '<em><b>Sojourns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__SOJOURNS = ASSERTION__SOJOURNS;

	/**
	 * The feature id for the '<em><b>Current</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__CURRENT = ASSERTION__CURRENT;

	/**
	 * The feature id for the '<em><b>Work</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__WORK = ASSERTION__WORK;

	/**
	 * The feature id for the '<em><b>Container</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__CONTAINER = ASSERTION__CONTAINER;

	/**
	 * The feature id for the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__SOURCE = ASSERTION__SOURCE;

	/**
	 * The feature id for the '<em><b>Commodity</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__COMMODITY = ASSERTION__COMMODITY;

	/**
	 * The feature id for the '<em><b>Counterparty</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__COUNTERPARTY = ASSERTION__COUNTERPARTY;

	/**
	 * The feature id for the '<em><b>Balance</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__BALANCE = ASSERTION__BALANCE;

	/**
	 * The feature id for the '<em><b>Balance Evaluator</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__BALANCE_EVALUATOR = ASSERTION__BALANCE_EVALUATOR;

	/**
	 * The feature id for the '<em><b>Entries</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION__ENTRIES = ASSERTION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Composite Assertion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION_FEATURE_COUNT = ASSERTION_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___COLLECT__OBJECT_EREFERENCE_ELIST = ASSERTION___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_REFERRERS__EREFERENCE = ASSERTION___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_DOCUMENTATION_TEXT = ASSERTION___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___SET_DOCUMENTATION__STRING = ASSERTION___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Effective Date</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_EFFECTIVE_DATE = ASSERTION___GET_EFFECTIVE_DATE;

	/**
	 * The operation id for the '<em>Get Effective Occupancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_EFFECTIVE_OCCUPANCY = ASSERTION___GET_EFFECTIVE_OCCUPANCY;

	/**
	 * The operation id for the '<em>Get All Work</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_ALL_WORK = ASSERTION___GET_ALL_WORK;

	/**
	 * The operation id for the '<em>Get Account</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_ACCOUNT = ASSERTION___GET_ACCOUNT;

	/**
	 * The operation id for the '<em>Get Stage</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_STAGE = ASSERTION___GET_STAGE;

	/**
	 * The operation id for the '<em>Get Effective Commodity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_EFFECTIVE_COMMODITY = ASSERTION___GET_EFFECTIVE_COMMODITY;

	/**
	 * The operation id for the '<em>Get Effective Balance</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_EFFECTIVE_BALANCE = ASSERTION___GET_EFFECTIVE_BALANCE;

	/**
	 * The operation id for the '<em>Get All Entries</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_ALL_ENTRIES = ASSERTION_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Opening</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_OPENING = ASSERTION_OPERATION_COUNT + 1;

	/**
	 * The operation id for the '<em>Get Start</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_START = ASSERTION_OPERATION_COUNT + 2;

	/**
	 * The operation id for the '<em>Get Discrepancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION___GET_DISCREPANCY = ASSERTION_OPERATION_COUNT + 3;

	/**
	 * The number of operations of the '<em>Composite Assertion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_ASSERTION_OPERATION_COUNT = ASSERTION_OPERATION_COUNT + 4;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.StatementImpl <em>Statement</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.StatementImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getStatement()
	 * @generated
	 */
	int STATEMENT = 23;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__ID = COMPOSITE_ASSERTION__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__DOCUMENTATION = COMPOSITE_ASSERTION__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__DOCUMENTS = COMPOSITE_ASSERTION__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__MARKERS = COMPOSITE_ASSERTION__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__ICON = COMPOSITE_ASSERTION__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__URIS = COMPOSITE_ASSERTION__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__NAME = COMPOSITE_ASSERTION__NAME;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__OCCUPANCIES = COMPOSITE_ASSERTION__OCCUPANCIES;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__DATE = COMPOSITE_ASSERTION__DATE;

	/**
	 * The feature id for the '<em><b>Access Control</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__ACCESS_CONTROL = COMPOSITE_ASSERTION__ACCESS_CONTROL;

	/**
	 * The feature id for the '<em><b>Encrypted Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__ENCRYPTED_FEATURES = COMPOSITE_ASSERTION__ENCRYPTED_FEATURES;

	/**
	 * The feature id for the '<em><b>Variant Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__VARIANT_FEATURES = COMPOSITE_ASSERTION__VARIANT_FEATURES;

	/**
	 * The feature id for the '<em><b>Signatures</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__SIGNATURES = COMPOSITE_ASSERTION__SIGNATURES;

	/**
	 * The feature id for the '<em><b>Lifecycles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__LIFECYCLES = COMPOSITE_ASSERTION__LIFECYCLES;

	/**
	 * The feature id for the '<em><b>Sojourns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__SOJOURNS = COMPOSITE_ASSERTION__SOJOURNS;

	/**
	 * The feature id for the '<em><b>Current</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__CURRENT = COMPOSITE_ASSERTION__CURRENT;

	/**
	 * The feature id for the '<em><b>Work</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__WORK = COMPOSITE_ASSERTION__WORK;

	/**
	 * The feature id for the '<em><b>Container</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__CONTAINER = COMPOSITE_ASSERTION__CONTAINER;

	/**
	 * The feature id for the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__SOURCE = COMPOSITE_ASSERTION__SOURCE;

	/**
	 * The feature id for the '<em><b>Commodity</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__COMMODITY = COMPOSITE_ASSERTION__COMMODITY;

	/**
	 * The feature id for the '<em><b>Counterparty</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__COUNTERPARTY = COMPOSITE_ASSERTION__COUNTERPARTY;

	/**
	 * The feature id for the '<em><b>Balance</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__BALANCE = COMPOSITE_ASSERTION__BALANCE;

	/**
	 * The feature id for the '<em><b>Balance Evaluator</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__BALANCE_EVALUATOR = COMPOSITE_ASSERTION__BALANCE_EVALUATOR;

	/**
	 * The feature id for the '<em><b>Entries</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__ENTRIES = COMPOSITE_ASSERTION__ENTRIES;

	/**
	 * The feature id for the '<em><b>Number</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT__NUMBER = COMPOSITE_ASSERTION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Statement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT_FEATURE_COUNT = COMPOSITE_ASSERTION_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___COLLECT__OBJECT_EREFERENCE_ELIST = COMPOSITE_ASSERTION___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_REFERRERS__EREFERENCE = COMPOSITE_ASSERTION___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_DOCUMENTATION_TEXT = COMPOSITE_ASSERTION___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___SET_DOCUMENTATION__STRING = COMPOSITE_ASSERTION___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Effective Date</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_EFFECTIVE_DATE = COMPOSITE_ASSERTION___GET_EFFECTIVE_DATE;

	/**
	 * The operation id for the '<em>Get Effective Occupancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_EFFECTIVE_OCCUPANCY = COMPOSITE_ASSERTION___GET_EFFECTIVE_OCCUPANCY;

	/**
	 * The operation id for the '<em>Get All Work</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_ALL_WORK = COMPOSITE_ASSERTION___GET_ALL_WORK;

	/**
	 * The operation id for the '<em>Get Account</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_ACCOUNT = COMPOSITE_ASSERTION___GET_ACCOUNT;

	/**
	 * The operation id for the '<em>Get Stage</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_STAGE = COMPOSITE_ASSERTION___GET_STAGE;

	/**
	 * The operation id for the '<em>Get Effective Commodity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_EFFECTIVE_COMMODITY = COMPOSITE_ASSERTION___GET_EFFECTIVE_COMMODITY;

	/**
	 * The operation id for the '<em>Get Effective Balance</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_EFFECTIVE_BALANCE = COMPOSITE_ASSERTION___GET_EFFECTIVE_BALANCE;

	/**
	 * The operation id for the '<em>Get All Entries</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_ALL_ENTRIES = COMPOSITE_ASSERTION___GET_ALL_ENTRIES;

	/**
	 * The operation id for the '<em>Get Opening</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_OPENING = COMPOSITE_ASSERTION___GET_OPENING;

	/**
	 * The operation id for the '<em>Get Start</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_START = COMPOSITE_ASSERTION___GET_START;

	/**
	 * The operation id for the '<em>Get Discrepancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT___GET_DISCREPANCY = COMPOSITE_ASSERTION___GET_DISCREPANCY;

	/**
	 * The number of operations of the '<em>Statement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT_OPERATION_COUNT = COMPOSITE_ASSERTION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CompositeTransactionImpl <em>Composite Transaction</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.CompositeTransactionImpl
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCompositeTransaction()
	 * @generated
	 */
	int COMPOSITE_TRANSACTION = 24;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__ID = TRANSACTION__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__DOCUMENTATION = TRANSACTION__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__DOCUMENTS = TRANSACTION__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__MARKERS = TRANSACTION__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__ICON = TRANSACTION__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__URIS = TRANSACTION__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__NAME = TRANSACTION__NAME;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__OCCUPANCIES = TRANSACTION__OCCUPANCIES;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__DATE = TRANSACTION__DATE;

	/**
	 * The feature id for the '<em><b>Access Control</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__ACCESS_CONTROL = TRANSACTION__ACCESS_CONTROL;

	/**
	 * The feature id for the '<em><b>Encrypted Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__ENCRYPTED_FEATURES = TRANSACTION__ENCRYPTED_FEATURES;

	/**
	 * The feature id for the '<em><b>Variant Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__VARIANT_FEATURES = TRANSACTION__VARIANT_FEATURES;

	/**
	 * The feature id for the '<em><b>Signatures</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__SIGNATURES = TRANSACTION__SIGNATURES;

	/**
	 * The feature id for the '<em><b>Lifecycles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__LIFECYCLES = TRANSACTION__LIFECYCLES;

	/**
	 * The feature id for the '<em><b>Sojourns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__SOJOURNS = TRANSACTION__SOJOURNS;

	/**
	 * The feature id for the '<em><b>Current</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__CURRENT = TRANSACTION__CURRENT;

	/**
	 * The feature id for the '<em><b>Work</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__WORK = TRANSACTION__WORK;

	/**
	 * The feature id for the '<em><b>Container</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__CONTAINER = TRANSACTION__CONTAINER;

	/**
	 * The feature id for the '<em><b>Source</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__SOURCE = TRANSACTION__SOURCE;

	/**
	 * The feature id for the '<em><b>Commodity</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__COMMODITY = TRANSACTION__COMMODITY;

	/**
	 * The feature id for the '<em><b>Counterparty</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__COUNTERPARTY = TRANSACTION__COUNTERPARTY;

	/**
	 * The feature id for the '<em><b>Amount</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__AMOUNT = TRANSACTION__AMOUNT;

	/**
	 * The feature id for the '<em><b>Amount Evaluator</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__AMOUNT_EVALUATOR = TRANSACTION__AMOUNT_EVALUATOR;

	/**
	 * The feature id for the '<em><b>Correspondents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__CORRESPONDENTS = TRANSACTION__CORRESPONDENTS;

	/**
	 * The feature id for the '<em><b>Entries</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION__ENTRIES = TRANSACTION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Composite Transaction</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION_FEATURE_COUNT = TRANSACTION_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___COLLECT__OBJECT_EREFERENCE_ELIST = TRANSACTION___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_REFERRERS__EREFERENCE = TRANSACTION___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_DOCUMENTATION_TEXT = TRANSACTION___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___SET_DOCUMENTATION__STRING = TRANSACTION___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Effective Date</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_EFFECTIVE_DATE = TRANSACTION___GET_EFFECTIVE_DATE;

	/**
	 * The operation id for the '<em>Get Effective Occupancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_EFFECTIVE_OCCUPANCY = TRANSACTION___GET_EFFECTIVE_OCCUPANCY;

	/**
	 * The operation id for the '<em>Get All Work</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_ALL_WORK = TRANSACTION___GET_ALL_WORK;

	/**
	 * The operation id for the '<em>Get Account</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_ACCOUNT = TRANSACTION___GET_ACCOUNT;

	/**
	 * The operation id for the '<em>Get Stage</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_STAGE = TRANSACTION___GET_STAGE;

	/**
	 * The operation id for the '<em>Get Effective Commodity</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_EFFECTIVE_COMMODITY = TRANSACTION___GET_EFFECTIVE_COMMODITY;

	/**
	 * The operation id for the '<em>Get Effective Amount</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_EFFECTIVE_AMOUNT = TRANSACTION___GET_EFFECTIVE_AMOUNT;

	/**
	 * The operation id for the '<em>Get Legs</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_LEGS = TRANSACTION___GET_LEGS;

	/**
	 * The operation id for the '<em>Get All Entries</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_ALL_ENTRIES = TRANSACTION_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Discrepancy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION___GET_DISCREPANCY = TRANSACTION_OPERATION_COUNT + 1;

	/**
	 * The number of operations of the '<em>Composite Transaction</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSITE_TRANSACTION_OPERATION_COUNT = TRANSACTION_OPERATION_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance <em>Normal Balance</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getNormalBalance()
	 * @generated
	 */
	int NORMAL_BALANCE = 25;


	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.Ledger <em>Ledger</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Ledger</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Ledger
	 * @generated
	 */
	EClass getLedger();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getCurrency <em>Currency</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Currency</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getCurrency()
	 * @see #getLedger()
	 * @generated
	 */
	EReference getLedger_Currency();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getEntryLifecycles <em>Entry Lifecycles</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Entry Lifecycles</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getEntryLifecycles()
	 * @see #getLedger()
	 * @generated
	 */
	EReference getLedger_EntryLifecycles();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getActors <em>Actors</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Actors</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Ledger#getActors()
	 * @see #getLedger()
	 * @generated
	 */
	EReference getLedger_Actors();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Ledger#balance(java.lang.String, org.nasdanika.sdk.runtime.models.core.accounting.Commodity, java.time.LocalDate) <em>Balance</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Balance</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Ledger#balance(java.lang.String, org.nasdanika.sdk.runtime.models.core.accounting.Commodity, java.time.LocalDate)
	 * @generated
	 */
	EOperation getLedger__Balance__String_Commodity_LocalDate();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.Dated <em>Dated</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Dated</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Dated
	 * @generated
	 */
	EClass getDated();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Dated#getDate <em>Date</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Date</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Dated#getDate()
	 * @see #getDated()
	 * @generated
	 */
	EAttribute getDated_Date();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Dated#getEffectiveDate() <em>Get Effective Date</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Effective Date</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Dated#getEffectiveDate()
	 * @generated
	 */
	EOperation getDated__GetEffectiveDate();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Dated#getEffectiveOccupancy() <em>Get Effective Occupancy</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Effective Occupancy</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Dated#getEffectiveOccupancy()
	 * @generated
	 */
	EOperation getDated__GetEffectiveOccupancy();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog <em>Commodity Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Commodity Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog
	 * @generated
	 */
	EClass getCommodityCatalog();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog#getCommodities <em>Commodities</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Commodities</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog#getCommodities()
	 * @see #getCommodityCatalog()
	 * @generated
	 */
	EReference getCommodityCatalog_Commodities();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity <em>Abstract Commodity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Abstract Commodity</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity
	 * @generated
	 */
	EClass getAbstractCommodity();

	/**
	 * Returns the meta object for the container reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity#getCatalog()
	 * @see #getAbstractCommodity()
	 * @generated
	 */
	EReference getAbstractCommodity_Catalog();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity <em>Commodity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Commodity</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Commodity
	 * @generated
	 */
	EClass getCommodity();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getCode <em>Code</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Code</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getCode()
	 * @see #getCommodity()
	 * @generated
	 */
	EAttribute getCommodity_Code();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getSymbol <em>Symbol</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Symbol</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getSymbol()
	 * @see #getCommodity()
	 * @generated
	 */
	EAttribute getCommodity_Symbol();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getFractionDigits <em>Fraction Digits</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Fraction Digits</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getFractionDigits()
	 * @see #getCommodity()
	 * @generated
	 */
	EAttribute getCommodity_FractionDigits();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getConversions <em>Conversions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Conversions</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getConversions()
	 * @see #getCommodity()
	 * @generated
	 */
	EReference getCommodity_Conversions();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getConversion(org.nasdanika.sdk.runtime.models.core.accounting.Commodity, java.time.LocalDate) <em>Get Conversion</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Conversion</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Commodity#getConversion(org.nasdanika.sdk.runtime.models.core.accounting.Commodity, java.time.LocalDate)
	 * @generated
	 */
	EOperation getCommodity__GetConversion__Commodity_LocalDate();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Commodity#convert(java.math.BigDecimal, org.nasdanika.sdk.runtime.models.core.accounting.Commodity, java.time.LocalDate) <em>Convert</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Convert</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Commodity#convert(java.math.BigDecimal, org.nasdanika.sdk.runtime.models.core.accounting.Commodity, java.time.LocalDate)
	 * @generated
	 */
	EOperation getCommodity__Convert__BigDecimal_Commodity_LocalDate();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.CommodityGroup <em>Commodity Group</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Commodity Group</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CommodityGroup
	 * @generated
	 */
	EClass getCommodityGroup();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.CommodityReference <em>Commodity Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Commodity Reference</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CommodityReference
	 * @generated
	 */
	EClass getCommodityReference();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.CommodityReference#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CommodityReference#getTarget()
	 * @see #getCommodityReference()
	 * @generated
	 */
	EReference getCommodityReference_Target();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion <em>Conversion</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Conversion</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Conversion
	 * @generated
	 */
	EClass getConversion();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getTarget()
	 * @see #getConversion()
	 * @generated
	 */
	EReference getConversion_Target();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getBuy <em>Buy</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Buy</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getBuy()
	 * @see #getConversion()
	 * @generated
	 */
	EAttribute getConversion_Buy();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getSell <em>Sell</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Sell</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getSell()
	 * @see #getConversion()
	 * @generated
	 */
	EAttribute getConversion_Sell();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getPer <em>Per</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Per</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Conversion#getPer()
	 * @see #getConversion()
	 * @generated
	 */
	EAttribute getConversion_Per();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog <em>Account Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Account Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog
	 * @generated
	 */
	EClass getAccountCatalog();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog#getAccounts <em>Accounts</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Accounts</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog#getAccounts()
	 * @see #getAccountCatalog()
	 * @generated
	 */
	EReference getAccountCatalog_Accounts();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount <em>Abstract Account</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Abstract Account</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount
	 * @generated
	 */
	EClass getAbstractAccount();

	/**
	 * Returns the meta object for the container reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount#getCatalog()
	 * @see #getAbstractAccount()
	 * @generated
	 */
	EReference getAbstractAccount_Catalog();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.Account <em>Account</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Account</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Account
	 * @generated
	 */
	EClass getAccount();

	/**
	 * Returns the meta object for the reference list '{@link org.nasdanika.sdk.runtime.models.core.accounting.Account#getCommodities <em>Commodities</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Commodities</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Account#getCommodities()
	 * @see #getAccount()
	 * @generated
	 */
	EReference getAccount_Commodities();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Account#getNormalBalance <em>Normal Balance</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Normal Balance</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Account#getNormalBalance()
	 * @see #getAccount()
	 * @generated
	 */
	EAttribute getAccount_NormalBalance();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Account#getLedger() <em>Get Ledger</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Ledger</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Account#getLedger()
	 * @generated
	 */
	EOperation getAccount__GetLedger();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Account#getDefaultCommodity() <em>Get Default Commodity</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Default Commodity</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Account#getDefaultCommodity()
	 * @generated
	 */
	EOperation getAccount__GetDefaultCommodity();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Account#getEffectiveNormalBalance() <em>Get Effective Normal Balance</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Effective Normal Balance</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Account#getEffectiveNormalBalance()
	 * @generated
	 */
	EOperation getAccount__GetEffectiveNormalBalance();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Account#balance(org.nasdanika.sdk.runtime.models.core.accounting.Commodity, java.time.LocalDate) <em>Balance</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Balance</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Account#balance(org.nasdanika.sdk.runtime.models.core.accounting.Commodity, java.time.LocalDate)
	 * @generated
	 */
	EOperation getAccount__Balance__Commodity_LocalDate();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.AccountReference <em>Account Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Account Reference</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountReference
	 * @generated
	 */
	EClass getAccountReference();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.AccountReference#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountReference#getTarget()
	 * @see #getAccountReference()
	 * @generated
	 */
	EReference getAccountReference_Target();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog <em>Source Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Source Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog
	 * @generated
	 */
	EClass getSourceCatalog();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog#getSources <em>Sources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sources</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog#getSources()
	 * @see #getSourceCatalog()
	 * @generated
	 */
	EReference getSourceCatalog_Sources();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource <em>Abstract Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Abstract Source</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource
	 * @generated
	 */
	EClass getAbstractSource();

	/**
	 * Returns the meta object for the container reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource#getCatalog()
	 * @see #getAbstractSource()
	 * @generated
	 */
	EReference getAbstractSource_Catalog();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.Source <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Source</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Source
	 * @generated
	 */
	EClass getSource();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Source#getLocation <em>Location</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Location</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Source#getLocation()
	 * @see #getSource()
	 * @generated
	 */
	EAttribute getSource_Location();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Source#getFormat <em>Format</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Format</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Source#getFormat()
	 * @see #getSource()
	 * @generated
	 */
	EAttribute getSource_Format();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Source#getImportedAt <em>Imported At</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Imported At</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Source#getImportedAt()
	 * @see #getSource()
	 * @generated
	 */
	EAttribute getSource_ImportedAt();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.SourceGroup <em>Source Group</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Source Group</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.SourceGroup
	 * @generated
	 */
	EClass getSourceGroup();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.SourceReference <em>Source Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Source Reference</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.SourceReference
	 * @generated
	 */
	EClass getSourceReference();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.SourceReference#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.SourceReference#getTarget()
	 * @see #getSourceReference()
	 * @generated
	 */
	EReference getSourceReference_Target();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer <em>Entry Container</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Entry Container</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer
	 * @generated
	 */
	EClass getEntryContainer();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer#getEntries <em>Entries</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Entries</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer#getEntries()
	 * @see #getEntryContainer()
	 * @generated
	 */
	EReference getEntryContainer_Entries();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer#getAllEntries() <em>Get All Entries</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get All Entries</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer#getAllEntries()
	 * @generated
	 */
	EOperation getEntryContainer__GetAllEntries();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry <em>Entry</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Entry</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Entry
	 * @generated
	 */
	EClass getEntry();

	/**
	 * Returns the meta object for the container reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getContainer <em>Container</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Container</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Entry#getContainer()
	 * @see #getEntry()
	 * @generated
	 */
	EReference getEntry_Container();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Source</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Entry#getSource()
	 * @see #getEntry()
	 * @generated
	 */
	EReference getEntry_Source();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getCommodity <em>Commodity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Commodity</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Entry#getCommodity()
	 * @see #getEntry()
	 * @generated
	 */
	EReference getEntry_Commodity();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getCounterparty <em>Counterparty</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Counterparty</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Entry#getCounterparty()
	 * @see #getEntry()
	 * @generated
	 */
	EReference getEntry_Counterparty();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getAccount() <em>Get Account</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Account</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Entry#getAccount()
	 * @generated
	 */
	EOperation getEntry__GetAccount();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getStage() <em>Get Stage</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Stage</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Entry#getStage()
	 * @generated
	 */
	EOperation getEntry__GetStage();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Entry#getEffectiveCommodity() <em>Get Effective Commodity</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Effective Commodity</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Entry#getEffectiveCommodity()
	 * @generated
	 */
	EOperation getEntry__GetEffectiveCommodity();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.Assertion <em>Assertion</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Assertion</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Assertion
	 * @generated
	 */
	EClass getAssertion();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Assertion#getBalance <em>Balance</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Balance</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Assertion#getBalance()
	 * @see #getAssertion()
	 * @generated
	 */
	EAttribute getAssertion_Balance();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.Assertion#getBalanceEvaluator <em>Balance Evaluator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Balance Evaluator</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Assertion#getBalanceEvaluator()
	 * @see #getAssertion()
	 * @generated
	 */
	EReference getAssertion_BalanceEvaluator();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Assertion#getEffectiveBalance() <em>Get Effective Balance</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Effective Balance</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Assertion#getEffectiveBalance()
	 * @generated
	 */
	EOperation getAssertion__GetEffectiveBalance();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction <em>Transaction</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Transaction</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Transaction
	 * @generated
	 */
	EClass getTransaction();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getAmount <em>Amount</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Amount</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getAmount()
	 * @see #getTransaction()
	 * @generated
	 */
	EAttribute getTransaction_Amount();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getAmountEvaluator <em>Amount Evaluator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Amount Evaluator</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getAmountEvaluator()
	 * @see #getTransaction()
	 * @generated
	 */
	EReference getTransaction_AmountEvaluator();

	/**
	 * Returns the meta object for the reference list '{@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getCorrespondents <em>Correspondents</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Correspondents</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getCorrespondents()
	 * @see #getTransaction()
	 * @generated
	 */
	EReference getTransaction_Correspondents();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getEffectiveAmount() <em>Get Effective Amount</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Effective Amount</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getEffectiveAmount()
	 * @generated
	 */
	EOperation getTransaction__GetEffectiveAmount();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getLegs() <em>Get Legs</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Legs</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Transaction#getLegs()
	 * @generated
	 */
	EOperation getTransaction__GetLegs();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.TransactionAssertion <em>Transaction Assertion</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Transaction Assertion</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.TransactionAssertion
	 * @generated
	 */
	EClass getTransactionAssertion();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion <em>Composite Assertion</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Composite Assertion</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion
	 * @generated
	 */
	EClass getCompositeAssertion();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion#getOpening() <em>Get Opening</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Opening</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion#getOpening()
	 * @generated
	 */
	EOperation getCompositeAssertion__GetOpening();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion#getStart() <em>Get Start</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Start</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion#getStart()
	 * @generated
	 */
	EOperation getCompositeAssertion__GetStart();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion#getDiscrepancy() <em>Get Discrepancy</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Discrepancy</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion#getDiscrepancy()
	 * @generated
	 */
	EOperation getCompositeAssertion__GetDiscrepancy();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.Statement <em>Statement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Statement</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Statement
	 * @generated
	 */
	EClass getStatement();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.accounting.Statement#getNumber <em>Number</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Number</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.Statement#getNumber()
	 * @see #getStatement()
	 * @generated
	 */
	EAttribute getStatement_Number();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.accounting.CompositeTransaction <em>Composite Transaction</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Composite Transaction</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CompositeTransaction
	 * @generated
	 */
	EClass getCompositeTransaction();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.CompositeTransaction#getDiscrepancy() <em>Get Discrepancy</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Discrepancy</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.CompositeTransaction#getDiscrepancy()
	 * @generated
	 */
	EOperation getCompositeTransaction__GetDiscrepancy();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance <em>Normal Balance</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Normal Balance</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance
	 * @generated
	 */
	EEnum getNormalBalance();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	AccountingFactory getAccountingFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl <em>Ledger</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.LedgerImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getLedger()
		 * @generated
		 */
		EClass LEDGER = eINSTANCE.getLedger();

		/**
		 * The meta object literal for the '<em><b>Currency</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LEDGER__CURRENCY = eINSTANCE.getLedger_Currency();

		/**
		 * The meta object literal for the '<em><b>Entry Lifecycles</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LEDGER__ENTRY_LIFECYCLES = eINSTANCE.getLedger_EntryLifecycles();

		/**
		 * The meta object literal for the '<em><b>Actors</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LEDGER__ACTORS = eINSTANCE.getLedger_Actors();

		/**
		 * The meta object literal for the '<em><b>Balance</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation LEDGER___BALANCE__STRING_COMMODITY_LOCALDATE = eINSTANCE.getLedger__Balance__String_Commodity_LocalDate();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Dated <em>Dated</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.Dated
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getDated()
		 * @generated
		 */
		EClass DATED = eINSTANCE.getDated();

		/**
		 * The meta object literal for the '<em><b>Date</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DATED__DATE = eINSTANCE.getDated_Date();

		/**
		 * The meta object literal for the '<em><b>Get Effective Date</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation DATED___GET_EFFECTIVE_DATE = eINSTANCE.getDated__GetEffectiveDate();

		/**
		 * The meta object literal for the '<em><b>Get Effective Occupancy</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation DATED___GET_EFFECTIVE_OCCUPANCY = eINSTANCE.getDated__GetEffectiveOccupancy();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog <em>Commodity Catalog</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCommodityCatalog()
		 * @generated
		 */
		EClass COMMODITY_CATALOG = eINSTANCE.getCommodityCatalog();

		/**
		 * The meta object literal for the '<em><b>Commodities</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMMODITY_CATALOG__COMMODITIES = eINSTANCE.getCommodityCatalog_Commodities();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractCommodityImpl <em>Abstract Commodity</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractCommodityImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAbstractCommodity()
		 * @generated
		 */
		EClass ABSTRACT_COMMODITY = eINSTANCE.getAbstractCommodity();

		/**
		 * The meta object literal for the '<em><b>Catalog</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ABSTRACT_COMMODITY__CATALOG = eINSTANCE.getAbstractCommodity_Catalog();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityImpl <em>Commodity</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCommodity()
		 * @generated
		 */
		EClass COMMODITY = eINSTANCE.getCommodity();

		/**
		 * The meta object literal for the '<em><b>Code</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMMODITY__CODE = eINSTANCE.getCommodity_Code();

		/**
		 * The meta object literal for the '<em><b>Symbol</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMMODITY__SYMBOL = eINSTANCE.getCommodity_Symbol();

		/**
		 * The meta object literal for the '<em><b>Fraction Digits</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMMODITY__FRACTION_DIGITS = eINSTANCE.getCommodity_FractionDigits();

		/**
		 * The meta object literal for the '<em><b>Conversions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMMODITY__CONVERSIONS = eINSTANCE.getCommodity_Conversions();

		/**
		 * The meta object literal for the '<em><b>Get Conversion</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMMODITY___GET_CONVERSION__COMMODITY_LOCALDATE = eINSTANCE.getCommodity__GetConversion__Commodity_LocalDate();

		/**
		 * The meta object literal for the '<em><b>Convert</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMMODITY___CONVERT__BIGDECIMAL_COMMODITY_LOCALDATE = eINSTANCE.getCommodity__Convert__BigDecimal_Commodity_LocalDate();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityGroupImpl <em>Commodity Group</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityGroupImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCommodityGroup()
		 * @generated
		 */
		EClass COMMODITY_GROUP = eINSTANCE.getCommodityGroup();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityReferenceImpl <em>Commodity Reference</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.CommodityReferenceImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCommodityReference()
		 * @generated
		 */
		EClass COMMODITY_REFERENCE = eINSTANCE.getCommodityReference();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMMODITY_REFERENCE__TARGET = eINSTANCE.getCommodityReference_Target();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.ConversionImpl <em>Conversion</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.ConversionImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getConversion()
		 * @generated
		 */
		EClass CONVERSION = eINSTANCE.getConversion();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONVERSION__TARGET = eINSTANCE.getConversion_Target();

		/**
		 * The meta object literal for the '<em><b>Buy</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONVERSION__BUY = eINSTANCE.getConversion_Buy();

		/**
		 * The meta object literal for the '<em><b>Sell</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONVERSION__SELL = eINSTANCE.getConversion_Sell();

		/**
		 * The meta object literal for the '<em><b>Per</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONVERSION__PER = eINSTANCE.getConversion_Per();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog <em>Account Catalog</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAccountCatalog()
		 * @generated
		 */
		EClass ACCOUNT_CATALOG = eINSTANCE.getAccountCatalog();

		/**
		 * The meta object literal for the '<em><b>Accounts</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ACCOUNT_CATALOG__ACCOUNTS = eINSTANCE.getAccountCatalog_Accounts();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractAccountImpl <em>Abstract Account</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractAccountImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAbstractAccount()
		 * @generated
		 */
		EClass ABSTRACT_ACCOUNT = eINSTANCE.getAbstractAccount();

		/**
		 * The meta object literal for the '<em><b>Catalog</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ABSTRACT_ACCOUNT__CATALOG = eINSTANCE.getAbstractAccount_Catalog();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl <em>Account</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAccount()
		 * @generated
		 */
		EClass ACCOUNT = eINSTANCE.getAccount();

		/**
		 * The meta object literal for the '<em><b>Commodities</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ACCOUNT__COMMODITIES = eINSTANCE.getAccount_Commodities();

		/**
		 * The meta object literal for the '<em><b>Normal Balance</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ACCOUNT__NORMAL_BALANCE = eINSTANCE.getAccount_NormalBalance();

		/**
		 * The meta object literal for the '<em><b>Get Ledger</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ACCOUNT___GET_LEDGER = eINSTANCE.getAccount__GetLedger();

		/**
		 * The meta object literal for the '<em><b>Get Default Commodity</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ACCOUNT___GET_DEFAULT_COMMODITY = eINSTANCE.getAccount__GetDefaultCommodity();

		/**
		 * The meta object literal for the '<em><b>Get Effective Normal Balance</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ACCOUNT___GET_EFFECTIVE_NORMAL_BALANCE = eINSTANCE.getAccount__GetEffectiveNormalBalance();

		/**
		 * The meta object literal for the '<em><b>Balance</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ACCOUNT___BALANCE__COMMODITY_LOCALDATE = eINSTANCE.getAccount__Balance__Commodity_LocalDate();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountReferenceImpl <em>Account Reference</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountReferenceImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAccountReference()
		 * @generated
		 */
		EClass ACCOUNT_REFERENCE = eINSTANCE.getAccountReference();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ACCOUNT_REFERENCE__TARGET = eINSTANCE.getAccountReference_Target();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog <em>Source Catalog</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getSourceCatalog()
		 * @generated
		 */
		EClass SOURCE_CATALOG = eINSTANCE.getSourceCatalog();

		/**
		 * The meta object literal for the '<em><b>Sources</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SOURCE_CATALOG__SOURCES = eINSTANCE.getSourceCatalog_Sources();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractSourceImpl <em>Abstract Source</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AbstractSourceImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAbstractSource()
		 * @generated
		 */
		EClass ABSTRACT_SOURCE = eINSTANCE.getAbstractSource();

		/**
		 * The meta object literal for the '<em><b>Catalog</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ABSTRACT_SOURCE__CATALOG = eINSTANCE.getAbstractSource_Catalog();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceImpl <em>Source</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getSource()
		 * @generated
		 */
		EClass SOURCE = eINSTANCE.getSource();

		/**
		 * The meta object literal for the '<em><b>Location</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SOURCE__LOCATION = eINSTANCE.getSource_Location();

		/**
		 * The meta object literal for the '<em><b>Format</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SOURCE__FORMAT = eINSTANCE.getSource_Format();

		/**
		 * The meta object literal for the '<em><b>Imported At</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SOURCE__IMPORTED_AT = eINSTANCE.getSource_ImportedAt();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceGroupImpl <em>Source Group</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceGroupImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getSourceGroup()
		 * @generated
		 */
		EClass SOURCE_GROUP = eINSTANCE.getSourceGroup();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceReferenceImpl <em>Source Reference</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.SourceReferenceImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getSourceReference()
		 * @generated
		 */
		EClass SOURCE_REFERENCE = eINSTANCE.getSourceReference();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SOURCE_REFERENCE__TARGET = eINSTANCE.getSourceReference_Target();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer <em>Entry Container</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getEntryContainer()
		 * @generated
		 */
		EClass ENTRY_CONTAINER = eINSTANCE.getEntryContainer();

		/**
		 * The meta object literal for the '<em><b>Entries</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENTRY_CONTAINER__ENTRIES = eINSTANCE.getEntryContainer_Entries();

		/**
		 * The meta object literal for the '<em><b>Get All Entries</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ENTRY_CONTAINER___GET_ALL_ENTRIES = eINSTANCE.getEntryContainer__GetAllEntries();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl <em>Entry</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getEntry()
		 * @generated
		 */
		EClass ENTRY = eINSTANCE.getEntry();

		/**
		 * The meta object literal for the '<em><b>Container</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENTRY__CONTAINER = eINSTANCE.getEntry_Container();

		/**
		 * The meta object literal for the '<em><b>Source</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENTRY__SOURCE = eINSTANCE.getEntry_Source();

		/**
		 * The meta object literal for the '<em><b>Commodity</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENTRY__COMMODITY = eINSTANCE.getEntry_Commodity();

		/**
		 * The meta object literal for the '<em><b>Counterparty</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENTRY__COUNTERPARTY = eINSTANCE.getEntry_Counterparty();

		/**
		 * The meta object literal for the '<em><b>Get Account</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ENTRY___GET_ACCOUNT = eINSTANCE.getEntry__GetAccount();

		/**
		 * The meta object literal for the '<em><b>Get Stage</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ENTRY___GET_STAGE = eINSTANCE.getEntry__GetStage();

		/**
		 * The meta object literal for the '<em><b>Get Effective Commodity</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ENTRY___GET_EFFECTIVE_COMMODITY = eINSTANCE.getEntry__GetEffectiveCommodity();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.AssertionImpl <em>Assertion</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AssertionImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getAssertion()
		 * @generated
		 */
		EClass ASSERTION = eINSTANCE.getAssertion();

		/**
		 * The meta object literal for the '<em><b>Balance</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ASSERTION__BALANCE = eINSTANCE.getAssertion_Balance();

		/**
		 * The meta object literal for the '<em><b>Balance Evaluator</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ASSERTION__BALANCE_EVALUATOR = eINSTANCE.getAssertion_BalanceEvaluator();

		/**
		 * The meta object literal for the '<em><b>Get Effective Balance</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ASSERTION___GET_EFFECTIVE_BALANCE = eINSTANCE.getAssertion__GetEffectiveBalance();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionImpl <em>Transaction</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getTransaction()
		 * @generated
		 */
		EClass TRANSACTION = eINSTANCE.getTransaction();

		/**
		 * The meta object literal for the '<em><b>Amount</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TRANSACTION__AMOUNT = eINSTANCE.getTransaction_Amount();

		/**
		 * The meta object literal for the '<em><b>Amount Evaluator</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSACTION__AMOUNT_EVALUATOR = eINSTANCE.getTransaction_AmountEvaluator();

		/**
		 * The meta object literal for the '<em><b>Correspondents</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TRANSACTION__CORRESPONDENTS = eINSTANCE.getTransaction_Correspondents();

		/**
		 * The meta object literal for the '<em><b>Get Effective Amount</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TRANSACTION___GET_EFFECTIVE_AMOUNT = eINSTANCE.getTransaction__GetEffectiveAmount();

		/**
		 * The meta object literal for the '<em><b>Get Legs</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TRANSACTION___GET_LEGS = eINSTANCE.getTransaction__GetLegs();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionAssertionImpl <em>Transaction Assertion</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.TransactionAssertionImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getTransactionAssertion()
		 * @generated
		 */
		EClass TRANSACTION_ASSERTION = eINSTANCE.getTransactionAssertion();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CompositeAssertionImpl <em>Composite Assertion</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.CompositeAssertionImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCompositeAssertion()
		 * @generated
		 */
		EClass COMPOSITE_ASSERTION = eINSTANCE.getCompositeAssertion();

		/**
		 * The meta object literal for the '<em><b>Get Opening</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPOSITE_ASSERTION___GET_OPENING = eINSTANCE.getCompositeAssertion__GetOpening();

		/**
		 * The meta object literal for the '<em><b>Get Start</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPOSITE_ASSERTION___GET_START = eINSTANCE.getCompositeAssertion__GetStart();

		/**
		 * The meta object literal for the '<em><b>Get Discrepancy</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPOSITE_ASSERTION___GET_DISCREPANCY = eINSTANCE.getCompositeAssertion__GetDiscrepancy();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.StatementImpl <em>Statement</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.StatementImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getStatement()
		 * @generated
		 */
		EClass STATEMENT = eINSTANCE.getStatement();

		/**
		 * The meta object literal for the '<em><b>Number</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATEMENT__NUMBER = eINSTANCE.getStatement_Number();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.CompositeTransactionImpl <em>Composite Transaction</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.CompositeTransactionImpl
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getCompositeTransaction()
		 * @generated
		 */
		EClass COMPOSITE_TRANSACTION = eINSTANCE.getCompositeTransaction();

		/**
		 * The meta object literal for the '<em><b>Get Discrepancy</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation COMPOSITE_TRANSACTION___GET_DISCREPANCY = eINSTANCE.getCompositeTransaction__GetDiscrepancy();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance <em>Normal Balance</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance
		 * @see org.nasdanika.sdk.runtime.models.core.accounting.impl.AccountingPackageImpl#getNormalBalance()
		 * @generated
		 */
		EEnum NORMAL_BALANCE = eINSTANCE.getNormalBalance();

	}

} //AccountingPackage
