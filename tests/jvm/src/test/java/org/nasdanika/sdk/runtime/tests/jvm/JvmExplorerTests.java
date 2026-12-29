package org.nasdanika.sdk.runtime.tests.jvm;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.explorer.Explorer;
import org.nasdanika.sdk.runtime.tests.jvm.ModuleScanner.Detail;
import org.nasdanika.sdk.runtime.tui.Screenshots;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.markdown.GfmContext;

import dev.tamboui.buffer.Buffer;
import dev.tamboui.terminal.Frame;
import dev.tamboui.tui.event.KeyCode;
import dev.tamboui.tui.event.KeyEvent;

/**
 * Writes the modules of the JVM that runs the tests, all of them and down to the methods, to the
 * repository in {@code target/jvm.mv.db}, and looks at it with the explorer. The screens are written
 * to {@code target/screenshots}, with the screen as text beside each.
 *
 * <p>
 * The repository stays when the tests are done. The next build adds a commit with what has changed
 * since, or none, until "mvn clean" deletes it.
 */
class JvmExplorerTests {

	static final Path DATABASE = Path.of("target", "jvm");
	static final Path SCREENSHOTS = Path.of("target", "screenshots");
	static final String BRANCH = "without services";

	static JvmRepository repository;
	static RepositoryVolume volume;

	Explorer<Place> explorer;

	// tag::build[]
	@BeforeAll
	static void scan() throws IOException {
		try (JvmRepository database = JvmRepository.open(DATABASE)) {
			ModuleScanner all = ModuleScanner.running(Detail.MEMBERS);
			database.put(all.scan(), database.getMainBranch(), all.getTitle()); // <1>

			ModuleScanner needed = ModuleScanner.withoutServices(Detail.MEMBERS); // <2>
			database.put(needed.scan(), database.branch(BRANCH), "Only what is required");
		}
		repository = JvmRepository.copy(DATABASE); // <3>
		volume = new RepositoryVolume(repository.getSession());
	}
	// end::build[]

	@AfterAll
	static void close() {
		if (repository != null) {
			volume.close();
			repository.close();
		}
	}

	Explorer<Place> explorer() {
		if (explorer == null) {
			explorer = JvmExplorerMain.explorer(repository, volume);
		}
		return explorer;
	}

	/** Selects a path, takes a screenshot of it, and returns the screen as text. */
	String screenshot(String path, String name, int columns, int rows) throws IOException {
		assertThat(explorer().select(path)).as(path).isTrue();
		Buffer buffer = Screenshots.buffer(columns, rows);
		explorer().render(Frame.forTesting(buffer));
		Files.createDirectories(SCREENSHOTS);
		Screenshots.write(buffer, "Nasdanika Explorer: jvm", SCREENSHOTS.resolve(name + ".svg"));
		String text = Screenshots.text(buffer);
		Files.writeString(SCREENSHOTS.resolve(name + ".txt"), text);
		assertThat(explorer().getStatus()).doesNotStartWith("Error");
		assertThat(text).doesNotContain("Error: ");
		return text;
	}

	@Test
	void theRepositoryShowsBranchesCommitsAndObjects() throws IOException {
		String screen = screenshot(".", "repository", 140, 40);
		assertThat(screen).contains("Repository jvm").contains("Branches").contains("Commits").contains("Revisions").contains("One file");
		assertThat(screen).contains(BRANCH).contains("Only what is");
		assertThat(repository.getStatistics().total().get("Method").objects()).isGreaterThan(100_000);
	}

	@Test
	void aBranchShowsItsObjectsAndCommits() throws IOException {
		assertThat(screenshot("MAIN", "main", 140, 40)).contains("JDK " + System.getProperty("java.version").split("\\.")[0]);
		String screen = screenshot("MAIN/Branches/" + BRANCH, "branch", 140, 40);
		assertThat(screen).contains("Made from MAIN").contains("Only what is required");
	}

	@Test
	void whatServicesBringIsNotOnTheBranch() throws IOException {
		String screen = screenshot("MAIN/Branches/" + BRANCH + "/Changes", "branch-changes", 140, 40);
		assertThat(screen).contains("New modules: 0").doesNotContain("Modules that are gone: 0");
		assertThat(explorer().select("MAIN/Modules/jdk/jartool")).isTrue();
		assertThat(explorer().select("MAIN/Branches/" + BRANCH + "/Modules/jdk/jartool")).isFalse();
	}

	@Test
	void modulesAreInFoldersByTheSegmentsOfTheirNames() throws IOException {
		String screen = screenshot("MAIN/Modules/org/nasdanika/sdk/runtime", "folder", 140, 30);
		assertThat(screen).contains("org.nasdanika.sdk.runtime").contains("/models").contains("common").contains("Requires").contains("Provides");
		assertThat(explorer().select("MAIN/Modules/org/nasdanika/sdk/runtime/tests/jvm")).isTrue();
	}

	@Test
	void aModuleShowsWhatItShowsInTheExplorerOfARunningJvm() throws IOException {
		String screen = screenshot("MAIN/Modules/java/sql", "module", 140, 40);
		assertThat(screen).contains("java.sql").contains("Revisions: ").contains("Exports").contains("- javax.sql");
		assertThat(screen).contains("Requires").contains("transitive java.xml").contains("Provides");
	}

	@Test
	void aTypeShowsItsMembersAndWhoImplementsIt() throws IOException {
		String screen = screenshot("MAIN/Modules/java/base/java.util/List", "type", 140, 60);
		assertThat(screen).contains("public interface").contains("Extends java.lang.Object").contains("Implemented by: ").contains("java.util.ArrayList");
		String method = screenshot("MAIN/Modules/java/base/java.lang/Thread/sleep(long)void", "method", 140, 20);
		assertThat(method).contains("public static void sleep(long)").contains("Throws java.lang.InterruptedException");
	}

	@Test
	void aCommitHasTheModulesAsTheyWereThen() throws IOException {
		List<String> commits = volume.list("MAIN/Commits").stream().map(entry -> entry.path()).toList();
		String screen = screenshot(commits.getFirst(), "commit", 140, 50);
		assertThat(screen).contains("What it did").contains("Objects after it");
		assertThat(explorer().select(commits.getFirst() + "/java/base/java.lang/String")).isTrue();
		assertThat(volume.list(commits.getLast())).isEmpty(); // The one that made the repository
	}

	@Test
	void theKeysOpenTheTree() {
		explorer().select(".");
		explorer().handle(KeyEvent.ofKey(KeyCode.DOWN)); // MAIN
		explorer().handle(KeyEvent.ofKey(KeyCode.RIGHT));
		explorer().handle(KeyEvent.ofKey(KeyCode.RIGHT)); // Modules
		assertThat(explorer().getSelected().path()).isEqualTo("MAIN/Modules");
	}

	@Test
	void aViewIsAPageOfMarkdown() throws IOException {
		RepositoryViews<GfmContext> views = new RepositoryViews<>(Kinds.of(GfmContext.class), repository, volume);
		StringBuilder out = new StringBuilder();
		views.view(volume.content("MAIN/Modules/java/sql")).render(new GfmContext(out));
		assertThat(out).contains("# java.sql").contains("# Requires").contains("- transitive java.xml");
	}

}
