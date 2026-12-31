package org.nasdanika.sdk.runtime.cdo.server.h2;

import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.UUID;

import org.eclipse.net4j.db.h2.H2Adapter;
import org.h2.jdbcx.JdbcDataSource;
import org.nasdanika.sdk.runtime.cdo.server.Database;
import org.nasdanika.sdk.runtime.common.NasdanikaException;

/**
 * Databases for repositories, in H2, which is a library and needs no installation.
 */
public final class H2Databases {

	private H2Databases() {

	}

	/**
	 * A database that is gone when it is closed. For tests.
	 */
	// tag::memory[]
	public static Database memory() {
		JdbcDataSource dataSource = dataSource("jdbc:h2:mem:" + UUID.randomUUID(), null, null);
		try {
			Connection keepAlive = dataSource.getConnection(); // <1>
			return new Database(new H2Adapter(), dataSource, () -> close(keepAlive));
		} catch (SQLException e) {
			throw new NasdanikaException(e);
		}
	}
	// end::memory[]

	private static void close(Connection connection) {
		try {
			connection.close();
		} catch (SQLException e) {
			throw new NasdanikaException(e);
		}
	}

	/**
	 * A database in one file. One process at a time can open it. What is committed is in the file when
	 * the commit returns, so it is still there if the process is killed. By default H2 waits for up to
	 * half a second before it writes.
	 *
	 * @param path H2 adds {@code .mv.db} to it
	 */
	// tag::file[]
	public static Database file(Path path) {
		String location = path.toAbsolutePath().normalize().toString().replace('\\', '/');
		if (location.contains(";")) { // <1>
			throw new IllegalArgumentException("No semicolons in the path of a database: " + path);
		}
		return url("jdbc:h2:file:" + location + ";TRACE_LEVEL_FILE=0;WRITE_DELAY=0", null, null); // <2>
	}
	// end::file[]

	/**
	 * Any database of H2, one on another computer included: {@code jdbc:h2:tcp://host/path}. Its
	 * settings are what the URL says and the defaults of H2, {@code WRITE_DELAY} among them.
	 *
	 * @param user May be null
	 * @param password May be null
	 */
	public static Database url(String url, String user, char[] password) {
		return new Database(new H2Adapter(), dataSource(url, user, password));
	}

	private static JdbcDataSource dataSource(String url, String user, char[] password) {
		JdbcDataSource dataSource = new JdbcDataSource();
		dataSource.setURL(url);
		if (user != null) {
			dataSource.setUser(user);
		}
		if (password != null) {
			dataSource.setPasswordChars(password.clone()); // H2 clears the array that it is given
		}
		return dataSource;
	}

}
