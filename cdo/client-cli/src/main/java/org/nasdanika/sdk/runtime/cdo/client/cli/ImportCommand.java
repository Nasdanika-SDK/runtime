package org.nasdanika.sdk.runtime.cdo.client.cli;

import java.io.File;
import java.util.List;
import java.util.concurrent.Flow.Publisher;

import org.eclipse.emf.cdo.eresource.CDOResource;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.nasdanika.sdk.runtime.cdo.client.CDOContents;
import org.nasdanika.sdk.runtime.cdo.client.CDOSessionProvider;
import org.nasdanika.sdk.runtime.cli.ModuleVersionProvider;
import org.nasdanika.sdk.runtime.cli.ResourceSetMixIn;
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
 * Puts a model from a file into the repository.
 */
@Command(
		description = "Loads a model from a file into a resource",
		versionProvider = ModuleVersionProvider.class,
		mixinStandardHelpOptions = true,
		name = "import")
public class ImportCommand extends RepositoryCommand {

	@Parameters(index = "0", description = "File with the model, in any format known here")
	private File file;

	@Parameters(index = "1", description = "Path of the resource in the repository")
	private String path;

	@Option(names = "--replace", description = "Replaces the objects of the resource if there are any")
	private boolean replace;

	@Option(names = "--comment", description = "Comment of the commit")
	private String comment;

	@Mixin
	private ResourceSetMixIn resourceSetMixIn;

	@Override
	protected Integer execute(CDOSessionProvider sessions, Span span, Logger logger, Meter meter) {
		int count = sessions.inSession(session -> realmMixIn.createRealm(session).inTransaction(transaction -> {
			// Loaded for every attempt, because the objects move from the file to the repository
			Resource source = resourceSetMixIn.createResourceSet().getResource(URI.createFileURI(file.getAbsolutePath()), true);
			CDOResource target = CDOContents.getOrCreate(transaction, path);
			if (!target.getContents().isEmpty()) {
				if (!replace) {
					throw new IllegalArgumentException("There are objects in " + path + ". Use --replace to replace them");
				}
			}
			int size = source.getContents().size();
			CDOContents.replace(target, source);
			transaction.setCommitComment(comment == null ? "Import of " + file.getName() : comment);
			return size;
		}));
		spec.commandLine().getOut().println(count + " imported to " + path);
		return 0;
	}

	public static class Factory extends SubCommandCapabilityFactory<ImportCommand> {

		@Override
		protected Class<ImportCommand> getCommandType() {
			return ImportCommand.class;
		}

		@Override
		protected Publisher<ImportCommand> doCreateCommand(List<CommandLine> parentPath, Loader loader, Span span, Logger logger, Meter meter) {
			return Flows.of(new ImportCommand());
		}

	}

}
