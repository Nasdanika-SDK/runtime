import org.nasdanika.sdk.runtime.cdo.client.cli.CDOCommand;
import org.nasdanika.sdk.runtime.cdo.client.cli.ConnectCommand;
import org.nasdanika.sdk.runtime.cdo.client.cli.DeleteCommand;
import org.nasdanika.sdk.runtime.cdo.client.cli.HttpCommand;
import org.nasdanika.sdk.runtime.cdo.client.cli.ImportCommand;
import org.nasdanika.sdk.runtime.cdo.client.cli.ListCommand;
import org.nasdanika.sdk.runtime.cdo.client.cli.LogCommand;
import org.nasdanika.sdk.runtime.cdo.client.cli.ResourceCommand;
import org.nasdanika.sdk.runtime.common.capability.CapabilityFactory;

/**
 * Commands that work with a repository.
 */
module org.nasdanika.sdk.runtime.cdo.client.cli {

	exports org.nasdanika.sdk.runtime.cdo.client.cli;

	requires transitive org.nasdanika.sdk.runtime.cdo.client;
	requires transitive org.nasdanika.sdk.runtime.cli;
	requires transitive org.nasdanika.sdk.runtime.volume;
	requires org.eclipse.emf.ecore.xmi;

	opens org.nasdanika.sdk.runtime.cdo.client.cli;

	provides CapabilityFactory with
			CDOCommand.Factory,
			ConnectCommand.Factory,
			ListCommand.Factory,
			ResourceCommand.Factory,
			ImportCommand.Factory,
			DeleteCommand.Factory,
			LogCommand.Factory,
			HttpCommand.Factory;

}
