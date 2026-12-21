package org.nasdanika.sdk.runtime.models.markdown.util;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.stream.IntStream;

import org.nasdanika.sdk.runtime.models.markdown.Attributable;
import org.nasdanika.sdk.runtime.models.markdown.Block;
import org.nasdanika.sdk.runtime.models.markdown.FencedDiv;
import org.nasdanika.sdk.runtime.models.markdown.ListItem;
import org.nasdanika.sdk.runtime.models.markdown.MarkdownFactory;
import org.nasdanika.sdk.runtime.models.markdown.TableCellAlignment;
import org.nasdanika.sdk.runtime.models.markdown.util.FencedDivExtension.Fence;

import com.vladsch.flexmark.ast.BulletList;
import com.vladsch.flexmark.ast.BulletListItem;
import com.vladsch.flexmark.ast.FencedCodeBlock;
import com.vladsch.flexmark.ast.Heading;
import com.vladsch.flexmark.ast.InlineLinkNode;
import com.vladsch.flexmark.ast.Link;
import com.vladsch.flexmark.ast.LinkNode;
import com.vladsch.flexmark.ast.LinkNodeBase;
import com.vladsch.flexmark.ast.OrderedList;
import com.vladsch.flexmark.ast.OrderedListItem;
import com.vladsch.flexmark.ast.Paragraph;
import com.vladsch.flexmark.ext.attributes.AttributeNode;
import com.vladsch.flexmark.ext.attributes.AttributesNode;
import com.vladsch.flexmark.ext.definition.DefinitionItem;
import com.vladsch.flexmark.ext.definition.DefinitionList;
import com.vladsch.flexmark.ext.definition.DefinitionTerm;
import com.vladsch.flexmark.ext.gfm.tasklist.TaskListItem;
import com.vladsch.flexmark.ext.tables.TableBlock;
import com.vladsch.flexmark.ext.tables.TableBody;
import com.vladsch.flexmark.ext.tables.TableCaption;
import com.vladsch.flexmark.ext.tables.TableCell;
import com.vladsch.flexmark.ext.tables.TableCell.Alignment;
import com.vladsch.flexmark.ext.tables.TableHead;
import com.vladsch.flexmark.ext.tables.TableRow;
import com.vladsch.flexmark.ext.tables.TableSeparator;
import com.vladsch.flexmark.util.ast.ContentNode;
import com.vladsch.flexmark.util.ast.Document;
import com.vladsch.flexmark.util.ast.Node;
import com.vladsch.flexmark.util.ast.NodeVisitor;
import com.vladsch.flexmark.util.ast.VisitHandler;

/**
 * Makes the model of a document from the tree of Flexmark. The tree is to be parsed with
 * {@link FencedDivExtension} for the document to have fenced divs.
 *
 * <p>
 * Positions are in the text that the parsed one is based on. If the start of a text is cut off with
 * {@code subSequence()} before it is parsed, the text that was cut off is in the content of the document,
 * and positions and line numbers account for it.
 */
public class MarkdownVisitor {
	
    private final org.nasdanika.sdk.runtime.models.markdown.Document root;          // your Ecore root
    
    private Map<Node, org.nasdanika.sdk.runtime.models.markdown.Node> nodeMap = new IdentityHashMap<>();  // to keep track of created Ecore nodes for each visited AST node
    
    /**
     * Where the next block goes, by the AST node it is in: the document or an item of a list. In each of
     * them it is the last heading or the innermost open fenced div, if there are any.
     */
    private final Map<Node, Block> containers = new IdentityHashMap<>();
    
    /**
     * Closing lines of fenced divs to the opening ones. An opening line that is not here is not closed.
     */
    private final Map<Fence, Fence> closingToOpening = new IdentityHashMap<>();
    
    /**
     * Offsets at which lines start.
     */
    private int[] lineStarts;

    public MarkdownVisitor(org.nasdanika.sdk.runtime.models.markdown.Document root) {
        this.root = root;
    }

