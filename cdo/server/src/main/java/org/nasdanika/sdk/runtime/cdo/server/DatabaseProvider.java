package org.nasdanika.sdk.runtime.cdo.server;

/**
 * A service of a module that knows how to keep repositories in a kind of database.
 */
// tag::provider[]
public interface DatabaseProvider {

	boolean accepts(String jdbcUrl);

	Database open(String jdbcUrl, String user, char[] password);

}
// end::provider[]
