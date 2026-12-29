package org.nasdanika.sdk.runtime.cdo.client.cli;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Flow.Publisher;

import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.cdo.client.CDOContents;
import org.nasdanika.sdk.runtime.cdo.client.CDOSessionProvider;
import org.nasdanika.sdk.runtime.cli.CommandGroup;
import org.nasdanika.sdk.runtime.cli.ExecutionSupplier;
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
import picocli.CommandLine.Parameters;

/**
 * Gives the objects of a resource to a sub-command that takes objects, such as {@code save}. They are
 * copies, because the view they come from is closed by then.
 */
// tag::resource[]
@Command(
		description = "Takes the objects of a resource for a sub-command, such as save",
		versionProvider = ModuleVersionProvider.class,
		mixinStandardHelpOptions = true,
		name = "resource")
public class ResourceCommand extends CommandGroup implements ExecutionSupplier<Collection<EObject>> {

	@Parent
	private CDOSessionProvider sessions;

	@Mixin
	private RealmMixIn realmMixIn;

	@Parameters(index = "0", description = "Path of the resource in the repository")
	private String path;

	@Override
	public Collection<EObject> get(Span span, Logger logger, Meter meter) {
		try {
			return sessions.inSession(session -> realmMixIn.createRealm(session).inView(view -> {
				if (!view.hasResource(path)) {
					throw new IllegalArgumentException("There is no resource " + path);
				}
				return CDOContents.copy(view.getResource(path).getContents());
			}));
		} finally {
			sessions.close();
		}
	}
	// end::resource[]

	public static class Factory extends SubCommandCapabilityFactory<ResourceCommand> {

		@Override
		protected Class<ResourceCommand> getCommandType() {
			return ResourceCommand.class;
		}

		@Override
		protected Publisher<ResourceCommand> doCreateCommand(List<CommandLine> parentPath, Loader loader, Span span, Logger logger, Meter meter) {
			return Flows.of(new ResourceCommand());
		}

	}

}
