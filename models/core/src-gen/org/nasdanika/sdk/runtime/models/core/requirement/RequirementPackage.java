/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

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
 * Requirements: what has to be true of something, what makes it true, and how anybody knows.
 * 
 * A requirement is on something: a system, a step of a process, a class of a vocabulary, a work
 * package. So requirements are contained in what they are on, which is a satisfier, as work is
 * contained in what it is on. Requirements that many elements share, such as those of a regulation,
 * are in catalogs, and an element takes them on with a reference.
 * 
 * Four questions, which a list of requirements in a document cannot answer:
 *   - Where does it come from? A derivation leads to the concern of a stakeholder, a clause, a
 *     decision, or another requirement.
 *   - What makes it true? A satisfaction leads from an element to a requirement. It is a claim.
 *   - Is it true? A verification is a record of somebody having checked, by a method, on a day. It
 *     is a proof, or the opposite of one, and there can be a claim without any.
 *   - What breaks if it changes? The same relationships, read the other way. The class
 *     Traceability of the util package does that.
 * 
 * Claims are made where the element is, and never where the requirement is: a catalog that others
 * publish does not change when somebody satisfies what is in it.
 * 
 * The model is small, because the other nano-models do most of what a requirements tool does:
 *   - Kind: functional, performance, a constraint, a user story. Kinds are data and specialize each
 *     other, so a taxonomy of quality attributes is a catalog of kinds.
 *   - Lifecycle: proposed, agreed, dropped, with signatures of those who agreed.
 *   - Occupancy: where and when it holds, such as in one country and from July.
 *   - Role: who owns it and who has to be asked.
 *   - Related: derivations and satisfactions are relationships.
 * 
 * It is below flow and work, so that activities and work have requirements too. A requirement is
 * abstract here. The one to create is in the core model, and there can be work on it.
 * <!-- end-model-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/GenModel modelDirectory='/org.nasdanika.sdk.runtime.models.core/src-gen' featureDelegation='Dynamic' rootExtendsClass='org.eclipse.emf.internal.cdo.CDOObjectImpl' complianceLevel='25' suppressGenModelAnnotations='false' copyrightFields='false' operationReflection='true' importOrganizing='true' basePackage='org.nasdanika.sdk.runtime.models.core'"
 *        annotation="http://www.eclipse.org/emf/2011/Xcore Ecore='http://www.eclipse.org/emf/2002/Ecore' GenModel='http://www.eclipse.org/emf/2002/GenModel' Nasdanika='urn:org.nasdanika'"
 * @generated
 */
