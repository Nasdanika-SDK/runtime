/**
 */
package org.nasdanika.sdk.runtime.models.core.example;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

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
 * Examples: an input, the output expected for it, and why.
 * 
 * Examples are everywhere, on tools, operations, mappings, prompts and viewpoints, so they are a
 * nano-model in core rather than a part of each model that has them. The package is "example",
 * singular, as the other nano-models are named.
 * 
 * Three uses of the same data:
 *   - Teaching. Examples become a few-shot prompt, or a section of documentation.
 *   - Conformance. An input and its expected output is a test case, so a published set of
 *     examples is a conformance suite for whatever it describes.
 *   - Mocking. Replaying the outputs runs a loop offline, with no provider.
 * 
 * And they break loudly: where the thing exemplified has a schema, the input of an example
 * conforms to it, so changing the schema invalidates the examples written against the old shape.
 * <!-- end-model-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.example.ExampleFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/GenModel modelDirectory='/org.nasdanika.sdk.runtime.models.core/src-gen' featureDelegation='Dynamic' rootExtendsClass='org.eclipse.emf.internal.cdo.CDOObjectImpl' complianceLevel='25' suppressGenModelAnnotations='false' copyrightFields='false' operationReflection='true' importOrganizing='true' basePackage='org.nasdanika.sdk.runtime.models.core'"
 * @generated
 */
