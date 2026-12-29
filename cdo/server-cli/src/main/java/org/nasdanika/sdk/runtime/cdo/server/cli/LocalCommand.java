package org.nasdanika.sdk.runtime.cdo.server.cli;

import java.util.List;
import java.util.concurrent.Flow.Publisher;

import org.eclipse.emf.cdo.session.CDOSession;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.CDOSessionProvider;
import org.nasdanika.sdk.runtime.cdo.client.cli.CDOCommand;
import org.nasdanika.sdk.runtime.cdo.client.cli.SessionProviderCommand;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cli.ModuleVersionProvider;
import org.nasdanika.sdk.runtime.cli.Parent;
import org.nasdanika.sdk.runtime.cli.SubCommandCapabilityFactory;
import org.nasdanika.sdk.runtime.common.flow.Flows;

import io.opentelemetry.api.logs.Logger;
import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.trace.Span;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Mixin;

/**
 * A repository without a server to connect to: client and server are in the process of the command
 * line, and the database is a file or a database server.
 */
// tag::local[]
@Command(
		description = "Opens a repository in this process",
		versionProvider = ModuleVersionProvider.class,
		mixinStandardHelpOptions = true,
		name = "local")
public class LocalCommand extends SessionProviderCommand {

	@Parent
	private CDOCommand cdo;

	@Mixin
	private DatabaseMixIn databaseMixIn;

	@Override
	protected CDOSessionProvider createSessionProvider() {
		CDOServer server = databaseMixIn.addTo(CDOServer.builder()).start();
		CDOClient client = server.client(databaseMixIn.getRepository()).build();
		return new CDOSessionProvider() {

			@Override
			public CDOSession openSession() {
				return client.openSession();
			}

			@Override
			public void close() {
				client.close();
				server.close();
			}

		};
	}
	// end::local[]

	public static class Factory extends SubCommandCapabilityFactory<LocalCommand> {

		@Override
		protected Class<LocalCommand> getCommandType() {
			return LocalCommand.class;
		}

		@Override
		protected Publisher<LocalCommand> doCreateCommand(List<CommandLine> parentPath, Loader loader, Span span, Logger logger, Meter meter) {
			return Flows.of(new LocalCommand());
		}

	}

}
