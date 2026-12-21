/**
 */
package org.nasdanika.sdk.runtime.models.markdown.impl;

import org.eclipse.emf.ecore.EClass;

import org.nasdanika.sdk.runtime.models.markdown.MarkdownPackage;
import org.nasdanika.sdk.runtime.models.markdown.TableBlock;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Table Block</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public class TableBlockImpl extends BlockImpl implements TableBlock {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TableBlockImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MarkdownPackage.Literals.TABLE_BLOCK;
	}

} //TableBlockImpl
