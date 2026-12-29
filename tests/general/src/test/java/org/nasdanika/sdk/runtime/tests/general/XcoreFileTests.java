package org.nasdanika.sdk.runtime.tests.general;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;

/**
 * What every Xcore file of the repository has, so that its objects can be kept in a CDO repository.
 * <p>
 * The literals of an enumeration have different numbers. Xcore gives 0 to a literal without a number,
 * and what stores the number and not the name reads every value back as the first literal. The numbers
 * are stored, so a literal keeps its number: a new one gets the next free number, wherever it is in
 * the list.
 * <p>
 * Classes are generated on CDO's implementation of objects, and keep the values of features in it.
 */
class XcoreFileTests {

	private static final Path ROOT = Path.of("..", "..");

	private static final Set<String> SKIPPED = Set.of("target", "bin", "node_modules", ".git");

	/** Comments, and strings, which are the names that literals are written as. */
	private static final Pattern NOT_CODE = Pattern.compile("/\\*.*?\\*/|//[^\\n]*|\"(?:\\\\.|[^\"\\\\])*\"", Pattern.DOTALL);

	private static final Pattern ANNOTATION = Pattern.compile("@[\\w.]+\\s*(\\([^)]*\\))?");

	private static final Pattern ENUMERATION = Pattern.compile("\\benum\\s+\\^?(\\w+)[^{}]*\\{([^}]*)\\}");

	private static final List<String> SETTINGS = List.of(
			"featureDelegation=\"Dynamic\"",
			"rootExtendsClass=\"org.eclipse.emf.internal.cdo.CDOObjectImpl\"");

	private static final Pattern LITERAL = Pattern.compile("\\^?(\\w+)(?:\\s+as\\b)?(?:\\s*=\\s*(-?\\d+))?");

	/** A message for each number that a literal shares with one before it. */
	private static List<String> equalNumbers(String xcore) {
		List<String> ret = new ArrayList<>();
		String code = ANNOTATION.matcher(NOT_CODE.matcher(xcore).replaceAll(" ")).replaceAll(" ");
		Matcher enumeration = ENUMERATION.matcher(code);
		while (enumeration.find()) {
			Map<Integer, String> literals = new HashMap<>();
			Matcher literal = LITERAL.matcher(enumeration.group(2));
			while (literal.find()) {
				int number = literal.group(2) == null ? 0 : Integer.parseInt(literal.group(2));
				String other = literals.putIfAbsent(number, literal.group(1));
				if (other != null) {
					ret.add(enumeration.group(1) + ": " + other + " and " + literal.group(1) + " are both " + number);
				}
			}
		}
		return ret;
	}

	private static List<Path> files() throws IOException {
		List<Path> files = new ArrayList<>();
		Files.walkFileTree(ROOT, new SimpleFileVisitor<>() {

			@Override
			public FileVisitResult preVisitDirectory(Path directory, BasicFileAttributes attributes) {
				return SKIPPED.contains(directory.getFileName().toString()) ? FileVisitResult.SKIP_SUBTREE : FileVisitResult.CONTINUE;
			}

			@Override
			public FileVisitResult visitFile(Path file, BasicFileAttributes attributes) {
				if (file.toString().endsWith(".xcore")) {
					files.add(file);
				}
				return FileVisitResult.CONTINUE;
			}

		});
		assertThat(files).as("Xcore files of the repository").hasSizeGreaterThan(40);
		return files;
	}

	@Test
	void classesAreGeneratedForRepositories() throws IOException {
		List<String> problems = new ArrayList<>();
		for (Path file : files()) {
			String xcore = Files.readString(file);
			SETTINGS.stream()
					.filter(setting -> !xcore.contains(setting))
					.forEach(setting -> problems.add(ROOT.relativize(file) + ": " + setting));
		}
		assertThat(problems).as("Settings that are missing in @GenModel").isEmpty();
	}

	@Test
	void literalsHaveDifferentNumbers() throws IOException {
		List<String> problems = new ArrayList<>();
		for (Path file : files()) {
			equalNumbers(Files.readString(file)).forEach(problem -> problems.add(ROOT.relativize(file) + ": " + problem));
		}
		assertThat(problems).as("Literals with equal numbers, write LITERAL = <number>").isEmpty();
	}

	@Test
	void equalNumbersAreFound() {
		assertThat(equalNumbers("""
				/** An enum Commented { A B } is not one. */
				enum Side { LEFT RIGHT }
				enum Partly { UNSPECIFIED FIRST = 1 }
				enum Written {
					// The first
					ONE as "1 = 1" = 0
					@GenModel(documentation="x") TWO as "2" = 1,
					^enum = 1
				}
				""")).containsExactly("Side: LEFT and RIGHT are both 0", "Written: TWO and enum are both 1");
	}

}
