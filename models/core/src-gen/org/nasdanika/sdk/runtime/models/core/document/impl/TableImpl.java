/**
 */
package org.nasdanika.sdk.runtime.models.core.document.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.document.AbstractFrame;
import org.nasdanika.sdk.runtime.models.core.document.DocumentPackage;
import org.nasdanika.sdk.runtime.models.core.document.Row;
import org.nasdanika.sdk.runtime.models.core.document.Table;

import org.nasdanika.sdk.runtime.models.core.enterprise.Representation;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Table</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.impl.TableImpl#getTitle <em>Title</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.impl.TableImpl#getHeader <em>Header</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.impl.TableImpl#getRows <em>Rows</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.document.impl.TableImpl#getData <em>Data</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TableImpl extends BlockImpl implements Table {
	/**
	 * The default value of the '{@link #getTitle() <em>Title</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitle()
	 * @generated
	 * @ordered
	 */
	protected static final String TITLE_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TableImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return DocumentPackage.Literals.TABLE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getTitle() {
		return (String)eDynamicGet(DocumentPackage.TABLE__TITLE, DocumentPackage.Literals.TABLE__TITLE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setTitle(String newTitle) {
		eDynamicSet(DocumentPackage.TABLE__TITLE, DocumentPackage.Literals.TABLE__TITLE, newTitle);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Representation> getHeader() {
		return (EList<Representation>)eDynamicGet(DocumentPackage.TABLE__HEADER, DocumentPackage.Literals.TABLE__HEADER, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Row> getRows() {
		return (EList<Row>)eDynamicGet(DocumentPackage.TABLE__ROWS, DocumentPackage.Literals.TABLE__ROWS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractFrame getData() {
		return (AbstractFrame)eDynamicGet(DocumentPackage.TABLE__DATA, DocumentPackage.Literals.TABLE__DATA, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractFrame basicGetData() {
		return (AbstractFrame)eDynamicGet(DocumentPackage.TABLE__DATA, DocumentPackage.Literals.TABLE__DATA, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetData(AbstractFrame newData, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newData, DocumentPackage.TABLE__DATA, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setData(AbstractFrame newData) {
		eDynamicSet(DocumentPackage.TABLE__DATA, DocumentPackage.Literals.TABLE__DATA, newData);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case DocumentPackage.TABLE__HEADER:
				return ((InternalEList<?>)getHeader()).basicRemove(otherEnd, msgs);
			case DocumentPackage.TABLE__ROWS:
				return ((InternalEList<?>)getRows()).basicRemove(otherEnd, msgs);
			case DocumentPackage.TABLE__DATA:
				return basicSetData(null, msgs);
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
			case DocumentPackage.TABLE__TITLE:
				return getTitle();
			case DocumentPackage.TABLE__HEADER:
				return getHeader();
			case DocumentPackage.TABLE__ROWS:
				return getRows();
			case DocumentPackage.TABLE__DATA:
				if (resolve) return getData();
				return basicGetData();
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
			case DocumentPackage.TABLE__TITLE:
				setTitle((String)newValue);
				return;
			case DocumentPackage.TABLE__HEADER:
				getHeader().clear();
				getHeader().addAll((Collection<? extends Representation>)newValue);
				return;
			case DocumentPackage.TABLE__ROWS:
				getRows().clear();
				getRows().addAll((Collection<? extends Row>)newValue);
				return;
			case DocumentPackage.TABLE__DATA:
				setData((AbstractFrame)newValue);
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
			case DocumentPackage.TABLE__TITLE:
				setTitle(TITLE_EDEFAULT);
				return;
			case DocumentPackage.TABLE__HEADER:
				getHeader().clear();
				return;
			case DocumentPackage.TABLE__ROWS:
				getRows().clear();
				return;
			case DocumentPackage.TABLE__DATA:
				setData((AbstractFrame)null);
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
			case DocumentPackage.TABLE__TITLE:
				return TITLE_EDEFAULT == null ? getTitle() != null : !TITLE_EDEFAULT.equals(getTitle());
			case DocumentPackage.TABLE__HEADER:
				return !getHeader().isEmpty();
			case DocumentPackage.TABLE__ROWS:
				return !getRows().isEmpty();
			case DocumentPackage.TABLE__DATA:
				return basicGetData() != null;
		}
		return super.eIsSet(featureID);
	}

} //TableImpl
