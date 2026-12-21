/**
 */
package org.nasdanika.sdk.runtime.models.core.change;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Feature Change</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * A change to one feature of the selected objects, by name: the objects may be of different classes.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.change.FeatureChange#getFeature <em>Feature</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getFeatureChange()
 * @model abstract="true"
 * @generated
 */
public interface FeatureChange extends Change {
	/**
	 * Returns the value of the '<em><b>Feature</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Feature</em>' attribute.
	 * @see #setFeature(String)
	 * @see org.nasdanika.sdk.runtime.models.core.change.ChangePackage#getFeatureChange_Feature()
	 * @model unique="false"
	 * @generated
	 */
	String getFeature();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.change.FeatureChange#getFeature <em>Feature</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Feature</em>' attribute.
	 * @see #getFeature()
	 * @generated
	 */
	void setFeature(String value);

} // FeatureChange
