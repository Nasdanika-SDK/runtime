package org.nasdanika.sdk.runtime.models.document.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;
import org.nasdanika.sdk.runtime.models.document.asciidoc.MarkdownToAsciiDoc;

class MarkdownToAsciiDocTests {

	private static Rendering rendering;

	@BeforeAll
	static void start() {
		rendering = new Rendering();
	}

	@AfterAll
	static void stop() {
		rendering.close();
	}

	/**
	 * A reader sees the same whether Markdown is rendered as it is or through AsciiDoc.
	 */
	@TestFactory
	Stream<DynamicTest> sameToAReader() {
		Map<String, String> samples = new LinkedHashMap<>();
		samples.put("emphasis", """
				Plain, *italic*, **bold**, ***both***, `code`, un*frigging*believable and **bold with `code` and *italic***.
				""");
		samples.put("characters that are markup in AsciiDoc", """
				Not markup: {name}, {empty}, \\*a\\*, snake_case, __init\\_\\_, #hash#, ##two##, C++ and C++, a^2^, H~2~O, <<ref>>,
				\\[[anchor]], ((term)), pass:[x], kbd:[Ctrl], footnote:[n], $$x$$, (C) (R) (TM), a -- b, a--b, wait..., -> => <- <=,
				std::vector, term:: definition, a;; b, me@example.com, R&D, &copy; &amp;copy; and a trailing plus +
				on the next line. "`quoted code`" and '`more`'s'.
				""");
		samples.put("characters that are markup in code", """
				`{name}`, `[0..*]`, `a+b`, `+`, `` a`b ``, `*x*`, `__x__`, `"q"`, `it's`, `http://example.com/a_b`, `<T>`, `...`, `--`, `|`, `(C)`, `\\`
				""");
		samples.put("lines that would be blocks in AsciiDoc", """
				.drawio is a file

				= not a title

				a. not an item

				i) not an item

				// not a comment

				:name: not an attribute

				NOTE: not an admonition

				[source] is not a style

				text
				.not a title
				---- x
				|===
				'''
				""");
		samples.put("lists", """
				- one
				  continued
				- two

				  a paragraph of two

				  ```java
				  code(); // <1>
				  ```
				  - nested
				    - deeper

				    of nested

				  of two again
				- three
				  1. first
				  2. second
				     - bullet in a number
				""");
		samples.put("adjacent lists", """
				- a
				- b

				1. one
				2. two

				* c

				+ d
				""");
		samples.put("items that do not start with text", """
				- ```
				  code
				  ```
				- > quote
				-
				- - nested at once
				""");
		samples.put("numbers", """
				7. seven
				8. eight
				""");
		samples.put("tasks", """
				- [x] done
				- [ ] not done
				""");
		samples.put("definitions", """
				Term
				: Definition

				  More of it

				Other *term*
				: Another one
				""");
		samples.put("quotes", """
				> Quoted
				>
				> > Twice, with a list
				> > - a
				> > - b
				>
				> Once
				""");
		samples.put("code", """
				```text
				----
				------
				include::secret.txt[]
				ifdef::x[]
				{attribute} *not bold* <1>
				```

				    indented <T> & {x}
				      more

				```
				no language
				```
				""");
		samples.put("tables", """
				| Left | Center | Right |
				|:-----|:------:|------:|
				| a \\| b | `x|y` | **c** |
				| [0..*] | | {name} |
				""");
		samples.put("links", """
				[text](https://example.com/a_b_c?x=1&y=2), [with `code` = and, comma](https://example.com "Title"),
				<https://example.com/auto>, [reference][ref], [ref], https://example.com/bare_url_. (https://example.com/x)

				[ref]: https://example.com/ref
				""");
		samples.put("brackets that are not links", """
				Feature [0..*], [PLANNED], [*emphasized*], [a][b] and [ ].
				""");
		samples.put("HTML", """
				A line<br>break, a <placeholder>, List<String>, <!-- dropped --> and

				<div>
				a block
				</div>
				""");
		samples.put("a hard break and a rule", "one  \ntwo\\\nthree\n\n---\n\nafter");
		samples.put("headings", "# One with `code`\n\ntext\n\n## Two\n\ntext");
		return samples.entrySet().stream().map(sample -> DynamicTest.dynamicTest(sample.getKey(), () -> {
			String asciiDoc = new MarkdownToAsciiDoc(1, true).convert(sample.getValue());
			assertThat(Rendering.seen(rendering.asciiDoc(asciiDoc))).as(asciiDoc).isEqualTo(Rendering.seen(rendering.markdown(sample.getValue())));
		}));
	}

	@Test
	void headingsAreBelowTheGivenLevel() {
		String markdown = "## Two\n\n#### Four, two levels down\n\n## Two again\n\n# One";
		assertThat(new MarkdownToAsciiDoc(2, true).convert(markdown)).isEqualTo("""
				[discrete]
				=== Two

				[discrete]
				==== Four, two levels down

				[discrete]
				=== Two again

				[discrete]
				=== One""");
	}

	@Test
	void levelsThatATextSkipsAreClosedUp() {
		String asciiDoc = new MarkdownToAsciiDoc().convert("# Title\n\ntext\n\n### Skipped a level\n\ntext\n\n### Its sibling\n\ntext");
		assertThat(asciiDoc).isEqualTo("= Title\n\ntext\n\n== Skipped a level\n\ntext\n\n== Its sibling\n\ntext");
		rendering.asciiDoc(asciiDoc);
	}

	@Test
	void aTermHasOneDefinition() {
		assertThat(new MarkdownToAsciiDoc().convert("Term\n: One\n: Two")).isEqualTo("Term:: One\n+\nTwo");
	}

	@Test
	void linksToAnchorsAreCrossReferences() {
		assertThat(new MarkdownToAsciiDoc().convert("See [`Role`](#iam-Role).")).isEqualTo("See <<iam-Role,``Role``>>.");
	}

	@Test
	void linksCanGoSomewhereElse() {
		MarkdownToAsciiDoc converter = new MarkdownToAsciiDoc() {

			@Override
			protected String link(String target, String text) {
				return target.endsWith(".md") ? "<<" + target.replace(".md", "") + "," + text + ">>" : super.link(target, text);
			}

		};
		assertThat(converter.convert("[Draft](other.md)")).isEqualTo("<<other,Draft>>");
	}

	@Test
	void images() {
		assertThat(new MarkdownToAsciiDoc().convert("![A \"b\", c](a%20b.png \"Title\")")).isEqualTo(".Title\nimage::a%20b.png[\"A &#34;b&#34;, c\"]");
		assertThat(new MarkdownToAsciiDoc().convert("An ![icon](i.svg) in text")).isEqualTo("An image:i.svg[\"icon\"] in text");
	}

	@Test
	void inOneLine() {
		assertThat(new MarkdownToAsciiDoc().convertInline("**Two**\nlines\n\nand a paragraph")).isEqualTo("**Two** lines and a paragraph");
	}

	@Test
	void nothing() {
		assertThat(new MarkdownToAsciiDoc().convert("")).isEmpty();
		assertThat(new MarkdownToAsciiDoc().convert(null)).isEmpty();
		assertThat(new MarkdownToAsciiDoc().convert("<!-- only a comment -->")).isEmpty();
	}

}
