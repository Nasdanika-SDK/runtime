package org.nasdanika.sdk.runtime.models.document.asciidoc;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import com.vladsch.flexmark.ast.AutoLink;
import com.vladsch.flexmark.ast.BlockQuote;
import com.vladsch.flexmark.ast.Code;
import com.vladsch.flexmark.ast.Emphasis;
import com.vladsch.flexmark.ast.FencedCodeBlock;
import com.vladsch.flexmark.ast.HardLineBreak;
import com.vladsch.flexmark.ast.Heading;
import com.vladsch.flexmark.ast.HtmlBlock;
import com.vladsch.flexmark.ast.HtmlCommentBlock;
import com.vladsch.flexmark.ast.HtmlEntity;
import com.vladsch.flexmark.ast.HtmlInline;
import com.vladsch.flexmark.ast.HtmlInlineComment;
import com.vladsch.flexmark.ast.Image;
import com.vladsch.flexmark.ast.ImageRef;
import com.vladsch.flexmark.ast.IndentedCodeBlock;
import com.vladsch.flexmark.ast.Link;
import com.vladsch.flexmark.ast.LinkRef;
import com.vladsch.flexmark.ast.ListBlock;
import com.vladsch.flexmark.ast.MailLink;
import com.vladsch.flexmark.ast.OrderedList;
import com.vladsch.flexmark.ast.Paragraph;
import com.vladsch.flexmark.ast.RefNode;
import com.vladsch.flexmark.ast.Reference;
import com.vladsch.flexmark.ast.SoftLineBreak;
import com.vladsch.flexmark.ast.StrongEmphasis;
import com.vladsch.flexmark.ast.Text;
import com.vladsch.flexmark.ast.ThematicBreak;
import com.vladsch.flexmark.ext.definition.DefinitionExtension;
import com.vladsch.flexmark.ext.definition.DefinitionItem;
import com.vladsch.flexmark.ext.definition.DefinitionList;
import com.vladsch.flexmark.ext.definition.DefinitionTerm;
import com.vladsch.flexmark.ext.gfm.tasklist.TaskListExtension;
import com.vladsch.flexmark.ext.gfm.tasklist.TaskListItem;
import com.vladsch.flexmark.ext.tables.TableBlock;
import com.vladsch.flexmark.ext.tables.TableCaption;
import com.vladsch.flexmark.ext.tables.TableCell;
import com.vladsch.flexmark.ext.tables.TableHead;
import com.vladsch.flexmark.ext.tables.TableRow;
import com.vladsch.flexmark.ext.tables.TablesExtension;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.ast.Document;
import com.vladsch.flexmark.util.ast.Node;
import com.vladsch.flexmark.util.ast.TextCollectingVisitor;
import com.vladsch.flexmark.util.data.MutableDataSet;
import com.vladsch.flexmark.util.sequence.Escaping;

/**
 * Converts Markdown to AsciiDoc by walking the tree of the Flexmark parser. The dialect is
 * CommonMark with tables, task lists and definition lists.
 *
 * <p>
 * What is plain text in Markdown stays plain text. A character that AsciiDoc could read as markup,
 * such as the braces of {@code {name}} or the asterisk of {@code [0..*]}, is written as a character
 * reference, in text and in code alike, so nothing in a text can become a macro, an attribute or a
 * list by accident.
 *
 * <p>
 * Text is usually a part of something larger: the documentation of a class goes under the title of
 * the class. So headings are written below a given level, as an include with {@code leveloffset}
 * would place them, and levels that a text skips are closed up, since Asciidoctor warns about them.
 *
 * <p>
 * HTML in Markdown has no counterpart in a book. A line break is converted, comments are dropped,
 * and any other tag is shown as text, which is also what the author of {@code <name>} meant.
 *
 * <p>
 * Instances are immutable and can be shared between threads. {@link #link(String, String)} can be
 * overridden to send links somewhere else.
 */
public class MarkdownToAsciiDoc {

	private static final int MAX_LEVEL = 6;

