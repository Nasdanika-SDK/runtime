package org.nasdanika.sdk.runtime.cdo.client.cli;

import java.io.PrintWriter;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.Flow;
import java.util.concurrent.Flow.Publisher;

import org.eclipse.emf.cdo.common.branch.CDOBranch;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.eclipse.emf.cdo.session.CDOSession;
import org.nasdanika.sdk.runtime.cdo.client.CDOCommits;
import org.nasdanika.sdk.runtime.cdo.client.CDOSessionProvider;
import org.nasdanika.sdk.runtime.cdo.client.CDOTaskSubscriber;
import org.nasdanika.sdk.runtime.cli.ModuleVersionProvider;
import org.nasdanika.sdk.runtime.cli.SubCommandCapabilityFactory;
import org.nasdanika.sdk.runtime.common.flow.Flows;

import io.opentelemetry.api.logs.Logger;
import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.trace.Span;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

/**
 * Prints commits: those of the past, and with {@code --follow} new ones as they are made.
 */
@Command(
		description = "Prints commits, the oldest first",
		versionProvider = ModuleVersionProvider.class,
		mixinStandardHelpOptions = true,
		name = "log")
public class LogCommand extends RepositoryCommand {

	@Option(
			names = "--since",
			description = "Time stamp of a commit, as printed. Prints those after it")
	private long since;

	@Option(
			names = "--follow",
			description = "Goes on with new commits until exit or Ctrl+C")
	private boolean follow;

	@Override
	protected Integer execute(CDOSessionProvider sessions, Span span, Logger logger, Meter meter) {
		return sessions.inSession(session -> {
			String path = realmMixIn.getOptions().branch();
			CDOBranch branch = path == null ? session.getBranchManager().getMainBranch() : session.getBranchManager().getBranch(path);
			if (branch == null) {
				throw new IllegalArgumentException("There is no branch " + path);
			}
			if (follow) {
				follow(session, branch);
			} else {
				session.getCommitInfoManager().getCommitInfos(branch, since + 1, null, null, Integer.MAX_VALUE, this::print);
			}
			return 0;
		});
	}

	private void follow(CDOSession session, CDOBranch branch) {
		try (Shutdown shutdown = new Shutdown();
				CDOCommits commits = new CDOCommits(session, branch, since, CDOTaskSubscriber.VIRTUAL_THREADS)) {
			commits.subscribe(new Flow.Subscriber<>() {

				private Flow.Subscription subscription;

				@Override
				public void onSubscribe(Flow.Subscription newSubscription) {
					subscription = newSubscription;
					subscription.request(1);
				}

				@Override
				public void onNext(CDOCommitInfo commit) {
					print(commit);
					subscription.request(1);
				}

				@Override
				public void onError(Throwable throwable) {
					shutdown.request(throwable.toString());
				}

				@Override
				public void onComplete() {
					shutdown.request("The connection is closed");
				}

			});
			shutdown.await();
		}
	}

	private void print(CDOCommitInfo commit) {
		PrintWriter out = spec.commandLine().getOut();
		out.println(String.join("\t",
				String.valueOf(commit.getTimeStamp()),
				Instant.ofEpochMilli(commit.getTimeStamp()).toString(),
				commit.getUserID() == null ? "" : commit.getUserID(),
				"+" + commit.getNewObjects().size() + " ~" + commit.getChangedObjects().size() + " -" + commit.getDetachedObjects().size(),
				commit.getComment() == null ? "" : commit.getComment()));
		out.flush();
	}

	public static class Factory extends SubCommandCapabilityFactory<LogCommand> {

		@Override
		protected Class<LogCommand> getCommandType() {
			return LogCommand.class;
		}

		@Override
		protected Publisher<LogCommand> doCreateCommand(List<CommandLine> parentPath, Loader loader, Span span, Logger logger, Meter meter) {
			return Flows.of(new LogCommand());
		}

	}

}
