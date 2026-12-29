package org.nasdanika.sdk.runtime.cdo.server;

import java.util.Objects;
import java.util.ServiceLoader;

import javax.sql.DataSource;

import org.eclipse.net4j.db.IDBAdapter;
import org.nasdanika.sdk.runtime.common.Closeable;

/**
 * Where a repository keeps its models.
 *
 * @param adapter Knows the SQL of the database
 * @param dataSource Connects to it
 * @param onClose Runs when the server that uses the database has closed. Null if there is nothing to do
 */
// tag::database[]
public record Database(IDBAdapter adapter, DataSource dataSource, Runnable onClose) implements Closeable {
// end::database[]

	public Database {
		Objects.requireNonNull(adapter, "adapter");
		Objects.requireNonNull(dataSource, "dataSource");
	}

	public Database(IDBAdapter adapter, DataSource dataSource) {
		this(adapter, dataSource, null);
	}

	/**
	 * Asks the installed modules for a database by its JDBC URL.
	 *
	 * @param user May be null
	 * @param password May be null
	 * @throws IllegalArgumentException If none of them knows such URLs
	 */
	public static Database of(String url, String user, char[] password) {
		for (DatabaseProvider provider: ServiceLoader.load(DatabaseProvider.class)) {
			if (provider.accepts(url)) {
				return provider.open(url, user, password);
			}
		}
		throw new IllegalArgumentException("None of the installed modules provides a database for " + url);
	}

	@Override
	public void close() {
		if (onClose != null) {
			onClose.run();
		}
	}

}
