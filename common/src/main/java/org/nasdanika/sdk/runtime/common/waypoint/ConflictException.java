package org.nasdanika.sdk.runtime.common.waypoint;

import org.nasdanika.sdk.runtime.common.NasdanikaException;

/**
 * A command that writes was refused, because somebody else has changed what it was based on. Nothing of
 * it was kept. The same command may succeed when it is issued again, since it then starts from the new
 * state.
 */
@SuppressWarnings("serial")
public class ConflictException extends NasdanikaException {

	public ConflictException(String message) {
		super(message);
	}

	public ConflictException(String message, Throwable cause) {
		super(message, cause);
	}

}
