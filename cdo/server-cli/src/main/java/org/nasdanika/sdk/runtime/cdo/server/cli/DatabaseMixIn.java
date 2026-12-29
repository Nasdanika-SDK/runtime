package org.nasdanika.sdk.runtime.cdo.server.cli;

import java.nio.file.Path;

import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.Database;
import org.nasdanika.sdk.runtime.cdo.server.RepositoryOptions;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;

import picocli.CommandLine.ArgGroup;
import picocli.CommandLine.Option;

/**
 * A repository and the database that it is in.
 */
public class DatabaseMixIn {

	/** One of the two. */
	private static class Location {

		@Option(
				names = "--file",
				description = {
					"File of the database, in the format of H2.",
					"Created if it does not exist" })
		private Path file;

		@Option(
				names = "--url",
				description = {
					"JDBC URL of a database,",
					"such as jdbc:h2:tcp://host/path" })
		private String url;

	}

	@ArgGroup(exclusive = true, multiplicity = "1")
	private Location location;

	@Option(
			names = "--db-user",
			description = "User of the database")
	private String user;

	@Option(
			names = "--db-password",
			arity = "0..1",
			interactive = true,
			defaultValue = "${env:CDO_DB_PASSWORD}",
			description = {
				"Password for the database. Asked for",
				"on the console if there is no value.",
				"Taken from the environment variable",
				"CDO_DB_PASSWORD if there is no option" })
	private char[] password;

	@Option(
			names = "--repository",
			defaultValue = "repository",
			description = "Name of the repository. Default is ${DEFAULT-VALUE}")
	private String repository;

	@Option(
			names = "--no-history",
			description = {
				"Keeps the present only. It is decided",
				"when the database is created" })
	private boolean noHistory;

	@Option(
			names = "--evolution",
			paramLabel = "<folder>",
			description = {
				"Lets the tables of the repository follow",
				"models that have changed since it was filled.",
				"A copy of the repository and a log are",
				"written to the folder first" })
	private Path evolution;

	public String getRepository() {
		return repository;
	}

	public CDOServer.Builder addTo(CDOServer.Builder builder) {
		RepositoryOptions options = noHistory ? RepositoryOptions.DEFAULT.withoutHistory() : RepositoryOptions.DEFAULT;
		return builder.repository(repository, open(), evolution == null ? options : options.withEvolution(evolution));
	}

	private Database open() {
		return location.file == null ? Database.of(location.url, user, password) : H2Databases.file(location.file);
	}

}
