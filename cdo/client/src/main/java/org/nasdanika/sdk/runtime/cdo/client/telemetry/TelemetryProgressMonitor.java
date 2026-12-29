package org.nasdanika.sdk.runtime.cdo.client.telemetry;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.NullProgressMonitor;
import org.nasdanika.sdk.runtime.common.telemetry.ProgressTelemetry;

/**
 * A progress monitor of the Eclipse platform that reports to OpenTelemetry and passes everything on to
 * another monitor. {@link ProgressMonitors} creates it, because it has to do something for the module
 * before this class is loaded.
 */
final class TelemetryProgressMonitor implements IProgressMonitor {

	private final ProgressTelemetry telemetry;
	private final IProgressMonitor downstream;

	TelemetryProgressMonitor(ProgressTelemetry telemetry, IProgressMonitor downstream) {
		this.telemetry = telemetry;
		this.downstream = downstream == null ? new NullProgressMonitor() : downstream;
	}

	// tag::monitor[]
	@Override
	public void beginTask(String name, int totalWork) {
		telemetry.begin(name, totalWork); // UNKNOWN is -1 in both
		downstream.beginTask(name, totalWork);
	}

	@Override
	public void subTask(String name) {
		telemetry.subTask(name);
		downstream.subTask(name);
	}

	@Override
	public void internalWorked(double work) {
		telemetry.worked(work);
		downstream.internalWorked(work);
	}
	// end::monitor[]

	@Override
	public void setTaskName(String name) {
		telemetry.rename(name);
		downstream.setTaskName(name);
	}

	@Override
	public void worked(int work) {
		telemetry.worked(work);
		downstream.worked(work);
	}

	@Override
	public void done() {
		telemetry.done();
		downstream.done();
	}

	@Override
	public boolean isCanceled() {
		return downstream.isCanceled();
	}

	@Override
	public void setCanceled(boolean canceled) {
		if (canceled) {
			telemetry.canceled();
		}
		downstream.setCanceled(canceled);
	}

}