	private static final Parser PARSER = Parser.builder(new MutableDataSet()
			.set(Parser.EXTENSIONS, List.of(TablesExtension.create(), DefinitionExtension.create(), TaskListExtension.create()))
			.set(DefinitionExtension.TILDE_MARKER, false)).build();

	/** What AsciiDoc reads as something other than text when a line starts with it. */
	private static final Pattern LINE_START = Pattern.compile(
			"^(?:=|\\.|-|/|:|'''|[,|!]===|\\d+\\.\\s|[A-Za-z]\\.\\s|[IVXivx]+\\)\\s|(?:NOTE|TIP|IMPORTANT|WARNING|CAUTION):\\s)");

	private static final Pattern URL = Pattern.compile("\\bhttps?://[^\\s<>\\[\\]\"'`]+");

	/** A line of code that Asciidoctor's preprocessor would act on, in a code block too. */
	private static final Pattern DIRECTIVE = Pattern.compile("^\\\\?(?:include|ifdef|ifndef|ifeval|endif)::\\S*\\[.*\\]\\s*$");

	private static final Pattern CALLOUT = Pattern.compile("<(?:\\d+|\\.|!--(?:\\d+|\\.)--)>");

	private static final Pattern DELIMITER = Pattern.compile("(?m)^-{4,}\\s*$");

	private static final Pattern BREAK_TAG = Pattern.compile("(?i)<br\\s*/?>");

	private final int level;
	private final boolean discrete;

	/**
	 * For a document: a heading of level one is written as the document's title.
	 */
	public MarkdownToAsciiDoc() {
		this(0, false);
	}

	/**
	 * @param level The level that headings go under, as the number of equal signs in its title: 2 for
	 *        text in a section that starts with {@code ==}
	 * @param discrete true to write headings that are not sections. What follows the text then stays in
	 *        the section that the text is in, and a heading can be where a section cannot, such as in a
	 *        table cell
	 */
	public MarkdownToAsciiDoc(int level, boolean discrete) {
		if (level < 0) {
			throw new IllegalArgumentException("Negative level: " + level);
		}
		this.level = level;
		this.discrete = discrete;
	}

	/**
	 * @return AsciiDoc blocks, separated by blank lines, without a line break at the end
	 */
	public String convert(String markdown) {
		return new Conversion(false).blocks(parse(markdown).getChildren(), Scope.TOP);
	}

	/**
	 * Converts text for a place where there can be only one line, such as a title.
	 */
	public String convertInline(String markdown) {
		StringBuilder out = new StringBuilder();
		Conversion conversion = new Conversion(false);
		for (Node block: parse(markdown).getChildren()) {
			if (!out.isEmpty()) {
				out.append(' ');
			}
			conversion.inline(block, out, new Inline(true, false));
		}
		return protectLines(out.toString().strip());
	}

	/**
	 * Text for a table cell. A table in it is written as a nested one.
	 */
	String convertInCell(String markdown) {
		return new Conversion(true).blocks(parse(markdown).getChildren(), Scope.TOP);
	}

	/**
	 * @return true if the text is at most one paragraph, so it can be where blocks cannot
	 */
	static boolean isParagraph(String markdown) {
		Node first = parse(markdown).getFirstChild();
		return first == null || first instanceof Paragraph && first.getNext() == null && !(first.getFirstChild() instanceof Image && first.getFirstChild() == first.getLastChild());
	}

	private static Document parse(String markdown) {
		return PARSER.parse(markdown == null ? "" : markdown.replace("\r\n", "\n").replace('\r', '\n'));
	}

	/**
	 * Makes a link. A target that starts with {@code #} is an anchor, in this document or in the book
	 * that it is included in, and becomes a cross-reference, which Asciidoctor checks.
	 *
	 * @param target As in Markdown
	 * @param text AsciiDoc. Empty for the target to be shown
	 */
	protected String link(String target, String text) {
		if (target.length() > 1 && target.startsWith("#")) {
			return "<<" + target.substring(1) + (text.isEmpty() ? "" : "," + text) + ">>";
		}
		return "link:++" + target.replace(" ", "%20").replace("+", "%2B") + "++[" + text + "]";
	}