    // ── visitor wiring ────────────────────────────────────────────────────────
    private final NodeVisitor visitor = new NodeVisitor(
        new VisitHandler<>(Heading.class, this::visitHeading),
        new VisitHandler<>(Paragraph.class, this::visitParagraph),
        new VisitHandler<>(Fence.class, this::visitFence),
        
        // Lists
        new VisitHandler<>(OrderedList.class, this::visitOrderedList),
        new VisitHandler<>(BulletList.class, this::visitBulletList),
        new VisitHandler<>(DefinitionList.class, this::visitDefinitionList),
        new VisitHandler<>(BulletListItem.class, this::visitBulletListItem),
        new VisitHandler<>(DefinitionItem.class, this::visitDefinitionItem),
        new VisitHandler<>(DefinitionTerm.class, this::visitDefinitionTerm),
        new VisitHandler<>(OrderedListItem.class, this::visitOrderedListItem),
        new VisitHandler<>(TaskListItem.class, this::visitTaskListItem),
        
        // Tables
        new VisitHandler<>(TableBlock.class, this::visitTableBlock),
        new VisitHandler<>(TableHead.class, this::visitTableHead),
        new VisitHandler<>(TableSeparator.class, this::visitTableSeparator),
        new VisitHandler<>(TableBody.class, this::visitTableBody),
        new VisitHandler<>(TableRow.class, this::visitTableRow),
        new VisitHandler<>(TableCell.class, this::visitTableCell),
        new VisitHandler<>(TableCaption.class, this::visitTableCaption),
        
        new VisitHandler<>(Link.class, this::visitLink),
        
        new VisitHandler<>(FencedCodeBlock.class, this::visitCode),
        new VisitHandler<>(AttributesNode.class, this::visitAttributes)
    );

    public void visit(Document document) {
    	String text = document.getChars().getBaseSequence().toString();
    	lineStarts = lineStarts(text);
    	root.setEndOffset(text.length());
    	root.setEndLineNumber(endLineNumber(text.length()));
    	root.setChars(text);
    	
    	containers.put(document, root);
    	matchFences(document);
        visitor.visit(document);
        root.setContentEndOffset(root.getEndOffset());
        root.setContent(root.getChars());
        setChildrenContent(root.getChars(), root);        
    }
    
//    private int getInnerEndOffset(org.nasdanika.sdk.runtime.models.markdown.Node node) {
//    	return node instanceof FencedDiv fencedDiv && fencedDiv.getClosingStartOffset() > 0 ? fencedDiv.getClosingStartOffset() : node.getEndOffset();
//	}
//    
//    private int getOuterEndOffset(org.nasdanika.sdk.runtime.models.markdown.Node node) {
//    	return node instanceof FencedDiv fencedDiv && fencedDiv.getClosingEndOffset() > 0 ? fencedDiv.getClosingEndOffset() : node.getEndOffset();
//	}
    
    private void setChildrenContent(String docContent, org.nasdanika.sdk.runtime.models.markdown.Node node) {		
		if (node instanceof FencedDiv fencedDiv && fencedDiv.getClosingStartOffset() > 0) {
			fencedDiv.setContent(docContent.substring(fencedDiv.getStartOffset(), fencedDiv.getClosingStartOffset()));
			fencedDiv.setContentEndOffset(fencedDiv.getClosingStartOffset());
		}
		
    	org.nasdanika.sdk.runtime.models.markdown.Node childNode = null;
    	for (org.nasdanika.sdk.runtime.models.markdown.Node cn: node.getChildren()) {
    		if (childNode != null) {
    			childNode.setContent(docContent.substring(childNode.getStartOffset(), cn.getStartOffset()));
    			childNode.setContentEndOffset(cn.getStartOffset());
			}
    		childNode = cn;
		}
		if (childNode != null) {
			childNode.setContent(docContent.substring(childNode.getStartOffset(), node.getContentEndOffset()));
			childNode.setContentEndOffset(node.getContentEndOffset());
		}    	
		
		// Second pass with content end offsets set
    	for (org.nasdanika.sdk.runtime.models.markdown.Node cn: node.getChildren()) {
    		setChildrenContent(docContent, cn);    		
		}		
    }    
    
