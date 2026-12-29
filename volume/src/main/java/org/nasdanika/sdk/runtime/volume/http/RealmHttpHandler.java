package org.nasdanika.sdk.runtime.volume.http;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import org.nasdanika.sdk.runtime.common.NasdanikaException;
import org.nasdanika.sdk.runtime.common.waypoint.ConflictException;
import org.nasdanika.sdk.runtime.common.waypoint.ReadWriteRealm;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

/**
 * Answers HTTP requests with commands of a {@link ReadWriteRealm}: a {@code GET} reads and anything
 * else writes, so state that many requests share needs no other synchronization. What the realm does
 * to keep them apart, a lock or a transaction, is not known here.
 *
 * <p>
 * An endpoint gets the request with its body and returns the response, and never sees the exchange.
 * The body is read before the command is issued, and the response is sent after it has returned. A
 * client that is slow does not keep others waiting, and one that reads "created" knows that it was:
 * if the realm refuses what the command has done, the client is told so.
 *
 * <p>
 * Telemetry: wrap the handler, or add the filter, from {@link TelemetryHandler}.
 *
 * @param <R> The type of the state for reading
 * @param <W> The type of the state for writing
 */
public class RealmHttpHandler<R, W extends R> implements HttpHandler {

	/** Methods that do not change anything, according to RFC 9110. */
	protected static final Set<String> SAFE_METHODS = Set.of("GET", "HEAD", "OPTIONS", "TRACE");

	/** The default limit of the size of a request body. */
	public static final int MAX_BODY = 16 * 1024 * 1024;

	/**
	 * @param path The decoded request path below the context path, without the slash at its beginning
	 * @param query The decoded query, null if there is none
	 * @param headers Names are not case sensitive
	 * @param user The name of the authenticated user, null if the context has no authenticator
	 */
	// tag::request[]
	public record Request(
			String method,
			String path,
			String query,
			Map<String, List<String>> headers,
			String user,
			byte[] body) {
	// end::request[]

		public Optional<String> header(String name) {
			return Optional.ofNullable(headers.get(name)).filter(v -> !v.isEmpty()).map(List::getFirst);
		}

		public String bodyAsString() {
			return new String(body, StandardCharsets.UTF_8);
		}

	}

	// tag::response[]
	public record Response(int status, Map<String, String> headers, byte[] body) {
	// end::response[]

		public static Response empty(int status) {
			return new Response(status, Map.of(), new byte[0]);
		}

		public static Response of(int status, String mediaType, byte[] body) {
			return new Response(status, Map.of("Content-Type", mediaType), body);
		}

		public static Response of(int status, String mediaType, String body) {
			return of(status, mediaType, body.getBytes(StandardCharsets.UTF_8));
		}

		public static Response text(int status, String body) {
			return of(status, "text/plain; charset=utf-8", body);
		}

		public Response withHeader(String name, String value) {
			Map<String, String> newHeaders = new LinkedHashMap<>(headers);
			newHeaders.put(name, value);
			return new Response(status, newHeaders, body);
		}

	}

	/**
	 * Answers a request out of the state. It runs inside the realm.
	 */
	// tag::endpoint[]
	@FunctionalInterface
	public interface Endpoint<S> {

		Response handle(S state, Request request) throws Exception;

	}
	// end::endpoint[]

	/**
	 * Thrown by an endpoint to give up what it has begun and still answer. The command fails, so the
	 * realm undoes it if it can, and the client gets the response. An endpoint that <i>returns</i> a
	 * response, whatever its status, has done its work, and the realm keeps it.
	 */
	@SuppressWarnings("serial")
	public static class RefusedException extends NasdanikaException {

		private final transient Response response;

		public RefusedException(Response response) {
			super("Refused with status " + response.status());
			this.response = Objects.requireNonNull(response, "response");
		}

		public Response getResponse() {
			return response;
		}

	}

	protected final ReadWriteRealm<R, W> realm;
	protected final Endpoint<? super R> read;
	protected final Endpoint<? super W> write;

