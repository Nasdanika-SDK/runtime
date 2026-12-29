/**
 */
package org.nasdanika.sdk.runtime.models.meta.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.nasdanika.sdk.runtime.models.core.base.Documented;
import org.nasdanika.sdk.runtime.models.core.base.Marked;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.base.NamedElement;
import org.nasdanika.sdk.runtime.models.core.base.Referrable;
import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionCatalog;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;

import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

import org.nasdanika.sdk.runtime.models.meta.AbstractPackage;
import org.nasdanika.sdk.runtime.models.meta.Annotation;
import org.nasdanika.sdk.runtime.models.meta.AspectCatalog;
import org.nasdanika.sdk.runtime.models.meta.Attribute;
import org.nasdanika.sdk.runtime.models.meta.Classifier;
import org.nasdanika.sdk.runtime.models.meta.ClassifierReference;
import org.nasdanika.sdk.runtime.models.meta.DataType;
import org.nasdanika.sdk.runtime.models.meta.EnumLiteral;
import org.nasdanika.sdk.runtime.models.meta.Feature;
import org.nasdanika.sdk.runtime.models.meta.IncomingReference;
import org.nasdanika.sdk.runtime.models.meta.IntersectionTypeReference;
import org.nasdanika.sdk.runtime.models.meta.MetaPackage;
import org.nasdanika.sdk.runtime.models.meta.ModelElement;
import org.nasdanika.sdk.runtime.models.meta.OpaqueTypeReference;
import org.nasdanika.sdk.runtime.models.meta.Operation;
import org.nasdanika.sdk.runtime.models.meta.PackageCatalog;
import org.nasdanika.sdk.runtime.models.meta.PackageReference;
import org.nasdanika.sdk.runtime.models.meta.Parameter;
import org.nasdanika.sdk.runtime.models.meta.PrimitiveTypeReference;
import org.nasdanika.sdk.runtime.models.meta.Reference;
import org.nasdanika.sdk.runtime.models.meta.TypeParameter;
import org.nasdanika.sdk.runtime.models.meta.TypeParameterReference;
import org.nasdanika.sdk.runtime.models.meta.TypeReference;
import org.nasdanika.sdk.runtime.models.meta.TypedElement;
import org.nasdanika.sdk.runtime.models.meta.UnionTypeReference;
import org.nasdanika.sdk.runtime.models.meta.WildcardTypeReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see org.nasdanika.sdk.runtime.models.meta.MetaPackage
 * @generated
 */
