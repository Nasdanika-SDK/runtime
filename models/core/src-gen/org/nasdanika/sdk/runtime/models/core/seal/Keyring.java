/**
 */
package org.nasdanika.sdk.runtime.models.core.seal;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Keyring</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A directory of keys, typically aligned with an IAM Realm: an
 * organization keyring, a public keyring of subscription-tier group keys.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.seal.Keyring#getKeys <em>Keys</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.seal.SealPackage#getKeyring()
 * @model
 * @generated
 */
public interface Keyring extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Keys</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.seal.Key}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Keys</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.seal.SealPackage#getKeyring_Keys()
	 * @model containment="true"
	 * @generated
	 */
	EList<Key> getKeys();

} // Keyring