	/**
	 * A handler that only reads. Other methods get a {@code 405}.
	 */
	public RealmHttpHandler(ReadWriteRealm<R, W> realm, Endpoint<? super R> read) {
		this(realm, read, null);
	}

	/**
	 * @param write Null if nothing can be changed
	 */
	public RealmHttpHandler(ReadWriteRealm<R, W> realm, Endpoint<? super R> read, Endpoint<? super W> write) {
		this.realm = Objects.requireNonNull(realm, "realm");
		this.read = Objects.requireNonNull(read, "read");
		this.write = write;
	}

	/**
	 * Whether the request goes to the read realm. This implementation goes by the method. An application
	 * that asks questions with {@code POST}, as GraphQL does, overrides it.
	 */
	protected boolean isRead(Request request) {
		return SAFE_METHODS.contains(request.method());
	}

	protected int getMaxBody() {
		return MAX_BODY;
	}

	/**
	 * Closes the exchange when done. On a failure before the response has started the client gets a
	 * {@code 500}, and the failure propagates, so that the server and its telemetry learn about it.
	 */
	@Override
	public void handle(HttpExchange exchange) throws IOException {
		try {
			byte[] body = readBody(exchange);
			send(exchange, body == null ? Response.empty(413) : answer(request(exchange, body)));
		} catch (IOException | RuntimeException | Error e) {
			if (exchange.getResponseCode() == -1) {
				try {
					exchange.sendResponseHeaders(500, -1);
					exchange.close();
				} catch (IOException suppressed) {
					e.addSuppressed(suppressed);
				}
			}
			throw e;
		}
		exchange.close();
	}

	/**
	 * @return Null if the body is larger than allowed
	 */
	private byte[] readBody(HttpExchange exchange) throws IOException {
		try (InputStream in = exchange.getRequestBody()) {
			byte[] body = in.readNBytes(getMaxBody());
			return in.read() == -1 ? body : null;
		}
	}

	private static Request request(HttpExchange exchange, byte[] body) {
		String requestPath = exchange.getRequestURI().getPath();
		String contextPath = exchange.getHttpContext().getPath();
		String path = requestPath.startsWith(contextPath) ? requestPath.substring(contextPath.length()) : requestPath;
		return new Request(
				exchange.getRequestMethod(),
				path.startsWith("/") ? path.substring(1) : path,
				exchange.getRequestURI().getQuery(),
				exchange.getRequestHeaders(),
				exchange.getPrincipal() == null ? null : exchange.getPrincipal().getUsername(),
				body);
	}

	/**
	 * Issues the command and turns a refusal into a response.
	 */
	// tag::answer[]
	protected Response answer(Request request) {
		try {
			if (isRead(request)) {
				return realm.getReadRealm().apply(state -> call(read, state, request));
			}
			if (write == null) {
				return Response.empty(405).withHeader("Allow", "GET, HEAD");
			}
			return realm.getWriteRealm().apply(state -> call(write, state, request));
		} catch (RefusedException e) { // <1>
			return e.getResponse();
		} catch (ConflictException e) { // <2>
			return Response.text(409, String.valueOf(e.getMessage()));
		}
	}
	// end::answer[]

	private static <S> Response call(Endpoint<S> endpoint, S state, Request request) {
		try {
			return Objects.requireNonNull(endpoint.handle(state, request), "The endpoint returned no response");
		} catch (RuntimeException e) {
			throw e;
		} catch (Exception e) {
			throw new NasdanikaException(e);
		}
	}

	private static void send(HttpExchange exchange, Response response) throws IOException {
		response.headers().forEach(exchange.getResponseHeaders()::set);
		byte[] body = response.body();
		if ("HEAD".equals(exchange.getRequestMethod())) {
			exchange.getResponseHeaders().set("Content-Length", String.valueOf(body.length));
			exchange.sendResponseHeaders(response.status(), -1);
			return;
		}
		exchange.sendResponseHeaders(response.status(), body.length == 0 ? -1 : body.length);
		if (body.length > 0) {
			try (OutputStream out = exchange.getResponseBody()) {
				out.write(body);
			}
		}
	}

}
