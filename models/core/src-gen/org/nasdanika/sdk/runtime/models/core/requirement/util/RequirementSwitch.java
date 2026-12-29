/**
 */
package org.nasdanika.sdk.runtime.models.core.requirement.util;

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

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;

import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;

import org.nasdanika.sdk.runtime.models.core.requirement.*;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;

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
 * @see org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage
 * @generated
 */
public class RequirementSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static RequirementPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequirementSwitch() {
		if (modelPackage == null) {
			modelPackage = RequirementPackage.eINSTANCE;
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
			case RequirementPackage.SATISFIER: {
				Satisfier satisfier = (Satisfier)theEObject;
				T result = caseSatisfier(satisfier);
				if (result == null) result = caseStringIdentity(satisfier);
				if (result == null) result = caseRelated(satisfier);
				if (result == null) result = caseReferrable(satisfier);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.ABSTRACT_REQUIREMENT: {
				AbstractRequirement abstractRequirement = (AbstractRequirement)theEObject;
				T result = caseAbstractRequirement(abstractRequirement);
				if (result == null) result = caseNamedElement(abstractRequirement);
				if (result == null) result = caseVerifiable(abstractRequirement);
				if (result == null) result = caseModelElement(abstractRequirement);
				if (result == null) result = caseNamed(abstractRequirement);
				if (result == null) result = caseStringIdentity(abstractRequirement);
				if (result == null) result = caseDocumented(abstractRequirement);
				if (result == null) result = caseMarked(abstractRequirement);
				if (result == null) result = caseReferrable(abstractRequirement);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.REQUIREMENT: {
				Requirement requirement = (Requirement)theEObject;
				T result = caseRequirement(requirement);
				if (result == null) result = caseAbstractRequirement(requirement);
				if (result == null) result = caseSatisfier(requirement);
				if (result == null) result = caseKinded(requirement);
				if (result == null) result = caseStaged(requirement);
				if (result == null) result = caseSituated(requirement);
				if (result == null) result = caseUndergoer(requirement);
				if (result == null) result = caseNamedElement(requirement);
				if (result == null) result = caseVerifiable(requirement);
				if (result == null) result = caseRelated(requirement);
				if (result == null) result = caseSealedElement(requirement);
				if (result == null) result = caseModelElement(requirement);
				if (result == null) result = caseNamed(requirement);
				if (result == null) result = caseAccessControlled(requirement);
				if (result == null) result = caseStringIdentity(requirement);
				if (result == null) result = caseDocumented(requirement);
				if (result == null) result = caseMarked(requirement);
				if (result == null) result = caseReferrable(requirement);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.REQUIREMENT_CATALOG: {
				RequirementCatalog requirementCatalog = (RequirementCatalog)theEObject;
				T result = caseRequirementCatalog(requirementCatalog);
				if (result == null) result = caseAbstractRequirement(requirementCatalog);
				if (result == null) result = caseNamedElement(requirementCatalog);
				if (result == null) result = caseVerifiable(requirementCatalog);
				if (result == null) result = caseModelElement(requirementCatalog);
				if (result == null) result = caseNamed(requirementCatalog);
				if (result == null) result = caseStringIdentity(requirementCatalog);
				if (result == null) result = caseDocumented(requirementCatalog);
				if (result == null) result = caseMarked(requirementCatalog);
				if (result == null) result = caseReferrable(requirementCatalog);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.REQUIREMENT_REFERENCE: {
				RequirementReference requirementReference = (RequirementReference)theEObject;
				T result = caseRequirementReference(requirementReference);
				if (result == null) result = caseAbstractRequirement(requirementReference);
				if (result == null) result = caseNamedElement(requirementReference);
				if (result == null) result = caseVerifiable(requirementReference);
				if (result == null) result = caseModelElement(requirementReference);
				if (result == null) result = caseNamed(requirementReference);
				if (result == null) result = caseStringIdentity(requirementReference);
				if (result == null) result = caseDocumented(requirementReference);
				if (result == null) result = caseMarked(requirementReference);
				if (result == null) result = caseReferrable(requirementReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.ACCEPTANCE_CRITERION: {
				AcceptanceCriterion acceptanceCriterion = (AcceptanceCriterion)theEObject;
				T result = caseAcceptanceCriterion(acceptanceCriterion);
				if (result == null) result = caseModelElement(acceptanceCriterion);
				if (result == null) result = caseStringIdentity(acceptanceCriterion);
				if (result == null) result = caseDocumented(acceptanceCriterion);
				if (result == null) result = caseMarked(acceptanceCriterion);
				if (result == null) result = caseReferrable(acceptanceCriterion);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.DERIVATION: {
				Derivation derivation = (Derivation)theEObject;
				T result = caseDerivation(derivation);
				if (result == null) result = caseRelationship(derivation);
				if (result == null) result = caseModelElement(derivation);
				if (result == null) result = caseStringIdentity(derivation);
				if (result == null) result = caseDocumented(derivation);
				if (result == null) result = caseMarked(derivation);
				if (result == null) result = caseReferrable(derivation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.SATISFACTION: {
				Satisfaction satisfaction = (Satisfaction)theEObject;
				T result = caseSatisfaction(satisfaction);
				if (result == null) result = caseRelationship(satisfaction);
				if (result == null) result = caseVerifiable(satisfaction);
				if (result == null) result = caseModelElement(satisfaction);
				if (result == null) result = caseStringIdentity(satisfaction);
				if (result == null) result = caseDocumented(satisfaction);
				if (result == null) result = caseMarked(satisfaction);
				if (result == null) result = caseReferrable(satisfaction);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.VERIFIABLE: {
				Verifiable verifiable = (Verifiable)theEObject;
				T result = caseVerifiable(verifiable);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.VERIFICATION: {
				Verification verification = (Verification)theEObject;
				T result = caseVerification(verification);
				if (result == null) result = caseModelElement(verification);
				if (result == null) result = caseSealedElement(verification);
				if (result == null) result = caseStringIdentity(verification);
				if (result == null) result = caseDocumented(verification);
				if (result == null) result = caseMarked(verification);
				if (result == null) result = caseAccessControlled(verification);
				if (result == null) result = caseReferrable(verification);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.ABSTRACT_VERIFICATION_METHOD: {
				AbstractVerificationMethod abstractVerificationMethod = (AbstractVerificationMethod)theEObject;
				T result = caseAbstractVerificationMethod(abstractVerificationMethod);
				if (result == null) result = caseNamedElement(abstractVerificationMethod);
				if (result == null) result = caseModelElement(abstractVerificationMethod);
				if (result == null) result = caseNamed(abstractVerificationMethod);
				if (result == null) result = caseStringIdentity(abstractVerificationMethod);
				if (result == null) result = caseDocumented(abstractVerificationMethod);
				if (result == null) result = caseMarked(abstractVerificationMethod);
				if (result == null) result = caseReferrable(abstractVerificationMethod);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.VERIFICATION_METHOD: {
				VerificationMethod verificationMethod = (VerificationMethod)theEObject;
				T result = caseVerificationMethod(verificationMethod);
				if (result == null) result = caseAbstractVerificationMethod(verificationMethod);
				if (result == null) result = caseKinded(verificationMethod);
				if (result == null) result = caseNamedElement(verificationMethod);
				if (result == null) result = caseModelElement(verificationMethod);
				if (result == null) result = caseNamed(verificationMethod);
				if (result == null) result = caseStringIdentity(verificationMethod);
				if (result == null) result = caseDocumented(verificationMethod);
				if (result == null) result = caseMarked(verificationMethod);
				if (result == null) result = caseReferrable(verificationMethod);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.VERIFICATION_METHOD_CATALOG: {
				VerificationMethodCatalog verificationMethodCatalog = (VerificationMethodCatalog)theEObject;
				T result = caseVerificationMethodCatalog(verificationMethodCatalog);
				if (result == null) result = caseAbstractVerificationMethod(verificationMethodCatalog);
				if (result == null) result = caseNamedElement(verificationMethodCatalog);
				if (result == null) result = caseModelElement(verificationMethodCatalog);
				if (result == null) result = caseNamed(verificationMethodCatalog);
				if (result == null) result = caseStringIdentity(verificationMethodCatalog);
				if (result == null) result = caseDocumented(verificationMethodCatalog);
				if (result == null) result = caseMarked(verificationMethodCatalog);
				if (result == null) result = caseReferrable(verificationMethodCatalog);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case RequirementPackage.VERIFICATION_METHOD_REFERENCE: {
				VerificationMethodReference verificationMethodReference = (VerificationMethodReference)theEObject;
				T result = caseVerificationMethodReference(verificationMethodReference);
				if (result == null) result = caseAbstractVerificationMethod(verificationMethodReference);
				if (result == null) result = caseNamedElement(verificationMethodReference);
				if (result == null) result = caseModelElement(verificationMethodReference);
				if (result == null) result = caseNamed(verificationMethodReference);
				if (result == null) result = caseStringIdentity(verificationMethodReference);
				if (result == null) result = caseDocumented(verificationMethodReference);
				if (result == null) result = caseMarked(verificationMethodReference);
				if (result == null) result = caseReferrable(verificationMethodReference);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Satisfier</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Satisfier</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSatisfier(Satisfier object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Requirement</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Requirement</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAbstractRequirement(AbstractRequirement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Requirement</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Requirement</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRequirement(Requirement object) {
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
	public T caseRequirementCatalog(RequirementCatalog object) {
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
	public T caseRequirementReference(RequirementReference object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Acceptance Criterion</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Acceptance Criterion</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAcceptanceCriterion(AcceptanceCriterion object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Derivation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Derivation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDerivation(Derivation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Satisfaction</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Satisfaction</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSatisfaction(Satisfaction object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Verifiable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Verifiable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseVerifiable(Verifiable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Verification</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Verification</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseVerification(Verification object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Abstract Verification Method</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Abstract Verification Method</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAbstractVerificationMethod(AbstractVerificationMethod object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Verification Method</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Verification Method</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseVerificationMethod(VerificationMethod object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Verification Method Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Verification Method Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseVerificationMethodCatalog(VerificationMethodCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Verification Method Reference</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Verification Method Reference</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseVerificationMethodReference(VerificationMethodReference object) {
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
	 * Returns the result of interpreting the object as an instance of '<em>Related</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Related</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRelated(Related object) {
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
	 * Returns the result of interpreting the object as an instance of '<em>Kinded</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Kinded</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseKinded(Kinded object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Access Controlled</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Access Controlled</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAccessControlled(AccessControlled object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Sealed Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Sealed Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSealedElement(SealedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Staged</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Staged</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStaged(Staged object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Situated</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Situated</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSituated(Situated object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Undergoer</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUndergoer(Undergoer object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Relationship</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Relationship</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRelationship(Relationship object) {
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

} //RequirementSwitch
