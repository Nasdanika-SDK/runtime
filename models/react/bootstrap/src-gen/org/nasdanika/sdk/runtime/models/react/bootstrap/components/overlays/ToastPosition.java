/**
 */
package org.nasdanika.sdk.runtime.models.react.bootstrap.components.overlays;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Toast Position</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.nasdanika.sdk.runtime.models.react.bootstrap.components.overlays.OverlaysPackage#getToastPosition()
 * @model
 * @generated
 */
public enum ToastPosition implements Enumerator {
	/**
	 * The '<em><b>Top Start</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TOP_START_VALUE
	 * @generated
	 * @ordered
	 */
	TOP_START(0, "topStart", "top-start"),

	/**
	 * The '<em><b>Top Center</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TOP_CENTER_VALUE
	 * @generated
	 * @ordered
	 */
	TOP_CENTER(1, "topCenter", "top-center"),

	/**
	 * The '<em><b>Top End</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TOP_END_VALUE
	 * @generated
	 * @ordered
	 */
	TOP_END(2, "topEnd", "top-end"),

	/**
	 * The '<em><b>Middle Start</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MIDDLE_START_VALUE
	 * @generated
	 * @ordered
	 */
	MIDDLE_START(3, "middleStart", "middle-start"),

	/**
	 * The '<em><b>Middle Center</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MIDDLE_CENTER_VALUE
	 * @generated
	 * @ordered
	 */
	MIDDLE_CENTER(4, "middleCenter", "middle-center"),

	/**
	 * The '<em><b>Middle End</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MIDDLE_END_VALUE
	 * @generated
	 * @ordered
	 */
	MIDDLE_END(5, "middleEnd", "middle-end"),

	/**
	 * The '<em><b>Bottom Start</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BOTTOM_START_VALUE
	 * @generated
	 * @ordered
	 */
	BOTTOM_START(6, "bottomStart", "bottom-start"),

	/**
	 * The '<em><b>Bottom Center</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BOTTOM_CENTER_VALUE
	 * @generated
	 * @ordered
	 */
	BOTTOM_CENTER(7, "bottomCenter", "bottom-center"),

	/**
	 * The '<em><b>Bottom End</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BOTTOM_END_VALUE
	 * @generated
	 * @ordered
	 */
	BOTTOM_END(8, "bottomEnd", "bottom-end");

	/**
	 * The '<em><b>Top Start</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TOP_START
	 * @model name="topStart" literal="top-start"
	 * @generated
	 * @ordered
	 */
	public static final int TOP_START_VALUE = 0;

	/**
	 * The '<em><b>Top Center</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TOP_CENTER
	 * @model name="topCenter" literal="top-center"
	 * @generated
	 * @ordered
	 */
	public static final int TOP_CENTER_VALUE = 1;

	/**
	 * The '<em><b>Top End</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TOP_END
	 * @model name="topEnd" literal="top-end"
	 * @generated
	 * @ordered
	 */
	public static final int TOP_END_VALUE = 2;

	/**
	 * The '<em><b>Middle Start</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MIDDLE_START
	 * @model name="middleStart" literal="middle-start"
	 * @generated
	 * @ordered
	 */
	public static final int MIDDLE_START_VALUE = 3;

	/**
	 * The '<em><b>Middle Center</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MIDDLE_CENTER
	 * @model name="middleCenter" literal="middle-center"
	 * @generated
	 * @ordered
	 */
	public static final int MIDDLE_CENTER_VALUE = 4;

	/**
	 * The '<em><b>Middle End</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #MIDDLE_END
	 * @model name="middleEnd" literal="middle-end"
	 * @generated
	 * @ordered
	 */
	public static final int MIDDLE_END_VALUE = 5;

	/**
	 * The '<em><b>Bottom Start</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BOTTOM_START
	 * @model name="bottomStart" literal="bottom-start"
	 * @generated
	 * @ordered
	 */
	public static final int BOTTOM_START_VALUE = 6;

	/**
	 * The '<em><b>Bottom Center</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BOTTOM_CENTER
	 * @model name="bottomCenter" literal="bottom-center"
	 * @generated
	 * @ordered
	 */
	public static final int BOTTOM_CENTER_VALUE = 7;

	/**
	 * The '<em><b>Bottom End</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BOTTOM_END
	 * @model name="bottomEnd" literal="bottom-end"
	 * @generated
	 * @ordered
	 */
	public static final int BOTTOM_END_VALUE = 8;

	/**
	 * An array of all the '<em><b>Toast Position</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final ToastPosition[] VALUES_ARRAY =
		new ToastPosition[] {
			TOP_START,
			TOP_CENTER,
			TOP_END,
			MIDDLE_START,
			MIDDLE_CENTER,
			MIDDLE_END,
			BOTTOM_START,
			BOTTOM_CENTER,
			BOTTOM_END,
		};

	/**
	 * A public read-only list of all the '<em><b>Toast Position</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<ToastPosition> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Toast Position</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ToastPosition get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ToastPosition result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Toast Position</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ToastPosition getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ToastPosition result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Toast Position</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ToastPosition get(int value) {
		switch (value) {
			case TOP_START_VALUE: return TOP_START;
			case TOP_CENTER_VALUE: return TOP_CENTER;
			case TOP_END_VALUE: return TOP_END;
			case MIDDLE_START_VALUE: return MIDDLE_START;
			case MIDDLE_CENTER_VALUE: return MIDDLE_CENTER;
			case MIDDLE_END_VALUE: return MIDDLE_END;
			case BOTTOM_START_VALUE: return BOTTOM_START;
			case BOTTOM_CENTER_VALUE: return BOTTOM_CENTER;
			case BOTTOM_END_VALUE: return BOTTOM_END;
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
	private ToastPosition(int value, String name, String literal) {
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
	
} //ToastPosition