	/**
	 * @return AsciiDoc that shows a text exactly as it is, on one line or on several
	 */
	static String plain(String text) {
		return protectLines(escape(text.replace("\r\n", "\n").replace('\r', '\n'), false, false));
	}

	static String image(String target, String title, String alternativeText) {
		return (title == null || title.isBlank() ? "" : "." + plain(title.strip()) + "\n")
				+ "image::" + target.replace(" ", "%20") + "[\"" + (alternativeText == null ? "" : escape(alternativeText.strip(), true, true)) + "\"]";
	}

	static String listing(String language, String code) {
		String text = code.replace("\r\n", "\n").replace('\r', '\n').stripTrailing();
		int length = DELIMITER.matcher(text).results().mapToInt(match -> match.group().strip().length() + 1).max().orElse(4);
		String delimiter = "-".repeat(Math.max(4, length));
		List<String> style = new ArrayList<>();
		if (language != null && !language.isBlank()) {
			style.add("source," + language.strip());
		}
		if (CALLOUT.matcher(text).find()) {
			style.add("subs=-callouts");
		}
		return (style.isEmpty() ? "" : "[" + String.join(",", style) + "]\n") + delimiter + "\n"
				+ text.lines().map(line -> DIRECTIVE.matcher(line).matches() ? "\\" + line : line).collect(Collectors.joining("\n"))
				+ "\n" + delimiter;
	}

	/**
	 * Escapes the content of a table cell, once everything in it is written.
	 *
	 * @param separator What starts a cell in the table
	 */
	static String cell(String content, char separator) {
		return content.replace(String.valueOf(separator), "\\" + separator);
	}

	// Text

	/**
	 * Where a run of text is.
	 *
	 * @param oneLine Line breaks are written as spaces
	 * @param link In the text of a link
	 */
	private record Inline(boolean oneLine, boolean link) { }

	private static String reference(char ch) {
		return "&#" + (int) ch + ";";
	}

	/**
	 * @param code true for code, where typographic replacements are not wanted either
	 * @param attributes true for text in the brackets of a macro, where an equal sign makes an attribute
	 */
	private static String escape(String text, boolean code, boolean attributes) {
		StringBuilder out = new StringBuilder(text.length() + 16);
		for (int i = 0; i < text.length(); ++i) {
			char ch = text.charAt(i);
			char previous = i == 0 ? 0 : text.charAt(i - 1);
			char next = i == text.length() - 1 ? 0 : text.charAt(i + 1);
			boolean markup = switch (ch) {
				case '*', '_', '`', '#', '+', '^', '~', '{', '}', '[', ']', '\\' -> true;
				// Next to code or another kind of text, a quote makes typographic quotes
				case '"', '\'' -> code || previous == 0 || next == 0;
				case '=' -> attributes;
				case '-' -> previous == '-';
				case '.' -> text.startsWith("...", i);
				case '(' -> next == '(' || text.startsWith("(C)", i) || text.startsWith("(R)", i) || text.startsWith("(TM)", i);
				case ':' -> previous == ':' || text.startsWith("://", i);
				case ';' -> previous == ';';
				case '$' -> next == '$';
				case '@' -> Character.isLetterOrDigit(previous) && Character.isLetterOrDigit(next);
				default -> false;
			};
			if (markup) {
				out.append(reference(ch));
			} else {
				switch (ch) {
					case '&' -> out.append("&amp;");
					// Not &lt; and &gt;, which Asciidoctor restores before it looks for cross-references
					case '<', '>' -> out.append(reference(ch));
					default -> out.append(ch);
				}
			}
		}
		return out.toString();
	}

	/**
	 * Keeps the start of a line from being read as a list, a title, a comment or a delimiter. Also takes
	 * indentation off, which would make a literal block.
	 */
	private static String protectLines(String text) {
		return text.lines().map(line -> {
			String stripped = line.stripLeading();
			return LINE_START.matcher(stripped).find() ? reference(stripped.charAt(0)) + stripped.substring(1) : stripped;
		}).collect(Collectors.joining("\n"));
	}

	// Blocks

