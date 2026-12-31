package org.nasdanika.sdk.runtime.tui;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import dev.tamboui.buffer.Buffer;
import dev.tamboui.export.ExportRequest;
import dev.tamboui.layout.Rect;

/**
 * Screenshots of a TamboUI buffer, through the exporters TamboUI ships: SVG for a figure in a book
 * or on a page, and text for an assertion in a test. A buffer is what a screen draws into, so a
 * screenshot needs no terminal: draw the screen into a buffer, as a test does, and export it.
 */
public final class Screenshots {

	/** A text of the exporter's SVG that has a width: its start, x, y, width, the other attributes and the characters. */
	private static final Pattern TEXT = Pattern.compile(
			"(<text class=\"[^\"]+\") x=\"([\\d.]+)\"( y=\"[\\d.]+\") textLength=\"([\\d.]+)\"([^>]*>)([^<]+)</text>");

	/** One box or block character, any number of times, or anything else. */
	private static final Pattern RUN = Pattern.compile("([\\u2500-\\u259F])\\1*|[^\\u2500-\\u259F]+");

	private Screenshots() {

	}

	/**
	 * A blank screen to draw into.
	 */
	public static Buffer buffer(int columns, int rows) {
		return Buffer.empty(Rect.of(columns, rows));
	}

	/**
	 * Draws into a new buffer through a context, for screens made of widgets.
	 */
	public static Buffer draw(int columns, int rows, Consumer<TamboUIContext> screen) {
		Buffer buffer = buffer(columns, rows);
		screen.accept(new TamboUIContext(buffer));
		return buffer;
	}

	/**
	 * The buffer as SVG, in a window frame with a title.
	 *
	 * <p>
	 * The SVG names the Fira Code font and loads it from a CDN, falling back to {@code monospace}.
	 * Each run of characters has its place and its width, and what boxes are drawn with is in runs of
	 * its own, so the columns hold in any monospace font, also in one whose boxes are wider than its
	 * letters. See {@link #selfContained(String)} for an SVG that loads nothing.
	 */
	// tag::svg[]
	public static String svg(Buffer buffer, String title) {
		return boxesApart(ExportRequest.export(buffer) // <1>
				.svg()
				.options(options -> options.title(title).chrome(true).uniqueId(id(title))) // <2>
				.toString()
				.replace("\r\n", "\n")); // <3>
	}
	// end::svg[]

	/**
	 * Takes the characters of boxes out of the runs that they share with others. The exporter says how
	 * wide a run is, and where a character is in it depends on the font.
	 */
	private static String boxesApart(String svg) {
		return TEXT.matcher(svg).replaceAll(text -> {
			List<String> runs = RUN.matcher(text.group(6)).results().map(MatchResult::group).toList();
			if (runs.size() == 1) {
				return Matcher.quoteReplacement(text.group());
			}
			double x = Double.parseDouble(text.group(2));
			double cell = Double.parseDouble(text.group(4)) / cells(text.group(6));
			StringBuilder apart = new StringBuilder();
			for (String run: runs) {
				double width = cell * cells(run);
				apart.append(String.format(Locale.ROOT, "%s x=\"%.1f\"%s textLength=\"%.1f\"%s%s</text>",
						text.group(1), x, text.group(3), width, text.group(5), run));
				x += width;
			}
			return Matcher.quoteReplacement(apart.toString());
		});
	}

	/** How many cells a run takes. A character that takes two is in a run of its own, and entities are characters. */
	private static int cells(String run) {
		return run.replaceAll("&[^;]+;", " ").length();
	}

	/**
	 * The buffer as lines of text, without styles, with a line feed between lines on every platform:
	 * the exporter uses the line separator of the platform it runs on.
	 */
	public static String text(Buffer buffer) {
		return ExportRequest.export(buffer).text().toString().replace("\r\n", "\n");
	}

	/**
	 * The SVG without its {@code @font-face} rules, so that it loads nothing from the network and is
	 * drawn in the monospace font of the viewer: for a book, a page behind a proxy, or a reader
	 * offline.
	 */
	// tag::self-contained[]
	public static String selfContained(String svg) {
		return svg.replaceAll("(?s)@font-face\\s*\\{.*?\\}", "");
	}
	// end::self-contained[]

	/**
	 * Writes a self-contained SVG screenshot to a file, creating its directory.
	 */
	public static Path write(Buffer buffer, String title, Path file) {
		try {
			Files.createDirectories(file.toAbsolutePath().getParent());
			return Files.writeString(file, selfContained(svg(buffer, title)), StandardCharsets.UTF_8);
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

	/** An id from the title, so that the same screen gives the same SVG, byte for byte. */
	private static String id(String title) {
		return "screen-" + title.toLowerCase().replaceAll("[^a-z0-9]+", "-");
	}

}
