package org.nasdanika.sdk.runtime.cdo.server.cli;

import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.Flow.Publisher;

import org.nasdanika.sdk.runtime.cdo.client.cli.CDOCommand;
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
import picocli.CommandLine.Option;
import picocli.CommandLine.ParameterException;
import picocli.CommandLine.Parameters;

/**
 * Adds and removes users of a server.
 */
@Command(
		description = "Adds, changes or removes a user of a server",
		versionProvider = ModuleVersionProvider.class,
		mixinStandardHelpOptions = true,
		name = "user")
public class UserCommand extends CommandBase {

	@Parent
	private CDOCommand cdo;

	@Parameters(index = "0", description = "File with the users. Created if it does not exist")
	private Path file;

	@Parameters(index = "1", description = "Name of the user")
	private String name;

	@Option(
			names = "--password",
			arity = "0..1",
			interactive = true,
			defaultValue = "${env:CDO_PASSWORD}",
			description = {
				"Password. Asked for on the console",
				"if there is no value. Taken from",
				"the environment variable CDO_PASSWORD",
				"if there is no option" })
	private char[] password;

	@Option(names = "--administrator", description = "May set the passwords of others")
	private boolean administrator;

	@Option(names = "--remove", description = "Removes the user")
	private boolean remove;

	@Override
	protected Integer execute(Span span, Logger logger, Meter meter) {
		UsersFile users = new UsersFile(file);
		if (remove) {
			if (!users.remove(name)) {
				throw new ParameterException(spec.commandLine(), "There is no user " + name);
			}
			return 0;
		}
		if (password == null || password.length == 0) {
			throw new ParameterException(spec.commandLine(), "A user needs a password: use --password");
		}
		users.put(name, password, administrator || users.isAdministrator(name));
		return 0;
	}

	public static class Factory extends SubCommandCapabilityFactory<UserCommand> {

		@Override
		protected Class<UserCommand> getCommandType() {
			return UserCommand.class;
		}

		@Override
		protected Publisher<UserCommand> doCreateCommand(List<CommandLine> parentPath, Loader loader, Span span, Logger logger, Meter meter) {
			return Flows.of(new UserCommand());
		}

	}

}
