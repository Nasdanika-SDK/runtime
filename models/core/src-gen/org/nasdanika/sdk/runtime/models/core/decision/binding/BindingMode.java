/**
 */
package org.nasdanika.sdk.runtime.models.core.decision.binding;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Mode</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * <!-- begin-model-doc -->
 * * How a decision can be made.
 * <!-- end-model-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage#getBindingMode()
 * @model
 * @generated
 */
public enum BindingMode implements Enumerator {
	/**
	 * The '<em><b>NOW</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * With what is known: there is no reason to wait.
	 * <!-- end-model-doc -->
	 * @see #NOW_VALUE
	 * @generated
	 * @ordered
	 */
	NOW(0, "NOW", "NOW"),

	/**
	 * The '<em><b>ON TRIGGER</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * When something is known that is not known yet.
	 * <!-- end-model-doc -->
	 * @see #ON_TRIGGER_VALUE
	 * @generated
	 * @ordered
	 */
	ON_TRIGGER(1, "ON_TRIGGER", "ON_TRIGGER"),

	/**
	 * The '<em><b>BY MEASUREMENT</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * By trying: the alternatives are run and measured.
	 * <!-- end-model-doc -->
	 * @see #BY_MEASUREMENT_VALUE
	 * @generated
	 * @ordered
	 */
	BY_MEASUREMENT(2, "BY_MEASUREMENT", "BY_MEASUREMENT");

	/**
	 * The '<em><b>NOW</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * With what is known: there is no reason to wait.
	 * <!-- end-model-doc -->
	 * @see #NOW
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int NOW_VALUE = 0;

	/**
	 * The '<em><b>ON TRIGGER</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * When something is known that is not known yet.
	 * <!-- end-model-doc -->
	 * @see #ON_TRIGGER
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int ON_TRIGGER_VALUE = 1;

	/**
	 * The '<em><b>BY MEASUREMENT</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * By trying: the alternatives are run and measured.
	 * <!-- end-model-doc -->
	 * @see #BY_MEASUREMENT
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int BY_MEASUREMENT_VALUE = 2;

	/**
	 * An array of all the '<em><b>Mode</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final BindingMode[] VALUES_ARRAY =
		new BindingMode[] {
			NOW,
			ON_TRIGGER,
			BY_MEASUREMENT,
		};

	/**
	 * A public read-only list of all the '<em><b>Mode</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<BindingMode> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Mode</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static BindingMode get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			BindingMode result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Mode</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static BindingMode getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			BindingMode result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Mode</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static BindingMode get(int value) {
		switch (value) {
			case NOW_VALUE: return NOW;
			case ON_TRIGGER_VALUE: return ON_TRIGGER;
			case BY_MEASUREMENT_VALUE: return BY_MEASUREMENT;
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
	private BindingMode(int value, String name, String literal) {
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
	
} //BindingMode
