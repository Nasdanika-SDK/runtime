/**
 */
package org.nasdanika.sdk.runtime.models.core.base.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.util.BasicEList;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.TreeIterator;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.AbstractDocument;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.base.DocumentCatalog;
import org.nasdanika.sdk.runtime.models.core.base.Documented;
import org.nasdanika.sdk.runtime.models.core.base.Marked;
import org.nasdanika.sdk.runtime.models.core.base.Marker;
import org.nasdanika.sdk.runtime.models.core.base.Named;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Document Catalog</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.DocumentCatalogImpl#getId <em>Id</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.DocumentCatalogImpl#getName <em>Name</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.DocumentCatalogImpl#getMarkers <em>Markers</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.DocumentCatalogImpl#getSummary <em>Summary</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.DocumentCatalogImpl#getDocumentation <em>Documentation</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.DocumentCatalogImpl#getDocuments <em>Documents</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class DocumentCatalogImpl extends MinimalEObjectImpl.Container implements DocumentCatalog {
	/**
	 * The default value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected static final String ID_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getSummary() <em>Summary</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSummary()
	 * @generated
	 * @ordered
	 */
	protected static final String SUMMARY_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DocumentCatalogImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BasePackage.Literals.DOCUMENT_CATALOG;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected int eStaticFeatureCount() {
		return 0;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getId() {
		return (String)eDynamicGet(BasePackage.DOCUMENT_CATALOG__ID, BasePackage.Literals.STRING_IDENTITY__ID, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setId(String newId) {
		eDynamicSet(BasePackage.DOCUMENT_CATALOG__ID, BasePackage.Literals.STRING_IDENTITY__ID, newId);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getName() {
		return (String)eDynamicGet(BasePackage.DOCUMENT_CATALOG__NAME, BasePackage.Literals.NAMED__NAME, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setName(String newName) {
		eDynamicSet(BasePackage.DOCUMENT_CATALOG__NAME, BasePackage.Literals.NAMED__NAME, newName);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Marker> getMarkers() {
		return (EList<Marker>)eDynamicGet(BasePackage.DOCUMENT_CATALOG__MARKERS, BasePackage.Literals.MARKED__MARKERS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getSummary() {
		return (String)eDynamicGet(BasePackage.DOCUMENT_CATALOG__SUMMARY, BasePackage.Literals.ABSTRACT_DOCUMENT__SUMMARY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSummary(String newSummary) {
		eDynamicSet(BasePackage.DOCUMENT_CATALOG__SUMMARY, BasePackage.Literals.ABSTRACT_DOCUMENT__SUMMARY, newSummary);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractDocument getDocumentation() {
		return (AbstractDocument)eDynamicGet(BasePackage.DOCUMENT_CATALOG__DOCUMENTATION, BasePackage.Literals.DOCUMENTED__DOCUMENTATION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractDocument basicGetDocumentation() {
		return (AbstractDocument)eDynamicGet(BasePackage.DOCUMENT_CATALOG__DOCUMENTATION, BasePackage.Literals.DOCUMENTED__DOCUMENTATION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetDocumentation(AbstractDocument newDocumentation, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newDocumentation, BasePackage.DOCUMENT_CATALOG__DOCUMENTATION, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDocumentation(AbstractDocument newDocumentation) {
		eDynamicSet(BasePackage.DOCUMENT_CATALOG__DOCUMENTATION, BasePackage.Literals.DOCUMENTED__DOCUMENTATION, newDocumentation);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractDocument> getDocuments() {
		return (EList<AbstractDocument>)eDynamicGet(BasePackage.DOCUMENT_CATALOG__DOCUMENTS, BasePackage.Literals.DOCUMENTED__DOCUMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getDocumentationText() {
		return org.nasdanika.sdk.runtime.models.core.util.DocumentSupport.getDocumentationText(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDocumentation(final String text) {
		org.nasdanika.sdk.runtime.models.core.util.DocumentSupport.setDocumentation(this, text);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void collect(final Object source, final EReference eReference, final EList<EObject> accumulator) {
		boolean _isInstance = eReference.getEContainingClass().isInstance(source);
		if (_isInstance) {
			final Object value = ((EObject) source).eGet(eReference);
			boolean _isMany = eReference.isMany();
			if (_isMany) {
				boolean _contains = ((Collection<?>) value).contains(this);
				if (_contains) {
					accumulator.add(((EObject) source));
				}
			}
			else {
				if ((value == this)) {
					accumulator.add(((EObject) source));
				}
			}
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<EObject> getReferrers(final EReference eReference) {
		final BasicEList<EObject> ret = new BasicEList<EObject>();
		final Resource res = this.eResource();
		TreeIterator<?> cit = null;
		if ((res == null)) {
			EObject root = this;
			EObject rc = null;
			while (((rc = root.eContainer()) != null)) {
				root = rc;
			}
			if ((root != null)) {
				this.collect(root, eReference, ret);
				cit = root.eAllContents();
			}
		}
		else {
			final ResourceSet rSet = res.getResourceSet();
			TreeIterator<? extends Notifier> _xifexpression = null;
			if ((rSet == null)) {
				_xifexpression = res.getAllContents();
			}
			else {
				_xifexpression = rSet.getAllContents();
			}
			cit = _xifexpression;
		}
		if ((cit != null)) {
			while (cit.hasNext()) {
				this.collect(cit.next(), eReference, ret);
			}
		}
		return ret;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case BasePackage.DOCUMENT_CATALOG__MARKERS:
				return ((InternalEList<?>)getMarkers()).basicRemove(otherEnd, msgs);
			case BasePackage.DOCUMENT_CATALOG__DOCUMENTATION:
				return basicSetDocumentation(null, msgs);
			case BasePackage.DOCUMENT_CATALOG__DOCUMENTS:
				return ((InternalEList<?>)getDocuments()).basicRemove(otherEnd, msgs);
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
			case BasePackage.DOCUMENT_CATALOG__ID:
				return getId();
			case BasePackage.DOCUMENT_CATALOG__NAME:
				return getName();
			case BasePackage.DOCUMENT_CATALOG__MARKERS:
				return getMarkers();
			case BasePackage.DOCUMENT_CATALOG__SUMMARY:
				return getSummary();
			case BasePackage.DOCUMENT_CATALOG__DOCUMENTATION:
				if (resolve) return getDocumentation();
				return basicGetDocumentation();
			case BasePackage.DOCUMENT_CATALOG__DOCUMENTS:
				return getDocuments();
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
			case BasePackage.DOCUMENT_CATALOG__ID:
				setId((String)newValue);
				return;
			case BasePackage.DOCUMENT_CATALOG__NAME:
				setName((String)newValue);
				return;
			case BasePackage.DOCUMENT_CATALOG__MARKERS:
				getMarkers().clear();
				getMarkers().addAll((Collection<? extends Marker>)newValue);
				return;
			case BasePackage.DOCUMENT_CATALOG__SUMMARY:
				setSummary((String)newValue);
				return;
			case BasePackage.DOCUMENT_CATALOG__DOCUMENTATION:
				setDocumentation((AbstractDocument)newValue);
				return;
			case BasePackage.DOCUMENT_CATALOG__DOCUMENTS:
				getDocuments().clear();
				getDocuments().addAll((Collection<? extends AbstractDocument>)newValue);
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
			case BasePackage.DOCUMENT_CATALOG__ID:
				setId(ID_EDEFAULT);
				return;
			case BasePackage.DOCUMENT_CATALOG__NAME:
				setName(NAME_EDEFAULT);
				return;
			case BasePackage.DOCUMENT_CATALOG__MARKERS:
				getMarkers().clear();
				return;
			case BasePackage.DOCUMENT_CATALOG__SUMMARY:
				setSummary(SUMMARY_EDEFAULT);
				return;
			case BasePackage.DOCUMENT_CATALOG__DOCUMENTATION:
				setDocumentation((AbstractDocument)null);
				return;
			case BasePackage.DOCUMENT_CATALOG__DOCUMENTS:
				getDocuments().clear();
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
			case BasePackage.DOCUMENT_CATALOG__ID:
				return ID_EDEFAULT == null ? getId() != null : !ID_EDEFAULT.equals(getId());
			case BasePackage.DOCUMENT_CATALOG__NAME:
				return NAME_EDEFAULT == null ? getName() != null : !NAME_EDEFAULT.equals(getName());
			case BasePackage.DOCUMENT_CATALOG__MARKERS:
				return !getMarkers().isEmpty();
			case BasePackage.DOCUMENT_CATALOG__SUMMARY:
				return SUMMARY_EDEFAULT == null ? getSummary() != null : !SUMMARY_EDEFAULT.equals(getSummary());
			case BasePackage.DOCUMENT_CATALOG__DOCUMENTATION:
				return basicGetDocumentation() != null;
			case BasePackage.DOCUMENT_CATALOG__DOCUMENTS:
				return !getDocuments().isEmpty();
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
		if (baseClass == Named.class) {
			switch (derivedFeatureID) {
				case BasePackage.DOCUMENT_CATALOG__NAME: return BasePackage.NAMED__NAME;
				default: return -1;
			}
		}
		if (baseClass == Marked.class) {
			switch (derivedFeatureID) {
				case BasePackage.DOCUMENT_CATALOG__MARKERS: return BasePackage.MARKED__MARKERS;
				default: return -1;
			}
		}
		if (baseClass == Documented.class) {
			switch (derivedFeatureID) {
				case BasePackage.DOCUMENT_CATALOG__DOCUMENTATION: return BasePackage.DOCUMENTED__DOCUMENTATION;
				case BasePackage.DOCUMENT_CATALOG__DOCUMENTS: return BasePackage.DOCUMENTED__DOCUMENTS;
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
		if (baseClass == Named.class) {
			switch (baseFeatureID) {
				case BasePackage.NAMED__NAME: return BasePackage.DOCUMENT_CATALOG__NAME;
				default: return -1;
			}
		}
		if (baseClass == Marked.class) {
			switch (baseFeatureID) {
				case BasePackage.MARKED__MARKERS: return BasePackage.DOCUMENT_CATALOG__MARKERS;
				default: return -1;
			}
		}
		if (baseClass == Documented.class) {
			switch (baseFeatureID) {
				case BasePackage.DOCUMENTED__DOCUMENTATION: return BasePackage.DOCUMENT_CATALOG__DOCUMENTATION;
				case BasePackage.DOCUMENTED__DOCUMENTS: return BasePackage.DOCUMENT_CATALOG__DOCUMENTS;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedOperationID(int baseOperationID, Class<?> baseClass) {
		if (baseClass == Named.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Marked.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Documented.class) {
			switch (baseOperationID) {
				case BasePackage.DOCUMENTED___GET_DOCUMENTATION_TEXT: return BasePackage.DOCUMENT_CATALOG___GET_DOCUMENTATION_TEXT;
				case BasePackage.DOCUMENTED___SET_DOCUMENTATION__STRING: return BasePackage.DOCUMENT_CATALOG___SET_DOCUMENTATION__STRING;
				default: return -1;
			}
		}
		return super.eDerivedOperationID(baseOperationID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case BasePackage.DOCUMENT_CATALOG___GET_DOCUMENTATION_TEXT:
				return getDocumentationText();
			case BasePackage.DOCUMENT_CATALOG___SET_DOCUMENTATION__STRING:
				setDocumentation((String)arguments.get(0));
				return null;
			case BasePackage.DOCUMENT_CATALOG___COLLECT__OBJECT_EREFERENCE_ELIST:
				collect(arguments.get(0), (EReference)arguments.get(1), (EList<EObject>)arguments.get(2));
				return null;
			case BasePackage.DOCUMENT_CATALOG___GET_REFERRERS__EREFERENCE:
				return getReferrers((EReference)arguments.get(0));
		}
		return super.eInvoke(operationID, arguments);
	}

} //DocumentCatalogImpl
