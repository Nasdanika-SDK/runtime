/**
 */
package org.nasdanika.sdk.runtime.models.markdown.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.markdown.MarkdownPackage;
import org.nasdanika.sdk.runtime.models.markdown.TableCell;
import org.nasdanika.sdk.runtime.models.markdown.TableCellAlignment;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Table Cell</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.markdown.impl.TableCellImpl#getOpeningMarker <em>Opening Marker</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.markdown.impl.TableCellImpl#getText <em>Text</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.markdown.impl.TableCellImpl#getClosingMarker <em>Closing Marker</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.markdown.impl.TableCellImpl#getAlignment <em>Alignment</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TableCellImpl extends NodeImpl implements TableCell {
	/**
	 * The default value of the '{@link #getOpeningMarker() <em>Opening Marker</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOpeningMarker()
	 * @generated
	 * @ordered
	 */
	protected static final String OPENING_MARKER_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getText() <em>Text</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getText()
	 * @generated
	 * @ordered
	 */
	protected static final String TEXT_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getClosingMarker() <em>Closing Marker</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getClosingMarker()
	 * @generated
	 * @ordered
	 */
	protected static final String CLOSING_MARKER_EDEFAULT = null;

	/**
	 * The default value of the '{@link #getAlignment() <em>Alignment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAlignment()
	 * @generated
	 * @ordered
	 */
	protected static final TableCellAlignment ALIGNMENT_EDEFAULT = TableCellAlignment.LEFT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TableCellImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MarkdownPackage.Literals.TABLE_CELL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getOpeningMarker() {
		return (String)eDynamicGet(MarkdownPackage.TABLE_CELL__OPENING_MARKER, MarkdownPackage.Literals.TABLE_CELL__OPENING_MARKER, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setOpeningMarker(String newOpeningMarker) {
		eDynamicSet(MarkdownPackage.TABLE_CELL__OPENING_MARKER, MarkdownPackage.Literals.TABLE_CELL__OPENING_MARKER, newOpeningMarker);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getText() {
		return (String)eDynamicGet(MarkdownPackage.TABLE_CELL__TEXT, MarkdownPackage.Literals.TABLE_CELL__TEXT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setText(String newText) {
		eDynamicSet(MarkdownPackage.TABLE_CELL__TEXT, MarkdownPackage.Literals.TABLE_CELL__TEXT, newText);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getClosingMarker() {
		return (String)eDynamicGet(MarkdownPackage.TABLE_CELL__CLOSING_MARKER, MarkdownPackage.Literals.TABLE_CELL__CLOSING_MARKER, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setClosingMarker(String newClosingMarker) {
		eDynamicSet(MarkdownPackage.TABLE_CELL__CLOSING_MARKER, MarkdownPackage.Literals.TABLE_CELL__CLOSING_MARKER, newClosingMarker);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TableCellAlignment getAlignment() {
		return (TableCellAlignment)eDynamicGet(MarkdownPackage.TABLE_CELL__ALIGNMENT, MarkdownPackage.Literals.TABLE_CELL__ALIGNMENT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setAlignment(TableCellAlignment newAlignment) {
		eDynamicSet(MarkdownPackage.TABLE_CELL__ALIGNMENT, MarkdownPackage.Literals.TABLE_CELL__ALIGNMENT, newAlignment);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case MarkdownPackage.TABLE_CELL__OPENING_MARKER:
				return getOpeningMarker();
			case MarkdownPackage.TABLE_CELL__TEXT:
				return getText();
			case MarkdownPackage.TABLE_CELL__CLOSING_MARKER:
				return getClosingMarker();
			case MarkdownPackage.TABLE_CELL__ALIGNMENT:
				return getAlignment();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case MarkdownPackage.TABLE_CELL__OPENING_MARKER:
				setOpeningMarker((String)newValue);
				return;
			case MarkdownPackage.TABLE_CELL__TEXT:
				setText((String)newValue);
				return;
			case MarkdownPackage.TABLE_CELL__CLOSING_MARKER:
				setClosingMarker((String)newValue);
				return;
			case MarkdownPackage.TABLE_CELL__ALIGNMENT:
				setAlignment((TableCellAlignment)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case MarkdownPackage.TABLE_CELL__OPENING_MARKER:
				setOpeningMarker(OPENING_MARKER_EDEFAULT);
				return;
			case MarkdownPackage.TABLE_CELL__TEXT:
				setText(TEXT_EDEFAULT);
				return;
			case MarkdownPackage.TABLE_CELL__CLOSING_MARKER:
				setClosingMarker(CLOSING_MARKER_EDEFAULT);
				return;
			case MarkdownPackage.TABLE_CELL__ALIGNMENT:
				setAlignment(ALIGNMENT_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case MarkdownPackage.TABLE_CELL__OPENING_MARKER:
				return OPENING_MARKER_EDEFAULT == null ? getOpeningMarker() != null : !OPENING_MARKER_EDEFAULT.equals(getOpeningMarker());
			case MarkdownPackage.TABLE_CELL__TEXT:
				return TEXT_EDEFAULT == null ? getText() != null : !TEXT_EDEFAULT.equals(getText());
			case MarkdownPackage.TABLE_CELL__CLOSING_MARKER:
				return CLOSING_MARKER_EDEFAULT == null ? getClosingMarker() != null : !CLOSING_MARKER_EDEFAULT.equals(getClosingMarker());
			case MarkdownPackage.TABLE_CELL__ALIGNMENT:
				return getAlignment() != ALIGNMENT_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

} //TableCellImpl