    private void populateNode(Node node, org.nasdanika.sdk.runtime.models.markdown.Node ecoreNode) {
    	ecoreNode.setStartOffset(node.getStartOffset());
    	ecoreNode.setStartLineNumber(lineNumber(node.getStartOffset()));
    	
    	ecoreNode.setEndOffset(node.getEndOffset());
    	ecoreNode.setEndLineNumber(endLineNumber(node.getEndOffset()));
    	
    	ecoreNode.setChars(node.getChars().toString());
	}
    
    private static int[] lineStarts(String text) {
    	return IntStream.concat(
    			IntStream.of(0),
    			IntStream.rangeClosed(1, text.length()).filter(offset -> {
    				char previous = text.charAt(offset - 1);
    				boolean isCrLf = previous == '\r' && offset < text.length() && text.charAt(offset) == '\n';
    				return previous == '\n' || previous == '\r' && !isCrLf;
    			})).toArray();
    }
    
    private int lineNumber(int offset) {
    	int index = Arrays.binarySearch(lineStarts, offset);
    	return index < 0 ? -index - 2 : index;
    }
    
    /**
     * The line of the last character before the end offset, which is not a part of the element.
     */
    private int endLineNumber(int endOffset) {
    	return lineNumber(Math.max(0, endOffset - 1));
    }
    
    private void populateContentNode(ContentNode node, org.nasdanika.sdk.runtime.models.markdown.ContentNode ecoreNode) {
    	populateNode(node, ecoreNode);
	}

    // ── handler implementations ───────────────────────────────────────────────

    private void visitHeading(Heading node) {
    	org.nasdanika.sdk.runtime.models.markdown.Heading heading = getFactory().createHeading();
    	populateContentNode(node, heading);
        int nodeLevel = node.getLevel();
		heading.setLevel(org.nasdanika.sdk.runtime.models.markdown.HeadingLevel.get(nodeLevel));
        heading.setText(node.getText().toString());
        Node scope = scope(node);
        Block container = containers.get(scope);
        while (container instanceof org.nasdanika.sdk.runtime.models.markdown.Heading currentHeading
				&& currentHeading.getLevel().getValue() >= heading.getLevel().getValue()) {
			container = (Block) container.eContainer();
		}
        container.getChildren().add(heading);
        nodeMap.put(node, heading);
        containers.put(scope, heading); 

        visitor.visitChildren(node);   // recurse so AttributesNode is caught
    }

	protected MarkdownFactory getFactory() {
		return MarkdownFactory.eINSTANCE;
	}
	
	/**
	 * Finds what closes each fenced div among the blocks of a node, and of the nodes in it. A closing line
	 * closes the innermost open div with as many colons as the line has, or fewer. Divs inside of it that
	 * are still open are not closed.
	 */
	private void matchFences(Node parent) {
		Deque<Fence> open = new ArrayDeque<>();
		for (Node child : parent.getChildren()) {
			if (!(child instanceof Fence fence)) {
				matchFences(child);
			} else if (!fence.isClosing()) {
				open.push(fence);
			} else if (open.stream().anyMatch(opening -> opening.getColons() <= fence.getColons())) {
				Fence opening = open.pop();
				while (opening.getColons() > fence.getColons()) {
					opening = open.pop();
				}
				closingToOpening.put(fence, opening);
			}
		}
	}

    private void visitParagraph(Paragraph node) {    	
    	org.nasdanika.sdk.runtime.models.markdown.Paragraph para = getFactory().createParagraph();
    	populateContentNode(node, para);
//      getLineIndent(int)
//      getLineIndents()
//      getSegments()
//      hasTableSeparator()
//      isTrailingBlankLine()
    	
    	addToParent(node, para);
        visitor.visitChildren(node);
    }
    