public class MetaSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static MetaPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MetaSwitch() {
		if (modelPackage == null) {
			modelPackage = MetaPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case MetaPackage.MODEL_ELEMENT: {
				ModelElement modelElement = (ModelElement)theEObject;
				T result = caseModelElement(modelElement);
				if (result == null) result = caseNamedElement(modelElement);
				if (result == null) result = caseUndergoer(modelElement);
				if (result == null) result = caseSituated(modelElement);
				if (result == null) result = caseStaged(modelElement);
				if (result == null) result = caseKinded(modelElement);
				if (result == null) result = caseSatisfier(modelElement);
				if (result == null) result = caseWorkable(modelElement);
				if (result == null) result = caseBase_ModelElement(modelElement);
				if (result == null) result = caseNamed(modelElement);
				if (result == null) result = caseSealedElement(modelElement);
				if (result == null) result = caseRelated(modelElement);
				if (result == null) result = caseStringIdentity(modelElement);
				if (result == null) result = caseDocumented(modelElement);
				if (result == null) result = caseMarked(modelElement);
				if (result == null) result = caseAccessControlled(modelElement);
				if (result == null) result = caseReferrable(modelElement);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.ANNOTATION: {
				Annotation annotation = (Annotation)theEObject;
				T result = caseAnnotation(annotation);
				if (result == null) result = caseModelElement(annotation);
				if (result == null) result = caseNamedElement(annotation);
				if (result == null) result = caseUndergoer(annotation);
				if (result == null) result = caseSituated(annotation);
				if (result == null) result = caseStaged(annotation);
				if (result == null) result = caseKinded(annotation);
				if (result == null) result = caseSatisfier(annotation);
				if (result == null) result = caseWorkable(annotation);
				if (result == null) result = caseBase_ModelElement(annotation);
				if (result == null) result = caseNamed(annotation);
				if (result == null) result = caseSealedElement(annotation);
				if (result == null) result = caseRelated(annotation);
				if (result == null) result = caseStringIdentity(annotation);
				if (result == null) result = caseDocumented(annotation);
				if (result == null) result = caseMarked(annotation);
				if (result == null) result = caseAccessControlled(annotation);
				if (result == null) result = caseReferrable(annotation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.ASPECT_CATALOG: {
				AspectCatalog aspectCatalog = (AspectCatalog)theEObject;
				T result = caseAspectCatalog(aspectCatalog);
				if (result == null) result = caseDimensionCatalog(aspectCatalog);
				if (result == null) result = caseNamedElement(aspectCatalog);
				if (result == null) result = caseBase_ModelElement(aspectCatalog);
				if (result == null) result = caseNamed(aspectCatalog);
				if (result == null) result = caseStringIdentity(aspectCatalog);
				if (result == null) result = caseDocumented(aspectCatalog);
				if (result == null) result = caseMarked(aspectCatalog);
				if (result == null) result = caseReferrable(aspectCatalog);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.ABSTRACT_PACKAGE: {
				AbstractPackage abstractPackage = (AbstractPackage)theEObject;
				T result = caseAbstractPackage(abstractPackage);
				if (result == null) result = caseModelElement(abstractPackage);
				if (result == null) result = caseNamedElement(abstractPackage);
				if (result == null) result = caseUndergoer(abstractPackage);
				if (result == null) result = caseSituated(abstractPackage);
				if (result == null) result = caseStaged(abstractPackage);
				if (result == null) result = caseKinded(abstractPackage);
				if (result == null) result = caseSatisfier(abstractPackage);
				if (result == null) result = caseWorkable(abstractPackage);
				if (result == null) result = caseBase_ModelElement(abstractPackage);
				if (result == null) result = caseNamed(abstractPackage);
				if (result == null) result = caseSealedElement(abstractPackage);
				if (result == null) result = caseRelated(abstractPackage);
				if (result == null) result = caseStringIdentity(abstractPackage);
				if (result == null) result = caseDocumented(abstractPackage);
				if (result == null) result = caseMarked(abstractPackage);
				if (result == null) result = caseAccessControlled(abstractPackage);
				if (result == null) result = caseReferrable(abstractPackage);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.PACKAGE_CATALOG: {
				PackageCatalog packageCatalog = (PackageCatalog)theEObject;
				T result = casePackageCatalog(packageCatalog);
				if (result == null) result = caseAbstractPackage(packageCatalog);
				if (result == null) result = caseAspectCatalog(packageCatalog);
				if (result == null) result = caseModelElement(packageCatalog);
				if (result == null) result = caseDimensionCatalog(packageCatalog);
				if (result == null) result = caseNamedElement(packageCatalog);
				if (result == null) result = caseUndergoer(packageCatalog);
				if (result == null) result = caseSituated(packageCatalog);
				if (result == null) result = caseStaged(packageCatalog);
				if (result == null) result = caseKinded(packageCatalog);
				if (result == null) result = caseSatisfier(packageCatalog);
				if (result == null) result = caseWorkable(packageCatalog);
				if (result == null) result = caseBase_ModelElement(packageCatalog);
				if (result == null) result = caseNamed(packageCatalog);
				if (result == null) result = caseSealedElement(packageCatalog);
				if (result == null) result = caseRelated(packageCatalog);
				if (result == null) result = caseStringIdentity(packageCatalog);
				if (result == null) result = caseDocumented(packageCatalog);
				if (result == null) result = caseMarked(packageCatalog);
				if (result == null) result = caseAccessControlled(packageCatalog);
				if (result == null) result = caseReferrable(packageCatalog);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.PACKAGE_REFERENCE: {
				PackageReference packageReference = (PackageReference)theEObject;
				T result = casePackageReference(packageReference);
				if (result == null) result = caseAbstractPackage(packageReference);
				if (result == null) result = caseModelElement(packageReference);
				if (result == null) result = caseNamedElement(packageReference);
				if (result == null) result = caseUndergoer(packageReference);
				if (result == null) result = caseSituated(packageReference);
				if (result == null) result = caseStaged(packageReference);
				if (result == null) result = caseKinded(packageReference);
				if (result == null) result = caseSatisfier(packageReference);
				if (result == null) result = caseWorkable(packageReference);
				if (result == null) result = caseBase_ModelElement(packageReference);
				if (result == null) result = caseNamed(packageReference);
				if (result == null) result = caseSealedElement(packageReference);
				if (result == null) result = caseRelated(packageReference);
				if (result == null) result = caseStringIdentity(packageReference);
				if (result == null) result = caseDocumented(packageReference);
				if (result == null) result = caseMarked(packageReference);
				if (result == null) result = caseAccessControlled(packageReference);
				if (result == null) result = caseReferrable(packageReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.PACKAGE: {
				org.nasdanika.sdk.runtime.models.meta.Package package_ = (org.nasdanika.sdk.runtime.models.meta.Package)theEObject;
				T result = casePackage(package_);
				if (result == null) result = caseAbstractPackage(package_);
				if (result == null) result = caseAspectCatalog(package_);
				if (result == null) result = caseModelElement(package_);
				if (result == null) result = caseDimensionCatalog(package_);
				if (result == null) result = caseNamedElement(package_);
				if (result == null) result = caseUndergoer(package_);
				if (result == null) result = caseSituated(package_);
				if (result == null) result = caseStaged(package_);
				if (result == null) result = caseKinded(package_);
				if (result == null) result = caseSatisfier(package_);
				if (result == null) result = caseWorkable(package_);
				if (result == null) result = caseBase_ModelElement(package_);
				if (result == null) result = caseNamed(package_);
				if (result == null) result = caseSealedElement(package_);
				if (result == null) result = caseRelated(package_);
				if (result == null) result = caseStringIdentity(package_);
				if (result == null) result = caseDocumented(package_);
				if (result == null) result = caseMarked(package_);
				if (result == null) result = caseAccessControlled(package_);
				if (result == null) result = caseReferrable(package_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.CLASSIFIER: {
				Classifier classifier = (Classifier)theEObject;
				T result = caseClassifier(classifier);
				if (result == null) result = caseModelElement(classifier);
				if (result == null) result = caseNamedElement(classifier);
				if (result == null) result = caseUndergoer(classifier);
				if (result == null) result = caseSituated(classifier);
				if (result == null) result = caseStaged(classifier);
				if (result == null) result = caseKinded(classifier);
				if (result == null) result = caseSatisfier(classifier);
				if (result == null) result = caseWorkable(classifier);
				if (result == null) result = caseBase_ModelElement(classifier);
				if (result == null) result = caseNamed(classifier);
				if (result == null) result = caseSealedElement(classifier);
				if (result == null) result = caseRelated(classifier);
				if (result == null) result = caseStringIdentity(classifier);
				if (result == null) result = caseDocumented(classifier);
				if (result == null) result = caseMarked(classifier);
				if (result == null) result = caseAccessControlled(classifier);
				if (result == null) result = caseReferrable(classifier);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.CLASS: {
				org.nasdanika.sdk.runtime.models.meta.Class class_ = (org.nasdanika.sdk.runtime.models.meta.Class)theEObject;
				T result = caseClass(class_);
				if (result == null) result = caseClassifier(class_);
				if (result == null) result = caseModelElement(class_);
				if (result == null) result = caseNamedElement(class_);
				if (result == null) result = caseUndergoer(class_);
				if (result == null) result = caseSituated(class_);
				if (result == null) result = caseStaged(class_);
				if (result == null) result = caseKinded(class_);
				if (result == null) result = caseSatisfier(class_);
				if (result == null) result = caseWorkable(class_);
				if (result == null) result = caseBase_ModelElement(class_);
				if (result == null) result = caseNamed(class_);
				if (result == null) result = caseSealedElement(class_);
				if (result == null) result = caseRelated(class_);
				if (result == null) result = caseStringIdentity(class_);
				if (result == null) result = caseDocumented(class_);
				if (result == null) result = caseMarked(class_);
				if (result == null) result = caseAccessControlled(class_);
				if (result == null) result = caseReferrable(class_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.DATA_TYPE: {
				DataType dataType = (DataType)theEObject;
				T result = caseDataType(dataType);
				if (result == null) result = caseClassifier(dataType);
				if (result == null) result = caseModelElement(dataType);
				if (result == null) result = caseNamedElement(dataType);
				if (result == null) result = caseUndergoer(dataType);
				if (result == null) result = caseSituated(dataType);
				if (result == null) result = caseStaged(dataType);
				if (result == null) result = caseKinded(dataType);
				if (result == null) result = caseSatisfier(dataType);
				if (result == null) result = caseWorkable(dataType);
				if (result == null) result = caseBase_ModelElement(dataType);
				if (result == null) result = caseNamed(dataType);
				if (result == null) result = caseSealedElement(dataType);
				if (result == null) result = caseRelated(dataType);
				if (result == null) result = caseStringIdentity(dataType);
				if (result == null) result = caseDocumented(dataType);
				if (result == null) result = caseMarked(dataType);
				if (result == null) result = caseAccessControlled(dataType);
				if (result == null) result = caseReferrable(dataType);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.ENUM: {
				org.nasdanika.sdk.runtime.models.meta.Enum enum_ = (org.nasdanika.sdk.runtime.models.meta.Enum)theEObject;
				T result = caseEnum(enum_);
				if (result == null) result = caseClassifier(enum_);
				if (result == null) result = caseModelElement(enum_);
				if (result == null) result = caseNamedElement(enum_);
				if (result == null) result = caseUndergoer(enum_);
				if (result == null) result = caseSituated(enum_);
				if (result == null) result = caseStaged(enum_);
				if (result == null) result = caseKinded(enum_);
				if (result == null) result = caseSatisfier(enum_);
				if (result == null) result = caseWorkable(enum_);
				if (result == null) result = caseBase_ModelElement(enum_);
				if (result == null) result = caseNamed(enum_);
				if (result == null) result = caseSealedElement(enum_);
				if (result == null) result = caseRelated(enum_);
				if (result == null) result = caseStringIdentity(enum_);
				if (result == null) result = caseDocumented(enum_);
				if (result == null) result = caseMarked(enum_);
				if (result == null) result = caseAccessControlled(enum_);
				if (result == null) result = caseReferrable(enum_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.ENUM_LITERAL: {
				EnumLiteral enumLiteral = (EnumLiteral)theEObject;
				T result = caseEnumLiteral(enumLiteral);
				if (result == null) result = caseModelElement(enumLiteral);
				if (result == null) result = caseNamedElement(enumLiteral);
				if (result == null) result = caseUndergoer(enumLiteral);
				if (result == null) result = caseSituated(enumLiteral);
				if (result == null) result = caseStaged(enumLiteral);
				if (result == null) result = caseKinded(enumLiteral);
				if (result == null) result = caseSatisfier(enumLiteral);
				if (result == null) result = caseWorkable(enumLiteral);
				if (result == null) result = caseBase_ModelElement(enumLiteral);
				if (result == null) result = caseNamed(enumLiteral);
				if (result == null) result = caseSealedElement(enumLiteral);
				if (result == null) result = caseRelated(enumLiteral);
				if (result == null) result = caseStringIdentity(enumLiteral);
				if (result == null) result = caseDocumented(enumLiteral);
				if (result == null) result = caseMarked(enumLiteral);
				if (result == null) result = caseAccessControlled(enumLiteral);
				if (result == null) result = caseReferrable(enumLiteral);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.TYPED_ELEMENT: {
				TypedElement typedElement = (TypedElement)theEObject;
				T result = caseTypedElement(typedElement);
				if (result == null) result = caseModelElement(typedElement);
				if (result == null) result = caseNamedElement(typedElement);
				if (result == null) result = caseUndergoer(typedElement);
				if (result == null) result = caseSituated(typedElement);
				if (result == null) result = caseStaged(typedElement);
				if (result == null) result = caseKinded(typedElement);
				if (result == null) result = caseSatisfier(typedElement);
				if (result == null) result = caseWorkable(typedElement);
				if (result == null) result = caseBase_ModelElement(typedElement);
				if (result == null) result = caseNamed(typedElement);
				if (result == null) result = caseSealedElement(typedElement);
				if (result == null) result = caseRelated(typedElement);
				if (result == null) result = caseStringIdentity(typedElement);
				if (result == null) result = caseDocumented(typedElement);
				if (result == null) result = caseMarked(typedElement);
				if (result == null) result = caseAccessControlled(typedElement);
				if (result == null) result = caseReferrable(typedElement);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.FEATURE: {
				Feature feature = (Feature)theEObject;
				T result = caseFeature(feature);
				if (result == null) result = caseTypedElement(feature);
				if (result == null) result = caseModelElement(feature);
				if (result == null) result = caseNamedElement(feature);
				if (result == null) result = caseUndergoer(feature);
				if (result == null) result = caseSituated(feature);
				if (result == null) result = caseStaged(feature);
				if (result == null) result = caseKinded(feature);
				if (result == null) result = caseSatisfier(feature);
				if (result == null) result = caseWorkable(feature);
				if (result == null) result = caseBase_ModelElement(feature);
				if (result == null) result = caseNamed(feature);
				if (result == null) result = caseSealedElement(feature);
				if (result == null) result = caseRelated(feature);
				if (result == null) result = caseStringIdentity(feature);
				if (result == null) result = caseDocumented(feature);
				if (result == null) result = caseMarked(feature);
				if (result == null) result = caseAccessControlled(feature);
				if (result == null) result = caseReferrable(feature);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.ATTRIBUTE: {
				Attribute attribute = (Attribute)theEObject;
				T result = caseAttribute(attribute);
				if (result == null) result = caseFeature(attribute);
				if (result == null) result = caseTypedElement(attribute);
				if (result == null) result = caseModelElement(attribute);
				if (result == null) result = caseNamedElement(attribute);
				if (result == null) result = caseUndergoer(attribute);
				if (result == null) result = caseSituated(attribute);
				if (result == null) result = caseStaged(attribute);
				if (result == null) result = caseKinded(attribute);
				if (result == null) result = caseSatisfier(attribute);
				if (result == null) result = caseWorkable(attribute);
				if (result == null) result = caseBase_ModelElement(attribute);
				if (result == null) result = caseNamed(attribute);
				if (result == null) result = caseSealedElement(attribute);
				if (result == null) result = caseRelated(attribute);
				if (result == null) result = caseStringIdentity(attribute);
				if (result == null) result = caseDocumented(attribute);
				if (result == null) result = caseMarked(attribute);
				if (result == null) result = caseAccessControlled(attribute);
				if (result == null) result = caseReferrable(attribute);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.REFERENCE: {
				Reference reference = (Reference)theEObject;
				T result = caseReference(reference);
				if (result == null) result = caseFeature(reference);
				if (result == null) result = caseTypedElement(reference);
				if (result == null) result = caseModelElement(reference);
				if (result == null) result = caseNamedElement(reference);
				if (result == null) result = caseUndergoer(reference);
				if (result == null) result = caseSituated(reference);
				if (result == null) result = caseStaged(reference);
				if (result == null) result = caseKinded(reference);
				if (result == null) result = caseSatisfier(reference);
				if (result == null) result = caseWorkable(reference);
				if (result == null) result = caseBase_ModelElement(reference);
				if (result == null) result = caseNamed(reference);
				if (result == null) result = caseSealedElement(reference);
				if (result == null) result = caseRelated(reference);
				if (result == null) result = caseStringIdentity(reference);
				if (result == null) result = caseDocumented(reference);
				if (result == null) result = caseMarked(reference);
				if (result == null) result = caseAccessControlled(reference);
				if (result == null) result = caseReferrable(reference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.OPERATION: {
				Operation operation = (Operation)theEObject;
				T result = caseOperation(operation);
				if (result == null) result = caseTypedElement(operation);
				if (result == null) result = caseModelElement(operation);
				if (result == null) result = caseNamedElement(operation);
				if (result == null) result = caseUndergoer(operation);
				if (result == null) result = caseSituated(operation);
				if (result == null) result = caseStaged(operation);
				if (result == null) result = caseKinded(operation);
				if (result == null) result = caseSatisfier(operation);
				if (result == null) result = caseWorkable(operation);
				if (result == null) result = caseBase_ModelElement(operation);
				if (result == null) result = caseNamed(operation);
				if (result == null) result = caseSealedElement(operation);
				if (result == null) result = caseRelated(operation);
				if (result == null) result = caseStringIdentity(operation);
				if (result == null) result = caseDocumented(operation);
				if (result == null) result = caseMarked(operation);
				if (result == null) result = caseAccessControlled(operation);
				if (result == null) result = caseReferrable(operation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.PARAMETER: {
				Parameter parameter = (Parameter)theEObject;
				T result = caseParameter(parameter);
				if (result == null) result = caseTypedElement(parameter);
				if (result == null) result = caseModelElement(parameter);
				if (result == null) result = caseNamedElement(parameter);
				if (result == null) result = caseUndergoer(parameter);
				if (result == null) result = caseSituated(parameter);
				if (result == null) result = caseStaged(parameter);
				if (result == null) result = caseKinded(parameter);
				if (result == null) result = caseSatisfier(parameter);
				if (result == null) result = caseWorkable(parameter);
				if (result == null) result = caseBase_ModelElement(parameter);
				if (result == null) result = caseNamed(parameter);
				if (result == null) result = caseSealedElement(parameter);
				if (result == null) result = caseRelated(parameter);
				if (result == null) result = caseStringIdentity(parameter);
				if (result == null) result = caseDocumented(parameter);
				if (result == null) result = caseMarked(parameter);
				if (result == null) result = caseAccessControlled(parameter);
				if (result == null) result = caseReferrable(parameter);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.TYPE_PARAMETER: {
				TypeParameter typeParameter = (TypeParameter)theEObject;
				T result = caseTypeParameter(typeParameter);
				if (result == null) result = caseModelElement(typeParameter);
				if (result == null) result = caseNamedElement(typeParameter);
				if (result == null) result = caseUndergoer(typeParameter);
				if (result == null) result = caseSituated(typeParameter);
				if (result == null) result = caseStaged(typeParameter);
				if (result == null) result = caseKinded(typeParameter);
				if (result == null) result = caseSatisfier(typeParameter);
				if (result == null) result = caseWorkable(typeParameter);
				if (result == null) result = caseBase_ModelElement(typeParameter);
				if (result == null) result = caseNamed(typeParameter);
				if (result == null) result = caseSealedElement(typeParameter);
				if (result == null) result = caseRelated(typeParameter);
				if (result == null) result = caseStringIdentity(typeParameter);
				if (result == null) result = caseDocumented(typeParameter);
				if (result == null) result = caseMarked(typeParameter);
				if (result == null) result = caseAccessControlled(typeParameter);
				if (result == null) result = caseReferrable(typeParameter);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.TYPE_REFERENCE: {
				TypeReference typeReference = (TypeReference)theEObject;
				T result = caseTypeReference(typeReference);
				if (result == null) result = caseModelElement(typeReference);
				if (result == null) result = caseNamedElement(typeReference);
				if (result == null) result = caseUndergoer(typeReference);
				if (result == null) result = caseSituated(typeReference);
				if (result == null) result = caseStaged(typeReference);
				if (result == null) result = caseKinded(typeReference);
				if (result == null) result = caseSatisfier(typeReference);
				if (result == null) result = caseWorkable(typeReference);
				if (result == null) result = caseBase_ModelElement(typeReference);
				if (result == null) result = caseNamed(typeReference);
				if (result == null) result = caseSealedElement(typeReference);
				if (result == null) result = caseRelated(typeReference);
				if (result == null) result = caseStringIdentity(typeReference);
				if (result == null) result = caseDocumented(typeReference);
				if (result == null) result = caseMarked(typeReference);
				if (result == null) result = caseAccessControlled(typeReference);
				if (result == null) result = caseReferrable(typeReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.CLASSIFIER_REFERENCE: {
				ClassifierReference classifierReference = (ClassifierReference)theEObject;
				T result = caseClassifierReference(classifierReference);
				if (result == null) result = caseTypeReference(classifierReference);
				if (result == null) result = caseModelElement(classifierReference);
				if (result == null) result = caseNamedElement(classifierReference);
				if (result == null) result = caseUndergoer(classifierReference);
				if (result == null) result = caseSituated(classifierReference);
				if (result == null) result = caseStaged(classifierReference);
				if (result == null) result = caseKinded(classifierReference);
				if (result == null) result = caseSatisfier(classifierReference);
				if (result == null) result = caseWorkable(classifierReference);
				if (result == null) result = caseBase_ModelElement(classifierReference);
				if (result == null) result = caseNamed(classifierReference);
				if (result == null) result = caseSealedElement(classifierReference);
				if (result == null) result = caseRelated(classifierReference);
				if (result == null) result = caseStringIdentity(classifierReference);
				if (result == null) result = caseDocumented(classifierReference);
				if (result == null) result = caseMarked(classifierReference);
				if (result == null) result = caseAccessControlled(classifierReference);
				if (result == null) result = caseReferrable(classifierReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.TYPE_PARAMETER_REFERENCE: {
				TypeParameterReference typeParameterReference = (TypeParameterReference)theEObject;
				T result = caseTypeParameterReference(typeParameterReference);
				if (result == null) result = caseTypeReference(typeParameterReference);
				if (result == null) result = caseModelElement(typeParameterReference);
				if (result == null) result = caseNamedElement(typeParameterReference);
				if (result == null) result = caseUndergoer(typeParameterReference);
				if (result == null) result = caseSituated(typeParameterReference);
				if (result == null) result = caseStaged(typeParameterReference);
				if (result == null) result = caseKinded(typeParameterReference);
				if (result == null) result = caseSatisfier(typeParameterReference);
				if (result == null) result = caseWorkable(typeParameterReference);
				if (result == null) result = caseBase_ModelElement(typeParameterReference);
				if (result == null) result = caseNamed(typeParameterReference);
				if (result == null) result = caseSealedElement(typeParameterReference);
				if (result == null) result = caseRelated(typeParameterReference);
				if (result == null) result = caseStringIdentity(typeParameterReference);
				if (result == null) result = caseDocumented(typeParameterReference);
				if (result == null) result = caseMarked(typeParameterReference);
				if (result == null) result = caseAccessControlled(typeParameterReference);
				if (result == null) result = caseReferrable(typeParameterReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.PRIMITIVE_TYPE_REFERENCE: {
				PrimitiveTypeReference primitiveTypeReference = (PrimitiveTypeReference)theEObject;
				T result = casePrimitiveTypeReference(primitiveTypeReference);
				if (result == null) result = caseTypeReference(primitiveTypeReference);
				if (result == null) result = caseModelElement(primitiveTypeReference);
				if (result == null) result = caseNamedElement(primitiveTypeReference);
				if (result == null) result = caseUndergoer(primitiveTypeReference);
				if (result == null) result = caseSituated(primitiveTypeReference);
				if (result == null) result = caseStaged(primitiveTypeReference);
				if (result == null) result = caseKinded(primitiveTypeReference);
				if (result == null) result = caseSatisfier(primitiveTypeReference);
				if (result == null) result = caseWorkable(primitiveTypeReference);
				if (result == null) result = caseBase_ModelElement(primitiveTypeReference);
				if (result == null) result = caseNamed(primitiveTypeReference);
				if (result == null) result = caseSealedElement(primitiveTypeReference);
				if (result == null) result = caseRelated(primitiveTypeReference);
				if (result == null) result = caseStringIdentity(primitiveTypeReference);
				if (result == null) result = caseDocumented(primitiveTypeReference);
				if (result == null) result = caseMarked(primitiveTypeReference);
				if (result == null) result = caseAccessControlled(primitiveTypeReference);
				if (result == null) result = caseReferrable(primitiveTypeReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.UNION_TYPE_REFERENCE: {
				UnionTypeReference unionTypeReference = (UnionTypeReference)theEObject;
				T result = caseUnionTypeReference(unionTypeReference);
				if (result == null) result = caseTypeReference(unionTypeReference);
				if (result == null) result = caseModelElement(unionTypeReference);
				if (result == null) result = caseNamedElement(unionTypeReference);
				if (result == null) result = caseUndergoer(unionTypeReference);
				if (result == null) result = caseSituated(unionTypeReference);
				if (result == null) result = caseStaged(unionTypeReference);
				if (result == null) result = caseKinded(unionTypeReference);
				if (result == null) result = caseSatisfier(unionTypeReference);
				if (result == null) result = caseWorkable(unionTypeReference);
				if (result == null) result = caseBase_ModelElement(unionTypeReference);
				if (result == null) result = caseNamed(unionTypeReference);
				if (result == null) result = caseSealedElement(unionTypeReference);
				if (result == null) result = caseRelated(unionTypeReference);
				if (result == null) result = caseStringIdentity(unionTypeReference);
				if (result == null) result = caseDocumented(unionTypeReference);
				if (result == null) result = caseMarked(unionTypeReference);
				if (result == null) result = caseAccessControlled(unionTypeReference);
				if (result == null) result = caseReferrable(unionTypeReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.INTERSECTION_TYPE_REFERENCE: {
				IntersectionTypeReference intersectionTypeReference = (IntersectionTypeReference)theEObject;
				T result = caseIntersectionTypeReference(intersectionTypeReference);
				if (result == null) result = caseTypeReference(intersectionTypeReference);
				if (result == null) result = caseModelElement(intersectionTypeReference);
				if (result == null) result = caseNamedElement(intersectionTypeReference);
				if (result == null) result = caseUndergoer(intersectionTypeReference);
				if (result == null) result = caseSituated(intersectionTypeReference);
				if (result == null) result = caseStaged(intersectionTypeReference);
				if (result == null) result = caseKinded(intersectionTypeReference);
				if (result == null) result = caseSatisfier(intersectionTypeReference);
				if (result == null) result = caseWorkable(intersectionTypeReference);
				if (result == null) result = caseBase_ModelElement(intersectionTypeReference);
				if (result == null) result = caseNamed(intersectionTypeReference);
				if (result == null) result = caseSealedElement(intersectionTypeReference);
				if (result == null) result = caseRelated(intersectionTypeReference);
				if (result == null) result = caseStringIdentity(intersectionTypeReference);
				if (result == null) result = caseDocumented(intersectionTypeReference);
				if (result == null) result = caseMarked(intersectionTypeReference);
				if (result == null) result = caseAccessControlled(intersectionTypeReference);
				if (result == null) result = caseReferrable(intersectionTypeReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.WILDCARD_TYPE_REFERENCE: {
				WildcardTypeReference wildcardTypeReference = (WildcardTypeReference)theEObject;
				T result = caseWildcardTypeReference(wildcardTypeReference);
				if (result == null) result = caseTypeReference(wildcardTypeReference);
				if (result == null) result = caseModelElement(wildcardTypeReference);
				if (result == null) result = caseNamedElement(wildcardTypeReference);
				if (result == null) result = caseUndergoer(wildcardTypeReference);
				if (result == null) result = caseSituated(wildcardTypeReference);
				if (result == null) result = caseStaged(wildcardTypeReference);
				if (result == null) result = caseKinded(wildcardTypeReference);
				if (result == null) result = caseSatisfier(wildcardTypeReference);
				if (result == null) result = caseWorkable(wildcardTypeReference);
				if (result == null) result = caseBase_ModelElement(wildcardTypeReference);
				if (result == null) result = caseNamed(wildcardTypeReference);
				if (result == null) result = caseSealedElement(wildcardTypeReference);
				if (result == null) result = caseRelated(wildcardTypeReference);
				if (result == null) result = caseStringIdentity(wildcardTypeReference);
				if (result == null) result = caseDocumented(wildcardTypeReference);
				if (result == null) result = caseMarked(wildcardTypeReference);
				if (result == null) result = caseAccessControlled(wildcardTypeReference);
				if (result == null) result = caseReferrable(wildcardTypeReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.OPAQUE_TYPE_REFERENCE: {
				OpaqueTypeReference opaqueTypeReference = (OpaqueTypeReference)theEObject;
				T result = caseOpaqueTypeReference(opaqueTypeReference);
				if (result == null) result = caseTypeReference(opaqueTypeReference);
				if (result == null) result = caseModelElement(opaqueTypeReference);
				if (result == null) result = caseNamedElement(opaqueTypeReference);
				if (result == null) result = caseUndergoer(opaqueTypeReference);
				if (result == null) result = caseSituated(opaqueTypeReference);
				if (result == null) result = caseStaged(opaqueTypeReference);
				if (result == null) result = caseKinded(opaqueTypeReference);
				if (result == null) result = caseSatisfier(opaqueTypeReference);
				if (result == null) result = caseWorkable(opaqueTypeReference);
				if (result == null) result = caseBase_ModelElement(opaqueTypeReference);
				if (result == null) result = caseNamed(opaqueTypeReference);
				if (result == null) result = caseSealedElement(opaqueTypeReference);
				if (result == null) result = caseRelated(opaqueTypeReference);
				if (result == null) result = caseStringIdentity(opaqueTypeReference);
				if (result == null) result = caseDocumented(opaqueTypeReference);
				if (result == null) result = caseMarked(opaqueTypeReference);
				if (result == null) result = caseAccessControlled(opaqueTypeReference);
				if (result == null) result = caseReferrable(opaqueTypeReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.OBJECT: {
				org.nasdanika.sdk.runtime.models.meta.Object object = (org.nasdanika.sdk.runtime.models.meta.Object)theEObject;
				T result = caseObject(object);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case MetaPackage.INCOMING_REFERENCE: {
				IncomingReference incomingReference = (IncomingReference)theEObject;
				T result = caseIncomingReference(incomingReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseModelElement(ModelElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Annotation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Annotation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAnnotation(Annotation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Aspect Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Aspect Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAspectCatalog(AspectCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Package</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Package</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAbstractPackage(AbstractPackage object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Package Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Package Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePackageCatalog(PackageCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Package Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Package Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePackageReference(PackageReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Package</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Package</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePackage(org.nasdanika.sdk.runtime.models.meta.Package object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Classifier</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Classifier</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseClassifier(Classifier object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Class</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Class</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseClass(org.nasdanika.sdk.runtime.models.meta.Class object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Data Type</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Data Type</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDataType(DataType object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Enum</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Enum</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEnum(org.nasdanika.sdk.runtime.models.meta.Enum object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Enum Literal</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Enum Literal</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEnumLiteral(EnumLiteral object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Typed Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Typed Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTypedElement(TypedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Feature</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Feature</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFeature(Feature object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Attribute</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Attribute</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAttribute(Attribute object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseReference(Reference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Operation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Operation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseOperation(Operation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Parameter</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Parameter</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseParameter(Parameter object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Type Parameter</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Type Parameter</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTypeParameter(TypeParameter object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Type Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Type Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTypeReference(TypeReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Classifier Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Classifier Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseClassifierReference(ClassifierReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Type Parameter Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Type Parameter Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTypeParameterReference(TypeParameterReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Primitive Type Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Primitive Type Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePrimitiveTypeReference(PrimitiveTypeReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Union Type Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Union Type Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUnionTypeReference(UnionTypeReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Intersection Type Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Intersection Type Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseIntersectionTypeReference(IntersectionTypeReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Wildcard Type Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Wildcard Type Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseWildcardTypeReference(WildcardTypeReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Opaque Type Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Opaque Type Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseOpaqueTypeReference(OpaqueTypeReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Object</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Object</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseObject(org.nasdanika.sdk.runtime.models.meta.Object object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Incoming Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Incoming Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseIncomingReference(IncomingReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseReferrable(Referrable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStringIdentity(StringIdentity object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDocumented(Documented object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMarked(Marked object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBase_ModelElement(org.nasdanika.sdk.runtime.models.core.base.ModelElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamed(Named object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamedElement(NamedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUndergoer(Undergoer object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Situated</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Situated</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSituated(Situated object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Access Controlled</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Access Controlled</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAccessControlled(AccessControlled object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Sealed Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Sealed Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSealedElement(SealedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Staged</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Staged</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStaged(Staged object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Kinded</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Kinded</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseKinded(Kinded object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Related</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Related</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRelated(Related object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Satisfier</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Satisfier</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSatisfier(Satisfier object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Workable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Workable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseWorkable(Workable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Dimension Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Dimension Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDimensionCatalog(DimensionCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //MetaSwitch
