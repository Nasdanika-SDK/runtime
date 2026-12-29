package org.nasdanika.sdk.runtime.cdo.client;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Flow;
import java.util.concurrent.atomic.AtomicInteger;

import org.eclipse.emf.cdo.session.CDOSession;

/**
 * Runs bodies that arrive as a flow, all of them in one session: it is opened when the flow begins and
 * closed when the flow has ended and the last body has returned.
 *
 * <p>
 * The executor is where the bodies run, and the concurrency is how many it is given at a time. On a
 * {@link org.nasdanika.sdk.runtime.common.flow.Pump} they run one by one, when somebody pumps.
 */
public class CDOTaskSubscriber implements Flow.Subscriber<CDOTask<?>> {

	public static final Executor VIRTUAL_THREADS = command -> Thread.ofVirtual().name("cdo-task").start(command);

	/** Enough to use a server well, and few enough not to have a view for each of a thousand requests. */
	public static final int DEFAULT_CONCURRENCY = 16;

	private final CDOSessionProvider sessions;
	private final CDORealm.Options options;
	private final int concurrency;
	private final Executor executor;

	private final CompletableFuture<Void> done = new CompletableFuture<>();
	/** The tasks that are running, and one more until the flow has ended. */
	private final AtomicInteger running = new AtomicInteger(1);
	private volatile Flow.Subscription subscription;
	private volatile Throwable failure;
	private CDORealm realm;

	/**
	 * On virtual threads.
	 */
	public CDOTaskSubscriber(CDOSessionProvider sessions, CDORealm.Options options) {
		this(sessions, options, DEFAULT_CONCURRENCY, VIRTUAL_THREADS);
	}

	public CDOTaskSubscriber(CDOSessionProvider sessions, CDORealm.Options options, int concurrency, Executor executor) {
		this.sessions = Objects.requireNonNull(sessions, "sessions");
		this.options = Objects.requireNonNull(options, "options");
		this.executor = Objects.requireNonNull(executor, "executor");
		if (concurrency < 1) {
			throw new IllegalArgumentException("At least one task at a time: " + concurrency);
		}
		this.concurrency = concurrency;
	}

	/**
	 * Completes when the session is closed. Fails if the session could not be opened, or with the
	 * failure of the flow. The failure of a body is not one of either: it goes to who has sent it.
	 */
	public CompletableFuture<Void> done() {
		return done;
	}

	// tag::subscriber[]
	@Override
	public void onSubscribe(Flow.Subscription newSubscription) {
		subscription = newSubscription;
		try {
			CDOSession session = sessions.openSession(); // <1>
			realm = new CDORealm(session, sessions.getOpenTelemetry(), options);
		} catch (RuntimeException | Error e) {
			newSubscription.cancel();
			done.completeExceptionally(e);
			return;
		}
		newSubscription.request(concurrency); // <2>
	}

	@Override
	public void onNext(CDOTask<?> task) {
		running.incrementAndGet();
		executor.execute(() -> {
			try {
				task.run(realm);
			} finally {
				finished();
				subscription.request(1); // <3>
			}
		});
	}

	@Override
	public void onComplete() {
		finished();
	}

	@Override
	public void onError(Throwable throwable) {
		failure = throwable;
		finished();
	}

	private void finished() {
		if (running.decrementAndGet() == 0) { // <4>
			realm.getSession().close();
			if (failure == null) {
				done.complete(null);
			} else {
				done.completeExceptionally(failure);
			}
		}
	}
	// end::subscriber[]

}
