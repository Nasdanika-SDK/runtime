/**
 */
package org.nasdanika.sdk.runtime.models.core.chart;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.nasdanika.sdk.runtime.models.core.document.DocumentPackage;

import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * <!-- begin-model-doc -->
 * Charts: a frame of data and the series drawn from it, as a block of a document.
 * 
 * The classes and the defaults are those of Recharts, where Recharts has one, so that a chart reads
 * the same to someone who knows it and an HTML writer is a near copy. What Recharts has for the DOM
 * (tab indexes, ARIA flags, CSS classes, event handlers, computed positions) is left out: a chart is
 * also written to SVG, Draw.io, a terminal and Markdown. A writer that needs more reads it from the
 * attributes a chart has as a block, under a prefix of its own: "echarts.", "recharts.".
 * 
 * The data is a frame of the document nano-model: named columns of equal length. A series names the
 * column it draws, as a dataKey does in Recharts. A table can show the same frame, by reference, so
 * "a chart replaced a table" changes the representation and not the data.
 * 
 * The model has no dependencies beyond the document nano-model. Writers do, and they are modules of
 * their own: SVG and Draw.io from one computed layout, a terminal through TamboUI's chart widgets,
 * HTML through ECharts or Recharts, and Markdown as the frame's table with the alternative text.
 * 
 * Departures from Recharts:
 *   - The x axis is the axis of categories and the y axes of values in either layout. A vertical
 *     layout turns the chart, so horizontal bars do not swap the types of the axes.
 *   - The start and end angles of a pie are 0 and 360, as in Recharts. The older Nasdanika model
 *     had them the other way round.
 *   - A cell names the category it styles, where a Recharts cell is matched by position.
 *   - A scatter holds its z axis, where a Recharts chart holds it and a scatter names it by id. A
 *     shade and a border by column are not in Recharts, which sets them with a cell per point.
 * <!-- end-model-doc -->
 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/GenModel modelDirectory='/org.nasdanika.sdk.runtime.models.core/src-gen' featureDelegation='Dynamic' complianceLevel='25' suppressGenModelAnnotations='false' copyrightFields='false' operationReflection='true' importOrganizing='true' basePackage='org.nasdanika.sdk.runtime.models.core'"
 * @generated
 */
