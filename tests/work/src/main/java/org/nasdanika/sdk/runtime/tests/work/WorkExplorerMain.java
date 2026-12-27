package org.nasdanika.sdk.runtime.tests.work;

import java.nio.file.Path;
import java.time.LocalDate;

import org.nasdanika.sdk.runtime.explorer.Explorer;
import org.nasdanika.sdk.runtime.explorer.ExplorerMain;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.terminal.TerminalContext;

import dev.tamboui.backend.jline3.JLineBackend;
import dev.tamboui.tui.TuiConfig;

/**
 * Nasdanika Explorer over a project, in the terminal:
 *
 * <pre>
 * java -jar work-VERSION.jar             the demo project, generated in memory
 * java -jar work-VERSION.jar DIRECTORY   a project saved in DIRECTORY, loaded as it is read
 * java -jar work-VERSION.jar release     the next release of the runtime, made from how it is released
 * </pre>
 */
public final class WorkExplorerMain {

	private WorkExplorerMain() {
	}

	public static void main(String[] args) throws Exception {
		Explorer<Object> explorer = args.length == 0 ? explorer(DemoProject.generate())
				: "release".equals(args[0]) ? explorer(RuntimeRelease.next(), LocalDate.now())
				: explorer(WorkFiles.load(Path.of(args[0])));
		ExplorerMain.run(explorer, TuiConfig.builder().backend(new JLineBackend()).build());
	}

	/** An explorer of a project, with the views of the terminal, as of the demo's today. */
	public static Explorer<Object> explorer(Work project) {
		return explorer(project, DemoProject.AS_OF);
	}

	/** An explorer of a project as of a day. */
	public static Explorer<Object> explorer(Work project, LocalDate asOf) {
		WorkViews<TerminalContext> views = new WorkViews<>(Kinds.of(TerminalContext.class), project, asOf);
		return new Explorer<>(project.getName(), new WorkVolume(project), views::view);
	}

}
