package org.nasdanika.sdk.runtime.cdo.client;

import org.eclipse.emf.cdo.session.CDOSession;
import org.nasdanika.sdk.runtime.common.Closeable;
import org.nasdanika.sdk.runtime.common.telemetry.Telemetry;

import io.opentelemetry.api.OpenTelemetry;

/**
 * Opens sessions with a repository. Where the repository is, on another computer or in this process,
 * is known to the implementation and not to the code that uses it.
 *
 * <p>
 * A session is the expensive part: it is a login, a channel of the connection, and the cache of what
 * has been loaded. The methods that run a view or a transaction body open one for it, which is right
 * for a program that does one thing. One that does many keeps the session, with
 * {@link #inSession(CDOSessionBody)}, and a {@link CDORealm} over it.
 */
public interface CDOSessionProvider extends Closeable {

	/**
	 * Opens a session. The caller closes it.
	 */
	CDOSession openSession();

	/**
	 * Receives the telemetry of the sessions.
	 */
	default OpenTelemetry getOpenTelemetry() {
		return Telemetry.current();
	}

	/**
	 * Closes the connection, if there is one, and the sessions that are still open on it.
	 */
	@Override
	default void close() {

	}

	/**
	 * Runs the body in a new session, and closes it.
	 */
	// tag::insession[]
	default <T, E extends Throwable> T inSession(CDOSessionBody<T, E> body) throws E {
		CDOSession session = openSession();
		try {
			return body.run(session);
		} finally {
			session.close();
		}
	}
	// end::insession[]

	/**
	 * Runs the body in a view of a new session, see {@link CDORealm#inView(CDOViewBody)}.
	 */
	default <T, E extends Throwable> T inView(CDOViewBody<T, E> body) throws E {
		return inSession(session -> new CDORealm(session, getOpenTelemetry()).inView(body));
	}

	/**
	 * Runs the body in a transaction of a new session and commits, see
	 * {@link CDORealm#inTransaction(CDOTransactionBody)}.
	 */
	default <T, E extends Throwable> T inTransaction(CDOTransactionBody<T, E> body) throws E {
		return inSession(session -> new CDORealm(session, getOpenTelemetry()).inTransaction(body));
	}

}
