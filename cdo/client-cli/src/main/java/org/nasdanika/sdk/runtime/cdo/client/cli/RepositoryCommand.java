package org.nasdanika.sdk.runtime.cdo.client.cli;

import org.nasdanika.sdk.runtime.cdo.client.CDOSessionProvider;
import org.nasdanika.sdk.runtime.cli.CommandBase;
import org.nasdanika.sdk.runtime.cli.Parent;

import io.opentelemetry.api.logs.Logger;
import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.trace.Span;
import picocli.CommandLine.Mixin;

/**
 * A command that does something with the repository of its parent, and closes the connection when it is
 * done.
 */
// tag::repository[]
public abstract class RepositoryCommand extends CommandBase {

	@Parent
	protected CDOSessionProvider sessions; // <1>

	@Mixin
	protected RealmMixIn realmMixIn; // <2>

	protected abstract Integer execute(
			CDOSessionProvider sessions, Span span, Logger logger, Meter meter) throws Exception;

	@Override
	protected final Integer execute(Span span, Logger logger, Meter meter) throws Exception {
		try {
			return execute(sessions, span, logger, meter);
		} finally {
			sessions.close();
		}
	}

}
// end::repository[]
