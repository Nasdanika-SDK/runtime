/**
 */
package org.nasdanika.sdk.runtime.models.core.base;

import java.util.Map;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>XPath Evaluator</b></em>'.
 * <!-- end-user-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.core.base.BasePackage#getXPathEvaluator()
 * @model
 * @generated
 */
public interface XPathEvaluator extends ExpressionEvaluator {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model unique="false" resultTypeDataType="org.nasdanika.sdk.runtime.models.core.base.Class&lt;T&gt;" resultTypeUnique="false" bindingsDataType="org.nasdanika.sdk.runtime.models.core.base.Map&lt;org.eclipse.emf.ecore.EString, org.nasdanika.sdk.runtime.models.core.base.Object&gt;" bindingsUnique="false"
	 * @generated
	 */
	<T> T evaluate(Class<T> resultType, Map<String, Object> bindings);

} // XPathEvaluator