	/**
	 * How deep a block is in lists and quotes: in AsciiDoc the marker of an item and the delimiter of a
	 * quote say so.
	 */
	private record Scope(int bullets, int numbers, int terms, int quotes) {

		static final Scope TOP = new Scope(0, 0, 0, 0);

		Scope bullet() {
			return new Scope(bullets + 1, numbers, terms, quotes);
		}

		Scope number() {
			return new Scope(bullets, numbers + 1, terms, quotes);
		}

		Scope term() {
			return new Scope(bullets, numbers, terms + 1, quotes);
		}

		/** Inside delimiters lists start over. */
		Scope quote() {
			return new Scope(0, 0, 0, quotes + 1);
		}

	}

	private static boolean isList(Node node) {
		return node instanceof ListBlock; // Of definitions too
	}

	/**
	 * @return How many lists are still open at the end of a node
	 */
	private static int openLists(Node node) {
		if (node == null || !isList(node)) {
			return 0;
		}
		Node item = node.getLastChild();
		return 1 + (item == null ? 0 : openLists(item.getLastChild()));
	}

	/**
	 * One text being converted.
	 */
	private class Conversion {

		private record Outline(int from, int to) { }

		private final boolean inCell;
		private final Deque<Outline> outline = new ArrayDeque<>();

		Conversion(boolean inCell) {
			this.inCell = inCell;
		}

		String blocks(Iterable<Node> nodes, Scope scope) {
			StringBuilder out = new StringBuilder();
			Node previous = null;
			for (Node node: nodes) {
				String block = block(node, scope);
				if (block.isBlank()) {
					continue;
				}
				if (previous != null) {
					out.append("\n\n");
					if (isList(previous) && isList(node)) {
						out.append("//-\n\n"); // Otherwise the second list continues the first one
					}
				}
				out.append(block);
				previous = node;
			}
			return out.toString();
		}

		private String block(Node node, Scope scope) {
			return switch (node) {
				case Heading heading -> heading(heading);
				case Paragraph paragraph -> paragraph(paragraph);
				case OrderedList list -> numbered(list, scope);
				case DefinitionList list -> definitions(list, scope);
				case ListBlock list -> items(list, "*".repeat(scope.bullets() + 1), scope.bullet());
				case BlockQuote quote -> {
					String delimiter = "_".repeat(4 + scope.quotes());
					yield delimiter + "\n" + blocks(quote.getChildren(), scope.quote()) + "\n" + delimiter;
				}
				case FencedCodeBlock code -> listing(code.getInfo().unescape().strip().split("[\\s{,]", 2)[0], code.getContentChars().toString());
				case IndentedCodeBlock code -> listing(null, code.getContentChars().trimTailBlankLines().toString());
				case ThematicBreak rule -> "'''";
				case TableBlock table -> table(table);
				case HtmlCommentBlock comment -> "";
				case HtmlBlock html -> plain(html.getChars().toString().strip());
				case Reference reference -> "";
				default -> plain(node.getChars().toString().strip());
			};
		}

		private String heading(Heading heading) {
			while (!outline.isEmpty() && outline.peek().from() >= heading.getLevel()) {
				outline.pop();
			}
			int to = Math.min(MAX_LEVEL, (outline.isEmpty() ? level : outline.peek().to()) + 1);
			outline.push(new Outline(heading.getLevel(), to));
			StringBuilder title = new StringBuilder();
			inline(heading, title, new Inline(true, false));
			if (title.isEmpty()) {
				return "";
			}
			return (discrete ? "[discrete]\n" : "") + "=".repeat(to) + " " + title.toString().strip();
		}

		private String paragraph(Paragraph paragraph) {
			if (paragraph.getFirstChild() instanceof Image image && image == paragraph.getLastChild()) {
				return MarkdownToAsciiDoc.image(image.getUrl().unescape(), image.getTitle().unescape(), alternativeText(image));
			}
			StringBuilder out = new StringBuilder();
			inline(paragraph, out, new Inline(false, false));
			return protectLines(out.toString().strip());
		}

