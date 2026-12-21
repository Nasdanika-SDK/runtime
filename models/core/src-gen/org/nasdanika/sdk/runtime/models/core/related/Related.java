/**
 */
package org.nasdanika.sdk.runtime.models.core.related;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Related</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * An element that has relationships to other elements, each a model element of its own.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.related.Related#getRelationships <em>Relationships</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.related.RelatedPackage#getRelated()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface Related extends EObject {
	/**
	 * Returns the value of the '<em><b>Relationships</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.related.Relationship}.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.related.Relationship#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Relationships</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.related.RelatedPackage#getRelated_Relationships()
	 * @see org.nasdanika.sdk.runtime.models.core.related.Relationship#getSource
	 * @model opposite="source" containment="true"
	 * @generated
	 */
	EList<Relationship> getRelationships();

} // Related