public interface ExamplePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "example";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "https://runtime.sdk.nasdanika.org/models/core/example";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "org.nasdanika.sdk.runtime.models.core.example";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ExamplePackage eINSTANCE = org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl.init();

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.example.Exemplified <em>Exemplified</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.example.Exemplified
	 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getExemplified()
	 * @generated
	 */
	int EXEMPLIFIED = 0;

	/**
	 * The feature id for the '<em><b>Examples</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXEMPLIFIED__EXAMPLES = 0;

	/**
	 * The number of structural features of the '<em>Exemplified</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXEMPLIFIED_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Exemplified</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXEMPLIFIED_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.example.impl.AbstractExampleImpl <em>Abstract Example</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.example.impl.AbstractExampleImpl
	 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getAbstractExample()
	 * @generated
	 */
	int ABSTRACT_EXAMPLE = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE__ID = BasePackage.MODEL_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE__DOCUMENTATION = BasePackage.MODEL_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE__DOCUMENTS = BasePackage.MODEL_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE__MARKERS = BasePackage.MODEL_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE__ICON = BasePackage.MODEL_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE__URIS = BasePackage.MODEL_ELEMENT__URIS;

	/**
	 * The number of structural features of the '<em>Abstract Example</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE_FEATURE_COUNT = BasePackage.MODEL_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.MODEL_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE___GET_REFERRERS__EREFERENCE = BasePackage.MODEL_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE___GET_DOCUMENTATION_TEXT = BasePackage.MODEL_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE___SET_DOCUMENTATION__STRING = BasePackage.MODEL_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Abstract Example</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ABSTRACT_EXAMPLE_OPERATION_COUNT = BasePackage.MODEL_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleImpl <em>Example</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExampleImpl
	 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getExample()
	 * @generated
	 */
	int EXAMPLE = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE__ID = ABSTRACT_EXAMPLE__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE__DOCUMENTATION = ABSTRACT_EXAMPLE__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE__DOCUMENTS = ABSTRACT_EXAMPLE__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE__MARKERS = ABSTRACT_EXAMPLE__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE__ICON = ABSTRACT_EXAMPLE__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE__URIS = ABSTRACT_EXAMPLE__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE__NAME = ABSTRACT_EXAMPLE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Input</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE__INPUT = ABSTRACT_EXAMPLE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Output</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE__OUTPUT = ABSTRACT_EXAMPLE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Rationale</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE__RATIONALE = ABSTRACT_EXAMPLE_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Negative</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE__NEGATIVE = ABSTRACT_EXAMPLE_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Example</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_FEATURE_COUNT = ABSTRACT_EXAMPLE_FEATURE_COUNT + 5;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_EXAMPLE___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE___GET_REFERRERS__EREFERENCE = ABSTRACT_EXAMPLE___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE___GET_DOCUMENTATION_TEXT = ABSTRACT_EXAMPLE___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE___SET_DOCUMENTATION__STRING = ABSTRACT_EXAMPLE___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Example</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_OPERATION_COUNT = ABSTRACT_EXAMPLE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.example.impl.PayloadImpl <em>Payload</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.example.impl.PayloadImpl
	 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getPayload()
	 * @generated
	 */
	int PAYLOAD = 3;

	/**
	 * The feature id for the '<em><b>Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__TEXT = 0;

	/**
	 * The feature id for the '<em><b>Location</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__LOCATION = 1;

	/**
	 * The feature id for the '<em><b>Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD__FORMAT = 2;

	/**
	 * The number of structural features of the '<em>Payload</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Payload</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PAYLOAD_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleReferenceImpl <em>Reference</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExampleReferenceImpl
	 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getExampleReference()
	 * @generated
	 */
	int EXAMPLE_REFERENCE = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE__ID = ABSTRACT_EXAMPLE__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE__DOCUMENTATION = ABSTRACT_EXAMPLE__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE__DOCUMENTS = ABSTRACT_EXAMPLE__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE__MARKERS = ABSTRACT_EXAMPLE__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE__ICON = ABSTRACT_EXAMPLE__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE__URIS = ABSTRACT_EXAMPLE__URIS;

	/**
	 * The feature id for the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE__TARGET = ABSTRACT_EXAMPLE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE_FEATURE_COUNT = ABSTRACT_EXAMPLE_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE___COLLECT__OBJECT_EREFERENCE_ELIST = ABSTRACT_EXAMPLE___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE___GET_REFERRERS__EREFERENCE = ABSTRACT_EXAMPLE___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE___GET_DOCUMENTATION_TEXT = ABSTRACT_EXAMPLE___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE___SET_DOCUMENTATION__STRING = ABSTRACT_EXAMPLE___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Reference</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_REFERENCE_OPERATION_COUNT = ABSTRACT_EXAMPLE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleCatalogImpl <em>Catalog</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExampleCatalogImpl
	 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getExampleCatalog()
	 * @generated
	 */
	int EXAMPLE_CATALOG = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG__ID = BasePackage.NAMED_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG__DOCUMENTATION = BasePackage.NAMED_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Documents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG__DOCUMENTS = BasePackage.NAMED_ELEMENT__DOCUMENTS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG__MARKERS = BasePackage.NAMED_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG__ICON = BasePackage.NAMED_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG__URIS = BasePackage.NAMED_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG__NAME = BasePackage.NAMED_ELEMENT__NAME;

	/**
	 * The feature id for the '<em><b>Examples</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG__EXAMPLES = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Catalogs</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG__CATALOGS = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG_FEATURE_COUNT = BasePackage.NAMED_ELEMENT_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG___COLLECT__OBJECT_EREFERENCE_ELIST = BasePackage.NAMED_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG___GET_REFERRERS__EREFERENCE = BasePackage.NAMED_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The operation id for the '<em>Get Documentation Text</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG___GET_DOCUMENTATION_TEXT = BasePackage.NAMED_ELEMENT___GET_DOCUMENTATION_TEXT;

	/**
	 * The operation id for the '<em>Set Documentation</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG___SET_DOCUMENTATION__STRING = BasePackage.NAMED_ELEMENT___SET_DOCUMENTATION__STRING;

	/**
	 * The number of operations of the '<em>Catalog</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXAMPLE_CATALOG_OPERATION_COUNT = BasePackage.NAMED_ELEMENT_OPERATION_COUNT + 0;


	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.example.Exemplified <em>Exemplified</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Exemplified</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Exemplified
	 * @generated
	 */
	EClass getExemplified();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.example.Exemplified#getExamples <em>Examples</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Examples</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Exemplified#getExamples()
	 * @see #getExemplified()
	 * @generated
	 */
	EReference getExemplified_Examples();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.example.AbstractExample <em>Abstract Example</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Abstract Example</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.AbstractExample
	 * @generated
	 */
	EClass getAbstractExample();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.example.Example <em>Example</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Example</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Example
	 * @generated
	 */
	EClass getExample();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.example.Example#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Example#getName()
	 * @see #getExample()
	 * @generated
	 */
	EAttribute getExample_Name();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.example.Example#getInput <em>Input</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Input</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Example#getInput()
	 * @see #getExample()
	 * @generated
	 */
	EReference getExample_Input();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.example.Example#getOutput <em>Output</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Output</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Example#getOutput()
	 * @see #getExample()
	 * @generated
	 */
	EReference getExample_Output();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.example.Example#getRationale <em>Rationale</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Rationale</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Example#getRationale()
	 * @see #getExample()
	 * @generated
	 */
	EAttribute getExample_Rationale();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.example.Example#isNegative <em>Negative</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Negative</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Example#isNegative()
	 * @see #getExample()
	 * @generated
	 */
	EAttribute getExample_Negative();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.example.Payload <em>Payload</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Payload</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Payload
	 * @generated
	 */
	EClass getPayload();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.example.Payload#getText <em>Text</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Text</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Payload#getText()
	 * @see #getPayload()
	 * @generated
	 */
	EAttribute getPayload_Text();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.example.Payload#getLocation <em>Location</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Location</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Payload#getLocation()
	 * @see #getPayload()
	 * @generated
	 */
	EAttribute getPayload_Location();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.example.Payload#getFormat <em>Format</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Format</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.Payload#getFormat()
	 * @see #getPayload()
	 * @generated
	 */
	EAttribute getPayload_Format();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.example.ExampleReference <em>Reference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Reference</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExampleReference
	 * @generated
	 */
	EClass getExampleReference();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.example.ExampleReference#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Target</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExampleReference#getTarget()
	 * @see #getExampleReference()
	 * @generated
	 */
	EReference getExampleReference_Target();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.example.ExampleCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Catalog</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExampleCatalog
	 * @generated
	 */
	EClass getExampleCatalog();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.example.ExampleCatalog#getExamples <em>Examples</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Examples</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExampleCatalog#getExamples()
	 * @see #getExampleCatalog()
	 * @generated
	 */
	EReference getExampleCatalog_Examples();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.example.ExampleCatalog#getCatalogs <em>Catalogs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Catalogs</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.example.ExampleCatalog#getCatalogs()
	 * @see #getExampleCatalog()
	 * @generated
	 */
	EReference getExampleCatalog_Catalogs();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ExampleFactory getExampleFactory();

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
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.example.Exemplified <em>Exemplified</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.example.Exemplified
		 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getExemplified()
		 * @generated
		 */
		EClass EXEMPLIFIED = eINSTANCE.getExemplified();

		/**
		 * The meta object literal for the '<em><b>Examples</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EXEMPLIFIED__EXAMPLES = eINSTANCE.getExemplified_Examples();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.example.impl.AbstractExampleImpl <em>Abstract Example</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.example.impl.AbstractExampleImpl
		 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getAbstractExample()
		 * @generated
		 */
		EClass ABSTRACT_EXAMPLE = eINSTANCE.getAbstractExample();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleImpl <em>Example</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExampleImpl
		 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getExample()
		 * @generated
		 */
		EClass EXAMPLE = eINSTANCE.getExample();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EXAMPLE__NAME = eINSTANCE.getExample_Name();

		/**
		 * The meta object literal for the '<em><b>Input</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EXAMPLE__INPUT = eINSTANCE.getExample_Input();

		/**
		 * The meta object literal for the '<em><b>Output</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EXAMPLE__OUTPUT = eINSTANCE.getExample_Output();

		/**
		 * The meta object literal for the '<em><b>Rationale</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EXAMPLE__RATIONALE = eINSTANCE.getExample_Rationale();

		/**
		 * The meta object literal for the '<em><b>Negative</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EXAMPLE__NEGATIVE = eINSTANCE.getExample_Negative();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.example.impl.PayloadImpl <em>Payload</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.example.impl.PayloadImpl
		 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getPayload()
		 * @generated
		 */
		EClass PAYLOAD = eINSTANCE.getPayload();

		/**
		 * The meta object literal for the '<em><b>Text</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAYLOAD__TEXT = eINSTANCE.getPayload_Text();

		/**
		 * The meta object literal for the '<em><b>Location</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAYLOAD__LOCATION = eINSTANCE.getPayload_Location();

		/**
		 * The meta object literal for the '<em><b>Format</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PAYLOAD__FORMAT = eINSTANCE.getPayload_Format();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleReferenceImpl <em>Reference</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExampleReferenceImpl
		 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getExampleReference()
		 * @generated
		 */
		EClass EXAMPLE_REFERENCE = eINSTANCE.getExampleReference();

		/**
		 * The meta object literal for the '<em><b>Target</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EXAMPLE_REFERENCE__TARGET = eINSTANCE.getExampleReference_Target();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleCatalogImpl <em>Catalog</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExampleCatalogImpl
		 * @see org.nasdanika.sdk.runtime.models.core.example.impl.ExamplePackageImpl#getExampleCatalog()
		 * @generated
		 */
		EClass EXAMPLE_CATALOG = eINSTANCE.getExampleCatalog();

		/**
		 * The meta object literal for the '<em><b>Examples</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EXAMPLE_CATALOG__EXAMPLES = eINSTANCE.getExampleCatalog_Examples();

		/**
		 * The meta object literal for the '<em><b>Catalogs</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EXAMPLE_CATALOG__CATALOGS = eINSTANCE.getExampleCatalog_Catalogs();

	}

} //ExamplePackage
