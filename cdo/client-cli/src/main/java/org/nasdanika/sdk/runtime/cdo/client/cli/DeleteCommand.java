package org.nasdanika.sdk.runtime.cdo.client.cli;

import java.util.List;
import java.util.concurrent.Flow.Publisher;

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
import picocli.CommandLine.Parameters;

/**
 * Deletes a resource. The history keeps it.
 */
@Command(
		description = "Deletes a resource or a folder",
		versionProvider = ModuleVersionProvider.class,
		mixinStandardHelpOptions = true,
		name = "delete")
public class DeleteCommand extends RepositoryCommand {

	@Parameters(index = "0", description = "Path in the repository")
	private String path;

	@Override
	protected Integer execute(CDOSessionProvider sessions, Span span, Logger logger, Meter meter) throws Exception {
		return sessions.inSession(session -> realmMixIn.createRealm(session).inTransaction(transaction -> {
			CDOContents.delete(transaction.getResourceNode(path));
			return 0;
		}));
	}

	public static class Factory extends SubCommandCapabilityFactory<DeleteCommand> {

		@Override
		protected Class<DeleteCommand> getCommandType() {
			return DeleteCommand.class;
		}

		@Override
		protected Publisher<DeleteCommand> doCreateCommand(List<CommandLine> parentPath, Loader loader, Span span, Logger logger, Meter meter) {
			return Flows.of(new DeleteCommand());
		}

	}

}
