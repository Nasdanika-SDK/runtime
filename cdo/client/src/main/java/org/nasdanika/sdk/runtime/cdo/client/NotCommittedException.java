package org.nasdanika.sdk.runtime.cdo.client;

import org.eclipse.emf.cdo.util.DataIntegrityException;
import org.nasdanika.sdk.runtime.common.NasdanikaException;

/**
 * The repository, or the transaction itself, has refused a commit for a reason other than a change made
 * by somebody else. Nothing of it was kept, and trying again does not help.
 */
@SuppressWarnings("serial")
public class NotCommittedException extends NasdanikaException {

	public NotCommittedException(String message, Throwable cause) {
		super(message, cause);
	}

	/**
	 * Whether the change would have damaged the model, for example by deleting what others refer to.
	 */
	public boolean isDataIntegrity() {
		return getCause() instanceof DataIntegrityException;
	}

}
