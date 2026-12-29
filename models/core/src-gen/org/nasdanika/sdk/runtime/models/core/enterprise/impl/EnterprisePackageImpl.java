/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.enterprise.AbstractView;
import org.nasdanika.sdk.runtime.models.core.enterprise.Channel;
import org.nasdanika.sdk.runtime.models.core.enterprise.Concern;
import org.nasdanika.sdk.runtime.models.core.enterprise.Delivery;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterpriseCatalog;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterpriseFactory;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.Format;
import org.nasdanika.sdk.runtime.models.core.enterprise.Goal;
import org.nasdanika.sdk.runtime.models.core.enterprise.Influence;
import org.nasdanika.sdk.runtime.models.core.enterprise.Message;
import org.nasdanika.sdk.runtime.models.core.enterprise.Need;
import org.nasdanika.sdk.runtime.models.core.enterprise.PainPoint;
import org.nasdanika.sdk.runtime.models.core.enterprise.Part;
import org.nasdanika.sdk.runtime.models.core.enterprise.Representation;
import org.nasdanika.sdk.runtime.models.core.enterprise.RepresentationElement;
import org.nasdanika.sdk.runtime.models.core.enterprise.Stakeholder;
import org.nasdanika.sdk.runtime.models.core.enterprise.View;
import org.nasdanika.sdk.runtime.models.core.enterprise.ViewReference;
import org.nasdanika.sdk.runtime.models.core.enterprise.Viewpoint;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class EnterprisePackageImpl extends EPackageImpl implements EnterprisePackage {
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
	private EClass concernEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass goalEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass needEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass painPointEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass influenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass viewpointEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass formatEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass channelEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass representationElementEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass representationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractViewEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass viewEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass viewReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass messageEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass partEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass deliveryEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass enterpriseCatalogEClass = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private EnterprisePackageImpl() {
		super(eNS_URI, EnterpriseFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link EnterprisePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static EnterprisePackage init() {
		if (isInited) return (EnterprisePackage)EPackage.Registry.INSTANCE.getEPackage(EnterprisePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredEnterprisePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		EnterprisePackageImpl theEnterprisePackage = registeredEnterprisePackage instanceof EnterprisePackageImpl ? (EnterprisePackageImpl)registeredEnterprisePackage : new EnterprisePackageImpl();

		isInited = true;

		// Initialize simple dependencies
		BasePackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theEnterprisePackage.createPackageContents();

		// Initialize created meta-data
		theEnterprisePackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theEnterprisePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(EnterprisePackage.eNS_URI, theEnterprisePackage);
		return theEnterprisePackage;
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
	public EReference getStakeholder_Catalog() {
		return (EReference)stakeholderEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getStakeholder_Concerns() {
		return (EReference)stakeholderEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getStakeholder_Formats() {
		return (EReference)stakeholderEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getStakeholder_Channels() {
		return (EReference)stakeholderEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getConcern() {
		return concernEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getConcern_Stakeholder() {
		return (EReference)concernEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getConcern__GetInfluences() {
		return concernEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getGoal() {
		return goalEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getNeed() {
		return needEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPainPoint() {
		return painPointEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getInfluence() {
		return influenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getInfluence_Hinders() {
		return (EAttribute)influenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getViewpoint() {
		return viewpointEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getViewpoint_Frames() {
		return (EReference)viewpointEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getViewpoint_ElementKinds() {
		return (EReference)viewpointEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getFormat() {
		return formatEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getChannel() {
		return channelEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getChannel_Accepts() {
		return (EReference)channelEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getRepresentationElement() {
		return representationElementEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getRepresentationElement_Represents() {
		return (EReference)representationElementEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getRepresentation() {
		return representationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getRepresentation_Elements() {
		return (EReference)representationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractView() {
		return abstractViewEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getView() {
		return viewEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getView_Viewpoint() {
		return (EReference)viewEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getView_Representations() {
		return (EReference)viewEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getViewReference() {
		return viewReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getViewReference_Target() {
		return (EReference)viewReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getMessage() {
		return messageEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getMessage_Parts() {
		return (EReference)messageEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getMessage_Channel() {
		return (EReference)messageEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getMessage_Original() {
		return (EReference)messageEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getMessage_Deliveries() {
		return (EReference)messageEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPart() {
		return partEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPart_Message() {
		return (EReference)partEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPart_View() {
		return (EReference)partEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPart_Format() {
		return (EReference)partEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDelivery() {
		return deliveryEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDelivery_Message() {
		return (EReference)deliveryEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDelivery_Recipients() {
		return (EReference)deliveryEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getDelivery_At() {
		return (EAttribute)deliveryEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getEnterpriseCatalog() {
		return enterpriseCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEnterpriseCatalog_Stakeholders() {
		return (EReference)enterpriseCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEnterpriseCatalog_Viewpoints() {
		return (EReference)enterpriseCatalogEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEnterpriseCatalog_Formats() {
		return (EReference)enterpriseCatalogEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEnterpriseCatalog_Channels() {
		return (EReference)enterpriseCatalogEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getEnterpriseCatalog_Catalogs() {
		return (EReference)enterpriseCatalogEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EnterpriseFactory getEnterpriseFactory() {
		return (EnterpriseFactory)getEFactoryInstance();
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
		stakeholderEClass = createEClass(STAKEHOLDER);
		createEReference(stakeholderEClass, STAKEHOLDER__CATALOG);
		createEReference(stakeholderEClass, STAKEHOLDER__CONCERNS);
		createEReference(stakeholderEClass, STAKEHOLDER__FORMATS);
		createEReference(stakeholderEClass, STAKEHOLDER__CHANNELS);

		concernEClass = createEClass(CONCERN);
		createEReference(concernEClass, CONCERN__STAKEHOLDER);
		createEOperation(concernEClass, CONCERN___GET_INFLUENCES);

		goalEClass = createEClass(GOAL);

		needEClass = createEClass(NEED);

		painPointEClass = createEClass(PAIN_POINT);

		influenceEClass = createEClass(INFLUENCE);
		createEAttribute(influenceEClass, INFLUENCE__HINDERS);

		viewpointEClass = createEClass(VIEWPOINT);
		createEReference(viewpointEClass, VIEWPOINT__FRAMES);
		createEReference(viewpointEClass, VIEWPOINT__ELEMENT_KINDS);

		formatEClass = createEClass(FORMAT);

		channelEClass = createEClass(CHANNEL);
		createEReference(channelEClass, CHANNEL__ACCEPTS);

		representationElementEClass = createEClass(REPRESENTATION_ELEMENT);
		createEReference(representationElementEClass, REPRESENTATION_ELEMENT__REPRESENTS);

		representationEClass = createEClass(REPRESENTATION);
		createEReference(representationEClass, REPRESENTATION__ELEMENTS);

		abstractViewEClass = createEClass(ABSTRACT_VIEW);

		viewEClass = createEClass(VIEW);
		createEReference(viewEClass, VIEW__VIEWPOINT);
		createEReference(viewEClass, VIEW__REPRESENTATIONS);

		viewReferenceEClass = createEClass(VIEW_REFERENCE);
		createEReference(viewReferenceEClass, VIEW_REFERENCE__TARGET);

		messageEClass = createEClass(MESSAGE);
		createEReference(messageEClass, MESSAGE__PARTS);
		createEReference(messageEClass, MESSAGE__CHANNEL);
		createEReference(messageEClass, MESSAGE__ORIGINAL);
		createEReference(messageEClass, MESSAGE__DELIVERIES);

		partEClass = createEClass(PART);
		createEReference(partEClass, PART__MESSAGE);
		createEReference(partEClass, PART__VIEW);
		createEReference(partEClass, PART__FORMAT);

		deliveryEClass = createEClass(DELIVERY);
		createEReference(deliveryEClass, DELIVERY__MESSAGE);
		createEReference(deliveryEClass, DELIVERY__RECIPIENTS);
		createEAttribute(deliveryEClass, DELIVERY__AT);

		enterpriseCatalogEClass = createEClass(ENTERPRISE_CATALOG);
		createEReference(enterpriseCatalogEClass, ENTERPRISE_CATALOG__STAKEHOLDERS);
		createEReference(enterpriseCatalogEClass, ENTERPRISE_CATALOG__VIEWPOINTS);
		createEReference(enterpriseCatalogEClass, ENTERPRISE_CATALOG__FORMATS);
		createEReference(enterpriseCatalogEClass, ENTERPRISE_CATALOG__CHANNELS);
		createEReference(enterpriseCatalogEClass, ENTERPRISE_CATALOG__CATALOGS);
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
		RelatedPackage theRelatedPackage = (RelatedPackage)EPackage.Registry.INSTANCE.getEPackage(RelatedPackage.eNS_URI);
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		stakeholderEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		concernEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		concernEClass.getESuperTypes().add(theRelatedPackage.getRelated());
		goalEClass.getESuperTypes().add(this.getConcern());
		needEClass.getESuperTypes().add(this.getConcern());
		painPointEClass.getESuperTypes().add(this.getConcern());
		influenceEClass.getESuperTypes().add(theRelatedPackage.getRelationship());
		viewpointEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		formatEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		channelEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		representationElementEClass.getESuperTypes().add(theBasePackage.getModelElement());
		representationEClass.getESuperTypes().add(this.getRepresentationElement());
		abstractViewEClass.getESuperTypes().add(theBasePackage.getModelElement());
		viewEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		viewEClass.getESuperTypes().add(this.getAbstractView());
		viewReferenceEClass.getESuperTypes().add(this.getAbstractView());
		messageEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		partEClass.getESuperTypes().add(theBasePackage.getModelElement());
		deliveryEClass.getESuperTypes().add(theBasePackage.getModelElement());
		enterpriseCatalogEClass.getESuperTypes().add(theBasePackage.getNamedElement());

		// Initialize classes, features, and operations; add parameters
		initEClass(stakeholderEClass, Stakeholder.class, "Stakeholder", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getStakeholder_Catalog(), this.getEnterpriseCatalog(), this.getEnterpriseCatalog_Stakeholders(), "catalog", null, 0, 1, Stakeholder.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getStakeholder_Concerns(), this.getConcern(), this.getConcern_Stakeholder(), "concerns", null, 0, -1, Stakeholder.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getStakeholder_Formats(), this.getFormat(), null, "formats", null, 0, -1, Stakeholder.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getStakeholder_Channels(), this.getChannel(), null, "channels", null, 0, -1, Stakeholder.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(concernEClass, Concern.class, "Concern", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getConcern_Stakeholder(), this.getStakeholder(), this.getStakeholder_Concerns(), "stakeholder", null, 0, 1, Concern.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getConcern__GetInfluences(), this.getInfluence(), "getInfluences", 0, -1, !IS_UNIQUE, IS_ORDERED);

		initEClass(goalEClass, Goal.class, "Goal", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(needEClass, Need.class, "Need", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(painPointEClass, PainPoint.class, "PainPoint", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(influenceEClass, Influence.class, "Influence", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getInfluence_Hinders(), theEcorePackage.getEBoolean(), "hinders", null, 0, 1, Influence.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(viewpointEClass, Viewpoint.class, "Viewpoint", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getViewpoint_Frames(), this.getConcern(), null, "frames", null, 0, -1, Viewpoint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getViewpoint_ElementKinds(), theEcorePackage.getEClass(), null, "elementKinds", null, 0, -1, Viewpoint.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(formatEClass, Format.class, "Format", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(channelEClass, Channel.class, "Channel", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getChannel_Accepts(), this.getFormat(), null, "accepts", null, 0, -1, Channel.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(representationElementEClass, RepresentationElement.class, "RepresentationElement", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRepresentationElement_Represents(), theEcorePackage.getEObject(), null, "represents", null, 0, -1, RepresentationElement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(representationEClass, Representation.class, "Representation", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRepresentation_Elements(), this.getRepresentationElement(), null, "elements", null, 0, -1, Representation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractViewEClass, AbstractView.class, "AbstractView", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(viewEClass, View.class, "View", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getView_Viewpoint(), this.getViewpoint(), null, "viewpoint", null, 0, 1, View.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getView_Representations(), this.getRepresentation(), null, "representations", null, 0, -1, View.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(viewReferenceEClass, ViewReference.class, "ViewReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getViewReference_Target(), this.getView(), null, "target", null, 0, 1, ViewReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(messageEClass, Message.class, "Message", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getMessage_Parts(), this.getPart(), this.getPart_Message(), "parts", null, 0, -1, Message.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMessage_Channel(), this.getChannel(), null, "channel", null, 0, 1, Message.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMessage_Original(), this.getMessage(), null, "original", null, 0, 1, Message.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMessage_Deliveries(), this.getDelivery(), this.getDelivery_Message(), "deliveries", null, 0, -1, Message.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(partEClass, Part.class, "Part", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getPart_Message(), this.getMessage(), this.getMessage_Parts(), "message", null, 0, 1, Part.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPart_View(), this.getAbstractView(), null, "view", null, 0, 1, Part.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPart_Format(), this.getFormat(), null, "format", null, 0, 1, Part.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(deliveryEClass, Delivery.class, "Delivery", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getDelivery_Message(), this.getMessage(), this.getMessage_Deliveries(), "message", null, 0, 1, Delivery.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getDelivery_Recipients(), this.getStakeholder(), null, "recipients", null, 0, -1, Delivery.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getDelivery_At(), theEcorePackage.getEDate(), "at", null, 0, 1, Delivery.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(enterpriseCatalogEClass, EnterpriseCatalog.class, "EnterpriseCatalog", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getEnterpriseCatalog_Stakeholders(), this.getStakeholder(), this.getStakeholder_Catalog(), "stakeholders", null, 0, -1, EnterpriseCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getEnterpriseCatalog_Viewpoints(), this.getViewpoint(), null, "viewpoints", null, 0, -1, EnterpriseCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getEnterpriseCatalog_Formats(), this.getFormat(), null, "formats", null, 0, -1, EnterpriseCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getEnterpriseCatalog_Channels(), this.getChannel(), null, "channels", null, 0, -1, EnterpriseCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getEnterpriseCatalog_Catalogs(), this.getEnterpriseCatalog(), null, "catalogs", null, 0, -1, EnterpriseCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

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
			   "documentation", "The first model of any effort: who the stakeholders are, what concerns them, and what\neach of them is shown, in what format and over what channel.\n\nThe vocabulary is that of ISO/IEC/IEEE 42010, with formats and channels added. The kinds of the\nfull enterprise model collapse into EMF: a kind of semantic element is an EClass, a semantic\nelement is any EObject, and a kind of representation element is the EClass of a representation\nmodel, such as a table in the document model. What is left is small.\n\nA persona is a stakeholder that is described well enough to design for: what it wants to achieve,\nwhat it needs for that, and what is in its way. These are concerns too: goals, needs and pain\npoints, and one influences another. Concerns are where requirements, criteria of decisions and\ncapabilities come from, so an answer to \"who asked for this\" is a path in the model.\n\nTwo uses:\n  - Documenting an enterprise. Concerns are rarely written down and viewpoints rarely explained.\n    A \"monthly statement\" viewpoint can say how to read a statement.\n  - Asking for a view. A request names a viewpoint, a format and a channel, and the polymorphic\n    UI builds the view. A rendered view can then link to its viewpoint as help.\n\nA message is not a view. It has parts, as a MIME message does, and each part is a view in a\nformat, the view contained or referenced. A message is delivered to stakeholders at times: one\nview can go out in many messages, and one message to many stakeholders, at once or at different\ntimes, and to the same stakeholder more than once. The Nasdanika Enterprise model before the SDK\nhad Message extend View, and that is not carried over.\n\nOpen: whether a viewpoint refers to channels, and better names for the representation classes.",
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
		  (stakeholderEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomeone, or something, with an interest: a customer, an auditor, an operator, an AI agent. A\npersona is a stakeholder, and its kind can say so.\nThe one to create is in the core model, with those who speak for it."
		   });
		addAnnotation
		  (getStakeholder_Catalog(),
		   source,
		   new String[] {
			   "documentation", "* The catalog that holds this. A stakeholder in a file of its own names it there."
		   });
		addAnnotation
		  (getStakeholder_Formats(),
		   source,
		   new String[] {
			   "documentation", "* The formats the stakeholder can take, most preferred first."
		   });
		addAnnotation
		  (getStakeholder_Channels(),
		   source,
		   new String[] {
			   "documentation", "* The channels the stakeholder can be reached over, most preferred first."
		   });
		addAnnotation
		  (concernEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a stakeholder wants to know or to be sure of: \"what is the state of my finances\". Goals, needs\nand pain points are concerns that say more about why.\n\nThe ones to create are in the core model, where a concern can be verified. One that was made up in\na meeting and one that ten customers have confirmed look the same otherwise."
		   });
		addAnnotation
		  (getConcern__GetInfluences(),
		   source,
		   new String[] {
			   "documentation", "* The relationships of this concern that are influences: which other concerns it helps, and which it hinders.",
			   "body", "final <%org.eclipse.emf.common.util.BasicEList%><<%org.nasdanika.sdk.runtime.models.core.enterprise.Influence%>> ret = new <%org.eclipse.emf.common.util.BasicEList%><<%org.nasdanika.sdk.runtime.models.core.enterprise.Influence%>>();\n<%org.eclipse.emf.common.util.EList%><<%org.nasdanika.sdk.runtime.models.core.related.Relationship%>> _relationships = this.getRelationships();\nfor (final <%org.nasdanika.sdk.runtime.models.core.related.Relationship%> relationship : _relationships)\n{\n\tif ((relationship instanceof <%org.nasdanika.sdk.runtime.models.core.enterprise.Influence%>))\n\t{\n\t\tret.add(((<%org.nasdanika.sdk.runtime.models.core.enterprise.Influence%>)relationship));\n\t}\n}\nreturn ret;"
		   });
		addAnnotation
		  (getConcern_Stakeholder(),
		   source,
		   new String[] {
			   "documentation", "* Whose concern it is. A concern in a file of its own names the stakeholder there."
		   });
		addAnnotation
		  (goalEClass,
		   source,
		   new String[] {
			   "documentation", "* What a stakeholder wants to achieve: \"close the books on the first day of the month\"."
		   });
		addAnnotation
		  (needEClass,
		   source,
		   new String[] {
			   "documentation", "* What a stakeholder has to have, as a rule for a goal: \"all transactions of the month in one place\"."
		   });
		addAnnotation
		  (painPointEClass,
		   source,
		   new String[] {
			   "documentation", "* What is in the way today: \"statements arrive as paper\"."
		   });
		addAnnotation
		  (influenceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat one concern does to another, of the same stakeholder or of a different one: a need supports a\ngoal, a pain point hinders it, and a goal of the auditor hinders one of the developer."
		   });
		addAnnotation
		  (getInfluence_Hinders(),
		   source,
		   new String[] {
			   "documentation", "* Whether it is in the way of the other one. If not, it helps."
		   });
		addAnnotation
		  (viewpointEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA way of looking that frames concerns: \"monthly statement\". Its documentation says how to read\nthe views made from it."
		   });
		addAnnotation
		  (getViewpoint_ElementKinds(),
		   source,
		   new String[] {
			   "documentation", "* The kinds of representation elements the viewpoint is made of: a table, a Sankey chart."
		   });
		addAnnotation
		  (formatEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA way of writing a representation down: markdown, asciidoc, html, svg, drawio. The id is the\nstring that the format of a text document in the base model uses."
		   });
		addAnnotation
		  (channelEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA way of delivering: e-mail, a web site, a Git repository, MCP, print."
		   });
		addAnnotation
		  (getChannel_Accepts(),
		   source,
		   new String[] {
			   "documentation", "* The formats the channel takes. A view can go over a channel in a format they share."
		   });
		addAnnotation
		  (representationElementEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething shown. A representation is a representation element, so representations nest, as\nsections do in a document."
		   });
		addAnnotation
		  (getRepresentationElement_Represents(),
		   source,
		   new String[] {
			   "documentation", "* The model elements this one shows."
		   });
		addAnnotation
		  (abstractViewEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a part of a message holds: a view, or a reference to a view held elsewhere."
		   });
		addAnnotation
		  (viewEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat was built from a viewpoint for some elements: \"the statement for November 2026\". A view is\na model, so it can be saved, compared, traced and delivered again."
		   });
		addAnnotation
		  (viewReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA view held elsewhere: the same view in several parts and several messages."
		   });
		addAnnotation
		  (messageEClass,
		   source,
		   new String[] {
			   "documentation", "*\nViews sent over a channel: an e-mail, a page on a site, a book on a store, a post. The channel\nshould accept the format of every part."
		   });
		addAnnotation
		  (getMessage_Original(),
		   source,
		   new String[] {
			   "documentation", "* The message this one copies: the page that a copy on another site names as its original."
		   });
		addAnnotation
		  (partEClass,
		   source,
		   new String[] {
			   "documentation", "*\nThis view in this format, as a part of a MIME message: the body of an e-mail in HTML and its\nattachment in PDF, or a book in PDF and in EPUB. A view made only for the part is contained in\nit, and a view that other parts or messages carry too is referenced."
		   });
		addAnnotation
		  (deliveryEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA message delivered to stakeholders at a time. An e-mail sent to three people at once is one\ndelivery; sent again a week later, it is another. A page published on a site is delivered to the\nstakeholders it is for when it is published, and again when it is updated."
		   });
		addAnnotation
		  (enterpriseCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "*\nStakeholders, viewpoints, formats and channels published together."
		   });
	}

} //EnterprisePackageImpl
