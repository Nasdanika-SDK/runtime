/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Exploration Strategy</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * <!-- begin-model-doc -->
 * * How candidates are found.
 * <!-- end-model-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getExplorationStrategy()
 * @model
 * @generated
 */
public enum ExplorationStrategy implements Enumerator {
	/**
	 * The '<em><b>EXHAUSTIVE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Every combination that is possible.
	 * <!-- end-model-doc -->
	 * @see #EXHAUSTIVE_VALUE
	 * @generated
	 * @ordered
	 */
	EXHAUSTIVE(0, "EXHAUSTIVE", "EXHAUSTIVE"),

	/**
	 * The '<em><b>SAMPLE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Some of them, at random.
	 * <!-- end-model-doc -->
	 * @see #SAMPLE_VALUE
	 * @generated
	 * @ordered
	 */
	SAMPLE(1, "SAMPLE", "SAMPLE"),

	/**
	 * The '<em><b>SWEEP</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Along the values of parameters, step by step.
	 * <!-- end-model-doc -->
	 * @see #SWEEP_VALUE
	 * @generated
	 * @ordered
	 */
	SWEEP(2, "SWEEP", "SWEEP"),

	/**
	 * The '<em><b>ADAPTIVE</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Where the results so far are good.
	 * <!-- end-model-doc -->
	 * @see #ADAPTIVE_VALUE
	 * @generated
	 * @ordered
	 */
	ADAPTIVE(3, "ADAPTIVE", "ADAPTIVE");

	/**
	 * The '<em><b>EXHAUSTIVE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Every combination that is possible.
	 * <!-- end-model-doc -->
	 * @see #EXHAUSTIVE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int EXHAUSTIVE_VALUE = 0;

	/**
	 * The '<em><b>SAMPLE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Some of them, at random.
	 * <!-- end-model-doc -->
	 * @see #SAMPLE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SAMPLE_VALUE = 1;

	/**
	 * The '<em><b>SWEEP</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Along the values of parameters, step by step.
	 * <!-- end-model-doc -->
	 * @see #SWEEP
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SWEEP_VALUE = 2;

	/**
	 * The '<em><b>ADAPTIVE</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * Where the results so far are good.
	 * <!-- end-model-doc -->
	 * @see #ADAPTIVE
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int ADAPTIVE_VALUE = 3;

	/**
	 * An array of all the '<em><b>Exploration Strategy</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final ExplorationStrategy[] VALUES_ARRAY =
		new ExplorationStrategy[] {
			EXHAUSTIVE,
			SAMPLE,
			SWEEP,
			ADAPTIVE,
		};

	/**
	 * A public read-only list of all the '<em><b>Exploration Strategy</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<ExplorationStrategy> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Exploration Strategy</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ExplorationStrategy get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ExplorationStrategy result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Exploration Strategy</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ExplorationStrategy getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ExplorationStrategy result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Exploration Strategy</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ExplorationStrategy get(int value) {
		switch (value) {
			case EXHAUSTIVE_VALUE: return EXHAUSTIVE;
			case SAMPLE_VALUE: return SAMPLE;
			case SWEEP_VALUE: return SWEEP;
			case ADAPTIVE_VALUE: return ADAPTIVE;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private ExplorationStrategy(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public int getValue() {
	  return value;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getName() {
	  return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getLiteral() {
	  return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}
	
} //ExplorationStrategy
