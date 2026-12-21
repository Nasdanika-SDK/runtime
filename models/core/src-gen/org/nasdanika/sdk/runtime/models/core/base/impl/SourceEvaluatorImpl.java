/**
 */
package org.nasdanika.sdk.runtime.models.core.base.impl;

import java.lang.reflect.InvocationTargetException;

import java.util.Collection;
import java.util.Map;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.base.AbstractDocument;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.base.Marked;
import org.nasdanika.sdk.runtime.models.core.base.Marker;
import org.nasdanika.sdk.runtime.models.core.base.SourceEvaluator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Source Evaluator</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.SourceEvaluatorImpl#getDocumentation <em>Documentation</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.SourceEvaluatorImpl#getDocuments <em>Documents</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.SourceEvaluatorImpl#getMarkers <em>Markers</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.SourceEvaluatorImpl#getScript <em>Script</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.SourceEvaluatorImpl#getScriptRef <em>Script Ref</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class SourceEvaluatorImpl extends MinimalEObjectImpl.Container implements SourceEvaluator {
	/**
	 * The default value of the '{@link #getScript() <em>Script</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScript()
	 * @generated
	 * @ordered
	 */
	protected static final String SCRIPT_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getScriptRef() <em>Script Ref</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScriptRef()
	 * @generated
	 * @ordered
	 */
	protected static final String SCRIPT_REF_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SourceEvaluatorImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BasePackage.Literals.SOURCE_EVALUATOR;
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
	public AbstractDocument getDocumentation() {
		return (AbstractDocument)eDynamicGet(BasePackage.SOURCE_EVALUATOR__DOCUMENTATION, BasePackage.Literals.DOCUMENTED__DOCUMENTATION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractDocument basicGetDocumentation() {
		return (AbstractDocument)eDynamicGet(BasePackage.SOURCE_EVALUATOR__DOCUMENTATION, BasePackage.Literals.DOCUMENTED__DOCUMENTATION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetDocumentation(AbstractDocument newDocumentation, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newDocumentation, BasePackage.SOURCE_EVALUATOR__DOCUMENTATION, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDocumentation(AbstractDocument newDocumentation) {
		eDynamicSet(BasePackage.SOURCE_EVALUATOR__DOCUMENTATION, BasePackage.Literals.DOCUMENTED__DOCUMENTATION, newDocumentation);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractDocument> getDocuments() {
		return (EList<AbstractDocument>)eDynamicGet(BasePackage.SOURCE_EVALUATOR__DOCUMENTS, BasePackage.Literals.DOCUMENTED__DOCUMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Marker> getMarkers() {
		return (EList<Marker>)eDynamicGet(BasePackage.SOURCE_EVALUATOR__MARKERS, BasePackage.Literals.MARKED__MARKERS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getScript() {
		return (String)eDynamicGet(BasePackage.SOURCE_EVALUATOR__SCRIPT, BasePackage.Literals.SOURCE_EVALUATOR__SCRIPT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setScript(String newScript) {
		eDynamicSet(BasePackage.SOURCE_EVALUATOR__SCRIPT, BasePackage.Literals.SOURCE_EVALUATOR__SCRIPT, newScript);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getScriptRef() {
		return (String)eDynamicGet(BasePackage.SOURCE_EVALUATOR__SCRIPT_REF, BasePackage.Literals.SOURCE_EVALUATOR__SCRIPT_REF, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setScriptRef(String newScriptRef) {
		eDynamicSet(BasePackage.SOURCE_EVALUATOR__SCRIPT_REF, BasePackage.Literals.SOURCE_EVALUATOR__SCRIPT_REF, newScriptRef);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public <T> T evaluate(Class<T> resultType, Map<String, Object> bindings) {
		// TODO: implement this method
		// Ensure that you remove @generated or mark it @generated NOT
		throw new UnsupportedOperationException();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public <T> T evaluate(final Class<T> resultType) {
		return this.<T>evaluate(resultType, null);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Object evaluate(final Map<String, Object> bindings) {
		return this.<Object>evaluate(null, bindings);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Object evaluate() {
		return this.<Object>evaluate(null, null);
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
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case BasePackage.SOURCE_EVALUATOR__DOCUMENTATION:
				return basicSetDocumentation(null, msgs);
			case BasePackage.SOURCE_EVALUATOR__DOCUMENTS:
				return ((InternalEList<?>)getDocuments()).basicRemove(otherEnd, msgs);
			case BasePackage.SOURCE_EVALUATOR__MARKERS:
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
			case BasePackage.SOURCE_EVALUATOR__DOCUMENTATION:
				if (resolve) return getDocumentation();
				return basicGetDocumentation();
			case BasePackage.SOURCE_EVALUATOR__DOCUMENTS:
				return getDocuments();
			case BasePackage.SOURCE_EVALUATOR__MARKERS:
				return getMarkers();
			case BasePackage.SOURCE_EVALUATOR__SCRIPT:
				return getScript();
			case BasePackage.SOURCE_EVALUATOR__SCRIPT_REF:
				return getScriptRef();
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
			case BasePackage.SOURCE_EVALUATOR__DOCUMENTATION:
				setDocumentation((AbstractDocument)newValue);
				return;
			case BasePackage.SOURCE_EVALUATOR__DOCUMENTS:
				getDocuments().clear();
				getDocuments().addAll((Collection<? extends AbstractDocument>)newValue);
				return;
			case BasePackage.SOURCE_EVALUATOR__MARKERS:
				getMarkers().clear();
				getMarkers().addAll((Collection<? extends Marker>)newValue);
				return;
			case BasePackage.SOURCE_EVALUATOR__SCRIPT:
				setScript((String)newValue);
				return;
			case BasePackage.SOURCE_EVALUATOR__SCRIPT_REF:
				setScriptRef((String)newValue);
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
			case BasePackage.SOURCE_EVALUATOR__DOCUMENTATION:
				setDocumentation((AbstractDocument)null);
				return;
			case BasePackage.SOURCE_EVALUATOR__DOCUMENTS:
				getDocuments().clear();
				return;
			case BasePackage.SOURCE_EVALUATOR__MARKERS:
				getMarkers().clear();
				return;
			case BasePackage.SOURCE_EVALUATOR__SCRIPT:
				setScript(SCRIPT_EDEFAULT);
				return;
			case BasePackage.SOURCE_EVALUATOR__SCRIPT_REF:
				setScriptRef(SCRIPT_REF_EDEFAULT);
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
			case BasePackage.SOURCE_EVALUATOR__DOCUMENTATION:
				return basicGetDocumentation() != null;
			case BasePackage.SOURCE_EVALUATOR__DOCUMENTS:
				return !getDocuments().isEmpty();
			case BasePackage.SOURCE_EVALUATOR__MARKERS:
				return !getMarkers().isEmpty();
			case BasePackage.SOURCE_EVALUATOR__SCRIPT:
				return SCRIPT_EDEFAULT == null ? getScript() != null : !SCRIPT_EDEFAULT.equals(getScript());
			case BasePackage.SOURCE_EVALUATOR__SCRIPT_REF:
				return SCRIPT_REF_EDEFAULT == null ? getScriptRef() != null : !SCRIPT_REF_EDEFAULT.equals(getScriptRef());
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
		if (baseClass == Marked.class) {
			switch (derivedFeatureID) {
				case BasePackage.SOURCE_EVALUATOR__MARKERS: return BasePackage.MARKED__MARKERS;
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
		if (baseClass == Marked.class) {
			switch (baseFeatureID) {
				case BasePackage.MARKED__MARKERS: return BasePackage.SOURCE_EVALUATOR__MARKERS;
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
	@SuppressWarnings({"rawtypes", "unchecked" })
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case BasePackage.SOURCE_EVALUATOR___EVALUATE__CLASS_MAP:
				return evaluate((Class)arguments.get(0), (Map<String, Object>)arguments.get(1));
			case BasePackage.SOURCE_EVALUATOR___EVALUATE__CLASS:
				return evaluate((Class)arguments.get(0));
			case BasePackage.SOURCE_EVALUATOR___EVALUATE__MAP:
				return evaluate((Map<String, Object>)arguments.get(0));
			case BasePackage.SOURCE_EVALUATOR___EVALUATE:
				return evaluate();
			case BasePackage.SOURCE_EVALUATOR___GET_DOCUMENTATION_TEXT:
				return getDocumentationText();
			case BasePackage.SOURCE_EVALUATOR___SET_DOCUMENTATION__STRING:
				setDocumentation((String)arguments.get(0));
				return null;
		}
		return super.eInvoke(operationID, arguments);
	}

} //SourceEvaluatorImpl
