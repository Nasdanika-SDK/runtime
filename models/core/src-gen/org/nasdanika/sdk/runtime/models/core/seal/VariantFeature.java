/**
 */
package org.nasdanika.sdk.runtime.models.core.seal;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.ModelElement;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Variant Feature</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * One slot, many values, selected by the reading principal: encryption
 * turned inside out. Values need not be encrypted (a tax rate is public
 * but differs by jurisdiction) but each variant is signable so the value
 * a reader resolves is attributable and tamper-evident.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.seal.VariantFeature#getFeature <em>Feature</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.seal.VariantFeature#getVariants <em>Variants</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.seal.SealPackage#getVariantFeature()
 * @model
 * @generated
 */
public interface VariantFeature extends ModelElement {
	/**
	 * Returns the value of the '<em><b>Feature</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 *  Structural feature name on the protected element.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Feature</em>' attribute.
	 * @see #setFeature(String)
	 * @see org.nasdanika.sdk.runtime.models.core.seal.SealPackage#getVariantFeature_Feature()
	 * @model unique="false"
	 * @generated
	 */
	String getFeature();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.seal.VariantFeature#getFeature <em>Feature</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Feature</em>' attribute.
	 * @see #getFeature()
	 * @generated
	 */
	void setFeature(String value);

	/**
	 * Returns the value of the '<em><b>Variants</b></em>' containment reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.seal.Variant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Variants</em>' containment reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.seal.SealPackage#getVariantFeature_Variants()
	 * @model containment="true"
	 * @generated
	 */
	EList<Variant> getVariants();

} // VariantFeature
