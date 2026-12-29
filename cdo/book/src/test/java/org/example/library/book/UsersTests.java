package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.file.Files;
import java.nio.file.Path;

import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.net4j.tcp.ssl.SSLUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.UsersFile;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;

/**
 * Who is it, and who else can read what is sent.
 */
@Timeout(120)
class UsersTests {

	@Test
	void usersInAFile(@TempDir Path directory) throws Exception {
		// tag::users[]
		Path file = directory.resolve("users");
		UsersFile users = new UsersFile(file);
		users.put("ada", "open-sesame".toCharArray(), false); // <1>

		try (CDOServer server = CDOServer.builder()
				.repository("library", H2Databases.memory())
				.users(users) // <2>
				.listen("tcp://localhost:0")
				.start()) {
			String address = server.getAddresses().getFirst() + "/library";
			try (CDOClient client = CDOClient.builder(address)
					.credentials("ada", "open-sesame".toCharArray()) // <3>
					.build()) {
				client.inTransaction(Shelf::fill);
				String author = client.inSession(CDOSession::getUserID);
				assertThat(author).isEqualTo("ada"); // <4>
			}
			// end::users[]

			// tag::refused[]
			try (CDOClient client = CDOClient.builder(address)
					.credentials("ada", "guess".toCharArray())
					.build()) {
				assertThatThrownBy(client::openSession).isInstanceOf(RuntimeException.class);
			}
			try (CDOClient client = CDOClient.of(address)) {
				assertThatThrownBy(client::openSession).isInstanceOf(RuntimeException.class);
			}
			try (CDOClient client = server.client("library").build()) { // <1>
				assertThatThrownBy(client::openSession).isInstanceOf(RuntimeException.class);
			}
			// end::refused[]
		}
		assertThat(Files.readString(file)).startsWith("ada:600000:").doesNotContain("open-sesame");
	}

	@Test
	void theFileOfUsers(@TempDir Path directory) {
		UsersFile users = new UsersFile(directory.resolve("users"));
		users.put("root", "one".toCharArray(), true);
		users.put("ada", "two".toCharArray(), false);
		assertThat(users.getNames()).containsExactlyInAnyOrder("root", "ada");
		assertThat(users.isAdministrator("root")).isTrue();
		assertThat(users.isAdministrator("ada")).isFalse();
		assertThat(users.isAdministrator("nobody")).isFalse();

		users.updatePassword("ada", "two".toCharArray(), "three".toCharArray());
		users.authenticate("ada", "three".toCharArray());
		assertThatThrownBy(() -> users.authenticate("ada", "two".toCharArray())).isInstanceOf(SecurityException.class);
		assertThatThrownBy(() -> users.authenticate("nobody", "two".toCharArray())).isInstanceOf(SecurityException.class);
		assertThatThrownBy(() -> users.authenticate("ada", null)).isInstanceOf(SecurityException.class);

		assertThatThrownBy(() -> users.resetPassword("ada", "three".toCharArray(), "root", "x".toCharArray())).isInstanceOf(SecurityException.class);
		users.resetPassword("root", "one".toCharArray(), "ada", "four".toCharArray());
		users.authenticate("ada", "four".toCharArray());
		assertThat(users.isAdministrator("ada")).isFalse();

		assertThat(users.remove("ada")).isTrue();
		assertThat(users.remove("ada")).isFalse();
		assertThatThrownBy(() -> users.put("a:b", "x".toCharArray(), false)).isInstanceOf(IllegalArgumentException.class);
		assertThatThrownBy(() -> users.put("ada", new char[0], false)).isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void overTls(@TempDir Path directory) throws Exception {
		Path key = directory.resolve("key.p12");
		Path keytool = Path.of(System.getProperty("java.home"), "bin", "keytool");
		Process process = new ProcessBuilder(keytool.toString(), "-genkeypair", "-alias", "library",
				"-keyalg", "EC", "-dname", "CN=localhost", "-validity", "2",
				"-storetype", "PKCS12", "-keystore", key.toString(), "-storepass", "changeit")
			.redirectErrorStream(true)
			.start();
		String output = new String(process.getInputStream().readAllBytes());
		assertThat(process.waitFor()).as(output).isZero();

		// tag::tls[]
		SSLUtil.setDefaultKeyPath(key.toUri().toString()); // <1>
		SSLUtil.setDefaultTrustPath(key.toUri().toString()); // <2>
		SSLUtil.setDefaultPassPhrase("changeit");
		try (CDOServer server = CDOServer.builder()
				.repository("library", H2Databases.memory())
				.listen("ssl://localhost:0") // <3>
				.start();
				CDOClient client = CDOClient.of(server.getAddresses().getFirst() + "/library")) {
			client.inTransaction(Shelf::fill);
		}
		// end::tls[]
	}

}
