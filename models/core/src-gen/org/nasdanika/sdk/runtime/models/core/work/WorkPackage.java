/**
 */
package org.nasdanika.sdk.runtime.models.core.work;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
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
 * Work: what there is to do, on what, in what order, and who does it.
 * 
 * Work is on something. Reconciling is work on a transaction, closing is work on a period, and
 * writing a decision down is work on a system. So work is contained in what it is on, which is
 * workable, and "what is there to do on this element" and "what is this work about" are questions
 * to the model, and not a link in a tracker.
 * 
 * Work is workable too, so work is made of work, to any depth: a work breakdown structure, with
 * phases, deliverables and work packages, or epics, stories and tasks.
 * 
 * The model is small, because the other nano-models do most of what a tracker does:
 *   - Kind: what sort of work it is, such as an epic, a story or a work package. Kinds are data, so
 *     every organization has its own.
 *   - Lifecycle: where the work is - planned, in progress, done - and how it got there. The history
 *     is what happened, and its dates are the actual ones.
 *   - Occupancy: when the work is planned to start and to end, and where it holds. A plan that
 *     changes is a new occupancy, and the old one stays as the baseline.
 *   - Role: who is responsible, accountable, consulted and informed, and since when. A RACI matrix
 *     is the work down, the actors across, and the names of the roles in the cells.
 *   - Related: what the work depends on, and what it affects without being on it.
 *   - Requirement: what the result has to be, and which requirements of others the work satisfies.
 *   - Flow, which this model is built on: how such work is done every time. Work that is not a one-off
 *     refers to the step it is an instance of.
 *   - Accounting, which is built on this model: what the work takes. The work of the core model is
 *     a ledger, so estimates and time spent are entries in accounts, and not two numbers.
 * 
 * What is left for this model is the containment, the priority, the deadline, the constraint that a
 * dependency puts on a plan, and what the work was given and what it made.
 * 
 * Work is abstract here, and the one to create is in the core model.
 * <!-- end-model-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.work.WorkFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/GenModel modelDirectory='/org.nasdanika.sdk.runtime.models.core/src-gen' featureDelegation='Dynamic' rootExtendsClass='org.eclipse.emf.internal.cdo.CDOObjectImpl' complianceLevel='25' suppressGenModelAnnotations='false' copyrightFields='false' operationReflection='true' importOrganizing='true' basePackage='org.nasdanika.sdk.runtime.models.core'"
 *        annotation="http://www.eclipse.org/emf/2011/Xcore Ecore='http://www.eclipse.org/emf/2002/Ecore' GenModel='http://www.eclipse.org/emf/2002/GenModel' Nasdanika='urn:org.nasdanika'"
 * @generated
 */
