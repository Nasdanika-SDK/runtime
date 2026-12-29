package org.nasdanika.sdk.runtime.cdo.client.cli;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Flow.Publisher;

import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.cdo.view.CDOView;
import org.nasdanika.sdk.runtime.cdo.client.NotCommittedException;
import org.nasdanika.sdk.runtime.cli.ModuleVersionProvider;
import org.nasdanika.sdk.runtime.cli.SubCommandCapabilityFactory;
import org.nasdanika.sdk.runtime.common.waypoint.ReadWriteRealm;
import org.nasdanika.sdk.runtime.volume.http.RealmHttpHandler;
import org.nasdanika.sdk.runtime.common.flow.Flows;

import io.opentelemetry.api.logs.Logger;
import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.trace.Span;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import com.sun.net.httpserver.HttpServer;

/**
 * Serves the resources of a repository, see {@link ResourceEndpoints}.
 */
// tag::http[]
@Command(
		description = {
			"Serves resources over HTTP:",
			"GET, and with --writable PUT and DELETE.",
			"?format= with xmi, json, yml or yaml",
			"selects the format" },
		versionProvider = ModuleVersionProvider.class,
		mixinStandardHelpOptions = true,
		name = "http")
public class HttpCommand extends AbstractHttpCommand {

	@Option(
			names = "--writable",
			description = "Lets everybody who can reach the server change the repository")
	private boolean writable;

	@Option(
			names = "--format",
			description = {
				"Another format to offer, by its extension.",
				"Not one that runs what it reads,",
				"such as groovy" })
	private Set<String> formats = Set.of();

	@Override
	protected void createContexts(HttpServer server, ReadWriteRealm<CDOView, CDOTransaction> realm) {
		Set<String> allFormats = new HashSet<>(ResourceEndpoints.DATA_FORMATS);
		allFormats.addAll(formats);
		ResourceEndpoints endpoints = new ResourceEndpoints(allFormats);
		createContext(server, "/", new RealmHttpHandler<>(
				realm,
				endpoints::read, // <1>
				writable ? endpoints::write : null) { // <2>

			@Override
			protected Response answer(Request request) {
				try {
					return super.answer(request);
				} catch (NotCommittedException e) {
					if (e.isDataIntegrity()) { // <3>
						return Response.text(409, e.getMessage());
					}
					throw e;
				}
			}

		});
	}
	// end::http[]

	public static class Factory extends SubCommandCapabilityFactory<HttpCommand> {

		@Override
		protected Class<HttpCommand> getCommandType() {
			return HttpCommand.class;
		}

		@Override
		protected Publisher<HttpCommand> doCreateCommand(List<CommandLine> parentPath, Loader loader, Span span, Logger logger, Meter meter) {
			return Flows.of(new HttpCommand());
		}

	}

}