    /**
     * A div that is closed contains what is up to the closing line. One that is not closed has nothing in
     * it, as has a closing line with nothing to close, and what is after them is where it would be without them.
     */
    private void visitFence(Fence node) {
    	Fence opening = closingToOpening.get(node);
    	if (opening != null) {
    		FencedDiv openingFencedDiv = (FencedDiv) nodeMap.get(opening);
			openingFencedDiv.setClosingStartLineNumber(lineNumber(node.getStartOffset()));
			openingFencedDiv.setClosingStartOffset(node.getStartOffset());
			openingFencedDiv.setClosingEndLineNumber(endLineNumber(node.getEndOffset()));
			openingFencedDiv.setClosingEndOffset(node.getEndOffset());
			containers.put(scope(node), (Block) openingFencedDiv.eContainer());
			return;
    	}
    	
    	FencedDiv fencedDiv = getFactory().createFencedDiv();
    	populateNode(node, fencedDiv);
    	fencedDiv.setLevel(node.getColons() - 2);
    	fencedDiv.setText(node.getText().toString());
    	addToParent(node, fencedDiv);
    	if (closingToOpening.containsValue(node)) {
    		containers.put(scope(node), fencedDiv);
    	}
    	visitor.visitChildren(node);
    }
    
//    private void visitNode(Node node) {    	
//    	System.out.println("Visiting node: " + node.getClass().getSimpleName() + "@" + node.getStartLineNumber() + " with text: " + node.getChars());
//    	visitor.visitChildren(node);    	
//    }
    
    /**
     * @return The document or the item of a list that a node is in
     */
    private Node scope(Node node) {
    	Node scope = node.getParent();
    	while (!containers.containsKey(scope)) {
    		scope = scope.getParent();
    	}
    	return scope;
    }
    
    private void addToParent(Node node, org.nasdanika.sdk.runtime.models.markdown.Node ecoreNode) {
    	Node parent = node.getParent();
    	while (!containers.containsKey(parent) && !nodeMap.containsKey(parent)) {
    		parent = parent.getParent();
    	}
    	org.nasdanika.sdk.runtime.models.markdown.Node ecoreParent = containers.containsKey(parent) ? containers.get(parent) : nodeMap.get(parent);
    	ecoreParent.getChildren().add(ecoreNode);
		nodeMap.put(node, ecoreNode);
		if (ecoreNode instanceof ListItem listItem) {
			containers.put(node, listItem);
		}
	}
    
    // Lists
    private void visitOrderedList(OrderedList node) {
    	org.nasdanika.sdk.runtime.models.markdown.OrderedList orderedList = getFactory().createOrderedList();
    	populateContentNode(node, orderedList);
    	addToParent(node, orderedList);
    	orderedList.setTight(node.isTight());
    	orderedList.setStartNumber(node.getStartNumber());
    	orderedList.setDelimiter(String.valueOf(node.getDelimiter()));
        visitor.visitChildren(node);
    }

    private void visitBulletList(BulletList node) {
    	org.nasdanika.sdk.runtime.models.markdown.BulletList bulletList = getFactory().createBulletList();
    	populateContentNode(node, bulletList);
    	addToParent(node, bulletList);
    	bulletList.setTight(node.isTight());
    	bulletList.setOpeningMarker(String.valueOf(node.getOpeningMarker()));
        visitor.visitChildren(node);
    }

    private void visitDefinitionList(DefinitionList node) {
    	org.nasdanika.sdk.runtime.models.markdown.DefinitionList definitionList = getFactory().createDefinitionList();
    	populateContentNode(node, definitionList);
    	addToParent(node, definitionList);
    	definitionList.setTight(node.isTight());
        visitor.visitChildren(node);
    }

