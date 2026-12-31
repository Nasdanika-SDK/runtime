package org.nasdanika.sdk.runtime.cdo.server.h2;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.cdo.server.Database;

@Timeout(60)
class H2DatabasesTests {

	private static final int COMMITS = 50;

	/** A program that commits one row after another, and is gone right after the last. */
	static final class Killed {

		public static void main(String[] args) throws SQLException {
			try (Connection connection = H2Databases.file(Path.of(args[0])).dataSource().getConnection()) {
				connection.setAutoCommit(false);
				try (Statement statement = connection.createStatement()) {
					statement.execute("CREATE TABLE LOANS (ID INT PRIMARY KEY)");
				}
				try (PreparedStatement insert = connection.prepareStatement("INSERT INTO LOANS VALUES (?)")) {
					for (int id = 0; id < COMMITS; ++id) {
						insert.setInt(1, id);
						insert.executeUpdate();
						connection.commit();
					}
				}
				Runtime.getRuntime().halt(0); // No shutdown hooks, and H2 does not close the file
			}
		}

	}

	/** By default H2 writes up to half a second after a commit, and a server that is killed loses what it has confirmed. */
	@Test
	void whatIsCommittedOutlivesTheProgram(@TempDir Path directory) throws Exception {
		Path file = directory.resolve("library");
		String classPath = Stream.of("jdk.module.path", "java.class.path")
				.map(System::getProperty)
				.filter(Objects::nonNull)
				.collect(Collectors.joining(File.pathSeparator))
				+ File.pathSeparator + Path.of("target", "test-classes").toAbsolutePath();
		ProcessBuilder builder = new ProcessBuilder(
				Path.of(System.getProperty("java.home"), "bin", "java").toString(),
				Killed.class.getName(),
				file.toString()).redirectErrorStream(true);
		builder.environment().put("CLASSPATH", classPath); // Longer than a command line of Windows may be
		Process program = builder.start();
		String output = new String(program.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
		assertThat(program.waitFor()).as(output).isZero();

		try (Database database = H2Databases.file(file);
				Connection connection = database.dataSource().getConnection();
				Statement statement = connection.createStatement();
				ResultSet count = statement.executeQuery("SELECT COUNT(*) FROM LOANS")) {
			assertThat(count.next()).isTrue();
			assertThat(count.getInt(1)).isEqualTo(COMMITS);
		}
	}

}
