/**
 */
package org.nasdanika.sdk.runtime.models.diagram.util;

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

import org.nasdanika.sdk.runtime.models.diagram.*;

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
 * @see org.nasdanika.sdk.runtime.models.diagram.DiagramPackage
 * @generated
 */
public class DiagramSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static DiagramPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public DiagramSwitch() {
		if (modelPackage == null) {
			modelPackage = DiagramPackage.eINSTANCE;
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
			case DiagramPackage.POINT: {
				Point point = (Point)theEObject;
				T result = casePoint(point);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case DiagramPackage.BOUNDS: {
				Bounds bounds = (Bounds)theEObject;
				T result = caseBounds(bounds);
				if (result == null) result = casePoint(bounds);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case DiagramPackage.DIAGRAM_ELEMENT: {
				DiagramElement diagramElement = (DiagramElement)theEObject;
				T result = caseDiagramElement(diagramElement);
				if (result == null) result = caseAttributed(diagramElement);
				if (result == null) result = caseSituated(diagramElement);
				if (result == null) result = caseStaged(diagramElement);
				if (result == null) result = caseKinded(diagramElement);
				if (result == null) result = caseSatisfier(diagramElement);
				if (result == null) result = caseLedger(diagramElement);
				if (result == null) result = caseModelElement(diagramElement);
				if (result == null) result = caseNamed(diagramElement);
				if (result == null) result = caseUndergoer(diagramElement);
				if (result == null) result = caseSealedElement(diagramElement);
				if (result == null) result = caseRelated(diagramElement);
				if (result == null) result = caseDimensionCatalog(diagramElement);
				if (result == null) result = caseCommodityCatalog(diagramElement);
				if (result == null) result = caseAccountCatalog(diagramElement);
				if (result == null) result = caseSourceCatalog(diagramElement);
				if (result == null) result = caseWorkable(diagramElement);
				if (result == null) result = caseNamedElement(diagramElement);
				if (result == null) result = caseStringIdentity(diagramElement);
				if (result == null) result = caseDocumented(diagramElement);
				if (result == null) result = caseMarked(diagramElement);
				if (result == null) result = caseAccessControlled(diagramElement);
				if (result == null) result = caseReferrable(diagramElement);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case DiagramPackage.DIAGRAM: {
				Diagram diagram = (Diagram)theEObject;
				T result = caseDiagram(diagram);
				if (result == null) result = caseDiagramElement(diagram);
				if (result == null) result = caseAttributed(diagram);
				if (result == null) result = caseSituated(diagram);
				if (result == null) result = caseStaged(diagram);
				if (result == null) result = caseKinded(diagram);
				if (result == null) result = caseSatisfier(diagram);
				if (result == null) result = caseLedger(diagram);
				if (result == null) result = caseModelElement(diagram);
				if (result == null) result = caseNamed(diagram);
				if (result == null) result = caseUndergoer(diagram);
				if (result == null) result = caseSealedElement(diagram);
				if (result == null) result = caseRelated(diagram);
				if (result == null) result = caseDimensionCatalog(diagram);
				if (result == null) result = caseCommodityCatalog(diagram);
				if (result == null) result = caseAccountCatalog(diagram);
				if (result == null) result = caseSourceCatalog(diagram);
				if (result == null) result = caseWorkable(diagram);
				if (result == null) result = caseNamedElement(diagram);
				if (result == null) result = caseStringIdentity(diagram);
				if (result == null) result = caseDocumented(diagram);
				if (result == null) result = caseMarked(diagram);
				if (result == null) result = caseAccessControlled(diagram);
				if (result == null) result = caseReferrable(diagram);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case DiagramPackage.LAYER: {
				Layer layer = (Layer)theEObject;
				T result = caseLayer(layer);
				if (result == null) result = caseDiagramElement(layer);
				if (result == null) result = caseAttributed(layer);
				if (result == null) result = caseSituated(layer);
				if (result == null) result = caseStaged(layer);
				if (result == null) result = caseKinded(layer);
				if (result == null) result = caseSatisfier(layer);
				if (result == null) result = caseLedger(layer);
				if (result == null) result = caseModelElement(layer);
				if (result == null) result = caseNamed(layer);
				if (result == null) result = caseUndergoer(layer);
				if (result == null) result = caseSealedElement(layer);
				if (result == null) result = caseRelated(layer);
				if (result == null) result = caseDimensionCatalog(layer);
				if (result == null) result = caseCommodityCatalog(layer);
				if (result == null) result = caseAccountCatalog(layer);
				if (result == null) result = caseSourceCatalog(layer);
				if (result == null) result = caseWorkable(layer);
				if (result == null) result = caseNamedElement(layer);
				if (result == null) result = caseStringIdentity(layer);
				if (result == null) result = caseDocumented(layer);
				if (result == null) result = caseMarked(layer);
				if (result == null) result = caseAccessControlled(layer);
				if (result == null) result = caseReferrable(layer);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case DiagramPackage.CONNECTABLE: {
				Connectable connectable = (Connectable)theEObject;
				T result = caseConnectable(connectable);
				if (result == null) result = caseDiagramElement(connectable);
				if (result == null) result = caseAttributed(connectable);
				if (result == null) result = caseSituated(connectable);
				if (result == null) result = caseStaged(connectable);
				if (result == null) result = caseKinded(connectable);
				if (result == null) result = caseSatisfier(connectable);
				if (result == null) result = caseLedger(connectable);
				if (result == null) result = caseModelElement(connectable);
				if (result == null) result = caseNamed(connectable);
				if (result == null) result = caseUndergoer(connectable);
				if (result == null) result = caseSealedElement(connectable);
				if (result == null) result = caseRelated(connectable);
				if (result == null) result = caseDimensionCatalog(connectable);
				if (result == null) result = caseCommodityCatalog(connectable);
				if (result == null) result = caseAccountCatalog(connectable);
				if (result == null) result = caseSourceCatalog(connectable);
				if (result == null) result = caseWorkable(connectable);
				if (result == null) result = caseNamedElement(connectable);
				if (result == null) result = caseStringIdentity(connectable);
				if (result == null) result = caseDocumented(connectable);
				if (result == null) result = caseMarked(connectable);
				if (result == null) result = caseAccessControlled(connectable);
				if (result == null) result = caseReferrable(connectable);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case DiagramPackage.NODE: {
				Node node = (Node)theEObject;
				T result = caseNode(node);
				if (result == null) result = caseConnectable(node);
				if (result == null) result = caseDiagramElement(node);
				if (result == null) result = caseAttributed(node);
				if (result == null) result = caseSituated(node);
				if (result == null) result = caseStaged(node);
				if (result == null) result = caseKinded(node);
				if (result == null) result = caseSatisfier(node);
				if (result == null) result = caseLedger(node);
				if (result == null) result = caseModelElement(node);
				if (result == null) result = caseNamed(node);
				if (result == null) result = caseUndergoer(node);
				if (result == null) result = caseSealedElement(node);
				if (result == null) result = caseRelated(node);
				if (result == null) result = caseDimensionCatalog(node);
				if (result == null) result = caseCommodityCatalog(node);
				if (result == null) result = caseAccountCatalog(node);
				if (result == null) result = caseSourceCatalog(node);
				if (result == null) result = caseWorkable(node);
				if (result == null) result = caseNamedElement(node);
				if (result == null) result = caseStringIdentity(node);
				if (result == null) result = caseDocumented(node);
				if (result == null) result = caseMarked(node);
				if (result == null) result = caseAccessControlled(node);
				if (result == null) result = caseReferrable(node);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case DiagramPackage.PORT: {
				Port port = (Port)theEObject;
				T result = casePort(port);
				if (result == null) result = caseConnectable(port);
				if (result == null) result = caseDiagramElement(port);
				if (result == null) result = caseAttributed(port);
				if (result == null) result = caseSituated(port);
				if (result == null) result = caseStaged(port);
				if (result == null) result = caseKinded(port);
				if (result == null) result = caseSatisfier(port);
				if (result == null) result = caseLedger(port);
				if (result == null) result = caseModelElement(port);
				if (result == null) result = caseNamed(port);
				if (result == null) result = caseUndergoer(port);
				if (result == null) result = caseSealedElement(port);
				if (result == null) result = caseRelated(port);
				if (result == null) result = caseDimensionCatalog(port);
				if (result == null) result = caseCommodityCatalog(port);
				if (result == null) result = caseAccountCatalog(port);
				if (result == null) result = caseSourceCatalog(port);
				if (result == null) result = caseWorkable(port);
				if (result == null) result = caseNamedElement(port);
				if (result == null) result = caseStringIdentity(port);
				if (result == null) result = caseDocumented(port);
				if (result == null) result = caseMarked(port);
				if (result == null) result = caseAccessControlled(port);
				if (result == null) result = caseReferrable(port);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case DiagramPackage.CONNECTION: {
				Connection connection = (Connection)theEObject;
				T result = caseConnection(connection);
				if (result == null) result = caseDiagramElement(connection);
				if (result == null) result = caseAttributed(connection);
				if (result == null) result = caseSituated(connection);
				if (result == null) result = caseStaged(connection);
				if (result == null) result = caseKinded(connection);
				if (result == null) result = caseSatisfier(connection);
				if (result == null) result = caseLedger(connection);
				if (result == null) result = caseModelElement(connection);
				if (result == null) result = caseNamed(connection);
				if (result == null) result = caseUndergoer(connection);
				if (result == null) result = caseSealedElement(connection);
				if (result == null) result = caseRelated(connection);
				if (result == null) result = caseDimensionCatalog(connection);
				if (result == null) result = caseCommodityCatalog(connection);
				if (result == null) result = caseAccountCatalog(connection);
				if (result == null) result = caseSourceCatalog(connection);
				if (result == null) result = caseWorkable(connection);
				if (result == null) result = caseNamedElement(connection);
				if (result == null) result = caseStringIdentity(connection);
				if (result == null) result = caseDocumented(connection);
				if (result == null) result = caseMarked(connection);
				if (result == null) result = caseAccessControlled(connection);
				if (result == null) result = caseReferrable(connection);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case DiagramPackage.LABEL: {
				Label label = (Label)theEObject;
				T result = caseLabel(label);
				if (result == null) result = caseNode(label);
				if (result == null) result = caseConnectable(label);
				if (result == null) result = caseDiagramElement(label);
				if (result == null) result = caseAttributed(label);
				if (result == null) result = caseSituated(label);
				if (result == null) result = caseStaged(label);
				if (result == null) result = caseKinded(label);
				if (result == null) result = caseSatisfier(label);
				if (result == null) result = caseLedger(label);
				if (result == null) result = caseModelElement(label);
				if (result == null) result = caseNamed(label);
				if (result == null) result = caseUndergoer(label);
				if (result == null) result = caseSealedElement(label);
				if (result == null) result = caseRelated(label);
				if (result == null) result = caseDimensionCatalog(label);
				if (result == null) result = caseCommodityCatalog(label);
				if (result == null) result = caseAccountCatalog(label);
				if (result == null) result = caseSourceCatalog(label);
				if (result == null) result = caseWorkable(label);
				if (result == null) result = caseNamedElement(label);
				if (result == null) result = caseStringIdentity(label);
				if (result == null) result = caseDocumented(label);
				if (result == null) result = caseMarked(label);
				if (result == null) result = caseAccessControlled(label);
				if (result == null) result = caseReferrable(label);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Point</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Point</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePoint(Point object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bounds</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bounds</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBounds(Bounds object) {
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
	 * Returns the result of interpreting the object as an instance of '<em>Layer</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Layer</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLayer(Layer object) {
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
	 * Returns the result of interpreting the object as an instance of '<em>Port</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Port</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePort(Port object) {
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
	 * Returns the result of interpreting the object as an instance of '<em>Label</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Label</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLabel(Label object) {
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

} //DiagramSwitch
