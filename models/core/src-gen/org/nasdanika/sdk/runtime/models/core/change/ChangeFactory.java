/**
 */
package org.nasdanika.sdk.runtime.models.core.change;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage
 * @generated
 */
public interface ChangeFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ChangeFactory eINSTANCE = org.nasdanika.sdk.runtime.models.core.change.impl.ChangeFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Set</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Set</em>'.
	 * @generated
	 */
	ChangeSet createChangeSet();

	/**
	 * Returns a new object of class '<em>Reference</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Reference</em>'.
	 * @generated
	 */
	ChangeReference createChangeReference();

	/**
	 * Returns a new object of class '<em>Set Change</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Set Change</em>'.
	 * @generated
	 */
	SetChange createSetChange();

	/**
	 * Returns a new object of class '<em>Unset Change</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Unset Change</em>'.
	 * @generated
	 */
	UnsetChange createUnsetChange();

	/**
	 * Returns a new object of class '<em>Add Change</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Add Change</em>'.
	 * @generated
	 */
	AddChange createAddChange();

	/**
	 * Returns a new object of class '<em>Remove Change</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Remove Change</em>'.
	 * @generated
	 */
	RemoveChange createRemoveChange();

	/**
	 * Returns a new object of class '<em>Delete Change</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Delete Change</em>'.
	 * @generated
	 */
	DeleteChange createDeleteChange();

	/**
	 * Returns a new object of class '<em>Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Catalog</em>'.
	 * @generated
	 */
	ChangeCatalog createChangeCatalog();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	ChangePackage getChangePackage();

} //ChangeFactory
