/**
 */
package org.nasdanika.sdk.runtime.models.core.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.Document;
import org.nasdanika.sdk.runtime.models.core.DocumentCatalog;
import org.nasdanika.sdk.runtime.models.core.Section;
import org.nasdanika.sdk.runtime.models.core.Stakeholder;
import org.nasdanika.sdk.runtime.models.core.TextDocument;
import org.nasdanika.sdk.runtime.models.core.Work;

import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

import org.nasdanika.sdk.runtime.models.core.document.DocumentPackage;

import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;

import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;

import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;

import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

import org.nasdanika.sdk.runtime.models.core.role.RolePackage;

import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;

import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class CorePackageImpl extends EPackageImpl implements CorePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass textDocumentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass documentCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass documentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sectionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass stakeholderEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass workEClass = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.CorePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private CorePackageImpl() {
		super(eNS_URI, CoreFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link CorePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static CorePackage init() {
		if (isInited) return (CorePackage)EPackage.Registry.INSTANCE.getEPackage(CorePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredCorePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		CorePackageImpl theCorePackage = registeredCorePackage instanceof CorePackageImpl ? (CorePackageImpl)registeredCorePackage : new CorePackageImpl();

		isInited = true;

		// Initialize simple dependencies
		BasePackage.eINSTANCE.eClass();
		RolePackage.eINSTANCE.eClass();
		OccupancyPackage.eINSTANCE.eClass();
		IamPackage.eINSTANCE.eClass();
		LifecyclePackage.eINSTANCE.eClass();
		SealPackage.eINSTANCE.eClass();
		DocumentPackage.eINSTANCE.eClass();
		EnterprisePackage.eINSTANCE.eClass();
		WorkPackage.eINSTANCE.eClass();
		AccountingPackage.eINSTANCE.eClass();
		KindPackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		ChangePackage.eINSTANCE.eClass();
		FlowPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theCorePackage.createPackageContents();

		// Initialize created meta-data
		theCorePackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theCorePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(CorePackage.eNS_URI, theCorePackage);
		return theCorePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTextDocument() {
		return textDocumentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDocumentCatalog() {
		return documentCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDocument() {
		return documentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSection() {
		return sectionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getStakeholder() {
		return stakeholderEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getWork() {
		return workEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CoreFactory getCoreFactory() {
		return (CoreFactory)getEFactoryInstance();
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
		textDocumentEClass = createEClass(TEXT_DOCUMENT);

		documentCatalogEClass = createEClass(DOCUMENT_CATALOG);

		documentEClass = createEClass(DOCUMENT);

		sectionEClass = createEClass(SECTION);

		stakeholderEClass = createEClass(STAKEHOLDER);

		workEClass = createEClass(WORK);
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
		BasePackage theBasePackage = (BasePackage)EPackage.Registry.INSTANCE.getEPackage(BasePackage.eNS_URI);
		RolePackage theRolePackage = (RolePackage)EPackage.Registry.INSTANCE.getEPackage(RolePackage.eNS_URI);
		OccupancyPackage theOccupancyPackage = (OccupancyPackage)EPackage.Registry.INSTANCE.getEPackage(OccupancyPackage.eNS_URI);
		IamPackage theIamPackage = (IamPackage)EPackage.Registry.INSTANCE.getEPackage(IamPackage.eNS_URI);
		LifecyclePackage theLifecyclePackage = (LifecyclePackage)EPackage.Registry.INSTANCE.getEPackage(LifecyclePackage.eNS_URI);
		DocumentPackage theDocumentPackage = (DocumentPackage)EPackage.Registry.INSTANCE.getEPackage(DocumentPackage.eNS_URI);
		EnterprisePackage theEnterprisePackage = (EnterprisePackage)EPackage.Registry.INSTANCE.getEPackage(EnterprisePackage.eNS_URI);
		WorkPackage theWorkPackage = (WorkPackage)EPackage.Registry.INSTANCE.getEPackage(WorkPackage.eNS_URI);
		AccountingPackage theAccountingPackage = (AccountingPackage)EPackage.Registry.INSTANCE.getEPackage(AccountingPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		textDocumentEClass.getESuperTypes().add(theBasePackage.getTextDocument());
		textDocumentEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		textDocumentEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		textDocumentEClass.getESuperTypes().add(theIamPackage.getAccessControlled());
		textDocumentEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		documentCatalogEClass.getESuperTypes().add(theBasePackage.getDocumentCatalog());
		documentCatalogEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		documentCatalogEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		documentCatalogEClass.getESuperTypes().add(theIamPackage.getAccessControlled());
		documentCatalogEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		documentEClass.getESuperTypes().add(theDocumentPackage.getDocument());
		documentEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		documentEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		documentEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		sectionEClass.getESuperTypes().add(theDocumentPackage.getSection());
		sectionEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		sectionEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		sectionEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		stakeholderEClass.getESuperTypes().add(theEnterprisePackage.getStakeholder());
		stakeholderEClass.getESuperTypes().add(theRolePackage.getUndergoer());
		stakeholderEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		stakeholderEClass.getESuperTypes().add(theLifecyclePackage.getStaged());
		workEClass.getESuperTypes().add(theWorkPackage.getWork());
		workEClass.getESuperTypes().add(theAccountingPackage.getLedger());

		// Initialize classes, features, and operations; add parameters
		initEClass(textDocumentEClass, TextDocument.class, "TextDocument", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(documentCatalogEClass, DocumentCatalog.class, "DocumentCatalog", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(documentEClass, Document.class, "Document", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(sectionEClass, Section.class, "Section", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(stakeholderEClass, Stakeholder.class, "Stakeholder", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(workEClass, Work.class, "Work", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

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
			   "documentation", "The outer model: classes that need several of the other models, and the ones to create.\n\nThe models below are aspects, and a class takes the ones it needs by extending them. That works\nfor a class of one\'s own. A text, a folder of texts, a document, a section, a stakeholder and work are\ncreated and not extended, by readers of formats, by generators and by programs, so somebody has\nto say once and for all of them which aspects they have. This model says it.\n\nRules:\n  - A class is here only if it adds something. There is no NamedElement here: what has a name\n    extends the one of the base model.\n  - What is specialized here is abstract where it comes from, so there is one class to create.\n  - An aspect can be added later without breaking anybody, and cannot be taken away. All classes\n    have stages: a document can be a draft. Stages bring signatures and access control with them.",
			   "modelDirectory", "/org.nasdanika.sdk.runtime.models.core/src-gen",
			   "featureDelegation", "Dynamic",
			   "complianceLevel", "25",
			   "suppressGenModelAnnotations", "false",
			   "copyrightFields", "false",
			   "operationReflection", "true",
			   "importOrganizing", "true",
			   "basePackage", "org.nasdanika.sdk.runtime.models"
		   });
		addAnnotation
		  (textDocumentEClass,
		   source,
		   new String[] {
			   "documentation", "A text with those who answer for it, such as an author or an editor. Its occupancies say where\nand when it holds, and its entries who may read it. This is the text that setting the\ndocumentation of an element to a string makes."
		   });
		addAnnotation
		  (documentCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "A folder of documents with those who answer for it, where and when it holds, and who may read it."
		   });
		addAnnotation
		  (documentEClass,
		   source,
		   new String[] {
			   "documentation", "A document with those who answer for it, such as an owner or a reviewer, and where and when it\nholds: an edition for Canada, or one that applies from July."
		   });
		addAnnotation
		  (sectionEClass,
		   source,
		   new String[] {
			   "documentation", "A section with those who answer for it, which can be others than those of the document, and where\nand when it holds."
		   });
		addAnnotation
		  (stakeholderEClass,
		   source,
		   new String[] {
			   "documentation", "A stakeholder with those who speak for it: a representative of the customers, a contact at the\nregulator. Its occupancies say where and when it has the interest."
		   });
		addAnnotation
		  (workEClass,
		   source,
		   new String[] {
			   "documentation", "Work that is a ledger: what it takes, such as hours of people, tokens of assistants and materials,\nis booked to its accounts, and what its parts take rolls up. An estimate is an entry too, in\nan account of its own, so that the two can be compared. The ledger of a project has the calendar,\nthe actors and the commodities that its parts refer to."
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

} //CorePackageImpl
