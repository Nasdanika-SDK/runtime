/**
 */
package org.nasdanika.sdk.runtime.models.core.chart.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.ETypeParameter;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.chart.Area;
import org.nasdanika.sdk.runtime.models.core.chart.AreaChart;
import org.nasdanika.sdk.runtime.models.core.chart.Axis;
import org.nasdanika.sdk.runtime.models.core.chart.AxisType;
import org.nasdanika.sdk.runtime.models.core.chart.Bar;
import org.nasdanika.sdk.runtime.models.core.chart.BarChart;
import org.nasdanika.sdk.runtime.models.core.chart.BarSpacing;
import org.nasdanika.sdk.runtime.models.core.chart.Border;
import org.nasdanika.sdk.runtime.models.core.chart.CartesianChart;
import org.nasdanika.sdk.runtime.models.core.chart.CartesianGrid;
import org.nasdanika.sdk.runtime.models.core.chart.CartesianSeries;
import org.nasdanika.sdk.runtime.models.core.chart.Cell;
import org.nasdanika.sdk.runtime.models.core.chart.Chart;
import org.nasdanika.sdk.runtime.models.core.chart.ChartFactory;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.chart.ComposedChart;
import org.nasdanika.sdk.runtime.models.core.chart.Curve;
import org.nasdanika.sdk.runtime.models.core.chart.Encoding;
import org.nasdanika.sdk.runtime.models.core.chart.Layout;
import org.nasdanika.sdk.runtime.models.core.chart.Legend;
import org.nasdanika.sdk.runtime.models.core.chart.Line;
import org.nasdanika.sdk.runtime.models.core.chart.LineChart;
import org.nasdanika.sdk.runtime.models.core.chart.Pie;
import org.nasdanika.sdk.runtime.models.core.chart.PieChart;
import org.nasdanika.sdk.runtime.models.core.chart.ReferenceLine;
import org.nasdanika.sdk.runtime.models.core.chart.Scatter;
import org.nasdanika.sdk.runtime.models.core.chart.ScatterChart;
import org.nasdanika.sdk.runtime.models.core.chart.Series;
import org.nasdanika.sdk.runtime.models.core.chart.Shade;
import org.nasdanika.sdk.runtime.models.core.chart.Shape;
import org.nasdanika.sdk.runtime.models.core.chart.Side;
import org.nasdanika.sdk.runtime.models.core.chart.Tooltip;
import org.nasdanika.sdk.runtime.models.core.chart.XAxis;
import org.nasdanika.sdk.runtime.models.core.chart.YAxis;
import org.nasdanika.sdk.runtime.models.core.chart.ZAxis;

import org.nasdanika.sdk.runtime.models.core.document.DocumentPackage;

import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;

