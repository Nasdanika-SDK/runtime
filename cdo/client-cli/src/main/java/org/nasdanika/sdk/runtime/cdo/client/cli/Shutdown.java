package org.nasdanika.sdk.runtime.cdo.client.cli;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import org.nasdanika.sdk.runtime.common.Closeable;

/**
 * Tells a command that runs until somebody stops it that somebody has. There are three ways: a line
 * {@code exit} on the console, the end of the process, for example with Ctrl+C, and a call of
 * {@link #request(String)} by whatever else the command listens to, such as a path of an HTTP server.
 *
 * <p>
 * When the process ends, it waits until the command has closed what it had opened.
 */
public final class Shutdown implements Closeable {

	private static final Duration POLL = Duration.ofMillis(200);
	private static final Duration PATIENCE = Duration.ofSeconds(30);

	private final CompletableFuture<String> requested = new CompletableFuture<>();
	private final CompletableFuture<Void> closed = new CompletableFuture<>();
	private final Thread hook = new Thread(this::processEnds, "cdo-shutdown");

	public Shutdown() {
		Runtime.getRuntime().addShutdownHook(hook);
		Thread.ofVirtual().name("cdo-console").start(this::watchConsole);
	}

	/**
	 * @param reason Returned by {@link #await()}. The first one counts
	 */
	public void request(String reason) {
		requested.complete(reason);
	}

	/**
	 * Waits until somebody asks for it.
	 *
	 * @return The reason
	 */
	public String await() {
		return requested.join();
	}

	/**
	 * The command has closed everything, so the process may end.
	 */
	@Override
	public void close() {
		requested.complete("closed");
		closed.complete(null);
		try {
			Runtime.getRuntime().removeShutdownHook(hook);
		} catch (IllegalStateException e) {
			// The process is ending already
		}
	}

	private void processEnds() {
		requested.complete("end of the process");
		try {
			closed.get(PATIENCE.toMillis(), TimeUnit.MILLISECONDS);
		} catch (Exception e) {
			// The process ends anyway
		}
	}

	/**
	 * Asks whether there is input rather than waiting for it: a thread that waits cannot be stopped, and
	 * would take the next line away from the shell. The end of the input is not a request, since a
	 * process in the background has none.
	 */
	private void watchConsole() {
		InputStream in = System.in;
		StringBuilder line = new StringBuilder();
		try {
			while (!requested.isDone()) {
				if (in.available() == 0) {
					Thread.sleep(POLL);
					continue;
				}
				int c = in.read();
				if (c == '\n' || c == '\r') {
					if ("exit".equalsIgnoreCase(line.toString().trim())) {
						request("exit");
					}
					line.setLength(0);
				} else if (c >= 0) {
					line.append((char) c);
				}
			}
		} catch (IOException | InterruptedException e) {
			// No console
		}
	}

}
