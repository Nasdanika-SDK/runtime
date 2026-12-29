package org.nasdanika.sdk.runtime.cdo.client;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.eclipse.emf.cdo.common.branch.CDOBranch;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.cdo.util.CommitException;
import org.eclipse.emf.cdo.util.ConcurrentAccessException;
import org.eclipse.emf.cdo.util.ReferentialIntegrityException;
import org.eclipse.emf.cdo.view.CDOView;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.nasdanika.sdk.runtime.cdo.client.telemetry.CDOTelemetry;
import org.nasdanika.sdk.runtime.common.telemetry.Telemetry;
import org.nasdanika.sdk.runtime.common.waypoint.ConflictException;
import org.nasdanika.sdk.runtime.common.waypoint.ReadWriteRealm;
import org.nasdanika.sdk.runtime.common.waypoint.Realm;

import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.common.AttributesBuilder;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.Tracer;

/**
 * A branch of a repository as a realm: every command that reads gets a view of its own, and every
 * command that writes a transaction of its own, which is committed when the command returns and
 * dropped when it throws. Commands run on the calling thread, side by side, and share the session with
 * its cache.
 *
 * <p>
 * There is no lock at first. Transactions do not see each other's changes, and if two of them have
 * changed the same object, the second is refused, also if its command has learned about the first after it
 * has read the object. Its command is then issued again, as many
 * times as {@link Options#attempts()} allows, and fails with a {@link ConflictException} after that.
 * Commands that are issued again wait for each other, so that those of one realm do not get in each
 * other's way twice. With {@link Options#sequentialWrites()} they do so from the beginning, and conflict
 * only with those of others.
 *
 * <p>
 * The realm does not close the session.
 */
public class CDORealm implements ReadWriteRealm<CDOView, CDOTransaction> {

	/** How long to wait for what others have committed before a command is issued again. */
	private static final long UPDATE_TIMEOUT = TimeUnit.SECONDS.toMillis(10);

	/**
	 * @param branch The path of the branch, such as {@code MAIN/draft}. Null for the main branch
	 * @param attempts How many times to run a command that writes before a conflict is its failure
	 * @param sequentialWrites One command that writes at a time
	 * @param resourceSets Creates the resource set of a view. A {@code NasdanikaResourceSet} resolves
	 * references to models in files, and takes longer to create
	 */
	// tag::options[]
	public record Options(
			String branch,
			int attempts,
			boolean sequentialWrites,
			Supplier<? extends ResourceSet> resourceSets) {

		public static final Options DEFAULT = new Options(null, 1, false, ResourceSetImpl::new);
	// end::options[]

		public Options {
			Objects.requireNonNull(resourceSets, "resourceSets");
			if (attempts < 1) {
				throw new IllegalArgumentException("At least one attempt: " + attempts);
			}
		}

		public Options withBranch(String newBranch) {
			return new Options(newBranch, attempts, sequentialWrites, resourceSets);
		}

		public Options withAttempts(int newAttempts) {
			return new Options(branch, newAttempts, sequentialWrites, resourceSets);
		}

		public Options withSequentialWrites() {
			return new Options(branch, attempts, true, resourceSets);
		}

		public Options withResourceSets(Supplier<? extends ResourceSet> newResourceSets) {
			return new Options(branch, attempts, sequentialWrites, newResourceSets);
		}

	}

	private final CDOSession session;
	private final OpenTelemetry openTelemetry;
	private final Options options;
	private final ReentrantLock writeLock = new ReentrantLock();

	/**
	 * With the {@link Telemetry#current() current} OpenTelemetry.
	 */
	public CDORealm(CDOSession session) {
		this(session, Telemetry.current());
	}

	public CDORealm(CDOSession session, OpenTelemetry openTelemetry) {
		this(session, openTelemetry, Options.DEFAULT);
	}

	public CDORealm(CDOSession session, OpenTelemetry openTelemetry, Options options) {
		this.session = Objects.requireNonNull(session, "session");
		this.openTelemetry = Objects.requireNonNull(openTelemetry, "openTelemetry");
		this.options = Objects.requireNonNull(options, "options");
	}

	public CDOSession getSession() {
		return session;
	}

	private CDOBranch branch() {
		if (options.branch() == null) {
			return session.getBranchManager().getMainBranch();
		}
		CDOBranch branch = session.getBranchManager().getBranch(options.branch());
		if (branch == null) {
			throw new IllegalArgumentException("There is no branch " + options.branch() + " in " + session.getRepositoryInfo().getName());
		}
		return branch;
	}

	private Attributes attributes(CDOBranch branch) {
		AttributesBuilder attributes = Attributes.builder();
		CDOTelemetry.describe(session.getRepositoryInfo(), attributes);
		return attributes.put(CDOTelemetry.BRANCH, branch.getPathName()).build();
	}

	/**
	 * Runs the body in a new view of what was committed last, in a span, and closes the view. Commits
	 * of others show in the view while the body runs. One that needs everything to be of the same
	 * moment opens a view at a time, {@code session.openView(timeStamp)}.
	 */
	// tag::view[]
	public <T, E extends Throwable> T inView(CDOViewBody<T, E> body) throws E {
		CDOBranch branch = branch();
		Tracer tracer = Telemetry.tracer(openTelemetry);
		return Telemetry.inSpan(tracer, "CDORealm.inView", attributes(branch), _ -> {
			CDOView view = session.openView(branch.getHead(), options.resourceSets().get());
			try {
				return body.run(view);
			} finally {
				view.close();
			}
		});
	}
	// end::view[]

