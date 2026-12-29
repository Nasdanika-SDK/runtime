package org.nasdanika.sdk.runtime.cdo.client;

import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Flow;
import java.util.function.Consumer;
import java.util.function.Function;

import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.cdo.view.CDOView;
import org.nasdanika.sdk.runtime.common.Closeable;
import org.nasdanika.sdk.runtime.common.NasdanikaException;
import org.nasdanika.sdk.runtime.common.flow.AbstractPublisher;
import org.nasdanika.sdk.runtime.common.waypoint.ReadWriteRealm;
import org.nasdanika.sdk.runtime.common.waypoint.Realm;

/**
 * Publishes bodies to whoever runs them, a {@link CDOTaskSubscriber}, and gives their results back.
 * What asks, such as an HTTP server, knows this end, and what has the session knows the other. How many
 * run at a time is the demand of the subscribers. Several of them share the work: a task goes to one.
 *
 * <p>
 * It is a realm as well, for code that issues commands and waits. A command waits until a subscriber has
 * run it, on the calling thread, which is best a virtual one.
 *
 * <p>
 * Closing it completes the subscribers when they have finished what they have taken. Tasks that nobody
 * has taken fail.
 */
public class CDOTasks extends AbstractPublisher<CDOTask<?>> implements ReadWriteRealm<CDOView, CDOTransaction>, Closeable {

	private final Queue<CDOTask<?>> queue = new ConcurrentLinkedQueue<>();

	public CDOTasks() {
		super(null);
	}

	/**
	 * Hands the body over and returns at once.
	 */
	// tag::submit[]
	public <T> CompletableFuture<T> submit(CDOBody<? extends T, ?> body) {
		CDOTask<T> task = new CDOTask<>(body);
		queue.add(task);
		if (isClosed()) {
			failRemaining();
		} else {
			changed(); // <1>
		}
		return task.getResult();
	}
	// end::submit[]

	@Override
	protected Slot createSlot(Flow.Subscriber<? super CDOTask<?>> subscriber) {
		return new Slot(subscriber) {

			@Override
			protected CDOTask<?> poll() {
				return queue.poll();
			}

		};
	}

	@Override
	protected void onClose() {
		failRemaining();
	}

	private void failRemaining() {
		for (CDOTask<?> task = queue.poll(); task != null; task = queue.poll()) {
			task.getResult().completeExceptionally(new IllegalStateException("Closed before the task was taken"));
		}
	}

	// --- Realms ---

	private <T> T await(CDOBody<? extends T, ?> body) {
		try {
			return this.<T>submit(body).join();
		} catch (CompletionException e) {
			switch (e.getCause()) {
				case RuntimeException runtimeException -> throw runtimeException;
				case Error error -> throw error;
				case Throwable cause -> throw new NasdanikaException(cause);
			}
		}
	}

	private final Realm<CDOView> readRealm = new Realm<>() {

		@Override
		public void execute(Consumer<? super CDOView> command) {
			await((CDOViewBody<Object, RuntimeException>) view -> {
				command.accept(view);
				return null;
			});
		}

		@Override
		public <T> T apply(Function<? super CDOView, ? extends T> command) {
			return await((CDOViewBody<T, RuntimeException>) command::apply);
		}

	};

	private final Realm<CDOTransaction> writeRealm = new Realm<>() {

		@Override
		public void execute(Consumer<? super CDOTransaction> command) {
			await((CDOTransactionBody<Object, RuntimeException>) transaction -> {
				command.accept(transaction);
				return null;
			});
		}

		@Override
		public <T> T apply(Function<? super CDOTransaction, ? extends T> command) {
			return await((CDOTransactionBody<T, RuntimeException>) command::apply);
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
