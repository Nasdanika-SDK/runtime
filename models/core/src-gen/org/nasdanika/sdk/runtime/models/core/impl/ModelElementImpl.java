/**
 */
package org.nasdanika.sdk.runtime.models.core.impl;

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

import org.nasdanika.sdk.runtime.models.core.AbstractDocument;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.Documented;
import org.nasdanika.sdk.runtime.models.core.Marked;
import org.nasdanika.sdk.runtime.models.core.Marker;
import org.nasdanika.sdk.runtime.models.core.ModelElement;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Model Element</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getId <em>Id</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getDocumentation <em>Documentation</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getDocuments <em>Documents</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getMarkers <em>Markers</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getIcon <em>Icon</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getUris <em>Uris</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class ModelElementImpl extends MinimalEObjectImpl.Container implements ModelElement {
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
	 * The default value of the '{@link #getIcon() <em>Icon</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIcon()
	 * @generated
	 * @ordered
	 */
	protected static final String ICON_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ModelElementImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CorePackage.Literals.MODEL_ELEMENT;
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
		return (String)eDynamicGet(CorePackage.MODEL_ELEMENT__ID, CorePackage.Literals.STRING_IDENTITY__ID, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setId(String newId) {
		eDynamicSet(CorePackage.MODEL_ELEMENT__ID, CorePackage.Literals.STRING_IDENTITY__ID, newId);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractDocument getDocumentation() {
		return (AbstractDocument)eDynamicGet(CorePackage.MODEL_ELEMENT__DOCUMENTATION, CorePackage.Literals.DOCUMENTED__DOCUMENTATION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractDocument basicGetDocumentation() {
		return (AbstractDocument)eDynamicGet(CorePackage.MODEL_ELEMENT__DOCUMENTATION, CorePackage.Literals.DOCUMENTED__DOCUMENTATION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetDocumentation(AbstractDocument newDocumentation, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newDocumentation, CorePackage.MODEL_ELEMENT__DOCUMENTATION, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDocumentation(AbstractDocument newDocumentation) {
		eDynamicSet(CorePackage.MODEL_ELEMENT__DOCUMENTATION, CorePackage.Literals.DOCUMENTED__DOCUMENTATION, newDocumentation);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractDocument> getDocuments() {
		return (EList<AbstractDocument>)eDynamicGet(CorePackage.MODEL_ELEMENT__DOCUMENTS, CorePackage.Literals.DOCUMENTED__DOCUMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Marker> getMarkers() {
		return (EList<Marker>)eDynamicGet(CorePackage.MODEL_ELEMENT__MARKERS, CorePackage.Literals.MARKED__MARKERS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getIcon() {
		return (String)eDynamicGet(CorePackage.MODEL_ELEMENT__ICON, CorePackage.Literals.MODEL_ELEMENT__ICON, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setIcon(String newIcon) {
		eDynamicSet(CorePackage.MODEL_ELEMENT__ICON, CorePackage.Literals.MODEL_ELEMENT__ICON, newIcon);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<String> getUris() {
		return (EList<String>)eDynamicGet(CorePackage.MODEL_ELEMENT__URIS, CorePackage.Literals.MODEL_ELEMENT__URIS, true, true);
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
			case CorePackage.MODEL_ELEMENT__DOCUMENTATION:
				return basicSetDocumentation(null, msgs);
			case CorePackage.MODEL_ELEMENT__DOCUMENTS:
				return ((InternalEList<?>)getDocuments()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__MARKERS:
				return ((InternalEList<?>)getMarkers()).basicRemove(otherEnd, msgs);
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
			case CorePackage.MODEL_ELEMENT__ID:
				return getId();
			case CorePackage.MODEL_ELEMENT__DOCUMENTATION:
				if (resolve) return getDocumentation();
				return basicGetDocumentation();
			case CorePackage.MODEL_ELEMENT__DOCUMENTS:
				return getDocuments();
			case CorePackage.MODEL_ELEMENT__MARKERS:
				return getMarkers();
			case CorePackage.MODEL_ELEMENT__ICON:
				return getIcon();
			case CorePackage.MODEL_ELEMENT__URIS:
				return getUris();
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
			case CorePackage.MODEL_ELEMENT__ID:
				setId((String)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__DOCUMENTATION:
				setDocumentation((AbstractDocument)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__DOCUMENTS:
				getDocuments().clear();
				getDocuments().addAll((Collection<? extends AbstractDocument>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__MARKERS:
				getMarkers().clear();
				getMarkers().addAll((Collection<? extends Marker>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__ICON:
				setIcon((String)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__URIS:
				getUris().clear();
				getUris().addAll((Collection<? extends String>)newValue);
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
			case CorePackage.MODEL_ELEMENT__ID:
				setId(ID_EDEFAULT);
				return;
			case CorePackage.MODEL_ELEMENT__DOCUMENTATION:
				setDocumentation((AbstractDocument)null);
				return;
			case CorePackage.MODEL_ELEMENT__DOCUMENTS:
				getDocuments().clear();
				return;
			case CorePackage.MODEL_ELEMENT__MARKERS:
				getMarkers().clear();
				return;
			case CorePackage.MODEL_ELEMENT__ICON:
				setIcon(ICON_EDEFAULT);
				return;
			case CorePackage.MODEL_ELEMENT__URIS:
				getUris().clear();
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
			case CorePackage.MODEL_ELEMENT__ID:
				return ID_EDEFAULT == null ? getId() != null : !ID_EDEFAULT.equals(getId());
			case CorePackage.MODEL_ELEMENT__DOCUMENTATION:
				return basicGetDocumentation() != null;
			case CorePackage.MODEL_ELEMENT__DOCUMENTS:
				return !getDocuments().isEmpty();
			case CorePackage.MODEL_ELEMENT__MARKERS:
				return !getMarkers().isEmpty();
			case CorePackage.MODEL_ELEMENT__ICON:
				return ICON_EDEFAULT == null ? getIcon() != null : !ICON_EDEFAULT.equals(getIcon());
			case CorePackage.MODEL_ELEMENT__URIS:
				return !getUris().isEmpty();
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
		if (baseClass == Documented.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__DOCUMENTATION: return CorePackage.DOCUMENTED__DOCUMENTATION;
				case CorePackage.MODEL_ELEMENT__DOCUMENTS: return CorePackage.DOCUMENTED__DOCUMENTS;
				default: return -1;
			}
		}
		if (baseClass == Marked.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__MARKERS: return CorePackage.MARKED__MARKERS;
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
		if (baseClass == Documented.class) {
			switch (baseFeatureID) {
				case CorePackage.DOCUMENTED__DOCUMENTATION: return CorePackage.MODEL_ELEMENT__DOCUMENTATION;
				case CorePackage.DOCUMENTED__DOCUMENTS: return CorePackage.MODEL_ELEMENT__DOCUMENTS;
				default: return -1;
			}
		}
		if (baseClass == Marked.class) {
			switch (baseFeatureID) {
				case CorePackage.MARKED__MARKERS: return CorePackage.MODEL_ELEMENT__MARKERS;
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
		if (baseClass == Documented.class) {
			switch (baseOperationID) {
				case CorePackage.DOCUMENTED___GET_DOCUMENTATION_TEXT: return CorePackage.MODEL_ELEMENT___GET_DOCUMENTATION_TEXT;
				case CorePackage.DOCUMENTED___SET_DOCUMENTATION__STRING: return CorePackage.MODEL_ELEMENT___SET_DOCUMENTATION__STRING;
				default: return -1;
			}
		}
		if (baseClass == Marked.class) {
			switch (baseOperationID) {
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
			case CorePackage.MODEL_ELEMENT___GET_DOCUMENTATION_TEXT:
				return getDocumentationText();
			case CorePackage.MODEL_ELEMENT___SET_DOCUMENTATION__STRING:
				setDocumentation((String)arguments.get(0));
				return null;
			case CorePackage.MODEL_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST:
				collect(arguments.get(0), (EReference)arguments.get(1), (EList<EObject>)arguments.get(2));
				return null;
			case CorePackage.MODEL_ELEMENT___GET_REFERRERS__EREFERENCE:
				return getReferrers((EReference)arguments.get(0));
		}
		return super.eInvoke(operationID, arguments);
	}

} //ModelElementImpl
