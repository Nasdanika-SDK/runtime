package org.nasdanika.sdk.runtime.cdo.client.cli;

import org.eclipse.emf.cdo.session.CDOSession;
import org.nasdanika.sdk.runtime.cdo.client.CDOSessionProvider;
import org.nasdanika.sdk.runtime.cli.CommandGroup;
import org.nasdanika.sdk.runtime.cli.Parent;
import org.nasdanika.sdk.runtime.common.NasdanikaException;

/**
 * A command that knows where a repository is. Its sub-commands do something with the repository and do
 * not know where it is: they have a member annotated with {@link Parent} of the type
 * {@link CDOSessionProvider}, and that is all it takes for them to appear under every command that
 * extends this one.
 *
 * <p>
 * Nothing is opened until a sub-command asks for a session. {@link #close()} closes what was opened, and
 * a session that is asked for after that opens it again, so that a shell can run many lines.
 */
// tag::provider[]
public abstract class SessionProviderCommand extends CommandGroup implements CDOSessionProvider {

	private CDOSessionProvider sessions;

	/**
	 * Called once the options have their values and somebody needs a session.
	 */
	protected abstract CDOSessionProvider createSessionProvider() throws Exception;
	// end::provider[]

	@Override
	public synchronized CDOSession openSession() {
		if (sessions == null) {
			try {
				sessions = createSessionProvider();
			} catch (RuntimeException e) {
				throw e;
			} catch (Exception e) {
				throw new NasdanikaException(e);
			}
		}
		return sessions.openSession();
	}

	@Override
	public synchronized void close() {
		super.close();
		if (sessions != null) {
			CDOSessionProvider toClose = sessions;
			sessions = null;
			toClose.close();
		}
	}

}
