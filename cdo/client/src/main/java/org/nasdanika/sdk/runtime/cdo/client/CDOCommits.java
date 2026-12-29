package org.nasdanika.sdk.runtime.cdo.client;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.Flow;

import org.eclipse.emf.cdo.common.branch.CDOBranch;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.emf.cdo.session.CDOSessionInvalidationEvent;
import org.eclipse.net4j.util.event.IListener;
import org.eclipse.net4j.util.lifecycle.ILifecycle;
import org.eclipse.net4j.util.lifecycle.LifecycleEventAdapter;
import org.nasdanika.sdk.runtime.common.Closeable;
import org.nasdanika.sdk.runtime.common.flow.AbstractPublisher;

import io.opentelemetry.context.Context;

/**
 * The commits of a branch as a flow: those made since a time, oldest first, and then new ones as they
 * are made, by anybody.
 *
 * <p>
 * The repository keeps its commits, so nothing has to be kept here. A subscriber has a position, the
 * time stamp of the last commit it was given, and the next one is loaded when it asks. One that is slow,
 * or was away for a week, misses nothing and holds nobody back. One that wants to continue after a
 * restart stores the time stamp together with what it has made of the commit, and starts from there: it
 * is what an offset is in Kafka.
 *
 * <p>
 * It ends when it is closed, or when the session is.
 */
public class CDOCommits extends AbstractPublisher<CDOCommitInfo> implements Closeable {

	private static final int PAGE = 100;

	private final CDOSession session;
	private final CDOBranch branch;
	private final long since;

	private final IListener listener = event -> {
		if (event instanceof CDOSessionInvalidationEvent) {
			changed();
		}
	};

	private final IListener lifecycleListener = new LifecycleEventAdapter() {

		@Override
		protected void onDeactivated(ILifecycle lifecycle) {
			close();
		}

	};

	/**
	 * Of the main branch, delivered on virtual threads.
	 *
	 * @param since A time stamp. Commits after it are published, and one made at it is not. Zero for all
	 */
	public CDOCommits(CDOSession session, long since) {
		this(session, session.getBranchManager().getMainBranch(), since, CDOTaskSubscriber.VIRTUAL_THREADS);
	}

	/**
	 * @param executor Loads and delivers. It must not be the calling thread, which would be the one that
	 * receives the news from the server and cannot wait for it
	 */
	public CDOCommits(CDOSession session, CDOBranch branch, long since, Executor executor) {
		super(command -> executor.execute(Context.current().wrap(command)));
		this.session = Objects.requireNonNull(session, "session");
		this.branch = Objects.requireNonNull(branch, "branch");
		this.since = since;
		session.addListener(listener);
		session.addListener(lifecycleListener);
	}

	// tag::slot[]
	@Override
	protected Slot createSlot(Flow.Subscriber<? super CDOCommitInfo> subscriber) {
		return new Slot(subscriber) {

			private final Queue<CDOCommitInfo> page = new ArrayDeque<>();
			private long position = since;

			@Override
			protected CDOCommitInfo poll() {
				if (page.isEmpty() && !session.isClosed()) {
					load();
				}
				CDOCommitInfo commit = page.poll();
				if (commit != null) {
					position = commit.getTimeStamp(); // <1>
				}
				return commit; // <2>
			}

			private void load() {
				try {
					session.getCommitInfoManager().getCommitInfos(
							branch, position + 1, null, null, PAGE, page::add); // <3>
				} catch (RuntimeException e) {
					if (!session.isClosed()) { // <4>
						throw e;
					}
				}
			}

		};
	}
	// end::slot[]

	@Override
	protected void onClose() {
		session.removeListener(listener);
		session.removeListener(lifecycleListener);
	}

}
