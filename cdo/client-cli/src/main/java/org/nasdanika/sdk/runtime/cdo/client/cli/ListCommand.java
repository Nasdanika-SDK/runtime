package org.nasdanika.sdk.runtime.cdo.client.cli;

import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.Flow.Publisher;

import org.eclipse.emf.cdo.eresource.CDOResource;
import org.nasdanika.sdk.runtime.cdo.client.CDOContents;
import org.nasdanika.sdk.runtime.cdo.client.CDOSessionProvider;
import org.nasdanika.sdk.runtime.cli.ModuleVersionProvider;
import org.nasdanika.sdk.runtime.cli.SubCommandCapabilityFactory;
import org.nasdanika.sdk.runtime.common.flow.Flows;

import io.opentelemetry.api.logs.Logger;
import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.trace.Span;
import picocli.CommandLine;
import picocli.CommandLine.Command;

/**
 * Prints what is in the repository.
 */
// tag::list[]
@Command(
		description = "Lists resources, with the number of root objects",
		versionProvider = ModuleVersionProvider.class,
		mixinStandardHelpOptions = true,
		name = "list")
public class ListCommand extends RepositoryCommand {

	@Override
	protected Integer execute(CDOSessionProvider sessions, Span span, Logger logger, Meter meter) {
		PrintWriter out = spec.commandLine().getOut();
		return sessions.inSession(session -> realmMixIn.createRealm(session).inView(view -> { // <1>
			for (CDOResource resource: CDOContents.resources(view)) {
				out.println(resource.getPath() + "\t" + resource.getContents().size());
			}
			out.flush();
			return 0;
		}));
	}
	// end::list[]

	public static class Factory extends SubCommandCapabilityFactory<ListCommand> {

		@Override
		protected Class<ListCommand> getCommandType() {
			return ListCommand.class;
		}

		@Override
		protected Publisher<ListCommand> doCreateCommand(List<CommandLine> parentPath, Loader loader, Span span, Logger logger, Meter meter) {
			return Flows.of(new ListCommand());
		}

	}

}
