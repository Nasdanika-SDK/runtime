/**
 */
package org.nasdanika.sdk.runtime.models.core.kind.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

import org.nasdanika.sdk.runtime.models.core.kind.AbstractKind;
import org.nasdanika.sdk.runtime.models.core.kind.Classification;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class KindPackageImpl extends EPackageImpl implements KindPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass kindedEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractKindEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass kindEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass kindReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass kindCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass classificationEClass = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.kind.KindPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private KindPackageImpl() {
		super(eNS_URI, KindFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link KindPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static KindPackage init() {
		if (isInited) return (KindPackage)EPackage.Registry.INSTANCE.getEPackage(KindPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredKindPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		KindPackageImpl theKindPackage = registeredKindPackage instanceof KindPackageImpl ? (KindPackageImpl)registeredKindPackage : new KindPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		BasePackage.eINSTANCE.eClass();
		ChangePackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		OccupancyPackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theKindPackage.createPackageContents();

		// Initialize created meta-data
		theKindPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theKindPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(KindPackage.eNS_URI, theKindPackage);
		return theKindPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getKinded() {
		return kindedEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getKinded_Kinds() {
		return (EReference)kindedEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractKind() {
		return abstractKindEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getKind() {
		return kindEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getKind_Name() {
		return (EAttribute)kindEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getKind_Specializes() {
		return (EReference)kindEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getKindReference() {
		return kindReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getKindReference_Target() {
		return (EReference)kindReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getKindCatalog() {
		return kindCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getKindCatalog_Kinds() {
		return (EReference)kindCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getKindCatalog_Catalogs() {
		return (EReference)kindCatalogEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getClassification() {
		return classificationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getClassification_Kind() {
		return (EReference)classificationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public KindFactory getKindFactory() {
		return (KindFactory)getEFactoryInstance();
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
		kindedEClass = createEClass(KINDED);
		createEReference(kindedEClass, KINDED__KINDS);

		abstractKindEClass = createEClass(ABSTRACT_KIND);

		kindEClass = createEClass(KIND);
		createEAttribute(kindEClass, KIND__NAME);
		createEReference(kindEClass, KIND__SPECIALIZES);

		kindReferenceEClass = createEClass(KIND_REFERENCE);
		createEReference(kindReferenceEClass, KIND_REFERENCE__TARGET);

		kindCatalogEClass = createEClass(KIND_CATALOG);
		createEReference(kindCatalogEClass, KIND_CATALOG__KINDS);
		createEReference(kindCatalogEClass, KIND_CATALOG__CATALOGS);

		classificationEClass = createEClass(CLASSIFICATION);
		createEReference(classificationEClass, CLASSIFICATION__KIND);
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
		ChangePackage theChangePackage = (ChangePackage)EPackage.Registry.INSTANCE.getEPackage(ChangePackage.eNS_URI);
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);
		OccupancyPackage theOccupancyPackage = (OccupancyPackage)EPackage.Registry.INSTANCE.getEPackage(OccupancyPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		abstractKindEClass.getESuperTypes().add(theBasePackage.getModelElement());
		kindEClass.getESuperTypes().add(this.getAbstractKind());
		kindEClass.getESuperTypes().add(theChangePackage.getChanging());
		kindReferenceEClass.getESuperTypes().add(this.getAbstractKind());
		kindCatalogEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		classificationEClass.getESuperTypes().add(theOccupancyPackage.getOccupancy());

		// Initialize classes, features, and operations; add parameters
		initEClass(kindedEClass, Kinded.class, "Kinded", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getKinded_Kinds(), this.getAbstractKind(), null, "kinds", null, 0, -1, Kinded.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractKindEClass, AbstractKind.class, "AbstractKind", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(kindEClass, Kind.class, "Kind", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getKind_Name(), theEcorePackage.getEString(), "name", null, 0, 1, Kind.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getKind_Specializes(), this.getKind(), null, "specializes", null, 0, -1, Kind.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(kindReferenceEClass, KindReference.class, "KindReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getKindReference_Target(), this.getKind(), null, "target", null, 0, 1, KindReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(kindCatalogEClass, KindCatalog.class, "KindCatalog", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getKindCatalog_Kinds(), this.getKind(), null, "kinds", null, 0, -1, KindCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getKindCatalog_Catalogs(), this.getKindCatalog(), null, "catalogs", null, 0, -1, KindCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(classificationEClass, Classification.class, "Classification", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getClassification_Kind(), this.getAbstractKind(), null, "kind", null, 0, 1, Classification.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/GenModel
		createGenModelAnnotations();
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
			   "documentation", "Kinds: classification as data.\n\nA class says what an element is, for good. A kind says what it is classified as, and that can\nbe one of many, come from a catalog someone else publishes, and stop applying. A kind can also\nconfigure: it carries changes that apply to what it classifies, as the SKU of a vendor sets the\nmemory of the machines classified with it. Changes apply in the order of the specialization of\nthe kinds, linearized as C3 does it, and then in the order of the kinds of the host.\n\nThe boundary: a kind sets values in the structure its host has and never adds to it. A kind that\nwants a feature that the class of the host does not have wants to be a class.\n\nThe pattern of the nano-models is here in full: AbstractKind is what a list holds, Kind is the\ndefinition, KindCatalog publishes definitions, and KindReference uses one from a catalog. Since\nEMF containment can cross resources, a reference class is needed only where the user of a kind\nhas something of its own to say about the use.",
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
		  (kindedEClass,
		   source,
		   new String[] {
			   "documentation", "*\nAn element classified with kinds, in an order that matters when kinds configure."
		   });
		addAnnotation
		  (abstractKindEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a list of kinds holds: a kind defined in place, or a reference to one in a catalog."
		   });
		addAnnotation
		  (getKind_Specializes(),
		   source,
		   new String[] {
			   "documentation", "* The more general kinds. Several are allowed."
		   });
		addAnnotation
		  (classificationEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA classification that holds in a region, such as a period: an occupancy of its subject. Ending\nit removes the layer that the changes of the kind added, since changes are overlays and not\nmutations."
		   });
	}

} //KindPackageImpl
