/**
 */
package org.nasdanika.sdk.runtime.models.core.enterprise;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Viewpoint</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A way of looking that frames concerns: "monthly statement". Its documentation says how to read
 * the views made from it.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Viewpoint#getFrames <em>Frames</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.enterprise.Viewpoint#getElementKinds <em>Element Kinds</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getViewpoint()
 * @model
 * @generated
 */
public interface Viewpoint extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Frames</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.enterprise.Concern}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Frames</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getViewpoint_Frames()
	 * @model
	 * @generated
	 */
	EList<Concern> getFrames();

	/**
	 * Returns the value of the '<em><b>Element Kinds</b></em>' reference list.
	 * The list contents are of type {@link org.eclipse.emf.ecore.EClass}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The kinds of representation elements the viewpoint is made of: a table, a Sankey chart.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Element Kinds</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage#getViewpoint_ElementKinds()
	 * @model
	 * @generated
	 */
	EList<EClass> getElementKinds();

} // Viewpoint