public interface WorkPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "work";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "https://runtime.sdk.nasdanika.org/models/core/work";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "org.nasdanika.sdk.runtime.models.core.work";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	WorkPackage eINSTANCE = org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.work.Workable <em>Workable</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.work.Workable
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getWorkable()
	 * @generated
	 */
	int WORKABLE = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORKABLE__ID = BasePackage.STRING_IDENTITY__ID;

	/**
	 * The feature id for the '<em><b>Work</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORKABLE__WORK = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Workable</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORKABLE_FEATURE_COUNT = BasePackage.STRING_IDENTITY_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORKABLE___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.STRING_IDENTITY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORKABLE___GET_REFERRERS__EREFERENCE = BasePackage.STRING_IDENTITY___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get All Work</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORKABLE___GET_ALL_WORK = BasePackage.STRING_IDENTITY_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Workable</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORKABLE_OPERATION_COUNT = BasePackage.STRING_IDENTITY_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.work.impl.AbstractWorkImpl <em>Abstract Work</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.AbstractWorkImpl
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getAbstractWork()
	 * @generated
	 */
	int ABSTRACT_WORK = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK__ID = BasePackage.NAMED_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK__DOCUMENTATION = BasePackage.NAMED_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK__DOCUMENTS = BasePackage.NAMED_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK__MARKERS = BasePackage.NAMED_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK__ICON = BasePackage.NAMED_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK__URIS = BasePackage.NAMED_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK__NAME = BasePackage.NAMED_ELEMENT__NAME;

	/**
	 * The feature id for the '<em><b>Subject</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK__SUBJECT = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Abstract Work</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK_FEATURE_COUNT = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.NAMED_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK___GET_REFERRERS__EREFERENCE = BasePackage.NAMED_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK___GET_DOCUMENTATION_TEXT = BasePackage.NAMED_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK___SET_DOCUMENTATION__STRING = BasePackage.NAMED_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Abstract Work</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_WORK_OPERATION_COUNT = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl <em>Work</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getWork()
	 * @generated
	 */
	int WORK = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__ID = ABSTRACT_WORK__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__DOCUMENTATION = ABSTRACT_WORK__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__DOCUMENTS = ABSTRACT_WORK__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__MARKERS = ABSTRACT_WORK__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__ICON = ABSTRACT_WORK__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__URIS = ABSTRACT_WORK__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__NAME = ABSTRACT_WORK__NAME;

	/**
	 * The feature id for the '<em><b>Subject</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__SUBJECT = ABSTRACT_WORK__SUBJECT;

	/**
	 * The feature id for the '<em><b>Work</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__WORK = ABSTRACT_WORK_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Kinds</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__KINDS = ABSTRACT_WORK_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Access Control</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__ACCESS_CONTROL = ABSTRACT_WORK_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Encrypted Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__ENCRYPTED_FEATURES = ABSTRACT_WORK_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Variant Features</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__VARIANT_FEATURES = ABSTRACT_WORK_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Signatures</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__SIGNATURES = ABSTRACT_WORK_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Lifecycles</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__LIFECYCLES = ABSTRACT_WORK_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Sojourns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__SOJOURNS = ABSTRACT_WORK_FEATURE_COUNT + 7;

	/**
	 * The feature id for the '<em><b>Current</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__CURRENT = ABSTRACT_WORK_FEATURE_COUNT + 8;

	/**
	 * The feature id for the '<em><b>Occupancies</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__OCCUPANCIES = ABSTRACT_WORK_FEATURE_COUNT + 9;

	/**
	 * The feature id for the '<em><b>Roles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__ROLES = ABSTRACT_WORK_FEATURE_COUNT + 10;

	/**
	 * The feature id for the '<em><b>Relationships</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__RELATIONSHIPS = ABSTRACT_WORK_FEATURE_COUNT + 11;

	/**
	 * The feature id for the '<em><b>Requirements</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__REQUIREMENTS = ABSTRACT_WORK_FEATURE_COUNT + 12;

	/**
	 * The feature id for the '<em><b>Definition</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__DEFINITION = ABSTRACT_WORK_FEATURE_COUNT + 13;

	/**
	 * The feature id for the '<em><b>Priority</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__PRIORITY = ABSTRACT_WORK_FEATURE_COUNT + 14;

	/**
	 * The feature id for the '<em><b>Deadline</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK__DEADLINE = ABSTRACT_WORK_FEATURE_COUNT + 15;

	/**
	 * The number of structural features of the '<em>Work</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_FEATURE_COUNT = ABSTRACT_WORK_FEATURE_COUNT + 16;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_WORK___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___GET_REFERRERS__EREFERENCE = ABSTRACT_WORK___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___GET_DOCUMENTATION_TEXT = ABSTRACT_WORK___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___SET_DOCUMENTATION__STRING = ABSTRACT_WORK___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get All Work</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___GET_ALL_WORK = ABSTRACT_WORK_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Satisfactions</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___GET_SATISFACTIONS = ABSTRACT_WORK_OPERATION_COUNT + 1;

	/**
	 * The operation id for the '<em>Get All Requirements</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___GET_ALL_REQUIREMENTS = ABSTRACT_WORK_OPERATION_COUNT + 2;

	/**
	 * The operation id for the '<em>Is Within Deadline</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___IS_WITHIN_DEADLINE = ABSTRACT_WORK_OPERATION_COUNT + 3;

	/**
	 * The operation id for the '<em>Get Stage</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___GET_STAGE = ABSTRACT_WORK_OPERATION_COUNT + 4;

	/**
	 * The operation id for the '<em>Get Start</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___GET_START = ABSTRACT_WORK_OPERATION_COUNT + 5;

	/**
	 * The operation id for the '<em>Get End</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___GET_END = ABSTRACT_WORK_OPERATION_COUNT + 6;

	/**
	 * The operation id for the '<em>Get Dependencies</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___GET_DEPENDENCIES = ABSTRACT_WORK_OPERATION_COUNT + 7;

	/**
	 * The operation id for the '<em>Get Inputs</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___GET_INPUTS = ABSTRACT_WORK_OPERATION_COUNT + 8;

	/**
	 * The operation id for the '<em>Get Outputs</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK___GET_OUTPUTS = ABSTRACT_WORK_OPERATION_COUNT + 9;

	/**
	 * The number of operations of the '<em>Work</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_OPERATION_COUNT = ABSTRACT_WORK_OPERATION_COUNT + 10;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkReferenceImpl <em>Reference</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkReferenceImpl
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getWorkReference()
	 * @generated
	 */
	int WORK_REFERENCE = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE__ID = ABSTRACT_WORK__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE__DOCUMENTATION = ABSTRACT_WORK__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE__DOCUMENTS = ABSTRACT_WORK__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE__MARKERS = ABSTRACT_WORK__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE__ICON = ABSTRACT_WORK__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE__URIS = ABSTRACT_WORK__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE__NAME = ABSTRACT_WORK__NAME;

	/**
	 * The feature id for the '<em><b>Subject</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE__SUBJECT = ABSTRACT_WORK__SUBJECT;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE__TARGET = ABSTRACT_WORK_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE_FEATURE_COUNT = ABSTRACT_WORK_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_WORK___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE___GET_REFERRERS__EREFERENCE = ABSTRACT_WORK___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE___GET_DOCUMENTATION_TEXT = ABSTRACT_WORK___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE___SET_DOCUMENTATION__STRING = ABSTRACT_WORK___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WORK_REFERENCE_OPERATION_COUNT = ABSTRACT_WORK_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.work.impl.DependencyImpl <em>Dependency</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.DependencyImpl
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getDependency()
	 * @generated
	 */
	int DEPENDENCY = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY__ID = RelatedPackage.RELATIONSHIP__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY__DOCUMENTATION = RelatedPackage.RELATIONSHIP__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY__DOCUMENTS = RelatedPackage.RELATIONSHIP__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY__MARKERS = RelatedPackage.RELATIONSHIP__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY__ICON = RelatedPackage.RELATIONSHIP__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY__URIS = RelatedPackage.RELATIONSHIP__URIS;

	/**
	 * The feature id for the '<em><b>Source</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY__SOURCE = RelatedPackage.RELATIONSHIP__SOURCE;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY__TARGET = RelatedPackage.RELATIONSHIP__TARGET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY__NAME = RelatedPackage.RELATIONSHIP__NAME;

	/**
	 * The feature id for the '<em><b>Constraint</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY__CONSTRAINT = RelatedPackage.RELATIONSHIP_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Lag</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY__LAG = RelatedPackage.RELATIONSHIP_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Dependency</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY_FEATURE_COUNT = RelatedPackage.RELATIONSHIP_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY___COLLECT__OBJECT_EREFERENCE_ELIST = RelatedPackage.RELATIONSHIP___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY___GET_REFERRERS__EREFERENCE = RelatedPackage.RELATIONSHIP___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY___GET_DOCUMENTATION_TEXT = RelatedPackage.RELATIONSHIP___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY___SET_DOCUMENTATION__STRING = RelatedPackage.RELATIONSHIP___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Get Predecessor</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY___GET_PREDECESSOR = RelatedPackage.RELATIONSHIP_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Is Satisfied</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY___IS_SATISFIED = RelatedPackage.RELATIONSHIP_OPERATION_COUNT + 1;

	/**
	 * The number of operations of the '<em>Dependency</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPENDENCY_OPERATION_COUNT = RelatedPackage.RELATIONSHIP_OPERATION_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.work.impl.PayloadImpl <em>Payload</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.PayloadImpl
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getPayload()
	 * @generated
	 */
	int PAYLOAD = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__ID = RelatedPackage.RELATIONSHIP__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__DOCUMENTATION = RelatedPackage.RELATIONSHIP__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__DOCUMENTS = RelatedPackage.RELATIONSHIP__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__MARKERS = RelatedPackage.RELATIONSHIP__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__ICON = RelatedPackage.RELATIONSHIP__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__URIS = RelatedPackage.RELATIONSHIP__URIS;

	/**
	 * The feature id for the '<em><b>Source</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__SOURCE = RelatedPackage.RELATIONSHIP__SOURCE;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__TARGET = RelatedPackage.RELATIONSHIP__TARGET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__NAME = RelatedPackage.RELATIONSHIP__NAME;

	/**
	 * The feature id for the '<em><b>Output</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__OUTPUT = RelatedPackage.RELATIONSHIP_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Port</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__PORT = RelatedPackage.RELATIONSHIP_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Payload</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD_FEATURE_COUNT = RelatedPackage.RELATIONSHIP_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD___COLLECT__OBJECT_EREFERENCE_ELIST = RelatedPackage.RELATIONSHIP___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD___GET_REFERRERS__EREFERENCE = RelatedPackage.RELATIONSHIP___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD___GET_DOCUMENTATION_TEXT = RelatedPackage.RELATIONSHIP___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD___SET_DOCUMENTATION__STRING = RelatedPackage.RELATIONSHIP___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Payload</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD_OPERATION_COUNT = RelatedPackage.RELATIONSHIP_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint <em>Temporal Constraint</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint
	 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getTemporalConstraint()
	 * @generated
	 */
	int TEMPORAL_CONSTRAINT = 6;


	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.work.Workable <em>Workable</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Workable</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Workable
	 * @generated
	 */
	EClass getWorkable();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.work.Workable#getWork <em>Work</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Work</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Workable#getWork()
	 * @see #getWorkable()
	 * @generated
	 */
	EReference getWorkable_Work();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.work.Workable#getAllWork() <em>Get All Work</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get All Work</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Workable#getAllWork()
	 * @generated
	 */
	EOperation getWorkable__GetAllWork();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.work.AbstractWork <em>Abstract Work</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Abstract Work</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.AbstractWork
	 * @generated
	 */
	EClass getAbstractWork();

	/**
	 * Returns the meta object for the container reference '{@link org.nasdanika.sdk.runtime.models.core.work.AbstractWork#getSubject <em>Subject</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Subject</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.AbstractWork#getSubject()
	 * @see #getAbstractWork()
	 * @generated
	 */
	EReference getAbstractWork_Subject();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.work.Work <em>Work</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Work</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Work
	 * @generated
	 */
	EClass getWork();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getDefinition <em>Definition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Definition</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Work#getDefinition()
	 * @see #getWork()
	 * @generated
	 */
	EReference getWork_Definition();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getPriority <em>Priority</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Priority</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Work#getPriority()
	 * @see #getWork()
	 * @generated
	 */
	EAttribute getWork_Priority();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getDeadline <em>Deadline</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Deadline</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Work#getDeadline()
	 * @see #getWork()
	 * @generated
	 */
	EAttribute getWork_Deadline();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.work.Work#isWithinDeadline() <em>Is Within Deadline</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Is Within Deadline</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Work#isWithinDeadline()
	 * @generated
	 */
	EOperation getWork__IsWithinDeadline();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getStage() <em>Get Stage</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Stage</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Work#getStage()
	 * @generated
	 */
	EOperation getWork__GetStage();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getStart() <em>Get Start</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Start</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Work#getStart()
	 * @generated
	 */
	EOperation getWork__GetStart();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getEnd() <em>Get End</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get End</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Work#getEnd()
	 * @generated
	 */
	EOperation getWork__GetEnd();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getDependencies() <em>Get Dependencies</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Dependencies</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Work#getDependencies()
	 * @generated
	 */
	EOperation getWork__GetDependencies();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getInputs() <em>Get Inputs</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Inputs</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Work#getInputs()
	 * @generated
	 */
	EOperation getWork__GetInputs();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.work.Work#getOutputs() <em>Get Outputs</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Outputs</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Work#getOutputs()
	 * @generated
	 */
	EOperation getWork__GetOutputs();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.work.WorkReference <em>Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Reference</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkReference
	 * @generated
	 */
	EClass getWorkReference();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.work.WorkReference#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.WorkReference#getTarget()
	 * @see #getWorkReference()
	 * @generated
	 */
	EReference getWorkReference_Target();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.work.Dependency <em>Dependency</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Dependency</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Dependency
	 * @generated
	 */
	EClass getDependency();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.work.Dependency#getConstraint <em>Constraint</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Constraint</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Dependency#getConstraint()
	 * @see #getDependency()
	 * @generated
	 */
	EAttribute getDependency_Constraint();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.work.Dependency#getLag <em>Lag</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Lag</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Dependency#getLag()
	 * @see #getDependency()
	 * @generated
	 */
	EAttribute getDependency_Lag();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.work.Dependency#getPredecessor() <em>Get Predecessor</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Predecessor</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Dependency#getPredecessor()
	 * @generated
	 */
	EOperation getDependency__GetPredecessor();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.work.Dependency#isSatisfied() <em>Is Satisfied</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Is Satisfied</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Dependency#isSatisfied()
	 * @generated
	 */
	EOperation getDependency__IsSatisfied();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.work.Payload <em>Payload</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Payload</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Payload
	 * @generated
	 */
	EClass getPayload();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.work.Payload#isOutput <em>Output</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Output</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Payload#isOutput()
	 * @see #getPayload()
	 * @generated
	 */
	EAttribute getPayload_Output();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.work.Payload#getPort <em>Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Port</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.Payload#getPort()
	 * @see #getPayload()
	 * @generated
	 */
	EReference getPayload_Port();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint <em>Temporal Constraint</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Temporal Constraint</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint
	 * @generated
	 */
	EEnum getTemporalConstraint();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	WorkFactory getWorkFactory();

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
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.work.Workable <em>Workable</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.work.Workable
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getWorkable()
		 * @generated
		 */
		EClass WORKABLE = eINSTANCE.getWorkable();

		/**
		 * The meta object literal for the '<em><b>Work</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference WORKABLE__WORK = eINSTANCE.getWorkable_Work();

		/**
		 * The meta object literal for the '<em><b>Get All Work</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation WORKABLE___GET_ALL_WORK = eINSTANCE.getWorkable__GetAllWork();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.work.impl.AbstractWorkImpl <em>Abstract Work</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.AbstractWorkImpl
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getAbstractWork()
		 * @generated
		 */
		EClass ABSTRACT_WORK = eINSTANCE.getAbstractWork();

		/**
		 * The meta object literal for the '<em><b>Subject</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ABSTRACT_WORK__SUBJECT = eINSTANCE.getAbstractWork_Subject();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl <em>Work</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkImpl
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getWork()
		 * @generated
		 */
		EClass WORK = eINSTANCE.getWork();

		/**
		 * The meta object literal for the '<em><b>Definition</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference WORK__DEFINITION = eINSTANCE.getWork_Definition();

		/**
		 * The meta object literal for the '<em><b>Priority</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute WORK__PRIORITY = eINSTANCE.getWork_Priority();

		/**
		 * The meta object literal for the '<em><b>Deadline</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute WORK__DEADLINE = eINSTANCE.getWork_Deadline();

		/**
		 * The meta object literal for the '<em><b>Is Within Deadline</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation WORK___IS_WITHIN_DEADLINE = eINSTANCE.getWork__IsWithinDeadline();

		/**
		 * The meta object literal for the '<em><b>Get Stage</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation WORK___GET_STAGE = eINSTANCE.getWork__GetStage();

		/**
		 * The meta object literal for the '<em><b>Get Start</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation WORK___GET_START = eINSTANCE.getWork__GetStart();

		/**
		 * The meta object literal for the '<em><b>Get End</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation WORK___GET_END = eINSTANCE.getWork__GetEnd();

		/**
		 * The meta object literal for the '<em><b>Get Dependencies</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation WORK___GET_DEPENDENCIES = eINSTANCE.getWork__GetDependencies();

		/**
		 * The meta object literal for the '<em><b>Get Inputs</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation WORK___GET_INPUTS = eINSTANCE.getWork__GetInputs();

		/**
		 * The meta object literal for the '<em><b>Get Outputs</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation WORK___GET_OUTPUTS = eINSTANCE.getWork__GetOutputs();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.work.impl.WorkReferenceImpl <em>Reference</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkReferenceImpl
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getWorkReference()
		 * @generated
		 */
		EClass WORK_REFERENCE = eINSTANCE.getWorkReference();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference WORK_REFERENCE__TARGET = eINSTANCE.getWorkReference_Target();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.work.impl.DependencyImpl <em>Dependency</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.DependencyImpl
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getDependency()
		 * @generated
		 */
		EClass DEPENDENCY = eINSTANCE.getDependency();

		/**
		 * The meta object literal for the '<em><b>Constraint</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DEPENDENCY__CONSTRAINT = eINSTANCE.getDependency_Constraint();

		/**
		 * The meta object literal for the '<em><b>Lag</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DEPENDENCY__LAG = eINSTANCE.getDependency_Lag();

		/**
		 * The meta object literal for the '<em><b>Get Predecessor</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation DEPENDENCY___GET_PREDECESSOR = eINSTANCE.getDependency__GetPredecessor();

		/**
		 * The meta object literal for the '<em><b>Is Satisfied</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation DEPENDENCY___IS_SATISFIED = eINSTANCE.getDependency__IsSatisfied();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.work.impl.PayloadImpl <em>Payload</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.PayloadImpl
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getPayload()
		 * @generated
		 */
		EClass PAYLOAD = eINSTANCE.getPayload();

		/**
		 * The meta object literal for the '<em><b>Output</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAYLOAD__OUTPUT = eINSTANCE.getPayload_Output();

		/**
		 * The meta object literal for the '<em><b>Port</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PAYLOAD__PORT = eINSTANCE.getPayload_Port();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint <em>Temporal Constraint</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint
		 * @see org.nasdanika.sdk.runtime.models.core.work.impl.WorkPackageImpl#getTemporalConstraint()
		 * @generated
		 */
		EEnum TEMPORAL_CONSTRAINT = eINSTANCE.getTemporalConstraint();

	}

} //WorkPackage
