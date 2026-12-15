package org.nasdanika.sdk.runtime.commander;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.nasdanika.sdk.runtime.tui.Screenshots;

import dev.tamboui.buffer.Buffer;

/**
 * Screenshots that the SDK Runtime book shows. Each is written to {@code target/screenshots}, with
 * the screen as text beside it, and as a figure to {@code target/figures}. Where the book has a
 * copy of the figure, the copy is checked, so that the book shows what the application draws now.
 */
final class Figures {

	/** Where the screenshots are written. */
	static final Path SCREENSHOTS = Path.of("target", "screenshots");

	/** Where the screenshots are written as figures of a book. */
	static final Path FIGURES = Path.of("target", "figures");

	/** The images of the SDK Runtime book, among them copies of the figures written here. */
	static final Path BOOK = Path.of("..", "doc", "book", "manuscript", "src", "docs", "asciidoc", "images");

	private Figures() {
	}

	/**
	 * Writes a screenshot, the screen as text and the figure, and checks the book's copy of the
	 * figure, where there is one.
	 */
	static void write(Buffer buffer, String title, String name) {
		try {
			Path screenshot = Screenshots.write(buffer, title, SCREENSHOTS.resolve(name + ".svg"));
			Files.writeString(SCREENSHOTS.resolve(name + ".txt"), Screenshots.text(buffer));
			Files.createDirectories(FIGURES);
			// The book's code font first: the PDF finds it, and a browser skips it
			Path figure = Files.writeString(
					FIGURES.resolve(name + ".svg"),
					Files.readString(screenshot).replace(
							"font-family: Fira Code, monospace",
							"font-family: \"M+ 1mn\", \"Fira Code\", monospace"));
			Path copy = BOOK.resolve(name + ".svg");
			if (Files.exists(copy)) {
				assertThat(Files.readString(copy).replace("\r\n", "\n"))
						.as("The figure %s is out of date: copy %s over it", copy, figure)
						.isEqualTo(Files.readString(figure));
			}
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

}
