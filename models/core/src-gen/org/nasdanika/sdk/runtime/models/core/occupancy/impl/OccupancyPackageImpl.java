/**
 */
package org.nasdanika.sdk.runtime.models.core.occupancy.impl;

import java.time.LocalDate;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;

import org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionCatalog;
import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionReference;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.Indeterminacy;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Position;
import org.nasdanika.sdk.runtime.models.core.occupancy.Region;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;
import org.nasdanika.sdk.runtime.models.core.occupancy.Transition;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class OccupancyPackageImpl extends EPackageImpl implements OccupancyPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass abstractDimensionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass dimensionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass positionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass dimensionReferenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass dimensionCatalogEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass coordinateEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass extentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass regionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass occupancyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass situatedEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass transitionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum indeterminacyEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EDataType localDateEDataType = null;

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
	 * @see org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private OccupancyPackageImpl() {
		super(eNS_URI, OccupancyFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link OccupancyPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static OccupancyPackage init() {
		if (isInited) return (OccupancyPackage)EPackage.Registry.INSTANCE.getEPackage(OccupancyPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredOccupancyPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		OccupancyPackageImpl theOccupancyPackage = registeredOccupancyPackage instanceof OccupancyPackageImpl ? (OccupancyPackageImpl)registeredOccupancyPackage : new OccupancyPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		BasePackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();
		ChangePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theOccupancyPackage.createPackageContents();

		// Initialize created meta-data
		theOccupancyPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theOccupancyPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(OccupancyPackage.eNS_URI, theOccupancyPackage);
		return theOccupancyPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAbstractDimension() {
		return abstractDimensionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDimension() {
		return dimensionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getDimension_Unit() {
		return (EAttribute)dimensionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getDimension_Comparator() {
		return (EAttribute)dimensionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDimension_Positions() {
		return (EReference)dimensionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDimension_Comparison() {
		return (EReference)dimensionEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPosition() {
		return positionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPosition_Ordinal() {
		return (EAttribute)positionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDimensionReference() {
		return dimensionReferenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDimensionReference_Target() {
		return (EReference)dimensionReferenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDimensionCatalog() {
		return dimensionCatalogEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getDimensionCatalog_Dimensions() {
		return (EReference)dimensionCatalogEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCoordinate() {
		return coordinateEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCoordinate_Dimension() {
		return (EReference)coordinateEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCoordinate_Value() {
		return (EAttribute)coordinateEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCoordinate_Position() {
		return (EReference)coordinateEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCoordinate_Indeterminacy() {
		return (EAttribute)coordinateEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getExtent() {
		return extentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getExtent_Dimension() {
		return (EReference)extentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getExtent_Start() {
		return (EReference)extentEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getExtent_End() {
		return (EReference)extentEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getExtent_StartExclusive() {
		return (EAttribute)extentEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getExtent_EndExclusive() {
		return (EAttribute)extentEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getRegion() {
		return regionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getRegion_Extents() {
		return (EReference)regionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getOccupancy() {
		return occupancyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getOccupancy_Subject() {
		return (EReference)occupancyEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getOccupancy_Predecessors() {
		return (EReference)occupancyEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSituated() {
		return situatedEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getSituated_Occupancies() {
		return (EReference)situatedEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTransition() {
		return transitionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getIndeterminacy() {
		return indeterminacyEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EDataType getLocalDate() {
		return localDateEDataType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public OccupancyFactory getOccupancyFactory() {
		return (OccupancyFactory)getEFactoryInstance();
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
		abstractDimensionEClass = createEClass(ABSTRACT_DIMENSION);

		dimensionEClass = createEClass(DIMENSION);
		createEAttribute(dimensionEClass, DIMENSION__UNIT);
		createEAttribute(dimensionEClass, DIMENSION__COMPARATOR);
		createEReference(dimensionEClass, DIMENSION__POSITIONS);
		createEReference(dimensionEClass, DIMENSION__COMPARISON);

		positionEClass = createEClass(POSITION);
		createEAttribute(positionEClass, POSITION__ORDINAL);

		dimensionReferenceEClass = createEClass(DIMENSION_REFERENCE);
		createEReference(dimensionReferenceEClass, DIMENSION_REFERENCE__TARGET);

		dimensionCatalogEClass = createEClass(DIMENSION_CATALOG);
		createEReference(dimensionCatalogEClass, DIMENSION_CATALOG__DIMENSIONS);

		coordinateEClass = createEClass(COORDINATE);
		createEReference(coordinateEClass, COORDINATE__DIMENSION);
		createEAttribute(coordinateEClass, COORDINATE__VALUE);
		createEReference(coordinateEClass, COORDINATE__POSITION);
		createEAttribute(coordinateEClass, COORDINATE__INDETERMINACY);

		extentEClass = createEClass(EXTENT);
		createEReference(extentEClass, EXTENT__DIMENSION);
		createEReference(extentEClass, EXTENT__START);
		createEReference(extentEClass, EXTENT__END);
		createEAttribute(extentEClass, EXTENT__START_EXCLUSIVE);
		createEAttribute(extentEClass, EXTENT__END_EXCLUSIVE);

		regionEClass = createEClass(REGION);
		createEReference(regionEClass, REGION__EXTENTS);

		occupancyEClass = createEClass(OCCUPANCY);
		createEReference(occupancyEClass, OCCUPANCY__SUBJECT);
		createEReference(occupancyEClass, OCCUPANCY__PREDECESSORS);

		situatedEClass = createEClass(SITUATED);
		createEReference(situatedEClass, SITUATED__OCCUPANCIES);

		transitionEClass = createEClass(TRANSITION);

		// Create enums
		indeterminacyEEnum = createEEnum(INDETERMINACY);

		// Create data types
		localDateEDataType = createEDataType(LOCAL_DATE);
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
		RelatedPackage theRelatedPackage = (RelatedPackage)EPackage.Registry.INSTANCE.getEPackage(RelatedPackage.eNS_URI);
		ChangePackage theChangePackage = (ChangePackage)EPackage.Registry.INSTANCE.getEPackage(ChangePackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		abstractDimensionEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		dimensionEClass.getESuperTypes().add(this.getAbstractDimension());
		positionEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		dimensionReferenceEClass.getESuperTypes().add(this.getAbstractDimension());
		dimensionCatalogEClass.getESuperTypes().add(theBasePackage.getNamedElement());
		coordinateEClass.getESuperTypes().add(theBasePackage.getModelElement());
		extentEClass.getESuperTypes().add(theBasePackage.getModelElement());
		regionEClass.getESuperTypes().add(theBasePackage.getModelElement());
		occupancyEClass.getESuperTypes().add(this.getRegion());
		occupancyEClass.getESuperTypes().add(theRelatedPackage.getRelated());
		transitionEClass.getESuperTypes().add(theRelatedPackage.getRelationship());
		transitionEClass.getESuperTypes().add(theChangePackage.getChanging());

		// Initialize classes, features, and operations; add parameters
		initEClass(abstractDimensionEClass, AbstractDimension.class, "AbstractDimension", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(dimensionEClass, Dimension.class, "Dimension", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getDimension_Unit(), theEcorePackage.getEString(), "unit", null, 0, 1, Dimension.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getDimension_Comparator(), theEcorePackage.getEString(), "comparator", null, 0, 1, Dimension.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getDimension_Positions(), this.getPosition(), null, "positions", null, 0, -1, Dimension.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getDimension_Comparison(), theBasePackage.getEvaluator(), null, "comparison", null, 0, 1, Dimension.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(positionEClass, Position.class, "Position", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getPosition_Ordinal(), theEcorePackage.getEInt(), "ordinal", null, 0, 1, Position.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(dimensionReferenceEClass, DimensionReference.class, "DimensionReference", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getDimensionReference_Target(), this.getDimension(), null, "target", null, 0, 1, DimensionReference.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(dimensionCatalogEClass, DimensionCatalog.class, "DimensionCatalog", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getDimensionCatalog_Dimensions(), this.getAbstractDimension(), null, "dimensions", null, 0, -1, DimensionCatalog.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(coordinateEClass, Coordinate.class, "Coordinate", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCoordinate_Dimension(), this.getAbstractDimension(), null, "dimension", null, 0, 1, Coordinate.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCoordinate_Value(), theEcorePackage.getEString(), "value", null, 0, 1, Coordinate.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCoordinate_Position(), this.getPosition(), null, "position", null, 0, 1, Coordinate.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCoordinate_Indeterminacy(), this.getIndeterminacy(), "indeterminacy", null, 0, 1, Coordinate.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(extentEClass, Extent.class, "Extent", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getExtent_Dimension(), this.getAbstractDimension(), null, "dimension", null, 0, 1, Extent.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getExtent_Start(), this.getCoordinate(), null, "start", null, 0, 1, Extent.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getExtent_End(), this.getCoordinate(), null, "end", null, 0, 1, Extent.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getExtent_StartExclusive(), theEcorePackage.getEBoolean(), "startExclusive", null, 0, 1, Extent.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getExtent_EndExclusive(), theEcorePackage.getEBoolean(), "endExclusive", null, 0, 1, Extent.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(regionEClass, Region.class, "Region", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRegion_Extents(), this.getExtent(), null, "extents", null, 0, -1, Region.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(occupancyEClass, Occupancy.class, "Occupancy", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getOccupancy_Subject(), this.getSituated(), this.getSituated_Occupancies(), "subject", null, 0, 1, Occupancy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getOccupancy_Predecessors(), this.getOccupancy(), null, "predecessors", null, 0, -1, Occupancy.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(situatedEClass, Situated.class, "Situated", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getSituated_Occupancies(), this.getOccupancy(), this.getOccupancy_Subject(), "occupancies", null, 0, -1, Situated.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(transitionEClass, Transition.class, "Transition", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		// Initialize enums and add enum literals
		initEEnum(indeterminacyEEnum, Indeterminacy.class, "Indeterminacy");
		addEEnumLiteral(indeterminacyEEnum, Indeterminacy.EXACT);
		addEEnumLiteral(indeterminacyEEnum, Indeterminacy.BEFORE);
		addEEnumLiteral(indeterminacyEEnum, Indeterminacy.AFTER);
		addEEnumLiteral(indeterminacyEEnum, Indeterminacy.NOW);
		addEEnumLiteral(indeterminacyEEnum, Indeterminacy.UNKNOWN);

		// Initialize data types
		initEDataType(localDateEDataType, LocalDate.class, "LocalDate", IS_SERIALIZABLE, !IS_GENERATED_INSTANCE_CLASS);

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
			   "documentation", "Where and when: a subject occupies a box in dimensions.\n\nTime is one dimension among others: a jurisdiction, a version, a sensitivity level, a floor\nnumber. A region is a box, at most one extent per dimension, and an occupancy is the recorded\nfact that a subject is in a region. Plans, the current state and history are one model read at\ndifferent coordinates.\n\nRules, from the design:\n  - A dimension that a region does not mention is unconstrained, not unknown.\n  - Whether a bound is inclusive is stored, never assumed.\n  - Shapes are unions of boxes: two occupancies, not a polygon.\n  - Occupancies are records. A correction is a new occupancy that names its predecessors.\n\nAn occupancy is Related, so it can have transitions to other occupancies, and a transition is\nChanging, so it can say what changes in what moves.",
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
		  (localDateEDataType,
		   source,
		   new String[] {
			   "documentation", "* A day, written as an ISO-8601 date such as 2026-11-30.",
			   "create", "<%java.time.LocalDate%> _xifexpression = null;\nif ((it == null))\n{\n\t_xifexpression = null;\n}\nelse\n{\n\t_xifexpression = <%java.time.LocalDate%>.parse(it.trim());\n}\nreturn _xifexpression;",
			   "convert", "<%java.lang.String%> _xifexpression = null;\nif ((it == null))\n{\n\t_xifexpression = null;\n}\nelse\n{\n\t_xifexpression = it.toString();\n}\nreturn _xifexpression;"
		   });
		addAnnotation
		  (abstractDimensionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nWhat a region is measured along: a dimension, or a reference to one in a catalog."
		   });
		addAnnotation
		  (dimensionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nAn ordered axis: calendar time, a version line, a sensitivity ladder."
		   });
		addAnnotation
		  (getDimension_Unit(),
		   source,
		   new String[] {
			   "documentation", "* The unit, where the dimension is measured: UCUM notation. Empty for named positions."
		   });
		addAnnotation
		  (getDimension_Comparator(),
		   source,
		   new String[] {
			   "documentation", "* How text values are ordered: \"iso8601\", \"maven-version\", \"natural\". Resolved as a capability."
		   });
		addAnnotation
		  (getDimension_Positions(),
		   source,
		   new String[] {
			   "documentation", "* Named positions in order, for a dimension that is not measured: public, internal, restricted."
		   });
		addAnnotation
		  (getDimension_Comparison(),
		   source,
		   new String[] {
			   "documentation", "* Orders two coordinates, where neither a comparator nor positions do."
		   });
		addAnnotation
		  (getPosition_Ordinal(),
		   source,
		   new String[] {
			   "documentation", "* The order. Gaps are deliberate, since positions get inserted."
		   });
		addAnnotation
		  (indeterminacyEEnum,
		   source,
		   new String[] {
			   "documentation", "*\nHow a coordinate that is not exactly known is known."
		   });
		addAnnotation
		  (coordinateEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA point on a dimension, as text the dimension interprets, or as a named position."
		   });
		addAnnotation
		  (extentEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA range on one dimension. Without a start it is unbounded below, and without an end unbounded above."
		   });
		addAnnotation
		  (regionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA box: at most one extent per dimension."
		   });
		addAnnotation
		  (occupancyEClass,
		   source,
		   new String[] {
			   "documentation", "*\nThe recorded fact that a subject is in a region."
		   });
		addAnnotation
		  (getOccupancy_Predecessors(),
		   source,
		   new String[] {
			   "documentation", "* The occupancies this one supersedes. What nothing supersedes is current."
		   });
		addAnnotation
		  (situatedEClass,
		   source,
		   new String[] {
			   "documentation", "*\nAn element that is somewhere, at some time."
		   });
		addAnnotation
		  (transitionEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA move from one occupancy to another, with the changes it makes to what moves."
		   });
	}

} //OccupancyPackageImpl