public interface RequirementPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "requirement";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "https://runtime.sdk.nasdanika.org/models/core/requirement";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "org.nasdanika.sdk.runtime.models.core.requirement";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	RequirementPackage eINSTANCE = org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfier <em>Satisfier</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Satisfier
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getSatisfier()
	 * @generated
	 */
	int SATISFIER = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFIER__ID = BasePackage.STRING_IDENTITY__ID;

	/**
	 * The feature id for the '<em><b>Relationships</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFIER__RELATIONSHIPS = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Requirements</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFIER__REQUIREMENTS = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Satisfier</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFIER_FEATURE_COUNT = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFIER___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.STRING_IDENTITY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFIER___GET_REFERRERS__EREFERENCE = BasePackage.STRING_IDENTITY___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Satisfactions</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFIER___GET_SATISFACTIONS = BasePackage.STRING_IDENTITY_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get All Requirements</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFIER___GET_ALL_REQUIREMENTS = BasePackage.STRING_IDENTITY_OPERATION_COUNT + 1;

	/**
	 * The number of operations of the '<em>Satisfier</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFIER_OPERATION_COUNT = BasePackage.STRING_IDENTITY_OPERATION_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractRequirementImpl <em>Abstract Requirement</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractRequirementImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getAbstractRequirement()
	 * @generated
	 */
	int ABSTRACT_REQUIREMENT = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT__ID = BasePackage.NAMED_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT__DOCUMENTATION = BasePackage.NAMED_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT__DOCUMENTS = BasePackage.NAMED_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT__MARKERS = BasePackage.NAMED_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT__ICON = BasePackage.NAMED_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT__URIS = BasePackage.NAMED_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT__NAME = BasePackage.NAMED_ELEMENT__NAME;

	/**
	 * The feature id for the '<em><b>Verifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT__VERIFICATIONS = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Subject</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT__SUBJECT = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT__CATALOG = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Abstract Requirement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT_FEATURE_COUNT = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.NAMED_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT___GET_REFERRERS__EREFERENCE = BasePackage.NAMED_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT___GET_DOCUMENTATION_TEXT = BasePackage.NAMED_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT___SET_DOCUMENTATION__STRING = BasePackage.NAMED_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Verdict</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT___GET_VERDICT = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Abstract Requirement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_REQUIREMENT_OPERATION_COUNT = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl <em>Requirement</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getRequirement()
	 * @generated
	 */
	int REQUIREMENT = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__ID = ABSTRACT_REQUIREMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__DOCUMENTATION = ABSTRACT_REQUIREMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__DOCUMENTS = ABSTRACT_REQUIREMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__MARKERS = ABSTRACT_REQUIREMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__ICON = ABSTRACT_REQUIREMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__URIS = ABSTRACT_REQUIREMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__NAME = ABSTRACT_REQUIREMENT__NAME;

	/**
	 * The feature id for the '<em><b>Verifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__VERIFICATIONS = ABSTRACT_REQUIREMENT__VERIFICATIONS;

	/**
	 * The feature id for the '<em><b>Subject</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__SUBJECT = ABSTRACT_REQUIREMENT__SUBJECT;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__CATALOG = ABSTRACT_REQUIREMENT__CATALOG;

	/**
	 * The feature id for the '<em><b>Relationships</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__RELATIONSHIPS = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Requirements</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__REQUIREMENTS = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Kinds</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__KINDS = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Access Control</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__ACCESS_CONTROL = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Encrypted Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__ENCRYPTED_FEATURES = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Variant Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__VARIANT_FEATURES = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Signatures</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__SIGNATURES = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Lifecycles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__LIFECYCLES = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 7;

	/**
	 * The feature id for the '<em><b>Sojourns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__SOJOURNS = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 8;

	/**
	 * The feature id for the '<em><b>Current</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__CURRENT = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 9;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__OCCUPANCIES = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 10;

	/**
	 * The feature id for the '<em><b>Roles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__ROLES = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 11;

	/**
	 * The feature id for the '<em><b>Statement</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__STATEMENT = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 12;

	/**
	 * The feature id for the '<em><b>Rationale</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__RATIONALE = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 13;

	/**
	 * The feature id for the '<em><b>Priority</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__PRIORITY = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 14;

	/**
	 * The feature id for the '<em><b>Acceptance Criteria</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT__ACCEPTANCE_CRITERIA = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 15;

	/**
	 * The number of structural features of the '<em>Requirement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_FEATURE_COUNT = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 16;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_REQUIREMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT___GET_REFERRERS__EREFERENCE = ABSTRACT_REQUIREMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT___GET_DOCUMENTATION_TEXT = ABSTRACT_REQUIREMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT___SET_DOCUMENTATION__STRING = ABSTRACT_REQUIREMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Verdict</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT___GET_VERDICT = ABSTRACT_REQUIREMENT___GET_VERDICT;

	/**
	 * The operation id for the '<em>Get Satisfactions</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT___GET_SATISFACTIONS = ABSTRACT_REQUIREMENT_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get All Requirements</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT___GET_ALL_REQUIREMENTS = ABSTRACT_REQUIREMENT_OPERATION_COUNT + 1;

	/**
	 * The operation id for the '<em>Get Derivations</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT___GET_DERIVATIONS = ABSTRACT_REQUIREMENT_OPERATION_COUNT + 2;

	/**
	 * The number of operations of the '<em>Requirement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_OPERATION_COUNT = ABSTRACT_REQUIREMENT_OPERATION_COUNT + 3;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementCatalogImpl <em>Catalog</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementCatalogImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getRequirementCatalog()
	 * @generated
	 */
	int REQUIREMENT_CATALOG = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG__ID = ABSTRACT_REQUIREMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG__DOCUMENTATION = ABSTRACT_REQUIREMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG__DOCUMENTS = ABSTRACT_REQUIREMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG__MARKERS = ABSTRACT_REQUIREMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG__ICON = ABSTRACT_REQUIREMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG__URIS = ABSTRACT_REQUIREMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG__NAME = ABSTRACT_REQUIREMENT__NAME;

	/**
	 * The feature id for the '<em><b>Verifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG__VERIFICATIONS = ABSTRACT_REQUIREMENT__VERIFICATIONS;

	/**
	 * The feature id for the '<em><b>Subject</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG__SUBJECT = ABSTRACT_REQUIREMENT__SUBJECT;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG__CATALOG = ABSTRACT_REQUIREMENT__CATALOG;

	/**
	 * The feature id for the '<em><b>Requirements</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG__REQUIREMENTS = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG_FEATURE_COUNT = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_REQUIREMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG___GET_REFERRERS__EREFERENCE = ABSTRACT_REQUIREMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG___GET_DOCUMENTATION_TEXT = ABSTRACT_REQUIREMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG___SET_DOCUMENTATION__STRING = ABSTRACT_REQUIREMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Verdict</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG___GET_VERDICT = ABSTRACT_REQUIREMENT___GET_VERDICT;

	/**
	 * The number of operations of the '<em>Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_CATALOG_OPERATION_COUNT = ABSTRACT_REQUIREMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementReferenceImpl <em>Reference</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementReferenceImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getRequirementReference()
	 * @generated
	 */
	int REQUIREMENT_REFERENCE = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE__ID = ABSTRACT_REQUIREMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE__DOCUMENTATION = ABSTRACT_REQUIREMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE__DOCUMENTS = ABSTRACT_REQUIREMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE__MARKERS = ABSTRACT_REQUIREMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE__ICON = ABSTRACT_REQUIREMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE__URIS = ABSTRACT_REQUIREMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE__NAME = ABSTRACT_REQUIREMENT__NAME;

	/**
	 * The feature id for the '<em><b>Verifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE__VERIFICATIONS = ABSTRACT_REQUIREMENT__VERIFICATIONS;

	/**
	 * The feature id for the '<em><b>Subject</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE__SUBJECT = ABSTRACT_REQUIREMENT__SUBJECT;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE__CATALOG = ABSTRACT_REQUIREMENT__CATALOG;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE__TARGET = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE_FEATURE_COUNT = ABSTRACT_REQUIREMENT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_REQUIREMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE___GET_REFERRERS__EREFERENCE = ABSTRACT_REQUIREMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE___GET_DOCUMENTATION_TEXT = ABSTRACT_REQUIREMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE___SET_DOCUMENTATION__STRING = ABSTRACT_REQUIREMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Verdict</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE___GET_VERDICT = ABSTRACT_REQUIREMENT___GET_VERDICT;

	/**
	 * The number of operations of the '<em>Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUIREMENT_REFERENCE_OPERATION_COUNT = ABSTRACT_REQUIREMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AcceptanceCriterionImpl <em>Acceptance Criterion</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.AcceptanceCriterionImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getAcceptanceCriterion()
	 * @generated
	 */
	int ACCEPTANCE_CRITERION = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION__ID = BasePackage.MODEL_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION__DOCUMENTATION = BasePackage.MODEL_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION__DOCUMENTS = BasePackage.MODEL_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION__MARKERS = BasePackage.MODEL_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION__ICON = BasePackage.MODEL_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION__URIS = BasePackage.MODEL_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Statement</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION__STATEMENT = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Method</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION__METHOD = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Acceptance Criterion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION_FEATURE_COUNT = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.MODEL_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION___GET_REFERRERS__EREFERENCE = BasePackage.MODEL_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION___GET_DOCUMENTATION_TEXT = BasePackage.MODEL_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION___SET_DOCUMENTATION__STRING = BasePackage.MODEL_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Acceptance Criterion</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACCEPTANCE_CRITERION_OPERATION_COUNT = BasePackage.MODEL_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.DerivationImpl <em>Derivation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.DerivationImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getDerivation()
	 * @generated
	 */
	int DERIVATION = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION__ID = RelatedPackage.RELATIONSHIP__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION__DOCUMENTATION = RelatedPackage.RELATIONSHIP__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION__DOCUMENTS = RelatedPackage.RELATIONSHIP__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION__MARKERS = RelatedPackage.RELATIONSHIP__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION__ICON = RelatedPackage.RELATIONSHIP__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION__URIS = RelatedPackage.RELATIONSHIP__URIS;

	/**
	 * The feature id for the '<em><b>Source</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION__SOURCE = RelatedPackage.RELATIONSHIP__SOURCE;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION__TARGET = RelatedPackage.RELATIONSHIP__TARGET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION__NAME = RelatedPackage.RELATIONSHIP__NAME;

	/**
	 * The number of structural features of the '<em>Derivation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION_FEATURE_COUNT = RelatedPackage.RELATIONSHIP_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION___COLLECT__OBJECT_EREFERENCE_ELIST = RelatedPackage.RELATIONSHIP___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION___GET_REFERRERS__EREFERENCE = RelatedPackage.RELATIONSHIP___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION___GET_DOCUMENTATION_TEXT = RelatedPackage.RELATIONSHIP___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION___SET_DOCUMENTATION__STRING = RelatedPackage.RELATIONSHIP___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Derivation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DERIVATION_OPERATION_COUNT = RelatedPackage.RELATIONSHIP_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.SatisfactionImpl <em>Satisfaction</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.SatisfactionImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getSatisfaction()
	 * @generated
	 */
	int SATISFACTION = 7;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION__ID = RelatedPackage.RELATIONSHIP__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION__DOCUMENTATION = RelatedPackage.RELATIONSHIP__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION__DOCUMENTS = RelatedPackage.RELATIONSHIP__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION__MARKERS = RelatedPackage.RELATIONSHIP__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION__ICON = RelatedPackage.RELATIONSHIP__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION__URIS = RelatedPackage.RELATIONSHIP__URIS;

	/**
	 * The feature id for the '<em><b>Source</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION__SOURCE = RelatedPackage.RELATIONSHIP__SOURCE;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION__TARGET = RelatedPackage.RELATIONSHIP__TARGET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION__NAME = RelatedPackage.RELATIONSHIP__NAME;

	/**
	 * The feature id for the '<em><b>Verifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION__VERIFICATIONS = RelatedPackage.RELATIONSHIP_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Partial</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION__PARTIAL = RelatedPackage.RELATIONSHIP_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Satisfaction</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION_FEATURE_COUNT = RelatedPackage.RELATIONSHIP_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION___COLLECT__OBJECT_EREFERENCE_ELIST = RelatedPackage.RELATIONSHIP___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION___GET_REFERRERS__EREFERENCE = RelatedPackage.RELATIONSHIP___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION___GET_DOCUMENTATION_TEXT = RelatedPackage.RELATIONSHIP___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION___SET_DOCUMENTATION__STRING = RelatedPackage.RELATIONSHIP___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Verdict</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION___GET_VERDICT = RelatedPackage.RELATIONSHIP_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Satisfaction</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SATISFACTION_OPERATION_COUNT = RelatedPackage.RELATIONSHIP_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verifiable <em>Verifiable</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verifiable
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getVerifiable()
	 * @generated
	 */
	int VERIFIABLE = 8;

	/**
	 * The feature id for the '<em><b>Verifications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFIABLE__VERIFICATIONS = 0;

	/**
	 * The number of structural features of the '<em>Verifiable</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFIABLE_FEATURE_COUNT = 1;

	/**
	 * The operation id for the '<em>Get Verdict</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFIABLE___GET_VERDICT = 0;

	/**
	 * The number of operations of the '<em>Verifiable</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFIABLE_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl <em>Verification</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getVerification()
	 * @generated
	 */
	int VERIFICATION = 9;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__ID = BasePackage.MODEL_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__DOCUMENTATION = BasePackage.MODEL_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__DOCUMENTS = BasePackage.MODEL_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__MARKERS = BasePackage.MODEL_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__ICON = BasePackage.MODEL_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__URIS = BasePackage.MODEL_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Access Control</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__ACCESS_CONTROL = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Encrypted Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__ENCRYPTED_FEATURES = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Variant Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__VARIANT_FEATURES = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Signatures</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__SIGNATURES = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Method</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__METHOD = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Criteria</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__CRITERIA = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__DATE = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>By</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__BY = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 7;

	/**
	 * The feature id for the '<em><b>Passed</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__PASSED = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 8;

	/**
	 * The feature id for the '<em><b>Evidence</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION__EVIDENCE = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 9;

	/**
	 * The number of structural features of the '<em>Verification</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_FEATURE_COUNT = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 10;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.MODEL_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION___GET_REFERRERS__EREFERENCE = BasePackage.MODEL_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION___GET_DOCUMENTATION_TEXT = BasePackage.MODEL_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION___SET_DOCUMENTATION__STRING = BasePackage.MODEL_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Verification</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_OPERATION_COUNT = BasePackage.MODEL_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractVerificationMethodImpl <em>Abstract Verification Method</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractVerificationMethodImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getAbstractVerificationMethod()
	 * @generated
	 */
	int ABSTRACT_VERIFICATION_METHOD = 10;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD__ID = BasePackage.NAMED_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD__DOCUMENTATION = BasePackage.NAMED_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD__DOCUMENTS = BasePackage.NAMED_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD__MARKERS = BasePackage.NAMED_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD__ICON = BasePackage.NAMED_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD__URIS = BasePackage.NAMED_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD__NAME = BasePackage.NAMED_ELEMENT__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD__CATALOG = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Abstract Verification Method</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD_FEATURE_COUNT = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.NAMED_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD___GET_REFERRERS__EREFERENCE = BasePackage.NAMED_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD___GET_DOCUMENTATION_TEXT = BasePackage.NAMED_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD___SET_DOCUMENTATION__STRING = BasePackage.NAMED_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Abstract Verification Method</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_VERIFICATION_METHOD_OPERATION_COUNT = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodImpl <em>Verification Method</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getVerificationMethod()
	 * @generated
	 */
	int VERIFICATION_METHOD = 11;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD__ID = ABSTRACT_VERIFICATION_METHOD__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD__DOCUMENTATION = ABSTRACT_VERIFICATION_METHOD__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD__DOCUMENTS = ABSTRACT_VERIFICATION_METHOD__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD__MARKERS = ABSTRACT_VERIFICATION_METHOD__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD__ICON = ABSTRACT_VERIFICATION_METHOD__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD__URIS = ABSTRACT_VERIFICATION_METHOD__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD__NAME = ABSTRACT_VERIFICATION_METHOD__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD__CATALOG = ABSTRACT_VERIFICATION_METHOD__CATALOG;

	/**
	 * The feature id for the '<em><b>Kinds</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD__KINDS = ABSTRACT_VERIFICATION_METHOD_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Verification Method</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_FEATURE_COUNT = ABSTRACT_VERIFICATION_METHOD_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_VERIFICATION_METHOD___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD___GET_REFERRERS__EREFERENCE = ABSTRACT_VERIFICATION_METHOD___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD___GET_DOCUMENTATION_TEXT = ABSTRACT_VERIFICATION_METHOD___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD___SET_DOCUMENTATION__STRING = ABSTRACT_VERIFICATION_METHOD___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Verification Method</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_OPERATION_COUNT = ABSTRACT_VERIFICATION_METHOD_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodCatalogImpl <em>Verification Method Catalog</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodCatalogImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getVerificationMethodCatalog()
	 * @generated
	 */
	int VERIFICATION_METHOD_CATALOG = 12;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG__ID = ABSTRACT_VERIFICATION_METHOD__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG__DOCUMENTATION = ABSTRACT_VERIFICATION_METHOD__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG__DOCUMENTS = ABSTRACT_VERIFICATION_METHOD__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG__MARKERS = ABSTRACT_VERIFICATION_METHOD__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG__ICON = ABSTRACT_VERIFICATION_METHOD__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG__URIS = ABSTRACT_VERIFICATION_METHOD__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG__NAME = ABSTRACT_VERIFICATION_METHOD__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG__CATALOG = ABSTRACT_VERIFICATION_METHOD__CATALOG;

	/**
	 * The feature id for the '<em><b>Methods</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG__METHODS = ABSTRACT_VERIFICATION_METHOD_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Verification Method Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG_FEATURE_COUNT = ABSTRACT_VERIFICATION_METHOD_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_VERIFICATION_METHOD___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG___GET_REFERRERS__EREFERENCE = ABSTRACT_VERIFICATION_METHOD___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG___GET_DOCUMENTATION_TEXT = ABSTRACT_VERIFICATION_METHOD___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG___SET_DOCUMENTATION__STRING = ABSTRACT_VERIFICATION_METHOD___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Verification Method Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_CATALOG_OPERATION_COUNT = ABSTRACT_VERIFICATION_METHOD_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodReferenceImpl <em>Verification Method Reference</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodReferenceImpl
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getVerificationMethodReference()
	 * @generated
	 */
	int VERIFICATION_METHOD_REFERENCE = 13;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE__ID = ABSTRACT_VERIFICATION_METHOD__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE__DOCUMENTATION = ABSTRACT_VERIFICATION_METHOD__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE__DOCUMENTS = ABSTRACT_VERIFICATION_METHOD__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE__MARKERS = ABSTRACT_VERIFICATION_METHOD__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE__ICON = ABSTRACT_VERIFICATION_METHOD__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE__URIS = ABSTRACT_VERIFICATION_METHOD__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE__NAME = ABSTRACT_VERIFICATION_METHOD__NAME;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE__CATALOG = ABSTRACT_VERIFICATION_METHOD__CATALOG;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE__TARGET = ABSTRACT_VERIFICATION_METHOD_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Verification Method Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE_FEATURE_COUNT = ABSTRACT_VERIFICATION_METHOD_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_VERIFICATION_METHOD___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE___GET_REFERRERS__EREFERENCE = ABSTRACT_VERIFICATION_METHOD___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE___GET_DOCUMENTATION_TEXT = ABSTRACT_VERIFICATION_METHOD___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE___SET_DOCUMENTATION__STRING = ABSTRACT_VERIFICATION_METHOD___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Verification Method Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VERIFICATION_METHOD_REFERENCE_OPERATION_COUNT = ABSTRACT_VERIFICATION_METHOD_OPERATION_COUNT + 0;


	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfier <em>Satisfier</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Satisfier</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Satisfier
	 * @generated
	 */
	EClass getSatisfier();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfier#getRequirements <em>Requirements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Requirements</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Satisfier#getRequirements()
	 * @see #getSatisfier()
	 * @generated
	 */
	EReference getSatisfier_Requirements();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfier#getSatisfactions() <em>Get Satisfactions</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Satisfactions</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Satisfier#getSatisfactions()
	 * @generated
	 */
	EOperation getSatisfier__GetSatisfactions();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfier#getAllRequirements() <em>Get All Requirements</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get All Requirements</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Satisfier#getAllRequirements()
	 * @generated
	 */
	EOperation getSatisfier__GetAllRequirements();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement <em>Abstract Requirement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Abstract Requirement</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement
	 * @generated
	 */
	EClass getAbstractRequirement();

	/**
	 * Returns the meta object for the container reference '{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getSubject <em>Subject</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Subject</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getSubject()
	 * @see #getAbstractRequirement()
	 * @generated
	 */
	EReference getAbstractRequirement_Subject();

	/**
	 * Returns the meta object for the container reference '{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement#getCatalog()
	 * @see #getAbstractRequirement()
	 * @generated
	 */
	EReference getAbstractRequirement_Catalog();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement <em>Requirement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Requirement</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Requirement
	 * @generated
	 */
	EClass getRequirement();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getStatement <em>Statement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Statement</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getStatement()
	 * @see #getRequirement()
	 * @generated
	 */
	EAttribute getRequirement_Statement();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getRationale <em>Rationale</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Rationale</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getRationale()
	 * @see #getRequirement()
	 * @generated
	 */
	EAttribute getRequirement_Rationale();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getPriority <em>Priority</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Priority</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getPriority()
	 * @see #getRequirement()
	 * @generated
	 */
	EAttribute getRequirement_Priority();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getAcceptanceCriteria <em>Acceptance Criteria</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Acceptance Criteria</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getAcceptanceCriteria()
	 * @see #getRequirement()
	 * @generated
	 */
	EReference getRequirement_AcceptanceCriteria();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getDerivations() <em>Get Derivations</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Derivations</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Requirement#getDerivations()
	 * @generated
	 */
	EOperation getRequirement__GetDerivations();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog
	 * @generated
	 */
	EClass getRequirementCatalog();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog#getRequirements <em>Requirements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Requirements</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog#getRequirements()
	 * @see #getRequirementCatalog()
	 * @generated
	 */
	EReference getRequirementCatalog_Requirements();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.RequirementReference <em>Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Reference</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementReference
	 * @generated
	 */
	EClass getRequirementReference();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.requirement.RequirementReference#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementReference#getTarget()
	 * @see #getRequirementReference()
	 * @generated
	 */
	EReference getRequirementReference_Target();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion <em>Acceptance Criterion</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Acceptance Criterion</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion
	 * @generated
	 */
	EClass getAcceptanceCriterion();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion#getStatement <em>Statement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Statement</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion#getStatement()
	 * @see #getAcceptanceCriterion()
	 * @generated
	 */
	EAttribute getAcceptanceCriterion_Statement();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion#getMethod <em>Method</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Method</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion#getMethod()
	 * @see #getAcceptanceCriterion()
	 * @generated
	 */
	EReference getAcceptanceCriterion_Method();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.Derivation <em>Derivation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Derivation</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Derivation
	 * @generated
	 */
	EClass getDerivation();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction <em>Satisfaction</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Satisfaction</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction
	 * @generated
	 */
	EClass getSatisfaction();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction#isPartial <em>Partial</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Partial</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction#isPartial()
	 * @see #getSatisfaction()
	 * @generated
	 */
	EAttribute getSatisfaction_Partial();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verifiable <em>Verifiable</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Verifiable</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verifiable
	 * @generated
	 */
	EClass getVerifiable();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verifiable#getVerifications <em>Verifications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Verifications</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verifiable#getVerifications()
	 * @see #getVerifiable()
	 * @generated
	 */
	EReference getVerifiable_Verifications();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verifiable#getVerdict() <em>Get Verdict</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Verdict</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verifiable#getVerdict()
	 * @generated
	 */
	EOperation getVerifiable__GetVerdict();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification <em>Verification</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Verification</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verification
	 * @generated
	 */
	EClass getVerification();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getMethod <em>Method</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Method</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verification#getMethod()
	 * @see #getVerification()
	 * @generated
	 */
	EReference getVerification_Method();

	/**
	 * Returns the meta object for the reference list '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getCriteria <em>Criteria</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Criteria</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verification#getCriteria()
	 * @see #getVerification()
	 * @generated
	 */
	EReference getVerification_Criteria();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getDate <em>Date</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Date</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verification#getDate()
	 * @see #getVerification()
	 * @generated
	 */
	EAttribute getVerification_Date();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getBy <em>By</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>By</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verification#getBy()
	 * @see #getVerification()
	 * @generated
	 */
	EReference getVerification_By();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getPassed <em>Passed</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Passed</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verification#getPassed()
	 * @see #getVerification()
	 * @generated
	 */
	EAttribute getVerification_Passed();

	/**
	 * Returns the meta object for the reference list '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verification#getEvidence <em>Evidence</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Evidence</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verification#getEvidence()
	 * @see #getVerification()
	 * @generated
	 */
	EReference getVerification_Evidence();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod <em>Abstract Verification Method</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Abstract Verification Method</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod
	 * @generated
	 */
	EClass getAbstractVerificationMethod();

	/**
	 * Returns the meta object for the container reference '{@link org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.AbstractVerificationMethod#getCatalog()
	 * @see #getAbstractVerificationMethod()
	 * @generated
	 */
	EReference getAbstractVerificationMethod_Catalog();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethod <em>Verification Method</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Verification Method</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethod
	 * @generated
	 */
	EClass getVerificationMethod();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog <em>Verification Method Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Verification Method Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog
	 * @generated
	 */
	EClass getVerificationMethodCatalog();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog#getMethods <em>Methods</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Methods</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog#getMethods()
	 * @see #getVerificationMethodCatalog()
	 * @generated
	 */
	EReference getVerificationMethodCatalog_Methods();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodReference <em>Verification Method Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Verification Method Reference</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodReference
	 * @generated
	 */
	EClass getVerificationMethodReference();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodReference#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodReference#getTarget()
	 * @see #getVerificationMethodReference()
	 * @generated
	 */
	EReference getVerificationMethodReference_Target();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	RequirementFactory getRequirementFactory();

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
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Satisfier <em>Satisfier</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.Satisfier
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getSatisfier()
		 * @generated
		 */
		EClass SATISFIER = eINSTANCE.getSatisfier();

		/**
		 * The meta object literal for the '<em><b>Requirements</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SATISFIER__REQUIREMENTS = eINSTANCE.getSatisfier_Requirements();

		/**
		 * The meta object literal for the '<em><b>Get Satisfactions</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SATISFIER___GET_SATISFACTIONS = eINSTANCE.getSatisfier__GetSatisfactions();

		/**
		 * The meta object literal for the '<em><b>Get All Requirements</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SATISFIER___GET_ALL_REQUIREMENTS = eINSTANCE.getSatisfier__GetAllRequirements();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractRequirementImpl <em>Abstract Requirement</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractRequirementImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getAbstractRequirement()
		 * @generated
		 */
		EClass ABSTRACT_REQUIREMENT = eINSTANCE.getAbstractRequirement();

		/**
		 * The meta object literal for the '<em><b>Subject</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ABSTRACT_REQUIREMENT__SUBJECT = eINSTANCE.getAbstractRequirement_Subject();

		/**
		 * The meta object literal for the '<em><b>Catalog</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ABSTRACT_REQUIREMENT__CATALOG = eINSTANCE.getAbstractRequirement_Catalog();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl <em>Requirement</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getRequirement()
		 * @generated
		 */
		EClass REQUIREMENT = eINSTANCE.getRequirement();

		/**
		 * The meta object literal for the '<em><b>Statement</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REQUIREMENT__STATEMENT = eINSTANCE.getRequirement_Statement();

		/**
		 * The meta object literal for the '<em><b>Rationale</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REQUIREMENT__RATIONALE = eINSTANCE.getRequirement_Rationale();

		/**
		 * The meta object literal for the '<em><b>Priority</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REQUIREMENT__PRIORITY = eINSTANCE.getRequirement_Priority();

		/**
		 * The meta object literal for the '<em><b>Acceptance Criteria</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference REQUIREMENT__ACCEPTANCE_CRITERIA = eINSTANCE.getRequirement_AcceptanceCriteria();

		/**
		 * The meta object literal for the '<em><b>Get Derivations</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation REQUIREMENT___GET_DERIVATIONS = eINSTANCE.getRequirement__GetDerivations();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementCatalogImpl <em>Catalog</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementCatalogImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getRequirementCatalog()
		 * @generated
		 */
		EClass REQUIREMENT_CATALOG = eINSTANCE.getRequirementCatalog();

		/**
		 * The meta object literal for the '<em><b>Requirements</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference REQUIREMENT_CATALOG__REQUIREMENTS = eINSTANCE.getRequirementCatalog_Requirements();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementReferenceImpl <em>Reference</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementReferenceImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getRequirementReference()
		 * @generated
		 */
		EClass REQUIREMENT_REFERENCE = eINSTANCE.getRequirementReference();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference REQUIREMENT_REFERENCE__TARGET = eINSTANCE.getRequirementReference_Target();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AcceptanceCriterionImpl <em>Acceptance Criterion</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.AcceptanceCriterionImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getAcceptanceCriterion()
		 * @generated
		 */
		EClass ACCEPTANCE_CRITERION = eINSTANCE.getAcceptanceCriterion();

		/**
		 * The meta object literal for the '<em><b>Statement</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ACCEPTANCE_CRITERION__STATEMENT = eINSTANCE.getAcceptanceCriterion_Statement();

		/**
		 * The meta object literal for the '<em><b>Method</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ACCEPTANCE_CRITERION__METHOD = eINSTANCE.getAcceptanceCriterion_Method();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.DerivationImpl <em>Derivation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.DerivationImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getDerivation()
		 * @generated
		 */
		EClass DERIVATION = eINSTANCE.getDerivation();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.SatisfactionImpl <em>Satisfaction</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.SatisfactionImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getSatisfaction()
		 * @generated
		 */
		EClass SATISFACTION = eINSTANCE.getSatisfaction();

		/**
		 * The meta object literal for the '<em><b>Partial</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SATISFACTION__PARTIAL = eINSTANCE.getSatisfaction_Partial();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.Verifiable <em>Verifiable</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.Verifiable
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getVerifiable()
		 * @generated
		 */
		EClass VERIFIABLE = eINSTANCE.getVerifiable();

		/**
		 * The meta object literal for the '<em><b>Verifications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VERIFIABLE__VERIFICATIONS = eINSTANCE.getVerifiable_Verifications();

		/**
		 * The meta object literal for the '<em><b>Get Verdict</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation VERIFIABLE___GET_VERDICT = eINSTANCE.getVerifiable__GetVerdict();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl <em>Verification</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getVerification()
		 * @generated
		 */
		EClass VERIFICATION = eINSTANCE.getVerification();

		/**
		 * The meta object literal for the '<em><b>Method</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VERIFICATION__METHOD = eINSTANCE.getVerification_Method();

		/**
		 * The meta object literal for the '<em><b>Criteria</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VERIFICATION__CRITERIA = eINSTANCE.getVerification_Criteria();

		/**
		 * The meta object literal for the '<em><b>Date</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute VERIFICATION__DATE = eINSTANCE.getVerification_Date();

		/**
		 * The meta object literal for the '<em><b>By</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VERIFICATION__BY = eINSTANCE.getVerification_By();

		/**
		 * The meta object literal for the '<em><b>Passed</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute VERIFICATION__PASSED = eINSTANCE.getVerification_Passed();

		/**
		 * The meta object literal for the '<em><b>Evidence</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VERIFICATION__EVIDENCE = eINSTANCE.getVerification_Evidence();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractVerificationMethodImpl <em>Abstract Verification Method</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.AbstractVerificationMethodImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getAbstractVerificationMethod()
		 * @generated
		 */
		EClass ABSTRACT_VERIFICATION_METHOD = eINSTANCE.getAbstractVerificationMethod();

		/**
		 * The meta object literal for the '<em><b>Catalog</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ABSTRACT_VERIFICATION_METHOD__CATALOG = eINSTANCE.getAbstractVerificationMethod_Catalog();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodImpl <em>Verification Method</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getVerificationMethod()
		 * @generated
		 */
		EClass VERIFICATION_METHOD = eINSTANCE.getVerificationMethod();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodCatalogImpl <em>Verification Method Catalog</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodCatalogImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getVerificationMethodCatalog()
		 * @generated
		 */
		EClass VERIFICATION_METHOD_CATALOG = eINSTANCE.getVerificationMethodCatalog();

		/**
		 * The meta object literal for the '<em><b>Methods</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VERIFICATION_METHOD_CATALOG__METHODS = eINSTANCE.getVerificationMethodCatalog_Methods();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodReferenceImpl <em>Verification Method Reference</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.VerificationMethodReferenceImpl
		 * @see org.nasdanika.sdk.runtime.models.core.requirement.impl.RequirementPackageImpl#getVerificationMethodReference()
		 * @generated
		 */
		EClass VERIFICATION_METHOD_REFERENCE = eINSTANCE.getVerificationMethodReference();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VERIFICATION_METHOD_REFERENCE__TARGET = eINSTANCE.getVerificationMethodReference_Target();

	}

} //RequirementPackage