import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ChartPackageImpl extends EPackageImpl implements ChartPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass chartEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass cartesianChartEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass barSpacingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass lineChartEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass areaChartEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass barChartEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass scatterChartEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass composedChartEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass pieChartEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass axisEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass xAxisEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass yAxisEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass cartesianGridEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass legendEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tooltipEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass referenceLineEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass cellEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass seriesEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass cartesianSeriesEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass lineEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass areaEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass barEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass scatterEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass encodingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass zAxisEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass shadeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass borderEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass pieEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum layoutEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum axisTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum sideEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum curveEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum shapeEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see org.nasdanika.sdk.runtime.models.core.chart.ChartPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private ChartPackageImpl() {
		super(eNS_URI, ChartFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link ChartPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static ChartPackage init() {
		if (isInited) return (ChartPackage)EPackage.Registry.INSTANCE.getEPackage(ChartPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredChartPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		ChartPackageImpl theChartPackage = registeredChartPackage instanceof ChartPackageImpl ? (ChartPackageImpl)registeredChartPackage : new ChartPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		DocumentPackage.eINSTANCE.eClass();
		BasePackage.eINSTANCE.eClass();
		EnterprisePackage.eINSTANCE.eClass();
		EcorePackage.eINSTANCE.eClass();
		RelatedPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theChartPackage.createPackageContents();

		// Initialize created meta-data
		theChartPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theChartPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(ChartPackage.eNS_URI, theChartPackage);
		return theChartPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getChart() {
		return chartEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getChart_Title() {
		return (EAttribute)chartEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getChart_AlternativeText() {
		return (EAttribute)chartEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getChart_Data() {
		return (EReference)chartEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getChart_Series() {
		return (EReference)chartEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getChart_Legend() {
		return (EReference)chartEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getChart_Tooltip() {
		return (EReference)chartEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getChart_Colors() {
		return (EAttribute)chartEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getChart_Width() {
		return (EAttribute)chartEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getChart_Height() {
		return (EAttribute)chartEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCartesianChart() {
		return cartesianChartEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCartesianChart_XAxis() {
		return (EReference)cartesianChartEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCartesianChart_YAxes() {
		return (EReference)cartesianChartEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCartesianChart_Grid() {
		return (EReference)cartesianChartEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCartesianChart_ReferenceLines() {
		return (EReference)cartesianChartEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCartesianChart_Layout() {
		return (EAttribute)cartesianChartEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getBarSpacing() {
		return barSpacingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBarSpacing_BarCategoryGap() {
		return (EAttribute)barSpacingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBarSpacing_BarGap() {
		return (EAttribute)barSpacingEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getLineChart() {
		return lineChartEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAreaChart() {
		return areaChartEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getBarChart() {
		return barChartEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getScatterChart() {
		return scatterChartEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getComposedChart() {
		return composedChartEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPieChart() {
		return pieChartEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAxis() {
		return axisEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAxis_Label() {
		return (EAttribute)axisEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAxis_Unit() {
		return (EAttribute)axisEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAxis_Min() {
		return (EAttribute)axisEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAxis_Max() {
		return (EAttribute)axisEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAxis_Logarithmic() {
		return (EAttribute)axisEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAxis_Hidden() {
		return (EAttribute)axisEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getXAxis() {
		return xAxisEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getXAxis_DataKey() {
		return (EAttribute)xAxisEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getXAxis_Type() {
		return (EAttribute)xAxisEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getYAxis() {
		return yAxisEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getYAxis_Type() {
		return (EAttribute)yAxisEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getYAxis_Orientation() {
		return (EAttribute)yAxisEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getYAxis_Width() {
		return (EAttribute)yAxisEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCartesianGrid() {
		return cartesianGridEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCartesianGrid_Horizontal() {
		return (EAttribute)cartesianGridEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCartesianGrid_Vertical() {
		return (EAttribute)cartesianGridEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCartesianGrid_StrokeDasharray() {
		return (EAttribute)cartesianGridEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getLegend() {
		return legendEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLegend_Position() {
		return (EAttribute)legendEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTooltip() {
		return tooltipEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTooltip_Separator() {
		return (EAttribute)tooltipEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getReferenceLine() {
		return referenceLineEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getReferenceLine_X() {
		return (EAttribute)referenceLineEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getReferenceLine_Y() {
		return (EAttribute)referenceLineEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getReferenceLine_YAxis() {
		return (EReference)referenceLineEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getReferenceLine_Label() {
		return (EAttribute)referenceLineEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getReferenceLine_Stroke() {
		return (EAttribute)referenceLineEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getReferenceLine_StrokeDasharray() {
		return (EAttribute)referenceLineEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCell() {
		return cellEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCell_Category() {
		return (EAttribute)cellEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getCell_Fill() {
		return (EAttribute)cellEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getSeries() {
		return seriesEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSeries_Name() {
		return (EAttribute)seriesEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getSeries_DataKey() {
		return (EAttribute)seriesEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getCartesianSeries() {
		return cartesianSeriesEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getCartesianSeries_YAxis() {
		return (EReference)cartesianSeriesEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getLine() {
		return lineEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLine_Stroke() {
		return (EAttribute)lineEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLine_StrokeWidth() {
		return (EAttribute)lineEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLine_Curve() {
		return (EAttribute)lineEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLine_Dot() {
		return (EAttribute)lineEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getArea() {
		return areaEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getArea_Stroke() {
		return (EAttribute)areaEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getArea_Fill() {
		return (EAttribute)areaEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getArea_FillOpacity() {
		return (EAttribute)areaEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getArea_Curve() {
		return (EAttribute)areaEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getArea_Dot() {
		return (EAttribute)areaEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getArea_StackId() {
		return (EAttribute)areaEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getBar() {
		return barEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBar_Fill() {
		return (EAttribute)barEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBar_StackId() {
		return (EAttribute)barEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getBar_Cells() {
		return (EReference)barEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getScatter() {
		return scatterEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getScatter_Fill() {
		return (EAttribute)scatterEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getScatter_Shape() {
		return (EAttribute)scatterEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getScatter_NameKey() {
		return (EAttribute)scatterEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getScatter_Label() {
		return (EAttribute)scatterEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getScatter_ZAxis() {
		return (EReference)scatterEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getScatter_Shade() {
		return (EReference)scatterEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getScatter_Border() {
		return (EReference)scatterEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getEncoding() {
		return encodingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getEncoding_DataKey() {
		return (EAttribute)encodingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getEncoding_Name() {
		return (EAttribute)encodingEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getEncoding_Unit() {
		return (EAttribute)encodingEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getZAxis() {
		return zAxisEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getZAxis_Range() {
		return (EAttribute)zAxisEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getShade() {
		return shadeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getShade_Low() {
		return (EAttribute)shadeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getShade_High() {
		return (EAttribute)shadeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getBorder() {
		return borderEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBorder_Stroke() {
		return (EAttribute)borderEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBorder_StrokeWidth() {
		return (EAttribute)borderEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBorder_StrokeDasharray() {
		return (EAttribute)borderEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getPie() {
		return pieEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPie_NameKey() {
		return (EAttribute)pieEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPie_InnerRadius() {
		return (EAttribute)pieEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPie_OuterRadius() {
		return (EAttribute)pieEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPie_StartAngle() {
		return (EAttribute)pieEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPie_EndAngle() {
		return (EAttribute)pieEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPie_PaddingAngle() {
		return (EAttribute)pieEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getPie_Label() {
		return (EAttribute)pieEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getPie_Cells() {
		return (EReference)pieEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getLayout() {
		return layoutEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getAxisType() {
		return axisTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getSide() {
		return sideEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getCurve() {
		return curveEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getShape() {
		return shapeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ChartFactory getChartFactory() {
		return (ChartFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		chartEClass = createEClass(CHART);
		createEAttribute(chartEClass, CHART__TITLE);
		createEAttribute(chartEClass, CHART__ALTERNATIVE_TEXT);
		createEReference(chartEClass, CHART__DATA);
		createEReference(chartEClass, CHART__SERIES);
		createEReference(chartEClass, CHART__LEGEND);
		createEReference(chartEClass, CHART__TOOLTIP);
		createEAttribute(chartEClass, CHART__COLORS);
		createEAttribute(chartEClass, CHART__WIDTH);
		createEAttribute(chartEClass, CHART__HEIGHT);

		cartesianChartEClass = createEClass(CARTESIAN_CHART);
		createEReference(cartesianChartEClass, CARTESIAN_CHART__XAXIS);
		createEReference(cartesianChartEClass, CARTESIAN_CHART__YAXES);
		createEReference(cartesianChartEClass, CARTESIAN_CHART__GRID);
		createEReference(cartesianChartEClass, CARTESIAN_CHART__REFERENCE_LINES);
		createEAttribute(cartesianChartEClass, CARTESIAN_CHART__LAYOUT);

		barSpacingEClass = createEClass(BAR_SPACING);
		createEAttribute(barSpacingEClass, BAR_SPACING__BAR_CATEGORY_GAP);
		createEAttribute(barSpacingEClass, BAR_SPACING__BAR_GAP);

		lineChartEClass = createEClass(LINE_CHART);

		areaChartEClass = createEClass(AREA_CHART);

		barChartEClass = createEClass(BAR_CHART);

		scatterChartEClass = createEClass(SCATTER_CHART);

		composedChartEClass = createEClass(COMPOSED_CHART);

		pieChartEClass = createEClass(PIE_CHART);

		axisEClass = createEClass(AXIS);
		createEAttribute(axisEClass, AXIS__LABEL);
		createEAttribute(axisEClass, AXIS__UNIT);
		createEAttribute(axisEClass, AXIS__MIN);
		createEAttribute(axisEClass, AXIS__MAX);
		createEAttribute(axisEClass, AXIS__LOGARITHMIC);
		createEAttribute(axisEClass, AXIS__HIDDEN);

		xAxisEClass = createEClass(XAXIS);
		createEAttribute(xAxisEClass, XAXIS__DATA_KEY);
		createEAttribute(xAxisEClass, XAXIS__TYPE);

		yAxisEClass = createEClass(YAXIS);
		createEAttribute(yAxisEClass, YAXIS__TYPE);
		createEAttribute(yAxisEClass, YAXIS__ORIENTATION);
		createEAttribute(yAxisEClass, YAXIS__WIDTH);

		cartesianGridEClass = createEClass(CARTESIAN_GRID);
		createEAttribute(cartesianGridEClass, CARTESIAN_GRID__HORIZONTAL);
		createEAttribute(cartesianGridEClass, CARTESIAN_GRID__VERTICAL);
		createEAttribute(cartesianGridEClass, CARTESIAN_GRID__STROKE_DASHARRAY);

		legendEClass = createEClass(LEGEND);
		createEAttribute(legendEClass, LEGEND__POSITION);

		tooltipEClass = createEClass(TOOLTIP);
		createEAttribute(tooltipEClass, TOOLTIP__SEPARATOR);

		referenceLineEClass = createEClass(REFERENCE_LINE);
		createEAttribute(referenceLineEClass, REFERENCE_LINE__X);
		createEAttribute(referenceLineEClass, REFERENCE_LINE__Y);
		createEReference(referenceLineEClass, REFERENCE_LINE__YAXIS);
		createEAttribute(referenceLineEClass, REFERENCE_LINE__LABEL);
		createEAttribute(referenceLineEClass, REFERENCE_LINE__STROKE);
		createEAttribute(referenceLineEClass, REFERENCE_LINE__STROKE_DASHARRAY);

		cellEClass = createEClass(CELL);
		createEAttribute(cellEClass, CELL__CATEGORY);
		createEAttribute(cellEClass, CELL__FILL);

		seriesEClass = createEClass(SERIES);
		createEAttribute(seriesEClass, SERIES__NAME);
		createEAttribute(seriesEClass, SERIES__DATA_KEY);

		cartesianSeriesEClass = createEClass(CARTESIAN_SERIES);
		createEReference(cartesianSeriesEClass, CARTESIAN_SERIES__YAXIS);

		lineEClass = createEClass(LINE);
		createEAttribute(lineEClass, LINE__STROKE);
		createEAttribute(lineEClass, LINE__STROKE_WIDTH);
		createEAttribute(lineEClass, LINE__CURVE);
		createEAttribute(lineEClass, LINE__DOT);

		areaEClass = createEClass(AREA);
		createEAttribute(areaEClass, AREA__STROKE);
		createEAttribute(areaEClass, AREA__FILL);
		createEAttribute(areaEClass, AREA__FILL_OPACITY);
		createEAttribute(areaEClass, AREA__CURVE);
		createEAttribute(areaEClass, AREA__DOT);
		createEAttribute(areaEClass, AREA__STACK_ID);

		barEClass = createEClass(BAR);
		createEAttribute(barEClass, BAR__FILL);
		createEAttribute(barEClass, BAR__STACK_ID);
		createEReference(barEClass, BAR__CELLS);

		scatterEClass = createEClass(SCATTER);
		createEAttribute(scatterEClass, SCATTER__FILL);
		createEAttribute(scatterEClass, SCATTER__SHAPE);
		createEAttribute(scatterEClass, SCATTER__NAME_KEY);
		createEAttribute(scatterEClass, SCATTER__LABEL);
		createEReference(scatterEClass, SCATTER__ZAXIS);
		createEReference(scatterEClass, SCATTER__SHADE);
		createEReference(scatterEClass, SCATTER__BORDER);

		encodingEClass = createEClass(ENCODING);
		createEAttribute(encodingEClass, ENCODING__DATA_KEY);
		createEAttribute(encodingEClass, ENCODING__NAME);
		createEAttribute(encodingEClass, ENCODING__UNIT);

		zAxisEClass = createEClass(ZAXIS);
		createEAttribute(zAxisEClass, ZAXIS__RANGE);

		shadeEClass = createEClass(SHADE);
		createEAttribute(shadeEClass, SHADE__LOW);
		createEAttribute(shadeEClass, SHADE__HIGH);

		borderEClass = createEClass(BORDER);
		createEAttribute(borderEClass, BORDER__STROKE);
		createEAttribute(borderEClass, BORDER__STROKE_WIDTH);
		createEAttribute(borderEClass, BORDER__STROKE_DASHARRAY);

		pieEClass = createEClass(PIE);
		createEAttribute(pieEClass, PIE__NAME_KEY);
		createEAttribute(pieEClass, PIE__INNER_RADIUS);
		createEAttribute(pieEClass, PIE__OUTER_RADIUS);
		createEAttribute(pieEClass, PIE__START_ANGLE);
		createEAttribute(pieEClass, PIE__END_ANGLE);
		createEAttribute(pieEClass, PIE__PADDING_ANGLE);
		createEAttribute(pieEClass, PIE__LABEL);
		createEReference(pieEClass, PIE__CELLS);

		// Create enums
		layoutEEnum = createEEnum(LAYOUT);
		axisTypeEEnum = createEEnum(AXIS_TYPE);
		sideEEnum = createEEnum(SIDE);
		curveEEnum = createEEnum(CURVE);
		shapeEEnum = createEEnum(SHAPE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		DocumentPackage theDocumentPackage = (DocumentPackage)EPackage.Registry.INSTANCE.getEPackage(DocumentPackage.eNS_URI);
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);
		EnterprisePackage theEnterprisePackage = (EnterprisePackage)EPackage.Registry.INSTANCE.getEPackage(EnterprisePackage.eNS_URI);

		// Create type parameters
		ETypeParameter chartEClass_S = addETypeParameter(chartEClass, "S");
		ETypeParameter cartesianChartEClass_S = addETypeParameter(cartesianChartEClass, "S");

		// Set bounds for type parameters
		EGenericType g1 = createEGenericType(this.getSeries());
		chartEClass_S.getEBounds().add(g1);
		g1 = createEGenericType(this.getCartesianSeries());
		cartesianChartEClass_S.getEBounds().add(g1);

		// Add supertypes to classes
		chartEClass.getESuperTypes().add(theDocumentPackage.getBlock());
		g1 = createEGenericType(this.getChart());
		EGenericType g2 = createEGenericType(cartesianChartEClass_S);
		g1.getETypeArguments().add(g2);
		cartesianChartEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(this.getCartesianChart());
		g2 = createEGenericType(this.getLine());
		g1.getETypeArguments().add(g2);
		lineChartEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(this.getCartesianChart());
		g2 = createEGenericType(this.getArea());
		g1.getETypeArguments().add(g2);
		areaChartEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(this.getCartesianChart());
		g2 = createEGenericType(this.getBar());
		g1.getETypeArguments().add(g2);
		barChartEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(this.getBarSpacing());
		barChartEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(this.getCartesianChart());
		g2 = createEGenericType(this.getScatter());
		g1.getETypeArguments().add(g2);
		scatterChartEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(this.getCartesianChart());
		g2 = createEGenericType(this.getCartesianSeries());
		g1.getETypeArguments().add(g2);
		composedChartEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(this.getBarSpacing());
		composedChartEClass.getEGenericSuperTypes().add(g1);
		g1 = createEGenericType(this.getChart());
		g2 = createEGenericType(this.getPie());
		g1.getETypeArguments().add(g2);
		pieChartEClass.getEGenericSuperTypes().add(g1);
		xAxisEClass.getESuperTypes().add(this.getAxis());
		yAxisEClass.getESuperTypes().add(this.getAxis());
		seriesEClass.getESuperTypes().add(theEnterprisePackage.getRepresentationElement());
		cartesianSeriesEClass.getESuperTypes().add(this.getSeries());
		lineEClass.getESuperTypes().add(this.getCartesianSeries());
		areaEClass.getESuperTypes().add(this.getCartesianSeries());
		barEClass.getESuperTypes().add(this.getCartesianSeries());
		scatterEClass.getESuperTypes().add(this.getCartesianSeries());
		zAxisEClass.getESuperTypes().add(this.getEncoding());
		shadeEClass.getESuperTypes().add(this.getEncoding());
		borderEClass.getESuperTypes().add(this.getEncoding());
		pieEClass.getESuperTypes().add(this.getSeries());

		// Initialize classes, features, and operations; add parameters
		initEClass(chartEClass, Chart.class, "Chart", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getChart_Title(), theEcorePackage.getEString(), "title", null, 0, 1, Chart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getChart_AlternativeText(), theEcorePackage.getEString(), "alternativeText", null, 0, 1, Chart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChart_Data(), theDocumentPackage.getAbstractFrame(), null, "data", null, 0, 1, Chart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		g1 = createEGenericType(chartEClass_S);
		initEReference(getChart_Series(), g1, null, "series", null, 0, -1, Chart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChart_Legend(), this.getLegend(), null, "legend", null, 0, 1, Chart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getChart_Tooltip(), this.getTooltip(), null, "tooltip", null, 0, 1, Chart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getChart_Colors(), theEcorePackage.getEString(), "colors", null, 0, -1, Chart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getChart_Width(), theEcorePackage.getEInt(), "width", "640", 0, 1, Chart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getChart_Height(), theEcorePackage.getEInt(), "height", "360", 0, 1, Chart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(cartesianChartEClass, CartesianChart.class, "CartesianChart", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCartesianChart_XAxis(), this.getXAxis(), null, "xAxis", null, 0, 1, CartesianChart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCartesianChart_YAxes(), this.getYAxis(), null, "yAxes", null, 0, -1, CartesianChart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCartesianChart_Grid(), this.getCartesianGrid(), null, "grid", null, 0, 1, CartesianChart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCartesianChart_ReferenceLines(), this.getReferenceLine(), null, "referenceLines", null, 0, -1, CartesianChart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCartesianChart_Layout(), this.getLayout(), "layout", null, 0, 1, CartesianChart.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(barSpacingEClass, BarSpacing.class, "BarSpacing", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getBarSpacing_BarCategoryGap(), theEcorePackage.getEString(), "barCategoryGap", "10%", 0, 1, BarSpacing.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getBarSpacing_BarGap(), theEcorePackage.getEString(), "barGap", "4", 0, 1, BarSpacing.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(lineChartEClass, LineChart.class, "LineChart", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(areaChartEClass, AreaChart.class, "AreaChart", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(barChartEClass, BarChart.class, "BarChart", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(scatterChartEClass, ScatterChart.class, "ScatterChart", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(composedChartEClass, ComposedChart.class, "ComposedChart", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(pieChartEClass, PieChart.class, "PieChart", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(axisEClass, Axis.class, "Axis", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAxis_Label(), theEcorePackage.getEString(), "label", null, 0, 1, Axis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAxis_Unit(), theEcorePackage.getEString(), "unit", null, 0, 1, Axis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAxis_Min(), theEcorePackage.getEString(), "min", null, 0, 1, Axis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAxis_Max(), theEcorePackage.getEString(), "max", null, 0, 1, Axis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAxis_Logarithmic(), theEcorePackage.getEBoolean(), "logarithmic", null, 0, 1, Axis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAxis_Hidden(), theEcorePackage.getEBoolean(), "hidden", null, 0, 1, Axis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(xAxisEClass, XAxis.class, "XAxis", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getXAxis_DataKey(), theEcorePackage.getEString(), "dataKey", null, 0, 1, XAxis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getXAxis_Type(), this.getAxisType(), "type", "category", 0, 1, XAxis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(yAxisEClass, YAxis.class, "YAxis", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getYAxis_Type(), this.getAxisType(), "type", "number", 0, 1, YAxis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getYAxis_Orientation(), this.getSide(), "orientation", "left", 0, 1, YAxis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getYAxis_Width(), theEcorePackage.getEInt(), "width", null, 0, 1, YAxis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(cartesianGridEClass, CartesianGrid.class, "CartesianGrid", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getCartesianGrid_Horizontal(), theEcorePackage.getEBoolean(), "horizontal", "true", 0, 1, CartesianGrid.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCartesianGrid_Vertical(), theEcorePackage.getEBoolean(), "vertical", "true", 0, 1, CartesianGrid.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCartesianGrid_StrokeDasharray(), theEcorePackage.getEString(), "strokeDasharray", null, 0, 1, CartesianGrid.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(legendEClass, Legend.class, "Legend", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getLegend_Position(), this.getSide(), "position", "bottom", 0, 1, Legend.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(tooltipEClass, Tooltip.class, "Tooltip", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTooltip_Separator(), theEcorePackage.getEString(), "separator", " : ", 0, 1, Tooltip.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(referenceLineEClass, ReferenceLine.class, "ReferenceLine", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getReferenceLine_X(), theEcorePackage.getEString(), "x", null, 0, 1, ReferenceLine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getReferenceLine_Y(), theEcorePackage.getEString(), "y", null, 0, 1, ReferenceLine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getReferenceLine_YAxis(), this.getYAxis(), null, "yAxis", null, 0, 1, ReferenceLine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getReferenceLine_Label(), theEcorePackage.getEString(), "label", null, 0, 1, ReferenceLine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getReferenceLine_Stroke(), theEcorePackage.getEString(), "stroke", null, 0, 1, ReferenceLine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getReferenceLine_StrokeDasharray(), theEcorePackage.getEString(), "strokeDasharray", null, 0, 1, ReferenceLine.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(cellEClass, Cell.class, "Cell", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getCell_Category(), theEcorePackage.getEString(), "category", null, 0, 1, Cell.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCell_Fill(), theEcorePackage.getEString(), "fill", null, 0, 1, Cell.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(seriesEClass, Series.class, "Series", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSeries_Name(), theEcorePackage.getEString(), "name", null, 0, 1, Series.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getSeries_DataKey(), theEcorePackage.getEString(), "dataKey", null, 0, 1, Series.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(cartesianSeriesEClass, CartesianSeries.class, "CartesianSeries", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCartesianSeries_YAxis(), this.getYAxis(), null, "yAxis", null, 0, 1, CartesianSeries.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(lineEClass, Line.class, "Line", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getLine_Stroke(), theEcorePackage.getEString(), "stroke", null, 0, 1, Line.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLine_StrokeWidth(), theEcorePackage.getEInt(), "strokeWidth", "2", 0, 1, Line.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLine_Curve(), this.getCurve(), "curve", null, 0, 1, Line.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLine_Dot(), theEcorePackage.getEBoolean(), "dot", "true", 0, 1, Line.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(areaEClass, Area.class, "Area", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getArea_Stroke(), theEcorePackage.getEString(), "stroke", null, 0, 1, Area.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getArea_Fill(), theEcorePackage.getEString(), "fill", null, 0, 1, Area.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getArea_FillOpacity(), theEcorePackage.getEDouble(), "fillOpacity", "0.6", 0, 1, Area.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getArea_Curve(), this.getCurve(), "curve", null, 0, 1, Area.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getArea_Dot(), theEcorePackage.getEBoolean(), "dot", null, 0, 1, Area.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getArea_StackId(), theEcorePackage.getEString(), "stackId", null, 0, 1, Area.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(barEClass, Bar.class, "Bar", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getBar_Fill(), theEcorePackage.getEString(), "fill", null, 0, 1, Bar.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getBar_StackId(), theEcorePackage.getEString(), "stackId", null, 0, 1, Bar.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getBar_Cells(), this.getCell(), null, "cells", null, 0, -1, Bar.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(scatterEClass, Scatter.class, "Scatter", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getScatter_Fill(), theEcorePackage.getEString(), "fill", null, 0, 1, Scatter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getScatter_Shape(), this.getShape(), "shape", null, 0, 1, Scatter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getScatter_NameKey(), theEcorePackage.getEString(), "nameKey", null, 0, 1, Scatter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getScatter_Label(), theEcorePackage.getEBoolean(), "label", null, 0, 1, Scatter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getScatter_ZAxis(), this.getZAxis(), null, "zAxis", null, 0, 1, Scatter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getScatter_Shade(), this.getShade(), null, "shade", null, 0, 1, Scatter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getScatter_Border(), this.getBorder(), null, "border", null, 0, 1, Scatter.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(encodingEClass, Encoding.class, "Encoding", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEncoding_DataKey(), theEcorePackage.getEString(), "dataKey", null, 0, 1, Encoding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEncoding_Name(), theEcorePackage.getEString(), "name", null, 0, 1, Encoding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEncoding_Unit(), theEcorePackage.getEString(), "unit", null, 0, 1, Encoding.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(zAxisEClass, ZAxis.class, "ZAxis", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getZAxis_Range(), theEcorePackage.getEInt(), "range", null, 0, -1, ZAxis.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(shadeEClass, Shade.class, "Shade", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getShade_Low(), theEcorePackage.getEString(), "low", null, 0, 1, Shade.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getShade_High(), theEcorePackage.getEString(), "high", null, 0, 1, Shade.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(borderEClass, Border.class, "Border", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getBorder_Stroke(), theEcorePackage.getEString(), "stroke", null, 0, 1, Border.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getBorder_StrokeWidth(), theEcorePackage.getEInt(), "strokeWidth", "2", 0, 1, Border.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getBorder_StrokeDasharray(), theEcorePackage.getEString(), "strokeDasharray", null, 0, 1, Border.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(pieEClass, Pie.class, "Pie", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getPie_NameKey(), theEcorePackage.getEString(), "nameKey", null, 0, 1, Pie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPie_InnerRadius(), theEcorePackage.getEString(), "innerRadius", "0", 0, 1, Pie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPie_OuterRadius(), theEcorePackage.getEString(), "outerRadius", "80%", 0, 1, Pie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPie_StartAngle(), theEcorePackage.getEInt(), "startAngle", "0", 0, 1, Pie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPie_EndAngle(), theEcorePackage.getEInt(), "endAngle", "360", 0, 1, Pie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPie_PaddingAngle(), theEcorePackage.getEInt(), "paddingAngle", "0", 0, 1, Pie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPie_Label(), theEcorePackage.getEBoolean(), "label", null, 0, 1, Pie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getPie_Cells(), this.getCell(), null, "cells", null, 0, -1, Pie.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(layoutEEnum, Layout.class, "Layout");
		addEEnumLiteral(layoutEEnum, Layout.HORIZONTAL);
		addEEnumLiteral(layoutEEnum, Layout.VERTICAL);

		initEEnum(axisTypeEEnum, AxisType.class, "AxisType");
		addEEnumLiteral(axisTypeEEnum, AxisType.CATEGORY);
		addEEnumLiteral(axisTypeEEnum, AxisType.NUMBER);
		addEEnumLiteral(axisTypeEEnum, AxisType.TIME);

		initEEnum(sideEEnum, Side.class, "Side");
		addEEnumLiteral(sideEEnum, Side.LEFT);
		addEEnumLiteral(sideEEnum, Side.RIGHT);
		addEEnumLiteral(sideEEnum, Side.TOP);
		addEEnumLiteral(sideEEnum, Side.BOTTOM);

		initEEnum(curveEEnum, Curve.class, "Curve");
		addEEnumLiteral(curveEEnum, Curve.LINEAR);
		addEEnumLiteral(curveEEnum, Curve.MONOTONE);
		addEEnumLiteral(curveEEnum, Curve.STEP);

		initEEnum(shapeEEnum, Shape.class, "Shape");
		addEEnumLiteral(shapeEEnum, Shape.CIRCLE);
		addEEnumLiteral(shapeEEnum, Shape.CROSS);
		addEEnumLiteral(shapeEEnum, Shape.DIAMOND);
		addEEnumLiteral(shapeEEnum, Shape.SQUARE);
		addEEnumLiteral(shapeEEnum, Shape.STAR);
		addEEnumLiteral(shapeEEnum, Shape.TRIANGLE);
		addEEnumLiteral(shapeEEnum, Shape.WYE);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/GenModel
		createGenModelAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/GenModel</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createGenModelAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/GenModel";
		addAnnotation
		  (this,
		   source,
		   new String[] {
			   "documentation", "Charts: a frame of data and the series drawn from it, as a block of a document.\n\nThe classes and the defaults are those of Recharts, where Recharts has one, so that a chart reads\nthe same to someone who knows it and an HTML writer is a near copy. What Recharts has for the DOM\n(tab indexes, ARIA flags, CSS classes, event handlers, computed positions) is left out: a chart is\nalso written to SVG, Draw.io, a terminal and Markdown. A writer that needs more reads it from the\nattributes a chart has as a block, under a prefix of its own: \"echarts.\", \"recharts.\".\n\nThe data is a frame of the document nano-model: named columns of equal length. A series names the\ncolumn it draws, as a dataKey does in Recharts. A table can show the same frame, by reference, so\n\"a chart replaced a table\" changes the representation and not the data.\n\nThe model has no dependencies beyond the document nano-model. Writers do, and they are modules of\ntheir own: SVG and Draw.io from one computed layout, a terminal through TamboUI\'s chart widgets,\nHTML through ECharts or Recharts, and Markdown as the frame\'s table with the alternative text.\n\nDepartures from Recharts:\n  - The x axis is the axis of categories and the y axes of values in either layout. A vertical\n    layout turns the chart, so horizontal bars do not swap the types of the axes.\n  - The start and end angles of a pie are 0 and 360, as in Recharts. The older Nasdanika model\n    had them the other way round.\n  - A cell names the category it styles, where a Recharts cell is matched by position.\n  - A scatter holds its z axis, where a Recharts chart holds it and a scatter names it by id. A\n    shade and a border by column are not in Recharts, which sets them with a cell per point.",
			   "modelDirectory", "/org.nasdanika.sdk.runtime.models.core/src-gen",
			   "featureDelegation", "Dynamic",
			   "rootExtendsClass", "org.eclipse.emf.internal.cdo.CDOObjectImpl",
			   "complianceLevel", "25",
			   "suppressGenModelAnnotations", "false",
			   "copyrightFields", "false",
			   "operationReflection", "true",
			   "importOrganizing", "true",
			   "basePackage", "org.nasdanika.sdk.runtime.models.core"
		   });
		addAnnotation
		  (getChart_AlternativeText(),
		   source,
		   new String[] {
			   "documentation", "* What the chart shows, in words: for a screen reader, for an agent, and for a format that has no picture."
		   });
		addAnnotation
		  (getChart_Data(),
		   source,
		   new String[] {
			   "documentation", "* A frame, or a reference to a frame that a table or another chart shows too."
		   });
		addAnnotation
		  (getChart_Legend(),
		   source,
		   new String[] {
			   "documentation", "* Present: a legend is shown. As in Recharts, there is none without it."
		   });
		addAnnotation
		  (getChart_Tooltip(),
		   source,
		   new String[] {
			   "documentation", "* Present: values are shown on hover where the surface can show them."
		   });
		addAnnotation
		  (getChart_Colors(),
		   source,
		   new String[] {
			   "documentation", "* Colors of the series in order, for a series that has none. Empty: the colors of the writer."
		   });
		addAnnotation
		  (getChart_Width(),
		   source,
		   new String[] {
			   "documentation", "* A size in pixels, which a writer scales to its surface. 16 to 9 by default."
		   });
		addAnnotation
		  (cartesianChartEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA chart on x and y axes. The x axis has the categories, or the numbers or times of a scatter, and\nthe y axes have the values."
		   });
		addAnnotation
		  (getCartesianChart_YAxes(),
		   source,
		   new String[] {
			   "documentation", "*\nOne axis, as a rule. A second one, on the right, is there because Recharts has it: values of\ndifferent units read better as two small charts on one frame, since two scales on one chart\nsuggest comparisons that the data does not support."
		   });
		addAnnotation
		  (layoutEEnum.getELiterals().get(0),
		   source,
		   new String[] {
			   "documentation", "* Categories along the bottom, values up."
		   });
		addAnnotation
		  (layoutEEnum.getELiterals().get(1),
		   source,
		   new String[] {
			   "documentation", "* Categories down the left, values across: horizontal bars, for long labels."
		   });
		addAnnotation
		  (barSpacingEClass,
		   source,
		   new String[] {
			   "documentation", "*\nThe spacing of bars, in a chart that has them."
		   });
		addAnnotation
		  (getBarSpacing_BarCategoryGap(),
		   source,
		   new String[] {
			   "documentation", "* The gap between categories, in pixels or as a percentage of a category."
		   });
		addAnnotation
		  (getBarSpacing_BarGap(),
		   source,
		   new String[] {
			   "documentation", "* The gap between the bars of one category, in pixels or as a percentage."
		   });
		addAnnotation
		  (composedChartEClass,
		   source,
		   new String[] {
			   "documentation", "*\nLines, areas, bars and scatters on one set of axes: bars of the pass rate of each version, with a\nline of the baseline they are compared with."
		   });
		addAnnotation
		  (pieChartEClass,
		   source,
		   new String[] {
			   "documentation", "*\nPies, more than one for nested rings."
		   });
		addAnnotation
		  (getAxis_Label(),
		   source,
		   new String[] {
			   "documentation", "* The title of the axis."
		   });
		addAnnotation
		  (getAxis_Unit(),
		   source,
		   new String[] {
			   "documentation", "* Appended to the values of the ticks: \"%\", \"ms\"."
		   });
		addAnnotation
		  (getAxis_Min(),
		   source,
		   new String[] {
			   "documentation", "* The least value shown: a number, \"auto\" or \"dataMin\". Empty: zero for numbers, as in Recharts, the least value otherwise."
		   });
		addAnnotation
		  (getAxis_Max(),
		   source,
		   new String[] {
			   "documentation", "* The greatest value shown: a number, \"auto\" or \"dataMax\". Empty: \"auto\"."
		   });
		addAnnotation
		  (getXAxis_DataKey(),
		   source,
		   new String[] {
			   "documentation", "* The column of categories, or of the x values of a scatter. Empty: the first column."
		   });
		addAnnotation
		  (getYAxis_Width(),
		   source,
		   new String[] {
			   "documentation", "*\nThe width of the axis in pixels, with its ticks and its label. Zero: what its ticks need.\nRecharts has 60. Charts stacked to share their categories give their axes one width, so that\nthe categories line up."
		   });
		addAnnotation
		  (getCartesianGrid_StrokeDasharray(),
		   source,
		   new String[] {
			   "documentation", "* A dash pattern, as SVG\'s stroke-dasharray: \"3 3\". Solid when empty."
		   });
		addAnnotation
		  (getTooltip_Separator(),
		   source,
		   new String[] {
			   "documentation", "* Between the name of a series and its value."
		   });
		addAnnotation
		  (referenceLineEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA line across the chart: a target, a threshold, a date."
		   });
		addAnnotation
		  (getReferenceLine_X(),
		   source,
		   new String[] {
			   "documentation", "* A vertical line at this value of the x axis."
		   });
		addAnnotation
		  (getReferenceLine_Y(),
		   source,
		   new String[] {
			   "documentation", "* A horizontal line at this value of a y axis."
		   });
		addAnnotation
		  (getReferenceLine_YAxis(),
		   source,
		   new String[] {
			   "documentation", "* The y axis of the value. Empty: the first."
		   });
		addAnnotation
		  (cellEClass,
		   source,
		   new String[] {
			   "documentation", "*\nThe style of one category: the bar of the model under evaluation, the slice that matters."
		   });
		addAnnotation
		  (getCell_Category(),
		   source,
		   new String[] {
			   "documentation", "* The value of the category column this cell styles."
		   });
		addAnnotation
		  (seriesEClass,
		   source,
		   new String[] {
			   "documentation", "*\nValues from one column. A series is a representation element, so it can say which model elements\nit shows, and a surface that can be clicked can open them."
		   });
		addAnnotation
		  (getSeries_Name(),
		   source,
		   new String[] {
			   "documentation", "* The legend entry. Empty: the label of the column."
		   });
		addAnnotation
		  (getSeries_DataKey(),
		   source,
		   new String[] {
			   "documentation", "* The column of values."
		   });
		addAnnotation
		  (getCartesianSeries_YAxis(),
		   source,
		   new String[] {
			   "documentation", "* The y axis of the values. Empty: the first."
		   });
		addAnnotation
		  (getLine_StrokeWidth(),
		   source,
		   new String[] {
			   "documentation", "* 2, as in ECharts. Recharts has 1, which is thin on a page."
		   });
		addAnnotation
		  (getLine_Dot(),
		   source,
		   new String[] {
			   "documentation", "* A dot at each value."
		   });
		addAnnotation
		  (getArea_StackId(),
		   source,
		   new String[] {
			   "documentation", "* Areas with the same stack id are stacked."
		   });
		addAnnotation
		  (getBar_StackId(),
		   source,
		   new String[] {
			   "documentation", "* Bars with the same stack id are stacked."
		   });
		addAnnotation
		  (scatterEClass,
		   source,
		   new String[] {
			   "documentation", "*\nPoints at x and y, with an x axis of numbers. More columns can set the size, the shade and the\nborder of each point, so one chart shows more than two goals: cost along x, value up y, a third\ngoal as size, a risk as shade."
		   });
		addAnnotation
		  (getScatter_Fill(),
		   source,
		   new String[] {
			   "documentation", "* The fill of the points, when there is no shade."
		   });
		addAnnotation
		  (getScatter_NameKey(),
		   source,
		   new String[] {
			   "documentation", "* The column that names each point: its tooltip, and its label when label is set."
		   });
		addAnnotation
		  (getScatter_Label(),
		   source,
		   new String[] {
			   "documentation", "* Show the name beside each point. For a few points: names on many points hide them."
		   });
		addAnnotation
		  (getScatter_ZAxis(),
		   source,
		   new String[] {
			   "documentation", "* The size of each point from a column."
		   });
		addAnnotation
		  (getScatter_Shade(),
		   source,
		   new String[] {
			   "documentation", "* The fill of each point from a column."
		   });
		addAnnotation
		  (getScatter_Border(),
		   source,
		   new String[] {
			   "documentation", "* A border on the points for which a column is true."
		   });
		addAnnotation
		  (encodingEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA column that sets a property of each point of a scatter, beyond its position."
		   });
		addAnnotation
		  (getEncoding_DataKey(),
		   source,
		   new String[] {
			   "documentation", "* The column."
		   });
		addAnnotation
		  (getEncoding_Name(),
		   source,
		   new String[] {
			   "documentation", "* The name in the legend and the tooltip. Empty: the label of the column."
		   });
		addAnnotation
		  (getEncoding_Unit(),
		   source,
		   new String[] {
			   "documentation", "* Appended to the values in the legend and the tooltip."
		   });
		addAnnotation
		  (zAxisEClass,
		   source,
		   new String[] {
			   "documentation", "*\nThe size of a point, by area: twice the value is twice the ink. The values map from zero, or from\nthe least value when it is negative, to the greatest, onto the range."
		   });
		addAnnotation
		  (getZAxis_Range(),
		   source,
		   new String[] {
			   "documentation", "*\nThe least and the greatest area of a point, in square pixels. Empty: 64 and 1024. Recharts has\n64 and 64, which leaves every point one size."
		   });
		addAnnotation
		  (shadeEClass,
		   source,
		   new String[] {
			   "documentation", "*\nThe fill of a point, a shade of one color: lighter for the least value, darker for the greatest.\nThe values map from the least to the greatest. Red, amber and green are not shades: they mean\nstatus."
		   });
		addAnnotation
		  (getShade_Low(),
		   source,
		   new String[] {
			   "documentation", "* The color of the least value. Empty, with high empty too: the shades of the writer."
		   });
		addAnnotation
		  (getShade_High(),
		   source,
		   new String[] {
			   "documentation", "* The color of the greatest value."
		   });
		addAnnotation
		  (borderEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA border on a point for which the column is \"true\", \"yes\" or \"1\": a result from too few runs, a\nconfiguration not yet approved."
		   });
		addAnnotation
		  (getBorder_Stroke(),
		   source,
		   new String[] {
			   "documentation", "* Empty: the color of ink."
		   });
		addAnnotation
		  (getBorder_StrokeDasharray(),
		   source,
		   new String[] {
			   "documentation", "* A dash pattern, as SVG\'s stroke-dasharray. Solid when empty."
		   });
		addAnnotation
		  (pieEClass,
		   source,
		   new String[] {
			   "documentation", "*\nSlices, one per row: the size from dataKey and the name from nameKey."
		   });
		addAnnotation
		  (getPie_NameKey(),
		   source,
		   new String[] {
			   "documentation", "* The column of slice names. Empty: the first column."
		   });
		addAnnotation
		  (getPie_InnerRadius(),
		   source,
		   new String[] {
			   "documentation", "* In pixels or as a percentage of the chart. Greater than zero for a ring."
		   });
		addAnnotation
		  (getPie_PaddingAngle(),
		   source,
		   new String[] {
			   "documentation", "* Degrees between slices."
		   });
		addAnnotation
		  (getPie_Label(),
		   source,
		   new String[] {
			   "documentation", "* Show the name and value beside each slice."
		   });
	}

} //ChartPackageImpl
