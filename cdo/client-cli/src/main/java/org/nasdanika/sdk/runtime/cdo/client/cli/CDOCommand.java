package org.nasdanika.sdk.runtime.cdo.client.cli;

import java.util.List;
import java.util.concurrent.Flow.Publisher;

import org.nasdanika.sdk.runtime.cli.CommandGroup;
import org.nasdanika.sdk.runtime.cli.ModuleVersionProvider;
import org.nasdanika.sdk.runtime.cli.Parent;
import org.nasdanika.sdk.runtime.cli.RootCommand;
import org.nasdanika.sdk.runtime.cli.SubCommandCapabilityFactory;
import org.nasdanika.sdk.runtime.common.flow.Flows;

import io.opentelemetry.api.logs.Logger;
import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.trace.Span;
import picocli.CommandLine;
import picocli.CommandLine.Command;

/**
 * Groups the commands about repositories.
 */
@Command(
		description = "Models in CDO repositories",
		versionProvider = ModuleVersionProvider.class,
		mixinStandardHelpOptions = true,
		name = "cdo")
public class CDOCommand extends CommandGroup {

	@Parent
	private RootCommand root;

	public static class Factory extends SubCommandCapabilityFactory<CDOCommand> {

		@Override
		protected Class<CDOCommand> getCommandType() {
			return CDOCommand.class;
		}

		@Override
		protected Publisher<CDOCommand> doCreateCommand(List<CommandLine> parentPath, Loader loader, Span span, Logger logger, Meter meter) {
			return Flows.of(new CDOCommand());
		}

	}

}
