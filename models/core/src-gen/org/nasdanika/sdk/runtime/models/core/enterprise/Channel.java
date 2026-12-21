/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Channel</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A way of delivering: e-mail, a web site, a Git repository, MCP, print.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Channel#getAccepts <em>Accepts</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getChannel()
 * @model
 * @generated
 */
public interface Channel extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Accepts</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.enterprise.Format}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The formats the channel takes. A view can go over a channel in a format they share.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Accepts</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getChannel_Accepts()
	 * @model
	 * @generated
	 */
	EList<Format> getAccepts();

} // Channel
