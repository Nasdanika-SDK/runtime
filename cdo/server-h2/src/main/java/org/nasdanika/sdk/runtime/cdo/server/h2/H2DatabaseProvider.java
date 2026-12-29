package org.nasdanika.sdk.runtime.cdo.server.h2;

import org.nasdanika.sdk.runtime.cdo.server.Database;
import org.nasdanika.sdk.runtime.cdo.server.DatabaseProvider;

/**
 * Databases with URLs that begin with {@code jdbc:h2:}.
 */
public class H2DatabaseProvider implements DatabaseProvider {

	@Override
	public boolean accepts(String jdbcUrl) {
		return jdbcUrl.startsWith("jdbc:h2:");
	}

	@Override
	public Database open(String jdbcUrl, String user, char[] password) {
		return H2Databases.url(jdbcUrl, user, password);
	}

}
