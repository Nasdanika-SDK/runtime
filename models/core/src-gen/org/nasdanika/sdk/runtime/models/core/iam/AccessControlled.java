/**
 */
package org.nasdanika.sdk.runtime.models.core.iam;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Access Controlled</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Anything which needs protection: a capability, an agent, an MCP server,
 * a document, a realm. Domain models extend this class (possibly alongside
 * lifecycle, role, and governance model classes) to acquire the access
 * control aspect.
 * 
 * Effective access for a (subject, action, element) triple: collect
 * entries from the element and its AccessControlled ancestors (nearest
 * first) whose target selector matches, plus the subject's own and
 * role-carried permissions whose resource selector matches; explicit DENY
 * overrides ALLOW; no match means DENY.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.iam.AccessControlled#getAccessControl <em>Access Control</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.iam.IamPackage#getAccessControlled()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface AccessControlled extends EObject {
	/**
	 * Returns the value of the '<em><b>Access Control</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Access Control</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.iam.IamPackage#getAccessControlled_AccessControl()
	 * @model containment="true"
	 * @generated
	 */
	EList<AccessControlEntry> getAccessControl();

} // AccessControlled
