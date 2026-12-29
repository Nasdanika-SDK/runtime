package org.nasdanika.sdk.runtime.cdo.client.cli;

import org.eclipse.emf.cdo.session.CDOSession;
import org.nasdanika.sdk.runtime.cdo.client.CDORealm;
import org.nasdanika.sdk.runtime.common.NasdanikaResourceSet;
import org.nasdanika.sdk.runtime.common.telemetry.Telemetry;

import picocli.CommandLine.Option;

/**
 * The options of a {@link CDORealm}.
 */
public class RealmMixIn {

	@Option(
			names = "--branch",
			description = "Path of the branch, such as MAIN/draft. The main one by default")
	private String branch;

	@Option(
			names = "--attempts",
			defaultValue = "5",
			description = {
				"How many times to try to change something",
				"that somebody else is changing",
				"at the same time.",
				"Default is ${DEFAULT-VALUE}" })
	private int attempts;

	public CDORealm.Options getOptions() {
		return CDORealm.Options.DEFAULT
				.withBranch(branch)
				.withAttempts(attempts)
				.withResourceSets(NasdanikaResourceSet::createAndConfigure);
	}

	public CDORealm createRealm(CDOSession session) {
		return new CDORealm(session, Telemetry.current(), getOptions());
	}

}
