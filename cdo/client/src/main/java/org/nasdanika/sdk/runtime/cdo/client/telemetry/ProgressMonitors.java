package org.nasdanika.sdk.runtime.cdo.client.telemetry;

import org.eclipse.core.runtime.IProgressMonitor;
import org.nasdanika.sdk.runtime.common.telemetry.ProgressTelemetry;

import io.opentelemetry.api.OpenTelemetry;

/**
 * Progress monitors of the Eclipse platform, for the many methods of EMF, CDO and Eclipse that take one.
 */
public final class ProgressMonitors {

	static {
		// IProgressMonitor is on the class path, see module-info. A named module does not read the class
		// path until it says so, and it has to before TelemetryProgressMonitor is loaded
		Module module = ProgressMonitors.class.getModule();
		if (module.isNamed()) {
			module.addReads(ProgressMonitors.class.getClassLoader().getUnnamedModule());
		}
	}

	private ProgressMonitors() {

	}

	/**
	 * A monitor that reports to OpenTelemetry: a task is a span, and a subtask and every tenth of the
	 * work are log records in it, see {@link ProgressTelemetry}.
	 *
	 * @param name The name of a task that has none. Many APIs begin their task without a name, because it
	 * is a part of a larger one
	 * @param downstream Is told everything as well, and decides about cancellation. May be null
	 */
	public static IProgressMonitor telemetry(OpenTelemetry openTelemetry, String name, IProgressMonitor downstream) {
		return new TelemetryProgressMonitor(new ProgressTelemetry(openTelemetry, name), downstream);
	}

}
