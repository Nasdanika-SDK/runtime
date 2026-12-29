package org.nasdanika.sdk.runtime.cdo.client;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

import io.opentelemetry.context.Context;
import io.opentelemetry.context.Scope;

/**
 * A body on its way to whoever will run it, with the future that the result goes to and the
 * OpenTelemetry context of whoever has asked for it, so that the work is in the asker's trace.
 *
 * @param <T> Result type
 */
public final class CDOTask<T> {

	private final CDOBody<? extends T, ?> body;
	private final CompletableFuture<T> result = new CompletableFuture<>();
	private final Context context = Context.current();

	public CDOTask(CDOBody<? extends T, ?> body) {
		this.body = Objects.requireNonNull(body, "body");
	}

	/**
	 * Completes with what the body returns, or fails with what it throws. A task that is canceled before
	 * its turn has come does not run.
	 */
	public CompletableFuture<T> getResult() {
		return result;
	}

	/**
	 * Runs the body in a view or in a transaction, depending on what it is.
	 */
	// tag::run[]
	void run(CDORealm realm) {
		if (result.isDone()) {
			return;
		}
		try (Scope _ = context.makeCurrent()) {
			result.complete(switch (body) {
				case CDOViewBody<? extends T, ?> viewBody -> realm.inView(viewBody);
				case CDOTransactionBody<? extends T, ?> transactionBody -> realm.inTransaction(transactionBody);
			});
		} catch (Throwable e) {
			result.completeExceptionally(e);
		}
	}
	// end::run[]

}
