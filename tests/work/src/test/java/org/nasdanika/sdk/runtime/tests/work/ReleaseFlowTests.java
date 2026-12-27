package org.nasdanika.sdk.runtime.tests.work;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.explorer.Explorer;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity;
import org.nasdanika.sdk.runtime.models.core.flow.Activity;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.util.FlowSupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;
import org.nasdanika.sdk.runtime.models.core.work.Dependency;
import org.nasdanika.sdk.runtime.tui.Screenshots;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.markdown.GfmContext;

import dev.tamboui.buffer.Buffer;
import dev.tamboui.terminal.Frame;

/**
 * How the runtime is released, and the next release that is made from it. The document of the flow is
 * written to {@code target/report/release.md}, and that of the next release beside it.
 */
class ReleaseFlowTests {

	static final Path REPORT = Path.of("target", "report");

	/** The root of the repository, whose files the flow names. */
	static final Path ROOT = Path.of("..", "..");

	static Work release;
	static Flow flow;
	static WorkVolume volume;

	@BeforeAll
	static void create() throws IOException {
		release = RuntimeRelease.next();
		flow = (Flow) release.getDefinition();
		volume = new WorkVolume(release);
		Files.createDirectories(REPORT);
	}

	static Work work(String path) {
		return (Work) volume.content(path);
	}

	static List<Activity> steps(Flow flow) {
		List<Activity> ret = new ArrayList<>();
		for (AbstractActivity activity: flow.getActivities()) {
			if (activity instanceof Flow inner) {
				ret.addAll(steps(inner));
			} else {
				ret.add((Activity) activity);
			}
		}
		return ret;
	}

	@Test
	void everyStepGetsWhatItNeeds() {
		assertThat(FlowSupport.check(flow)).isEmpty();
		assertThat(KeySupport.check(flow)).isEmpty();
		assertThat(KeySupport.check(release)).isEmpty();
	}

	@Test
	void everyStepIsDescribedAndTheMaintainerAnswersForIt() {
		assertThat(steps(flow)).hasSizeGreaterThan(25).allSatisfy(step -> {
			assertThat(step.getDocumentationText()).as(step.getName()).isNotBlank();
			assertThat(WorkSupport.actors(step, "Accountable", null)).as(step.getName()).extracting(actor -> actor.getId()).containsExactly("maintainer");
		});
		assertThat(steps(flow)).filteredOn(step -> step.getAttributes().get(ReleaseFlow.QUESTION) != null).hasSizeGreaterThan(10);
	}

	@Test
	void theFilesThatTheStepsComeFromAreThere() {
		assertThat(steps(flow)).flatExtracting(Activity::getMarkers).extracting(marker -> marker.getLocation())
				.filteredOn(location -> location.matches("[\\w.][\\w./-]*") && (location.contains("/") || location.endsWith(".xml")))
				.hasSizeGreaterThan(8)
				.allSatisfy(location -> assertThat(ROOT.resolve(location)).exists());
	}

	/** Nothing is published before the books have been looked at, and nothing goes to readers before there are modules. */
	@Test
	void nothingIsPublishedBeforeTheChecks() {
		assertThat(before("4 Tag and Maven Central")).contains("Build and check", "Books and release notes", "Decide and prepare");
		assertThat(before("5 Books and announcement")).contains("Tag and Maven Central");
		assertThat(before("4 Tag and Maven Central/4.2 Maven Central")).containsExactly("Commit and tag");
		assertThat(before("5 Books and announcement/5.6 Announcement")).contains("GitHub release", "Web sites", "Leanpub");
		// The books print what these make
		assertThat(before("3 Build and check/3.4 Release build")).contains("Version and identifiers", "DOI", "ISBN");
	}

	/** The names of the work beside some work that has to end before it, directly or not. */
	static List<String> before(String path) {
		List<Work> ret = new ArrayList<>();
		collect(work(path), ret);
		return ret.stream().map(Work::getName).toList();
	}

