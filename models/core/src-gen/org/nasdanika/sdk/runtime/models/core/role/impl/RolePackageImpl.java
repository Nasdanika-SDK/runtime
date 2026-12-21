/**
 */
package org.nasdanika.sdk.runtime.models.core.role.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.CorePackage;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.ActorDomain;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.DocumentCatalog;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;
import org.nasdanika.sdk.runtime.models.core.role.TextDocument;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class RolePackageImpl extends EPackageImpl implements RolePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass undergoerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass roleEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass roleAssignmentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractActorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass actorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass actorDomainEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass actorReferenceEClass = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.role.RolePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private RolePackageImpl() {
		super(eNS_URI, RoleFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link RolePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static RolePackage init() {
		if (isInited) return (RolePackage)EPackage.Registry.INSTANCE.getEPackage(RolePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredRolePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		RolePackageImpl theRolePackage = registeredRolePackage instanceof RolePackageImpl ? (RolePackageImpl)registeredRolePackage : new RolePackageImpl();

		isInited = true;

		// Initialize simple dependencies
		CorePackage.eINSTANCE.eClass();
		OccupancyPackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();
		ChangePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theRolePackage.createPackageContents();

		// Initialize created meta-data
		theRolePackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theRolePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(RolePackage.eNS_URI, theRolePackage);
		return theRolePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getUndergoer() {
		return undergoerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getUndergoer_Roles() {
		return (EReference)undergoerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getRole() {
		return roleEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getRole_Assignments() {
		return (EReference)roleEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getRoleAssignment() {
		return roleAssignmentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getRoleAssignment_Comment() {
		return (EAttribute)roleAssignmentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getRoleAssignment_Actors() {
		return (EReference)roleAssignmentEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractActor() {
		return abstractActorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getActor() {
		return actorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getActorDomain() {
		return actorDomainEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getActorDomain_Actors() {
		return (EReference)actorDomainEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getActorReference() {
		return actorReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getActorReference_Target() {
		return (EReference)actorReferenceEClass.getEStructuralFeatures().get(0);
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
	public RoleFactory getRoleFactory() {
		return (RoleFactory)getEFactoryInstance();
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
		undergoerEClass = createEClass(UNDERGOER);
		createEReference(undergoerEClass, UNDERGOER__ROLES);

		roleEClass = createEClass(ROLE);
		createEReference(roleEClass, ROLE__ASSIGNMENTS);

		roleAssignmentEClass = createEClass(ROLE_ASSIGNMENT);
		createEAttribute(roleAssignmentEClass, ROLE_ASSIGNMENT__COMMENT);
		createEReference(roleAssignmentEClass, ROLE_ASSIGNMENT__ACTORS);

		abstractActorEClass = createEClass(ABSTRACT_ACTOR);

		actorEClass = createEClass(ACTOR);

		actorDomainEClass = createEClass(ACTOR_DOMAIN);
		createEReference(actorDomainEClass, ACTOR_DOMAIN__ACTORS);

		actorReferenceEClass = createEClass(ACTOR_REFERENCE);
		createEReference(actorReferenceEClass, ACTOR_REFERENCE__TARGET);

		textDocumentEClass = createEClass(TEXT_DOCUMENT);

		documentCatalogEClass = createEClass(DOCUMENT_CATALOG);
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
		CorePackage theCorePackage = (CorePackage)EPackage.Registry.INSTANCE.getEPackage(CorePackage.eNS_URI);
		OccupancyPackage theOccupancyPackage = (OccupancyPackage)EPackage.Registry.INSTANCE.getEPackage(OccupancyPackage.eNS_URI);
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		roleEClass.getESuperTypes().add(theCorePackage.getNamedElement());
		roleEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		roleAssignmentEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		abstractActorEClass.getESuperTypes().add(theCorePackage.getStringIdentity());
		actorEClass.getESuperTypes().add(theCorePackage.getNamedElement());
		actorEClass.getESuperTypes().add(theOccupancyPackage.getSituated());
		actorEClass.getESuperTypes().add(this.getAbstractActor());
		actorDomainEClass.getESuperTypes().add(theCorePackage.getNamedElement());
		actorDomainEClass.getESuperTypes().add(this.getAbstractActor());
		actorReferenceEClass.getESuperTypes().add(theCorePackage.getModelElement());
		actorReferenceEClass.getESuperTypes().add(this.getAbstractActor());
		textDocumentEClass.getESuperTypes().add(theCorePackage.getTextDocument());
		textDocumentEClass.getESuperTypes().add(this.getUndergoer());
		documentCatalogEClass.getESuperTypes().add(theCorePackage.getDocumentCatalog());
		documentCatalogEClass.getESuperTypes().add(this.getUndergoer());

		// Initialize classes, features, and operations; add parameters
		initEClass(undergoerEClass, Undergoer.class, "Undergoer", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getUndergoer_Roles(), this.getRole(), null, "roles", null, 0, -1, Undergoer.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(roleEClass, Role.class, "Role", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRole_Assignments(), this.getRoleAssignment(), null, "assignments", null, 0, -1, Role.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(roleAssignmentEClass, RoleAssignment.class, "RoleAssignment", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRoleAssignment_Comment(), theEcorePackage.getEString(), "comment", null, 0, 1, RoleAssignment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getRoleAssignment_Actors(), this.getAbstractActor(), null, "actors", null, 0, -1, RoleAssignment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractActorEClass, AbstractActor.class, "AbstractActor", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(actorEClass, Actor.class, "Actor", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(actorDomainEClass, ActorDomain.class, "ActorDomain", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getActorDomain_Actors(), this.getAbstractActor(), null, "actors", null, 0, -1, ActorDomain.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(actorReferenceEClass, ActorReference.class, "ActorReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getActorReference_Target(), this.getAbstractActor(), null, "target", null, 0, 1, ActorReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(textDocumentEClass, TextDocument.class, "TextDocument", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(documentCatalogEClass, DocumentCatalog.class, "DocumentCatalog", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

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
			   "documentation", "Who is responsible for what, in what capacity, and since when.\n\nAn undergoer is what somebody is responsible for: a policy, a system, a section of a document.\nA role is the capacity: owner, reviewer, author. An actor is who is in it. An assignment puts\nactors in a role, and since it is situated, for a time: a change of owner is an assignment that\nends and another one that starts, and who was responsible last year remains known.\n\nResponsibility is not access. The roles of this model say who answers for an element, and those\nof the iam model are permissions under a name. An entry of iam can refer to a role of this model,\nso that an owner may edit.\n\nAbstractActor is what a list of actors holds: an actor defined in place, a domain of actors, or a\nreference to one that is defined somewhere else. An actor is contained in one place, usually a\ndomain, and is referred to from all the others.",
			   "modelDirectory", "/org.nasdanika.sdk.runtime.models.core/src-gen",
			   "featureDelegation", "Dynamic",
			   "complianceLevel", "25",
			   "suppressGenModelAnnotations", "false",
			   "copyrightFields", "false",
			   "operationReflection", "true",
			   "importOrganizing", "true",
			   "basePackage", "org.nasdanika.sdk.runtime.models.core"
		   });
		addAnnotation
		  (undergoerEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSomething that somebody is responsible for: a policy, a system, a section of a document. An\nelement without roles has nobody, which is worth asking about."
		   });
		addAnnotation
		  (getUndergoer_Roles(),
		   source,
		   new String[] {
			   "documentation", "* The capacities in which somebody is responsible for this element."
		   });
		addAnnotation
		  (roleEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA capacity in which somebody is responsible for an element: its name is \"Owner\", \"Reviewer\" or\n\"Author\". A role is a part of its element, so two policies have two roles named \"Owner\". A role\nwith no assignments, or with none that holds now, is vacant.\n\nThe occupancies of a role are when and where the element has it, whoever is in it: a reviewer\nfor a pilot only."
		   });
		addAnnotation
		  (getRole_Assignments(),
		   source,
		   new String[] {
			   "documentation", "* Who is in the role, and who was. An assignment that is over stays, as the history of the role."
		   });
		addAnnotation
		  (roleAssignmentEClass,
		   source,
		   new String[] {
			   "documentation", "*\nActors in a role, for a time. The occupancies of an assignment are when and where it holds.\nWithout any, it holds always and everywhere.\n\nActors who are in the role together, from the same date, are in one assignment. Actors who come\nand go separately are in assignments of their own."
		   });
		addAnnotation
		  (getRoleAssignment_Comment(),
		   source,
		   new String[] {
			   "documentation", "* Why these actors, and why now. Markdown."
		   });
		addAnnotation
		  (getRoleAssignment_Actors(),
		   source,
		   new String[] {
			   "documentation", "*\nWho is in the role. As a rule these are references, since an actor is defined once and has\nroles with many elements."
		   });
		addAnnotation
		  (abstractActorEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWho can be in a role: an actor, a domain of actors, or a reference to either. A class of another\nmodel, such as an employee or a unit of an organization, can implement it, and is then assigned\nto roles through a reference."
		   });
		addAnnotation
		  (actorEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA person, a team, a service or an agent. The occupancies of an actor are when and where there is\none: an employee since a date, in one country.\n\nHow an actor proves who they are is not said here. The iam model has principals for that."
		   });
		addAnnotation
		  (actorDomainEClass,
		   source,
		   new String[] {
			   "documentation", "*\nActors that belong together: a team, a unit, the people of a customer. A domain is an actor too,\nso a team can be in a role as one person can. Domains nest."
		   });
		addAnnotation
		  (getActorDomain_Actors(),
		   source,
		   new String[] {
			   "documentation", "*\nThe actors of the domain, defined here, or referred to if they are defined somewhere else: a\nperson in two teams is defined in one of them."
		   });
		addAnnotation
		  (actorReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA use of an actor or a domain that is defined somewhere else, in the same file or in another. The\nreference can have documentation of its own, about this use.\n\nThe referrers of an actor answer what they are responsible for: from the reference to its\nassignment, its role and the element."
		   });
		addAnnotation
		  (textDocumentEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA text with roles of its own, such as an author or an editor. It goes wherever a text document of\nthe core model goes."
		   });
		addAnnotation
		  (documentCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA catalog of documents with roles of its own, such as an owner. It goes wherever a catalog of the\ncore model goes."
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

} //RolePackageImpl