    private void visitBulletListItem(BulletListItem node) {
    	org.nasdanika.sdk.runtime.models.markdown.BulletListItem bulletListItem = getFactory().createBulletListItem();
    	populateContentNode(node, bulletListItem);
    	addToParent(node, bulletListItem);
        visitor.visitChildren(node);
    }

    private void visitDefinitionItem(DefinitionItem node) {
    	org.nasdanika.sdk.runtime.models.markdown.DefinitionItem definitionItem = getFactory().createDefinitionItem();
    	populateContentNode(node, definitionItem);
    	addToParent(node, definitionItem);
        visitor.visitChildren(node);
    }

    private void visitDefinitionTerm(DefinitionTerm node) {
    	org.nasdanika.sdk.runtime.models.markdown.DefinitionTerm definitionTerm = getFactory().createDefinitionTerm();
    	populateContentNode(node, definitionTerm);
    	addToParent(node, definitionTerm);
        visitor.visitChildren(node);
    }

    private void visitOrderedListItem(OrderedListItem node) {
    	org.nasdanika.sdk.runtime.models.markdown.OrderedListItem orderedListItem = getFactory().createOrderedListItem();
    	populateContentNode(node, orderedListItem);
    	addToParent(node, orderedListItem);
        visitor.visitChildren(node);
    }

    private void visitTaskListItem(TaskListItem node) {
    	org.nasdanika.sdk.runtime.models.markdown.TaskListItem taskListItem = getFactory().createTaskListItem();
    	populateContentNode(node, taskListItem);
    	addToParent(node, taskListItem);
        visitor.visitChildren(node);
    }
    
    // Tables
    private void visitTableBlock(TableBlock node) {
    	org.nasdanika.sdk.runtime.models.markdown.TableBlock tableBlock = getFactory().createTableBlock();
    	populateContentNode(node, tableBlock);
    	addToParent(node, tableBlock);
        visitor.visitChildren(node);
    }

    private void visitTableHead(TableHead node) {
    	org.nasdanika.sdk.runtime.models.markdown.TableHead tableHead = getFactory().createTableHead();
    	populateNode(node, tableHead);
    	addToParent(node, tableHead);
        visitor.visitChildren(node);
    }

    private void visitTableSeparator(TableSeparator node) {
    	org.nasdanika.sdk.runtime.models.markdown.TableSeparator tableSeparator = getFactory().createTableSeparator();
    	populateNode(node, tableSeparator);
    	addToParent(node, tableSeparator);
        visitor.visitChildren(node);
    }

    private void visitTableBody(TableBody node) {
    	org.nasdanika.sdk.runtime.models.markdown.TableBody tableBody = getFactory().createTableBody();
    	populateNode(node, tableBody);
    	addToParent(node, tableBody);
        visitor.visitChildren(node);
    }

    private void visitTableRow(TableRow node) {
    	org.nasdanika.sdk.runtime.models.markdown.TableRow tableRow = getFactory().createTableRow();
    	populateNode(node, tableRow);
    	addToParent(node, tableRow);
        visitor.visitChildren(node);
    }

    private void visitTableCaption(TableCaption node) {
    	org.nasdanika.sdk.runtime.models.markdown.TableCaption tableCaption = getFactory().createTableCaption();
    	populateNode(node, tableCaption);    	
    	addToParent(node, tableCaption);
    	tableCaption.setText(node.getText().toString());
    	tableCaption.setOpeningMarker(node.getOpeningMarker().toString());
    	tableCaption.setClosingMarker(node.getClosingMarker().toString());
        visitor.visitChildren(node);
    }

    private void visitTableCell(TableCell node) {
    	org.nasdanika.sdk.runtime.models.markdown.TableCell tableCell = getFactory().createTableCell();
    	populateNode(node, tableCell);    	
    	addToParent(node, tableCell);
    	tableCell.setText(node.getText().toString());
    	tableCell.setOpeningMarker(node.getOpeningMarker().toString());
    	tableCell.setClosingMarker(node.getClosingMarker().toString());
    	Alignment alignment = node.getAlignment();
    	if (alignment != null) {
    		tableCell.setAlignment(TableCellAlignment.valueOf(alignment.name()));
    	}
        visitor.visitChildren(node);
    }
    