	private static void collect(Work work, List<Work> accumulator) {
		for (Dependency dependency: work.getDependencies()) {
			Work predecessor = (Work) dependency.getPredecessor();
			if (!accumulator.contains(predecessor)) {
				accumulator.add(predecessor);
				collect(predecessor, accumulator);
			}
		}
	}

	/** Corrections are in the flow, and a release has work for them when there is something to correct. */
	@Test
	void theNextReleaseIsPlannedWithoutFailures() {
		List<String> planned = release.getAllWork().stream().map(work -> work.getName()).toList();
		assertThat(planned).contains("Reading", "Release build", "Maven Central").doesNotContain("Corrections", "Fix", "Correct what was refused", "Rename, or hold back");
		assertThat(release.getWork()).extracting(work -> work.getName()).containsExactly("Decide and prepare", "Books and release notes",
				"Build and check", "Tag and Maven Central", "Books and announcement", "Next version");
	}

	@Test
	void theFlowIsADocument() throws IOException {
		StringBuilder out = new StringBuilder();
		new FlowDocument<>(Kinds.of(GfmContext.class)).document(flow).render(new GfmContext(out));
		Files.writeString(REPORT.resolve("release.md"), out);
		assertThat(out).startsWith("# Release of the SDK Runtime").contains("## To confirm").contains("### Maven Central").contains("Push; if refused: Correct what was refused");
		assertThat(out).contains("| Maintainer | Decides what is released"); // Making the release leaves the flow as it was
		assertThat(out).contains("Who: Coding assistant. Maintainer answers for it").contains("Who: Maintainer, with Build");
		assertThat(out).contains("Last done: 2026-11-06");

		StringBuilder next = new StringBuilder();
		new WorkViews<>(Kinds.of(GfmContext.class), release, RuntimeRelease.PLANNED_ON).view(release).render(new GfmContext(next));
		Files.writeString(REPORT.resolve("release-next.md"), next);
		assertThat(next).startsWith("# Runtime " + RuntimeRelease.VERSION);
	}

	@Test
	void theNextReleaseIsInTheExplorer() throws IOException {
		Explorer<Object> explorer = WorkExplorerMain.explorer(release, RuntimeRelease.PLANNED_ON);
		for (String[] shot: new String[][] { { ".", "release" }, { "3 Build and check", "release-build" }, { "4 Tag and Maven Central/4.2 Maven Central", "release-central" },
				{ "Flow/Tag and Maven Central/Maven Central", "release-step" } }) {
			assertThat(explorer.select(shot[0])).as(shot[0]).isTrue();
			Buffer buffer = Screenshots.buffer(170, 60);
			explorer.render(Frame.forTesting(buffer));
			Files.createDirectories(WorkExplorerTests.SCREENSHOTS);
			Screenshots.write(buffer, "Nasdanika Explorer: " + release.getName(), WorkExplorerTests.SCREENSHOTS.resolve(shot[1] + ".svg"));
			Files.writeString(WorkExplorerTests.SCREENSHOTS.resolve(shot[1] + ".txt"), Screenshots.text(buffer));
			assertThat(explorer.getStatus()).doesNotStartWith("Error");
		}
		// The work says how it is done, and not only the step it is made from
		assertThat(Files.readString(WorkExplorerTests.SCREENSHOTS.resolve("release-central.txt"))).contains("How: The build again, from the tag").contains("Command: mvn clean deploy");
	}

	/** Saved, it can be worked on: the stages of its steps are in files. */
	@Test
	void theNextReleaseIsSavedAndReadBack() throws IOException {
		Work saved = RuntimeRelease.next();
		Path directory = Path.of("target", "next-release");
		WorkFiles.save(saved, directory);
		Work loaded = WorkFiles.load(directory);
		assertThat(loaded.getAllWork()).hasSameSizeAs(release.getAllWork());
		assertThat(((Flow) loaded.getDefinition()).getActivities()).hasSize(6);
		assertThat(steps((Flow) loaded.getDefinition())).flatExtracting(Activity::getMarkers).hasSameSizeAs(steps(flow).stream().flatMap(step -> step.getMarkers().stream()).toList());
	}

}
