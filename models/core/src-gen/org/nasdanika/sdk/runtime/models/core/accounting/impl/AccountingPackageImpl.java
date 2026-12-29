/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountReference;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingFactory;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Assertion;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityGroup;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityReference;
import org.nasdanika.sdk.runtime.models.core.accounting.CompositeAssertion;
import org.nasdanika.sdk.runtime.models.core.accounting.CompositeTransaction;
import org.nasdanika.sdk.runtime.models.core.accounting.Conversion;
import org.nasdanika.sdk.runtime.models.core.accounting.Dated;
import org.nasdanika.sdk.runtime.models.core.accounting.Entry;
import org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.NormalBalance;
import org.nasdanika.sdk.runtime.models.core.accounting.Source;
import org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.SourceGroup;
import org.nasdanika.sdk.runtime.models.core.accounting.SourceReference;
import org.nasdanika.sdk.runtime.models.core.accounting.Statement;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.accounting.TransactionAssertion;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;

import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;

import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;

import org.nasdanika.sdk.runtime.models.core.role.RolePackage;

import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;

import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class AccountingPackageImpl extends EPackageImpl implements AccountingPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass ledgerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass datedEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass commodityCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractCommodityEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass commodityEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass commodityGroupEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass commodityReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass conversionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass accountCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractAccountEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass accountEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass accountReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sourceCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractSourceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sourceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sourceGroupEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sourceReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass entryContainerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass entryEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass assertionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass transactionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass transactionAssertionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass compositeAssertionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass statementEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass compositeTransactionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum normalBalanceEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private AccountingPackageImpl() {
		super(eNS_URI, AccountingFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link AccountingPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static AccountingPackage init() {
		if (isInited) return (AccountingPackage)EPackage.Registry.INSTANCE.getEPackage(AccountingPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredAccountingPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		AccountingPackageImpl theAccountingPackage = registeredAccountingPackage instanceof AccountingPackageImpl ? (AccountingPackageImpl)registeredAccountingPackage : new AccountingPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		OccupancyPackage.eINSTANCE.eClass();
		RolePackage.eINSTANCE.eClass();
		WorkPackage.eINSTANCE.eClass();
		BasePackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		LifecyclePackage.eINSTANCE.eClass();
		KindPackage.eINSTANCE.eClass();
		IamPackage.eINSTANCE.eClass();
		SealPackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();
		ChangePackage.eINSTANCE.eClass();
		RequirementPackage.eINSTANCE.eClass();
		FlowPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theAccountingPackage.createPackageContents();

		// Initialize created meta-data
		theAccountingPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theAccountingPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(AccountingPackage.eNS_URI, theAccountingPackage);
		return theAccountingPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getLedger() {
		return ledgerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getLedger_Currency() {
		return (EReference)ledgerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getLedger_EntryLifecycles() {
		return (EReference)ledgerEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getLedger_Actors() {
		return (EReference)ledgerEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getLedger__Balance__String_Commodity_LocalDate() {
		return ledgerEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDated() {
		return datedEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getDated_Date() {
		return (EAttribute)datedEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getDated__GetEffectiveDate() {
		return datedEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getDated__GetEffectiveOccupancy() {
		return datedEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCommodityCatalog() {
		return commodityCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCommodityCatalog_Commodities() {
		return (EReference)commodityCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractCommodity() {
		return abstractCommodityEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractCommodity_Catalog() {
		return (EReference)abstractCommodityEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCommodity() {
		return commodityEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCommodity_Code() {
		return (EAttribute)commodityEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCommodity_Symbol() {
		return (EAttribute)commodityEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCommodity_FractionDigits() {
		return (EAttribute)commodityEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCommodity_Conversions() {
		return (EReference)commodityEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getCommodity__GetConversion__Commodity_LocalDate() {
		return commodityEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getCommodity__Convert__BigDecimal_Commodity_LocalDate() {
		return commodityEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCommodityGroup() {
		return commodityGroupEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCommodityReference() {
		return commodityReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCommodityReference_Target() {
		return (EReference)commodityReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getConversion() {
		return conversionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getConversion_Target() {
		return (EReference)conversionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getConversion_Buy() {
		return (EAttribute)conversionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getConversion_Sell() {
		return (EAttribute)conversionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getConversion_Per() {
		return (EAttribute)conversionEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAccountCatalog() {
		return accountCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAccountCatalog_Accounts() {
		return (EReference)accountCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractAccount() {
		return abstractAccountEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractAccount_Catalog() {
		return (EReference)abstractAccountEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAccount() {
		return accountEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAccount_Commodities() {
		return (EReference)accountEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAccount_NormalBalance() {
		return (EAttribute)accountEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getAccount__GetLedger() {
		return accountEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getAccount__GetDefaultCommodity() {
		return accountEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getAccount__GetEffectiveNormalBalance() {
		return accountEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getAccount__Balance__Commodity_LocalDate() {
		return accountEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAccountReference() {
		return accountReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAccountReference_Target() {
		return (EReference)accountReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSourceCatalog() {
		return sourceCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getSourceCatalog_Sources() {
		return (EReference)sourceCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractSource() {
		return abstractSourceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAbstractSource_Catalog() {
		return (EReference)abstractSourceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSource() {
		return sourceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSource_Location() {
		return (EAttribute)sourceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSource_Format() {
		return (EAttribute)sourceEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSource_ImportedAt() {
		return (EAttribute)sourceEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSourceGroup() {
		return sourceGroupEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSourceReference() {
		return sourceReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getSourceReference_Target() {
		return (EReference)sourceReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getEntryContainer() {
		return entryContainerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEntryContainer_Entries() {
		return (EReference)entryContainerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getEntryContainer__GetAllEntries() {
		return entryContainerEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getEntry() {
		return entryEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEntry_Container() {
		return (EReference)entryEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEntry_Source() {
		return (EReference)entryEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEntry_Commodity() {
		return (EReference)entryEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEntry_Counterparty() {
		return (EReference)entryEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getEntry__GetAccount() {
		return entryEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getEntry__GetStage() {
		return entryEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getEntry__GetEffectiveCommodity() {
		return entryEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAssertion() {
		return assertionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAssertion_Balance() {
		return (EAttribute)assertionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAssertion_BalanceEvaluator() {
		return (EReference)assertionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getAssertion__GetEffectiveBalance() {
		return assertionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTransaction() {
		return transactionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTransaction_Amount() {
		return (EAttribute)transactionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getTransaction_AmountEvaluator() {
		return (EReference)transactionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getTransaction_Correspondents() {
		return (EReference)transactionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTransaction__GetEffectiveAmount() {
		return transactionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTransaction__GetLegs() {
		return transactionEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTransactionAssertion() {
		return transactionAssertionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCompositeAssertion() {
		return compositeAssertionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getCompositeAssertion__GetOpening() {
		return compositeAssertionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getCompositeAssertion__GetStart() {
		return compositeAssertionEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getCompositeAssertion__GetDiscrepancy() {
		return compositeAssertionEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getStatement() {
		return statementEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getStatement_Number() {
		return (EAttribute)statementEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCompositeTransaction() {
		return compositeTransactionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getCompositeTransaction__GetDiscrepancy() {
		return compositeTransactionEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getNormalBalance() {
		return normalBalanceEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AccountingFactory getAccountingFactory() {
		return (AccountingFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		ledgerEClass = createEClass(LEDGER);
		createEReference(ledgerEClass, LEDGER__CURRENCY);
		createEReference(ledgerEClass, LEDGER__ENTRY_LIFECYCLES);
		createEReference(ledgerEClass, LEDGER__ACTORS);
		createEOperation(ledgerEClass, LEDGER___BALANCE__STRING_COMMODITY_LOCALDATE);

		datedEClass = createEClass(DATED);
		createEAttribute(datedEClass, DATED__DATE);
		createEOperation(datedEClass, DATED___GET_EFFECTIVE_DATE);
		createEOperation(datedEClass, DATED___GET_EFFECTIVE_OCCUPANCY);

		commodityCatalogEClass = createEClass(COMMODITY_CATALOG);
		createEReference(commodityCatalogEClass, COMMODITY_CATALOG__COMMODITIES);

		abstractCommodityEClass = createEClass(ABSTRACT_COMMODITY);
		createEReference(abstractCommodityEClass, ABSTRACT_COMMODITY__CATALOG);

		commodityEClass = createEClass(COMMODITY);
		createEAttribute(commodityEClass, COMMODITY__CODE);
		createEAttribute(commodityEClass, COMMODITY__SYMBOL);
		createEAttribute(commodityEClass, COMMODITY__FRACTION_DIGITS);
		createEReference(commodityEClass, COMMODITY__CONVERSIONS);
		createEOperation(commodityEClass, COMMODITY___GET_CONVERSION__COMMODITY_LOCALDATE);
		createEOperation(commodityEClass, COMMODITY___CONVERT__BIGDECIMAL_COMMODITY_LOCALDATE);

		commodityGroupEClass = createEClass(COMMODITY_GROUP);

		commodityReferenceEClass = createEClass(COMMODITY_REFERENCE);
		createEReference(commodityReferenceEClass, COMMODITY_REFERENCE__TARGET);

		conversionEClass = createEClass(CONVERSION);
		createEReference(conversionEClass, CONVERSION__TARGET);
		createEAttribute(conversionEClass, CONVERSION__BUY);
		createEAttribute(conversionEClass, CONVERSION__SELL);
		createEAttribute(conversionEClass, CONVERSION__PER);

		accountCatalogEClass = createEClass(ACCOUNT_CATALOG);
		createEReference(accountCatalogEClass, ACCOUNT_CATALOG__ACCOUNTS);

		abstractAccountEClass = createEClass(ABSTRACT_ACCOUNT);
		createEReference(abstractAccountEClass, ABSTRACT_ACCOUNT__CATALOG);

		accountEClass = createEClass(ACCOUNT);
		createEReference(accountEClass, ACCOUNT__COMMODITIES);
		createEAttribute(accountEClass, ACCOUNT__NORMAL_BALANCE);
		createEOperation(accountEClass, ACCOUNT___GET_LEDGER);
		createEOperation(accountEClass, ACCOUNT___GET_DEFAULT_COMMODITY);
		createEOperation(accountEClass, ACCOUNT___GET_EFFECTIVE_NORMAL_BALANCE);
		createEOperation(accountEClass, ACCOUNT___BALANCE__COMMODITY_LOCALDATE);

		accountReferenceEClass = createEClass(ACCOUNT_REFERENCE);
		createEReference(accountReferenceEClass, ACCOUNT_REFERENCE__TARGET);

		sourceCatalogEClass = createEClass(SOURCE_CATALOG);
		createEReference(sourceCatalogEClass, SOURCE_CATALOG__SOURCES);

		abstractSourceEClass = createEClass(ABSTRACT_SOURCE);
		createEReference(abstractSourceEClass, ABSTRACT_SOURCE__CATALOG);

		sourceEClass = createEClass(SOURCE);
		createEAttribute(sourceEClass, SOURCE__LOCATION);
		createEAttribute(sourceEClass, SOURCE__FORMAT);
		createEAttribute(sourceEClass, SOURCE__IMPORTED_AT);

		sourceGroupEClass = createEClass(SOURCE_GROUP);

		sourceReferenceEClass = createEClass(SOURCE_REFERENCE);
		createEReference(sourceReferenceEClass, SOURCE_REFERENCE__TARGET);

		entryContainerEClass = createEClass(ENTRY_CONTAINER);
		createEReference(entryContainerEClass, ENTRY_CONTAINER__ENTRIES);
		createEOperation(entryContainerEClass, ENTRY_CONTAINER___GET_ALL_ENTRIES);

		entryEClass = createEClass(ENTRY);
		createEReference(entryEClass, ENTRY__CONTAINER);
		createEReference(entryEClass, ENTRY__SOURCE);
		createEReference(entryEClass, ENTRY__COMMODITY);
		createEReference(entryEClass, ENTRY__COUNTERPARTY);
		createEOperation(entryEClass, ENTRY___GET_ACCOUNT);
		createEOperation(entryEClass, ENTRY___GET_STAGE);
		createEOperation(entryEClass, ENTRY___GET_EFFECTIVE_COMMODITY);

		assertionEClass = createEClass(ASSERTION);
		createEAttribute(assertionEClass, ASSERTION__BALANCE);
		createEReference(assertionEClass, ASSERTION__BALANCE_EVALUATOR);
		createEOperation(assertionEClass, ASSERTION___GET_EFFECTIVE_BALANCE);

		transactionEClass = createEClass(TRANSACTION);
		createEAttribute(transactionEClass, TRANSACTION__AMOUNT);
		createEReference(transactionEClass, TRANSACTION__AMOUNT_EVALUATOR);
		createEReference(transactionEClass, TRANSACTION__CORRESPONDENTS);
		createEOperation(transactionEClass, TRANSACTION___GET_EFFECTIVE_AMOUNT);
		createEOperation(transactionEClass, TRANSACTION___GET_LEGS);

		transactionAssertionEClass = createEClass(TRANSACTION_ASSERTION);

		compositeAssertionEClass = createEClass(COMPOSITE_ASSERTION);
		createEOperation(compositeAssertionEClass, COMPOSITE_ASSERTION___GET_OPENING);
		createEOperation(compositeAssertionEClass, COMPOSITE_ASSERTION___GET_START);
		createEOperation(compositeAssertionEClass, COMPOSITE_ASSERTION___GET_DISCREPANCY);

		statementEClass = createEClass(STATEMENT);
		createEAttribute(statementEClass, STATEMENT__NUMBER);

		compositeTransactionEClass = createEClass(COMPOSITE_TRANSACTION);
		createEOperation(compositeTransactionEClass, COMPOSITE_TRANSACTION___GET_DISCREPANCY);

		// Create enums
		normalBalanceEEnum = createEEnum(NORMAL_BALANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		OccupancyPackage theOccupancyPackage = (OccupancyPackage)EPackage.Registry.INSTANCE.getEPackage(OccupancyPackage.eNS_URI);
		RolePackage theRolePackage = (RolePackage)EPackage.Registry.INSTANCE.getEPackage(RolePackage.eNS_URI);
		WorkPackage theWorkPackage = (WorkPackage)EPackage.Registry.INSTANCE.getEPackage(WorkPackage.eNS_URI);
		LifecyclePackage theLifecyclePackage = (LifecyclePackage)EPackage.Registry.INSTANCE.getEPackage(LifecyclePackage.eNS_URI);
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);
		BasePackage theBasePackage = (BasePackage)EPackage.Registry.INSTANCE.getEPackage(BasePackage.eNS_URI);
		KindPackage theKindPackage = (KindPackage)EPackage.Registry.INSTANCE.getEPackage(KindPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		ledgerEClass.getESuperTypes().add(theOccupancyPackage.getDimensionCatalog());
		ledgerEClass.getESuperTypes().add(this.getCommodityCatalog());
		ledgerEClass.getESuperTypes().add(this.getAccountCatalog());
		ledgerEClass.getESuperTypes().add(this.getSourceCatalog());
		ledgerEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		ledgerEClass.getESuperTypes().add(theWorkPackage.getWorkable());
		datedEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		commodityCatalogEClass.getESuperTypes().add(theBasePackage.getStringIdentity());
		abstractCommodityEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		commodityEClass.getESuperTypes().add(this.getAbstractCommodity());
		commodityGroupEClass.getESuperTypes().add(this.getAbstractCommodity());
		commodityGroupEClass.getESuperTypes().add(this.getCommodityCatalog());
		commodityReferenceEClass.getESuperTypes().add(this.getAbstractCommodity());
		conversionEClass.getESuperTypes().add(theBasePackage.getModelElement());
		conversionEClass.getESuperTypes().add(this.getDated());
		accountCatalogEClass.getESuperTypes().add(theBasePackage.getStringIdentity());
		abstractAccountEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		accountEClass.getESuperTypes().add(this.getAbstractAccount());
		accountEClass.getESuperTypes().add(this.getAccountCatalog());
		accountEClass.getESuperTypes().add(this.getEntryContainer());
		accountEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		accountEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		accountEClass.getESuperTypes().add(theKindPackage.getKinded());
		accountEClass.getESuperTypes().add(theWorkPackage.getWorkable());
		accountReferenceEClass.getESuperTypes().add(this.getAbstractAccount());
		sourceCatalogEClass.getESuperTypes().add(theBasePackage.getStringIdentity());
		abstractSourceEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		sourceEClass.getESuperTypes().add(this.getAbstractSource());
		sourceGroupEClass.getESuperTypes().add(this.getAbstractSource());
		sourceGroupEClass.getESuperTypes().add(this.getSourceCatalog());
		sourceReferenceEClass.getESuperTypes().add(this.getAbstractSource());
		entryContainerEClass.getESuperTypes().add(theBasePackage.getStringIdentity());
		entryEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		entryEClass.getESuperTypes().add(this.getDated());
		entryEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		entryEClass.getESuperTypes().add(theWorkPackage.getWorkable());
		assertionEClass.getESuperTypes().add(this.getEntry());
		transactionEClass.getESuperTypes().add(this.getEntry());
		transactionAssertionEClass.getESuperTypes().add(this.getTransaction());
		transactionAssertionEClass.getESuperTypes().add(this.getAssertion());
		compositeAssertionEClass.getESuperTypes().add(this.getAssertion());
		compositeAssertionEClass.getESuperTypes().add(this.getEntryContainer());
		statementEClass.getESuperTypes().add(this.getCompositeAssertion());
		compositeTransactionEClass.getESuperTypes().add(this.getTransaction());
		compositeTransactionEClass.getESuperTypes().add(this.getEntryContainer());

		// Initialize classes, features, and operations; add parameters
		initEClass(ledgerEClass, Ledger.class, "Ledger", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getLedger_Currency(), this.getCommodity(), null, "currency", null, 0, 1, Ledger.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getLedger_EntryLifecycles(), theLifecyclePackage.getLifecycle(), null, "entryLifecycles", null, 0, -1, Ledger.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getLedger_Actors(), theRolePackage.getAbstractActor(), null, "actors", null, 0, -1, Ledger.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		EOperation op = initEOperation(getLedger__Balance__String_Commodity_LocalDate(), theEcorePackage.getEBigDecimal(), "balance", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, theEcorePackage.getEString(), "accountId", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getCommodity(), "commodity", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, theOccupancyPackage.getLocalDate(), "date", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(datedEClass, Dated.class, "Dated", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getDated_Date(), theOccupancyPackage.getLocalDate(), "date", null, 0, 1, Dated.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getDated__GetEffectiveDate(), theOccupancyPackage.getLocalDate(), "getEffectiveDate", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getDated__GetEffectiveOccupancy(), theOccupancyPackage.getOccupancy(), "getEffectiveOccupancy", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(commodityCatalogEClass, CommodityCatalog.class, "CommodityCatalog", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCommodityCatalog_Commodities(), this.getAbstractCommodity(), this.getAbstractCommodity_Catalog(), "commodities", null, 0, -1, CommodityCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractCommodityEClass, AbstractCommodity.class, "AbstractCommodity", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAbstractCommodity_Catalog(), this.getCommodityCatalog(), this.getCommodityCatalog_Commodities(), "catalog", null, 0, 1, AbstractCommodity.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(commodityEClass, Commodity.class, "Commodity", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getCommodity_Code(), theEcorePackage.getEString(), "code", null, 0, 1, Commodity.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCommodity_Symbol(), theEcorePackage.getEString(), "symbol", null, 0, 1, Commodity.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCommodity_FractionDigits(), theEcorePackage.getEInt(), "fractionDigits", null, 0, 1, Commodity.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCommodity_Conversions(), this.getConversion(), null, "conversions", null, 0, -1, Commodity.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getCommodity__GetConversion__Commodity_LocalDate(), this.getConversion(), "getConversion", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getCommodity(), "target", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, theOccupancyPackage.getLocalDate(), "date", 0, 1, !IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getCommodity__Convert__BigDecimal_Commodity_LocalDate(), theEcorePackage.getEBigDecimal(), "convert", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, theEcorePackage.getEBigDecimal(), "quantity", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getCommodity(), "target", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, theOccupancyPackage.getLocalDate(), "date", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(commodityGroupEClass, CommodityGroup.class, "CommodityGroup", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(commodityReferenceEClass, CommodityReference.class, "CommodityReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCommodityReference_Target(), this.getCommodity(), null, "target", null, 0, 1, CommodityReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(conversionEClass, Conversion.class, "Conversion", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getConversion_Target(), this.getCommodity(), null, "target", null, 0, 1, Conversion.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getConversion_Buy(), theEcorePackage.getEBigDecimal(), "buy", null, 0, 1, Conversion.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getConversion_Sell(), theEcorePackage.getEBigDecimal(), "sell", null, 0, 1, Conversion.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getConversion_Per(), theEcorePackage.getEBigDecimal(), "per", null, 0, 1, Conversion.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(accountCatalogEClass, AccountCatalog.class, "AccountCatalog", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAccountCatalog_Accounts(), this.getAbstractAccount(), this.getAbstractAccount_Catalog(), "accounts", null, 0, -1, AccountCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractAccountEClass, AbstractAccount.class, "AbstractAccount", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAbstractAccount_Catalog(), this.getAccountCatalog(), this.getAccountCatalog_Accounts(), "catalog", null, 0, 1, AbstractAccount.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(accountEClass, Account.class, "Account", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAccount_Commodities(), this.getCommodity(), null, "commodities", null, 0, -1, Account.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAccount_NormalBalance(), this.getNormalBalance(), "normalBalance", null, 0, 1, Account.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getAccount__GetLedger(), this.getLedger(), "getLedger", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getAccount__GetDefaultCommodity(), this.getCommodity(), "getDefaultCommodity", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getAccount__GetEffectiveNormalBalance(), this.getNormalBalance(), "getEffectiveNormalBalance", 0, 1, !IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getAccount__Balance__Commodity_LocalDate(), theEcorePackage.getEBigDecimal(), "balance", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getCommodity(), "commodity", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, theOccupancyPackage.getLocalDate(), "date", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(accountReferenceEClass, AccountReference.class, "AccountReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAccountReference_Target(), this.getAccount(), null, "target", null, 0, 1, AccountReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(sourceCatalogEClass, SourceCatalog.class, "SourceCatalog", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getSourceCatalog_Sources(), this.getAbstractSource(), this.getAbstractSource_Catalog(), "sources", null, 0, -1, SourceCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractSourceEClass, AbstractSource.class, "AbstractSource", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAbstractSource_Catalog(), this.getSourceCatalog(), this.getSourceCatalog_Sources(), "catalog", null, 0, 1, AbstractSource.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(sourceEClass, Source.class, "Source", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSource_Location(), theEcorePackage.getEString(), "location", null, 0, 1, Source.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSource_Format(), theEcorePackage.getEString(), "format", null, 0, 1, Source.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSource_ImportedAt(), theEcorePackage.getEDate(), "importedAt", null, 0, 1, Source.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(sourceGroupEClass, SourceGroup.class, "SourceGroup", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(sourceReferenceEClass, SourceReference.class, "SourceReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getSourceReference_Target(), this.getSource(), null, "target", null, 0, 1, SourceReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(entryContainerEClass, EntryContainer.class, "EntryContainer", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getEntryContainer_Entries(), this.getEntry(), this.getEntry_Container(), "entries", null, 0, -1, EntryContainer.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getEntryContainer__GetAllEntries(), this.getEntry(), "getAllEntries", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEClass(entryEClass, Entry.class, "Entry", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getEntry_Container(), this.getEntryContainer(), this.getEntryContainer_Entries(), "container", null, 0, 1, Entry.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getEntry_Source(), this.getSource(), null, "source", null, 0, 1, Entry.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getEntry_Commodity(), this.getCommodity(), null, "commodity", null, 0, 1, Entry.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getEntry_Counterparty(), theRolePackage.getAbstractActor(), null, "counterparty", null, 0, 1, Entry.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getEntry__GetAccount(), this.getAccount(), "getAccount", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getEntry__GetStage(), theLifecyclePackage.getStage(), "getStage", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getEntry__GetEffectiveCommodity(), this.getCommodity(), "getEffectiveCommodity", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(assertionEClass, Assertion.class, "Assertion", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAssertion_Balance(), theEcorePackage.getEBigDecimal(), "balance", null, 0, 1, Assertion.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getAssertion_BalanceEvaluator(), theBasePackage.getEvaluator(), null, "balanceEvaluator", null, 0, 1, Assertion.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getAssertion__GetEffectiveBalance(), theEcorePackage.getEBigDecimal(), "getEffectiveBalance", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(transactionEClass, Transaction.class, "Transaction", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTransaction_Amount(), theEcorePackage.getEBigDecimal(), "amount", null, 0, 1, Transaction.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTransaction_AmountEvaluator(), theBasePackage.getEvaluator(), null, "amountEvaluator", null, 0, 1, Transaction.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTransaction_Correspondents(), this.getTransaction(), null, "correspondents", null, 0, -1, Transaction.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getTransaction__GetEffectiveAmount(), theEcorePackage.getEBigDecimal(), "getEffectiveAmount", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getTransaction__GetLegs(), this.getTransaction(), "getLegs", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEClass(transactionAssertionEClass, TransactionAssertion.class, "TransactionAssertion", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(compositeAssertionEClass, CompositeAssertion.class, "CompositeAssertion", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEOperation(getCompositeAssertion__GetOpening(), this.getAssertion(), "getOpening", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getCompositeAssertion__GetStart(), theOccupancyPackage.getLocalDate(), "getStart", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getCompositeAssertion__GetDiscrepancy(), theEcorePackage.getEBigDecimal(), "getDiscrepancy", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(statementEClass, Statement.class, "Statement", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getStatement_Number(), theEcorePackage.getEString(), "number", null, 0, 1, Statement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(compositeTransactionEClass, CompositeTransaction.class, "CompositeTransaction", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEOperation(getCompositeTransaction__GetDiscrepancy(), theEcorePackage.getEBigDecimal(), "getDiscrepancy", 0, 1, !IS_UNIQUE, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(normalBalanceEEnum, NormalBalance.class, "NormalBalance");
		addEEnumLiteral(normalBalanceEEnum, NormalBalance.DEBIT);
		addEEnumLiteral(normalBalanceEEnum, NormalBalance.CREDIT);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/GenModel
		createGenModelAnnotations();
		// http://www.eclipse.org/emf/2011/Xcore
		createXcoreAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/GenModel</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createGenModelAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/GenModel";
		addAnnotation
		  (this,
		   source,
		   new String[] {
			   "documentation", "Accounting: ledgers of accounts, and entries in commodities that add up to balances.\n\nAccounting is a foundational model. Metrics are accounting: time spent at a step, tokens burned,\nstorage used, errors and retries are amounts booked to the components that spent them. An\nevaluation of an AI system is accounting too: retries, tokens in and out, and latency are booked\nat the points of a design space where they were measured, such as a large model and a small\none, and the balances at those points are what is compared. An architecture element is a ledger\nwith roll-ups: its build cost and running cost are the balances of its accounts, and the\nbalances of its parts roll up to it. Personal finances are the same model at the size of a\nhousehold, which is easy to check.\n\nA ledger contains commodities, accounts and sources. An account contains entries: transactions,\nwhich move amounts, and assertions, which state balances. Composite entries contain entries. A\nstatement is a composite assertion: it states the closing balance, and contains the opening\nbalance and the transactions. A year is a composite assertion that contains statements and\nstates nothing. A composite transaction is one amount made of parts, such as a receipt made of\nline items, or a request made of calls.\n\nThe other nano-models do the rest:\n  - Occupancy: an entry has a date, and can have occupancies too, for what a date does not say:\n    the point of a design space it was measured at, or a date relative to the start of the\n    composite entry that contains it, such as P14D. The date wins over the occupancies on the\n    calendar.\n  - Lifecycle: an entry is staged - scheduled, estimated, imported, reviewed, reconciled - with\n    the history of how it got there. Entries at future dates in the scheduled and estimated\n    stages are a forecast, and a budget.\n  - Role: who answers for an account, such as its owners.\n  - Kind: what an account is classified as, such as an asset or a liability.\n  - Work: what there is to do on a ledger, an account or an entry, such as reconciling a\n    transaction or closing a period. The work of the core model is a ledger itself, so what\n    the work takes is booked to it, and rolls up to the ledger that the work is in.\n  - Base: an amount or a balance can be computed by an evaluator, as a cell of a spreadsheet is\n    computed by its formula.\n\nContained elements are resolving and know their containers, so that a ledger can be kept in many\nfiles: an account in a file of its own, each statement in a file of its own, and so on down to\none file per transaction. A file loaded alone, such as the statement that a leg of a paycheck\nis in, names its container, so its entries know their account. A statement is loaded when it is\nread.\n\nReferences are by id. Every list of contained elements is keyed by id, so a reference in a file\nreads @accounts[id=\'checking\'] and not @accounts.0, and survives elements added, removed and\nreordered by hand. An id is required, and unique among the elements of its list: EMF resolves a\nfragment whose id is missing or shared to the first element that matches, which is the wrong\nelement and no error. AccountingSupport.identify sets the missing ids, and KeySupport.check\nreports the missing and the shared ones.\n\nRules:\n  - Amounts are signed. Debits are positive and credits are negative, so the legs of a balanced\n    transaction add up to zero in each commodity. Assets and expenses have positive balances,\n    income and liabilities negative ones. The normal balance of an account says how to show it.\n  - An entry is a record. A correction is a new entry, and the old one moves to another stage.\n  - A transaction can have one leg. The legs on other accounts can be added later, which is how\n    staged reconciliation works.\n  - What is booked is the transactions that contain no transactions: the parts of a composite\n    transaction are booked, and the composite is what they are checked against.\n  - An assertion states the balance at the end of its day. The opening balance of November is\n    stated on the 31st of October.",
			   "modelDirectory", "/org.nasdanika.sdk.runtime.models.core/src-gen",
			   "featureDelegation", "Dynamic",
			   "rootExtendsClass", "org.eclipse.emf.internal.cdo.CDOObjectImpl",
			   "complianceLevel", "25",
			   "suppressGenModelAnnotations", "false",
			   "copyrightFields", "false",
			   "operationReflection", "true",
			   "importOrganizing", "true",
			   "basePackage", "org.nasdanika.sdk.runtime.models.core"
		   });
		addAnnotation
		  (ledgerEClass,
		   source,
		   new String[] {
			   "documentation", "*\nThe root: one per household, per concern, or per architecture. Its dimensions include the\ncalendar that dates entries, its lifecycles stage entries, and its actors are the people and\norganizations that entries name as counterparties."
		   });
		addAnnotation
		  (getLedger__Balance__String_Commodity_LocalDate(),
		   source,
		   new String[] {
			   "documentation", "*\nThe balance in a commodity on a date of the accounts with an id, in this ledger and in the\nledgers inside it at any depth, such as the elements of a diagram and the work on accounts and\nentries, with their sub-accounts and the accounts referenced from them. So the running cost of\na system includes that of its parts, and the hours of a project those of its tasks, if both\nhave an account with the same id. An account that is reached twice is counted once, and the\nbalance is zero if there is no such account.\n\nWithout an id it is the balance of all accounts, which is zero for a ledger where every\nmovement has both legs. Without a commodity it is in the currency of this ledger, or of the\nnearest one around it that has one, and null if none has. Transactions dated after the date\nare left out; a null date takes all of them. Other commodities are not converted: for that,\nthere is AccountingSupport.value.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.balance(this, accountId, commodity, date);"
		   });
		addAnnotation
		  (getLedger_Currency(),
		   source,
		   new String[] {
			   "documentation", "*\nThe commodity balances are reported in, such as US dollars. If it is not set, the accounts of a\nledger inside another one, such as an element of a diagram, use the currency of the outer one."
		   });
		addAnnotation
		  (getLedger_EntryLifecycles(),
		   source,
		   new String[] {
			   "documentation", "*\nThe lifecycles of entries. Not those of the ledger itself: a ledger that is Staged, such as a\ndiagram element, refers to its own in lifecycles."
		   });
		addAnnotation
		  (getLedger_Actors(),
		   source,
		   new String[] {
			   "documentation", "* Counterparties and owners: an employer, a store, a bank, the members of the household."
		   });
		addAnnotation
		  (datedEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething that is as of a day: an entry, a conversion. The date is a value, and it is what most\nentries need. Occupancies are for the rest: a date relative to the start of the composite entry\nthat contains this one, a date that is not exactly known, and dimensions other than the\ncalendar, such as the point of a design space an amount was measured at. The two are combined,\nand the date wins over the occupancies on the calendar."
		   });
		addAnnotation
		  (getDated__GetEffectiveDate(),
		   source,
		   new String[] {
			   "documentation", "*\nThe date, or what the occupancies say on the calendar, with a relative date resolved. For a\ncomposite assertion it is the last day; for an entry with neither, the date of the composite\ntransaction it is a part of. Null if there is nothing to go by.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveDate(this);"
		   });
		addAnnotation
		  (getDated__GetEffectiveOccupancy(),
		   source,
		   new String[] {
			   "documentation", "*\nThe date and the occupancies combined, as an occupancy that is not contained anywhere: the\ncurrent occupancy with its extent on the calendar replaced by the effective date, or an\noccupancy of that date alone. For a composite assertion the extent on the calendar runs from\nits start to its date. Null if there is neither a date nor an occupancy.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveOccupancy(this);"
		   });
		addAnnotation
		  (getDated_Date(),
		   source,
		   new String[] {
			   "documentation", "* The day. If it is set, it wins over the occupancies on the calendar."
		   });
		addAnnotation
		  (commodityCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "*\nCommodities kept together: a ledger, or a group such as currencies or securities."
		   });
		addAnnotation
		  (abstractCommodityEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a list of commodities holds: a commodity, a group of them, or a reference to one that is\ndefined somewhere else, for example in a shared catalog of currencies."
		   });
		addAnnotation
		  (getAbstractCommodity_Catalog(),
		   source,
		   new String[] {
			   "documentation", "* The catalog that holds this commodity. A commodity in a file of its own names it there."
		   });
		addAnnotation
		  (commodityEClass,
		   source,
		   new String[] {
			   "documentation", "*\nAnything countable: currencies, securities, points, miles, credits of a membership, tokens of a\nmodel, retries, milliseconds, page visits."
		   });
		addAnnotation
		  (getCommodity__GetConversion__Commodity_LocalDate(),
		   source,
		   new String[] {
			   "documentation", "*\nThe conversion to a target that holds on a date: the latest one at or before the date, or\nthe earliest one if there is none before it. Null if there is no conversion to the target.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getConversion(this, target, date);"
		   });
		addAnnotation
		  (getCommodity__Convert__BigDecimal_Commodity_LocalDate(),
		   source,
		   new String[] {
			   "documentation", "*\nA quantity of this commodity in a target commodity, on a date. The quantity itself if the\ntarget is this commodity, and null if there is no conversion.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.convert(this, quantity, target, date);"
		   });
		addAnnotation
		  (getCommodity_Code(),
		   source,
		   new String[] {
			   "documentation", "* ISO 4217 code of a currency, ticker of a security, or a code of one\'s own."
		   });
		addAnnotation
		  (getCommodity_Symbol(),
		   source,
		   new String[] {
			   "documentation", "* What amounts are shown with, such as $."
		   });
		addAnnotation
		  (getCommodity_FractionDigits(),
		   source,
		   new String[] {
			   "documentation", "* Digits after the decimal point: 2 for US dollars, 4 for fractional shares."
		   });
		addAnnotation
		  (getCommodity_Conversions(),
		   source,
		   new String[] {
			   "documentation", "* What a unit is worth in other commodities, where and when."
		   });
		addAnnotation
		  (commodityGroupEClass,
		   source,
		   new String[] {
			   "documentation", "*\nCommodities that belong together, such as currencies or the securities of an exchange."
		   });
		addAnnotation
		  (commodityReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA commodity defined somewhere else."
		   });
		addAnnotation
		  (conversionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a unit of a commodity is worth in a target commodity, as of a day: a share of an ETF in US\ndollars at the close, a credit of a membership in US dollars, a million tokens of a model in US\ndollars. Occupancies say where else it holds, such as on which exchange."
		   });
		addAnnotation
		  (getConversion_Buy(),
		   source,
		   new String[] {
			   "documentation", "* What a unit costs in the target."
		   });
		addAnnotation
		  (getConversion_Sell(),
		   source,
		   new String[] {
			   "documentation", "* What a unit fetches in the target. Unset where only one rate is known."
		   });
		addAnnotation
		  (getConversion_Per(),
		   source,
		   new String[] {
			   "documentation", "* How many units the rates are for, such as a million tokens. One if unset."
		   });
		addAnnotation
		  (accountCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "*\nAccounts kept together: a ledger, or an account with its sub-accounts."
		   });
		addAnnotation
		  (abstractAccountEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a list of accounts holds: an account, or a reference to one that is in another place of\nthe hierarchy or in another ledger. A reference rolls up into the catalog that holds it, so an\naccount can be counted in two views; counting it twice in one is the modeler\'s call."
		   });
		addAnnotation
		  (getAbstractAccount_Catalog(),
		   source,
		   new String[] {
			   "documentation", "* The catalog that holds this account. An account in a file of its own names it there."
		   });
		addAnnotation
		  (normalBalanceEEnum,
		   source,
		   new String[] {
			   "documentation", "* How the balance of an account is shown."
		   });
		addAnnotation
		  (normalBalanceEEnum.getELiterals().get(0),
		   source,
		   new String[] {
			   "documentation", "* Assets and expenses: a positive balance is shown as it is."
		   });
		addAnnotation
		  (normalBalanceEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", "* Income, liabilities and equity: a negative balance is shown as a positive one."
		   });
		addAnnotation
		  (accountEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA node of the account hierarchy. An account can hold balances in several commodities, such as\na brokerage account with cash and shares. Its entries are its current entries and the composite\nentries, such as years and statements, that contain the rest. Its occupancies say when it is\nopen, and its roles who answers for it."
		   });
		addAnnotation
		  (getAccount__GetLedger(),
		   source,
		   new String[] {
			   "documentation", "* The ledger the account is in, through its catalogs.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getLedger(this);"
		   });
		addAnnotation
		  (getAccount__GetDefaultCommodity(),
		   source,
		   new String[] {
			   "documentation", "* The commodity of entries that do not name one: the first commodity of this account or of the one above, or the currency of the nearest ledger that has one.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getDefaultCommodity(this);"
		   });
		addAnnotation
		  (getAccount__GetEffectiveNormalBalance(),
		   source,
		   new String[] {
			   "documentation", "* The normal balance of this account, or of the nearest one above that has one, or debit.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveNormalBalance(this);"
		   });
		addAnnotation
		  (getAccount__Balance__Commodity_LocalDate(),
		   source,
		   new String[] {
			   "documentation", "*\nThe balance in a commodity on a date, with the sub-accounts and the accounts referenced from\nhere rolled up. Transactions dated after the date are left out; a null date takes all of them.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.balance(this, commodity, date);"
		   });
		addAnnotation
		  (getAccount_Commodities(),
		   source,
		   new String[] {
			   "documentation", "* The commodities the account may hold. Empty means unrestricted. The first is the default."
		   });
		addAnnotation
		  (getAccount_NormalBalance(),
		   source,
		   new String[] {
			   "documentation", "* How the balance is shown. Unset means as the parent account shows it, and debit at the top."
		   });
		addAnnotation
		  (accountReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nAn account used in another place of the hierarchy, or from another ledger."
		   });
		addAnnotation
		  (sourceCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSources kept together: a ledger, or a group such as the downloads of one institution."
		   });
		addAnnotation
		  (abstractSourceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a list of sources holds: a source, a group of them, or a reference to one."
		   });
		addAnnotation
		  (getAbstractSource_Catalog(),
		   source,
		   new String[] {
			   "documentation", "* The catalog that holds this source. A source in a file of its own names it there."
		   });
		addAnnotation
		  (sourceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhere entries came from: a statement file, a download from an institution, manual entry. For\nstaged reconciliation and for audit."
		   });
		addAnnotation
		  (getSource_Location(),
		   source,
		   new String[] {
			   "documentation", "* Where the artifact is, such as the URI of a QFX, OFX or CSV file, or of an endpoint."
		   });
		addAnnotation
		  (getSource_Format(),
		   source,
		   new String[] {
			   "documentation", "* The format of the artifact, such as QFX, OFX, CSV or manual."
		   });
		addAnnotation
		  (entryContainerEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething that contains entries: an account, and a composite entry."
		   });
		addAnnotation
		  (getEntryContainer__GetAllEntries(),
		   source,
		   new String[] {
			   "documentation", "* The entries in this container and in the composite entries among them, at any depth, by date, the composite entries included.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getAllEntries(this);"
		   });
		addAnnotation
		  (entryEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA record in an account: an assertion, a statement of fact about the account at a date, or a\ntransaction, a movement. A transaction can also be an assertion.\n\nThe stage is a sojourn in a stage of a lifecycle, such as scheduled, estimated, imported,\nreviewed or reconciled, with the history of how the entry got there."
		   });
		addAnnotation
		  (getEntry__GetAccount(),
		   source,
		   new String[] {
			   "documentation", "* The account of the entry, through the composite entries that contain it.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getAccount(this);"
		   });
		addAnnotation
		  (getEntry__GetStage(),
		   source,
		   new String[] {
			   "documentation", "* The current stage, or the first of them if the entry is in several lifecycles. Null before the first sojourn.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getStage(this);"
		   });
		addAnnotation
		  (getEntry__GetEffectiveCommodity(),
		   source,
		   new String[] {
			   "documentation", "* The commodity, or the default commodity of the account.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveCommodity(this);"
		   });
		addAnnotation
		  (getEntry_Container(),
		   source,
		   new String[] {
			   "documentation", "* The account or the composite entry that contains this one. An entry in a file of its own names it there."
		   });
		addAnnotation
		  (getEntry_Source(),
		   source,
		   new String[] {
			   "documentation", "* Which import, statement or observation produced this entry."
		   });
		addAnnotation
		  (getEntry_Commodity(),
		   source,
		   new String[] {
			   "documentation", "* The commodity. Unset means the default commodity of the account."
		   });
		addAnnotation
		  (getEntry_Counterparty(),
		   source,
		   new String[] {
			   "documentation", "* Who is on the other side: a store, an employer, a bank."
		   });
		addAnnotation
		  (assertionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA statement of fact about the account: its balance at the end of a day, such as the balance on\na statement."
		   });
		addAnnotation
		  (getAssertion__GetEffectiveBalance(),
		   source,
		   new String[] {
			   "documentation", "* The balance: what the evaluator computes, or the value, rounded to the digits of the commodity.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveBalance(this);"
		   });
		addAnnotation
		  (getAssertion_Balance(),
		   source,
		   new String[] {
			   "documentation", "* The balance as a value."
		   });
		addAnnotation
		  (getAssertion_BalanceEvaluator(),
		   source,
		   new String[] {
			   "documentation", "*\nThe balance as a formula. If it is set, it is what counts, and it can compute the balance\nfrom the value, which it sees as balance. It also sees the assertion as entry, its account as\naccount, the ledger as ledger, and the effective date as date."
		   });
		addAnnotation
		  (transactionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA movement on the account, with the legs on other accounts that it corresponds to, where they\nare known. A paycheck is one leg on the employer\'s income account, with legs for taxes,\nretirement contributions, and the deposits to checking and savings."
		   });
		addAnnotation
		  (getTransaction__GetEffectiveAmount(),
		   source,
		   new String[] {
			   "documentation", "*\nThe amount: what the evaluator computes, or the value, rounded to the digits of the\ncommodity. For a composite transaction with neither, the sum of its parts.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveAmount(this);"
		   });
		addAnnotation
		  (getTransaction__GetLegs(),
		   source,
		   new String[] {
			   "documentation", "* All legs of the movement: this one and those it corresponds to, directly or through other legs.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getLegs(this);"
		   });
		addAnnotation
		  (getTransaction_Amount(),
		   source,
		   new String[] {
			   "documentation", "* The amount as a value. Positive is a debit, negative a credit."
		   });
		addAnnotation
		  (getTransaction_AmountEvaluator(),
		   source,
		   new String[] {
			   "documentation", "*\nThe amount as a formula. If it is set, it is what counts, and it can compute the amount from\nthe value, which it sees as amount. It also sees the transaction as entry, its account as\naccount, the ledger as ledger, the effective date as date, and the other legs as others, so\na leg can be a share of another one, or what balances them."
		   });
		addAnnotation
		  (getTransaction_Correspondents(),
		   source,
		   new String[] {
			   "documentation", "*\nThe other legs of the movement. Symmetric by convention, since a reference cannot be its own\nopposite: link legs with AccountingSupport.correspond, which sets both sides. A leg reached\nfrom either side is a leg."
		   });
		addAnnotation
		  (transactionAssertionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA transaction that is also an assertion: both the movement and the resulting balance are known\nfacts, such as a line of a statement with the running balance."
		   });
		addAnnotation
		  (compositeAssertionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nAn assertion that contains entries: a period. A statement states the closing balance, and\ncontains the opening balance, as an assertion dated the day before its first day, and the\ntransactions; it reconciles if they add up. A year contains statements or months and states\nnothing. A forecast or a budget contains entries at future dates.\n\nIts date is its last day. Its first day is the day after the opening balance, or the start of\nits occupancy on the calendar, or the earliest of its entries."
		   });
		addAnnotation
		  (getCompositeAssertion__GetOpening(),
		   source,
		   new String[] {
			   "documentation", "* The opening balance: the earliest of the assertions among the entries that are neither composite nor transactions. Null if there is none.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getOpening(this);"
		   });
		addAnnotation
		  (getCompositeAssertion__GetStart(),
		   source,
		   new String[] {
			   "documentation", "* The first day.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getStart(this);"
		   });
		addAnnotation
		  (getCompositeAssertion__GetDiscrepancy(),
		   source,
		   new String[] {
			   "documentation", "*\nThe closing balance less the opening balance and the booked transactions in it, in the\ncommodity of the opening balance: zero for a period that reconciles. Null if there is no\nclosing or no opening balance.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getDiscrepancy(this);"
		   });
		addAnnotation
		  (statementEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA period as an institution reports it: a bank statement, a quarterly report of a retirement\nplan. Its source is the file it came from."
		   });
		addAnnotation
		  (getStatement_Number(),
		   source,
		   new String[] {
			   "documentation", "* The number the institution gives the statement."
		   });
		addAnnotation
		  (compositeTransactionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA transaction made of parts: a receipt made of line items, a request made of calls, a run of an\nevaluation made of retries. The parts are booked, and the composite is not. Its amount, if it\nhas one, is what the parts are checked against; without one, its amount is their sum. A part\nwithout a date is as of the date of the composite."
		   });
		addAnnotation
		  (getCompositeTransaction__GetDiscrepancy(),
		   source,
		   new String[] {
			   "documentation", "*\nThe amount less the sum of the parts in its commodity: zero if they add up. Null if the\ncomposite has no amount of its own, or no parts.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getDiscrepancy(this);"
		   });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2011/Xcore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createXcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2011/Xcore";
		addAnnotation
		  (this,
		   source,
		   new String[] {
			   "Ecore", "http://www.eclipse.org/emf/2002/Ecore",
			   "GenModel", "http://www.eclipse.org/emf/2002/GenModel",
			   "Nasdanika", "urn:org.nasdanika"
		   });
	}

} //AccountingPackageImpl
