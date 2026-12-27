package org.nasdanika.sdk.runtime.tests.work;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.explorer.Explorer;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.tui.Screenshots;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.markdown.GfmContext;

import dev.tamboui.buffer.Buffer;
import dev.tamboui.terminal.Frame;
import dev.tamboui.tui.event.KeyCode;
import dev.tamboui.tui.event.KeyEvent;

/**
 * Nasdanika Explorer over the demo project, driven by keys and read from a buffer. The screenshots
 * are written to {@code target/screenshots}, with the screen as text beside each, and the views of
 * the project and of a phase as Markdown to {@code target/report}.
 */
class WorkExplorerTests {

	static final Path SCREENSHOTS = Path.of("target", "screenshots");

	static Work project;
	Explorer<Object> explorer;

	@BeforeAll
	static void generate() {
		project = DemoProject.generate();
	}

	Explorer<Object> explorer() {
		if (explorer == null) {
			explorer = WorkExplorerMain.explorer(project);
		}
		return explorer;
	}

	/** Selects a path, takes a screenshot of it, and returns the screen as text. */
	String screenshot(String path, String name, int columns, int rows) throws IOException {
		assertThat(explorer().select(path)).as(path).isTrue();
		Buffer buffer = Screenshots.buffer(columns, rows);
		explorer().render(Frame.forTesting(buffer));
		Files.createDirectories(SCREENSHOTS);
		Screenshots.write(buffer, "Nasdanika Explorer: " + project.getName(), SCREENSHOTS.resolve(name + ".svg"));
		String text = Screenshots.text(buffer);
		Files.writeString(SCREENSHOTS.resolve(name + ".txt"), text);
		assertThat(explorer().getStatus()).doesNotStartWith("Error");
		return text;
	}

	@Test
	void theProjectShowsItsBreakdownPlanAndConflict() throws IOException {
		String screen = screenshot(".", "project", 170, 70);
		assertThat(screen).contains("- Claims Portal").contains("+ 3 B. Business architecture").contains("+ 8 Delivery").contains("+ Actors");
		assertThat(screen).contains("Plan: 2026-09-07 to 2027-04-02").contains("Conflicts in the plan").contains("8.3 Claims history");
		assertThat(screen).contains("Deadline: 2027-04-30, 28 days after the plan ends").contains("Deadlines the plan misses");
		assertThat(screen).contains("Plan, by week").contains("\u2588").contains("RACI");
	}

	@Test
	void aPhaseShowsWhoDoesWhat() throws IOException {
		String screen = screenshot("5 C. Application architecture", "applications", 170, 50);
		assertThat(screen).contains("Stage: Done since 2026-11-20").contains("Tasks: 3 of 3 done");
		assertThat(screen).contains("security").contains("integration").contains("RA");
	}

	@Test
	void aWorkPackageShowsWhatItNeedsAndTakes() throws IOException {
		String screen = screenshot("8 Delivery/8.3 Claims history", "work-package", 170, 60);
		assertThat(screen).contains("Kind: Work package, priority 3").contains("Depends on").contains("Conflict").contains("Works");
		String identity = screenshot("8 Delivery/8.1 Customer identity", "over-estimate", 170, 60);
		assertThat(identity).contains("Hour of a delivery team").contains("Identity provider");
	}

	@Test
	void aTaskThatSlippedShowsItsFirstPlan() throws IOException {
		String screen = screenshot("7 E. Opportunities and solutions/7.4 Handover to the delivery teams", "handover", 170, 50);
		assertThat(screen).contains("Plan: 2027-01-11 to 2027-01-12, at first 2026-12-17 to 2026-12-18").contains("Needed by").contains("8.4 Portal");
		assertThat(screen).contains("Deadline: 2026-12-31, 12 days before the plan ends").contains("Waits for: Releases").contains("What it was given");
	}

	@Test
	void aTeamSeesItsWork() throws IOException {
		String screen = screenshot("Actors/Delivery teams/Integration team", "team", 170, 50);
		assertThat(screen).contains("Open work").contains("8.2 Claims service").contains("Done").contains("5.2 Interfaces to the claims system");
		String actors = screenshot("Actors/Architecture", "actors", 170, 24);
		assertThat(actors).contains("Modeling assistant").contains("Accountable");
	}

	@Test
	void theFlowIsNextToTheProjectThatIsMadeFromIt() throws IOException {
		String flow = screenshot("Flow", "flow", 170, 60);
		assertThat(flow).contains("Architecture to delivery").contains("In this project: Claims Portal").contains("RACI, by position").contains("operations");
		String phase = screenshot("Flow/C. Application architecture", "flow-phase", 170, 60);
		assertThat(phase).contains("In this project: 5 C. Application architecture").contains("done; if not accepted: Changes to the").contains("Controls, Interfaces");
		String step = screenshot("Flow/C. Application architecture/Changes to the design", "flow-step", 170, 40);
		assertThat(step).contains("In this project: none").contains("Threats and controls");
		assertThat(screenshot("3 B. Business architecture/3.1 Claim processes", "made-from", 170, 50))
				.contains("Made from: Business processes, in B. Business architecture");
	}

	@Test
	void theKeysOpenThePhases() throws IOException {
		explorer().select(".");
		explorer().handle(KeyEvent.ofKey(KeyCode.DOWN)); // Preliminary
		explorer().handle(KeyEvent.ofKey(KeyCode.RIGHT));
		explorer().handle(KeyEvent.ofKey(KeyCode.RIGHT));
		assertThat(explorer().getSelected().path()).isEqualTo("1 Preliminary/1.1 Scope and stakeholders");
	}

	@Test
	void theViewsAreAStatusReportInMarkdown() throws IOException {
		WorkViews<GfmContext> views = new WorkViews<>(Kinds.of(GfmContext.class), project, DemoProject.AS_OF);
		WorkVolume volume = new WorkVolume(project);
		Path report = Path.of("target", "report");
		Files.createDirectories(report);
		for (String[] page: new String[][] { { ".", "project.md" }, { "8 Delivery", "delivery.md" }, { "Actors/Business/Product owner", "product-owner.md" },
				{ "Flow", "flow.md" }, { "Flow/C. Application architecture", "flow-applications.md" } }) {
			StringBuilder out = new StringBuilder();
			views.view(volume.content(page[0])).render(new GfmContext(out));
			Files.writeString(report.resolve(page[1]), out);
			assertThat(out).contains("| ");
		}
		assertThat(Files.readString(report.resolve("project.md"))).contains("RACI").contains("Claims history");
		// The flow as a page: how a project is done, with no project in it
		assertThat(Files.readString(report.resolve("flow-applications.md"))).contains("| Threats and controls | Design | done; if not accepted: Changes to the design |");
	}

}
