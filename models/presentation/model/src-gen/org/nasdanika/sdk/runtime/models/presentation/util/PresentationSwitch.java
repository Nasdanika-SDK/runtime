/**
 */
package org.nasdanika.sdk.runtime.models.presentation.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog;

import org.nasdanika.sdk.runtime.models.core.base.Attributed;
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

import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionCatalog;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;

import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;

import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

import org.nasdanika.sdk.runtime.models.diagram.Connectable;
import org.nasdanika.sdk.runtime.models.diagram.Connection;
import org.nasdanika.sdk.runtime.models.diagram.Diagram;
import org.nasdanika.sdk.runtime.models.diagram.DiagramElement;
import org.nasdanika.sdk.runtime.models.diagram.Node;

import org.nasdanika.sdk.runtime.models.presentation.*;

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
 * @see org.nasdanika.sdk.runtime.models.presentation.PresentationPackage
 * @generated
 */
public class PresentationSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static PresentationPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PresentationSwitch() {
		if (modelPackage == null) {
			modelPackage = PresentationPackage.eINSTANCE;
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
			case PresentationPackage.PRESENTATION: {
				Presentation presentation = (Presentation)theEObject;
				T result = casePresentation(presentation);
				if (result == null) result = caseDiagram(presentation);
				if (result == null) result = caseDiagramElement(presentation);
				if (result == null) result = caseAttributed(presentation);
				if (result == null) result = caseSituated(presentation);
				if (result == null) result = caseStaged(presentation);
				if (result == null) result = caseKinded(presentation);
				if (result == null) result = caseSatisfier(presentation);
				if (result == null) result = caseLedger(presentation);
				if (result == null) result = caseModelElement(presentation);
				if (result == null) result = caseNamed(presentation);
				if (result == null) result = caseUndergoer(presentation);
				if (result == null) result = caseSealedElement(presentation);
				if (result == null) result = caseRelated(presentation);
				if (result == null) result = caseDimensionCatalog(presentation);
				if (result == null) result = caseCommodityCatalog(presentation);
				if (result == null) result = caseAccountCatalog(presentation);
				if (result == null) result = caseSourceCatalog(presentation);
				if (result == null) result = caseWorkable(presentation);
				if (result == null) result = caseNamedElement(presentation);
				if (result == null) result = caseStringIdentity(presentation);
				if (result == null) result = caseDocumented(presentation);
				if (result == null) result = caseMarked(presentation);
				if (result == null) result = caseAccessControlled(presentation);
				if (result == null) result = caseReferrable(presentation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.SLIDE: {
				Slide slide = (Slide)theEObject;
				T result = caseSlide(slide);
				if (result == null) result = caseDiagram(slide);
				if (result == null) result = caseDiagramElement(slide);
				if (result == null) result = caseAttributed(slide);
				if (result == null) result = caseSituated(slide);
				if (result == null) result = caseStaged(slide);
				if (result == null) result = caseKinded(slide);
				if (result == null) result = caseSatisfier(slide);
				if (result == null) result = caseLedger(slide);
				if (result == null) result = caseModelElement(slide);
				if (result == null) result = caseNamed(slide);
				if (result == null) result = caseUndergoer(slide);
				if (result == null) result = caseSealedElement(slide);
				if (result == null) result = caseRelated(slide);
				if (result == null) result = caseDimensionCatalog(slide);
				if (result == null) result = caseCommodityCatalog(slide);
				if (result == null) result = caseAccountCatalog(slide);
				if (result == null) result = caseSourceCatalog(slide);
				if (result == null) result = caseWorkable(slide);
				if (result == null) result = caseNamedElement(slide);
				if (result == null) result = caseStringIdentity(slide);
				if (result == null) result = caseDocumented(slide);
				if (result == null) result = caseMarked(slide);
				if (result == null) result = caseAccessControlled(slide);
				if (result == null) result = caseReferrable(slide);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.MASTER_SLIDE: {
				MasterSlide masterSlide = (MasterSlide)theEObject;
				T result = caseMasterSlide(masterSlide);
				if (result == null) result = caseSlide(masterSlide);
				if (result == null) result = caseDiagram(masterSlide);
				if (result == null) result = caseDiagramElement(masterSlide);
				if (result == null) result = caseAttributed(masterSlide);
				if (result == null) result = caseSituated(masterSlide);
				if (result == null) result = caseStaged(masterSlide);
				if (result == null) result = caseKinded(masterSlide);
				if (result == null) result = caseSatisfier(masterSlide);
				if (result == null) result = caseLedger(masterSlide);
				if (result == null) result = caseModelElement(masterSlide);
				if (result == null) result = caseNamed(masterSlide);
				if (result == null) result = caseUndergoer(masterSlide);
				if (result == null) result = caseSealedElement(masterSlide);
				if (result == null) result = caseRelated(masterSlide);
				if (result == null) result = caseDimensionCatalog(masterSlide);
				if (result == null) result = caseCommodityCatalog(masterSlide);
				if (result == null) result = caseAccountCatalog(masterSlide);
				if (result == null) result = caseSourceCatalog(masterSlide);
				if (result == null) result = caseWorkable(masterSlide);
				if (result == null) result = caseNamedElement(masterSlide);
				if (result == null) result = caseStringIdentity(masterSlide);
				if (result == null) result = caseDocumented(masterSlide);
				if (result == null) result = caseMarked(masterSlide);
				if (result == null) result = caseAccessControlled(masterSlide);
				if (result == null) result = caseReferrable(masterSlide);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.NOTES: {
				Notes notes = (Notes)theEObject;
				T result = caseNotes(notes);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.SHAPE: {
				Shape shape = (Shape)theEObject;
				T result = caseShape(shape);
				if (result == null) result = caseNode(shape);
				if (result == null) result = caseConnectable(shape);
				if (result == null) result = caseDiagramElement(shape);
				if (result == null) result = caseAttributed(shape);
				if (result == null) result = caseSituated(shape);
				if (result == null) result = caseStaged(shape);
				if (result == null) result = caseKinded(shape);
				if (result == null) result = caseSatisfier(shape);
				if (result == null) result = caseLedger(shape);
				if (result == null) result = caseModelElement(shape);
				if (result == null) result = caseNamed(shape);
				if (result == null) result = caseUndergoer(shape);
				if (result == null) result = caseSealedElement(shape);
				if (result == null) result = caseRelated(shape);
				if (result == null) result = caseDimensionCatalog(shape);
				if (result == null) result = caseCommodityCatalog(shape);
				if (result == null) result = caseAccountCatalog(shape);
				if (result == null) result = caseSourceCatalog(shape);
				if (result == null) result = caseWorkable(shape);
				if (result == null) result = caseNamedElement(shape);
				if (result == null) result = caseStringIdentity(shape);
				if (result == null) result = caseDocumented(shape);
				if (result == null) result = caseMarked(shape);
				if (result == null) result = caseAccessControlled(shape);
				if (result == null) result = caseReferrable(shape);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.GROUP_SHAPE: {
				GroupShape groupShape = (GroupShape)theEObject;
				T result = caseGroupShape(groupShape);
				if (result == null) result = caseShape(groupShape);
				if (result == null) result = caseNode(groupShape);
				if (result == null) result = caseConnectable(groupShape);
				if (result == null) result = caseDiagramElement(groupShape);
				if (result == null) result = caseAttributed(groupShape);
				if (result == null) result = caseSituated(groupShape);
				if (result == null) result = caseStaged(groupShape);
				if (result == null) result = caseKinded(groupShape);
				if (result == null) result = caseSatisfier(groupShape);
				if (result == null) result = caseLedger(groupShape);
				if (result == null) result = caseModelElement(groupShape);
				if (result == null) result = caseNamed(groupShape);
				if (result == null) result = caseUndergoer(groupShape);
				if (result == null) result = caseSealedElement(groupShape);
				if (result == null) result = caseRelated(groupShape);
				if (result == null) result = caseDimensionCatalog(groupShape);
				if (result == null) result = caseCommodityCatalog(groupShape);
				if (result == null) result = caseAccountCatalog(groupShape);
				if (result == null) result = caseSourceCatalog(groupShape);
				if (result == null) result = caseWorkable(groupShape);
				if (result == null) result = caseNamedElement(groupShape);
				if (result == null) result = caseStringIdentity(groupShape);
				if (result == null) result = caseDocumented(groupShape);
				if (result == null) result = caseMarked(groupShape);
				if (result == null) result = caseAccessControlled(groupShape);
				if (result == null) result = caseReferrable(groupShape);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.TEXT_SHAPE: {
				TextShape textShape = (TextShape)theEObject;
				T result = caseTextShape(textShape);
				if (result == null) result = caseShape(textShape);
				if (result == null) result = caseNode(textShape);
				if (result == null) result = caseConnectable(textShape);
				if (result == null) result = caseDiagramElement(textShape);
				if (result == null) result = caseAttributed(textShape);
				if (result == null) result = caseSituated(textShape);
				if (result == null) result = caseStaged(textShape);
				if (result == null) result = caseKinded(textShape);
				if (result == null) result = caseSatisfier(textShape);
				if (result == null) result = caseLedger(textShape);
				if (result == null) result = caseModelElement(textShape);
				if (result == null) result = caseNamed(textShape);
				if (result == null) result = caseUndergoer(textShape);
				if (result == null) result = caseSealedElement(textShape);
				if (result == null) result = caseRelated(textShape);
				if (result == null) result = caseDimensionCatalog(textShape);
				if (result == null) result = caseCommodityCatalog(textShape);
				if (result == null) result = caseAccountCatalog(textShape);
				if (result == null) result = caseSourceCatalog(textShape);
				if (result == null) result = caseWorkable(textShape);
				if (result == null) result = caseNamedElement(textShape);
				if (result == null) result = caseStringIdentity(textShape);
				if (result == null) result = caseDocumented(textShape);
				if (result == null) result = caseMarked(textShape);
				if (result == null) result = caseAccessControlled(textShape);
				if (result == null) result = caseReferrable(textShape);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.PARAGRAPH: {
				Paragraph paragraph = (Paragraph)theEObject;
				T result = caseParagraph(paragraph);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.TEXT_RUN: {
				TextRun textRun = (TextRun)theEObject;
				T result = caseTextRun(textRun);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.IMAGE_SHAPE: {
				ImageShape imageShape = (ImageShape)theEObject;
				T result = caseImageShape(imageShape);
				if (result == null) result = caseShape(imageShape);
				if (result == null) result = caseNode(imageShape);
				if (result == null) result = caseConnectable(imageShape);
				if (result == null) result = caseDiagramElement(imageShape);
				if (result == null) result = caseAttributed(imageShape);
				if (result == null) result = caseSituated(imageShape);
				if (result == null) result = caseStaged(imageShape);
				if (result == null) result = caseKinded(imageShape);
				if (result == null) result = caseSatisfier(imageShape);
				if (result == null) result = caseLedger(imageShape);
				if (result == null) result = caseModelElement(imageShape);
				if (result == null) result = caseNamed(imageShape);
				if (result == null) result = caseUndergoer(imageShape);
				if (result == null) result = caseSealedElement(imageShape);
				if (result == null) result = caseRelated(imageShape);
				if (result == null) result = caseDimensionCatalog(imageShape);
				if (result == null) result = caseCommodityCatalog(imageShape);
				if (result == null) result = caseAccountCatalog(imageShape);
				if (result == null) result = caseSourceCatalog(imageShape);
				if (result == null) result = caseWorkable(imageShape);
				if (result == null) result = caseNamedElement(imageShape);
				if (result == null) result = caseStringIdentity(imageShape);
				if (result == null) result = caseDocumented(imageShape);
				if (result == null) result = caseMarked(imageShape);
				if (result == null) result = caseAccessControlled(imageShape);
				if (result == null) result = caseReferrable(imageShape);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.MEDIA_SHAPE: {
				MediaShape mediaShape = (MediaShape)theEObject;
				T result = caseMediaShape(mediaShape);
				if (result == null) result = caseShape(mediaShape);
				if (result == null) result = caseNode(mediaShape);
				if (result == null) result = caseConnectable(mediaShape);
				if (result == null) result = caseDiagramElement(mediaShape);
				if (result == null) result = caseAttributed(mediaShape);
				if (result == null) result = caseSituated(mediaShape);
				if (result == null) result = caseStaged(mediaShape);
				if (result == null) result = caseKinded(mediaShape);
				if (result == null) result = caseSatisfier(mediaShape);
				if (result == null) result = caseLedger(mediaShape);
				if (result == null) result = caseModelElement(mediaShape);
				if (result == null) result = caseNamed(mediaShape);
				if (result == null) result = caseUndergoer(mediaShape);
				if (result == null) result = caseSealedElement(mediaShape);
				if (result == null) result = caseRelated(mediaShape);
				if (result == null) result = caseDimensionCatalog(mediaShape);
				if (result == null) result = caseCommodityCatalog(mediaShape);
				if (result == null) result = caseAccountCatalog(mediaShape);
				if (result == null) result = caseSourceCatalog(mediaShape);
				if (result == null) result = caseWorkable(mediaShape);
				if (result == null) result = caseNamedElement(mediaShape);
				if (result == null) result = caseStringIdentity(mediaShape);
				if (result == null) result = caseDocumented(mediaShape);
				if (result == null) result = caseMarked(mediaShape);
				if (result == null) result = caseAccessControlled(mediaShape);
				if (result == null) result = caseReferrable(mediaShape);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.TABLE_SHAPE: {
				TableShape tableShape = (TableShape)theEObject;
				T result = caseTableShape(tableShape);
				if (result == null) result = caseShape(tableShape);
				if (result == null) result = caseNode(tableShape);
				if (result == null) result = caseConnectable(tableShape);
				if (result == null) result = caseDiagramElement(tableShape);
				if (result == null) result = caseAttributed(tableShape);
				if (result == null) result = caseSituated(tableShape);
				if (result == null) result = caseStaged(tableShape);
				if (result == null) result = caseKinded(tableShape);
				if (result == null) result = caseSatisfier(tableShape);
				if (result == null) result = caseLedger(tableShape);
				if (result == null) result = caseModelElement(tableShape);
				if (result == null) result = caseNamed(tableShape);
				if (result == null) result = caseUndergoer(tableShape);
				if (result == null) result = caseSealedElement(tableShape);
				if (result == null) result = caseRelated(tableShape);
				if (result == null) result = caseDimensionCatalog(tableShape);
				if (result == null) result = caseCommodityCatalog(tableShape);
				if (result == null) result = caseAccountCatalog(tableShape);
				if (result == null) result = caseSourceCatalog(tableShape);
				if (result == null) result = caseWorkable(tableShape);
				if (result == null) result = caseNamedElement(tableShape);
				if (result == null) result = caseStringIdentity(tableShape);
				if (result == null) result = caseDocumented(tableShape);
				if (result == null) result = caseMarked(tableShape);
				if (result == null) result = caseAccessControlled(tableShape);
				if (result == null) result = caseReferrable(tableShape);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.ROW: {
				Row row = (Row)theEObject;
				T result = caseRow(row);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.CELL: {
				Cell cell = (Cell)theEObject;
				T result = caseCell(cell);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PresentationPackage.CONNECTOR_SHAPE: {
				ConnectorShape connectorShape = (ConnectorShape)theEObject;
				T result = caseConnectorShape(connectorShape);
				if (result == null) result = caseConnection(connectorShape);
				if (result == null) result = caseDiagramElement(connectorShape);
				if (result == null) result = caseAttributed(connectorShape);
				if (result == null) result = caseSituated(connectorShape);
				if (result == null) result = caseStaged(connectorShape);
				if (result == null) result = caseKinded(connectorShape);
				if (result == null) result = caseSatisfier(connectorShape);
				if (result == null) result = caseLedger(connectorShape);
				if (result == null) result = caseModelElement(connectorShape);
				if (result == null) result = caseNamed(connectorShape);
				if (result == null) result = caseUndergoer(connectorShape);
				if (result == null) result = caseSealedElement(connectorShape);
				if (result == null) result = caseRelated(connectorShape);
				if (result == null) result = caseDimensionCatalog(connectorShape);
				if (result == null) result = caseCommodityCatalog(connectorShape);
				if (result == null) result = caseAccountCatalog(connectorShape);
				if (result == null) result = caseSourceCatalog(connectorShape);
				if (result == null) result = caseWorkable(connectorShape);
				if (result == null) result = caseNamedElement(connectorShape);
				if (result == null) result = caseStringIdentity(connectorShape);
				if (result == null) result = caseDocumented(connectorShape);
				if (result == null) result = caseMarked(connectorShape);
				if (result == null) result = caseAccessControlled(connectorShape);
				if (result == null) result = caseReferrable(connectorShape);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Presentation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Presentation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePresentation(Presentation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Slide</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Slide</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSlide(Slide object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Master Slide</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Master Slide</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMasterSlide(MasterSlide object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Notes</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Notes</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNotes(Notes object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Shape</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Shape</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseShape(Shape object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Group Shape</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Group Shape</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGroupShape(GroupShape object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Text Shape</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Text Shape</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTextShape(TextShape object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Paragraph</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Paragraph</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseParagraph(Paragraph object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Text Run</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Text Run</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTextRun(TextRun object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Image Shape</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Image Shape</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseImageShape(ImageShape object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Media Shape</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Media Shape</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMediaShape(MediaShape object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Table Shape</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Table Shape</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTableShape(TableShape object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Row</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Row</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRow(Row object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Cell</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Cell</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCell(Cell object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Connector Shape</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Connector Shape</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseConnectorShape(ConnectorShape object) {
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
	 * Returns the result of interpreting the object as an instance of '<em>Attributed</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Attributed</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAttributed(Attributed object) {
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
	 * Returns the result of interpreting the object as an instance of '<em>Dimension Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Dimension Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDimensionCatalog(DimensionCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Commodity Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Commodity Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCommodityCatalog(CommodityCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Account Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Account Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAccountCatalog(AccountCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Source Catalog</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Source Catalog</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSourceCatalog(SourceCatalog object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Workable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Workable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseWorkable(Workable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Ledger</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Ledger</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLedger(Ledger object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDiagramElement(DiagramElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Diagram</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Diagram</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDiagram(Diagram object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Connectable</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Connectable</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseConnectable(Connectable object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Node</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Node</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNode(Node object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Connection</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Connection</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseConnection(Connection object) {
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

} //PresentationSwitch
