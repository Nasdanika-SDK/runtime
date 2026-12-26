package org.nasdanika.sdk.runtime.models.document.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.asciidoctor.Asciidoctor;
import org.asciidoctor.Options;
import org.asciidoctor.SafeMode;
import org.asciidoctor.log.LogRecord;

import com.vladsch.flexmark.ext.definition.DefinitionExtension;
import com.vladsch.flexmark.ext.gfm.tasklist.TaskListExtension;
import com.vladsch.flexmark.ext.tables.TablesExtension;
import com.vladsch.flexmark.html.HtmlRenderer;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.data.MutableDataSet;

/**
 * Renders AsciiDoc with Asciidoctor, and Markdown with Flexmark, to compare what a reader sees.
 */
class Rendering implements AutoCloseable {

	private static final Pattern CHARACTER = Pattern.compile("&#(\\d+);");

	private final Asciidoctor asciidoctor = Asciidoctor.Factory.create();
	private final List<LogRecord> log = new ArrayList<>();

	private final Parser parser;
	private final HtmlRenderer renderer;

	Rendering() {
		asciidoctor.registerLogHandler(log::add);
		MutableDataSet options = new MutableDataSet()
				.set(Parser.EXTENSIONS, List.of(TablesExtension.create(), DefinitionExtension.create(), TaskListExtension.create()))
				.set(DefinitionExtension.TILDE_MARKER, false)
				.set(HtmlRenderer.ESCAPE_HTML, true); // The converter shows tags too
		parser = Parser.builder(options).build();
		renderer = HtmlRenderer.builder(options).build();
	}

	/**
	 * @return HTML. Anything Asciidoctor reports is a failure: what it warns about, as in the build of a
	 * book, and references to what is not there, which a book lets through
	 */
	String asciiDoc(String asciiDoc) {
		return asciiDoc(asciiDoc, Path.of("").toAbsolutePath());
	}

	/**
	 * @param directory Where the files that the text refers to are
	 */
	String asciiDoc(String asciiDoc, Path directory) {
		log.clear();
		String html = asciidoctor.convert(asciiDoc, Options.builder().safe(SafeMode.SAFE).baseDir(directory.toFile()).build());
		assertThat(log).as(asciiDoc).extracting(LogRecord::getMessage).isEmpty();
		return html;
	}

	String markdown(String markdown) {
		return renderer.render(parser.parse(markdown));
	}

	/**
	 * The text of a page and its structure: lists, tables, code, emphasis, links and headings, without
	 * spaces, and without what only one of the two renderers adds.
	 */
	static String seen(String html) {
		String structure = html
				.replaceAll("(?s)<!--.*?-->|&lt;!--.*?--&gt;|&lt;br ?/?&gt;", "")
				.replaceAll("<input[^>]*checked[^>]*>|&#10003;", "[x]")
				.replaceAll("<input[^>]*>|&#10063;", "[ ]")
				.replaceAll("(?s)<pre[^>]*>\\s*<code[^>]*>", "<pre>")
				.replaceAll("</code>\\s*</pre>", "</pre>")
				.replaceAll("<a href=\"([^\"]*)\"[^>]*>\\1</a>", "$1") // Markdown does not link bare URLs
				.replaceAll("(?s)<(/?)(ul|ol|li|dl|dt|dd|pre|code|strong|em|table|tr|td|th|blockquote|hr|img|a)(?:\\s[^>]*)?>", "\u0002$1$2\u0003")
				.replaceAll("(?s)<(/?)h[1-6](?:\\s[^>]*)?>", "\u0002$1h\u0003")
				.replaceAll("(?s)<[a-zA-Z/][^>]*>", " ")
				.replace('\u0002', '<').replace('\u0003', '>');
		Matcher character = CHARACTER.matcher(structure
				.replaceAll("&#8217;", "'").replaceAll("&#8203;", "")
				.replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&nbsp;", " ").replace("&amp;", "&"));
		return character.replaceAll((MatchResult match) -> Matcher.quoteReplacement(Character.toString(Integer.parseInt(match.group(1))))).replaceAll("[\\s\\u00a0]+", "");
	}

	@Override
	public void close() {
		asciidoctor.close();
	}

}
