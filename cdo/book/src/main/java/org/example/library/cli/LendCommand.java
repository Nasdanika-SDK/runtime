package org.example.library.cli;

import java.util.List;
import java.util.concurrent.Flow.Publisher;

import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.example.library.Book;
import org.example.library.Library;
import org.nasdanika.sdk.runtime.cdo.client.CDOSessionProvider;
import org.nasdanika.sdk.runtime.cdo.client.cli.RepositoryCommand;
import org.nasdanika.sdk.runtime.cli.SubCommandCapabilityFactory;
import org.nasdanika.sdk.runtime.common.flow.Flows;

import io.opentelemetry.api.logs.Logger;
import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.trace.Span;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

/**
 * A command of the application: lends a book.
 */
// tag::lend[]
@Command(name = "lend", description = "Lends a book", mixinStandardHelpOptions = true)
public class LendCommand extends RepositoryCommand { // <1>

	@Parameters(index = "0", description = "Path of the library")
	private String path;

	@Parameters(index = "1", description = "Title of the book")
	private String title;

	@Override
	protected Integer execute(
			CDOSessionProvider sessions, Span span, Logger logger, Meter meter) {
		return sessions.inSession(session ->
				realmMixIn.createRealm(session).inTransaction(this::lend)); // <2>
	}

	private int lend(CDOTransaction transaction) {
		Library library = (Library) transaction.getResource(path)
				.getContents().getFirst();
		for (Book book: library.getBooks()) {
			if (title.equals(book.getTitle()) && book.getCopies() > 0) {
				book.setCopies(book.getCopies() - 1);
				return 0;
			}
		}
		return 1; // <3>
	}
	// end::lend[]

	// tag::factory[]
	public static class Factory extends SubCommandCapabilityFactory<LendCommand> {

		@Override
		protected Class<LendCommand> getCommandType() {
			return LendCommand.class;
		}

		@Override
		protected Publisher<LendCommand> doCreateCommand(
				List<CommandLine> parentPath,
				Loader loader,
				Span span,
				Logger logger,
				Meter meter) {
			return Flows.of(new LendCommand());
		}

	}
	// end::factory[]

}
