/**
 */
package org.nasdanika.sdk.runtime.models.core.change.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.nasdanika.sdk.runtime.models.core.base.Documented;
import org.nasdanika.sdk.runtime.models.core.base.Marked;
import org.nasdanika.sdk.runtime.models.core.base.ModelElement;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.base.NamedElement;
import org.nasdanika.sdk.runtime.models.core.base.Referrable;
import org.nasdanika.sdk.runtime.models.core.base.StringIdentity;

import org.nasdanika.sdk.runtime.models.core.change.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage
 * @generated
 */
public class ChangeSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static ChangePackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ChangeSwitch() {
		if (modelPackage == null) {
			modelPackage = ChangePackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case ChangePackage.CHANGING: {
				Changing changing = (Changing)theEObject;
				T result = caseChanging(changing);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChangePackage.ABSTRACT_CHANGE: {
				AbstractChange abstractChange = (AbstractChange)theEObject;
				T result = caseAbstractChange(abstractChange);
				if (result == null) result = caseModelElement(abstractChange);
				if (result == null) result = caseStringIdentity(abstractChange);
				if (result == null) result = caseDocumented(abstractChange);
				if (result == null) result = caseMarked(abstractChange);
				if (result == null) result = caseReferrable(abstractChange);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChangePackage.CHANGE_SET: {
				ChangeSet changeSet = (ChangeSet)theEObject;
				T result = caseChangeSet(changeSet);
				if (result == null) result = caseAbstractChange(changeSet);
				if (result == null) result = caseChanging(changeSet);
				if (result == null) result = caseModelElement(changeSet);
				if (result == null) result = caseStringIdentity(changeSet);
				if (result == null) result = caseDocumented(changeSet);
				if (result == null) result = caseMarked(changeSet);
				if (result == null) result = caseReferrable(changeSet);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChangePackage.CHANGE_REFERENCE: {
				ChangeReference changeReference = (ChangeReference)theEObject;
				T result = caseChangeReference(changeReference);
				if (result == null) result = caseAbstractChange(changeReference);
				if (result == null) result = caseModelElement(changeReference);
				if (result == null) result = caseStringIdentity(changeReference);
				if (result == null) result = caseDocumented(changeReference);
				if (result == null) result = caseMarked(changeReference);
				if (result == null) result = caseReferrable(changeReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChangePackage.CHANGE: {
				Change change = (Change)theEObject;
				T result = caseChange(change);
				if (result == null) result = caseAbstractChange(change);
				if (result == null) result = caseModelElement(change);
				if (result == null) result = caseStringIdentity(change);
				if (result == null) result = caseDocumented(change);
				if (result == null) result = caseMarked(change);
				if (result == null) result = caseReferrable(change);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChangePackage.FEATURE_CHANGE: {
				FeatureChange featureChange = (FeatureChange)theEObject;
				T result = caseFeatureChange(featureChange);
				if (result == null) result = caseChange(featureChange);
				if (result == null) result = caseAbstractChange(featureChange);
				if (result == null) result = caseModelElement(featureChange);
				if (result == null) result = caseStringIdentity(featureChange);
				if (result == null) result = caseDocumented(featureChange);
				if (result == null) result = caseMarked(featureChange);
				if (result == null) result = caseReferrable(featureChange);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChangePackage.SET_CHANGE: {
				SetChange setChange = (SetChange)theEObject;
				T result = caseSetChange(setChange);
				if (result == null) result = caseFeatureChange(setChange);
				if (result == null) result = caseChange(setChange);
				if (result == null) result = caseAbstractChange(setChange);
				if (result == null) result = caseModelElement(setChange);
				if (result == null) result = caseStringIdentity(setChange);
				if (result == null) result = caseDocumented(setChange);
				if (result == null) result = caseMarked(setChange);
				if (result == null) result = caseReferrable(setChange);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChangePackage.UNSET_CHANGE: {
				UnsetChange unsetChange = (UnsetChange)theEObject;
				T result = caseUnsetChange(unsetChange);
				if (result == null) result = caseFeatureChange(unsetChange);
				if (result == null) result = caseChange(unsetChange);
				if (result == null) result = caseAbstractChange(unsetChange);
				if (result == null) result = caseModelElement(unsetChange);
				if (result == null) result = caseStringIdentity(unsetChange);
				if (result == null) result = caseDocumented(unsetChange);
				if (result == null) result = caseMarked(unsetChange);
				if (result == null) result = caseReferrable(unsetChange);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChangePackage.ADD_CHANGE: {
				AddChange addChange = (AddChange)theEObject;
				T result = caseAddChange(addChange);
				if (result == null) result = caseFeatureChange(addChange);
				if (result == null) result = caseChange(addChange);
				if (result == null) result = caseAbstractChange(addChange);
				if (result == null) result = caseModelElement(addChange);
				if (result == null) result = caseStringIdentity(addChange);
				if (result == null) result = caseDocumented(addChange);
				if (result == null) result = caseMarked(addChange);
				if (result == null) result = caseReferrable(addChange);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChangePackage.REMOVE_CHANGE: {
				RemoveChange removeChange = (RemoveChange)theEObject;
				T result = caseRemoveChange(removeChange);
				if (result == null) result = caseFeatureChange(removeChange);
				if (result == null) result = caseChange(removeChange);
				if (result == null) result = caseAbstractChange(removeChange);
				if (result == null) result = caseModelElement(removeChange);
				if (result == null) result = caseStringIdentity(removeChange);
				if (result == null) result = caseDocumented(removeChange);
				if (result == null) result = caseMarked(removeChange);
				if (result == null) result = caseReferrable(removeChange);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChangePackage.DELETE_CHANGE: {
				DeleteChange deleteChange = (DeleteChange)theEObject;
				T result = caseDeleteChange(deleteChange);
				if (result == null) result = caseChange(deleteChange);
				if (result == null) result = caseAbstractChange(deleteChange);
				if (result == null) result = caseModelElement(deleteChange);
				if (result == null) result = caseStringIdentity(deleteChange);
				if (result == null) result = caseDocumented(deleteChange);
				if (result == null) result = caseMarked(deleteChange);
				if (result == null) result = caseReferrable(deleteChange);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case ChangePackage.CHANGE_CATALOG: {
				ChangeCatalog changeCatalog = (ChangeCatalog)theEObject;
				T result = caseChangeCatalog(changeCatalog);
				if (result == null) result = caseNamedElement(changeCatalog);
				if (result == null) result = caseModelElement(changeCatalog);
				if (result == null) result = caseNamed(changeCatalog);
				if (result == null) result = caseStringIdentity(changeCatalog);
				if (result == null) result = caseDocumented(changeCatalog);
				if (result == null) result = caseMarked(changeCatalog);
				if (result == null) result = caseReferrable(changeCatalog);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Changing</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Changing</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseChanging(Changing object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Change</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Change</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAbstractChange(AbstractChange object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Set</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Set</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseChangeSet(ChangeSet object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseChangeReference(ChangeReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Change</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Change</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseChange(Change object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Feature Change</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Feature Change</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFeatureChange(FeatureChange object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Set Change</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Set Change</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSetChange(SetChange object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Unset Change</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Unset Change</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUnsetChange(UnsetChange object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Add Change</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Add Change</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAddChange(AddChange object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Remove Change</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Remove Change</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRemoveChange(RemoveChange object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Delete Change</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Delete Change</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDeleteChange(DeleteChange object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseChangeCatalog(ChangeCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Referrable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseReferrable(Referrable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>String Identity</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStringIdentity(StringIdentity object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Documented</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDocumented(Documented object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Marked</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMarked(Marked object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Model Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseModelElement(ModelElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamed(Named object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamedElement(NamedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //ChangeSwitch
