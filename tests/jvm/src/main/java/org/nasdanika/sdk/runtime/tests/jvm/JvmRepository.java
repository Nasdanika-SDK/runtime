package org.nasdanika.sdk.runtime.tests.jvm;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.eclipse.emf.cdo.common.branch.CDOBranch;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.eclipse.emf.cdo.eresource.CDOResource;
import org.eclipse.emf.cdo.session.CDOSession;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.CDORealm;
import org.nasdanika.sdk.runtime.cdo.client.EPackageInitializer;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.Database;
import org.nasdanika.sdk.runtime.cdo.server.RepositoryOptions;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;
import org.nasdanika.sdk.runtime.common.Closeable;
import org.nasdanika.sdk.runtime.common.NasdanikaException;
import org.nasdanika.sdk.runtime.common.telemetry.Telemetry;
import org.nasdanika.sdk.runtime.models.jvm.JavaVirtualMachine;
import org.nasdanika.sdk.runtime.models.jvm.JvmPackage;

/**
 * A repository of what JVMs are made of, in this process, with its database in one file or in memory.
 * A scan goes to the main branch or to another one, and is one commit, of what has changed since the
 * scan before it. If nothing has, there is no commit.
 */
public final class JvmRepository implements Closeable {

	/** The name of the repository. */
	public static final String NAME = "jvm";

	/** The resource with the virtual machine, on every branch. */
	public static final String RESOURCE = "/jvm";

	/** Writing hundreds of thousands of objects takes longer than Net4j waits for an answer. */
	private static final long TIMEOUT = TimeUnit.MINUTES.toMillis(10);

	private final Path file;
	private final Path temporary;
	private final Database database;
	private final CDOServer server;
	private final CDOClient client;
	private final CDOSession session;
	private final Statistics statistics;
	private boolean written;

	private JvmRepository(Database database, Path file, Path temporary) {
		this.database = database;
		this.file = file;
		this.temporary = temporary;
		server = CDOServer.builder()
				.repository(NAME, database, RepositoryOptions.DEFAULT
						.withPackages(JvmPackage.eINSTANCE))
				.start();
		client = server.client(NAME)
				.initializer(new EPackageInitializer(JvmPackage.eINSTANCE))
				.signalTimeout(TIMEOUT)
				.build();
		session = client.openSession();
		statistics = new Statistics(server.getRepository(NAME), database.dataSource());
	}

	/** A repository in memory, gone when it is closed. */
	public static JvmRepository memory() {
		return new JvmRepository(H2Databases.memory(), null, null);
	}

	/**
	 * A repository in a file, created if there is none.
	 *
	 * @param path Without {@code .mv.db}, which is the extension of H2
	 */
	public static JvmRepository open(Path path) {
		return new JvmRepository(database(path), path, null);
	}

	/**
	 * A copy of a repository, for looking at it. A CDO server writes to its database even if nobody
	 * else does, and H2 lets one process in. With a copy the file can be read-only, or in use.
	 */
	public static JvmRepository copy(Path path) throws IOException {
		Path temporary = Files.createTempDirectory("jvm-repository-");
		Path copy = temporary.resolve(NAME);
		Files.copy(file(path), file(copy));
		temporary.toFile().deleteOnExit(); // If somebody closes the terminal, after the file
		file(copy).toFile().deleteOnExit();
		return new JvmRepository(database(copy), copy, temporary);
	}

	private static Database database(Path path) {
		String location = path.toAbsolutePath().normalize().toString().replace('\\', '/');
		return H2Databases.url(
				"jdbc:h2:file:" + location + ";TRACE_LEVEL_FILE=0;COMPRESS=TRUE", null, null);
	}

	/** The file of H2 for a path without the extension, or with it. */
	public static Path file(Path path) {
		return path.toString().endsWith(".mv.db") ? path : path.resolveSibling(path.getFileName() + ".mv.db");
	}

	public CDOSession getSession() {
		return session;
	}

	public Statistics getStatistics() {
		return statistics;
	}

	/** The size of the file in bytes, or -1 if the repository is in memory. */
	public long getSize() {
		try {
			return file == null ? -1 : Files.size(file(file));
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

	public CDOBranch getMainBranch() {
		return session.getBranchManager().getMainBranch();
	}

	/** A branch from the main one as it is now, or the one that has this name already. */
	public CDOBranch branch(String name) {
		CDOBranch branch = getMainBranch().getBranch(name);
		return branch == null ? getMainBranch().createBranch(name) : branch;
	}

	/**
	 * Writes a scan to a branch.
	 *
	 * @param scan Is taken apart
	 * @return The commit, or empty if everything was there already
	 */
	// tag::put[]
	public Optional<CDOCommitInfo> put(JavaVirtualMachine scan, CDOBranch branch, String comment) {
		CDORealm realm = new CDORealm(session, Telemetry.current(),
				CDORealm.Options.DEFAULT.withBranch(branch.getPathName()));
		boolean changed = realm.inTransaction(transaction -> {
			transaction.setCommitComment(comment);
			CDOResource resource = transaction.getOrCreateResource(RESOURCE);
			if (resource.getContents().isEmpty()) {
				resource.getContents().add(scan); // <1>
			} else {
				Reconciler.reconcile( // <2>
						scan, resource.getContents().getFirst(), JvmPackage.Literals.PACKAGE);
			}
			return transaction.isDirty();
		});
		written |= changed;
		return changed ? Optional.of(lastCommit(branch)) : Optional.empty();
	}
	// end::put[]

	/** The last commit of a branch, as the server knows it. */
	public CDOCommitInfo lastCommit(CDOBranch branch) {
		return session.getCommitInfoManager().getCommitInfo(branch, Long.MAX_VALUE, false);
	}

	@Override
	public void close() {
		session.close();
		client.close();
		server.close();
		if (written && file != null) {
			compact();
		}
		if (temporary != null) {
			try {
				Files.deleteIfExists(file(file));
				Files.deleteIfExists(temporary);
			} catch (IOException e) {
				throw new UncheckedIOException(e);
			}
		}
	}

	// tag::compact[]
	/** H2 leaves space that it no longer uses in the file, most of it after a large commit. */
	private void compact() {
		try (Connection connection = database.dataSource().getConnection();
				Statement statement = connection.createStatement()) {
			statement.execute("SHUTDOWN COMPACT");
		} catch (SQLException e) {
			throw new NasdanikaException(e);
		}
	}
	// end::compact[]

}
