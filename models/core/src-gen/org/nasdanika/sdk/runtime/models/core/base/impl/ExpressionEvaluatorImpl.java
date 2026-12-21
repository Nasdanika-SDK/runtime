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
import org.nasdanika.sdk.runtime.models.core.base.ExpressionEvaluator;
import org.nasdanika.sdk.runtime.models.core.base.Marked;
import org.nasdanika.sdk.runtime.models.core.base.Marker;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Expression Evaluator</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.ExpressionEvaluatorImpl#getDocumentation <em>Documentation</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.ExpressionEvaluatorImpl#getDocuments <em>Documents</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.ExpressionEvaluatorImpl#getMarkers <em>Markers</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.base.impl.ExpressionEvaluatorImpl#getExpression <em>Expression</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ExpressionEvaluatorImpl extends MinimalEObjectImpl.Container implements ExpressionEvaluator {
	/**
	 * The default value of the '{@link #getExpression() <em>Expression</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getExpression()
	 * @generated
	 * @ordered
	 */
	protected static final String EXPRESSION_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ExpressionEvaluatorImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return BasePackage.Literals.EXPRESSION_EVALUATOR;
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
		return (AbstractDocument)eDynamicGet(BasePackage.EXPRESSION_EVALUATOR__DOCUMENTATION, BasePackage.Literals.DOCUMENTED__DOCUMENTATION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractDocument basicGetDocumentation() {
		return (AbstractDocument)eDynamicGet(BasePackage.EXPRESSION_EVALUATOR__DOCUMENTATION, BasePackage.Literals.DOCUMENTED__DOCUMENTATION, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetDocumentation(AbstractDocument newDocumentation, NotificationChain msgs) {
		msgs = eDynamicInverseAdd((InternalEObject)newDocumentation, BasePackage.EXPRESSION_EVALUATOR__DOCUMENTATION, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDocumentation(AbstractDocument newDocumentation) {
		eDynamicSet(BasePackage.EXPRESSION_EVALUATOR__DOCUMENTATION, BasePackage.Literals.DOCUMENTED__DOCUMENTATION, newDocumentation);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractDocument> getDocuments() {
		return (EList<AbstractDocument>)eDynamicGet(BasePackage.EXPRESSION_EVALUATOR__DOCUMENTS, BasePackage.Literals.DOCUMENTED__DOCUMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Marker> getMarkers() {
		return (EList<Marker>)eDynamicGet(BasePackage.EXPRESSION_EVALUATOR__MARKERS, BasePackage.Literals.MARKED__MARKERS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getExpression() {
		return (String)eDynamicGet(BasePackage.EXPRESSION_EVALUATOR__EXPRESSION, BasePackage.Literals.EXPRESSION_EVALUATOR__EXPRESSION, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setExpression(String newExpression) {
		eDynamicSet(BasePackage.EXPRESSION_EVALUATOR__EXPRESSION, BasePackage.Literals.EXPRESSION_EVALUATOR__EXPRESSION, newExpression);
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
			case BasePackage.EXPRESSION_EVALUATOR__DOCUMENTATION:
				return basicSetDocumentation(null, msgs);
			case BasePackage.EXPRESSION_EVALUATOR__DOCUMENTS:
				return ((InternalEList<?>)getDocuments()).basicRemove(otherEnd, msgs);
			case BasePackage.EXPRESSION_EVALUATOR__MARKERS:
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
			case BasePackage.EXPRESSION_EVALUATOR__DOCUMENTATION:
				if (resolve) return getDocumentation();
				return basicGetDocumentation();
			case BasePackage.EXPRESSION_EVALUATOR__DOCUMENTS:
				return getDocuments();
			case BasePackage.EXPRESSION_EVALUATOR__MARKERS:
				return getMarkers();
			case BasePackage.EXPRESSION_EVALUATOR__EXPRESSION:
				return getExpression();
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
			case BasePackage.EXPRESSION_EVALUATOR__DOCUMENTATION:
				setDocumentation((AbstractDocument)newValue);
				return;
			case BasePackage.EXPRESSION_EVALUATOR__DOCUMENTS:
				getDocuments().clear();
				getDocuments().addAll((Collection<? extends AbstractDocument>)newValue);
				return;
			case BasePackage.EXPRESSION_EVALUATOR__MARKERS:
				getMarkers().clear();
				getMarkers().addAll((Collection<? extends Marker>)newValue);
				return;
			case BasePackage.EXPRESSION_EVALUATOR__EXPRESSION:
				setExpression((String)newValue);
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
			case BasePackage.EXPRESSION_EVALUATOR__DOCUMENTATION:
				setDocumentation((AbstractDocument)null);
				return;
			case BasePackage.EXPRESSION_EVALUATOR__DOCUMENTS:
				getDocuments().clear();
				return;
			case BasePackage.EXPRESSION_EVALUATOR__MARKERS:
				getMarkers().clear();
				return;
			case BasePackage.EXPRESSION_EVALUATOR__EXPRESSION:
				setExpression(EXPRESSION_EDEFAULT);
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
			case BasePackage.EXPRESSION_EVALUATOR__DOCUMENTATION:
				return basicGetDocumentation() != null;
			case BasePackage.EXPRESSION_EVALUATOR__DOCUMENTS:
				return !getDocuments().isEmpty();
			case BasePackage.EXPRESSION_EVALUATOR__MARKERS:
				return !getMarkers().isEmpty();
			case BasePackage.EXPRESSION_EVALUATOR__EXPRESSION:
				return EXPRESSION_EDEFAULT == null ? getExpression() != null : !EXPRESSION_EDEFAULT.equals(getExpression());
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
				case BasePackage.EXPRESSION_EVALUATOR__MARKERS: return BasePackage.MARKED__MARKERS;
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
				case BasePackage.MARKED__MARKERS: return BasePackage.EXPRESSION_EVALUATOR__MARKERS;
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
			case BasePackage.EXPRESSION_EVALUATOR___EVALUATE__CLASS_MAP:
				return evaluate((Class)arguments.get(0), (Map<String, Object>)arguments.get(1));
			case BasePackage.EXPRESSION_EVALUATOR___EVALUATE__CLASS:
				return evaluate((Class)arguments.get(0));
			case BasePackage.EXPRESSION_EVALUATOR___EVALUATE__MAP:
				return evaluate((Map<String, Object>)arguments.get(0));
			case BasePackage.EXPRESSION_EVALUATOR___EVALUATE:
				return evaluate();
			case BasePackage.EXPRESSION_EVALUATOR___GET_DOCUMENTATION_TEXT:
				return getDocumentationText();
			case BasePackage.EXPRESSION_EVALUATOR___SET_DOCUMENTATION__STRING:
				setDocumentation((String)arguments.get(0));
				return null;
		}
		return super.eInvoke(operationID, arguments);
	}

} //ExpressionEvaluatorImpl
