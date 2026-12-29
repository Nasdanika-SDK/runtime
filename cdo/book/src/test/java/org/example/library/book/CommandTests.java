package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.io.InputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.eclipse.emf.ecore.resource.Resource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.cli.CommandBase;
import org.nasdanika.sdk.runtime.cli.SubCommandRequirement;
import org.nasdanika.sdk.runtime.common.NasdanikaResourceSet;
import org.nasdanika.sdk.runtime.common.capability.CapabilityLoader;
import org.nasdanika.sdk.runtime.common.capability.Requirement;

import picocli.CommandLine;

/**
 * The command line: everything in one process, a server and a client, and HTTP.
 */
@Timeout(120)
class CommandTests {

	@TempDir
	private Path directory;

	private Path model;

	@BeforeEach
	void saveModel() throws IOException {
		model = directory.resolve("library.yml");
		Resource resource = NasdanikaResourceSet.createAndConfigure()
				.createResource(org.eclipse.emf.common.util.URI.createFileURI(model.toString()));
		resource.getContents().add(Shelf.create());
		resource.save(null);
	}

	/** Runs a command line and returns what it has printed. */
	private static String run(int expected, StringWriter out, String... args) {
		Requirement requirement = Requirement.of(CommandLine.class, new SubCommandRequirement(List.of(), new AtomicInteger()));
		CommandLine root = CapabilityLoader.getInstance().<CommandLine>loadAll(requirement).getFirst();
		root.setOut(new PrintWriter(out, true));
		StringWriter err = new StringWriter();
		root.setErr(new PrintWriter(err, true));
		try {
			assertThat(root.execute(args)).as(err.toString()).isEqualTo(expected);
		} finally {
			CommandBase.close(root);
		}
		return out.toString();
	}

	private static String run(String... args) {
		return run(0, new StringWriter(), args);
	}

	@Test
	void everythingInOneProcess() throws Exception {
		String database = directory.resolve("models").toString();

		assertThat(run("cdo", "local", "--file", database, "import", model.toString(), "/city/library")).contains("1 imported");
		assertThat(run("cdo", "local", "--file", database, "list")).startsWith("/city/library\t1");
		run("cdo", "local", "--file", database, "lend", "/city/library", "Bridges");
		run(1, new StringWriter(), "cdo", "local", "--file", database, "lend", "/city/library", "Bridges");

		Path copy = directory.resolve("copy.yml");
		run("cdo", "local", "--file", database, "resource", "/city/library", "save", copy.toString());
		assertThat(Files.readString(copy)).contains("title: \"Bridges\"").contains("Ada Reed");

		assertThat(run("cdo", "local", "--file", database, "log").lines().toList())
				.hasSize(3)
				.last().asString().contains("+0 ~1 -0");

		run(1, new StringWriter(), "cdo", "local", "--file", database, "resource", "/city/museum", "save", copy.toString());
		run(1, new StringWriter(), "cdo", "local", "--file", database, "import", model.toString(), "/city/library");
		run("cdo", "local", "--file", database, "import", "--replace", model.toString(), "/city/library");
		run("cdo", "local", "--file", database, "delete", "/city");
		assertThat(run("cdo", "local", "--file", database, "list")).isEmpty();
	}

	/** Runs a command that waits to be stopped, and waits for what it prints at the start. */
	private static String await(StringWriter out, Pattern pattern) throws InterruptedException {
		for (;;) {
			Matcher matcher = pattern.matcher(out.toString());
			if (matcher.find()) {
				return matcher.group(1);
			}
			Thread.sleep(50);
		}
	}

	@Test
	void aServerWithUsersAndAClient() throws Exception {
		Path users = directory.resolve("users");
		String database = directory.resolve("models").toString();
		run("cdo", "user", users.toString(), "ada"); // The password is in the environment of the build
		InputStream console = System.in;
		try (PipedInputStream in = new PipedInputStream(); PipedOutputStream keyboard = new PipedOutputStream(in)) {
			System.setIn(in);
			StringWriter out = new StringWriter();
			CompletableFuture<Void> server = CompletableFuture.runAsync(() -> run(0, out,
					"cdo", "server", "--file", database, "--repository", "library", "--listen", "tcp://localhost:0", "--users", users.toString()));
			String address = await(out, Pattern.compile("Serving at (tcp://localhost:\\d+/library)"));

			run("cdo", "connect", address, "--user", "ada", "import", model.toString(), "/library");
			assertThat(run("cdo", "connect", address, "--user", "ada", "log")).contains("\tada\t").contains("Import of library.yml");
			run(1, new StringWriter(), "cdo", "connect", address, "--user", "eve", "list");

			keyboard.write("exit\n".getBytes());
			keyboard.flush();
			server.join();
		} finally {
			System.setIn(console);
		}
	}

