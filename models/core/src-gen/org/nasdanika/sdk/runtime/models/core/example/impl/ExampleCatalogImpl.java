/**
 */
package org.nasdanika.sdk.runtime.models.core.example.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.example.Example;
import org.nasdanika.sdk.runtime.models.core.example.ExampleCatalog;
import org.nasdanika.sdk.runtime.models.core.example.ExamplePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Catalog</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleCatalogImpl#getExamples <em>Examples</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.example.impl.ExampleCatalogImpl#getCatalogs <em>Catalogs</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ExampleCatalogImpl extends NamedElementImpl implements ExampleCatalog {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ExampleCatalogImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ExamplePackage.Literals.EXAMPLE_CATALOG;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Example> getExamples() {
		return (EList<Example>)eDynamicGet(ExamplePackage.EXAMPLE_CATALOG__EXAMPLES, ExamplePackage.Literals.EXAMPLE_CATALOG__EXAMPLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<ExampleCatalog> getCatalogs() {
		return (EList<ExampleCatalog>)eDynamicGet(ExamplePackage.EXAMPLE_CATALOG__CATALOGS, ExamplePackage.Literals.EXAMPLE_CATALOG__CATALOGS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ExamplePackage.EXAMPLE_CATALOG__EXAMPLES:
				return ((InternalEList<?>)getExamples()).basicRemove(otherEnd, msgs);
			case ExamplePackage.EXAMPLE_CATALOG__CATALOGS:
				return ((InternalEList<?>)getCatalogs()).basicRemove(otherEnd, msgs);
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
			case ExamplePackage.EXAMPLE_CATALOG__EXAMPLES:
				return getExamples();
			case ExamplePackage.EXAMPLE_CATALOG__CATALOGS:
				return getCatalogs();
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
			case ExamplePackage.EXAMPLE_CATALOG__EXAMPLES:
				getExamples().clear();
				getExamples().addAll((Collection<? extends Example>)newValue);
				return;
			case ExamplePackage.EXAMPLE_CATALOG__CATALOGS:
				getCatalogs().clear();
				getCatalogs().addAll((Collection<? extends ExampleCatalog>)newValue);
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
			case ExamplePackage.EXAMPLE_CATALOG__EXAMPLES:
				getExamples().clear();
				return;
			case ExamplePackage.EXAMPLE_CATALOG__CATALOGS:
				getCatalogs().clear();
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
			case ExamplePackage.EXAMPLE_CATALOG__EXAMPLES:
				return !getExamples().isEmpty();
			case ExamplePackage.EXAMPLE_CATALOG__CATALOGS:
				return !getCatalogs().isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ExampleCatalogImpl