    private void populateLinkNodeBase(LinkNodeBase node, org.nasdanika.sdk.runtime.models.markdown.LinkNodeBase ecoreNode) {
    	populateNode(node, ecoreNode);
    	ecoreNode.setAnchorMarker(node.getAnchorMarker().toString());
    	ecoreNode.setAnchorRef(node.getAnchorRef().toString());
    	ecoreNode.setPageRef(node.getPageRef().toString());
    	ecoreNode.setTitle(node.getTitle().toString());
    	ecoreNode.setTitleClosingMarker(node.getTitleClosingMarker().toString());
    	ecoreNode.setTitleOpeningMarker(node.getTitleOpeningMarker().toString());
    	ecoreNode.setUrl(node.getUrl().toString());
    	ecoreNode.setUrlClosingMarker(node.getUrlClosingMarker().toString());
    	ecoreNode.setUrlOpeningMarker(node.getUrlOpeningMarker().toString());    	
    }    
    
    private void populateLinkNode(LinkNode node, org.nasdanika.sdk.runtime.models.markdown.LinkNode ecoreNode) {
    	populateLinkNodeBase(node, ecoreNode);    	
    }
    
    private void populateInlineLinkNode(InlineLinkNode node, org.nasdanika.sdk.runtime.models.markdown.InlineLinkNode ecoreNode) {
    	populateLinkNode(node, ecoreNode);
    	ecoreNode.setLinkOpeningMarker(node.getLinkOpeningMarker().toString());
    	ecoreNode.setLinkClosingMarker(node.getLinkClosingMarker().toString());
    	ecoreNode.setText(node.getText().toString());
    	ecoreNode.setTextOpeningMarker(node.getTextOpeningMarker().toString());
    	ecoreNode.setTextClosingMarker(node.getTextClosingMarker().toString());    	
    }

    private void visitLink(Link node) {
    	org.nasdanika.sdk.runtime.models.markdown.Link link = getFactory().createLink();
    	populateInlineLinkNode(node, link);
    	addToParent(node, link);
        visitor.visitChildren(node);
    }

    private void visitCode(FencedCodeBlock node) {
    	org.nasdanika.sdk.runtime.models.markdown.FencedCodeBlock code = getFactory().createFencedCodeBlock();
    	populateContentNode(node, code);
        code.setInfo(node.getInfo().toString());
        code.setContent(node.getContentChars().toString());
        code.setClosingFence(node.getClosingFence().toString());
        code.setClosingMarker(node.getClosingMarker().toString());
        code.setFenceIndent(node.getFenceIndent());
        code.setFenceLength(node.getFenceLength());
        code.setOpeningFence(node.getOpeningFence().toString());
        code.setOpeningMarker(node.getOpeningMarker().toString());
        
    	addToParent(node, code);

        visitor.visitChildren(node);
    }

    /**
     * Called for every { attr="value" } block.
     * The AttributesNode is a sibling of the element it annotates,
     * so currentBlock is already set when this fires.
     */
    private void visitAttributes(AttributesNode node) {
        if (nodeMap.get(node.getParent()) instanceof Attributable attributable) {
        	attributable.setAttributesStartOffset(node.getStartOffset());
        	attributable.setAttributesEndOffset(node.getEndOffset());
	        for (Node child : node.getChildren()) {
	            if (child instanceof AttributeNode attr) {
	                String key   = attr.getName().toString();
	                String value = attr.getValue().toString();
	
	                org.nasdanika.sdk.runtime.models.markdown.Attribute ecoreAttr = getFactory().createAttribute();
	                ecoreAttr.setKey(key);
	                ecoreAttr.setValue(value);
	                attributable.getAttributes().add(ecoreAttr);
	            }
	        }
        }
    }
	
}