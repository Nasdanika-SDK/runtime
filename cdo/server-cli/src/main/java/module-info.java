import org.nasdanika.sdk.runtime.cdo.server.cli.LocalCommand;
import org.nasdanika.sdk.runtime.cdo.server.cli.ServerCommand;
import org.nasdanika.sdk.runtime.cdo.server.cli.UserCommand;
import org.nasdanika.sdk.runtime.common.capability.CapabilityFactory;

/**
 * Commands that run a server, for other processes or only for the command line itself.
 */
module org.nasdanika.sdk.runtime.cdo.server.cli {

	exports org.nasdanika.sdk.runtime.cdo.server.cli;

	requires transitive org.nasdanika.sdk.runtime.cdo.client.cli;
	requires transitive org.nasdanika.sdk.runtime.cdo.server;
	requires org.nasdanika.sdk.runtime.cdo.server.h2;

	opens org.nasdanika.sdk.runtime.cdo.server.cli;

	provides CapabilityFactory with
			LocalCommand.Factory,
			ServerCommand.Factory,
			UserCommand.Factory;

}