	/**
	 * Runs the body in a new transaction, in a span, and commits what it has changed, if anything.
	 *
	 * @throws ConflictException If somebody else has changed the same objects, on every attempt
	 */
	public <T, E extends Throwable> T inTransaction(CDOTransactionBody<T, E> body) throws E {
		CDOBranch branch = branch();
		return Telemetry.<T, E>inSpan(
				Telemetry.tracer(openTelemetry),
				"CDORealm.inTransaction",
				attributes(branch),
				span -> run(body, branch, span));
	}

	// tag::transaction[]
	private <T, E extends Throwable> T run(
			CDOTransactionBody<T, E> body, CDOBranch branch, Span span) throws E {
		boolean locked = false;
		try {
			for (int attempt = 1;; ++attempt) {
				if (!locked && (options.sequentialWrites() || attempt > 1)) {
					writeLock.lock(); // <1>
					locked = true;
				}
				CDOTransaction transaction = session.openTransaction(
						branch.getHead(), options.resourceSets().get());
				try {
					if (attempt > 1) {
						waitForOthers(transaction); // <2>
					}
					News news = News.of(transaction);
					T result = body.run(transaction);
					news.check(transaction); // <3>
					if (transaction.isDirty()) {
						committed(span, transaction.commit()); // <4>
					}
					return result;
				} catch (Throwable e) {
					if (!isConflict(transaction, e)) { // <5>
						throw CDORealm.<E>rethrow(e);
					}
					span.setAttribute(CDOTelemetry.CONFLICTS, attempt);
					if (attempt == options.attempts()) { // <6>
						throw new ConflictException("Changed by somebody else meanwhile", e);
					}
				} finally {
					transaction.close();
				}
			}
		} finally {
			if (locked) {
				writeLock.unlock();
			}
		}
	}
	// end::transaction[]

	/**
	 * Whether somebody else is the reason. Usually the repository says so when it refuses the commit. If
	 * the news about the other commit arrives while this one is being prepared, the failure is a
	 * different one, about an object that is gone for example. The same goes for the body.
	 */
	private boolean isConflict(CDOTransaction transaction, Throwable failure) {
		if (failure instanceof ConcurrentAccessException || failure instanceof News.OvertakenException) {
			return true;
		}
		if (failure instanceof CommitException) {
			waitForOthers(transaction);
			return transaction.hasConflict();
		}
		return failure instanceof RuntimeException
				&& !(failure instanceof ConflictException) // Of another realm that the body has used
				&& !transaction.isClosed()
				&& transaction.hasConflict();
	}

	/** What is not unchecked and not of the commit is what the body declares. */
	@SuppressWarnings("unchecked")
	private static <E extends Throwable> E rethrow(Throwable failure) throws E {
		switch (failure) {
			case RuntimeException e -> throw e;
			case Error e -> throw e;
			case ReferentialIntegrityException e -> throw new NotCommittedException("Not committed: referred to from " + sources(e), e);
			case CommitException e -> throw new NotCommittedException("Not committed: " + e.getMessage(), e);
			default -> throw (E) failure;
		}
	}

	/** Who refers to what would be gone. The transaction is still open. */
	private static String sources(ReferentialIntegrityException failure) {
		return failure.getXRefs().stream()
				.map(reference -> EcoreUtil.getURI(reference.getSourceObject()) + " " + reference.getSourceFeature().getName())
				.sorted()
				.collect(Collectors.joining(", "));
	}

	/**
	 * The refusal may arrive before the news of what others have committed. The next attempt would start
	 * from the same old state and be refused again.
	 */
	private void waitForOthers(CDOTransaction transaction) {
		CDOCommitInfo last = session.getCommitInfoManager().getCommitInfo(transaction.getBranch(), Long.MAX_VALUE, false); // Asks the repository
		if (last != null) {
			transaction.waitForUpdate(last.getTimeStamp(), UPDATE_TIMEOUT);
		}
	}

	private static void committed(Span span, CDOCommitInfo commit) {
		if (commit != null) {
			AttributesBuilder attributes = Attributes.builder();
			CDOTelemetry.describe(commit, attributes);
			span.setAllAttributes(attributes.build());
		}
	}

	// --- Realms ---

	private final Realm<CDOView> readRealm = new Realm<>() {

		@Override
		public void execute(Consumer<? super CDOView> command) {
			inView(view -> {
				command.accept(view);
				return null;
			});
		}

		@Override
		public <T> T apply(Function<? super CDOView, ? extends T> command) {
			return inView(command::apply);
		}

	};

	private final Realm<CDOTransaction> writeRealm = new Realm<>() {

		@Override
		public void execute(Consumer<? super CDOTransaction> command) {
			inTransaction(transaction -> {
				command.accept(transaction);
				return null;
			});
		}

		@Override
		public <T> T apply(Function<? super CDOTransaction, ? extends T> command) {
			return inTransaction(command::apply);
		}

	};

	@Override
	public Realm<CDOView> getReadRealm() {
		return readRealm;
	}

	@Override
	public Realm<CDOTransaction> getWriteRealm() {
		return writeRealm;
	}

}
