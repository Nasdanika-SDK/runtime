/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting;

import java.time.LocalDate;

import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Dated</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * *
 * Something that is as of a day: an entry, a conversion. The date is a value, and it is what most
 * entries need. Occupancies are for the rest: a date relative to the start of the composite entry
 * that contains this one, a date that is not exactly known, and dimensions other than the
 * calendar, such as the point of a design space an amount was measured at. The two are combined,
 * and the date wins over the occupancies on the calendar.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.Dated#getDate <em>Date</em>}</li>
 * </ul>
 *
 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getDated()
 * @model interface="true" abstract="true"
 * @generated
 */
public interface Dated extends Situated {
	/**
	 * Returns the value of the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * * The day. If it is set, it wins over the occupancies on the calendar.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Date</em>' attribute.
	 * @see #setDate(LocalDate)
	 * @see org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage#getDated_Date()
	 * @model unique="false" dataType="org.nasdanika.sdk.runtime.models.core.accounting.LocalDate"
	 * @generated
	 */
	LocalDate getDate();

	/**
	 * Sets the value of the '{@link org.nasdanika.sdk.runtime.models.core.accounting.Dated#getDate <em>Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Date</em>' attribute.
	 * @see #getDate()
	 * @generated
	 */
	void setDate(LocalDate value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The date, or what the occupancies say on the calendar, with a relative date resolved. For a
	 * composite assertion it is the last day; for an entry with neither, the date of the composite
	 * transaction it is a part of. Null if there is nothing to go by.
	 * <!-- end-model-doc -->
	 * @model kind="operation" dataType="org.nasdanika.sdk.runtime.models.core.accounting.LocalDate" unique="false"
	 * @generated
	 */
	LocalDate getEffectiveDate();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * *
	 * The date and the occupancies combined, as an occupancy that is not contained anywhere: the
	 * current occupancy with its extent on the calendar replaced by the effective date, or an
	 * occupancy of that date alone. For a composite assertion the extent on the calendar runs from
	 * its start to its date. Null if there is neither a date nor an occupancy.
	 * <!-- end-model-doc -->
	 * @model kind="operation" unique="false"
	 * @generated
	 */
	Occupancy getEffectiveOccupancy();

} // Dated
