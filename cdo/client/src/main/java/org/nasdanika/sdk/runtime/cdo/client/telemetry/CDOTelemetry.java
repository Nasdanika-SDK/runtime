package org.nasdanika.sdk.runtime.cdo.client.telemetry;

import org.eclipse.emf.cdo.common.CDOCommonRepository;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;

import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.common.AttributesBuilder;

/**
 * The attributes of spans about repositories, the same on the client and on the server.
 */
public final class CDOTelemetry {

	/** The name of the repository, which another one may have too. */
	public static final AttributeKey<String> REPOSITORY = AttributeKey.stringKey("cdo.repository");

	/** What the addresses of its objects begin with. In a repository of {@code CDOServer} it is the name. */
	public static final AttributeKey<String> REPOSITORY_UUID = AttributeKey.stringKey("cdo.repository.uuid");

	/**
	 * When the repository was created, in milliseconds. It is stored in the repository, so it stays the same
	 * after a restart and in a copy, and tells it from others of the same name.
	 */
	public static final AttributeKey<Long> REPOSITORY_CREATED = AttributeKey.longKey("cdo.repository.created");

	public static final AttributeKey<String> BRANCH = AttributeKey.stringKey("cdo.branch");

	/** The time stamp of the commit, which identifies it in its repository. */
	public static final AttributeKey<Long> COMMIT_TIMESTAMP = AttributeKey.longKey("cdo.commit.timestamp");

	public static final AttributeKey<Long> COMMIT_NEW = AttributeKey.longKey("cdo.commit.new");

	public static final AttributeKey<Long> COMMIT_CHANGED = AttributeKey.longKey("cdo.commit.changed");

	public static final AttributeKey<Long> COMMIT_DETACHED = AttributeKey.longKey("cdo.commit.detached");

	/** How many times the command was refused because somebody else had changed the same objects. */
	public static final AttributeKey<Long> CONFLICTS = AttributeKey.longKey("cdo.conflicts");

	private CDOTelemetry() {

	}

	/**
	 * Adds what identifies the repository, on either side.
	 */
	public static void describe(CDOCommonRepository repository, AttributesBuilder attributes) {
		attributes
				.put(REPOSITORY, repository.getName())
				.put(REPOSITORY_UUID, repository.getUUID())
				.put(REPOSITORY_CREATED, repository.getCreationTime());
	}

	/**
	 * Adds what identifies the commit, so that a revision leads to the trace that made it, and how much
	 * it has changed.
	 */
	public static void describe(CDOCommitInfo commit, AttributesBuilder attributes) {
		attributes
				.put(COMMIT_TIMESTAMP, commit.getTimeStamp())
				.put(COMMIT_NEW, commit.getNewObjects().size())
				.put(COMMIT_CHANGED, commit.getChangedObjects().size())
				.put(COMMIT_DETACHED, commit.getDetachedObjects().size());
	}

}
