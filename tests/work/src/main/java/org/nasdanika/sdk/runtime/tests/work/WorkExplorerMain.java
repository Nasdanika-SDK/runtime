package org.nasdanika.sdk.runtime.tests.work;

import java.nio.file.Path;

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
 * </pre>
 */
public final class WorkExplorerMain {

	private WorkExplorerMain() {
	}

	public static void main(String[] args) throws Exception {
		Work project = args.length == 0 ? DemoProject.generate() : WorkFiles.load(Path.of(args[0]));
		ExplorerMain.run(explorer(project), TuiConfig.builder().backend(new JLineBackend()).build());
	}

	/** An explorer of a project, with the views of the terminal, as of the demo's today. */
	public static Explorer<Object> explorer(Work project) {
		WorkViews<TerminalContext> views = new WorkViews<>(Kinds.of(TerminalContext.class), project, DemoProject.AS_OF);
		return new Explorer<>(project.getName(), new WorkVolume(project), views::view);
	}

}
