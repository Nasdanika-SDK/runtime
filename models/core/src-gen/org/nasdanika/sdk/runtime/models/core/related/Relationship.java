/**
 */
package org.nasdanika.sdk.runtime.models.core.related;

import org.eclipse.emf.ecore.EObject;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Relationship</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A relationship from the element that contains it to a target, which is any model element, in
 * this resource or another.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.related.Relationship#getSource <em>Source</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.related.Relationship#getTarget <em>Target</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.related.Relationship#getName <em>Name</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.related.RelatedPackage#getRelationship()
 * @model
 * @generated
 */
public interface Relationship extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Source</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.nasdanika.sdk.runtime.models.core.related.Related#getRelationships <em>Relationships</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source</em>' container reference.
	 * @see #setSource(Related)
	 * @see org.nasdanika.sdk.runtime.models.core.related.RelatedPackage#getRelationship_Source()
	 * @see org.nasdanika.sdk.runtime.models.core.related.Related#getRelationships
	 * @model opposite="relationships" transient="false"
	 * @generated
	 */
	Related getSource();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.related.Relationship#getSource <em>Source</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source</em>' container reference.
	 * @see #getSource()
	 * @generated
	 */
	void setSource(Related value);

	/**
	 * Returns the value of the '<em><b>Target</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Target</em>' reference.
	 * @see #setTarget(EObject)
	 * @see org.nasdanika.sdk.runtime.models.core.related.RelatedPackage#getRelationship_Target()
	 * @model
	 * @generated
	 */
	EObject getTarget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.related.Relationship#getTarget <em>Target</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target</em>' reference.
	 * @see #getTarget()
	 * @generated
	 */
	void setTarget(EObject value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * What the relationship is called where a kind is more than is needed: "depends on".
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.nasdanika.sdk.runtime.models.core.related.RelatedPackage#getRelationship_Name()
	 * @model unique="false"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.related.Relationship#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

} // Relationship
