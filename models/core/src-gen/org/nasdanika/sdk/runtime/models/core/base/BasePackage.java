/**
 */
package org.nasdanika.sdk.runtime.models.core.base;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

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
 * What every other model is built on: elements that are identified, named and documented, that can
 * be found by what refers to them, and that know where they came from.
 * 
 * A class of a model extends NamedElement, or ModelElement if it has no name. The pieces they are
 * made of, such as Marked and Attributed, can be taken separately.
 * 
 * TextDocument and DocumentCatalog are abstract here. The ones to create are in the core model,
 * which is built on all the others and knows about owners, time and access. So there is one text
 * and one catalog, and not one in each model that adds something to them.
 * <!-- end-model-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.base.BaseFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/GenModel modelDirectory='/org.nasdanika.sdk.runtime.models.core/src-gen' featureDelegation='Dynamic' complianceLevel='25' suppressGenModelAnnotations='false' copyrightFields='false' operationReflection='true' importOrganizing='true' basePackage='org.nasdanika.sdk.runtime.models.core'"
 *        annotation="http://www.eclipse.org/emf/2011/Xcore Ecore='http://www.eclipse.org/emf/2002/Ecore' GenModel='http://www.eclipse.org/emf/2002/GenModel' Nasdanika='urn:org.nasdanika'"
 * @generated
 */
