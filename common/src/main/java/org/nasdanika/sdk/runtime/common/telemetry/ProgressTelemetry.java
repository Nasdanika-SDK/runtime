package org.nasdanika.sdk.runtime.common.telemetry;

import java.util.Objects;

import org.nasdanika.sdk.runtime.common.Closeable;

import io.opentelemetry.api.OpenTelemetry;
import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.common.AttributesBuilder;
import io.opentelemetry.api.logs.Logger;
import io.opentelemetry.api.logs.Severity;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.context.Context;

/**
 * What a progress monitor is told, as telemetry. Libraries report progress to interfaces of their own,
 * such as {@code IProgressMonitor} of the Eclipse platform and {@code ProgressMonitor} of JGit, which
 * have the same few methods under different names. An implementation of such an interface passes them
 * on to an instance of this class, and to another monitor if there is one:
 *
 * <ul>
 * <li>A task is a span, a child of the span that was current when it began.</li>
 * <li>A subtask is a log record in it, a {@link Telemetry#PROGRESS_EVENT}, and so is every tenth of the
 * work when it is known how much there is. How much was done is an attribute of the span.</li>
 * <li>A canceled task has the attribute {@link #CANCELED}. That is not an error.</li>
 * </ul>
 *
 * <p>
 * The span is not made current, because a monitor may be told of the end on a thread other than that
 * of the beginning. What the library does in the task is next to the task's span in the trace, and
 * not under it.
 *
 * <p>
 * A monitor is used by one thread at a time.
 */
public final class ProgressTelemetry implements Closeable {

	public static final AttributeKey<Boolean> CANCELED = AttributeKey.booleanKey("nasdanika.progress.canceled");

	/** The value of the total when nobody knows how much work there is. */
	public static final double UNKNOWN = -1;

	private static final int TENTHS = 10;

	private final OpenTelemetry openTelemetry;
	private final Logger logger;
	private final String defaultName;

	private Context context = Context.current();
	private Span span;
	private double total;
	private double worked;
	private int reported; // Tenths of the work
	private String subTask;

	/**
	 * @param defaultName The name of the span of a task that has no name
	 */
	public ProgressTelemetry(OpenTelemetry openTelemetry, String defaultName) {
		this.openTelemetry = Objects.requireNonNull(openTelemetry, "openTelemetry");
		this.defaultName = Objects.requireNonNull(defaultName, "defaultName");
		logger = Telemetry.logger(openTelemetry);
	}

	/**
	 * A task begins. One that has not ended yet ends now.
	 *
	 * @param name Null or blank for the default name
	 * @param total {@link #UNKNOWN}, or any other negative number, if it is not known
	 */
	public void begin(String name, double total) {
		done();
		this.total = total;
		worked = 0;
		reported = 0;
		subTask = null;
		var builder = Telemetry.tracer(openTelemetry).spanBuilder(isBlank(name) ? defaultName : name);
		if (total > 0) {
			builder.setAttribute(Telemetry.PROGRESS_TOTAL, Math.round(total));
		}
		span = builder.startSpan();
		context = Context.current().with(span);
	}

	/**
	 * The task has another name now.
	 */
	public void rename(String name) {
		if (span != null && !isBlank(name)) {
			span.updateName(name);
		}
	}

	public void subTask(String name) {
		if (span != null && !isBlank(name) && !name.equals(subTask)) {
			subTask = name;
			log(name);
		}
	}

	/**
	 * @param work How much was done since the last call
	 */
	public void worked(double work) {
		if (span != null && work > 0) {
			worked += work;
			if (total > 0) {
				int tenths = (int) Math.min(TENTHS, worked * TENTHS / total);
				if (tenths > reported) {
					reported = tenths;
					log(subTask == null ? tenths * 100 / TENTHS + "%" : subTask + ", " + tenths * 100 / TENTHS + "%");
				}
			}
		}
	}

	public void canceled() {
		if (span != null) {
			span.setAttribute(CANCELED, true);
		}
	}

	/**
	 * The task has ended. Does nothing if none has begun, or if it is known already.
	 */
	public void done() {
		if (span != null) {
			span.setAttribute(Telemetry.PROGRESS_WORKED, Math.round(worked));
			span.end();
			span = null;
		}
	}

	/**
	 * The same as {@link #done()}, for whoever is not sure to be told.
	 */
	@Override
	public void close() {
		done();
	}

	private void log(String message) {
		AttributesBuilder attributes = Attributes.builder().put(Telemetry.PROGRESS_WORKED, Math.round(worked));
		if (total > 0) {
			attributes.put(Telemetry.PROGRESS_TOTAL, Math.round(total));
		}
		Telemetry.log(logger, context, Severity.INFO, Telemetry.PROGRESS_EVENT, message, attributes.build());
	}

	private static boolean isBlank(String name) {
		return name == null || name.isBlank();
	}

}