public interface ChartPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "chart";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "https://runtime.sdk.nasdanika.org/models/core/chart";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "org.nasdanika.sdk.runtime.models.core.chart";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ChartPackage eINSTANCE = org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl <em>Chart</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getChart()
	 * @generated
	 */
	int CHART = 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__ID = DocumentPackage.BLOCK__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__DOCUMENTATION = DocumentPackage.BLOCK__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__DOC_REF = DocumentPackage.BLOCK__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__DOC_FORMAT = DocumentPackage.BLOCK__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__DOC_CONTENTS = DocumentPackage.BLOCK__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__DOC_SECTIONS = DocumentPackage.BLOCK__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__MARKERS = DocumentPackage.BLOCK__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__ICON = DocumentPackage.BLOCK__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__URIS = DocumentPackage.BLOCK__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__REPRESENTS = DocumentPackage.BLOCK__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Attributes</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__ATTRIBUTES = DocumentPackage.BLOCK__ATTRIBUTES;

	/**
	 * The feature id for the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__TITLE = DocumentPackage.BLOCK_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Alternative Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__ALTERNATIVE_TEXT = DocumentPackage.BLOCK_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Data</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__DATA = DocumentPackage.BLOCK_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Series</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__SERIES = DocumentPackage.BLOCK_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Legend</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__LEGEND = DocumentPackage.BLOCK_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Tooltip</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__TOOLTIP = DocumentPackage.BLOCK_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Colors</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__COLORS = DocumentPackage.BLOCK_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__WIDTH = DocumentPackage.BLOCK_FEATURE_COUNT + 7;

	/**
	 * The feature id for the '<em><b>Height</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART__HEIGHT = DocumentPackage.BLOCK_FEATURE_COUNT + 8;

	/**
	 * The number of structural features of the '<em>Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART_FEATURE_COUNT = DocumentPackage.BLOCK_FEATURE_COUNT + 9;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART___COLLECT__OBJECT_EREFERENCE_ELIST = DocumentPackage.BLOCK___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART___GET_REFERRERS__EREFERENCE = DocumentPackage.BLOCK___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CHART_OPERATION_COUNT = DocumentPackage.BLOCK_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianChartImpl <em>Cartesian Chart</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianChartImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getCartesianChart()
	 * @generated
	 */
	int CARTESIAN_CHART = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__ID = CHART__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__DOCUMENTATION = CHART__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__DOC_REF = CHART__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__DOC_FORMAT = CHART__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__DOC_CONTENTS = CHART__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__DOC_SECTIONS = CHART__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__MARKERS = CHART__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__ICON = CHART__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__URIS = CHART__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__REPRESENTS = CHART__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Attributes</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__ATTRIBUTES = CHART__ATTRIBUTES;

	/**
	 * The feature id for the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__TITLE = CHART__TITLE;

	/**
	 * The feature id for the '<em><b>Alternative Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__ALTERNATIVE_TEXT = CHART__ALTERNATIVE_TEXT;

	/**
	 * The feature id for the '<em><b>Data</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__DATA = CHART__DATA;

	/**
	 * The feature id for the '<em><b>Series</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__SERIES = CHART__SERIES;

	/**
	 * The feature id for the '<em><b>Legend</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__LEGEND = CHART__LEGEND;

	/**
	 * The feature id for the '<em><b>Tooltip</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__TOOLTIP = CHART__TOOLTIP;

	/**
	 * The feature id for the '<em><b>Colors</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__COLORS = CHART__COLORS;

	/**
	 * The feature id for the '<em><b>Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__WIDTH = CHART__WIDTH;

	/**
	 * The feature id for the '<em><b>Height</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__HEIGHT = CHART__HEIGHT;

	/**
	 * The feature id for the '<em><b>XAxis</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__XAXIS = CHART_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>YAxes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__YAXES = CHART_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Grid</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__GRID = CHART_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Reference Lines</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__REFERENCE_LINES = CHART_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Layout</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART__LAYOUT = CHART_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Cartesian Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART_FEATURE_COUNT = CHART_FEATURE_COUNT + 5;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART___COLLECT__OBJECT_EREFERENCE_ELIST = CHART___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART___GET_REFERRERS__EREFERENCE = CHART___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Cartesian Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_CHART_OPERATION_COUNT = CHART_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.BarSpacing <em>Bar Spacing</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.BarSpacing
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getBarSpacing()
	 * @generated
	 */
	int BAR_SPACING = 2;

	/**
	 * The feature id for the '<em><b>Bar Category Gap</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_SPACING__BAR_CATEGORY_GAP = 0;

	/**
	 * The feature id for the '<em><b>Bar Gap</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_SPACING__BAR_GAP = 1;

	/**
	 * The number of structural features of the '<em>Bar Spacing</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_SPACING_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Bar Spacing</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_SPACING_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.LineChartImpl <em>Line Chart</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.LineChartImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getLineChart()
	 * @generated
	 */
	int LINE_CHART = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__ID = CARTESIAN_CHART__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__DOCUMENTATION = CARTESIAN_CHART__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__DOC_REF = CARTESIAN_CHART__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__DOC_FORMAT = CARTESIAN_CHART__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__DOC_CONTENTS = CARTESIAN_CHART__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__DOC_SECTIONS = CARTESIAN_CHART__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__MARKERS = CARTESIAN_CHART__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__ICON = CARTESIAN_CHART__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__URIS = CARTESIAN_CHART__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__REPRESENTS = CARTESIAN_CHART__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Attributes</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__ATTRIBUTES = CARTESIAN_CHART__ATTRIBUTES;

	/**
	 * The feature id for the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__TITLE = CARTESIAN_CHART__TITLE;

	/**
	 * The feature id for the '<em><b>Alternative Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__ALTERNATIVE_TEXT = CARTESIAN_CHART__ALTERNATIVE_TEXT;

	/**
	 * The feature id for the '<em><b>Data</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__DATA = CARTESIAN_CHART__DATA;

	/**
	 * The feature id for the '<em><b>Series</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__SERIES = CARTESIAN_CHART__SERIES;

	/**
	 * The feature id for the '<em><b>Legend</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__LEGEND = CARTESIAN_CHART__LEGEND;

	/**
	 * The feature id for the '<em><b>Tooltip</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__TOOLTIP = CARTESIAN_CHART__TOOLTIP;

	/**
	 * The feature id for the '<em><b>Colors</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__COLORS = CARTESIAN_CHART__COLORS;

	/**
	 * The feature id for the '<em><b>Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__WIDTH = CARTESIAN_CHART__WIDTH;

	/**
	 * The feature id for the '<em><b>Height</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__HEIGHT = CARTESIAN_CHART__HEIGHT;

	/**
	 * The feature id for the '<em><b>XAxis</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__XAXIS = CARTESIAN_CHART__XAXIS;

	/**
	 * The feature id for the '<em><b>YAxes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__YAXES = CARTESIAN_CHART__YAXES;

	/**
	 * The feature id for the '<em><b>Grid</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__GRID = CARTESIAN_CHART__GRID;

	/**
	 * The feature id for the '<em><b>Reference Lines</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__REFERENCE_LINES = CARTESIAN_CHART__REFERENCE_LINES;

	/**
	 * The feature id for the '<em><b>Layout</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART__LAYOUT = CARTESIAN_CHART__LAYOUT;

	/**
	 * The number of structural features of the '<em>Line Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART_FEATURE_COUNT = CARTESIAN_CHART_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART___COLLECT__OBJECT_EREFERENCE_ELIST = CARTESIAN_CHART___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART___GET_REFERRERS__EREFERENCE = CARTESIAN_CHART___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Line Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_CHART_OPERATION_COUNT = CARTESIAN_CHART_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AreaChartImpl <em>Area Chart</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.AreaChartImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getAreaChart()
	 * @generated
	 */
	int AREA_CHART = 4;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__ID = CARTESIAN_CHART__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__DOCUMENTATION = CARTESIAN_CHART__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__DOC_REF = CARTESIAN_CHART__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__DOC_FORMAT = CARTESIAN_CHART__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__DOC_CONTENTS = CARTESIAN_CHART__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__DOC_SECTIONS = CARTESIAN_CHART__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__MARKERS = CARTESIAN_CHART__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__ICON = CARTESIAN_CHART__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__URIS = CARTESIAN_CHART__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__REPRESENTS = CARTESIAN_CHART__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Attributes</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__ATTRIBUTES = CARTESIAN_CHART__ATTRIBUTES;

	/**
	 * The feature id for the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__TITLE = CARTESIAN_CHART__TITLE;

	/**
	 * The feature id for the '<em><b>Alternative Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__ALTERNATIVE_TEXT = CARTESIAN_CHART__ALTERNATIVE_TEXT;

	/**
	 * The feature id for the '<em><b>Data</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__DATA = CARTESIAN_CHART__DATA;

	/**
	 * The feature id for the '<em><b>Series</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__SERIES = CARTESIAN_CHART__SERIES;

	/**
	 * The feature id for the '<em><b>Legend</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__LEGEND = CARTESIAN_CHART__LEGEND;

	/**
	 * The feature id for the '<em><b>Tooltip</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__TOOLTIP = CARTESIAN_CHART__TOOLTIP;

	/**
	 * The feature id for the '<em><b>Colors</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__COLORS = CARTESIAN_CHART__COLORS;

	/**
	 * The feature id for the '<em><b>Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__WIDTH = CARTESIAN_CHART__WIDTH;

	/**
	 * The feature id for the '<em><b>Height</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__HEIGHT = CARTESIAN_CHART__HEIGHT;

	/**
	 * The feature id for the '<em><b>XAxis</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__XAXIS = CARTESIAN_CHART__XAXIS;

	/**
	 * The feature id for the '<em><b>YAxes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__YAXES = CARTESIAN_CHART__YAXES;

	/**
	 * The feature id for the '<em><b>Grid</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__GRID = CARTESIAN_CHART__GRID;

	/**
	 * The feature id for the '<em><b>Reference Lines</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__REFERENCE_LINES = CARTESIAN_CHART__REFERENCE_LINES;

	/**
	 * The feature id for the '<em><b>Layout</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART__LAYOUT = CARTESIAN_CHART__LAYOUT;

	/**
	 * The number of structural features of the '<em>Area Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART_FEATURE_COUNT = CARTESIAN_CHART_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART___COLLECT__OBJECT_EREFERENCE_ELIST = CARTESIAN_CHART___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART___GET_REFERRERS__EREFERENCE = CARTESIAN_CHART___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Area Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_CHART_OPERATION_COUNT = CARTESIAN_CHART_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BarChartImpl <em>Bar Chart</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.BarChartImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getBarChart()
	 * @generated
	 */
	int BAR_CHART = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__ID = CARTESIAN_CHART__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__DOCUMENTATION = CARTESIAN_CHART__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__DOC_REF = CARTESIAN_CHART__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__DOC_FORMAT = CARTESIAN_CHART__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__DOC_CONTENTS = CARTESIAN_CHART__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__DOC_SECTIONS = CARTESIAN_CHART__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__MARKERS = CARTESIAN_CHART__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__ICON = CARTESIAN_CHART__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__URIS = CARTESIAN_CHART__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__REPRESENTS = CARTESIAN_CHART__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Attributes</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__ATTRIBUTES = CARTESIAN_CHART__ATTRIBUTES;

	/**
	 * The feature id for the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__TITLE = CARTESIAN_CHART__TITLE;

	/**
	 * The feature id for the '<em><b>Alternative Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__ALTERNATIVE_TEXT = CARTESIAN_CHART__ALTERNATIVE_TEXT;

	/**
	 * The feature id for the '<em><b>Data</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__DATA = CARTESIAN_CHART__DATA;

	/**
	 * The feature id for the '<em><b>Series</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__SERIES = CARTESIAN_CHART__SERIES;

	/**
	 * The feature id for the '<em><b>Legend</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__LEGEND = CARTESIAN_CHART__LEGEND;

	/**
	 * The feature id for the '<em><b>Tooltip</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__TOOLTIP = CARTESIAN_CHART__TOOLTIP;

	/**
	 * The feature id for the '<em><b>Colors</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__COLORS = CARTESIAN_CHART__COLORS;

	/**
	 * The feature id for the '<em><b>Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__WIDTH = CARTESIAN_CHART__WIDTH;

	/**
	 * The feature id for the '<em><b>Height</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__HEIGHT = CARTESIAN_CHART__HEIGHT;

	/**
	 * The feature id for the '<em><b>XAxis</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__XAXIS = CARTESIAN_CHART__XAXIS;

	/**
	 * The feature id for the '<em><b>YAxes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__YAXES = CARTESIAN_CHART__YAXES;

	/**
	 * The feature id for the '<em><b>Grid</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__GRID = CARTESIAN_CHART__GRID;

	/**
	 * The feature id for the '<em><b>Reference Lines</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__REFERENCE_LINES = CARTESIAN_CHART__REFERENCE_LINES;

	/**
	 * The feature id for the '<em><b>Layout</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__LAYOUT = CARTESIAN_CHART__LAYOUT;

	/**
	 * The feature id for the '<em><b>Bar Category Gap</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__BAR_CATEGORY_GAP = CARTESIAN_CHART_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Bar Gap</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART__BAR_GAP = CARTESIAN_CHART_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Bar Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART_FEATURE_COUNT = CARTESIAN_CHART_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART___COLLECT__OBJECT_EREFERENCE_ELIST = CARTESIAN_CHART___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART___GET_REFERRERS__EREFERENCE = CARTESIAN_CHART___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Bar Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_CHART_OPERATION_COUNT = CARTESIAN_CHART_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterChartImpl <em>Scatter Chart</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterChartImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getScatterChart()
	 * @generated
	 */
	int SCATTER_CHART = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__ID = CARTESIAN_CHART__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__DOCUMENTATION = CARTESIAN_CHART__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__DOC_REF = CARTESIAN_CHART__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__DOC_FORMAT = CARTESIAN_CHART__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__DOC_CONTENTS = CARTESIAN_CHART__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__DOC_SECTIONS = CARTESIAN_CHART__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__MARKERS = CARTESIAN_CHART__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__ICON = CARTESIAN_CHART__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__URIS = CARTESIAN_CHART__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__REPRESENTS = CARTESIAN_CHART__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Attributes</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__ATTRIBUTES = CARTESIAN_CHART__ATTRIBUTES;

	/**
	 * The feature id for the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__TITLE = CARTESIAN_CHART__TITLE;

	/**
	 * The feature id for the '<em><b>Alternative Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__ALTERNATIVE_TEXT = CARTESIAN_CHART__ALTERNATIVE_TEXT;

	/**
	 * The feature id for the '<em><b>Data</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__DATA = CARTESIAN_CHART__DATA;

	/**
	 * The feature id for the '<em><b>Series</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__SERIES = CARTESIAN_CHART__SERIES;

	/**
	 * The feature id for the '<em><b>Legend</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__LEGEND = CARTESIAN_CHART__LEGEND;

	/**
	 * The feature id for the '<em><b>Tooltip</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__TOOLTIP = CARTESIAN_CHART__TOOLTIP;

	/**
	 * The feature id for the '<em><b>Colors</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__COLORS = CARTESIAN_CHART__COLORS;

	/**
	 * The feature id for the '<em><b>Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__WIDTH = CARTESIAN_CHART__WIDTH;

	/**
	 * The feature id for the '<em><b>Height</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__HEIGHT = CARTESIAN_CHART__HEIGHT;

	/**
	 * The feature id for the '<em><b>XAxis</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__XAXIS = CARTESIAN_CHART__XAXIS;

	/**
	 * The feature id for the '<em><b>YAxes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__YAXES = CARTESIAN_CHART__YAXES;

	/**
	 * The feature id for the '<em><b>Grid</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__GRID = CARTESIAN_CHART__GRID;

	/**
	 * The feature id for the '<em><b>Reference Lines</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__REFERENCE_LINES = CARTESIAN_CHART__REFERENCE_LINES;

	/**
	 * The feature id for the '<em><b>Layout</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART__LAYOUT = CARTESIAN_CHART__LAYOUT;

	/**
	 * The number of structural features of the '<em>Scatter Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART_FEATURE_COUNT = CARTESIAN_CHART_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART___COLLECT__OBJECT_EREFERENCE_ELIST = CARTESIAN_CHART___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART___GET_REFERRERS__EREFERENCE = CARTESIAN_CHART___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Scatter Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_CHART_OPERATION_COUNT = CARTESIAN_CHART_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ComposedChartImpl <em>Composed Chart</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ComposedChartImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getComposedChart()
	 * @generated
	 */
	int COMPOSED_CHART = 7;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__ID = CARTESIAN_CHART__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__DOCUMENTATION = CARTESIAN_CHART__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__DOC_REF = CARTESIAN_CHART__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__DOC_FORMAT = CARTESIAN_CHART__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__DOC_CONTENTS = CARTESIAN_CHART__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__DOC_SECTIONS = CARTESIAN_CHART__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__MARKERS = CARTESIAN_CHART__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__ICON = CARTESIAN_CHART__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__URIS = CARTESIAN_CHART__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__REPRESENTS = CARTESIAN_CHART__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Attributes</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__ATTRIBUTES = CARTESIAN_CHART__ATTRIBUTES;

	/**
	 * The feature id for the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__TITLE = CARTESIAN_CHART__TITLE;

	/**
	 * The feature id for the '<em><b>Alternative Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__ALTERNATIVE_TEXT = CARTESIAN_CHART__ALTERNATIVE_TEXT;

	/**
	 * The feature id for the '<em><b>Data</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__DATA = CARTESIAN_CHART__DATA;

	/**
	 * The feature id for the '<em><b>Series</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__SERIES = CARTESIAN_CHART__SERIES;

	/**
	 * The feature id for the '<em><b>Legend</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__LEGEND = CARTESIAN_CHART__LEGEND;

	/**
	 * The feature id for the '<em><b>Tooltip</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__TOOLTIP = CARTESIAN_CHART__TOOLTIP;

	/**
	 * The feature id for the '<em><b>Colors</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__COLORS = CARTESIAN_CHART__COLORS;

	/**
	 * The feature id for the '<em><b>Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__WIDTH = CARTESIAN_CHART__WIDTH;

	/**
	 * The feature id for the '<em><b>Height</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__HEIGHT = CARTESIAN_CHART__HEIGHT;

	/**
	 * The feature id for the '<em><b>XAxis</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__XAXIS = CARTESIAN_CHART__XAXIS;

	/**
	 * The feature id for the '<em><b>YAxes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__YAXES = CARTESIAN_CHART__YAXES;

	/**
	 * The feature id for the '<em><b>Grid</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__GRID = CARTESIAN_CHART__GRID;

	/**
	 * The feature id for the '<em><b>Reference Lines</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__REFERENCE_LINES = CARTESIAN_CHART__REFERENCE_LINES;

	/**
	 * The feature id for the '<em><b>Layout</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__LAYOUT = CARTESIAN_CHART__LAYOUT;

	/**
	 * The feature id for the '<em><b>Bar Category Gap</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__BAR_CATEGORY_GAP = CARTESIAN_CHART_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Bar Gap</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART__BAR_GAP = CARTESIAN_CHART_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Composed Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART_FEATURE_COUNT = CARTESIAN_CHART_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART___COLLECT__OBJECT_EREFERENCE_ELIST = CARTESIAN_CHART___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART___GET_REFERRERS__EREFERENCE = CARTESIAN_CHART___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Composed Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPOSED_CHART_OPERATION_COUNT = CARTESIAN_CHART_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieChartImpl <em>Pie Chart</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.PieChartImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getPieChart()
	 * @generated
	 */
	int PIE_CHART = 8;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__ID = CHART__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__DOCUMENTATION = CHART__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__DOC_REF = CHART__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__DOC_FORMAT = CHART__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__DOC_CONTENTS = CHART__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__DOC_SECTIONS = CHART__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__MARKERS = CHART__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__ICON = CHART__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__URIS = CHART__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__REPRESENTS = CHART__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Attributes</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__ATTRIBUTES = CHART__ATTRIBUTES;

	/**
	 * The feature id for the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__TITLE = CHART__TITLE;

	/**
	 * The feature id for the '<em><b>Alternative Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__ALTERNATIVE_TEXT = CHART__ALTERNATIVE_TEXT;

	/**
	 * The feature id for the '<em><b>Data</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__DATA = CHART__DATA;

	/**
	 * The feature id for the '<em><b>Series</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__SERIES = CHART__SERIES;

	/**
	 * The feature id for the '<em><b>Legend</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__LEGEND = CHART__LEGEND;

	/**
	 * The feature id for the '<em><b>Tooltip</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__TOOLTIP = CHART__TOOLTIP;

	/**
	 * The feature id for the '<em><b>Colors</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__COLORS = CHART__COLORS;

	/**
	 * The feature id for the '<em><b>Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__WIDTH = CHART__WIDTH;

	/**
	 * The feature id for the '<em><b>Height</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART__HEIGHT = CHART__HEIGHT;

	/**
	 * The number of structural features of the '<em>Pie Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART_FEATURE_COUNT = CHART_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART___COLLECT__OBJECT_EREFERENCE_ELIST = CHART___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART___GET_REFERRERS__EREFERENCE = CHART___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Pie Chart</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_CHART_OPERATION_COUNT = CHART_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AxisImpl <em>Axis</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.AxisImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getAxis()
	 * @generated
	 */
	int AXIS = 9;

	/**
	 * The feature id for the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AXIS__LABEL = 0;

	/**
	 * The feature id for the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AXIS__UNIT = 1;

	/**
	 * The feature id for the '<em><b>Min</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AXIS__MIN = 2;

	/**
	 * The feature id for the '<em><b>Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AXIS__MAX = 3;

	/**
	 * The feature id for the '<em><b>Logarithmic</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AXIS__LOGARITHMIC = 4;

	/**
	 * The feature id for the '<em><b>Hidden</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AXIS__HIDDEN = 5;

	/**
	 * The number of structural features of the '<em>Axis</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AXIS_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Axis</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AXIS_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.XAxisImpl <em>XAxis</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.XAxisImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getXAxis()
	 * @generated
	 */
	int XAXIS = 10;

	/**
	 * The feature id for the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XAXIS__LABEL = AXIS__LABEL;

	/**
	 * The feature id for the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XAXIS__UNIT = AXIS__UNIT;

	/**
	 * The feature id for the '<em><b>Min</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XAXIS__MIN = AXIS__MIN;

	/**
	 * The feature id for the '<em><b>Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XAXIS__MAX = AXIS__MAX;

	/**
	 * The feature id for the '<em><b>Logarithmic</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XAXIS__LOGARITHMIC = AXIS__LOGARITHMIC;

	/**
	 * The feature id for the '<em><b>Hidden</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XAXIS__HIDDEN = AXIS__HIDDEN;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XAXIS__DATA_KEY = AXIS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XAXIS__TYPE = AXIS_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>XAxis</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XAXIS_FEATURE_COUNT = AXIS_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>XAxis</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int XAXIS_OPERATION_COUNT = AXIS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.YAxisImpl <em>YAxis</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.YAxisImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getYAxis()
	 * @generated
	 */
	int YAXIS = 11;

	/**
	 * The feature id for the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YAXIS__LABEL = AXIS__LABEL;

	/**
	 * The feature id for the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YAXIS__UNIT = AXIS__UNIT;

	/**
	 * The feature id for the '<em><b>Min</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YAXIS__MIN = AXIS__MIN;

	/**
	 * The feature id for the '<em><b>Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YAXIS__MAX = AXIS__MAX;

	/**
	 * The feature id for the '<em><b>Logarithmic</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YAXIS__LOGARITHMIC = AXIS__LOGARITHMIC;

	/**
	 * The feature id for the '<em><b>Hidden</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YAXIS__HIDDEN = AXIS__HIDDEN;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YAXIS__TYPE = AXIS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Orientation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YAXIS__ORIENTATION = AXIS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YAXIS__WIDTH = AXIS_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>YAxis</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YAXIS_FEATURE_COUNT = AXIS_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>YAxis</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YAXIS_OPERATION_COUNT = AXIS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianGridImpl <em>Cartesian Grid</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianGridImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getCartesianGrid()
	 * @generated
	 */
	int CARTESIAN_GRID = 12;

	/**
	 * The feature id for the '<em><b>Horizontal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_GRID__HORIZONTAL = 0;

	/**
	 * The feature id for the '<em><b>Vertical</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_GRID__VERTICAL = 1;

	/**
	 * The feature id for the '<em><b>Stroke Dasharray</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_GRID__STROKE_DASHARRAY = 2;

	/**
	 * The number of structural features of the '<em>Cartesian Grid</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_GRID_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Cartesian Grid</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_GRID_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.LegendImpl <em>Legend</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.LegendImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getLegend()
	 * @generated
	 */
	int LEGEND = 13;

	/**
	 * The feature id for the '<em><b>Position</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEGEND__POSITION = 0;

	/**
	 * The number of structural features of the '<em>Legend</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEGEND_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Legend</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEGEND_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.TooltipImpl <em>Tooltip</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.TooltipImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getTooltip()
	 * @generated
	 */
	int TOOLTIP = 14;

	/**
	 * The feature id for the '<em><b>Separator</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TOOLTIP__SEPARATOR = 0;

	/**
	 * The number of structural features of the '<em>Tooltip</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TOOLTIP_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Tooltip</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TOOLTIP_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ReferenceLineImpl <em>Reference Line</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ReferenceLineImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getReferenceLine()
	 * @generated
	 */
	int REFERENCE_LINE = 15;

	/**
	 * The feature id for the '<em><b>X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERENCE_LINE__X = 0;

	/**
	 * The feature id for the '<em><b>Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERENCE_LINE__Y = 1;

	/**
	 * The feature id for the '<em><b>YAxis</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERENCE_LINE__YAXIS = 2;

	/**
	 * The feature id for the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERENCE_LINE__LABEL = 3;

	/**
	 * The feature id for the '<em><b>Stroke</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERENCE_LINE__STROKE = 4;

	/**
	 * The feature id for the '<em><b>Stroke Dasharray</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERENCE_LINE__STROKE_DASHARRAY = 5;

	/**
	 * The number of structural features of the '<em>Reference Line</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERENCE_LINE_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Reference Line</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REFERENCE_LINE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CellImpl <em>Cell</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.CellImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getCell()
	 * @generated
	 */
	int CELL = 16;

	/**
	 * The feature id for the '<em><b>Category</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CELL__CATEGORY = 0;

	/**
	 * The feature id for the '<em><b>Fill</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CELL__FILL = 1;

	/**
	 * The number of structural features of the '<em>Cell</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CELL_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Cell</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CELL_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.SeriesImpl <em>Series</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.SeriesImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getSeries()
	 * @generated
	 */
	int SERIES = 17;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__ID = EnterprisePackage.REPRESENTATION_ELEMENT__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__DOCUMENTATION = EnterprisePackage.REPRESENTATION_ELEMENT__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__DOC_REF = EnterprisePackage.REPRESENTATION_ELEMENT__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__DOC_FORMAT = EnterprisePackage.REPRESENTATION_ELEMENT__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__DOC_CONTENTS = EnterprisePackage.REPRESENTATION_ELEMENT__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__DOC_SECTIONS = EnterprisePackage.REPRESENTATION_ELEMENT__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__MARKERS = EnterprisePackage.REPRESENTATION_ELEMENT__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__ICON = EnterprisePackage.REPRESENTATION_ELEMENT__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__URIS = EnterprisePackage.REPRESENTATION_ELEMENT__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__REPRESENTS = EnterprisePackage.REPRESENTATION_ELEMENT__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__NAME = EnterprisePackage.REPRESENTATION_ELEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES__DATA_KEY = EnterprisePackage.REPRESENTATION_ELEMENT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Series</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES_FEATURE_COUNT = EnterprisePackage.REPRESENTATION_ELEMENT_FEATURE_COUNT + 2;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES___COLLECT__OBJECT_EREFERENCE_ELIST = EnterprisePackage.REPRESENTATION_ELEMENT___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES___GET_REFERRERS__EREFERENCE = EnterprisePackage.REPRESENTATION_ELEMENT___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Series</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERIES_OPERATION_COUNT = EnterprisePackage.REPRESENTATION_ELEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianSeriesImpl <em>Cartesian Series</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianSeriesImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getCartesianSeries()
	 * @generated
	 */
	int CARTESIAN_SERIES = 18;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__ID = SERIES__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__DOCUMENTATION = SERIES__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__DOC_REF = SERIES__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__DOC_FORMAT = SERIES__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__DOC_CONTENTS = SERIES__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__DOC_SECTIONS = SERIES__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__MARKERS = SERIES__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__ICON = SERIES__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__URIS = SERIES__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__REPRESENTS = SERIES__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__NAME = SERIES__NAME;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__DATA_KEY = SERIES__DATA_KEY;

	/**
	 * The feature id for the '<em><b>YAxis</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES__YAXIS = SERIES_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Cartesian Series</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES_FEATURE_COUNT = SERIES_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES___COLLECT__OBJECT_EREFERENCE_ELIST = SERIES___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES___GET_REFERRERS__EREFERENCE = SERIES___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Cartesian Series</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CARTESIAN_SERIES_OPERATION_COUNT = SERIES_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.LineImpl <em>Line</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.LineImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getLine()
	 * @generated
	 */
	int LINE = 19;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__ID = CARTESIAN_SERIES__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__DOCUMENTATION = CARTESIAN_SERIES__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__DOC_REF = CARTESIAN_SERIES__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__DOC_FORMAT = CARTESIAN_SERIES__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__DOC_CONTENTS = CARTESIAN_SERIES__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__DOC_SECTIONS = CARTESIAN_SERIES__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__MARKERS = CARTESIAN_SERIES__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__ICON = CARTESIAN_SERIES__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__URIS = CARTESIAN_SERIES__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__REPRESENTS = CARTESIAN_SERIES__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__NAME = CARTESIAN_SERIES__NAME;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__DATA_KEY = CARTESIAN_SERIES__DATA_KEY;

	/**
	 * The feature id for the '<em><b>YAxis</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__YAXIS = CARTESIAN_SERIES__YAXIS;

	/**
	 * The feature id for the '<em><b>Stroke</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__STROKE = CARTESIAN_SERIES_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Stroke Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__STROKE_WIDTH = CARTESIAN_SERIES_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Curve</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__CURVE = CARTESIAN_SERIES_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Dot</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE__DOT = CARTESIAN_SERIES_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Line</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_FEATURE_COUNT = CARTESIAN_SERIES_FEATURE_COUNT + 4;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE___COLLECT__OBJECT_EREFERENCE_ELIST = CARTESIAN_SERIES___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE___GET_REFERRERS__EREFERENCE = CARTESIAN_SERIES___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Line</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LINE_OPERATION_COUNT = CARTESIAN_SERIES_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AreaImpl <em>Area</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.AreaImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getArea()
	 * @generated
	 */
	int AREA = 20;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__ID = CARTESIAN_SERIES__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__DOCUMENTATION = CARTESIAN_SERIES__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__DOC_REF = CARTESIAN_SERIES__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__DOC_FORMAT = CARTESIAN_SERIES__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__DOC_CONTENTS = CARTESIAN_SERIES__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__DOC_SECTIONS = CARTESIAN_SERIES__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__MARKERS = CARTESIAN_SERIES__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__ICON = CARTESIAN_SERIES__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__URIS = CARTESIAN_SERIES__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__REPRESENTS = CARTESIAN_SERIES__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__NAME = CARTESIAN_SERIES__NAME;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__DATA_KEY = CARTESIAN_SERIES__DATA_KEY;

	/**
	 * The feature id for the '<em><b>YAxis</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__YAXIS = CARTESIAN_SERIES__YAXIS;

	/**
	 * The feature id for the '<em><b>Stroke</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__STROKE = CARTESIAN_SERIES_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Fill</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__FILL = CARTESIAN_SERIES_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Fill Opacity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__FILL_OPACITY = CARTESIAN_SERIES_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Curve</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__CURVE = CARTESIAN_SERIES_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Dot</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__DOT = CARTESIAN_SERIES_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Stack Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA__STACK_ID = CARTESIAN_SERIES_FEATURE_COUNT + 5;

	/**
	 * The number of structural features of the '<em>Area</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_FEATURE_COUNT = CARTESIAN_SERIES_FEATURE_COUNT + 6;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA___COLLECT__OBJECT_EREFERENCE_ELIST = CARTESIAN_SERIES___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA___GET_REFERRERS__EREFERENCE = CARTESIAN_SERIES___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Area</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AREA_OPERATION_COUNT = CARTESIAN_SERIES_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BarImpl <em>Bar</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.BarImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getBar()
	 * @generated
	 */
	int BAR = 21;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__ID = CARTESIAN_SERIES__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__DOCUMENTATION = CARTESIAN_SERIES__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__DOC_REF = CARTESIAN_SERIES__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__DOC_FORMAT = CARTESIAN_SERIES__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__DOC_CONTENTS = CARTESIAN_SERIES__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__DOC_SECTIONS = CARTESIAN_SERIES__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__MARKERS = CARTESIAN_SERIES__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__ICON = CARTESIAN_SERIES__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__URIS = CARTESIAN_SERIES__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__REPRESENTS = CARTESIAN_SERIES__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__NAME = CARTESIAN_SERIES__NAME;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__DATA_KEY = CARTESIAN_SERIES__DATA_KEY;

	/**
	 * The feature id for the '<em><b>YAxis</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__YAXIS = CARTESIAN_SERIES__YAXIS;

	/**
	 * The feature id for the '<em><b>Fill</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__FILL = CARTESIAN_SERIES_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Stack Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__STACK_ID = CARTESIAN_SERIES_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Cells</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR__CELLS = CARTESIAN_SERIES_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Bar</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_FEATURE_COUNT = CARTESIAN_SERIES_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR___COLLECT__OBJECT_EREFERENCE_ELIST = CARTESIAN_SERIES___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR___GET_REFERRERS__EREFERENCE = CARTESIAN_SERIES___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Bar</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BAR_OPERATION_COUNT = CARTESIAN_SERIES_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterImpl <em>Scatter</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getScatter()
	 * @generated
	 */
	int SCATTER = 22;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__ID = CARTESIAN_SERIES__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__DOCUMENTATION = CARTESIAN_SERIES__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__DOC_REF = CARTESIAN_SERIES__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__DOC_FORMAT = CARTESIAN_SERIES__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__DOC_CONTENTS = CARTESIAN_SERIES__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__DOC_SECTIONS = CARTESIAN_SERIES__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__MARKERS = CARTESIAN_SERIES__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__ICON = CARTESIAN_SERIES__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__URIS = CARTESIAN_SERIES__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__REPRESENTS = CARTESIAN_SERIES__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__NAME = CARTESIAN_SERIES__NAME;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__DATA_KEY = CARTESIAN_SERIES__DATA_KEY;

	/**
	 * The feature id for the '<em><b>YAxis</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__YAXIS = CARTESIAN_SERIES__YAXIS;

	/**
	 * The feature id for the '<em><b>Fill</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__FILL = CARTESIAN_SERIES_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Shape</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__SHAPE = CARTESIAN_SERIES_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Name Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__NAME_KEY = CARTESIAN_SERIES_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__LABEL = CARTESIAN_SERIES_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>ZAxis</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__ZAXIS = CARTESIAN_SERIES_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Shade</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__SHADE = CARTESIAN_SERIES_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Border</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER__BORDER = CARTESIAN_SERIES_FEATURE_COUNT + 6;

	/**
	 * The number of structural features of the '<em>Scatter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_FEATURE_COUNT = CARTESIAN_SERIES_FEATURE_COUNT + 7;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER___COLLECT__OBJECT_EREFERENCE_ELIST = CARTESIAN_SERIES___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER___GET_REFERRERS__EREFERENCE = CARTESIAN_SERIES___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Scatter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCATTER_OPERATION_COUNT = CARTESIAN_SERIES_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.EncodingImpl <em>Encoding</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.EncodingImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getEncoding()
	 * @generated
	 */
	int ENCODING = 23;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENCODING__DATA_KEY = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENCODING__NAME = 1;

	/**
	 * The feature id for the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENCODING__UNIT = 2;

	/**
	 * The number of structural features of the '<em>Encoding</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENCODING_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Encoding</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENCODING_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ZAxisImpl <em>ZAxis</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ZAxisImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getZAxis()
	 * @generated
	 */
	int ZAXIS = 24;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ZAXIS__DATA_KEY = ENCODING__DATA_KEY;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ZAXIS__NAME = ENCODING__NAME;

	/**
	 * The feature id for the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ZAXIS__UNIT = ENCODING__UNIT;

	/**
	 * The feature id for the '<em><b>Range</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ZAXIS__RANGE = ENCODING_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>ZAxis</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ZAXIS_FEATURE_COUNT = ENCODING_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>ZAxis</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ZAXIS_OPERATION_COUNT = ENCODING_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ShadeImpl <em>Shade</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ShadeImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getShade()
	 * @generated
	 */
	int SHADE = 25;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SHADE__DATA_KEY = ENCODING__DATA_KEY;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SHADE__NAME = ENCODING__NAME;

	/**
	 * The feature id for the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SHADE__UNIT = ENCODING__UNIT;

	/**
	 * The feature id for the '<em><b>Low</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SHADE__LOW = ENCODING_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>High</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SHADE__HIGH = ENCODING_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Shade</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SHADE_FEATURE_COUNT = ENCODING_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Shade</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SHADE_OPERATION_COUNT = ENCODING_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BorderImpl <em>Border</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.BorderImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getBorder()
	 * @generated
	 */
	int BORDER = 26;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BORDER__DATA_KEY = ENCODING__DATA_KEY;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BORDER__NAME = ENCODING__NAME;

	/**
	 * The feature id for the '<em><b>Unit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BORDER__UNIT = ENCODING__UNIT;

	/**
	 * The feature id for the '<em><b>Stroke</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BORDER__STROKE = ENCODING_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Stroke Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BORDER__STROKE_WIDTH = ENCODING_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Stroke Dasharray</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BORDER__STROKE_DASHARRAY = ENCODING_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Border</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BORDER_FEATURE_COUNT = ENCODING_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Border</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BORDER_OPERATION_COUNT = ENCODING_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl <em>Pie</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getPie()
	 * @generated
	 */
	int PIE = 27;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__ID = SERIES__ID;

	/**
	 * The feature id for the '<em><b>Documentation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__DOCUMENTATION = SERIES__DOCUMENTATION;

	/**
	 * The feature id for the '<em><b>Doc Ref</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__DOC_REF = SERIES__DOC_REF;

	/**
	 * The feature id for the '<em><b>Doc Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__DOC_FORMAT = SERIES__DOC_FORMAT;

	/**
	 * The feature id for the '<em><b>Doc Contents</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__DOC_CONTENTS = SERIES__DOC_CONTENTS;

	/**
	 * The feature id for the '<em><b>Doc Sections</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__DOC_SECTIONS = SERIES__DOC_SECTIONS;

	/**
	 * The feature id for the '<em><b>Markers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__MARKERS = SERIES__MARKERS;

	/**
	 * The feature id for the '<em><b>Icon</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__ICON = SERIES__ICON;

	/**
	 * The feature id for the '<em><b>Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__URIS = SERIES__URIS;

	/**
	 * The feature id for the '<em><b>Represents</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__REPRESENTS = SERIES__REPRESENTS;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__NAME = SERIES__NAME;

	/**
	 * The feature id for the '<em><b>Data Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__DATA_KEY = SERIES__DATA_KEY;

	/**
	 * The feature id for the '<em><b>Name Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__NAME_KEY = SERIES_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Inner Radius</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__INNER_RADIUS = SERIES_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Outer Radius</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__OUTER_RADIUS = SERIES_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Start Angle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__START_ANGLE = SERIES_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>End Angle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__END_ANGLE = SERIES_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Padding Angle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__PADDING_ANGLE = SERIES_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__LABEL = SERIES_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Cells</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE__CELLS = SERIES_FEATURE_COUNT + 7;

	/**
	 * The number of structural features of the '<em>Pie</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_FEATURE_COUNT = SERIES_FEATURE_COUNT + 8;

	/**
	 * The operation id for the '<em>Collect</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE___COLLECT__OBJECT_EREFERENCE_ELIST = SERIES___COLLECT__OBJECT_EREFERENCE_ELIST;

	/**
	 * The operation id for the '<em>Get Referrers</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE___GET_REFERRERS__EREFERENCE = SERIES___GET_REFERRERS__EREFERENCE;

	/**
	 * The number of operations of the '<em>Pie</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PIE_OPERATION_COUNT = SERIES_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.Layout <em>Layout</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Layout
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getLayout()
	 * @generated
	 */
	int LAYOUT = 28;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.AxisType <em>Axis Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.AxisType
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getAxisType()
	 * @generated
	 */
	int AXIS_TYPE = 29;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.Side <em>Side</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Side
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getSide()
	 * @generated
	 */
	int SIDE = 30;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.Curve <em>Curve</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Curve
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getCurve()
	 * @generated
	 */
	int CURVE = 31;

	/**
	 * The meta object id for the '{@link org.nasdanika.sdk.runtime.models.core.chart.Shape <em>Shape</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Shape
	 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getShape()
	 * @generated
	 */
	int SHAPE = 32;


	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart <em>Chart</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Chart</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Chart
	 * @generated
	 */
	EClass getChart();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getTitle <em>Title</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Title</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Chart#getTitle()
	 * @see #getChart()
	 * @generated
	 */
	EAttribute getChart_Title();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getAlternativeText <em>Alternative Text</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Alternative Text</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Chart#getAlternativeText()
	 * @see #getChart()
	 * @generated
	 */
	EAttribute getChart_AlternativeText();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getData <em>Data</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Data</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Chart#getData()
	 * @see #getChart()
	 * @generated
	 */
	EReference getChart_Data();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getSeries <em>Series</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Series</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Chart#getSeries()
	 * @see #getChart()
	 * @generated
	 */
	EReference getChart_Series();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getLegend <em>Legend</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Legend</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Chart#getLegend()
	 * @see #getChart()
	 * @generated
	 */
	EReference getChart_Legend();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getTooltip <em>Tooltip</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Tooltip</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Chart#getTooltip()
	 * @see #getChart()
	 * @generated
	 */
	EReference getChart_Tooltip();

	/**
	 * Returns the meta object for the attribute list '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getColors <em>Colors</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Colors</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Chart#getColors()
	 * @see #getChart()
	 * @generated
	 */
	EAttribute getChart_Colors();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getWidth <em>Width</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Width</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Chart#getWidth()
	 * @see #getChart()
	 * @generated
	 */
	EAttribute getChart_Width();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Chart#getHeight <em>Height</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Height</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Chart#getHeight()
	 * @see #getChart()
	 * @generated
	 */
	EAttribute getChart_Height();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart <em>Cartesian Chart</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Cartesian Chart</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianChart
	 * @generated
	 */
	EClass getCartesianChart();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getXAxis <em>XAxis</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>XAxis</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getXAxis()
	 * @see #getCartesianChart()
	 * @generated
	 */
	EReference getCartesianChart_XAxis();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getYAxes <em>YAxes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>YAxes</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getYAxes()
	 * @see #getCartesianChart()
	 * @generated
	 */
	EReference getCartesianChart_YAxes();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getGrid <em>Grid</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Grid</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getGrid()
	 * @see #getCartesianChart()
	 * @generated
	 */
	EReference getCartesianChart_Grid();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getReferenceLines <em>Reference Lines</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Reference Lines</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getReferenceLines()
	 * @see #getCartesianChart()
	 * @generated
	 */
	EReference getCartesianChart_ReferenceLines();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getLayout <em>Layout</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Layout</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianChart#getLayout()
	 * @see #getCartesianChart()
	 * @generated
	 */
	EAttribute getCartesianChart_Layout();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.BarSpacing <em>Bar Spacing</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bar Spacing</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.BarSpacing
	 * @generated
	 */
	EClass getBarSpacing();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.BarSpacing#getBarCategoryGap <em>Bar Category Gap</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Bar Category Gap</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.BarSpacing#getBarCategoryGap()
	 * @see #getBarSpacing()
	 * @generated
	 */
	EAttribute getBarSpacing_BarCategoryGap();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.BarSpacing#getBarGap <em>Bar Gap</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Bar Gap</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.BarSpacing#getBarGap()
	 * @see #getBarSpacing()
	 * @generated
	 */
	EAttribute getBarSpacing_BarGap();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.LineChart <em>Line Chart</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Line Chart</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.LineChart
	 * @generated
	 */
	EClass getLineChart();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.AreaChart <em>Area Chart</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Area Chart</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.AreaChart
	 * @generated
	 */
	EClass getAreaChart();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.BarChart <em>Bar Chart</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bar Chart</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.BarChart
	 * @generated
	 */
	EClass getBarChart();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.ScatterChart <em>Scatter Chart</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Scatter Chart</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ScatterChart
	 * @generated
	 */
	EClass getScatterChart();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.ComposedChart <em>Composed Chart</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Composed Chart</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ComposedChart
	 * @generated
	 */
	EClass getComposedChart();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.PieChart <em>Pie Chart</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Pie Chart</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.PieChart
	 * @generated
	 */
	EClass getPieChart();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis <em>Axis</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Axis</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Axis
	 * @generated
	 */
	EClass getAxis();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getLabel <em>Label</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Label</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Axis#getLabel()
	 * @see #getAxis()
	 * @generated
	 */
	EAttribute getAxis_Label();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getUnit <em>Unit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Unit</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Axis#getUnit()
	 * @see #getAxis()
	 * @generated
	 */
	EAttribute getAxis_Unit();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getMin <em>Min</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Min</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Axis#getMin()
	 * @see #getAxis()
	 * @generated
	 */
	EAttribute getAxis_Min();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#getMax <em>Max</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Axis#getMax()
	 * @see #getAxis()
	 * @generated
	 */
	EAttribute getAxis_Max();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#isLogarithmic <em>Logarithmic</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Logarithmic</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Axis#isLogarithmic()
	 * @see #getAxis()
	 * @generated
	 */
	EAttribute getAxis_Logarithmic();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Axis#isHidden <em>Hidden</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Hidden</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Axis#isHidden()
	 * @see #getAxis()
	 * @generated
	 */
	EAttribute getAxis_Hidden();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.XAxis <em>XAxis</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>XAxis</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.XAxis
	 * @generated
	 */
	EClass getXAxis();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.XAxis#getDataKey <em>Data Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Data Key</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.XAxis#getDataKey()
	 * @see #getXAxis()
	 * @generated
	 */
	EAttribute getXAxis_DataKey();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.XAxis#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.XAxis#getType()
	 * @see #getXAxis()
	 * @generated
	 */
	EAttribute getXAxis_Type();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.YAxis <em>YAxis</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>YAxis</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.YAxis
	 * @generated
	 */
	EClass getYAxis();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.YAxis#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.YAxis#getType()
	 * @see #getYAxis()
	 * @generated
	 */
	EAttribute getYAxis_Type();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.YAxis#getOrientation <em>Orientation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Orientation</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.YAxis#getOrientation()
	 * @see #getYAxis()
	 * @generated
	 */
	EAttribute getYAxis_Orientation();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.YAxis#getWidth <em>Width</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Width</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.YAxis#getWidth()
	 * @see #getYAxis()
	 * @generated
	 */
	EAttribute getYAxis_Width();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid <em>Cartesian Grid</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Cartesian Grid</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid
	 * @generated
	 */
	EClass getCartesianGrid();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#isHorizontal <em>Horizontal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Horizontal</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#isHorizontal()
	 * @see #getCartesianGrid()
	 * @generated
	 */
	EAttribute getCartesianGrid_Horizontal();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#isVertical <em>Vertical</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Vertical</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#isVertical()
	 * @see #getCartesianGrid()
	 * @generated
	 */
	EAttribute getCartesianGrid_Vertical();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#getStrokeDasharray <em>Stroke Dasharray</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stroke Dasharray</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid#getStrokeDasharray()
	 * @see #getCartesianGrid()
	 * @generated
	 */
	EAttribute getCartesianGrid_StrokeDasharray();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Legend <em>Legend</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Legend</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Legend
	 * @generated
	 */
	EClass getLegend();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Legend#getPosition <em>Position</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Position</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Legend#getPosition()
	 * @see #getLegend()
	 * @generated
	 */
	EAttribute getLegend_Position();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Tooltip <em>Tooltip</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Tooltip</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Tooltip
	 * @generated
	 */
	EClass getTooltip();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Tooltip#getSeparator <em>Separator</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Separator</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Tooltip#getSeparator()
	 * @see #getTooltip()
	 * @generated
	 */
	EAttribute getTooltip_Separator();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine <em>Reference Line</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Reference Line</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine
	 * @generated
	 */
	EClass getReferenceLine();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getX <em>X</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>X</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getX()
	 * @see #getReferenceLine()
	 * @generated
	 */
	EAttribute getReferenceLine_X();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getY <em>Y</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Y</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getY()
	 * @see #getReferenceLine()
	 * @generated
	 */
	EAttribute getReferenceLine_Y();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getYAxis <em>YAxis</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>YAxis</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getYAxis()
	 * @see #getReferenceLine()
	 * @generated
	 */
	EReference getReferenceLine_YAxis();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getLabel <em>Label</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Label</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getLabel()
	 * @see #getReferenceLine()
	 * @generated
	 */
	EAttribute getReferenceLine_Label();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getStroke <em>Stroke</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stroke</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getStroke()
	 * @see #getReferenceLine()
	 * @generated
	 */
	EAttribute getReferenceLine_Stroke();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getStrokeDasharray <em>Stroke Dasharray</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stroke Dasharray</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine#getStrokeDasharray()
	 * @see #getReferenceLine()
	 * @generated
	 */
	EAttribute getReferenceLine_StrokeDasharray();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Cell <em>Cell</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Cell</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Cell
	 * @generated
	 */
	EClass getCell();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Cell#getCategory <em>Category</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Category</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Cell#getCategory()
	 * @see #getCell()
	 * @generated
	 */
	EAttribute getCell_Category();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Cell#getFill <em>Fill</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Fill</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Cell#getFill()
	 * @see #getCell()
	 * @generated
	 */
	EAttribute getCell_Fill();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Series <em>Series</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Series</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Series
	 * @generated
	 */
	EClass getSeries();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Series#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Series#getName()
	 * @see #getSeries()
	 * @generated
	 */
	EAttribute getSeries_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Series#getDataKey <em>Data Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Data Key</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Series#getDataKey()
	 * @see #getSeries()
	 * @generated
	 */
	EAttribute getSeries_DataKey();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianSeries <em>Cartesian Series</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Cartesian Series</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianSeries
	 * @generated
	 */
	EClass getCartesianSeries();

	/**
	 * Returns the meta object for the reference '{@link org.nasdanika.sdk.runtime.models.core.chart.CartesianSeries#getYAxis <em>YAxis</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>YAxis</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.CartesianSeries#getYAxis()
	 * @see #getCartesianSeries()
	 * @generated
	 */
	EReference getCartesianSeries_YAxis();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Line <em>Line</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Line</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Line
	 * @generated
	 */
	EClass getLine();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Line#getStroke <em>Stroke</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stroke</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Line#getStroke()
	 * @see #getLine()
	 * @generated
	 */
	EAttribute getLine_Stroke();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Line#getStrokeWidth <em>Stroke Width</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stroke Width</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Line#getStrokeWidth()
	 * @see #getLine()
	 * @generated
	 */
	EAttribute getLine_StrokeWidth();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Line#getCurve <em>Curve</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Curve</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Line#getCurve()
	 * @see #getLine()
	 * @generated
	 */
	EAttribute getLine_Curve();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Line#isDot <em>Dot</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Dot</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Line#isDot()
	 * @see #getLine()
	 * @generated
	 */
	EAttribute getLine_Dot();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Area <em>Area</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Area</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Area
	 * @generated
	 */
	EClass getArea();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getStroke <em>Stroke</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stroke</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Area#getStroke()
	 * @see #getArea()
	 * @generated
	 */
	EAttribute getArea_Stroke();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getFill <em>Fill</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Fill</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Area#getFill()
	 * @see #getArea()
	 * @generated
	 */
	EAttribute getArea_Fill();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getFillOpacity <em>Fill Opacity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Fill Opacity</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Area#getFillOpacity()
	 * @see #getArea()
	 * @generated
	 */
	EAttribute getArea_FillOpacity();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getCurve <em>Curve</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Curve</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Area#getCurve()
	 * @see #getArea()
	 * @generated
	 */
	EAttribute getArea_Curve();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#isDot <em>Dot</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Dot</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Area#isDot()
	 * @see #getArea()
	 * @generated
	 */
	EAttribute getArea_Dot();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Area#getStackId <em>Stack Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stack Id</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Area#getStackId()
	 * @see #getArea()
	 * @generated
	 */
	EAttribute getArea_StackId();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Bar <em>Bar</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bar</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Bar
	 * @generated
	 */
	EClass getBar();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Bar#getFill <em>Fill</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Fill</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Bar#getFill()
	 * @see #getBar()
	 * @generated
	 */
	EAttribute getBar_Fill();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Bar#getStackId <em>Stack Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stack Id</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Bar#getStackId()
	 * @see #getBar()
	 * @generated
	 */
	EAttribute getBar_StackId();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.chart.Bar#getCells <em>Cells</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Cells</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Bar#getCells()
	 * @see #getBar()
	 * @generated
	 */
	EReference getBar_Cells();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter <em>Scatter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Scatter</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Scatter
	 * @generated
	 */
	EClass getScatter();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getFill <em>Fill</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Fill</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Scatter#getFill()
	 * @see #getScatter()
	 * @generated
	 */
	EAttribute getScatter_Fill();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getShape <em>Shape</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Shape</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Scatter#getShape()
	 * @see #getScatter()
	 * @generated
	 */
	EAttribute getScatter_Shape();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getNameKey <em>Name Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name Key</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Scatter#getNameKey()
	 * @see #getScatter()
	 * @generated
	 */
	EAttribute getScatter_NameKey();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#isLabel <em>Label</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Label</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Scatter#isLabel()
	 * @see #getScatter()
	 * @generated
	 */
	EAttribute getScatter_Label();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getZAxis <em>ZAxis</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>ZAxis</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Scatter#getZAxis()
	 * @see #getScatter()
	 * @generated
	 */
	EReference getScatter_ZAxis();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getShade <em>Shade</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Shade</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Scatter#getShade()
	 * @see #getScatter()
	 * @generated
	 */
	EReference getScatter_Shade();

	/**
	 * Returns the meta object for the containment reference '{@link org.nasdanika.sdk.runtime.models.core.chart.Scatter#getBorder <em>Border</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Border</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Scatter#getBorder()
	 * @see #getScatter()
	 * @generated
	 */
	EReference getScatter_Border();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Encoding <em>Encoding</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Encoding</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Encoding
	 * @generated
	 */
	EClass getEncoding();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Encoding#getDataKey <em>Data Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Data Key</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Encoding#getDataKey()
	 * @see #getEncoding()
	 * @generated
	 */
	EAttribute getEncoding_DataKey();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Encoding#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Encoding#getName()
	 * @see #getEncoding()
	 * @generated
	 */
	EAttribute getEncoding_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Encoding#getUnit <em>Unit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Unit</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Encoding#getUnit()
	 * @see #getEncoding()
	 * @generated
	 */
	EAttribute getEncoding_Unit();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.ZAxis <em>ZAxis</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>ZAxis</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ZAxis
	 * @generated
	 */
	EClass getZAxis();

	/**
	 * Returns the meta object for the attribute list '{@link org.nasdanika.sdk.runtime.models.core.chart.ZAxis#getRange <em>Range</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Range</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ZAxis#getRange()
	 * @see #getZAxis()
	 * @generated
	 */
	EAttribute getZAxis_Range();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Shade <em>Shade</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Shade</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Shade
	 * @generated
	 */
	EClass getShade();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Shade#getLow <em>Low</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Low</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Shade#getLow()
	 * @see #getShade()
	 * @generated
	 */
	EAttribute getShade_Low();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Shade#getHigh <em>High</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>High</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Shade#getHigh()
	 * @see #getShade()
	 * @generated
	 */
	EAttribute getShade_High();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Border <em>Border</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Border</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Border
	 * @generated
	 */
	EClass getBorder();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Border#getStroke <em>Stroke</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stroke</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Border#getStroke()
	 * @see #getBorder()
	 * @generated
	 */
	EAttribute getBorder_Stroke();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Border#getStrokeWidth <em>Stroke Width</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stroke Width</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Border#getStrokeWidth()
	 * @see #getBorder()
	 * @generated
	 */
	EAttribute getBorder_StrokeWidth();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Border#getStrokeDasharray <em>Stroke Dasharray</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stroke Dasharray</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Border#getStrokeDasharray()
	 * @see #getBorder()
	 * @generated
	 */
	EAttribute getBorder_StrokeDasharray();

	/**
	 * Returns the meta object for class '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie <em>Pie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Pie</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Pie
	 * @generated
	 */
	EClass getPie();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getNameKey <em>Name Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name Key</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Pie#getNameKey()
	 * @see #getPie()
	 * @generated
	 */
	EAttribute getPie_NameKey();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getInnerRadius <em>Inner Radius</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Inner Radius</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Pie#getInnerRadius()
	 * @see #getPie()
	 * @generated
	 */
	EAttribute getPie_InnerRadius();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getOuterRadius <em>Outer Radius</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Outer Radius</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Pie#getOuterRadius()
	 * @see #getPie()
	 * @generated
	 */
	EAttribute getPie_OuterRadius();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getStartAngle <em>Start Angle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Start Angle</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Pie#getStartAngle()
	 * @see #getPie()
	 * @generated
	 */
	EAttribute getPie_StartAngle();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getEndAngle <em>End Angle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>End Angle</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Pie#getEndAngle()
	 * @see #getPie()
	 * @generated
	 */
	EAttribute getPie_EndAngle();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getPaddingAngle <em>Padding Angle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Padding Angle</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Pie#getPaddingAngle()
	 * @see #getPie()
	 * @generated
	 */
	EAttribute getPie_PaddingAngle();

	/**
	 * Returns the meta object for the attribute '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#isLabel <em>Label</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Label</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Pie#isLabel()
	 * @see #getPie()
	 * @generated
	 */
	EAttribute getPie_Label();

	/**
	 * Returns the meta object for the containment reference list '{@link org.nasdanika.sdk.runtime.models.core.chart.Pie#getCells <em>Cells</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Cells</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Pie#getCells()
	 * @see #getPie()
	 * @generated
	 */
	EReference getPie_Cells();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.sdk.runtime.models.core.chart.Layout <em>Layout</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Layout</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Layout
	 * @generated
	 */
	EEnum getLayout();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.sdk.runtime.models.core.chart.AxisType <em>Axis Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Axis Type</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.AxisType
	 * @generated
	 */
	EEnum getAxisType();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.sdk.runtime.models.core.chart.Side <em>Side</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Side</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Side
	 * @generated
	 */
	EEnum getSide();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.sdk.runtime.models.core.chart.Curve <em>Curve</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Curve</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Curve
	 * @generated
	 */
	EEnum getCurve();

	/**
	 * Returns the meta object for enum '{@link org.nasdanika.sdk.runtime.models.core.chart.Shape <em>Shape</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Shape</em>'.
	 * @see org.nasdanika.sdk.runtime.models.core.chart.Shape
	 * @generated
	 */
	EEnum getShape();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ChartFactory getChartFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl <em>Chart</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getChart()
		 * @generated
		 */
		EClass CHART = eINSTANCE.getChart();

		/**
		 * The meta object literal for the '<em><b>Title</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CHART__TITLE = eINSTANCE.getChart_Title();

		/**
		 * The meta object literal for the '<em><b>Alternative Text</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CHART__ALTERNATIVE_TEXT = eINSTANCE.getChart_AlternativeText();

		/**
		 * The meta object literal for the '<em><b>Data</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHART__DATA = eINSTANCE.getChart_Data();

		/**
		 * The meta object literal for the '<em><b>Series</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHART__SERIES = eINSTANCE.getChart_Series();

		/**
		 * The meta object literal for the '<em><b>Legend</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHART__LEGEND = eINSTANCE.getChart_Legend();

		/**
		 * The meta object literal for the '<em><b>Tooltip</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CHART__TOOLTIP = eINSTANCE.getChart_Tooltip();

		/**
		 * The meta object literal for the '<em><b>Colors</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CHART__COLORS = eINSTANCE.getChart_Colors();

		/**
		 * The meta object literal for the '<em><b>Width</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CHART__WIDTH = eINSTANCE.getChart_Width();

		/**
		 * The meta object literal for the '<em><b>Height</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CHART__HEIGHT = eINSTANCE.getChart_Height();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianChartImpl <em>Cartesian Chart</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianChartImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getCartesianChart()
		 * @generated
		 */
		EClass CARTESIAN_CHART = eINSTANCE.getCartesianChart();

		/**
		 * The meta object literal for the '<em><b>XAxis</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CARTESIAN_CHART__XAXIS = eINSTANCE.getCartesianChart_XAxis();

		/**
		 * The meta object literal for the '<em><b>YAxes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CARTESIAN_CHART__YAXES = eINSTANCE.getCartesianChart_YAxes();

		/**
		 * The meta object literal for the '<em><b>Grid</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CARTESIAN_CHART__GRID = eINSTANCE.getCartesianChart_Grid();

		/**
		 * The meta object literal for the '<em><b>Reference Lines</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CARTESIAN_CHART__REFERENCE_LINES = eINSTANCE.getCartesianChart_ReferenceLines();

		/**
		 * The meta object literal for the '<em><b>Layout</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CARTESIAN_CHART__LAYOUT = eINSTANCE.getCartesianChart_Layout();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.BarSpacing <em>Bar Spacing</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.BarSpacing
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getBarSpacing()
		 * @generated
		 */
		EClass BAR_SPACING = eINSTANCE.getBarSpacing();

		/**
		 * The meta object literal for the '<em><b>Bar Category Gap</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BAR_SPACING__BAR_CATEGORY_GAP = eINSTANCE.getBarSpacing_BarCategoryGap();

		/**
		 * The meta object literal for the '<em><b>Bar Gap</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BAR_SPACING__BAR_GAP = eINSTANCE.getBarSpacing_BarGap();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.LineChartImpl <em>Line Chart</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.LineChartImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getLineChart()
		 * @generated
		 */
		EClass LINE_CHART = eINSTANCE.getLineChart();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AreaChartImpl <em>Area Chart</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.AreaChartImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getAreaChart()
		 * @generated
		 */
		EClass AREA_CHART = eINSTANCE.getAreaChart();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BarChartImpl <em>Bar Chart</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.BarChartImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getBarChart()
		 * @generated
		 */
		EClass BAR_CHART = eINSTANCE.getBarChart();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterChartImpl <em>Scatter Chart</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterChartImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getScatterChart()
		 * @generated
		 */
		EClass SCATTER_CHART = eINSTANCE.getScatterChart();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ComposedChartImpl <em>Composed Chart</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ComposedChartImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getComposedChart()
		 * @generated
		 */
		EClass COMPOSED_CHART = eINSTANCE.getComposedChart();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieChartImpl <em>Pie Chart</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.PieChartImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getPieChart()
		 * @generated
		 */
		EClass PIE_CHART = eINSTANCE.getPieChart();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AxisImpl <em>Axis</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.AxisImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getAxis()
		 * @generated
		 */
		EClass AXIS = eINSTANCE.getAxis();

		/**
		 * The meta object literal for the '<em><b>Label</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AXIS__LABEL = eINSTANCE.getAxis_Label();

		/**
		 * The meta object literal for the '<em><b>Unit</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AXIS__UNIT = eINSTANCE.getAxis_Unit();

		/**
		 * The meta object literal for the '<em><b>Min</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AXIS__MIN = eINSTANCE.getAxis_Min();

		/**
		 * The meta object literal for the '<em><b>Max</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AXIS__MAX = eINSTANCE.getAxis_Max();

		/**
		 * The meta object literal for the '<em><b>Logarithmic</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AXIS__LOGARITHMIC = eINSTANCE.getAxis_Logarithmic();

		/**
		 * The meta object literal for the '<em><b>Hidden</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AXIS__HIDDEN = eINSTANCE.getAxis_Hidden();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.XAxisImpl <em>XAxis</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.XAxisImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getXAxis()
		 * @generated
		 */
		EClass XAXIS = eINSTANCE.getXAxis();

		/**
		 * The meta object literal for the '<em><b>Data Key</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute XAXIS__DATA_KEY = eINSTANCE.getXAxis_DataKey();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute XAXIS__TYPE = eINSTANCE.getXAxis_Type();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.YAxisImpl <em>YAxis</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.YAxisImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getYAxis()
		 * @generated
		 */
		EClass YAXIS = eINSTANCE.getYAxis();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute YAXIS__TYPE = eINSTANCE.getYAxis_Type();

		/**
		 * The meta object literal for the '<em><b>Orientation</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute YAXIS__ORIENTATION = eINSTANCE.getYAxis_Orientation();

		/**
		 * The meta object literal for the '<em><b>Width</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute YAXIS__WIDTH = eINSTANCE.getYAxis_Width();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianGridImpl <em>Cartesian Grid</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianGridImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getCartesianGrid()
		 * @generated
		 */
		EClass CARTESIAN_GRID = eINSTANCE.getCartesianGrid();

		/**
		 * The meta object literal for the '<em><b>Horizontal</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CARTESIAN_GRID__HORIZONTAL = eINSTANCE.getCartesianGrid_Horizontal();

		/**
		 * The meta object literal for the '<em><b>Vertical</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CARTESIAN_GRID__VERTICAL = eINSTANCE.getCartesianGrid_Vertical();

		/**
		 * The meta object literal for the '<em><b>Stroke Dasharray</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CARTESIAN_GRID__STROKE_DASHARRAY = eINSTANCE.getCartesianGrid_StrokeDasharray();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.LegendImpl <em>Legend</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.LegendImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getLegend()
		 * @generated
		 */
		EClass LEGEND = eINSTANCE.getLegend();

		/**
		 * The meta object literal for the '<em><b>Position</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LEGEND__POSITION = eINSTANCE.getLegend_Position();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.TooltipImpl <em>Tooltip</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.TooltipImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getTooltip()
		 * @generated
		 */
		EClass TOOLTIP = eINSTANCE.getTooltip();

		/**
		 * The meta object literal for the '<em><b>Separator</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TOOLTIP__SEPARATOR = eINSTANCE.getTooltip_Separator();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ReferenceLineImpl <em>Reference Line</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ReferenceLineImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getReferenceLine()
		 * @generated
		 */
		EClass REFERENCE_LINE = eINSTANCE.getReferenceLine();

		/**
		 * The meta object literal for the '<em><b>X</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REFERENCE_LINE__X = eINSTANCE.getReferenceLine_X();

		/**
		 * The meta object literal for the '<em><b>Y</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REFERENCE_LINE__Y = eINSTANCE.getReferenceLine_Y();

		/**
		 * The meta object literal for the '<em><b>YAxis</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference REFERENCE_LINE__YAXIS = eINSTANCE.getReferenceLine_YAxis();

		/**
		 * The meta object literal for the '<em><b>Label</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REFERENCE_LINE__LABEL = eINSTANCE.getReferenceLine_Label();

		/**
		 * The meta object literal for the '<em><b>Stroke</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REFERENCE_LINE__STROKE = eINSTANCE.getReferenceLine_Stroke();

		/**
		 * The meta object literal for the '<em><b>Stroke Dasharray</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REFERENCE_LINE__STROKE_DASHARRAY = eINSTANCE.getReferenceLine_StrokeDasharray();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CellImpl <em>Cell</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.CellImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getCell()
		 * @generated
		 */
		EClass CELL = eINSTANCE.getCell();

		/**
		 * The meta object literal for the '<em><b>Category</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CELL__CATEGORY = eINSTANCE.getCell_Category();

		/**
		 * The meta object literal for the '<em><b>Fill</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CELL__FILL = eINSTANCE.getCell_Fill();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.SeriesImpl <em>Series</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.SeriesImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getSeries()
		 * @generated
		 */
		EClass SERIES = eINSTANCE.getSeries();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SERIES__NAME = eINSTANCE.getSeries_Name();

		/**
		 * The meta object literal for the '<em><b>Data Key</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SERIES__DATA_KEY = eINSTANCE.getSeries_DataKey();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianSeriesImpl <em>Cartesian Series</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.CartesianSeriesImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getCartesianSeries()
		 * @generated
		 */
		EClass CARTESIAN_SERIES = eINSTANCE.getCartesianSeries();

		/**
		 * The meta object literal for the '<em><b>YAxis</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CARTESIAN_SERIES__YAXIS = eINSTANCE.getCartesianSeries_YAxis();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.LineImpl <em>Line</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.LineImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getLine()
		 * @generated
		 */
		EClass LINE = eINSTANCE.getLine();

		/**
		 * The meta object literal for the '<em><b>Stroke</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LINE__STROKE = eINSTANCE.getLine_Stroke();

		/**
		 * The meta object literal for the '<em><b>Stroke Width</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LINE__STROKE_WIDTH = eINSTANCE.getLine_StrokeWidth();

		/**
		 * The meta object literal for the '<em><b>Curve</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LINE__CURVE = eINSTANCE.getLine_Curve();

		/**
		 * The meta object literal for the '<em><b>Dot</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LINE__DOT = eINSTANCE.getLine_Dot();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.AreaImpl <em>Area</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.AreaImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getArea()
		 * @generated
		 */
		EClass AREA = eINSTANCE.getArea();

		/**
		 * The meta object literal for the '<em><b>Stroke</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AREA__STROKE = eINSTANCE.getArea_Stroke();

		/**
		 * The meta object literal for the '<em><b>Fill</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AREA__FILL = eINSTANCE.getArea_Fill();

		/**
		 * The meta object literal for the '<em><b>Fill Opacity</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AREA__FILL_OPACITY = eINSTANCE.getArea_FillOpacity();

		/**
		 * The meta object literal for the '<em><b>Curve</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AREA__CURVE = eINSTANCE.getArea_Curve();

		/**
		 * The meta object literal for the '<em><b>Dot</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AREA__DOT = eINSTANCE.getArea_Dot();

		/**
		 * The meta object literal for the '<em><b>Stack Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AREA__STACK_ID = eINSTANCE.getArea_StackId();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BarImpl <em>Bar</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.BarImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getBar()
		 * @generated
		 */
		EClass BAR = eINSTANCE.getBar();

		/**
		 * The meta object literal for the '<em><b>Fill</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BAR__FILL = eINSTANCE.getBar_Fill();

		/**
		 * The meta object literal for the '<em><b>Stack Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BAR__STACK_ID = eINSTANCE.getBar_StackId();

		/**
		 * The meta object literal for the '<em><b>Cells</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference BAR__CELLS = eINSTANCE.getBar_Cells();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterImpl <em>Scatter</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ScatterImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getScatter()
		 * @generated
		 */
		EClass SCATTER = eINSTANCE.getScatter();

		/**
		 * The meta object literal for the '<em><b>Fill</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCATTER__FILL = eINSTANCE.getScatter_Fill();

		/**
		 * The meta object literal for the '<em><b>Shape</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCATTER__SHAPE = eINSTANCE.getScatter_Shape();

		/**
		 * The meta object literal for the '<em><b>Name Key</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCATTER__NAME_KEY = eINSTANCE.getScatter_NameKey();

		/**
		 * The meta object literal for the '<em><b>Label</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCATTER__LABEL = eINSTANCE.getScatter_Label();

		/**
		 * The meta object literal for the '<em><b>ZAxis</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SCATTER__ZAXIS = eINSTANCE.getScatter_ZAxis();

		/**
		 * The meta object literal for the '<em><b>Shade</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SCATTER__SHADE = eINSTANCE.getScatter_Shade();

		/**
		 * The meta object literal for the '<em><b>Border</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SCATTER__BORDER = eINSTANCE.getScatter_Border();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.EncodingImpl <em>Encoding</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.EncodingImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getEncoding()
		 * @generated
		 */
		EClass ENCODING = eINSTANCE.getEncoding();

		/**
		 * The meta object literal for the '<em><b>Data Key</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENCODING__DATA_KEY = eINSTANCE.getEncoding_DataKey();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENCODING__NAME = eINSTANCE.getEncoding_Name();

		/**
		 * The meta object literal for the '<em><b>Unit</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENCODING__UNIT = eINSTANCE.getEncoding_Unit();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ZAxisImpl <em>ZAxis</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ZAxisImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getZAxis()
		 * @generated
		 */
		EClass ZAXIS = eINSTANCE.getZAxis();

		/**
		 * The meta object literal for the '<em><b>Range</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ZAXIS__RANGE = eINSTANCE.getZAxis_Range();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.ShadeImpl <em>Shade</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ShadeImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getShade()
		 * @generated
		 */
		EClass SHADE = eINSTANCE.getShade();

		/**
		 * The meta object literal for the '<em><b>Low</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SHADE__LOW = eINSTANCE.getShade_Low();

		/**
		 * The meta object literal for the '<em><b>High</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SHADE__HIGH = eINSTANCE.getShade_High();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.BorderImpl <em>Border</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.BorderImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getBorder()
		 * @generated
		 */
		EClass BORDER = eINSTANCE.getBorder();

		/**
		 * The meta object literal for the '<em><b>Stroke</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BORDER__STROKE = eINSTANCE.getBorder_Stroke();

		/**
		 * The meta object literal for the '<em><b>Stroke Width</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BORDER__STROKE_WIDTH = eINSTANCE.getBorder_StrokeWidth();

		/**
		 * The meta object literal for the '<em><b>Stroke Dasharray</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BORDER__STROKE_DASHARRAY = eINSTANCE.getBorder_StrokeDasharray();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl <em>Pie</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.PieImpl
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getPie()
		 * @generated
		 */
		EClass PIE = eINSTANCE.getPie();

		/**
		 * The meta object literal for the '<em><b>Name Key</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PIE__NAME_KEY = eINSTANCE.getPie_NameKey();

		/**
		 * The meta object literal for the '<em><b>Inner Radius</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PIE__INNER_RADIUS = eINSTANCE.getPie_InnerRadius();

		/**
		 * The meta object literal for the '<em><b>Outer Radius</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PIE__OUTER_RADIUS = eINSTANCE.getPie_OuterRadius();

		/**
		 * The meta object literal for the '<em><b>Start Angle</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PIE__START_ANGLE = eINSTANCE.getPie_StartAngle();

		/**
		 * The meta object literal for the '<em><b>End Angle</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PIE__END_ANGLE = eINSTANCE.getPie_EndAngle();

		/**
		 * The meta object literal for the '<em><b>Padding Angle</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PIE__PADDING_ANGLE = eINSTANCE.getPie_PaddingAngle();

		/**
		 * The meta object literal for the '<em><b>Label</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PIE__LABEL = eINSTANCE.getPie_Label();

		/**
		 * The meta object literal for the '<em><b>Cells</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PIE__CELLS = eINSTANCE.getPie_Cells();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.Layout <em>Layout</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.Layout
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getLayout()
		 * @generated
		 */
		EEnum LAYOUT = eINSTANCE.getLayout();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.AxisType <em>Axis Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.AxisType
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getAxisType()
		 * @generated
		 */
		EEnum AXIS_TYPE = eINSTANCE.getAxisType();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.Side <em>Side</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.Side
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getSide()
		 * @generated
		 */
		EEnum SIDE = eINSTANCE.getSide();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.Curve <em>Curve</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.Curve
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getCurve()
		 * @generated
		 */
		EEnum CURVE = eINSTANCE.getCurve();

		/**
		 * The meta object literal for the '{@link org.nasdanika.sdk.runtime.models.core.chart.Shape <em>Shape</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.nasdanika.sdk.runtime.models.core.chart.Shape
		 * @see org.nasdanika.sdk.runtime.models.core.chart.impl.ChartPackageImpl#getShape()
		 * @generated
		 */
		EEnum SHAPE = eINSTANCE.getShape();

	}

} //ChartPackage