	@Test
	void http() throws Exception {
		String database = directory.resolve("models").toString();
		StringWriter out = new StringWriter();
		CompletableFuture<Void> server = CompletableFuture.runAsync(() -> run(0, out,
				"cdo", "local", "--file", database, "http", "--port", "0", "--writable"));
		String base = await(out, Pattern.compile("Serving at (http://localhost:\\d+)/"));
		String shutdown = await(out, Pattern.compile("open (http\\S+)"));

		try (HttpClient client = HttpClient.newHttpClient()) {
			URI library = URI.create(base + "/city/library?format=yml");
			var put = HttpRequest.newBuilder(library).PUT(HttpRequest.BodyPublishers.ofFile(model)).build();
			assertThat(client.send(put, HttpResponse.BodyHandlers.discarding()).statusCode()).isEqualTo(201);
			assertThat(client.send(put, HttpResponse.BodyHandlers.discarding()).statusCode()).isEqualTo(204);

			assertThat(get(client, URI.create(base + "/")).body()).contains("href=\"./city/library\"");
			assertThat(get(client, library).body()).contains("title: \"Bridges\"");
			assertThat(get(client, URI.create(base + "/city/library")).body()).startsWith("<?xml").contains("title=\"Bridges\"");
			assertThat(get(client, URI.create(base + "/city/museum")).statusCode()).isEqualTo(404);
			assertThat(get(client, URI.create(base + "/city/library?format=unknown")).statusCode()).isEqualTo(400);

			var entity = HttpRequest.newBuilder(URI.create(base + "/evil")).PUT(HttpRequest.BodyPublishers.ofString(
					"<!DOCTYPE x [<!ENTITY e SYSTEM \"" + model.toUri() + "\">]><x>&e;</x>")).build();
			assertThat(client.send(entity, HttpResponse.BodyHandlers.discarding()).statusCode()).isEqualTo(400);

			// What leads out of the repository is refused, and not opened
			URI branch = URI.create(base + "/city/branch");
			for (String address: List.of(
					model.toUri() + "#//@authors.0",
					"cdo.net4j.tcp://localhost:1/other/library#1",
					"cdo://other/library#1")) {
				var refused = put(client, branch, linked("library", address));
				assertThat(refused.statusCode()).isEqualTo(400);
				assertThat(refused.body()).contains(address);
			}
			assertThat(put(client, branch, linked("unknown", "")).statusCode()).isEqualTo(400);

			// What leads to another resource is connected at both ends, and comes back
			assertThat(put(client, branch, linked("library", "cdo://repository/city/library#//@authors.0")).statusCode()).isEqualTo(201);
			String branchModel = get(client, branch).body();
			assertThat(branchModel).contains("Tides", "href=\"cdo://repository/city/library#");
			assertThat(get(client, library).body()).contains("cdo://repository/city/branch#");
			assertThat(put(client, branch, branchModel).statusCode()).isEqualTo(204);

			var delete = HttpRequest.newBuilder(library).DELETE().build();
			assertThat(client.send(delete, HttpResponse.BodyHandlers.discarding()).statusCode()).isEqualTo(204);
			assertThat(get(client, library).statusCode()).isEqualTo(404);

			assertThat(get(client, URI.create(shutdown)).statusCode()).isEqualTo(204);
		}
		server.join();
		assertThat(run("cdo", "local", "--file", database, "log").lines().count()).isEqualTo(6); // The first one, four PUTs and a DELETE
	}

	private static String linked(String packageName, String address) {
		return """
				<library:Library xmi:version="2.0" xmlns:xmi="http://www.omg.org/XMI"
				    xmlns:library="https://example.org/%s" name="Branch">
				  <books title="Tides"><author href="%s"/></books>
				</library:Library>
				""".formatted(packageName, address);
	}

	private static HttpResponse<String> put(HttpClient client, URI uri, String body) throws IOException, InterruptedException {
		return client.send(
				HttpRequest.newBuilder(uri).PUT(HttpRequest.BodyPublishers.ofString(body)).build(),
				HttpResponse.BodyHandlers.ofString());
	}

	private static HttpResponse<String> get(HttpClient client, URI uri) throws IOException, InterruptedException {
		return client.send(HttpRequest.newBuilder(uri).build(), HttpResponse.BodyHandlers.ofString());
	}

}
