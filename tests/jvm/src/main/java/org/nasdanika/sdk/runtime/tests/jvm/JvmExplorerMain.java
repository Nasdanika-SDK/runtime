package org.nasdanika.sdk.runtime.tests.jvm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.nasdanika.sdk.runtime.explorer.Explorer;
import org.nasdanika.sdk.runtime.explorer.ExplorerMain;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.terminal.TerminalContext;

import dev.tamboui.backend.jline3.JLineBackend;
import dev.tamboui.tui.TuiConfig;

/**
 * Nasdanika Explorer over a repository of what JVMs are made of, in the terminal:
 *
 * <pre>
 * java -jar jvm-VERSION.jar                        the JVM that runs it, scanned into memory
 * java -jar jvm-VERSION.jar FILE                   the repository in FILE.mv.db
 * java -jar jvm-VERSION.jar FILE scan              scans the JDK that runs it into the repository
 * java -jar jvm-VERSION.jar FILE scan JAVA_HOME    scans another JDK into it
 * </pre>
 */
public final class JvmExplorerMain {

	private JvmExplorerMain() {
	}

	public static void main(String[] args) throws Exception {
		if (args.length > 1 && "scan".equals(args[1])) {
			scan(Path.of(args[0]), Path.of(args.length > 2 ? args[2] : System.getProperty("java.home")));
		} else if (args.length == 0) {
			try (JvmRepository repository = JvmRepository.memory(); ModuleScanner scanner = ModuleScanner.running(ModuleScanner.Detail.TYPES)) {
				System.out.println("Scanning the modules of this JVM and their types");
				repository.put(scanner.scan(), repository.getMainBranch(), scanner.getTitle());
				explore(repository);
			}
		} else if (Files.exists(JvmRepository.file(Path.of(args[0])))) {
			try (JvmRepository repository = JvmRepository.copy(Path.of(args[0]))) {
				explore(repository);
			}
		} else {
			System.err.println("There is no " + JvmRepository.file(Path.of(args[0])) + ". To make one: FILE scan [JAVA_HOME]");
			System.exit(1);
		}
	}

	private static void scan(Path file, Path javaHome) throws IOException {
		try (JvmRepository repository = JvmRepository.open(file);
				ModuleScanner scanner = ModuleScanner.of(javaHome, ModuleScanner.Detail.MEMBERS)) {
			Optional<CDOCommitInfo> commit = repository.put(scanner.scan(), repository.getMainBranch(), scanner.getTitle());
			System.out.println(commit.map(made -> {
				Statistics.Changes changes = repository.getStatistics().changes(made).values().stream().reduce(new Statistics.Changes(0, 0, 0), Statistics.Changes::plus);
				return "%s: %,d new, %,d changed, %,d gone".formatted(scanner.getTitle(), changes.added(), changes.changed(), changes.removed());
			}).orElse(scanner.getTitle() + ": nothing has changed"));
		}
	}

	private static void explore(JvmRepository repository) throws Exception {
		try (RepositoryVolume volume = new RepositoryVolume(repository.getSession())) {
			ExplorerMain.run(explorer(repository, volume), TuiConfig.builder().backend(new JLineBackend()).build());
		}
	}

	/** An explorer of a repository, with the views of the terminal. */
	public static Explorer<Place> explorer(JvmRepository repository, RepositoryVolume volume) {
		RepositoryViews<TerminalContext> views = new RepositoryViews<>(
				Kinds.of(TerminalContext.class), repository, volume);
		return new Explorer<>(JvmRepository.NAME, volume, views::view);
	}

}
