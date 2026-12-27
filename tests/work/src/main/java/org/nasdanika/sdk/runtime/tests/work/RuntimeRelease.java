package org.nasdanika.sdk.runtime.tests.work;

import java.time.LocalDate;

import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.FlowSupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;

/**
 * The next release of the runtime as work, made from {@link ReleaseFlow}: the same steps, with what is
 * different this time. It has no dates, because none is set.
 */
public final class RuntimeRelease {

	/** The version that the main branch is on the way to. */
	public static final String VERSION = "2027.2.0";

	/** The day the work was made from the flow. */
	public static final LocalDate PLANNED_ON = LocalDate.of(2026, 12, 27);

	private RuntimeRelease() {
	}

	/** The next release, as of the day it was planned. */
	public static Work next() {
		Flow flow = ReleaseFlow.create();
		Work release = FlowSupport.instantiate(flow);
		release.setName("Runtime " + VERSION);
		release.setId("runtime-" + DemoProject.slug(VERSION));
		release.setDocumentation("The next release of the SDK Runtime, after 2026.11.0. The date is not set.");

		staff(release, flow);
		Lifecycle lifecycle = DemoProject.lifecycle();
		Stage planned = lifecycle.getStages().getFirst();
		release.getLifecycles().add(lifecycle);
		DemoProject.moved(release, planned, PLANNED_ON);
		for (var work: release.getAllWork()) {
			work.getLifecycles().add(lifecycle);
			DemoProject.moved((Work) work, planned, PLANNED_ON);
		}

		thisTime(release);
		AccountingSupport.identify(release);
		AccountingSupport.identify(lifecycle);
		return release;
	}

	private static void staff(Work release, Flow flow) {
		for (AbstractActor position: flow.getActors()) {
			Actor actor = RoleFactory.eINSTANCE.createActor();
			actor.setId(position.getId());
			actor.setName("maintainer".equals(position.getId()) ? "Pavel Vlasov" : ((Actor) position).getName());
			actor.setDocumentation(((Actor) position).getDocumentationText()); // The text, because the document is a part of the position
			release.getActors().add(actor);
			WorkSupport.staff(release, position, actor);
		}
	}

	/** What the difference from the tag rel-2026.11.0 says about the steps, as of the day of the plan. */
	private static void thisTime(Work release) {
		Work prepare = DemoProject.find(release, "Decide and prepare");
		note(prepare, "Dependencies and plugins", "They were updated on 2026-12-23. What is newer by the time of the release is a decision.");
		note(prepare, "Names that will be permanent", """
				Twelve modules are new, and their names are not on Maven Central yet: commander, explorer, \
				tui, widget, models/core-book, models/document, models/markdown, models/svg/chart, and the \
				two modules of widgets each under models/html and models/react. The packages of \
				models/core have namespace URIs that are new as well.""");
		Work books = DemoProject.find(release, "Books and release notes");
		note(books, "Zephyr Books", "Three are new: Core Model, Markdown Model and Widgets. There were 17 in 2026.11.0.");
		Work channels = DemoProject.find(release, "Books and announcement");
		note(channels, "Web sites", "Three books need a row on the index pages, and entries in llms.txt and sitemap.xml.");
		Work build = DemoProject.find(release, "Build and check");
		note(build, "Release build", """
				In a rehearsal on 2026-12-27, without signing, the Javadoc jar of the module tui was empty: \
				Javadoc does not see the packages that the build file exports to the module.""");
		note(build, "Version and identifiers", "The 75 backup files of the previous release go before the version is set.");
	}

	private static void note(Work phase, String step, String documentation) {
		DemoProject.find(phase, step).setDocumentation(documentation);
	}

}
