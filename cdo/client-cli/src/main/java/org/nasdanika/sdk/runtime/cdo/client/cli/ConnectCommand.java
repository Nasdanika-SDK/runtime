package org.nasdanika.sdk.runtime.cdo.client.cli;

import java.util.List;
import java.util.concurrent.Flow.Publisher;

import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.CDOSessionProvider;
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
import picocli.CommandLine.Parameters;

/**
 * A repository of a server.
 */
// tag::connect[]
@Command(
		description = "Connects to a repository of a server",
		versionProvider = ModuleVersionProvider.class,
		mixinStandardHelpOptions = true,
		name = "connect")
public class ConnectCommand extends SessionProviderCommand {

	@Parent
	private CDOCommand cdo; // <1>

	@Parameters(
			index = "0",
			description = {
				"Address of the repository,",
				"such as tcp://localhost:2036/library,",
				"or ssl://... for TLS" })
	private String address;

	@Mixin
	private CredentialsMixIn credentials;

	@Option(
			names = "--no-propagation",
			description = {
				"Do not send trace identifiers. Needed",
				"for a CDO server that is not",
				"one of the runtime's" })
	private boolean noPropagation;

	@Override
	protected CDOSessionProvider createSessionProvider() { // <2>
		CDOClient.Builder builder = CDOClient.builder(address)
				.propagation(!noPropagation);
		if (credentials.getUser() != null) {
			builder.credentials(credentials.getUser(), credentials.getPassword());
		}
		return builder.build();
	}
	// end::connect[]

	public static class Factory extends SubCommandCapabilityFactory<ConnectCommand> {

		@Override
		protected Class<ConnectCommand> getCommandType() {
			return ConnectCommand.class;
		}

		@Override
		protected Publisher<ConnectCommand> doCreateCommand(List<CommandLine> parentPath, Loader loader, Span span, Logger logger, Meter meter) {
			return Flows.of(new ConnectCommand());
		}

	}

}
