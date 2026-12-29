package org.nasdanika.sdk.runtime.cdo.client.cli;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.security.SecureRandom;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.cdo.view.CDOView;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.nasdanika.sdk.runtime.cdo.client.CDOSessionProvider;
import org.nasdanika.sdk.runtime.cdo.client.CDOTaskSubscriber;
import org.nasdanika.sdk.runtime.cdo.client.CDOTasks;
import org.nasdanika.sdk.runtime.cdo.client.IsolatedResourceSet;
import org.nasdanika.sdk.runtime.common.telemetry.Telemetry;
import org.nasdanika.sdk.runtime.common.waypoint.ReadWriteRealm;
import org.nasdanika.sdk.runtime.volume.http.TelemetryHandler;

import com.sun.net.httpserver.Filter;
import com.sun.net.httpserver.HttpContext;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import io.opentelemetry.api.logs.Logger;
import io.opentelemetry.api.metrics.Meter;
import io.opentelemetry.api.trace.Span;
import picocli.CommandLine.Option;

/**
 * Serves a repository over HTTP until it is told to stop: by a line {@code exit} on the console, by a
 * request to the shutdown path, which is printed at the start and has a random name unless it is given
 * one, or by the end of the process.
 *
 * <p>
 * The requests are answered in one session. The server publishes what they need done as bodies, and a
 * subscriber with the session runs them, so many at a time. On shutdown the server takes no more
 * requests and finishes those it has, the flow ends, and the session is closed.
 *
 * <p>
 * An implementation says what is served where, in terms of the realm.
 */
public abstract class AbstractHttpCommand extends RepositoryCommand {

	/** How long requests may take that are being answered when the server is told to stop. */
	private static final int STOP_SECONDS = 10;

	@Option(
			names = "--host",
			defaultValue = "localhost",
			description = {
				"Address to listen to.",
				"Default is ${DEFAULT-VALUE}.",
				"Nobody is asked for a password" })
	private String host;

	@Option(
			names = "--port",
			defaultValue = "8080",
			description = {
				"Port, 0 for any free one.",
				"Default is ${DEFAULT-VALUE}" })
	private int port;

	@Option(
			names = "--concurrency",
			defaultValue = "" + CDOTaskSubscriber.DEFAULT_CONCURRENCY,
			description = {
				"How many requests to answer",
				"at a time, 1 for one by one.",
				"Default is ${DEFAULT-VALUE}" })
	private int concurrency;

	@Option(
			names = "--shutdown-path",
			description = {
				"A request to this path stops the server.",
				"A random one by default" })
	private String shutdownPath;

	/**
	 * Creates what is served, with {@link #createContext(HttpServer, String, HttpHandler)}.
	 *
	 * @param realm A command of it is run in a view or in a transaction of the session
	 */
	protected abstract void createContexts(HttpServer server, ReadWriteRealm<CDOView, CDOTransaction> realm);

	/**
	 * Creates the resource set of the view or the transaction of a request. This one opens no other files
	 * and addresses, because references to them may have been written by anybody.
	 */
	protected ResourceSet createResourceSet() {
		return IsolatedResourceSet.create();
	}

	/**
	 * Creates a context whose requests are spans, and are for this server by name.
	 */
	protected HttpContext createContext(HttpServer server, String path, HttpHandler handler) {
		HttpContext context = server.createContext(path, handler);
		context.getFilters().add(TelemetryHandler.filter(Telemetry.current()));
		context.getFilters().add(new LocalFilter(server.getAddress().getAddress()));
		return context;
	}

	/**
	 * A server of this computer only answers to the names of this computer. Otherwise a page of another
	 * site could reach it through the browser of whoever runs it, under a name that the site makes
	 * resolve to this computer.
	 */
	private static final class LocalFilter extends Filter {

		private static final Set<String> NAMES = Set.of("localhost", "127.0.0.1", "[::1]");

		private final boolean local;

		LocalFilter(InetAddress address) {
			local = address.isLoopbackAddress();
		}

		@Override
		public void doFilter(HttpExchange exchange, Chain chain) throws IOException {
			String host = exchange.getRequestHeaders().getFirst("Host");
			if (local && (host == null || !NAMES.contains(host.replaceFirst(":\\d+$", "").toLowerCase(Locale.ROOT)))) {
				exchange.sendResponseHeaders(421, -1); // Misdirected request
				exchange.close();
			} else {
				chain.doFilter(exchange);
			}
		}

		@Override
		public String description() {
			return "Requests for this computer by name";
		}

	}

	// tag::http[]
	@Override
	protected Integer execute(
			CDOSessionProvider sessions, Span span, Logger logger, Meter meter) throws Exception {
		try (Shutdown shutdown = new Shutdown()) { // <1>
			CDOTasks tasks = new CDOTasks();
			CDOTaskSubscriber worker = new CDOTaskSubscriber(
					sessions,
					realmMixIn.getOptions().withResourceSets(this::createResourceSet),
					concurrency,
					CDOTaskSubscriber.VIRTUAL_THREADS);
			tasks.subscribe(worker); // <2>
			if (worker.done().isCompletedExceptionally()) {
				worker.done().join(); // The session could not be opened
			}
			try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
				HttpServer server = start(tasks, shutdown, executor); // <3>
				shutdown.await();
				server.stop(STOP_SECONDS); // <4>
			} finally {
				tasks.close();
				worker.done().join(); // <5>
				sessions.close();
			}
		}
		return 0;
	}
	// end::http[]

	private HttpServer start(CDOTasks tasks, Shutdown shutdown, ExecutorService executor) throws IOException {
		HttpServer server = HttpServer.create(new InetSocketAddress(host, port), 0);
		server.setExecutor(executor);
		createContexts(server, tasks);
		String path = shutdownPath == null ? "/shutdown-" + random() : shutdownPath.startsWith("/") ? shutdownPath : "/" + shutdownPath;
		createContext(server, path, exchange -> {
			exchange.sendResponseHeaders(204, -1);
			exchange.close();
			shutdown.request("request");
		});
		server.start();
		String base = "http://" + host + ":" + server.getAddress().getPort();
		PrintWriter out = spec.commandLine().getOut();
		out.println("Serving at " + base + "/");
		out.println("To stop, type exit or open " + base + path);
		out.flush();
		return server;
	}

	private static String random() {
		byte[] bytes = new byte[16];
		new SecureRandom().nextBytes(bytes);
		return HexFormat.of().formatHex(bytes);
	}

}
