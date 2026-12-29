/**
 */
package org.nasdanika.sdk.runtime.models.core.change.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.change.AbstractChange;
import org.nasdanika.sdk.runtime.models.core.change.AddChange;
import org.nasdanika.sdk.runtime.models.core.change.Change;
import org.nasdanika.sdk.runtime.models.core.change.ChangeCatalog;
import org.nasdanika.sdk.runtime.models.core.change.ChangeFactory;
import org.nasdanika.sdk.runtime.models.core.change.ChangeMode;
import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;
import org.nasdanika.sdk.runtime.models.core.change.ChangeReference;
import org.nasdanika.sdk.runtime.models.core.change.ChangeSet;
import org.nasdanika.sdk.runtime.models.core.change.Changing;
import org.nasdanika.sdk.runtime.models.core.change.DeleteChange;
import org.nasdanika.sdk.runtime.models.core.change.FeatureChange;
import org.nasdanika.sdk.runtime.models.core.change.RemoveChange;
import org.nasdanika.sdk.runtime.models.core.change.SetChange;
import org.nasdanika.sdk.runtime.models.core.change.UnsetChange;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ChangePackageImpl extends EPackageImpl implements ChangePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass changingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractChangeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass changeSetEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass changeReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass changeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass featureChangeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass setChangeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass unsetChangeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass addChangeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass removeChangeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass deleteChangeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass changeCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum changeModeEEnum = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private ChangePackageImpl() {
		super(eNS_URI, ChangeFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link ChangePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static ChangePackage init() {
		if (isInited) return (ChangePackage)EPackage.Registry.INSTANCE.getEPackage(ChangePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredChangePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		ChangePackageImpl theChangePackage = registeredChangePackage instanceof ChangePackageImpl ? (ChangePackageImpl)registeredChangePackage : new ChangePackageImpl();

		isInited = true;

		// Initialize simple dependencies
		BasePackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theChangePackage.createPackageContents();

		// Initialize created meta-data
		theChangePackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theChangePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(ChangePackage.eNS_URI, theChangePackage);
		return theChangePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getChanging() {
		return changingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getChanging_Changes() {
		return (EReference)changingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractChange() {
		return abstractChangeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getChangeSet() {
		return changeSetEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getChangeReference() {
		return changeReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getChangeReference_Target() {
		return (EReference)changeReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getChange() {
		return changeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getChange_Selector() {
		return (EReference)changeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getChange_Mode() {
		return (EAttribute)changeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getFeatureChange() {
		return featureChangeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFeatureChange_Feature() {
		return (EAttribute)featureChangeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSetChange() {
		return setChangeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getSetChange_Value() {
		return (EReference)setChangeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSetChange_Literal() {
		return (EAttribute)setChangeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getUnsetChange() {
		return unsetChangeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAddChange() {
		return addChangeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAddChange_Value() {
		return (EReference)addChangeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAddChange_Literal() {
		return (EAttribute)addChangeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAddChange_Position() {
		return (EAttribute)addChangeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getRemoveChange() {
		return removeChangeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getRemoveChange_Value() {
		return (EReference)removeChangeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDeleteChange() {
		return deleteChangeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getChangeCatalog() {
		return changeCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getChangeCatalog_Changes() {
		return (EReference)changeCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getChangeCatalog_Catalogs() {
		return (EReference)changeCatalogEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getChangeMode() {
		return changeModeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ChangeFactory getChangeFactory() {
		return (ChangeFactory)getEFactoryInstance();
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
		changingEClass = createEClass(CHANGING);
		createEReference(changingEClass, CHANGING__CHANGES);

		abstractChangeEClass = createEClass(ABSTRACT_CHANGE);

		changeSetEClass = createEClass(CHANGE_SET);

		changeReferenceEClass = createEClass(CHANGE_REFERENCE);
		createEReference(changeReferenceEClass, CHANGE_REFERENCE__TARGET);

		changeEClass = createEClass(CHANGE);
		createEReference(changeEClass, CHANGE__SELECTOR);
		createEAttribute(changeEClass, CHANGE__MODE);

		featureChangeEClass = createEClass(FEATURE_CHANGE);
		createEAttribute(featureChangeEClass, FEATURE_CHANGE__FEATURE);

		setChangeEClass = createEClass(SET_CHANGE);
		createEReference(setChangeEClass, SET_CHANGE__VALUE);
		createEAttribute(setChangeEClass, SET_CHANGE__LITERAL);

		unsetChangeEClass = createEClass(UNSET_CHANGE);

		addChangeEClass = createEClass(ADD_CHANGE);
		createEReference(addChangeEClass, ADD_CHANGE__VALUE);
		createEAttribute(addChangeEClass, ADD_CHANGE__LITERAL);
		createEAttribute(addChangeEClass, ADD_CHANGE__POSITION);

		removeChangeEClass = createEClass(REMOVE_CHANGE);
		createEReference(removeChangeEClass, REMOVE_CHANGE__VALUE);

		deleteChangeEClass = createEClass(DELETE_CHANGE);

		changeCatalogEClass = createEClass(CHANGE_CATALOG);
		createEReference(changeCatalogEClass, CHANGE_CATALOG__CHANGES);
		createEReference(changeCatalogEClass, CHANGE_CATALOG__CATALOGS);

		// Create enums
		changeModeEEnum = createEEnum(CHANGE_MODE);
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
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		abstractChangeEClass.getESuperTypes().add(theBasePackage.getModelElement());
		changeSetEClass.getESuperTypes().add(this.getAbstractChange());
		changeSetEClass.getESuperTypes().add(this.getChanging());
		changeReferenceEClass.getESuperTypes().add(this.getAbstractChange());
		changeEClass.getESuperTypes().add(this.getAbstractChange());
		featureChangeEClass.getESuperTypes().add(this.getChange());
		setChangeEClass.getESuperTypes().add(this.getFeatureChange());
		unsetChangeEClass.getESuperTypes().add(this.getFeatureChange());
		addChangeEClass.getESuperTypes().add(this.getFeatureChange());
		removeChangeEClass.getESuperTypes().add(this.getFeatureChange());
		deleteChangeEClass.getESuperTypes().add(this.getChange());
		changeCatalogEClass.getESuperTypes().add(theBasePackage.getNamedElement());

		// Initialize classes, features, and operations; add parameters
		initEClass(changingEClass, Changing.class, "Changing", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getChanging_Changes(), this.getAbstractChange(), null, "changes", null, 0, -1, Changing.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractChangeEClass, AbstractChange.class, "AbstractChange", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(changeSetEClass, ChangeSet.class, "ChangeSet", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(changeReferenceEClass, ChangeReference.class, "ChangeReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getChangeReference_Target(), this.getAbstractChange(), null, "target", null, 0, 1, ChangeReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(changeEClass, Change.class, "Change", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getChange_Selector(), theBasePackage.getEvaluator(), null, "selector", null, 0, 1, Change.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getChange_Mode(), this.getChangeMode(), "mode", null, 0, 1, Change.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(featureChangeEClass, FeatureChange.class, "FeatureChange", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getFeatureChange_Feature(), theEcorePackage.getEString(), "feature", null, 0, 1, FeatureChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(setChangeEClass, SetChange.class, "SetChange", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getSetChange_Value(), theBasePackage.getEvaluator(), null, "value", null, 0, 1, SetChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSetChange_Literal(), theEcorePackage.getEString(), "literal", null, 0, 1, SetChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(unsetChangeEClass, UnsetChange.class, "UnsetChange", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(addChangeEClass, AddChange.class, "AddChange", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAddChange_Value(), theBasePackage.getEvaluator(), null, "value", null, 0, 1, AddChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAddChange_Literal(), theEcorePackage.getEString(), "literal", null, 0, 1, AddChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAddChange_Position(), theEcorePackage.getEInt(), "position", "-1", 0, 1, AddChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(removeChangeEClass, RemoveChange.class, "RemoveChange", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRemoveChange_Value(), theBasePackage.getEvaluator(), null, "value", null, 0, 1, RemoveChange.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(deleteChangeEClass, DeleteChange.class, "DeleteChange", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(changeCatalogEClass, ChangeCatalog.class, "ChangeCatalog", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getChangeCatalog_Changes(), this.getAbstractChange(), null, "changes", null, 0, -1, ChangeCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChangeCatalog_Catalogs(), this.getChangeCatalog(), null, "catalogs", null, 0, -1, ChangeCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(changeModeEEnum, ChangeMode.class, "ChangeMode");
		addEEnumLiteral(changeModeEEnum, ChangeMode.DEFAULT);
		addEEnumLiteral(changeModeEEnum, ChangeMode.CONSTRAINT);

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
			   "documentation", "Changes as data.\n\nInspired by EMF Change, with two differences. A change finds what it changes with a selector, an\nevaluator run in the context of a host object, where EMF Change holds a reference to the object.\nAnd a new value can be computed from that context, where EMF Change holds the value. So a change\ncan be written before the objects it applies to exist, kept in a catalog, and applied to many\nhosts: a kind applies its changes to whatever it classifies, and a transition applies its changes\nto what moves.\n\nA change is a plan: it can be validated, shown and approved before anything is applied. Applying\nit is recorded by the ChangeRecorder of EMF, whose ChangeDescription is the reverse delta.\n\nRules, from the roadmap:\n  - Changes apply in order, and each sees the result of those before it.\n  - A change sets values in the structure its host has, and never adds to that structure. A\n    feature that the class of the host does not have is a diagnostic.\n  - Selectors and values are side-effect free. XPath is the default language for catalogs that\n    are not trusted to run scripts.",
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
		  (changeModeEEnum,
		   source,
		   new String[] {
			   "documentation", "*\nWhether the host may say otherwise."
		   });
		addAnnotation
		  (changeModeEEnum.getELiterals().get(0),
		   source,
		   new String[] {
			   "documentation", "* A default: a value the host sets itself wins."
		   });
		addAnnotation
		  (changeModeEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", "* A constraint: a host value that differs is a diagnostic, not an override."
		   });
		addAnnotation
		  (changingEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething that carries changes to apply to a host: a kind, a transition."
		   });
		addAnnotation
		  (abstractChangeEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a list of changes holds: a change, a set of changes, or a reference to either in a catalog."
		   });
		addAnnotation
		  (changeSetEClass,
		   source,
		   new String[] {
			   "documentation", "*\nChanges applied together and in order."
		   });
		addAnnotation
		  (changeReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA change kept in a catalog, used from somewhere else."
		   });
		addAnnotation
		  (changeEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA change to the objects a selector finds."
		   });
		addAnnotation
		  (getChange_Selector(),
		   source,
		   new String[] {
			   "documentation", "*\nFinds the objects to change, in the context of the host. Without a selector the host itself\nis changed."
		   });
		addAnnotation
		  (featureChangeEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA change to one feature of the selected objects, by name: the objects may be of different classes."
		   });
		addAnnotation
		  (setChangeEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSets a single-valued feature."
		   });
		addAnnotation
		  (getSetChange_Value(),
		   source,
		   new String[] {
			   "documentation", "*\nComputes the new value from the context: the host, the selected object and its current value."
		   });
		addAnnotation
		  (getSetChange_Literal(),
		   source,
		   new String[] {
			   "documentation", "*\nThe new value as text, converted to the type of the feature, for the common case that needs\nno computation."
		   });
		addAnnotation
		  (addChangeEClass,
		   source,
		   new String[] {
			   "documentation", "*\nAdds to a many-valued feature."
		   });
		addAnnotation
		  (getAddChange_Position(),
		   source,
		   new String[] {
			   "documentation", "* Where to add. Negative adds at the end."
		   });
		addAnnotation
		  (removeChangeEClass,
		   source,
		   new String[] {
			   "documentation", "*\nRemoves from a many-valued feature what the value evaluator selects."
		   });
		addAnnotation
		  (deleteChangeEClass,
		   source,
		   new String[] {
			   "documentation", "*\nRemoves the selected objects from their containers."
		   });
		addAnnotation
		  (changeCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "*\nChanges published together, to be referenced."
		   });
	}

} //ChangePackageImpl
