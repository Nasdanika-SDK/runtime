package org.nasdanika.sdk.runtime.cdo.client.cli;

import picocli.CommandLine.Option;

/**
 * A name and a password. The password can be asked for on the console or come from the environment, so
 * that it is neither seen on the screen nor kept in the history of the shell.
 */
public class CredentialsMixIn {

	@Option(
			names = "--user",
			description = "User name")
	private String user;

	@Option(
			names = "--password",
			arity = "0..1",
			interactive = true,
			defaultValue = "${env:CDO_PASSWORD}",
			description = {
				"Password. Asked for on the console",
				"if there is no value. Taken from",
				"the environment variable CDO_PASSWORD",
				"if there is no option" })
	private char[] password;

	public String getUser() {
		return user;
	}

	public char[] getPassword() {
		return password;
	}

}
