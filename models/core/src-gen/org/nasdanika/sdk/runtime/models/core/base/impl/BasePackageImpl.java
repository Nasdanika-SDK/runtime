/**
 */
package org.nasdanika.sdk.runtime.models.core.base.impl;

import java.time.Duration;
import java.time.Instant;

import java.util.Map;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.ETypeParameter;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.base.AbstractDocument;
import org.nasdanika.sdk.runtime.models.core.base.Attributed;
import org.nasdanika.sdk.runtime.models.core.base.BaseFactory;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.base.DocumentCatalog;
import org.nasdanika.sdk.runtime.models.core.base.DocumentReference;
import org.nasdanika.sdk.runtime.models.core.base.Documented;
import org.nasdanika.sdk.runtime.models.core.base.Evaluator;
import org.nasdanika.sdk.runtime.models.core.base.ExpressionEvaluator;
import org.nasdanika.sdk.runtime.models.core.base.GitMarker;
import org.nasdanika.sdk.runtime.models.core.base.GroovyEvaluator;
import org.nasdanika.sdk.runtime.models.core.base.Marked;
import org.nasdanika.sdk.runtime.models.core.base.Marker;
import org.nasdanika.sdk.runtime.models.core.base.ModelElement;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.base.NamedElement;
import org.nasdanika.sdk.runtime.models.core.base.Referrable;
import org.nasdanika.sdk.runtime.models.core.base.ScriptEvaluator;
import org.nasdanika.sdk.runtime.models.core.base.SourceEvaluator;
import org.nasdanika.sdk.runtime.models.core.base.SpelEvaluator;
import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;
import org.nasdanika.sdk.runtime.models.core.base.TextDocument;
import org.nasdanika.sdk.runtime.models.core.base.XPathEvaluator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class BasePackageImpl extends EPackageImpl implements BasePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass referrableEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass stringIdentityEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass stringToStringMapEntryEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass attributedEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass markerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass gitMarkerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass markedEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass namedEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractDocumentEClass = null;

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
	private EClass documentReferenceEClass = null;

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
	private EClass documentedEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass modelElementEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass namedElementEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass evaluatorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass sourceEvaluatorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass expressionEvaluatorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass spelEvaluatorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass xPathEvaluatorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass scriptEvaluatorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass groovyEvaluatorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EDataType instantEDataType = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EDataType durationEDataType = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EDataType classEDataType = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EDataType mapEDataType = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EDataType objectEDataType = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private BasePackageImpl() {
		super(eNS_URI, BaseFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link BasePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static BasePackage init() {
		if (isInited) return (BasePackage)EPackage.Registry.INSTANCE.getEPackage(BasePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredBasePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		BasePackageImpl theBasePackage = registeredBasePackage instanceof BasePackageImpl ? (BasePackageImpl)registeredBasePackage : new BasePackageImpl();

		isInited = true;

		// Initialize simple dependencies
		EcorePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theBasePackage.createPackageContents();

		// Initialize created meta-data
		theBasePackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theBasePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(BasePackage.eNS_URI, theBasePackage);
		return theBasePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getReferrable() {
		return referrableEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getReferrable__Collect__Object_EReference_EList() {
		return referrableEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getReferrable__GetReferrers__EReference() {
		return referrableEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getStringIdentity() {
		return stringIdentityEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getStringIdentity_Id() {
		return (EAttribute)stringIdentityEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getStringToStringMapEntry() {
		return stringToStringMapEntryEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getStringToStringMapEntry_Key() {
		return (EAttribute)stringToStringMapEntryEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getStringToStringMapEntry_Value() {
		return (EAttribute)stringToStringMapEntryEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAttributed() {
		return attributedEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAttributed_Attributes() {
		return (EReference)attributedEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getMarker() {
		return markerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getMarker_Location() {
		return (EAttribute)markerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getMarker_Position() {
		return (EAttribute)markerEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getMarker_Comment() {
		return (EAttribute)markerEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getMarker_Date() {
		return (EAttribute)markerEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getMarker_Feature() {
		return (EAttribute)markerEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getMarker_Digest() {
		return (EAttribute)markerEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getMarker_Children() {
		return (EReference)markerEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getGitMarker() {
		return gitMarkerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getGitMarker_Path() {
		return (EAttribute)gitMarkerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getGitMarker_Remotes() {
		return (EReference)gitMarkerEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getGitMarker_Branch() {
		return (EAttribute)gitMarkerEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getGitMarker_Head() {
		return (EAttribute)gitMarkerEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getGitMarker_HeadRefs() {
		return (EAttribute)gitMarkerEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getMarked() {
		return markedEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getMarked_Markers() {
		return (EReference)markedEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getNamed() {
		return namedEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getNamed_Name() {
		return (EAttribute)namedEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractDocument() {
		return abstractDocumentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAbstractDocument_Summary() {
		return (EAttribute)abstractDocumentEClass.getEStructuralFeatures().get(0);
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
	public EAttribute getTextDocument_Content() {
		return (EAttribute)textDocumentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTextDocument_ContentRef() {
		return (EAttribute)textDocumentEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTextDocument_Format() {
		return (EAttribute)textDocumentEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTextDocument__GetText() {
		return textDocumentEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getTextDocument__GetTextFormat() {
		return textDocumentEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDocumentReference() {
		return documentReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDocumentReference_Target() {
		return (EReference)documentReferenceEClass.getEStructuralFeatures().get(0);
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
	public EClass getDocumented() {
		return documentedEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDocumented_Documentation() {
		return (EReference)documentedEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDocumented_Documents() {
		return (EReference)documentedEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getDocumented__GetDocumentationText() {
		return documentedEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getDocumented__SetDocumentation__String() {
		return documentedEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getModelElement() {
		return modelElementEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getModelElement_Icon() {
		return (EAttribute)modelElementEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getModelElement_Uris() {
		return (EAttribute)modelElementEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getNamedElement() {
		return namedElementEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getEvaluator() {
		return evaluatorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getEvaluator__Evaluate__Class_Map() {
		return evaluatorEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getEvaluator__Evaluate__Class() {
		return evaluatorEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getEvaluator__Evaluate__Map() {
		return evaluatorEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getEvaluator__Evaluate() {
		return evaluatorEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSourceEvaluator() {
		return sourceEvaluatorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSourceEvaluator_Script() {
		return (EAttribute)sourceEvaluatorEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSourceEvaluator_ScriptRef() {
		return (EAttribute)sourceEvaluatorEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getExpressionEvaluator() {
		return expressionEvaluatorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getExpressionEvaluator_Expression() {
		return (EAttribute)expressionEvaluatorEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSpelEvaluator() {
		return spelEvaluatorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getSpelEvaluator__Evaluate__Class_Map() {
		return spelEvaluatorEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getXPathEvaluator() {
		return xPathEvaluatorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getXPathEvaluator__Evaluate__Class_Map() {
		return xPathEvaluatorEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getScriptEvaluator() {
		return scriptEvaluatorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getScriptEvaluator_Language() {
		return (EAttribute)scriptEvaluatorEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getScriptEvaluator__Evaluate__Class_Map() {
		return scriptEvaluatorEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getGroovyEvaluator() {
		return groovyEvaluatorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EOperation getGroovyEvaluator__Evaluate__Class_Map() {
		return groovyEvaluatorEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EDataType getInstant() {
		return instantEDataType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EDataType getDuration() {
		return durationEDataType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EDataType getClass_() {
		return classEDataType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EDataType getMap() {
		return mapEDataType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EDataType getObject() {
		return objectEDataType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BaseFactory getBaseFactory() {
		return (BaseFactory)getEFactoryInstance();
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
		referrableEClass = createEClass(REFERRABLE);
		createEOperation(referrableEClass, REFERRABLE___COLLECT__OBJECT_EREFERENCE_ELIST);
		createEOperation(referrableEClass, REFERRABLE___GET_REFERRERS__EREFERENCE);

		stringIdentityEClass = createEClass(STRING_IDENTITY);
		createEAttribute(stringIdentityEClass, STRING_IDENTITY__ID);

		stringToStringMapEntryEClass = createEClass(STRING_TO_STRING_MAP_ENTRY);
		createEAttribute(stringToStringMapEntryEClass, STRING_TO_STRING_MAP_ENTRY__KEY);
		createEAttribute(stringToStringMapEntryEClass, STRING_TO_STRING_MAP_ENTRY__VALUE);

		attributedEClass = createEClass(ATTRIBUTED);
		createEReference(attributedEClass, ATTRIBUTED__ATTRIBUTES);

		markerEClass = createEClass(MARKER);
		createEAttribute(markerEClass, MARKER__LOCATION);
		createEAttribute(markerEClass, MARKER__POSITION);
		createEAttribute(markerEClass, MARKER__COMMENT);
		createEAttribute(markerEClass, MARKER__DATE);
		createEAttribute(markerEClass, MARKER__FEATURE);
		createEAttribute(markerEClass, MARKER__DIGEST);
		createEReference(markerEClass, MARKER__CHILDREN);

		gitMarkerEClass = createEClass(GIT_MARKER);
		createEAttribute(gitMarkerEClass, GIT_MARKER__PATH);
		createEReference(gitMarkerEClass, GIT_MARKER__REMOTES);
		createEAttribute(gitMarkerEClass, GIT_MARKER__BRANCH);
		createEAttribute(gitMarkerEClass, GIT_MARKER__HEAD);
		createEAttribute(gitMarkerEClass, GIT_MARKER__HEAD_REFS);

		markedEClass = createEClass(MARKED);
		createEReference(markedEClass, MARKED__MARKERS);

		namedEClass = createEClass(NAMED);
		createEAttribute(namedEClass, NAMED__NAME);

		abstractDocumentEClass = createEClass(ABSTRACT_DOCUMENT);
		createEAttribute(abstractDocumentEClass, ABSTRACT_DOCUMENT__SUMMARY);

		textDocumentEClass = createEClass(TEXT_DOCUMENT);
		createEAttribute(textDocumentEClass, TEXT_DOCUMENT__CONTENT);
		createEAttribute(textDocumentEClass, TEXT_DOCUMENT__CONTENT_REF);
		createEAttribute(textDocumentEClass, TEXT_DOCUMENT__FORMAT);
		createEOperation(textDocumentEClass, TEXT_DOCUMENT___GET_TEXT);
		createEOperation(textDocumentEClass, TEXT_DOCUMENT___GET_TEXT_FORMAT);

		documentReferenceEClass = createEClass(DOCUMENT_REFERENCE);
		createEReference(documentReferenceEClass, DOCUMENT_REFERENCE__TARGET);

		documentCatalogEClass = createEClass(DOCUMENT_CATALOG);

		documentedEClass = createEClass(DOCUMENTED);
		createEReference(documentedEClass, DOCUMENTED__DOCUMENTATION);
		createEReference(documentedEClass, DOCUMENTED__DOCUMENTS);
		createEOperation(documentedEClass, DOCUMENTED___GET_DOCUMENTATION_TEXT);
		createEOperation(documentedEClass, DOCUMENTED___SET_DOCUMENTATION__STRING);

		modelElementEClass = createEClass(MODEL_ELEMENT);
		createEAttribute(modelElementEClass, MODEL_ELEMENT__ICON);
		createEAttribute(modelElementEClass, MODEL_ELEMENT__URIS);

		namedElementEClass = createEClass(NAMED_ELEMENT);

		evaluatorEClass = createEClass(EVALUATOR);
		createEOperation(evaluatorEClass, EVALUATOR___EVALUATE__CLASS_MAP);
		createEOperation(evaluatorEClass, EVALUATOR___EVALUATE__CLASS);
		createEOperation(evaluatorEClass, EVALUATOR___EVALUATE__MAP);
		createEOperation(evaluatorEClass, EVALUATOR___EVALUATE);

		sourceEvaluatorEClass = createEClass(SOURCE_EVALUATOR);
		createEAttribute(sourceEvaluatorEClass, SOURCE_EVALUATOR__SCRIPT);
		createEAttribute(sourceEvaluatorEClass, SOURCE_EVALUATOR__SCRIPT_REF);

		expressionEvaluatorEClass = createEClass(EXPRESSION_EVALUATOR);
		createEAttribute(expressionEvaluatorEClass, EXPRESSION_EVALUATOR__EXPRESSION);

		spelEvaluatorEClass = createEClass(SPEL_EVALUATOR);
		createEOperation(spelEvaluatorEClass, SPEL_EVALUATOR___EVALUATE__CLASS_MAP);

		xPathEvaluatorEClass = createEClass(XPATH_EVALUATOR);
		createEOperation(xPathEvaluatorEClass, XPATH_EVALUATOR___EVALUATE__CLASS_MAP);

		scriptEvaluatorEClass = createEClass(SCRIPT_EVALUATOR);
		createEAttribute(scriptEvaluatorEClass, SCRIPT_EVALUATOR__LANGUAGE);
		createEOperation(scriptEvaluatorEClass, SCRIPT_EVALUATOR___EVALUATE__CLASS_MAP);

		groovyEvaluatorEClass = createEClass(GROOVY_EVALUATOR);
		createEOperation(groovyEvaluatorEClass, GROOVY_EVALUATOR___EVALUATE__CLASS_MAP);

		// Create data types
		instantEDataType = createEDataType(INSTANT);
		durationEDataType = createEDataType(DURATION);
		classEDataType = createEDataType(CLASS);
		mapEDataType = createEDataType(MAP);
		objectEDataType = createEDataType(OBJECT);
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
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);

		// Create type parameters
		addETypeParameter(classEDataType, "T");
		addETypeParameter(mapEDataType, "K");
		addETypeParameter(mapEDataType, "V");

		// Set bounds for type parameters

		// Add supertypes to classes
		stringIdentityEClass.getESuperTypes().add(this.getReferrable());
		gitMarkerEClass.getESuperTypes().add(this.getMarker());
		abstractDocumentEClass.getESuperTypes().add(this.getStringIdentity());
		abstractDocumentEClass.getESuperTypes().add(this.getNamed());
		abstractDocumentEClass.getESuperTypes().add(this.getMarked());
		textDocumentEClass.getESuperTypes().add(this.getAbstractDocument());
		documentReferenceEClass.getESuperTypes().add(this.getAbstractDocument());
		documentCatalogEClass.getESuperTypes().add(this.getAbstractDocument());
		documentCatalogEClass.getESuperTypes().add(this.getDocumented());
		modelElementEClass.getESuperTypes().add(this.getStringIdentity());
		modelElementEClass.getESuperTypes().add(this.getDocumented());
		modelElementEClass.getESuperTypes().add(this.getMarked());
		namedElementEClass.getESuperTypes().add(this.getModelElement());
		namedElementEClass.getESuperTypes().add(this.getNamed());
		evaluatorEClass.getESuperTypes().add(this.getDocumented());
		evaluatorEClass.getESuperTypes().add(this.getMarked());
		sourceEvaluatorEClass.getESuperTypes().add(this.getEvaluator());
		expressionEvaluatorEClass.getESuperTypes().add(this.getEvaluator());
		spelEvaluatorEClass.getESuperTypes().add(this.getExpressionEvaluator());
		xPathEvaluatorEClass.getESuperTypes().add(this.getExpressionEvaluator());
		scriptEvaluatorEClass.getESuperTypes().add(this.getSourceEvaluator());
		groovyEvaluatorEClass.getESuperTypes().add(this.getSourceEvaluator());

		// Initialize classes, features, and operations; add parameters
		initEClass(referrableEClass, Referrable.class, "Referrable", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		EOperation op = initEOperation(getReferrable__Collect__Object_EReference_EList(), null, "collect", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, this.getObject(), "source", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, theEcorePackage.getEReference(), "eReference", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, theEcorePackage.getEObject(), "accumulator", 0, -1, !IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getReferrable__GetReferrers__EReference(), theEcorePackage.getEObject(), "getReferrers", 0, -1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, theEcorePackage.getEReference(), "eReference", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(stringIdentityEClass, StringIdentity.class, "StringIdentity", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getStringIdentity_Id(), theEcorePackage.getEString(), "id", null, 0, 1, StringIdentity.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(stringToStringMapEntryEClass, Map.Entry.class, "StringToStringMapEntry", !IS_ABSTRACT, !IS_INTERFACE, !IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getStringToStringMapEntry_Key(), theEcorePackage.getEString(), "key", null, 0, 1, Map.Entry.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getStringToStringMapEntry_Value(), theEcorePackage.getEString(), "value", null, 0, 1, Map.Entry.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(attributedEClass, Attributed.class, "Attributed", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAttributed_Attributes(), this.getStringToStringMapEntry(), null, "attributes", null, 0, -1, Attributed.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(markerEClass, Marker.class, "Marker", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getMarker_Location(), theEcorePackage.getEString(), "location", null, 0, 1, Marker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMarker_Position(), theEcorePackage.getEString(), "position", null, 0, 1, Marker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMarker_Comment(), theEcorePackage.getEString(), "comment", null, 0, 1, Marker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMarker_Date(), theEcorePackage.getEDate(), "date", null, 0, 1, Marker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMarker_Feature(), theEcorePackage.getEString(), "feature", null, 0, 1, Marker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMarker_Digest(), theEcorePackage.getEString(), "digest", null, 0, 1, Marker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMarker_Children(), this.getMarker(), null, "children", null, 0, -1, Marker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(gitMarkerEClass, GitMarker.class, "GitMarker", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getGitMarker_Path(), theEcorePackage.getEString(), "path", null, 0, 1, GitMarker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getGitMarker_Remotes(), this.getStringToStringMapEntry(), null, "remotes", null, 0, -1, GitMarker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getGitMarker_Branch(), theEcorePackage.getEString(), "branch", null, 0, 1, GitMarker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getGitMarker_Head(), theEcorePackage.getEString(), "head", null, 0, 1, GitMarker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getGitMarker_HeadRefs(), theEcorePackage.getEString(), "headRefs", null, 0, -1, GitMarker.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(markedEClass, Marked.class, "Marked", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getMarked_Markers(), this.getMarker(), null, "markers", null, 0, -1, Marked.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(namedEClass, Named.class, "Named", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getNamed_Name(), theEcorePackage.getEString(), "name", null, 0, 1, Named.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(abstractDocumentEClass, AbstractDocument.class, "AbstractDocument", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAbstractDocument_Summary(), theEcorePackage.getEString(), "summary", null, 0, 1, AbstractDocument.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(textDocumentEClass, TextDocument.class, "TextDocument", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTextDocument_Content(), theEcorePackage.getEString(), "content", null, 0, 1, TextDocument.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTextDocument_ContentRef(), theEcorePackage.getEString(), "contentRef", null, 0, 1, TextDocument.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTextDocument_Format(), theEcorePackage.getEString(), "format", null, 0, 1, TextDocument.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getTextDocument__GetText(), theEcorePackage.getEString(), "getText", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getTextDocument__GetTextFormat(), theEcorePackage.getEString(), "getTextFormat", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(documentReferenceEClass, DocumentReference.class, "DocumentReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getDocumentReference_Target(), this.getAbstractDocument(), null, "target", null, 0, 1, DocumentReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(documentCatalogEClass, DocumentCatalog.class, "DocumentCatalog", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(documentedEClass, Documented.class, "Documented", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getDocumented_Documentation(), this.getAbstractDocument(), null, "documentation", null, 0, 1, Documented.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getDocumented_Documents(), this.getAbstractDocument(), null, "documents", null, 0, -1, Documented.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getDocumented__GetDocumentationText(), theEcorePackage.getEString(), "getDocumentationText", 0, 1, !IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getDocumented__SetDocumentation__String(), null, "setDocumentation", 0, 1, !IS_UNIQUE, IS_ORDERED);
		addEParameter(op, theEcorePackage.getEString(), "text", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(modelElementEClass, ModelElement.class, "ModelElement", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getModelElement_Icon(), theEcorePackage.getEString(), "icon", null, 0, 1, ModelElement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getModelElement_Uris(), theEcorePackage.getEString(), "uris", null, 0, -1, ModelElement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(namedElementEClass, NamedElement.class, "NamedElement", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(evaluatorEClass, Evaluator.class, "Evaluator", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		op = initEOperation(getEvaluator__Evaluate__Class_Map(), null, "evaluate", 0, 1, !IS_UNIQUE, IS_ORDERED);
		ETypeParameter t1 = addETypeParameter(op, "T");
		EGenericType g1 = createEGenericType(this.getClass_());
		EGenericType g2 = createEGenericType(t1);
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "resultType", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(this.getMap());
		g2 = createEGenericType(theEcorePackage.getEString());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(this.getObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "bindings", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(t1);
		initEOperation(op, g1);

		op = initEOperation(getEvaluator__Evaluate__Class(), null, "evaluate", 0, 1, !IS_UNIQUE, IS_ORDERED);
		t1 = addETypeParameter(op, "T");
		g1 = createEGenericType(this.getClass_());
		g2 = createEGenericType(t1);
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "resultType", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(t1);
		initEOperation(op, g1);

		op = initEOperation(getEvaluator__Evaluate__Map(), this.getObject(), "evaluate", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(this.getMap());
		g2 = createEGenericType(theEcorePackage.getEString());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(this.getObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "bindings", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEOperation(getEvaluator__Evaluate(), this.getObject(), "evaluate", 0, 1, !IS_UNIQUE, IS_ORDERED);

		initEClass(sourceEvaluatorEClass, SourceEvaluator.class, "SourceEvaluator", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSourceEvaluator_Script(), theEcorePackage.getEString(), "script", null, 0, 1, SourceEvaluator.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSourceEvaluator_ScriptRef(), theEcorePackage.getEString(), "scriptRef", null, 0, 1, SourceEvaluator.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(expressionEvaluatorEClass, ExpressionEvaluator.class, "ExpressionEvaluator", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getExpressionEvaluator_Expression(), theEcorePackage.getEString(), "expression", null, 0, 1, ExpressionEvaluator.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(spelEvaluatorEClass, SpelEvaluator.class, "SpelEvaluator", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		op = initEOperation(getSpelEvaluator__Evaluate__Class_Map(), null, "evaluate", 0, 1, !IS_UNIQUE, IS_ORDERED);
		t1 = addETypeParameter(op, "T");
		g1 = createEGenericType(this.getClass_());
		g2 = createEGenericType(t1);
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "resultType", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(this.getMap());
		g2 = createEGenericType(theEcorePackage.getEString());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(this.getObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "bindings", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(t1);
		initEOperation(op, g1);

		initEClass(xPathEvaluatorEClass, XPathEvaluator.class, "XPathEvaluator", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		op = initEOperation(getXPathEvaluator__Evaluate__Class_Map(), null, "evaluate", 0, 1, !IS_UNIQUE, IS_ORDERED);
		t1 = addETypeParameter(op, "T");
		g1 = createEGenericType(this.getClass_());
		g2 = createEGenericType(t1);
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "resultType", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(this.getMap());
		g2 = createEGenericType(theEcorePackage.getEString());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(this.getObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "bindings", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(t1);
		initEOperation(op, g1);

		initEClass(scriptEvaluatorEClass, ScriptEvaluator.class, "ScriptEvaluator", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getScriptEvaluator_Language(), theEcorePackage.getEString(), "language", null, 0, 1, ScriptEvaluator.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getScriptEvaluator__Evaluate__Class_Map(), null, "evaluate", 0, 1, !IS_UNIQUE, IS_ORDERED);
		t1 = addETypeParameter(op, "T");
		g1 = createEGenericType(this.getClass_());
		g2 = createEGenericType(t1);
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "resultType", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(this.getMap());
		g2 = createEGenericType(theEcorePackage.getEString());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(this.getObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "bindings", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(t1);
		initEOperation(op, g1);

		initEClass(groovyEvaluatorEClass, GroovyEvaluator.class, "GroovyEvaluator", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		op = initEOperation(getGroovyEvaluator__Evaluate__Class_Map(), null, "evaluate", 0, 1, !IS_UNIQUE, IS_ORDERED);
		t1 = addETypeParameter(op, "T");
		g1 = createEGenericType(this.getClass_());
		g2 = createEGenericType(t1);
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "resultType", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(this.getMap());
		g2 = createEGenericType(theEcorePackage.getEString());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(this.getObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "bindings", 0, 1, !IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(t1);
		initEOperation(op, g1);

		// Initialize data types
		initEDataType(instantEDataType, Instant.class, "Instant", IS_SERIALIZABLE, !IS_GENERATED_INSTANCE_CLASS);
		initEDataType(durationEDataType, Duration.class, "Duration", IS_SERIALIZABLE, !IS_GENERATED_INSTANCE_CLASS);
		initEDataType(classEDataType, Class.class, "Class", IS_SERIALIZABLE, !IS_GENERATED_INSTANCE_CLASS);
		initEDataType(mapEDataType, Map.class, "Map", IS_SERIALIZABLE, !IS_GENERATED_INSTANCE_CLASS);
		initEDataType(objectEDataType, Object.class, "Object", IS_SERIALIZABLE, !IS_GENERATED_INSTANCE_CLASS);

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
			   "documentation", "What every other model is built on: elements that are identified, named and documented, that can\nbe found by what refers to them, and that know where they came from.\n\nA class of a model extends NamedElement, or ModelElement if it has no name. The pieces they are\nmade of, such as Marked and Attributed, can be taken separately.\n\nTextDocument and DocumentCatalog are abstract here. The ones to create are in the core model,\nwhich is built on all the others and knows about owners, time and access. So there is one text\nand one catalog, and not one in each model that adds something to them.",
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
		  (getReferrable__Collect__Object_EReference_EList(),
		   source,
		   new String[] {
			   "body", "boolean _isInstance = eReference.getEContainingClass().isInstance(source);\nif (_isInstance)\n{\n\tfinal <%java.lang.Object%> value = ((<%org.eclipse.emf.ecore.EObject%>) source).eGet(eReference);\n\tboolean _isMany = eReference.isMany();\n\tif (_isMany)\n\t{\n\t\tboolean _contains = ((<%java.util.Collection%><?>) value).contains(this);\n\t\tif (_contains)\n\t\t{\n\t\t\taccumulator.add(((<%org.eclipse.emf.ecore.EObject%>) source));\n\t\t}\n\t}\n\telse\n\t{\n\t\tif ((value == this))\n\t\t{\n\t\t\taccumulator.add(((<%org.eclipse.emf.ecore.EObject%>) source));\n\t\t}\n\t}\n}"
		   });
		addAnnotation
		  (getReferrable__GetReferrers__EReference(),
		   source,
		   new String[] {
			   "body", "final <%org.eclipse.emf.common.util.BasicEList%><<%org.eclipse.emf.ecore.EObject%>> ret = new <%org.eclipse.emf.common.util.BasicEList%><<%org.eclipse.emf.ecore.EObject%>>();\nfinal <%org.eclipse.emf.ecore.resource.Resource%> res = this.eResource();\n<%org.eclipse.emf.common.util.TreeIterator%><?> cit = null;\nif ((res == null))\n{\n\t<%org.eclipse.emf.ecore.EObject%> root = this;\n\t<%org.eclipse.emf.ecore.EObject%> rc = null;\n\twhile (((rc = root.eContainer()) != null))\n\t{\n\t\troot = rc;\n\t}\n\tif ((root != null))\n\t{\n\t\tthis.collect(root, eReference, ret);\n\t\tcit = root.eAllContents();\n\t}\n}\nelse\n{\n\tfinal <%org.eclipse.emf.ecore.resource.ResourceSet%> rSet = res.getResourceSet();\n\t<%org.eclipse.emf.common.util.TreeIterator%><? extends <%org.eclipse.emf.common.notify.Notifier%>> _xifexpression = null;\n\tif ((rSet == null))\n\t{\n\t\t_xifexpression = res.getAllContents();\n\t}\n\telse\n\t{\n\t\t_xifexpression = rSet.getAllContents();\n\t}\n\tcit = _xifexpression;\n}\nif ((cit != null))\n{\n\twhile (cit.hasNext())\n\t{\n\t\tthis.collect(cit.next(), eReference, ret);\n\t}\n}\nreturn ret;"
		   });
		addAnnotation
		  (attributedEClass,
		   source,
		   new String[] {
			   "documentation", "*\nMixin for elements that carry attributes: string keys and values for what a source format\ncarries and a model does not name, and for conventions of one\'s own. For example, Draw.io\nproperties, Markdown and AsciiDoc block attributes, and layout options of diagram elements.\nCalled attributes, not properties, so that it does not clash with models that have properties\nof their own."
		   });
		addAnnotation
		  (getMarker_Feature(),
		   source,
		   new String[] {
			   "documentation", "*\nFeature name for feature markers"
		   });
		addAnnotation
		  (getMarker_Digest(),
		   source,
		   new String[] {
			   "documentation", "*\nOptional source hash/digest.\nE.g. SHA for a text file or Merkle tree hash for models - may exclude some features and may be also computed on graphs including non-containment references, not only on trees"
		   });
		addAnnotation
		  (getMarker_Children(),
		   source,
		   new String[] {
			   "documentation", "*\nChild markers. For example, a feature can be computed from two features with their own markers. In this case those markers may be recorded as\nchildren of a parent marker."
		   });
		addAnnotation
		  (getGitMarker_Path(),
		   source,
		   new String[] {
			   "documentation", "*\nPath in the repository"
		   });
		addAnnotation
		  (getGitMarker_Remotes(),
		   source,
		   new String[] {
			   "documentation", "*\nA map of remote names to URLs"
		   });
		addAnnotation
		  (getGitMarker_Branch(),
		   source,
		   new String[] {
			   "documentation", "*\nShort branch name"
		   });
		addAnnotation
		  (getGitMarker_Head(),
		   source,
		   new String[] {
			   "documentation", "*\nCommit ID of the head"
		   });
		addAnnotation
		  (getGitMarker_HeadRefs(),
		   source,
		   new String[] {
			   "documentation", "*\nRefs on the head commit excluding the head itself. E.g. branch, tags."
		   });
		addAnnotation
		  (abstractDocumentEClass,
		   source,
		   new String[] {
			   "documentation", "Something to read about an element.\n\nWhat is here is a foundation, and in many cases it is enough: a text, kept in the model or in a\nfile of its own, several of them in catalogs, and references to documents that are kept\nelsewhere. A document of the document model, with sections, tables and data, is an abstract\ndocument too, so it goes wherever a text goes when a text is no longer enough.\n\nThe name of a document is its title, and the id is its anchor. The markers say where it came\nfrom. What contains it is its eContainer(), also when it is in a resource of its own."
		   });
		addAnnotation
		  (getAbstractDocument_Summary(),
		   source,
		   new String[] {
			   "documentation", "What the document is about, in a sentence or two. This is what a list of documents shows."
		   });
		addAnnotation
		  (textDocumentEClass,
		   source,
		   new String[] {
			   "documentation", "A document that is a text, in the model or by reference. The one to create is in the core model."
		   });
		addAnnotation
		  (getTextDocument__GetText(),
		   source,
		   new String[] {
			   "documentation", "The text, loaded if it is by reference, or null if there is none.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.DocumentSupport.getText(this);"
		   });
		addAnnotation
		  (getTextDocument__GetTextFormat(),
		   source,
		   new String[] {
			   "documentation", "The format if it is set, and what it follows from otherwise.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.DocumentSupport.getTextFormat(this);"
		   });
		addAnnotation
		  (getTextDocument_Content(),
		   source,
		   new String[] {
			   "documentation", "The text. Either this or contentRef is set."
		   });
		addAnnotation
		  (getTextDocument_ContentRef(),
		   source,
		   new String[] {
			   "documentation", "URI of the text, resolved relative to the URI of the resource of this document."
		   });
		addAnnotation
		  (getTextDocument_Format(),
		   source,
		   new String[] {
			   "documentation", "The format of the text, such as markdown, asciidoc, html or plain. If it is not set, the\nextension of contentRef says what it is, and a text in the model is Markdown."
		   });
		addAnnotation
		  (documentReferenceEClass,
		   source,
		   new String[] {
			   "documentation", "A document that is kept elsewhere, for having one document in several catalogs. A name and a\nsummary given here are for this place, instead of those of the target."
		   });
		addAnnotation
		  (documentCatalogEClass,
		   source,
		   new String[] {
			   "documentation", "Documents that are kept together, as a folder keeps files. Catalogs nest. The documentation of a\ncatalog is its first page, as README.md is that of a folder, and its documents are the rest. The\none to create is in the core model."
		   });
		addAnnotation
		  (documentedEClass,
		   source,
		   new String[] {
			   "documentation", "Something that can have documentation: one document that is read first, and any number of others.\nA documented element has documents and is not one itself."
		   });
		addAnnotation
		  (getDocumented__GetDocumentationText(),
		   source,
		   new String[] {
			   "documentation", "The text of the primary documentation: that of a text document or of what a reference leads\nto. Null if there is no documentation, and if it is not a text but has structure.",
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.DocumentSupport.getDocumentationText(this);"
		   });
		addAnnotation
		  (getDocumented__SetDocumentation__String(),
		   source,
		   new String[] {
			   "documentation", "Makes a Markdown text the primary documentation, in place of the one there is. Null removes\nthe documentation.",
			   "body", "org.nasdanika.sdk.runtime.models.core.util.DocumentSupport.setDocumentation(this, text);"
		   });
		addAnnotation
		  (getDocumented_Documentation(),
		   source,
		   new String[] {
			   "documentation", "The primary documentation. It can be in a resource of its own."
		   });
		addAnnotation
		  (getDocumented_Documents(),
		   source,
		   new String[] {
			   "documentation", "More documents, organized with catalogs if there are many. Each can be in a resource of its\nown."
		   });
		addAnnotation
		  (getModelElement_Icon(),
		   source,
		   new String[] {
			   "documentation", "*\nCustom icon - treated as URL if contains / or as a CSS class otherwise.\nE.g. fas fa-wrench would be treated as a CSS class.\nFor URLs the recommended icon size is 20x20 pixels and the recommended format is SVG."
		   });
		addAnnotation
		  (getModelElement_Uris(),
		   source,
		   new String[] {
			   "documentation", "*\nAlias URIs resolved relative to the parent URIs - can be absolute or opaque - global references.\nFor example: actors://john-smith.\nFor domains URIs can be used as anchors to merge domains from different sources.\nFor example, several teams may maintain capability domains with URI myorg://capabilities/developer-productivity\nWhen these definitions are assembled into the organization\'s product management model to generate documentation\nall of these domains are merged into a single logical domain."
		   });
		addAnnotation
		  (getEvaluator__Evaluate__Class_Map(),
		   source,
		   new String[] {
			   "documentation", "Evaluates this evaluator\'s expression/script against the provided\nbindings and coerces the result to resultType.\nAnalogous to javax.script.CompiledScript.eval(), but the source\ncomes from the evaluator instance itself."
		   });
		addAnnotation
		  (getEvaluator__Evaluate__Class(),
		   source,
		   new String[] {
			   "body", "return this.<T>evaluate(resultType, null);"
		   });
		addAnnotation
		  (getEvaluator__Evaluate__Map(),
		   source,
		   new String[] {
			   "body", "return this.<<%java.lang.Object%>>evaluate(null, bindings);"
		   });
		addAnnotation
		  (getEvaluator__Evaluate(),
		   source,
		   new String[] {
			   "body", "return this.<<%java.lang.Object%>>evaluate(null, null);"
		   });
		addAnnotation
		  (sourceEvaluatorEClass,
		   source,
		   new String[] {
			   "documentation", " Carries script source, inline or by reference. Exactly one of\nscript and scriptRef must be set."
		   });
		addAnnotation
		  (getSourceEvaluator_ScriptRef(),
		   source,
		   new String[] {
			   "documentation", " URI resolved against eResource().getURI()."
		   });
		addAnnotation
		  (getSpelEvaluator__Evaluate__Class_Map(),
		   source,
		   new String[] {
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.EvaluatorSupport.evaluateSpel(this, resultType, bindings);"
		   });
		addAnnotation
		  (getXPathEvaluator__Evaluate__Class_Map(),
		   source,
		   new String[] {
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.EvaluatorSupport.evaluateXPath(this, resultType, bindings);"
		   });
		addAnnotation
		  (getScriptEvaluator__Evaluate__Class_Map(),
		   source,
		   new String[] {
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.EvaluatorSupport.evaluateScript(this, resultType, bindings);"
		   });
		addAnnotation
		  (getScriptEvaluator_Language(),
		   source,
		   new String[] {
			   "documentation", " JSR-223 engine short name. Required for script; for scriptRef\nfalls back to selection by URI extension."
		   });
		addAnnotation
		  (getGroovyEvaluator__Evaluate__Class_Map(),
		   source,
		   new String[] {
			   "body", "return org.nasdanika.sdk.runtime.models.core.util.EvaluatorSupport.evaluateGroovy(this, resultType, bindings);"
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

} //BasePackageImpl