		private String numbered(OrderedList list, Scope scope) {
			return (list.getStartNumber() == 1 ? "" : "[start=" + list.getStartNumber() + "]\n") + items(list, ".".repeat(scope.numbers() + 1), scope.number());
		}

		private String items(ListBlock list, String marker, Scope scope) {
			List<String> items = new ArrayList<>();
			for (Node item: list.getChildren()) {
				String check = item instanceof TaskListItem task ? task.isItemDoneMarker() ? "[x] " : "[ ] " : "";
				items.add(marker + " " + check + item(item, scope));
			}
			return String.join("\n", items);
		}

		private String definitions(DefinitionList list, Scope scope) {
			String marker = ":".repeat(scope.terms() + 2);
			StringBuilder out = new StringBuilder();
			boolean defined = false;
			for (Node child: list.getChildren()) {
				if (child instanceof DefinitionTerm) {
					StringBuilder term = new StringBuilder();
					inline(child, term, new Inline(true, false));
					out.append(out.isEmpty() ? "" : "\n").append(protectLines(term.toString().strip())).append(marker);
					defined = false;
				} else if (child instanceof DefinitionItem) {
					// A term has one definition in AsciiDoc: more of them are its blocks
					out.append(defined ? "\n+\n" : " ").append(item(child, scope.term()));
					defined = true;
				}
			}
			return out.toString();
		}

		/**
		 * The content of an item, from its marker on. Blocks after the first paragraph are attached to the
		 * item with a line that has a plus sign, and with a blank line before it for each list that was
		 * open and has to be left first.
		 */
		private String item(Node item, Scope scope) {
			StringBuilder out = new StringBuilder();
			Node previous = null;
			for (Node child: item.getChildren()) {
				String block = block(child, scope);
				if (block.isBlank()) {
					continue;
				}
				if (previous == null) {
					if (child instanceof Paragraph && !block.startsWith("image::") && !block.startsWith(".")) {
						out.append(block);
						previous = child;
						continue;
					}
					out.append("{empty}");
				}
				if (isList(child) && !isList(previous)) {
					out.append("\n").append(block);
				} else {
					out.append("\n".repeat(openLists(previous) + 1)).append("+\n").append(isList(child) ? "--\n" + block + "\n--" : block);
				}
				previous = child;
			}
			return out.isEmpty() ? "{empty}" : out.toString();
		}

		private String table(TableBlock table) {
			char separator = inCell ? '!' : '|';
			List<String> rows = new ArrayList<>();
			List<String> columns = new ArrayList<>();
			String caption = "";
			boolean header = false;
			for (Node part: table.getChildren()) {
				if (part instanceof TableCaption) {
					StringBuilder title = new StringBuilder();
					inline(part, title, new Inline(true, false));
					caption = "." + protectLines(title.toString().strip()) + "\n";
				}
				for (Node row: part.getChildren()) {
					if (!(row instanceof TableRow) || part instanceof com.vladsch.flexmark.ext.tables.TableSeparator) {
						continue;
					}
					List<String> cells = new ArrayList<>();
					int column = 0;
					for (Node child: row.getChildren()) {
						if (child instanceof TableCell cell) {
							StringBuilder content = new StringBuilder();
							inline(cell, content, new Inline(true, false));
							cells.add((cell.getSpan() > 1 ? cell.getSpan() + "+" : "") + separator + cell(content.toString().strip(), separator));
							column += cell.getSpan();
							while (columns.size() < column) {
								columns.add(alignment(cell));
							}
						}
					}
					if (part instanceof TableHead) {
						header = true;
					}
					rows.add(String.join("\n", cells) + ("\n" + separator).repeat(Math.max(0, columns.size() - column)));
				}
			}
			return caption + "[" + (header ? "%header," : "") + "cols=\"" + String.join(",", columns) + "\"]\n"
					+ separator + "===\n" + String.join("\n\n", rows) + "\n" + separator + "===";
		}

		private static String alignment(TableCell cell) {
			return switch (cell.getAlignment()) {
				case CENTER -> "^1";
				case RIGHT -> ">1";
				case null, default -> "1";
			};
		}

		// Inline

