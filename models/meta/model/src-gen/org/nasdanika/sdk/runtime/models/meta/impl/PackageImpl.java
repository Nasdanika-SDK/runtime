/**
 */
package org.nasdanika.sdk.runtime.models.meta.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.kind.KindCatalog;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;

import org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionCatalog;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;

import org.nasdanika.sdk.runtime.models.core.requirement.VerificationMethodCatalog;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;

import org.nasdanika.sdk.runtime.models.meta.AspectCatalog;
import org.nasdanika.sdk.runtime.models.meta.Classifier;
import org.nasdanika.sdk.runtime.models.meta.MetaPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Package</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.PackageImpl#getDimensions <em>Dimensions</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.PackageImpl#getElementLifecycles <em>Element Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.PackageImpl#getActors <em>Actors</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.PackageImpl#getKindCatalogs <em>Kind Catalogs</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.PackageImpl#getVerificationMethodCatalogs <em>Verification Method Catalogs</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.PackageImpl#getPrefix <em>Prefix</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.PackageImpl#getVersion <em>Version</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.meta.impl.PackageImpl#getClassifiers <em>Classifiers</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PackageImpl extends AbstractPackageImpl implements org.nasdanika.sdk.runtime.models.meta.Package {
	/**
	 * The default value of the '{@link #getPrefix() <em>Prefix</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPrefix()
	 * @generated
	 * @ordered
	 */
	protected static final String PREFIX_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getVersion() <em>Version</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVersion()
	 * @generated
	 * @ordered
	 */
	protected static final String VERSION_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PackageImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MetaPackage.Literals.PACKAGE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractDimension> getDimensions() {
		return (EList<AbstractDimension>)eDynamicGet(MetaPackage.PACKAGE__DIMENSIONS, OccupancyPackage.Literals.DIMENSION_CATALOG__DIMENSIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getElementLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(MetaPackage.PACKAGE__ELEMENT_LIFECYCLES, MetaPackage.Literals.ASPECT_CATALOG__ELEMENT_LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractActor> getActors() {
		return (EList<AbstractActor>)eDynamicGet(MetaPackage.PACKAGE__ACTORS, MetaPackage.Literals.ASPECT_CATALOG__ACTORS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<KindCatalog> getKindCatalogs() {
		return (EList<KindCatalog>)eDynamicGet(MetaPackage.PACKAGE__KIND_CATALOGS, MetaPackage.Literals.ASPECT_CATALOG__KIND_CATALOGS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VerificationMethodCatalog> getVerificationMethodCatalogs() {
		return (EList<VerificationMethodCatalog>)eDynamicGet(MetaPackage.PACKAGE__VERIFICATION_METHOD_CATALOGS, MetaPackage.Literals.ASPECT_CATALOG__VERIFICATION_METHOD_CATALOGS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getPrefix() {
		return (String)eDynamicGet(MetaPackage.PACKAGE__PREFIX, MetaPackage.Literals.PACKAGE__PREFIX, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setPrefix(String newPrefix) {
		eDynamicSet(MetaPackage.PACKAGE__PREFIX, MetaPackage.Literals.PACKAGE__PREFIX, newPrefix);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getVersion() {
		return (String)eDynamicGet(MetaPackage.PACKAGE__VERSION, MetaPackage.Literals.PACKAGE__VERSION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setVersion(String newVersion) {
		eDynamicSet(MetaPackage.PACKAGE__VERSION, MetaPackage.Literals.PACKAGE__VERSION, newVersion);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Classifier> getClassifiers() {
		return (EList<Classifier>)eDynamicGet(MetaPackage.PACKAGE__CLASSIFIERS, MetaPackage.Literals.PACKAGE__CLASSIFIERS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MetaPackage.PACKAGE__DIMENSIONS:
				return ((InternalEList<?>)getDimensions()).basicRemove(otherEnd, msgs);
			case MetaPackage.PACKAGE__ELEMENT_LIFECYCLES:
				return ((InternalEList<?>)getElementLifecycles()).basicRemove(otherEnd, msgs);
			case MetaPackage.PACKAGE__ACTORS:
				return ((InternalEList<?>)getActors()).basicRemove(otherEnd, msgs);
			case MetaPackage.PACKAGE__KIND_CATALOGS:
				return ((InternalEList<?>)getKindCatalogs()).basicRemove(otherEnd, msgs);
			case MetaPackage.PACKAGE__VERIFICATION_METHOD_CATALOGS:
				return ((InternalEList<?>)getVerificationMethodCatalogs()).basicRemove(otherEnd, msgs);
			case MetaPackage.PACKAGE__CLASSIFIERS:
				return ((InternalEList<?>)getClassifiers()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MetaPackage.PACKAGE__DIMENSIONS:
				return getDimensions();
			case MetaPackage.PACKAGE__ELEMENT_LIFECYCLES:
				return getElementLifecycles();
			case MetaPackage.PACKAGE__ACTORS:
				return getActors();
			case MetaPackage.PACKAGE__KIND_CATALOGS:
				return getKindCatalogs();
			case MetaPackage.PACKAGE__VERIFICATION_METHOD_CATALOGS:
				return getVerificationMethodCatalogs();
			case MetaPackage.PACKAGE__PREFIX:
				return getPrefix();
			case MetaPackage.PACKAGE__VERSION:
				return getVersion();
			case MetaPackage.PACKAGE__CLASSIFIERS:
				return getClassifiers();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case MetaPackage.PACKAGE__DIMENSIONS:
				getDimensions().clear();
				getDimensions().addAll((Collection<? extends AbstractDimension>)newValue);
				return;
			case MetaPackage.PACKAGE__ELEMENT_LIFECYCLES:
				getElementLifecycles().clear();
				getElementLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case MetaPackage.PACKAGE__ACTORS:
				getActors().clear();
				getActors().addAll((Collection<? extends AbstractActor>)newValue);
				return;
			case MetaPackage.PACKAGE__KIND_CATALOGS:
				getKindCatalogs().clear();
				getKindCatalogs().addAll((Collection<? extends KindCatalog>)newValue);
				return;
			case MetaPackage.PACKAGE__VERIFICATION_METHOD_CATALOGS:
				getVerificationMethodCatalogs().clear();
				getVerificationMethodCatalogs().addAll((Collection<? extends VerificationMethodCatalog>)newValue);
				return;
			case MetaPackage.PACKAGE__PREFIX:
				setPrefix((String)newValue);
				return;
			case MetaPackage.PACKAGE__VERSION:
				setVersion((String)newValue);
				return;
			case MetaPackage.PACKAGE__CLASSIFIERS:
				getClassifiers().clear();
				getClassifiers().addAll((Collection<? extends Classifier>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case MetaPackage.PACKAGE__DIMENSIONS:
				getDimensions().clear();
				return;
			case MetaPackage.PACKAGE__ELEMENT_LIFECYCLES:
				getElementLifecycles().clear();
				return;
			case MetaPackage.PACKAGE__ACTORS:
				getActors().clear();
				return;
			case MetaPackage.PACKAGE__KIND_CATALOGS:
				getKindCatalogs().clear();
				return;
			case MetaPackage.PACKAGE__VERIFICATION_METHOD_CATALOGS:
				getVerificationMethodCatalogs().clear();
				return;
			case MetaPackage.PACKAGE__PREFIX:
				setPrefix(PREFIX_EDEFAULT);
				return;
			case MetaPackage.PACKAGE__VERSION:
				setVersion(VERSION_EDEFAULT);
				return;
			case MetaPackage.PACKAGE__CLASSIFIERS:
				getClassifiers().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case MetaPackage.PACKAGE__DIMENSIONS:
				return !getDimensions().isEmpty();
			case MetaPackage.PACKAGE__ELEMENT_LIFECYCLES:
				return !getElementLifecycles().isEmpty();
			case MetaPackage.PACKAGE__ACTORS:
				return !getActors().isEmpty();
			case MetaPackage.PACKAGE__KIND_CATALOGS:
				return !getKindCatalogs().isEmpty();
			case MetaPackage.PACKAGE__VERIFICATION_METHOD_CATALOGS:
				return !getVerificationMethodCatalogs().isEmpty();
			case MetaPackage.PACKAGE__PREFIX:
				return PREFIX_EDEFAULT == null ? getPrefix() != null : !PREFIX_EDEFAULT.equals(getPrefix());
			case MetaPackage.PACKAGE__VERSION:
				return VERSION_EDEFAULT == null ? getVersion() != null : !VERSION_EDEFAULT.equals(getVersion());
			case MetaPackage.PACKAGE__CLASSIFIERS:
				return !getClassifiers().isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == DimensionCatalog.class) {
			switch (derivedFeatureID) {
				case MetaPackage.PACKAGE__DIMENSIONS: return OccupancyPackage.DIMENSION_CATALOG__DIMENSIONS;
				default: return -1;
			}
		}
		if (baseClass == AspectCatalog.class) {
			switch (derivedFeatureID) {
				case MetaPackage.PACKAGE__ELEMENT_LIFECYCLES: return MetaPackage.ASPECT_CATALOG__ELEMENT_LIFECYCLES;
				case MetaPackage.PACKAGE__ACTORS: return MetaPackage.ASPECT_CATALOG__ACTORS;
				case MetaPackage.PACKAGE__KIND_CATALOGS: return MetaPackage.ASPECT_CATALOG__KIND_CATALOGS;
				case MetaPackage.PACKAGE__VERIFICATION_METHOD_CATALOGS: return MetaPackage.ASPECT_CATALOG__VERIFICATION_METHOD_CATALOGS;
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == DimensionCatalog.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.DIMENSION_CATALOG__DIMENSIONS: return MetaPackage.PACKAGE__DIMENSIONS;
				default: return -1;
			}
		}
		if (baseClass == AspectCatalog.class) {
			switch (baseFeatureID) {
				case MetaPackage.ASPECT_CATALOG__ELEMENT_LIFECYCLES: return MetaPackage.PACKAGE__ELEMENT_LIFECYCLES;
				case MetaPackage.ASPECT_CATALOG__ACTORS: return MetaPackage.PACKAGE__ACTORS;
				case MetaPackage.ASPECT_CATALOG__KIND_CATALOGS: return MetaPackage.PACKAGE__KIND_CATALOGS;
				case MetaPackage.ASPECT_CATALOG__VERIFICATION_METHOD_CATALOGS: return MetaPackage.PACKAGE__VERIFICATION_METHOD_CATALOGS;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

} //PackageImpl