public interface BasePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "base";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "https://runtime.sdk.nasdanika.org/models/core/base";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "org.nasdanika.sdk.runtime.models.core.base";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	BasePackage eINSTANCE = org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl.init();

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.Referrable <em>Referrable</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.Referrable
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getReferrable()
	 * @generated
	 */
	int REFERRABLE = 0;

	/**
	 * The number of structural features of the '<em>Referrable</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERRABLE_FEATURE_COUNT = 0;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERRABLE___COLLECT__OBJECT_EREFERENCE_ELIST = 0;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERRABLE___GET_REFERRERS__EREFERENCE = 1;

	/**
	 * The number of operations of the '<em>Referrable</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERRABLE_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.StringIdentity <em>String Identity</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.StringIdentity
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getStringIdentity()
	 * @generated
	 */
	int STRING_IDENTITY = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STRING_IDENTITY__ID = REFERRABLE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>String Identity</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STRING_IDENTITY_FEATURE_COUNT = REFERRABLE_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STRING_IDENTITY___COLLECT__OBJECT_EREFERENCE_ELIST = REFERRABLE___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STRING_IDENTITY___GET_REFERRERS__EREFERENCE = REFERRABLE___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>String Identity</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STRING_IDENTITY_OPERATION_COUNT = REFERRABLE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.StringToStringMapEntryImpl <em>String To String Map Entry</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.StringToStringMapEntryImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getStringToStringMapEntry()
	 * @generated
	 */
	int STRING_TO_STRING_MAP_ENTRY = 2;

	/**
	 * The feature id for the '<em><b>Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STRING_TO_STRING_MAP_ENTRY__KEY = 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STRING_TO_STRING_MAP_ENTRY__VALUE = 1;

	/**
	 * The number of structural features of the '<em>String To String Map Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STRING_TO_STRING_MAP_ENTRY_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>String To String Map Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STRING_TO_STRING_MAP_ENTRY_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.Attributed <em>Attributed</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.Attributed
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getAttributed()
	 * @generated
	 */
	int ATTRIBUTED = 3;

	/**
	 * The feature id for the '<em><b>Attributes</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTED__ATTRIBUTES = 0;

	/**
	 * The number of structural features of the '<em>Attributed</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTED_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Attributed</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTED_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.MarkerImpl <em>Marker</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.MarkerImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getMarker()
	 * @generated
	 */
	int MARKER = 4;

	/**
	 * The feature id for the '<em><b>Location</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKER__LOCATION = 0;

	/**
	 * The feature id for the '<em><b>Position</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKER__POSITION = 1;

	/**
	 * The feature id for the '<em><b>Comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKER__COMMENT = 2;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKER__DATE = 3;

	/**
	 * The feature id for the '<em><b>Feature</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKER__FEATURE = 4;

	/**
	 * The feature id for the '<em><b>Digest</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKER__DIGEST = 5;

	/**
	 * The feature id for the '<em><b>Children</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKER__CHILDREN = 6;

	/**
	 * The number of structural features of the '<em>Marker</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKER_FEATURE_COUNT = 7;

	/**
	 * The number of operations of the '<em>Marker</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKER_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.GitMarkerImpl <em>Git Marker</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.GitMarkerImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getGitMarker()
	 * @generated
	 */
	int GIT_MARKER = 5;

	/**
	 * The feature id for the '<em><b>Location</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__LOCATION = MARKER__LOCATION;

	/**
	 * The feature id for the '<em><b>Position</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__POSITION = MARKER__POSITION;

	/**
	 * The feature id for the '<em><b>Comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__COMMENT = MARKER__COMMENT;

	/**
	 * The feature id for the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__DATE = MARKER__DATE;

	/**
	 * The feature id for the '<em><b>Feature</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__FEATURE = MARKER__FEATURE;

	/**
	 * The feature id for the '<em><b>Digest</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__DIGEST = MARKER__DIGEST;

	/**
	 * The feature id for the '<em><b>Children</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__CHILDREN = MARKER__CHILDREN;

	/**
	 * The feature id for the '<em><b>Path</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__PATH = MARKER_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Remotes</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__REMOTES = MARKER_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Branch</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__BRANCH = MARKER_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Head</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__HEAD = MARKER_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Head Refs</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER__HEAD_REFS = MARKER_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Git Marker</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER_FEATURE_COUNT = MARKER_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Git Marker</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GIT_MARKER_OPERATION_COUNT = MARKER_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.Marked <em>Marked</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.Marked
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getMarked()
	 * @generated
	 */
	int MARKED = 6;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKED__MARKERS = 0;

	/**
	 * The number of structural features of the '<em>Marked</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKED_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Marked</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MARKED_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.Named <em>Named</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.Named
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getNamed()
	 * @generated
	 */
	int NAMED = 7;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED__NAME = 0;

	/**
	 * The number of structural features of the '<em>Named</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Named</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.AbstractDocument <em>Abstract Document</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.AbstractDocument
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getAbstractDocument()
	 * @generated
	 */
	int ABSTRACT_DOCUMENT = 8;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_DOCUMENT__ID = STRING_IDENTITY__ID;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_DOCUMENT__NAME = STRING_IDENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_DOCUMENT__MARKERS = STRING_IDENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Summary</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_DOCUMENT__SUMMARY = STRING_IDENTITY_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Abstract Document</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_DOCUMENT_FEATURE_COUNT = STRING_IDENTITY_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_DOCUMENT___COLLECT__OBJECT_EREFERENCE_ELIST = STRING_IDENTITY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_DOCUMENT___GET_REFERRERS__EREFERENCE = STRING_IDENTITY___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Abstract Document</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_DOCUMENT_OPERATION_COUNT = STRING_IDENTITY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.TextDocumentImpl <em>Text Document</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.TextDocumentImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getTextDocument()
	 * @generated
	 */
	int TEXT_DOCUMENT = 9;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT__ID = ABSTRACT_DOCUMENT__ID;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT__NAME = ABSTRACT_DOCUMENT__NAME;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT__MARKERS = ABSTRACT_DOCUMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Summary</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT__SUMMARY = ABSTRACT_DOCUMENT__SUMMARY;

	/**
	 * The feature id for the '<em><b>Content</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT__CONTENT = ABSTRACT_DOCUMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Content Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT__CONTENT_REF = ABSTRACT_DOCUMENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT__FORMAT = ABSTRACT_DOCUMENT_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Text Document</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT_FEATURE_COUNT = ABSTRACT_DOCUMENT_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_DOCUMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT___GET_REFERRERS__EREFERENCE = ABSTRACT_DOCUMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT___GET_TEXT = ABSTRACT_DOCUMENT_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Text Format</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT___GET_TEXT_FORMAT = ABSTRACT_DOCUMENT_OPERATION_COUNT + 1;

	/**
	 * The number of operations of the '<em>Text Document</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEXT_DOCUMENT_OPERATION_COUNT = ABSTRACT_DOCUMENT_OPERATION_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.DocumentReferenceImpl <em>Document Reference</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.DocumentReferenceImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getDocumentReference()
	 * @generated
	 */
	int DOCUMENT_REFERENCE = 10;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_REFERENCE__ID = ABSTRACT_DOCUMENT__ID;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_REFERENCE__NAME = ABSTRACT_DOCUMENT__NAME;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_REFERENCE__MARKERS = ABSTRACT_DOCUMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Summary</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_REFERENCE__SUMMARY = ABSTRACT_DOCUMENT__SUMMARY;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_REFERENCE__TARGET = ABSTRACT_DOCUMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Document Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_REFERENCE_FEATURE_COUNT = ABSTRACT_DOCUMENT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_REFERENCE___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_DOCUMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_REFERENCE___GET_REFERRERS__EREFERENCE = ABSTRACT_DOCUMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Document Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_REFERENCE_OPERATION_COUNT = ABSTRACT_DOCUMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.DocumentCatalogImpl <em>Document Catalog</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.DocumentCatalogImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getDocumentCatalog()
	 * @generated
	 */
	int DOCUMENT_CATALOG = 11;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG__ID = ABSTRACT_DOCUMENT__ID;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG__NAME = ABSTRACT_DOCUMENT__NAME;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG__MARKERS = ABSTRACT_DOCUMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Summary</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG__SUMMARY = ABSTRACT_DOCUMENT__SUMMARY;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG__DOCUMENTATION = ABSTRACT_DOCUMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG__DOCUMENTS = ABSTRACT_DOCUMENT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Document Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG_FEATURE_COUNT = ABSTRACT_DOCUMENT_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_DOCUMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG___GET_REFERRERS__EREFERENCE = ABSTRACT_DOCUMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG___GET_DOCUMENTATION_TEXT = ABSTRACT_DOCUMENT_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG___SET_DOCUMENTATION__STRING = ABSTRACT_DOCUMENT_OPERATION_COUNT + 1;

	/**
	 * The number of operations of the '<em>Document Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENT_CATALOG_OPERATION_COUNT = ABSTRACT_DOCUMENT_OPERATION_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.Documented <em>Documented</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.Documented
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getDocumented()
	 * @generated
	 */
	int DOCUMENTED = 12;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENTED__DOCUMENTATION = 0;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENTED__DOCUMENTS = 1;

	/**
	 * The number of structural features of the '<em>Documented</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENTED_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENTED___GET_DOCUMENTATION_TEXT = 0;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENTED___SET_DOCUMENTATION__STRING = 1;

	/**
	 * The number of operations of the '<em>Documented</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DOCUMENTED_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl <em>Model Element</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getModelElement()
	 * @generated
	 */
	int MODEL_ELEMENT = 13;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT__ID = STRING_IDENTITY__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT__DOCUMENTATION = STRING_IDENTITY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT__DOCUMENTS = STRING_IDENTITY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT__MARKERS = STRING_IDENTITY_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT__ICON = STRING_IDENTITY_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT__URIS = STRING_IDENTITY_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Model Element</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT_FEATURE_COUNT = STRING_IDENTITY_FEATURE_COUNT + 5;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST = STRING_IDENTITY___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT___GET_REFERRERS__EREFERENCE = STRING_IDENTITY___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT___GET_DOCUMENTATION_TEXT = STRING_IDENTITY_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT___SET_DOCUMENTATION__STRING = STRING_IDENTITY_OPERATION_COUNT + 1;

	/**
	 * The number of operations of the '<em>Model Element</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODEL_ELEMENT_OPERATION_COUNT = STRING_IDENTITY_OPERATION_COUNT + 2;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl <em>Named Element</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getNamedElement()
	 * @generated
	 */
	int NAMED_ELEMENT = 14;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__ID = MODEL_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__DOCUMENTATION = MODEL_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__DOCUMENTS = MODEL_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__MARKERS = MODEL_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__ICON = MODEL_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__URIS = MODEL_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__NAME = MODEL_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Named Element</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT_FEATURE_COUNT = MODEL_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST = MODEL_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT___GET_REFERRERS__EREFERENCE = MODEL_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT___GET_DOCUMENTATION_TEXT = MODEL_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT___SET_DOCUMENTATION__STRING = MODEL_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Named Element</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT_OPERATION_COUNT = MODEL_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.Evaluator <em>Evaluator</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.Evaluator
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getEvaluator()
	 * @generated
	 */
	int EVALUATOR = 15;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATOR__DOCUMENTATION = DOCUMENTED__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATOR__DOCUMENTS = DOCUMENTED__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATOR__MARKERS = DOCUMENTED_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATOR_FEATURE_COUNT = DOCUMENTED_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATOR___GET_DOCUMENTATION_TEXT = DOCUMENTED___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATOR___SET_DOCUMENTATION__STRING = DOCUMENTED___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATOR___EVALUATE__CLASS_MAP = DOCUMENTED_OPERATION_COUNT + 0;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATOR___EVALUATE__CLASS = DOCUMENTED_OPERATION_COUNT + 1;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATOR___EVALUATE__MAP = DOCUMENTED_OPERATION_COUNT + 2;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATOR___EVALUATE = DOCUMENTED_OPERATION_COUNT + 3;

	/**
	 * The number of operations of the '<em>Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATOR_OPERATION_COUNT = DOCUMENTED_OPERATION_COUNT + 4;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.SourceEvaluatorImpl <em>Source Evaluator</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.SourceEvaluatorImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getSourceEvaluator()
	 * @generated
	 */
	int SOURCE_EVALUATOR = 16;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR__DOCUMENTATION = EVALUATOR__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR__DOCUMENTS = EVALUATOR__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR__MARKERS = EVALUATOR__MARKERS;

	/**
	 * The feature id for the '<em><b>Script</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR__SCRIPT = EVALUATOR_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Script Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR__SCRIPT_REF = EVALUATOR_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Source Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR_FEATURE_COUNT = EVALUATOR_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR___GET_DOCUMENTATION_TEXT = EVALUATOR___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR___SET_DOCUMENTATION__STRING = EVALUATOR___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR___EVALUATE__CLASS_MAP = EVALUATOR___EVALUATE__CLASS_MAP;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR___EVALUATE__CLASS = EVALUATOR___EVALUATE__CLASS;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR___EVALUATE__MAP = EVALUATOR___EVALUATE__MAP;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR___EVALUATE = EVALUATOR___EVALUATE;

	/**
	 * The number of operations of the '<em>Source Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SOURCE_EVALUATOR_OPERATION_COUNT = EVALUATOR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.ExpressionEvaluatorImpl <em>Expression Evaluator</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.ExpressionEvaluatorImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getExpressionEvaluator()
	 * @generated
	 */
	int EXPRESSION_EVALUATOR = 17;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR__DOCUMENTATION = EVALUATOR__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR__DOCUMENTS = EVALUATOR__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR__MARKERS = EVALUATOR__MARKERS;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR__EXPRESSION = EVALUATOR_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Expression Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR_FEATURE_COUNT = EVALUATOR_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR___GET_DOCUMENTATION_TEXT = EVALUATOR___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR___SET_DOCUMENTATION__STRING = EVALUATOR___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR___EVALUATE__CLASS_MAP = EVALUATOR___EVALUATE__CLASS_MAP;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR___EVALUATE__CLASS = EVALUATOR___EVALUATE__CLASS;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR___EVALUATE__MAP = EVALUATOR___EVALUATE__MAP;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR___EVALUATE = EVALUATOR___EVALUATE;

	/**
	 * The number of operations of the '<em>Expression Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_EVALUATOR_OPERATION_COUNT = EVALUATOR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.SpelEvaluatorImpl <em>Spel Evaluator</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.SpelEvaluatorImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getSpelEvaluator()
	 * @generated
	 */
	int SPEL_EVALUATOR = 18;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR__DOCUMENTATION = EXPRESSION_EVALUATOR__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR__DOCUMENTS = EXPRESSION_EVALUATOR__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR__MARKERS = EXPRESSION_EVALUATOR__MARKERS;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR__EXPRESSION = EXPRESSION_EVALUATOR__EXPRESSION;

	/**
	 * The number of structural features of the '<em>Spel Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR_FEATURE_COUNT = EXPRESSION_EVALUATOR_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR___GET_DOCUMENTATION_TEXT = EXPRESSION_EVALUATOR___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR___SET_DOCUMENTATION__STRING = EXPRESSION_EVALUATOR___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR___EVALUATE__CLASS = EXPRESSION_EVALUATOR___EVALUATE__CLASS;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR___EVALUATE__MAP = EXPRESSION_EVALUATOR___EVALUATE__MAP;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR___EVALUATE = EXPRESSION_EVALUATOR___EVALUATE;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR___EVALUATE__CLASS_MAP = EXPRESSION_EVALUATOR_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Spel Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEL_EVALUATOR_OPERATION_COUNT = EXPRESSION_EVALUATOR_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.XPathEvaluatorImpl <em>XPath Evaluator</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.XPathEvaluatorImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getXPathEvaluator()
	 * @generated
	 */
	int XPATH_EVALUATOR = 19;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR__DOCUMENTATION = EXPRESSION_EVALUATOR__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR__DOCUMENTS = EXPRESSION_EVALUATOR__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR__MARKERS = EXPRESSION_EVALUATOR__MARKERS;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR__EXPRESSION = EXPRESSION_EVALUATOR__EXPRESSION;

	/**
	 * The number of structural features of the '<em>XPath Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR_FEATURE_COUNT = EXPRESSION_EVALUATOR_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR___GET_DOCUMENTATION_TEXT = EXPRESSION_EVALUATOR___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR___SET_DOCUMENTATION__STRING = EXPRESSION_EVALUATOR___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR___EVALUATE__CLASS = EXPRESSION_EVALUATOR___EVALUATE__CLASS;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR___EVALUATE__MAP = EXPRESSION_EVALUATOR___EVALUATE__MAP;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR___EVALUATE = EXPRESSION_EVALUATOR___EVALUATE;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR___EVALUATE__CLASS_MAP = EXPRESSION_EVALUATOR_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>XPath Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XPATH_EVALUATOR_OPERATION_COUNT = EXPRESSION_EVALUATOR_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.ScriptEvaluatorImpl <em>Script Evaluator</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.ScriptEvaluatorImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getScriptEvaluator()
	 * @generated
	 */
	int SCRIPT_EVALUATOR = 20;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR__DOCUMENTATION = SOURCE_EVALUATOR__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR__DOCUMENTS = SOURCE_EVALUATOR__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR__MARKERS = SOURCE_EVALUATOR__MARKERS;

	/**
	 * The feature id for the '<em><b>Script</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR__SCRIPT = SOURCE_EVALUATOR__SCRIPT;

	/**
	 * The feature id for the '<em><b>Script Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR__SCRIPT_REF = SOURCE_EVALUATOR__SCRIPT_REF;

	/**
	 * The feature id for the '<em><b>Language</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR__LANGUAGE = SOURCE_EVALUATOR_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Script Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR_FEATURE_COUNT = SOURCE_EVALUATOR_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR___GET_DOCUMENTATION_TEXT = SOURCE_EVALUATOR___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR___SET_DOCUMENTATION__STRING = SOURCE_EVALUATOR___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR___EVALUATE__CLASS = SOURCE_EVALUATOR___EVALUATE__CLASS;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR___EVALUATE__MAP = SOURCE_EVALUATOR___EVALUATE__MAP;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR___EVALUATE = SOURCE_EVALUATOR___EVALUATE;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR___EVALUATE__CLASS_MAP = SOURCE_EVALUATOR_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Script Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCRIPT_EVALUATOR_OPERATION_COUNT = SOURCE_EVALUATOR_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.GroovyEvaluatorImpl <em>Groovy Evaluator</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.GroovyEvaluatorImpl
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getGroovyEvaluator()
	 * @generated
	 */
	int GROOVY_EVALUATOR = 21;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR__DOCUMENTATION = SOURCE_EVALUATOR__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR__DOCUMENTS = SOURCE_EVALUATOR__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR__MARKERS = SOURCE_EVALUATOR__MARKERS;

	/**
	 * The feature id for the '<em><b>Script</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR__SCRIPT = SOURCE_EVALUATOR__SCRIPT;

	/**
	 * The feature id for the '<em><b>Script Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR__SCRIPT_REF = SOURCE_EVALUATOR__SCRIPT_REF;

	/**
	 * The number of structural features of the '<em>Groovy Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR_FEATURE_COUNT = SOURCE_EVALUATOR_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR___GET_DOCUMENTATION_TEXT = SOURCE_EVALUATOR___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR___SET_DOCUMENTATION__STRING = SOURCE_EVALUATOR___SET_DOCUMENTATION__STRING;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR___EVALUATE__CLASS = SOURCE_EVALUATOR___EVALUATE__CLASS;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR___EVALUATE__MAP = SOURCE_EVALUATOR___EVALUATE__MAP;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR___EVALUATE = SOURCE_EVALUATOR___EVALUATE;

	/**
	 * The operation id for the '<em>Evaluate</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR___EVALUATE__CLASS_MAP = SOURCE_EVALUATOR_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Groovy Evaluator</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROOVY_EVALUATOR_OPERATION_COUNT = SOURCE_EVALUATOR_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '<em>Instant</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see java.time.Instant
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getInstant()
	 * @generated
	 */
	int INSTANT = 22;

	/**
	 * The meta object id for the '<em>Duration</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see java.time.Duration
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getDuration()
	 * @generated
	 */
	int DURATION = 23;

	/**
	 * The meta object id for the '<em>Class</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see java.lang.Class
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getClass_()
	 * @generated
	 */
	int CLASS = 24;

	/**
	 * The meta object id for the '<em>Map</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see java.util.Map
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getMap()
	 * @generated
	 */
	int MAP = 25;

	/**
	 * The meta object id for the '<em>Object</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see java.lang.Object
	 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getObject()
	 * @generated
	 */
	int OBJECT = 26;


	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.Referrable <em>Referrable</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Referrable</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Referrable
	 * @generated
	 */
	EClass getReferrable();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.Referrable#collect(java.lang.Object, org.eclipse.emf.ecore.EReference, org.eclipse.emf.common.util.EList) <em>Collect</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Collect</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Referrable#collect(java.lang.Object, org.eclipse.emf.ecore.EReference, org.eclipse.emf.common.util.EList)
	 * @generated
	 */
	EOperation getReferrable__Collect__Object_EReference_EList();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.Referrable#getReferrers(org.eclipse.emf.ecore.EReference) <em>Get Referrers</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Referrers</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Referrable#getReferrers(org.eclipse.emf.ecore.EReference)
	 * @generated
	 */
	EOperation getReferrable__GetReferrers__EReference();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.StringIdentity <em>String Identity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>String Identity</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.StringIdentity
	 * @generated
	 */
	EClass getStringIdentity();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.StringIdentity#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.StringIdentity#getId()
	 * @see #getStringIdentity()
	 * @generated
	 */
	EAttribute getStringIdentity_Id();

	/**
	 * Returns the meta object for class '{@link java.util.Map.Entry <em>String To String Map Entry</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>String To String Map Entry</em>'.
	 * @see java.util.Map.Entry
	 * @model keyUnique="false" keyDataType="org.eclipse.emf.ecore.EString"
	 *        valueUnique="false" valueDataType="org.eclipse.emf.ecore.EString"
	 * @generated
	 */
	EClass getStringToStringMapEntry();

	/**
	 * Returns the meta object for the attribute '{@link java.util.Map.Entry <em>Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Key</em>'.
	 * @see java.util.Map.Entry
	 * @see #getStringToStringMapEntry()
	 * @generated
	 */
	EAttribute getStringToStringMapEntry_Key();

	/**
	 * Returns the meta object for the attribute '{@link java.util.Map.Entry <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see java.util.Map.Entry
	 * @see #getStringToStringMapEntry()
	 * @generated
	 */
	EAttribute getStringToStringMapEntry_Value();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.Attributed <em>Attributed</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Attributed</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Attributed
	 * @generated
	 */
	EClass getAttributed();

	/**
	 * Returns the meta object for the map '{@link org.nasdanika.sdk.runtime.models.core.base.Attributed#getAttributes <em>Attributes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the map '<em>Attributes</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Attributed#getAttributes()
	 * @see #getAttributed()
	 * @generated
	 */
	EReference getAttributed_Attributes();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.Marker <em>Marker</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Marker</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Marker
	 * @generated
	 */
	EClass getMarker();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.Marker#getLocation <em>Location</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Location</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Marker#getLocation()
	 * @see #getMarker()
	 * @generated
	 */
	EAttribute getMarker_Location();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.Marker#getPosition <em>Position</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Position</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Marker#getPosition()
	 * @see #getMarker()
	 * @generated
	 */
	EAttribute getMarker_Position();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.Marker#getComment <em>Comment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Comment</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Marker#getComment()
	 * @see #getMarker()
	 * @generated
	 */
	EAttribute getMarker_Comment();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.Marker#getDate <em>Date</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Date</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Marker#getDate()
	 * @see #getMarker()
	 * @generated
	 */
	EAttribute getMarker_Date();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.Marker#getFeature <em>Feature</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Feature</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Marker#getFeature()
	 * @see #getMarker()
	 * @generated
	 */
	EAttribute getMarker_Feature();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.Marker#getDigest <em>Digest</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Digest</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Marker#getDigest()
	 * @see #getMarker()
	 * @generated
	 */
	EAttribute getMarker_Digest();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.base.Marker#getChildren <em>Children</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Children</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Marker#getChildren()
	 * @see #getMarker()
	 * @generated
	 */
	EReference getMarker_Children();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.GitMarker <em>Git Marker</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Git Marker</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.GitMarker
	 * @generated
	 */
	EClass getGitMarker();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.GitMarker#getPath <em>Path</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Path</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.GitMarker#getPath()
	 * @see #getGitMarker()
	 * @generated
	 */
	EAttribute getGitMarker_Path();

	/**
	 * Returns the meta object for the map '{@link org.nasdanika.sdk.runtime.models.core.base.GitMarker#getRemotes <em>Remotes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the map '<em>Remotes</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.GitMarker#getRemotes()
	 * @see #getGitMarker()
	 * @generated
	 */
	EReference getGitMarker_Remotes();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.GitMarker#getBranch <em>Branch</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Branch</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.GitMarker#getBranch()
	 * @see #getGitMarker()
	 * @generated
	 */
	EAttribute getGitMarker_Branch();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.GitMarker#getHead <em>Head</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Head</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.GitMarker#getHead()
	 * @see #getGitMarker()
	 * @generated
	 */
	EAttribute getGitMarker_Head();

	/**
	 * Returns the meta object for the attribute list '{@link org.nasdanika.sdk.runtime.models.core.base.GitMarker#getHeadRefs <em>Head Refs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Head Refs</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.GitMarker#getHeadRefs()
	 * @see #getGitMarker()
	 * @generated
	 */
	EAttribute getGitMarker_HeadRefs();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.Marked <em>Marked</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Marked</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Marked
	 * @generated
	 */
	EClass getMarked();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.base.Marked#getMarkers <em>Markers</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Markers</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Marked#getMarkers()
	 * @see #getMarked()
	 * @generated
	 */
	EReference getMarked_Markers();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.Named <em>Named</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Named</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Named
	 * @generated
	 */
	EClass getNamed();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.Named#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Named#getName()
	 * @see #getNamed()
	 * @generated
	 */
	EAttribute getNamed_Name();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.AbstractDocument <em>Abstract Document</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Abstract Document</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.AbstractDocument
	 * @generated
	 */
	EClass getAbstractDocument();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.AbstractDocument#getSummary <em>Summary</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Summary</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.AbstractDocument#getSummary()
	 * @see #getAbstractDocument()
	 * @generated
	 */
	EAttribute getAbstractDocument_Summary();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument <em>Text Document</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Text Document</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.TextDocument
	 * @generated
	 */
	EClass getTextDocument();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument#getContent <em>Content</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Content</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.TextDocument#getContent()
	 * @see #getTextDocument()
	 * @generated
	 */
	EAttribute getTextDocument_Content();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument#getContentRef <em>Content Ref</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Content Ref</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.TextDocument#getContentRef()
	 * @see #getTextDocument()
	 * @generated
	 */
	EAttribute getTextDocument_ContentRef();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument#getFormat <em>Format</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Format</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.TextDocument#getFormat()
	 * @see #getTextDocument()
	 * @generated
	 */
	EAttribute getTextDocument_Format();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument#getText() <em>Get Text</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Text</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.TextDocument#getText()
	 * @generated
	 */
	EOperation getTextDocument__GetText();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.TextDocument#getTextFormat() <em>Get Text Format</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Text Format</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.TextDocument#getTextFormat()
	 * @generated
	 */
	EOperation getTextDocument__GetTextFormat();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.DocumentReference <em>Document Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Document Reference</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.DocumentReference
	 * @generated
	 */
	EClass getDocumentReference();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.base.DocumentReference#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.DocumentReference#getTarget()
	 * @see #getDocumentReference()
	 * @generated
	 */
	EReference getDocumentReference_Target();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.DocumentCatalog <em>Document Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Document Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.DocumentCatalog
	 * @generated
	 */
	EClass getDocumentCatalog();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.Documented <em>Documented</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Documented</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Documented
	 * @generated
	 */
	EClass getDocumented();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.base.Documented#getDocumentation <em>Documentation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Documentation</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Documented#getDocumentation()
	 * @see #getDocumented()
	 * @generated
	 */
	EReference getDocumented_Documentation();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.base.Documented#getDocuments <em>Documents</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Documents</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Documented#getDocuments()
	 * @see #getDocumented()
	 * @generated
	 */
	EReference getDocumented_Documents();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.Documented#getDocumentationText() <em>Get Documentation Text</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Documentation Text</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Documented#getDocumentationText()
	 * @generated
	 */
	EOperation getDocumented__GetDocumentationText();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.Documented#setDocumentation(java.lang.String) <em>Set Documentation</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Set Documentation</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Documented#setDocumentation(java.lang.String)
	 * @generated
	 */
	EOperation getDocumented__SetDocumentation__String();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.ModelElement <em>Model Element</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Model Element</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.ModelElement
	 * @generated
	 */
	EClass getModelElement();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.ModelElement#getIcon <em>Icon</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Icon</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.ModelElement#getIcon()
	 * @see #getModelElement()
	 * @generated
	 */
	EAttribute getModelElement_Icon();

	/**
	 * Returns the meta object for the attribute list '{@link org.nasdanika.sdk.runtime.models.core.base.ModelElement#getUris <em>Uris</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Uris</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.ModelElement#getUris()
	 * @see #getModelElement()
	 * @generated
	 */
	EAttribute getModelElement_Uris();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.NamedElement <em>Named Element</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Named Element</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.NamedElement
	 * @generated
	 */
	EClass getNamedElement();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.Evaluator <em>Evaluator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Evaluator</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Evaluator
	 * @generated
	 */
	EClass getEvaluator();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.Evaluator#evaluate(java.lang.Class, java.util.Map) <em>Evaluate</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Evaluate</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Evaluator#evaluate(java.lang.Class, java.util.Map)
	 * @generated
	 */
	EOperation getEvaluator__Evaluate__Class_Map();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.Evaluator#evaluate(java.lang.Class) <em>Evaluate</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Evaluate</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Evaluator#evaluate(java.lang.Class)
	 * @generated
	 */
	EOperation getEvaluator__Evaluate__Class();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.Evaluator#evaluate(java.util.Map) <em>Evaluate</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Evaluate</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Evaluator#evaluate(java.util.Map)
	 * @generated
	 */
	EOperation getEvaluator__Evaluate__Map();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.Evaluator#evaluate() <em>Evaluate</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Evaluate</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.Evaluator#evaluate()
	 * @generated
	 */
	EOperation getEvaluator__Evaluate();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.SourceEvaluator <em>Source Evaluator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Source Evaluator</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.SourceEvaluator
	 * @generated
	 */
	EClass getSourceEvaluator();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.SourceEvaluator#getScript <em>Script</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Script</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.SourceEvaluator#getScript()
	 * @see #getSourceEvaluator()
	 * @generated
	 */
	EAttribute getSourceEvaluator_Script();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.SourceEvaluator#getScriptRef <em>Script Ref</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Script Ref</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.SourceEvaluator#getScriptRef()
	 * @see #getSourceEvaluator()
	 * @generated
	 */
	EAttribute getSourceEvaluator_ScriptRef();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.ExpressionEvaluator <em>Expression Evaluator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expression Evaluator</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.ExpressionEvaluator
	 * @generated
	 */
	EClass getExpressionEvaluator();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.ExpressionEvaluator#getExpression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Expression</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.ExpressionEvaluator#getExpression()
	 * @see #getExpressionEvaluator()
	 * @generated
	 */
	EAttribute getExpressionEvaluator_Expression();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.SpelEvaluator <em>Spel Evaluator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Spel Evaluator</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.SpelEvaluator
	 * @generated
	 */
	EClass getSpelEvaluator();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.SpelEvaluator#evaluate(java.lang.Class, java.util.Map) <em>Evaluate</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Evaluate</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.SpelEvaluator#evaluate(java.lang.Class, java.util.Map)
	 * @generated
	 */
	EOperation getSpelEvaluator__Evaluate__Class_Map();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.XPathEvaluator <em>XPath Evaluator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>XPath Evaluator</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.XPathEvaluator
	 * @generated
	 */
	EClass getXPathEvaluator();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.XPathEvaluator#evaluate(java.lang.Class, java.util.Map) <em>Evaluate</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Evaluate</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.XPathEvaluator#evaluate(java.lang.Class, java.util.Map)
	 * @generated
	 */
	EOperation getXPathEvaluator__Evaluate__Class_Map();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator <em>Script Evaluator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Script Evaluator</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator
	 * @generated
	 */
	EClass getScriptEvaluator();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator#getLanguage <em>Language</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Language</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator#getLanguage()
	 * @see #getScriptEvaluator()
	 * @generated
	 */
	EAttribute getScriptEvaluator_Language();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator#evaluate(java.lang.Class, java.util.Map) <em>Evaluate</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Evaluate</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator#evaluate(java.lang.Class, java.util.Map)
	 * @generated
	 */
	EOperation getScriptEvaluator__Evaluate__Class_Map();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.base.GroovyEvaluator <em>Groovy Evaluator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Groovy Evaluator</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.base.GroovyEvaluator
	 * @generated
	 */
	EClass getGroovyEvaluator();

	/**
	 * Returns the meta object for the '{@link org.nasdanika.sdk.runtime.models.core.base.GroovyEvaluator#evaluate(java.lang.Class, java.util.Map) <em>Evaluate</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Evaluate</em>' operation.
	 * @see org.nasdanika.sdk.runtime.models.core.base.GroovyEvaluator#evaluate(java.lang.Class, java.util.Map)
	 * @generated
	 */
	EOperation getGroovyEvaluator__Evaluate__Class_Map();

	/**
	 * Returns the meta object for data type '{@link java.time.Instant <em>Instant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for data type '<em>Instant</em>'.
	 * @see java.time.Instant
	 * @model instanceClass="java.time.Instant"
	 * @generated
	 */
	EDataType getInstant();

	/**
	 * Returns the meta object for data type '{@link java.time.Duration <em>Duration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for data type '<em>Duration</em>'.
	 * @see java.time.Duration
	 * @model instanceClass="java.time.Duration"
	 * @generated
	 */
	EDataType getDuration();

	/**
	 * Returns the meta object for data type '{@link java.lang.Class <em>Class</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for data type '<em>Class</em>'.
	 * @see java.lang.Class
	 * @model instanceClass="java.lang.Class" typeParameters="T"
	 * @generated
	 */
	EDataType getClass_();

	/**
	 * Returns the meta object for data type '{@link java.util.Map <em>Map</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for data type '<em>Map</em>'.
	 * @see java.util.Map
	 * @model instanceClass="java.util.Map" typeParameters="K V"
	 * @generated
	 */
	EDataType getMap();

	/**
	 * Returns the meta object for data type '{@link java.lang.Object <em>Object</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for data type '<em>Object</em>'.
	 * @see java.lang.Object
	 * @model instanceClass="java.lang.Object"
	 * @generated
	 */
	EDataType getObject();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	BaseFactory getBaseFactory();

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
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.Referrable <em>Referrable</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.Referrable
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getReferrable()
		 * @generated
		 */
		EClass REFERRABLE = eINSTANCE.getReferrable();

		/**
		 * The meta object literal for the '<em><b>Collect</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation REFERRABLE___COLLECT__OBJECT_EREFERENCE_ELIST = eINSTANCE.getReferrable__Collect__Object_EReference_EList();

		/**
		 * The meta object literal for the '<em><b>Get Referrers</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation REFERRABLE___GET_REFERRERS__EREFERENCE = eINSTANCE.getReferrable__GetReferrers__EReference();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.StringIdentity <em>String Identity</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.StringIdentity
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getStringIdentity()
		 * @generated
		 */
		EClass STRING_IDENTITY = eINSTANCE.getStringIdentity();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STRING_IDENTITY__ID = eINSTANCE.getStringIdentity_Id();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.StringToStringMapEntryImpl <em>String To String Map Entry</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.StringToStringMapEntryImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getStringToStringMapEntry()
		 * @generated
		 */
		EClass STRING_TO_STRING_MAP_ENTRY = eINSTANCE.getStringToStringMapEntry();

		/**
		 * The meta object literal for the '<em><b>Key</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STRING_TO_STRING_MAP_ENTRY__KEY = eINSTANCE.getStringToStringMapEntry_Key();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STRING_TO_STRING_MAP_ENTRY__VALUE = eINSTANCE.getStringToStringMapEntry_Value();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.Attributed <em>Attributed</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.Attributed
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getAttributed()
		 * @generated
		 */
		EClass ATTRIBUTED = eINSTANCE.getAttributed();

		/**
		 * The meta object literal for the '<em><b>Attributes</b></em>' map feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ATTRIBUTED__ATTRIBUTES = eINSTANCE.getAttributed_Attributes();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.MarkerImpl <em>Marker</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.MarkerImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getMarker()
		 * @generated
		 */
		EClass MARKER = eINSTANCE.getMarker();

		/**
		 * The meta object literal for the '<em><b>Location</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MARKER__LOCATION = eINSTANCE.getMarker_Location();

		/**
		 * The meta object literal for the '<em><b>Position</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MARKER__POSITION = eINSTANCE.getMarker_Position();

		/**
		 * The meta object literal for the '<em><b>Comment</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MARKER__COMMENT = eINSTANCE.getMarker_Comment();

		/**
		 * The meta object literal for the '<em><b>Date</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MARKER__DATE = eINSTANCE.getMarker_Date();

		/**
		 * The meta object literal for the '<em><b>Feature</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MARKER__FEATURE = eINSTANCE.getMarker_Feature();

		/**
		 * The meta object literal for the '<em><b>Digest</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MARKER__DIGEST = eINSTANCE.getMarker_Digest();

		/**
		 * The meta object literal for the '<em><b>Children</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MARKER__CHILDREN = eINSTANCE.getMarker_Children();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.GitMarkerImpl <em>Git Marker</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.GitMarkerImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getGitMarker()
		 * @generated
		 */
		EClass GIT_MARKER = eINSTANCE.getGitMarker();

		/**
		 * The meta object literal for the '<em><b>Path</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GIT_MARKER__PATH = eINSTANCE.getGitMarker_Path();

		/**
		 * The meta object literal for the '<em><b>Remotes</b></em>' map feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GIT_MARKER__REMOTES = eINSTANCE.getGitMarker_Remotes();

		/**
		 * The meta object literal for the '<em><b>Branch</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GIT_MARKER__BRANCH = eINSTANCE.getGitMarker_Branch();

		/**
		 * The meta object literal for the '<em><b>Head</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GIT_MARKER__HEAD = eINSTANCE.getGitMarker_Head();

		/**
		 * The meta object literal for the '<em><b>Head Refs</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GIT_MARKER__HEAD_REFS = eINSTANCE.getGitMarker_HeadRefs();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.Marked <em>Marked</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.Marked
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getMarked()
		 * @generated
		 */
		EClass MARKED = eINSTANCE.getMarked();

		/**
		 * The meta object literal for the '<em><b>Markers</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MARKED__MARKERS = eINSTANCE.getMarked_Markers();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.Named <em>Named</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.Named
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getNamed()
		 * @generated
		 */
		EClass NAMED = eINSTANCE.getNamed();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NAMED__NAME = eINSTANCE.getNamed_Name();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.AbstractDocument <em>Abstract Document</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.AbstractDocument
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getAbstractDocument()
		 * @generated
		 */
		EClass ABSTRACT_DOCUMENT = eINSTANCE.getAbstractDocument();

		/**
		 * The meta object literal for the '<em><b>Summary</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ABSTRACT_DOCUMENT__SUMMARY = eINSTANCE.getAbstractDocument_Summary();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.TextDocumentImpl <em>Text Document</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.TextDocumentImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getTextDocument()
		 * @generated
		 */
		EClass TEXT_DOCUMENT = eINSTANCE.getTextDocument();

		/**
		 * The meta object literal for the '<em><b>Content</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TEXT_DOCUMENT__CONTENT = eINSTANCE.getTextDocument_Content();

		/**
		 * The meta object literal for the '<em><b>Content Ref</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TEXT_DOCUMENT__CONTENT_REF = eINSTANCE.getTextDocument_ContentRef();

		/**
		 * The meta object literal for the '<em><b>Format</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TEXT_DOCUMENT__FORMAT = eINSTANCE.getTextDocument_Format();

		/**
		 * The meta object literal for the '<em><b>Get Text</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TEXT_DOCUMENT___GET_TEXT = eINSTANCE.getTextDocument__GetText();

		/**
		 * The meta object literal for the '<em><b>Get Text Format</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TEXT_DOCUMENT___GET_TEXT_FORMAT = eINSTANCE.getTextDocument__GetTextFormat();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.DocumentReferenceImpl <em>Document Reference</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.DocumentReferenceImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getDocumentReference()
		 * @generated
		 */
		EClass DOCUMENT_REFERENCE = eINSTANCE.getDocumentReference();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference DOCUMENT_REFERENCE__TARGET = eINSTANCE.getDocumentReference_Target();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.DocumentCatalogImpl <em>Document Catalog</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.DocumentCatalogImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getDocumentCatalog()
		 * @generated
		 */
		EClass DOCUMENT_CATALOG = eINSTANCE.getDocumentCatalog();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.Documented <em>Documented</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.Documented
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getDocumented()
		 * @generated
		 */
		EClass DOCUMENTED = eINSTANCE.getDocumented();

		/**
		 * The meta object literal for the '<em><b>Documentation</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference DOCUMENTED__DOCUMENTATION = eINSTANCE.getDocumented_Documentation();

		/**
		 * The meta object literal for the '<em><b>Documents</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference DOCUMENTED__DOCUMENTS = eINSTANCE.getDocumented_Documents();

		/**
		 * The meta object literal for the '<em><b>Get Documentation Text</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation DOCUMENTED___GET_DOCUMENTATION_TEXT = eINSTANCE.getDocumented__GetDocumentationText();

		/**
		 * The meta object literal for the '<em><b>Set Documentation</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation DOCUMENTED___SET_DOCUMENTATION__STRING = eINSTANCE.getDocumented__SetDocumentation__String();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl <em>Model Element</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getModelElement()
		 * @generated
		 */
		EClass MODEL_ELEMENT = eINSTANCE.getModelElement();

		/**
		 * The meta object literal for the '<em><b>Icon</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_ELEMENT__ICON = eINSTANCE.getModelElement_Icon();

		/**
		 * The meta object literal for the '<em><b>Uris</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MODEL_ELEMENT__URIS = eINSTANCE.getModelElement_Uris();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl <em>Named Element</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getNamedElement()
		 * @generated
		 */
		EClass NAMED_ELEMENT = eINSTANCE.getNamedElement();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.Evaluator <em>Evaluator</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.Evaluator
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getEvaluator()
		 * @generated
		 */
		EClass EVALUATOR = eINSTANCE.getEvaluator();

		/**
		 * The meta object literal for the '<em><b>Evaluate</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation EVALUATOR___EVALUATE__CLASS_MAP = eINSTANCE.getEvaluator__Evaluate__Class_Map();

		/**
		 * The meta object literal for the '<em><b>Evaluate</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation EVALUATOR___EVALUATE__CLASS = eINSTANCE.getEvaluator__Evaluate__Class();

		/**
		 * The meta object literal for the '<em><b>Evaluate</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation EVALUATOR___EVALUATE__MAP = eINSTANCE.getEvaluator__Evaluate__Map();

		/**
		 * The meta object literal for the '<em><b>Evaluate</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation EVALUATOR___EVALUATE = eINSTANCE.getEvaluator__Evaluate();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.SourceEvaluatorImpl <em>Source Evaluator</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.SourceEvaluatorImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getSourceEvaluator()
		 * @generated
		 */
		EClass SOURCE_EVALUATOR = eINSTANCE.getSourceEvaluator();

		/**
		 * The meta object literal for the '<em><b>Script</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SOURCE_EVALUATOR__SCRIPT = eINSTANCE.getSourceEvaluator_Script();

		/**
		 * The meta object literal for the '<em><b>Script Ref</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SOURCE_EVALUATOR__SCRIPT_REF = eINSTANCE.getSourceEvaluator_ScriptRef();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.ExpressionEvaluatorImpl <em>Expression Evaluator</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.ExpressionEvaluatorImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getExpressionEvaluator()
		 * @generated
		 */
		EClass EXPRESSION_EVALUATOR = eINSTANCE.getExpressionEvaluator();

		/**
		 * The meta object literal for the '<em><b>Expression</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EXPRESSION_EVALUATOR__EXPRESSION = eINSTANCE.getExpressionEvaluator_Expression();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.SpelEvaluatorImpl <em>Spel Evaluator</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.SpelEvaluatorImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getSpelEvaluator()
		 * @generated
		 */
		EClass SPEL_EVALUATOR = eINSTANCE.getSpelEvaluator();

		/**
		 * The meta object literal for the '<em><b>Evaluate</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SPEL_EVALUATOR___EVALUATE__CLASS_MAP = eINSTANCE.getSpelEvaluator__Evaluate__Class_Map();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.XPathEvaluatorImpl <em>XPath Evaluator</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.XPathEvaluatorImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getXPathEvaluator()
		 * @generated
		 */
		EClass XPATH_EVALUATOR = eINSTANCE.getXPathEvaluator();

		/**
		 * The meta object literal for the '<em><b>Evaluate</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation XPATH_EVALUATOR___EVALUATE__CLASS_MAP = eINSTANCE.getXPathEvaluator__Evaluate__Class_Map();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.ScriptEvaluatorImpl <em>Script Evaluator</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.ScriptEvaluatorImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getScriptEvaluator()
		 * @generated
		 */
		EClass SCRIPT_EVALUATOR = eINSTANCE.getScriptEvaluator();

		/**
		 * The meta object literal for the '<em><b>Language</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCRIPT_EVALUATOR__LANGUAGE = eINSTANCE.getScriptEvaluator_Language();

		/**
		 * The meta object literal for the '<em><b>Evaluate</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation SCRIPT_EVALUATOR___EVALUATE__CLASS_MAP = eINSTANCE.getScriptEvaluator__Evaluate__Class_Map();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.base.impl.GroovyEvaluatorImpl <em>Groovy Evaluator</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.GroovyEvaluatorImpl
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getGroovyEvaluator()
		 * @generated
		 */
		EClass GROOVY_EVALUATOR = eINSTANCE.getGroovyEvaluator();

		/**
		 * The meta object literal for the '<em><b>Evaluate</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation GROOVY_EVALUATOR___EVALUATE__CLASS_MAP = eINSTANCE.getGroovyEvaluator__Evaluate__Class_Map();

		/**
		 * The meta object literal for the '<em>Instant</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see java.time.Instant
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getInstant()
		 * @generated
		 */
		EDataType INSTANT = eINSTANCE.getInstant();

		/**
		 * The meta object literal for the '<em>Duration</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see java.time.Duration
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getDuration()
		 * @generated
		 */
		EDataType DURATION = eINSTANCE.getDuration();

		/**
		 * The meta object literal for the '<em>Class</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see java.lang.Class
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getClass_()
		 * @generated
		 */
		EDataType CLASS = eINSTANCE.getClass_();

		/**
		 * The meta object literal for the '<em>Map</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see java.util.Map
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getMap()
		 * @generated
		 */
		EDataType MAP = eINSTANCE.getMap();

		/**
		 * The meta object literal for the '<em>Object</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see java.lang.Object
		 * @see org.nasdanika.sdk.runtime.models.core.base.impl.BasePackageImpl#getObject()
		 * @generated
		 */
		EDataType OBJECT = eINSTANCE.getObject();

	}

} //BasePackage
