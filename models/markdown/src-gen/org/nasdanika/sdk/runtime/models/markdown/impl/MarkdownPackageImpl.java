/**
 */
package org.nasdanika.sdk.runtime.models.markdown.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EcorePackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.nasdanika.sdk.runtime.models.markdown.Attributable;
import org.nasdanika.sdk.runtime.models.markdown.Attribute;
import org.nasdanika.sdk.runtime.models.markdown.Block;
import org.nasdanika.sdk.runtime.models.markdown.BulletList;
import org.nasdanika.sdk.runtime.models.markdown.BulletListItem;
import org.nasdanika.sdk.runtime.models.markdown.ContentNode;
import org.nasdanika.sdk.runtime.models.markdown.DefinitionItem;
import org.nasdanika.sdk.runtime.models.markdown.DefinitionList;
import org.nasdanika.sdk.runtime.models.markdown.DefinitionTerm;
import org.nasdanika.sdk.runtime.models.markdown.Document;
import org.nasdanika.sdk.runtime.models.markdown.FencedCodeBlock;
import org.nasdanika.sdk.runtime.models.markdown.FencedDiv;
import org.nasdanika.sdk.runtime.models.markdown.Heading;
import org.nasdanika.sdk.runtime.models.markdown.HeadingLevel;
import org.nasdanika.sdk.runtime.models.markdown.InlineLinkNode;
import org.nasdanika.sdk.runtime.models.markdown.Link;
import org.nasdanika.sdk.runtime.models.markdown.LinkNode;
import org.nasdanika.sdk.runtime.models.markdown.LinkNodeBase;
import org.nasdanika.sdk.runtime.models.markdown.ListBlock;
import org.nasdanika.sdk.runtime.models.markdown.ListItem;
import org.nasdanika.sdk.runtime.models.markdown.MarkdownFactory;
import org.nasdanika.sdk.runtime.models.markdown.MarkdownPackage;
import org.nasdanika.sdk.runtime.models.markdown.Node;
import org.nasdanika.sdk.runtime.models.markdown.OrderedList;
import org.nasdanika.sdk.runtime.models.markdown.OrderedListItem;
import org.nasdanika.sdk.runtime.models.markdown.Paragraph;
import org.nasdanika.sdk.runtime.models.markdown.TableBlock;
import org.nasdanika.sdk.runtime.models.markdown.TableBody;
import org.nasdanika.sdk.runtime.models.markdown.TableCaption;
import org.nasdanika.sdk.runtime.models.markdown.TableCell;
import org.nasdanika.sdk.runtime.models.markdown.TableCellAlignment;
import org.nasdanika.sdk.runtime.models.markdown.TableHead;
import org.nasdanika.sdk.runtime.models.markdown.TableRow;
import org.nasdanika.sdk.runtime.models.markdown.TableSeparator;
import org.nasdanika.sdk.runtime.models.markdown.TaskListItem;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class MarkdownPackageImpl extends EPackageImpl implements MarkdownPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass nodeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass contentNodeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass attributeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass attributableEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass blockEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass containerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass headingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass paragraphEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass fencedDivEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass fencedCodeBlockEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass listBlockEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass orderedListEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass bulletListEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass definitionListEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass listItemEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass bulletListItemEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass definitionItemEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass definitionTermEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass orderedListItemEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass taskListItemEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass linkNodeBaseEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass linkNodeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass inlineLinkNodeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass linkEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tableBlockEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tableBodyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tableCaptionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tableCellEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tableHeadEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tableRowEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tableSeparatorEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass documentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum headingLevelEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum tableCellAlignmentEEnum = null;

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
	 * @see org.nasdanika.sdk.runtime.models.markdown.MarkdownPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private MarkdownPackageImpl() {
		super(eNS_URI, MarkdownFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link MarkdownPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static MarkdownPackage init() {
		if (isInited) return (MarkdownPackage)EPackage.Registry.INSTANCE.getEPackage(MarkdownPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredMarkdownPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		MarkdownPackageImpl theMarkdownPackage = registeredMarkdownPackage instanceof MarkdownPackageImpl ? (MarkdownPackageImpl)registeredMarkdownPackage : new MarkdownPackageImpl();

		isInited = true;

		// Initialize simple dependencies
		EcorePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theMarkdownPackage.createPackageContents();

		// Initialize created meta-data
		theMarkdownPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theMarkdownPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(MarkdownPackage.eNS_URI, theMarkdownPackage);
		return theMarkdownPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getNode() {
		return nodeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getNode_StartOffset() {
		return (EAttribute)nodeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getNode_StartLineNumber() {
		return (EAttribute)nodeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getNode_EndOffset() {
		return (EAttribute)nodeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getNode_EndLineNumber() {
		return (EAttribute)nodeEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getNode_Chars() {
		return (EAttribute)nodeEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getNode_Content() {
		return (EAttribute)nodeEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getNode_ContentEndOffset() {
		return (EAttribute)nodeEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getNode_Children() {
		return (EReference)nodeEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getContentNode() {
		return contentNodeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAttribute() {
		return attributeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAttribute_Key() {
		return (EAttribute)attributeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAttribute_Value() {
		return (EAttribute)attributeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getAttributable() {
		return attributableEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EReference getAttributable_Attributes() {
		return (EReference)attributableEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAttributable_AttributesStartOffset() {
		return (EAttribute)attributableEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getAttributable_AttributesEndOffset() {
		return (EAttribute)attributableEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getBlock() {
		return blockEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getContainer() {
		return containerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getContainer_Text() {
		return (EAttribute)containerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getHeading() {
		return headingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getHeading_Level() {
		return (EAttribute)headingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getParagraph() {
		return paragraphEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getFencedDiv() {
		return fencedDivEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedDiv_Level() {
		return (EAttribute)fencedDivEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedDiv_ClosingStartOffset() {
		return (EAttribute)fencedDivEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedDiv_ClosingStartLineNumber() {
		return (EAttribute)fencedDivEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedDiv_ClosingEndOffset() {
		return (EAttribute)fencedDivEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedDiv_ClosingEndLineNumber() {
		return (EAttribute)fencedDivEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getFencedCodeBlock() {
		return fencedCodeBlockEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedCodeBlock_Info() {
		return (EAttribute)fencedCodeBlockEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedCodeBlock_ClosingFence() {
		return (EAttribute)fencedCodeBlockEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedCodeBlock_ClosingMarker() {
		return (EAttribute)fencedCodeBlockEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedCodeBlock_FenceIndent() {
		return (EAttribute)fencedCodeBlockEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedCodeBlock_FenceLength() {
		return (EAttribute)fencedCodeBlockEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedCodeBlock_OpeningFence() {
		return (EAttribute)fencedCodeBlockEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getFencedCodeBlock_OpeningMarker() {
		return (EAttribute)fencedCodeBlockEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getListBlock() {
		return listBlockEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getListBlock_Tight() {
		return (EAttribute)listBlockEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getOrderedList() {
		return orderedListEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getOrderedList_StartNumber() {
		return (EAttribute)orderedListEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getOrderedList_Delimiter() {
		return (EAttribute)orderedListEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getBulletList() {
		return bulletListEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getBulletList_OpeningMarker() {
		return (EAttribute)bulletListEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDefinitionList() {
		return definitionListEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getListItem() {
		return listItemEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getBulletListItem() {
		return bulletListItemEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDefinitionItem() {
		return definitionItemEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDefinitionTerm() {
		return definitionTermEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getOrderedListItem() {
		return orderedListItemEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTaskListItem() {
		return taskListItemEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getLinkNodeBase() {
		return linkNodeBaseEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLinkNodeBase_AnchorMarker() {
		return (EAttribute)linkNodeBaseEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLinkNodeBase_AnchorRef() {
		return (EAttribute)linkNodeBaseEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLinkNodeBase_PageRef() {
		return (EAttribute)linkNodeBaseEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLinkNodeBase_Title() {
		return (EAttribute)linkNodeBaseEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLinkNodeBase_TitleClosingMarker() {
		return (EAttribute)linkNodeBaseEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLinkNodeBase_TitleOpeningMarker() {
		return (EAttribute)linkNodeBaseEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLinkNodeBase_Url() {
		return (EAttribute)linkNodeBaseEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLinkNodeBase_UrlClosingMarker() {
		return (EAttribute)linkNodeBaseEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getLinkNodeBase_UrlOpeningMarker() {
		return (EAttribute)linkNodeBaseEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getLinkNode() {
		return linkNodeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getInlineLinkNode() {
		return inlineLinkNodeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getInlineLinkNode_LinkClosingMarker() {
		return (EAttribute)inlineLinkNodeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getInlineLinkNode_LinkOpeningMarker() {
		return (EAttribute)inlineLinkNodeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getInlineLinkNode_Text() {
		return (EAttribute)inlineLinkNodeEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getInlineLinkNode_TextClosingMarker() {
		return (EAttribute)inlineLinkNodeEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getInlineLinkNode_TextOpeningMarker() {
		return (EAttribute)inlineLinkNodeEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getLink() {
		return linkEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTableBlock() {
		return tableBlockEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTableBody() {
		return tableBodyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTableCaption() {
		return tableCaptionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTableCaption_OpeningMarker() {
		return (EAttribute)tableCaptionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTableCaption_Text() {
		return (EAttribute)tableCaptionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTableCaption_ClosingMarker() {
		return (EAttribute)tableCaptionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTableCell() {
		return tableCellEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTableCell_OpeningMarker() {
		return (EAttribute)tableCellEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTableCell_Text() {
		return (EAttribute)tableCellEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTableCell_ClosingMarker() {
		return (EAttribute)tableCellEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getTableCell_Alignment() {
		return (EAttribute)tableCellEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTableHead() {
		return tableHeadEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTableRow() {
		return tableRowEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getTableSeparator() {
		return tableSeparatorEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EClass getDocument() {
		return documentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EAttribute getDocument_SourceUri() {
		return (EAttribute)documentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getHeadingLevel() {
		return headingLevelEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EEnum getTableCellAlignment() {
		return tableCellAlignmentEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MarkdownFactory getMarkdownFactory() {
		return (MarkdownFactory)getEFactoryInstance();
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
		nodeEClass = createEClass(NODE);
		createEAttribute(nodeEClass, NODE__START_OFFSET);
		createEAttribute(nodeEClass, NODE__START_LINE_NUMBER);
		createEAttribute(nodeEClass, NODE__END_OFFSET);
		createEAttribute(nodeEClass, NODE__END_LINE_NUMBER);
		createEAttribute(nodeEClass, NODE__CHARS);
		createEAttribute(nodeEClass, NODE__CONTENT);
		createEAttribute(nodeEClass, NODE__CONTENT_END_OFFSET);
		createEReference(nodeEClass, NODE__CHILDREN);

		contentNodeEClass = createEClass(CONTENT_NODE);

		attributeEClass = createEClass(ATTRIBUTE);
		createEAttribute(attributeEClass, ATTRIBUTE__KEY);
		createEAttribute(attributeEClass, ATTRIBUTE__VALUE);

		attributableEClass = createEClass(ATTRIBUTABLE);
		createEReference(attributableEClass, ATTRIBUTABLE__ATTRIBUTES);
		createEAttribute(attributableEClass, ATTRIBUTABLE__ATTRIBUTES_START_OFFSET);
		createEAttribute(attributableEClass, ATTRIBUTABLE__ATTRIBUTES_END_OFFSET);

		blockEClass = createEClass(BLOCK);

		containerEClass = createEClass(CONTAINER);
		createEAttribute(containerEClass, CONTAINER__TEXT);

		headingEClass = createEClass(HEADING);
		createEAttribute(headingEClass, HEADING__LEVEL);

		paragraphEClass = createEClass(PARAGRAPH);

		fencedDivEClass = createEClass(FENCED_DIV);
		createEAttribute(fencedDivEClass, FENCED_DIV__LEVEL);
		createEAttribute(fencedDivEClass, FENCED_DIV__CLOSING_START_OFFSET);
		createEAttribute(fencedDivEClass, FENCED_DIV__CLOSING_START_LINE_NUMBER);
		createEAttribute(fencedDivEClass, FENCED_DIV__CLOSING_END_OFFSET);
		createEAttribute(fencedDivEClass, FENCED_DIV__CLOSING_END_LINE_NUMBER);

		fencedCodeBlockEClass = createEClass(FENCED_CODE_BLOCK);
		createEAttribute(fencedCodeBlockEClass, FENCED_CODE_BLOCK__INFO);
		createEAttribute(fencedCodeBlockEClass, FENCED_CODE_BLOCK__CLOSING_FENCE);
		createEAttribute(fencedCodeBlockEClass, FENCED_CODE_BLOCK__CLOSING_MARKER);
		createEAttribute(fencedCodeBlockEClass, FENCED_CODE_BLOCK__FENCE_INDENT);
		createEAttribute(fencedCodeBlockEClass, FENCED_CODE_BLOCK__FENCE_LENGTH);
		createEAttribute(fencedCodeBlockEClass, FENCED_CODE_BLOCK__OPENING_FENCE);
		createEAttribute(fencedCodeBlockEClass, FENCED_CODE_BLOCK__OPENING_MARKER);

		listBlockEClass = createEClass(LIST_BLOCK);
		createEAttribute(listBlockEClass, LIST_BLOCK__TIGHT);

		orderedListEClass = createEClass(ORDERED_LIST);
		createEAttribute(orderedListEClass, ORDERED_LIST__START_NUMBER);
		createEAttribute(orderedListEClass, ORDERED_LIST__DELIMITER);

		bulletListEClass = createEClass(BULLET_LIST);
		createEAttribute(bulletListEClass, BULLET_LIST__OPENING_MARKER);

		definitionListEClass = createEClass(DEFINITION_LIST);

		listItemEClass = createEClass(LIST_ITEM);

		bulletListItemEClass = createEClass(BULLET_LIST_ITEM);

		definitionItemEClass = createEClass(DEFINITION_ITEM);

		definitionTermEClass = createEClass(DEFINITION_TERM);

		orderedListItemEClass = createEClass(ORDERED_LIST_ITEM);

		taskListItemEClass = createEClass(TASK_LIST_ITEM);

		linkNodeBaseEClass = createEClass(LINK_NODE_BASE);
		createEAttribute(linkNodeBaseEClass, LINK_NODE_BASE__ANCHOR_MARKER);
		createEAttribute(linkNodeBaseEClass, LINK_NODE_BASE__ANCHOR_REF);
		createEAttribute(linkNodeBaseEClass, LINK_NODE_BASE__PAGE_REF);
		createEAttribute(linkNodeBaseEClass, LINK_NODE_BASE__TITLE);
		createEAttribute(linkNodeBaseEClass, LINK_NODE_BASE__TITLE_CLOSING_MARKER);
		createEAttribute(linkNodeBaseEClass, LINK_NODE_BASE__TITLE_OPENING_MARKER);
		createEAttribute(linkNodeBaseEClass, LINK_NODE_BASE__URL);
		createEAttribute(linkNodeBaseEClass, LINK_NODE_BASE__URL_CLOSING_MARKER);
		createEAttribute(linkNodeBaseEClass, LINK_NODE_BASE__URL_OPENING_MARKER);

		linkNodeEClass = createEClass(LINK_NODE);

		inlineLinkNodeEClass = createEClass(INLINE_LINK_NODE);
		createEAttribute(inlineLinkNodeEClass, INLINE_LINK_NODE__LINK_CLOSING_MARKER);
		createEAttribute(inlineLinkNodeEClass, INLINE_LINK_NODE__LINK_OPENING_MARKER);
		createEAttribute(inlineLinkNodeEClass, INLINE_LINK_NODE__TEXT);
		createEAttribute(inlineLinkNodeEClass, INLINE_LINK_NODE__TEXT_CLOSING_MARKER);
		createEAttribute(inlineLinkNodeEClass, INLINE_LINK_NODE__TEXT_OPENING_MARKER);

		linkEClass = createEClass(LINK);

		tableBlockEClass = createEClass(TABLE_BLOCK);

		tableBodyEClass = createEClass(TABLE_BODY);

		tableCaptionEClass = createEClass(TABLE_CAPTION);
		createEAttribute(tableCaptionEClass, TABLE_CAPTION__OPENING_MARKER);
		createEAttribute(tableCaptionEClass, TABLE_CAPTION__TEXT);
		createEAttribute(tableCaptionEClass, TABLE_CAPTION__CLOSING_MARKER);

		tableCellEClass = createEClass(TABLE_CELL);
		createEAttribute(tableCellEClass, TABLE_CELL__OPENING_MARKER);
		createEAttribute(tableCellEClass, TABLE_CELL__TEXT);
		createEAttribute(tableCellEClass, TABLE_CELL__CLOSING_MARKER);
		createEAttribute(tableCellEClass, TABLE_CELL__ALIGNMENT);

		tableHeadEClass = createEClass(TABLE_HEAD);

		tableRowEClass = createEClass(TABLE_ROW);

		tableSeparatorEClass = createEClass(TABLE_SEPARATOR);

		documentEClass = createEClass(DOCUMENT);
		createEAttribute(documentEClass, DOCUMENT__SOURCE_URI);

		// Create enums
		headingLevelEEnum = createEEnum(HEADING_LEVEL);
		tableCellAlignmentEEnum = createEEnum(TABLE_CELL_ALIGNMENT);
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
		EcorePackage theEcorePackage = (EcorePackage)EPackage.Registry.INSTANCE.getEPackage(EcorePackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		contentNodeEClass.getESuperTypes().add(this.getNode());
		blockEClass.getESuperTypes().add(this.getContentNode());
		blockEClass.getESuperTypes().add(this.getAttributable());
		containerEClass.getESuperTypes().add(this.getBlock());
		headingEClass.getESuperTypes().add(this.getContainer());
		paragraphEClass.getESuperTypes().add(this.getBlock());
		fencedDivEClass.getESuperTypes().add(this.getParagraph());
		fencedDivEClass.getESuperTypes().add(this.getContainer());
		fencedCodeBlockEClass.getESuperTypes().add(this.getBlock());
		listBlockEClass.getESuperTypes().add(this.getBlock());
		orderedListEClass.getESuperTypes().add(this.getListBlock());
		bulletListEClass.getESuperTypes().add(this.getListBlock());
		definitionListEClass.getESuperTypes().add(this.getListBlock());
		listItemEClass.getESuperTypes().add(this.getBlock());
		bulletListItemEClass.getESuperTypes().add(this.getListItem());
		definitionItemEClass.getESuperTypes().add(this.getListItem());
		definitionTermEClass.getESuperTypes().add(this.getListItem());
		orderedListItemEClass.getESuperTypes().add(this.getListItem());
		taskListItemEClass.getESuperTypes().add(this.getListItem());
		linkNodeBaseEClass.getESuperTypes().add(this.getNode());
		linkNodeEClass.getESuperTypes().add(this.getLinkNodeBase());
		inlineLinkNodeEClass.getESuperTypes().add(this.getLinkNode());
		linkEClass.getESuperTypes().add(this.getInlineLinkNode());
		tableBlockEClass.getESuperTypes().add(this.getBlock());
		tableBodyEClass.getESuperTypes().add(this.getNode());
		tableCaptionEClass.getESuperTypes().add(this.getNode());
		tableCellEClass.getESuperTypes().add(this.getNode());
		tableHeadEClass.getESuperTypes().add(this.getNode());
		tableRowEClass.getESuperTypes().add(this.getNode());
		tableSeparatorEClass.getESuperTypes().add(this.getNode());
		documentEClass.getESuperTypes().add(this.getBlock());

		// Initialize classes, features, and operations; add parameters
		initEClass(nodeEClass, Node.class, "Node", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getNode_StartOffset(), theEcorePackage.getEInt(), "startOffset", null, 0, 1, Node.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getNode_StartLineNumber(), theEcorePackage.getEInt(), "startLineNumber", null, 0, 1, Node.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getNode_EndOffset(), theEcorePackage.getEInt(), "endOffset", null, 0, 1, Node.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getNode_EndLineNumber(), theEcorePackage.getEInt(), "endLineNumber", null, 0, 1, Node.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getNode_Chars(), theEcorePackage.getEString(), "chars", null, 0, 1, Node.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getNode_Content(), theEcorePackage.getEString(), "content", null, 0, 1, Node.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getNode_ContentEndOffset(), theEcorePackage.getEInt(), "contentEndOffset", null, 0, 1, Node.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getNode_Children(), this.getNode(), null, "children", null, 0, -1, Node.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(contentNodeEClass, ContentNode.class, "ContentNode", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(attributeEClass, Attribute.class, "Attribute", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getAttribute_Key(), theEcorePackage.getEString(), "key", null, 1, 1, Attribute.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAttribute_Value(), theEcorePackage.getEString(), "value", null, 0, 1, Attribute.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(attributableEClass, Attributable.class, "Attributable", IS_ABSTRACT, IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getAttributable_Attributes(), this.getAttribute(), null, "attributes", null, 0, -1, Attributable.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAttributable_AttributesStartOffset(), theEcorePackage.getEInt(), "attributesStartOffset", null, 0, 1, Attributable.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getAttributable_AttributesEndOffset(), theEcorePackage.getEInt(), "attributesEndOffset", null, 0, 1, Attributable.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(blockEClass, Block.class, "Block", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(containerEClass, org.nasdanika.sdk.runtime.models.markdown.Container.class, "Container", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getContainer_Text(), theEcorePackage.getEString(), "text", null, 0, 1, org.nasdanika.sdk.runtime.models.markdown.Container.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(headingEClass, Heading.class, "Heading", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getHeading_Level(), this.getHeadingLevel(), "level", "H1", 1, 1, Heading.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(paragraphEClass, Paragraph.class, "Paragraph", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(fencedDivEClass, FencedDiv.class, "FencedDiv", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getFencedDiv_Level(), theEcorePackage.getEInt(), "level", null, 0, 1, FencedDiv.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFencedDiv_ClosingStartOffset(), theEcorePackage.getEInt(), "closingStartOffset", null, 0, 1, FencedDiv.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFencedDiv_ClosingStartLineNumber(), theEcorePackage.getEInt(), "closingStartLineNumber", null, 0, 1, FencedDiv.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFencedDiv_ClosingEndOffset(), theEcorePackage.getEInt(), "closingEndOffset", null, 0, 1, FencedDiv.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFencedDiv_ClosingEndLineNumber(), theEcorePackage.getEInt(), "closingEndLineNumber", null, 0, 1, FencedDiv.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(fencedCodeBlockEClass, FencedCodeBlock.class, "FencedCodeBlock", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getFencedCodeBlock_Info(), theEcorePackage.getEString(), "info", null, 0, 1, FencedCodeBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFencedCodeBlock_ClosingFence(), theEcorePackage.getEString(), "closingFence", null, 0, 1, FencedCodeBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFencedCodeBlock_ClosingMarker(), theEcorePackage.getEString(), "closingMarker", null, 0, 1, FencedCodeBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFencedCodeBlock_FenceIndent(), theEcorePackage.getEInt(), "fenceIndent", null, 0, 1, FencedCodeBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFencedCodeBlock_FenceLength(), theEcorePackage.getEInt(), "fenceLength", null, 0, 1, FencedCodeBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFencedCodeBlock_OpeningFence(), theEcorePackage.getEString(), "openingFence", null, 0, 1, FencedCodeBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFencedCodeBlock_OpeningMarker(), theEcorePackage.getEString(), "openingMarker", null, 0, 1, FencedCodeBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(listBlockEClass, ListBlock.class, "ListBlock", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getListBlock_Tight(), theEcorePackage.getEBoolean(), "tight", null, 0, 1, ListBlock.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(orderedListEClass, OrderedList.class, "OrderedList", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getOrderedList_StartNumber(), theEcorePackage.getEInt(), "startNumber", null, 0, 1, OrderedList.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getOrderedList_Delimiter(), theEcorePackage.getEString(), "delimiter", null, 0, 1, OrderedList.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(bulletListEClass, BulletList.class, "BulletList", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getBulletList_OpeningMarker(), theEcorePackage.getEString(), "openingMarker", null, 0, 1, BulletList.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(definitionListEClass, DefinitionList.class, "DefinitionList", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(listItemEClass, ListItem.class, "ListItem", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(bulletListItemEClass, BulletListItem.class, "BulletListItem", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(definitionItemEClass, DefinitionItem.class, "DefinitionItem", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(definitionTermEClass, DefinitionTerm.class, "DefinitionTerm", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(orderedListItemEClass, OrderedListItem.class, "OrderedListItem", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(taskListItemEClass, TaskListItem.class, "TaskListItem", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(linkNodeBaseEClass, LinkNodeBase.class, "LinkNodeBase", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getLinkNodeBase_AnchorMarker(), theEcorePackage.getEString(), "anchorMarker", null, 0, 1, LinkNodeBase.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLinkNodeBase_AnchorRef(), theEcorePackage.getEString(), "anchorRef", null, 0, 1, LinkNodeBase.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLinkNodeBase_PageRef(), theEcorePackage.getEString(), "pageRef", null, 0, 1, LinkNodeBase.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLinkNodeBase_Title(), theEcorePackage.getEString(), "title", null, 0, 1, LinkNodeBase.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLinkNodeBase_TitleClosingMarker(), theEcorePackage.getEString(), "titleClosingMarker", null, 0, 1, LinkNodeBase.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLinkNodeBase_TitleOpeningMarker(), theEcorePackage.getEString(), "titleOpeningMarker", null, 0, 1, LinkNodeBase.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLinkNodeBase_Url(), theEcorePackage.getEString(), "url", null, 0, 1, LinkNodeBase.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLinkNodeBase_UrlClosingMarker(), theEcorePackage.getEString(), "urlClosingMarker", null, 0, 1, LinkNodeBase.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLinkNodeBase_UrlOpeningMarker(), theEcorePackage.getEString(), "urlOpeningMarker", null, 0, 1, LinkNodeBase.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(linkNodeEClass, LinkNode.class, "LinkNode", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(inlineLinkNodeEClass, InlineLinkNode.class, "InlineLinkNode", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getInlineLinkNode_LinkClosingMarker(), theEcorePackage.getEString(), "linkClosingMarker", null, 0, 1, InlineLinkNode.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getInlineLinkNode_LinkOpeningMarker(), theEcorePackage.getEString(), "linkOpeningMarker", null, 0, 1, InlineLinkNode.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getInlineLinkNode_Text(), theEcorePackage.getEString(), "text", null, 0, 1, InlineLinkNode.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getInlineLinkNode_TextClosingMarker(), theEcorePackage.getEString(), "textClosingMarker", null, 0, 1, InlineLinkNode.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getInlineLinkNode_TextOpeningMarker(), theEcorePackage.getEString(), "textOpeningMarker", null, 0, 1, InlineLinkNode.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(linkEClass, Link.class, "Link", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(tableBlockEClass, TableBlock.class, "TableBlock", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(tableBodyEClass, TableBody.class, "TableBody", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(tableCaptionEClass, TableCaption.class, "TableCaption", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTableCaption_OpeningMarker(), theEcorePackage.getEString(), "openingMarker", null, 0, 1, TableCaption.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTableCaption_Text(), theEcorePackage.getEString(), "text", null, 0, 1, TableCaption.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTableCaption_ClosingMarker(), theEcorePackage.getEString(), "closingMarker", null, 0, 1, TableCaption.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(tableCellEClass, TableCell.class, "TableCell", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTableCell_OpeningMarker(), theEcorePackage.getEString(), "openingMarker", null, 0, 1, TableCell.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTableCell_Text(), theEcorePackage.getEString(), "text", null, 0, 1, TableCell.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTableCell_ClosingMarker(), theEcorePackage.getEString(), "closingMarker", null, 0, 1, TableCell.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTableCell_Alignment(), this.getTableCellAlignment(), "alignment", null, 0, 1, TableCell.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(tableHeadEClass, TableHead.class, "TableHead", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(tableRowEClass, TableRow.class, "TableRow", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(tableSeparatorEClass, TableSeparator.class, "TableSeparator", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(documentEClass, Document.class, "Document", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getDocument_SourceUri(), theEcorePackage.getEString(), "sourceUri", null, 0, 1, Document.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(headingLevelEEnum, HeadingLevel.class, "HeadingLevel");
		addEEnumLiteral(headingLevelEEnum, HeadingLevel.H1);
		addEEnumLiteral(headingLevelEEnum, HeadingLevel.H2);
		addEEnumLiteral(headingLevelEEnum, HeadingLevel.H3);
		addEEnumLiteral(headingLevelEEnum, HeadingLevel.H4);
		addEEnumLiteral(headingLevelEEnum, HeadingLevel.H5);
		addEEnumLiteral(headingLevelEEnum, HeadingLevel.H6);

		initEEnum(tableCellAlignmentEEnum, TableCellAlignment.class, "TableCellAlignment");
		addEEnumLiteral(tableCellAlignmentEEnum, TableCellAlignment.LEFT);
		addEEnumLiteral(tableCellAlignmentEEnum, TableCellAlignment.CENTER);
		addEEnumLiteral(tableCellAlignmentEEnum, TableCellAlignment.RIGHT);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/GenModel
		createGenModelAnnotations();
		// http://www.eclipse.org/emf/2011/Xcore
		createXcoreAnnotations();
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
			   "modelDirectory", "/org.nasdanika.sdk.runtime.models.markdown/src-gen",
			   "featureDelegation", "Dynamic",
			   "rootExtendsClass", "org.eclipse.emf.internal.cdo.CDOObjectImpl",
			   "complianceLevel", "25",
			   "suppressGenModelAnnotations", "false",
			   "copyrightFields", "false",
			   "operationReflection", "true",
			   "importOrganizing", "true",
			   "basePackage", "org.nasdanika.sdk.runtime.models"
		   });
		addAnnotation
		  (getNode_Content(),
		   source,
		   new String[] {
			   "documentation", "*\nComputed as a text between this node start and the next sibling start or parent end."
		   });
		addAnnotation
		  (getNode_ContentEndOffset(),
		   source,
		   new String[] {
			   "documentation", "*\nComputed as the next sibling start offset or parent end offset"
		   });
		addAnnotation
		  (headingLevelEEnum,
		   source,
		   new String[] {
			   "documentation", "*\nHeading levels 1\u20136, matching ATX / Setext heading syntax."
		   });
		addAnnotation
		  (attributeEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA single key/value pair produced by { attr=\"value\" }, { #id }, { .class }.\nInstances are owned by any MAttributable node."
		   });
		addAnnotation
		  (getAttribute_Key(),
		   source,
		   new String[] {
			   "documentation", "*\nAttribute name as written \u2014 e.g. \"id\", \"class\", \"lang\", \"data-foo\"."
		   });
		addAnnotation
		  (getAttribute_Value(),
		   source,
		   new String[] {
			   "documentation", "*\nRaw attribute value string (may be empty for bare class/id short-hands)."
		   });
		addAnnotation
		  (attributableEClass,
		   source,
		   new String[] {
			   "documentation", "*\nMixin interface \u2014 any node that can carry Flexmark attribute blocks."
		   });
		addAnnotation
		  (getAttributable_Attributes(),
		   source,
		   new String[] {
			   "documentation", "*\nAll attributes parsed from the { ... } block that follows this node."
		   });
		addAnnotation
		  (blockEClass,
		   source,
		   new String[] {
			   "documentation", "*\nBase class for all block-level elements.\nEvery block may carry Flexmark attributes."
		   });
		addAnnotation
		  (containerEClass,
		   source,
		   new String[] {
			   "documentation", "*\nBase class for headings and fenced divs which are used to create a hierarchy of model elements."
		   });
		addAnnotation
		  (headingEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA heading (# \u2026 ######)."
		   });
		addAnnotation
		  (paragraphEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA paragraph \u2014 one or more lines of inline content."
		   });
		addAnnotation
		  (fencedDivEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA line starting with 3 or more colons, and what is between it and the closing line, which has colons only.\nA div without a closing line has nothing in it, and the position of its closing line is 0."
		   });
		addAnnotation
		  (getFencedDiv_Level(),
		   source,
		   new String[] {
			   "documentation", "*\nNumber of colons minus 2. E.g. 1 for :::, 2 for ::::"
		   });
		addAnnotation
		  (fencedCodeBlockEClass,
		   source,
		   new String[] {
			   "documentation", "*\nA fenced or indented code block."
		   });
		addAnnotation
		  (documentEClass,
		   source,
		   new String[] {
			   "documentation", "*\nRoot of the Markdown AST.  Corresponds to a single parsed file or string."
		   });
		addAnnotation
		  (getDocument_SourceUri(),
		   source,
		   new String[] {
			   "documentation", "*\nOptional: source file path stored for traceability."
		   });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2011/Xcore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createXcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2011/Xcore";
		addAnnotation
		  (this,
		   source,
		   new String[] {
			   "Ecore", "http://www.eclipse.org/emf/2002/Ecore",
			   "GenModel", "http://www.eclipse.org/emf/2002/GenModel",
			   "Nasdanika", "urn:org.nasdanika"
		   });
	}

} //MarkdownPackageImpl