		void inline(Node parent, StringBuilder out, Inline where) {
			for (Node node: parent.getChildren()) {
				switch (node) {
					case Text text -> text(text.getChars().unescape(), out, where);
					case HtmlEntity entity -> text(Escaping.unescapeHtml(entity.getChars()), out, where);
					case SoftLineBreak softBreak -> out.append(where.oneLine() ? " " : "\n");
					case HardLineBreak hardBreak -> out.append(where.oneLine() ? " " : " +\n");
					case Code code -> out.append("``").append(escape(Escaping.collapseWhitespace(code.getText(), true), true, where.link())).append("``");
					case StrongEmphasis strong -> enclosed("**", strong, out, where);
					case Emphasis emphasis -> enclosed("__", emphasis, out, where);
					case Link link -> out.append(link(link.getUrl().unescape(), linkText(link)));
					case AutoLink link -> out.append(link(link.getText().toString(), ""));
					case MailLink link -> out.append(link("mailto:" + link.getText(), escape(link.getText().toString(), false, true)));
					case Image image -> out.append(inlineImage(image.getUrl().unescape(), alternativeText(image)));
					case LinkRef link when link.isDefined() -> out.append(link(url(link), linkText(link)));
					case ImageRef image when image.isDefined() -> out.append(inlineImage(url(image), alternativeText(image)));
					case HtmlInlineComment comment -> { }
					case HtmlInline html when BREAK_TAG.matcher(html.getChars()).matches() -> out.append(where.oneLine() ? " " : " +\n");
					case HtmlInline html -> text(html.getChars().toString(), out, where);
					case RefNode reference -> brackets(reference, out, where);
					default -> {
						if (node.hasChildren()) {
							inline(node, out, where);
						} else {
							text(node.getChars().unescape(), out, where);
						}
					}
				}
			}
		}

		/**
		 * Brackets that are not a link, such as {@code [0..*]}, with what is in them.
		 */
		private void brackets(RefNode node, StringBuilder out, Inline where) {
			if (!node.hasChildren()) {
				text(node.getChars().unescape(), out, where);
				return;
			}
			text(node.baseSubSequence(node.getStartOffset(), node.getFirstChild().getStartOffset()).unescape(), out, where);
			inline(node, out, where);
			text(node.baseSubSequence(node.getLastChild().getEndOffset(), node.getEndOffset()).unescape(), out, where);
		}

		private void enclosed(String marker, Node node, StringBuilder out, Inline where) {
			StringBuilder content = new StringBuilder();
			inline(node, content, where);
			if (!content.isEmpty()) {
				out.append(marker).append(content).append(marker);
			}
		}

		private void text(String text, StringBuilder out, Inline where) {
			String line = where.oneLine() ? text.replaceAll("\\s*\\n\\s*", " ") : text;
			if (where.link()) {
				out.append(escape(line, false, true));
				return;
			}
			int from = 0;
			Matcher matcher = URL.matcher(line);
			while (matcher.find()) {
				String url = matcher.group().replaceFirst("[.,;:!?*_]+$", "");
				while (url.endsWith(")") && url.chars().filter(ch -> ch == '(').count() < url.chars().filter(ch -> ch == ')').count()) {
					url = url.substring(0, url.length() - 1).replaceFirst("[.,;:!?*_]+$", "");
				}
				out.append(escape(line.substring(from, matcher.start()), false, false)).append(link(url, ""));
				from = matcher.start() + url.length();
			}
			out.append(escape(line.substring(from), false, false));
		}

		private String linkText(Node link) {
			StringBuilder text = new StringBuilder();
			inline(link, text, new Inline(true, true));
			return text.toString().strip();
		}

		private static String url(RefNode node) {
			return node.getReferenceNode(node.getDocument()).getUrl().unescape();
		}

		private static String inlineImage(String target, String alternativeText) {
			return "image:" + target.replace(" ", "%20") + "[\"" + escape(alternativeText, true, true) + "\"]";
		}

		private static String alternativeText(Node image) {
			return new TextCollectingVisitor().collectAndGetText(image).strip();
		}

	}

}
