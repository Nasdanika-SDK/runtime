package org.nasdanika.sdk.runtime.volume.http;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.common.waypoint.ConflictException;
import org.nasdanika.sdk.runtime.common.waypoint.Realms;
import org.nasdanika.sdk.runtime.volume.http.RealmHttpHandler.RefusedException;
import org.nasdanika.sdk.runtime.volume.http.RealmHttpHandler.Request;
import org.nasdanika.sdk.runtime.volume.http.RealmHttpHandler.Response;

import com.sun.net.httpserver.HttpServer;

/**
 * Stock levels that many clients read and change, in a map that is not safe for threads.
 */
class RealmHttpHandlerTests {

	private static HttpServer server;
	private static HttpClient client;

	// tag::endpoints[]
	static Response read(Map<String, Integer> stock, Request request) {
		Integer level = stock.get(request.path());
		return level == null ? Response.empty(404) : Response.text(200, level.toString());
	}

	static Response write(Map<String, Integer> stock, Request request) {
		int change = Integer.parseInt(request.bodyAsString());
		int level = stock.merge(request.path(), change, Integer::sum);
		if (level < 0) {
			stock.merge(request.path(), -change, Integer::sum); // <1>
			throw new RefusedException(Response.text(422, "Not in stock"));
		}
		return Response.text(200, String.valueOf(level));
	}
	// end::endpoints[]

	@BeforeAll
	static void start() throws IOException {
		server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
		server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
		// tag::register[]
		Map<String, Integer> stock = new TreeMap<>(Map.of("bolts", 10));
		server.createContext("/stock/", new RealmHttpHandler<>(
				Realms.readWrite(stock),
				RealmHttpHandlerTests::read,
				RealmHttpHandlerTests::write));
		// end::register[]
		server.createContext("/readonly/", new RealmHttpHandler<>(Realms.readWrite(stock), RealmHttpHandlerTests::read));
		server.createContext("/conflict/", new RealmHttpHandler<>(Realms.readWrite(stock), RealmHttpHandlerTests::read, (state, request) -> {
			throw new ConflictException("Changed by somebody else");
		}));
		server.createContext("/small/", new RealmHttpHandler<>(Realms.readWrite(stock), RealmHttpHandlerTests::read, RealmHttpHandlerTests::write) {

			@Override
			protected int getMaxBody() {
				return 2;
			}

		});
		server.createContext("/broken/", new RealmHttpHandler<>(Realms.readWrite(stock), (state, request) -> {
			throw new IOException("disk");
		}));
		server.start();
		client = HttpClient.newHttpClient();
	}

	@AfterAll
	static void stop() {
		server.stop(0);
		client.close();
	}

	private static HttpResponse<String> send(String method, String path, String body) throws IOException, InterruptedException {
		URI uri = URI.create("http://127.0.0.1:" + server.getAddress().getPort() + path);
		return client.send(
				HttpRequest.newBuilder(uri).method(method, HttpRequest.BodyPublishers.ofString(body)).build(),
				HttpResponse.BodyHandlers.ofString());
	}

	@Test
	void requestsThatChangeTheSameEntryAreAllCounted() throws Exception {
		try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
			var requests = IntStream.range(0, 100)
					.<Callable<HttpResponse<String>>>mapToObj(i -> () -> send("POST", "/stock/nuts", "2"))
					.toList();
			for (var response: executor.invokeAll(requests)) {
				assertThat(response.get().statusCode()).isEqualTo(200);
			}
		}
		assertThat(send("GET", "/stock/nuts", "").body()).isEqualTo("200");
	}

	@Test
	void anEndpointRefuses() throws Exception {
		HttpResponse<String> response = send("POST", "/stock/bolts", "-11");
		assertThat(response.statusCode()).isEqualTo(422);
		assertThat(response.body()).isEqualTo("Not in stock");
		assertThat(send("GET", "/stock/bolts", "").body()).isEqualTo("10");
		assertThat(send("GET", "/stock/nails", "").statusCode()).isEqualTo(404);
	}

	@Test
	void aConflictIsTheClientsToResolve() throws Exception {
		HttpResponse<String> response = send("PUT", "/conflict/bolts", "1");
		assertThat(response.statusCode()).isEqualTo(409);
		assertThat(response.body()).isEqualTo("Changed by somebody else");
	}

	@Test
	void withoutAnEndpointToWriteNothingIsWritten() throws Exception {
		HttpResponse<String> response = send("POST", "/readonly/bolts", "1");
		assertThat(response.statusCode()).isEqualTo(405);
		assertThat(response.headers().firstValue("Allow")).hasValue("GET, HEAD");
	}

	@Test
	void theHeadOfAResponseHasItsLength() throws Exception {
		HttpResponse<String> response = send("HEAD", "/readonly/bolts", "");
		assertThat(response.statusCode()).isEqualTo(200);
		assertThat(response.headers().firstValue("Content-Length")).hasValue("2");
		assertThat(response.body()).isEmpty();
	}

	@Test
	void aBodyThatIsTooLargeAndAFailure() throws Exception {
		assertThat(send("POST", "/small/bolts", "100").statusCode()).isEqualTo(413);
		assertThat(send("GET", "/broken/bolts", "").statusCode()).isEqualTo(500);
	}

}
