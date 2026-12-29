package org.nasdanika.sdk.runtime.cdo.server.cli;

import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.Flow.Publisher;

import org.nasdanika.sdk.runtime.cdo.client.cli.CDOCommand;
import org.nasdanika.sdk.runtime.cdo.client.cli.Shutdown;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.UsersFile;
import org.nasdanika.sdk.runtime.cli.CommandBase;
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
import picocli.CommandLine.Option;
import picocli.CommandLine.ParameterException;

/**
 * Runs a server until it is told to stop.
 */
@Command(
		description = {
			"Runs a server with a repository",
			"until exit or Ctrl+C" },
		versionProvider = ModuleVersionProvider.class,
		mixinStandardHelpOptions = true,
		name = "server")
public class ServerCommand extends CommandBase {

	@Parent
	private CDOCommand cdo;

	@Mixin
	private DatabaseMixIn databaseMixIn;

	@Option(
			names = "--listen",
			defaultValue = "tcp://localhost:2036",
			description = {
				"Address to listen to, several times",
				"for several. tcp://0.0.0.0:2036 is for",
				"other computers, ssl://... for TLS.",
				"Default is ${DEFAULT-VALUE}" })
	private List<String> addresses;

	@Option(
			names = "--users",
			description = {
				"File with the users, see the command user.",
				"Without it nobody is asked who they are" })
	private Path users;

	// tag::server[]
	@Override
	protected Integer execute(Span span, Logger logger, Meter meter) {
		CDOServer.Builder builder = databaseMixIn.addTo(CDOServer.builder());
		addresses.forEach(builder::listen);
		if (users != null) {
			if (!Files.exists(users)) {
				throw new ParameterException(spec.commandLine(), "There is no file " + users + ". The command user creates it");
			}
			builder.users(new UsersFile(users)); // <1>
		}
		try (Shutdown shutdown = new Shutdown(); CDOServer server = builder.start()) {
			PrintWriter out = spec.commandLine().getOut();
			for (String address: server.getAddresses()) {
				out.println("Serving at " + address + "/" + databaseMixIn.getRepository());
			}
			if (users == null) {
				out.println("Nobody is asked for a password: everybody who reaches it may do everything");
			}
			out.println("To stop, type exit");
			out.flush();
			shutdown.await(); // <2>
		}
		return 0;
	}
	// end::server[]

	public static class Factory extends SubCommandCapabilityFactory<ServerCommand> {

		@Override
		protected Class<ServerCommand> getCommandType() {
			return ServerCommand.class;
		}

		@Override
		protected Publisher<ServerCommand> doCreateCommand(List<CommandLine> parentPath, Loader loader, Span span, Logger logger, Meter meter) {
			return Flows.of(new ServerCommand());
		}

	}

}
