/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding;

import org.eclipse.emf.common.util.EList;

import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.occupancy.Region;

import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Exploration</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * * Embodiments made by a program to be evaluated, as many as the budget allows.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration#getStrategy <em>Strategy</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration#getRegion <em>Region</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration#getBudget <em>Budget</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration#getProduced <em>Produced</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getExploration()
 * @model
 * @generated
 */
public interface Exploration extends NamedElement, Workable {
	/**
	 * Returns the value of the '<em><b>Strategy</b></em>' attribute.
	 * The literals are from the enumeration {@link org.nasdanika.sdk.runtime.models.core.decision.binding.ExplorationStrategy}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Strategy</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.ExplorationStrategy
	 * @see #setStrategy(ExplorationStrategy)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getExploration_Strategy()
	 * @model unique="false"
	 * @generated
	 */
	ExplorationStrategy getStrategy();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration#getStrategy <em>Strategy</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Strategy</em>' attribute.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.ExplorationStrategy
	 * @see #getStrategy()
	 * @generated
	 */
	void setStrategy(ExplorationStrategy value);

	/**
	 * Returns the value of the '<em><b>Region</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The part of the design space that is of interest: extents on criteria, such as cost up to 2000 a month.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Region</em>' containment reference.
	 * @see #setRegion(Region)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getExploration_Region()
	 * @model containment="true"
	 * @generated
	 */
	Region getRegion();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration#getRegion <em>Region</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Region</em>' containment reference.
	 * @see #getRegion()
	 * @generated
	 */
	void setRegion(Region value);

	/**
	 * Returns the value of the '<em><b>Budget</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * When to stop: a number of runs, an amount, a time.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Budget</em>' attribute.
	 * @see #setBudget(String)
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getExploration_Budget()
	 * @model unique="false"
	 * @generated
	 */
	String getBudget();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.decision.binding.Exploration#getBudget <em>Budget</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Budget</em>' attribute.
	 * @see #getBudget()
	 * @generated
	 */
	void setBudget(String value);

	/**
	 * Returns the value of the '<em><b>Produced</b></em>' reference list.
	 * The list contents are of type {@link org.nasdanika.sdk.runtime.models.core.decision.binding.Embodiment}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * What came out. The embodiments are in the design space.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Produced</em>' reference list.
	 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getExploration_Produced()
	 * @model
	 * @generated
	 */
	EList<Embodiment> getProduced();

} // Exploration
