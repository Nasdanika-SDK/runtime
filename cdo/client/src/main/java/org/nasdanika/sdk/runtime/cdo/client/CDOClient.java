package org.nasdanika.sdk.runtime.cdo.client;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.ServiceLoader;

import org.eclipse.emf.cdo.net4j.CDONet4jSession;
import org.eclipse.emf.cdo.net4j.CDONet4jSessionConfiguration;
import org.eclipse.emf.cdo.net4j.CDONet4jUtil;
import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.net4j.Net4jUtil;
import org.eclipse.net4j.connector.IConnector;
import org.eclipse.net4j.signal.SignalProtocolDeactivatedException;
import org.eclipse.net4j.util.container.ContainerUtil;
import org.eclipse.net4j.util.container.IManagedContainer;
import org.eclipse.net4j.util.security.IPasswordCredentialsProvider;
import org.eclipse.net4j.util.security.PasswordCredentialsProvider;
import org.nasdanika.sdk.runtime.cdo.client.telemetry.Net4jTelemetry;
import org.nasdanika.sdk.runtime.common.NasdanikaException;
import org.nasdanika.sdk.runtime.common.telemetry.Telemetry;

import io.opentelemetry.api.OpenTelemetry;

/**
 * Sessions with a repository of a server. The address says how to reach it:
 *
 * <ul>
 * <li>{@code tcp://host:2036/repository}: on another computer or in another process, in the clear</li>
 * <li>{@code ssl://host:2036/repository}: the same over TLS. The key and the trust store are those of
 * Net4j, see {@code org.eclipse.net4j.tcp.ssl.SSLUtil}</li>
 * <li>{@code jvm://name/repository}: in this process</li>
 * </ul>
 *
 * One client has one connection, opened by the first session, and any number of sessions on it. A
 * program that uses several servers has a client for each.
 */
public final class CDOClient implements CDOSessionProvider {

	/** The port of a CDO server unless it is told another. */
	public static final int DEFAULT_PORT = 2036;

	private final String connection;
	private final String repository;
	private final IPasswordCredentialsProvider credentials;
	private final OpenTelemetry openTelemetry;
	private final boolean propagation;
	private final long signalTimeout;
	private final Iterable<? extends CDOSessionInitializer> initializers;

	private IManagedContainer container;
	private boolean closed;

	private CDOClient(Builder builder) {
		connection = builder.connection;
		repository = builder.repository;
		credentials = builder.credentials;
		openTelemetry = builder.openTelemetry == null ? Telemetry.current() : builder.openTelemetry;
		propagation = builder.propagation;
		signalTimeout = builder.signalTimeout;
		initializers = builder.initializers == null ? ServiceLoader.load(CDOSessionInitializer.class) : List.copyOf(builder.initializers);
	}

	/**
	 * A client without credentials, with the initializers of the installed modules and the current
	 * OpenTelemetry.
	 */
	public static CDOClient of(String address) {
		return builder(address).build();
	}

	/**
	 * @param address Such as {@code tcp://localhost:2036/library}
	 */
	public static Builder builder(String address) {
		return new Builder(address);
	}

	public static final class Builder {

		private final String connection;
		private final String repository;
		private IPasswordCredentialsProvider credentials;
		private OpenTelemetry openTelemetry;
		private boolean propagation = true;
		private long signalTimeout;
		private List<CDOSessionInitializer> initializers;

		private Builder(String address) {
			URI uri = URI.create(Objects.requireNonNull(address, "address"));
			String path = uri.getPath();
			if (uri.getScheme() == null || uri.getAuthority() == null || path == null || path.length() < 2) {
				throw new IllegalArgumentException("Not an address of a repository, such as tcp://localhost:2036/library: " + address);
			}
			connection = uri.getScheme() + "://" + uri.getAuthority();
			repository = path.substring(1);
		}

		/**
		 * The user of the sessions. The password is not sent, but only TLS hides everything else.
		 */
		public Builder credentials(String user, char[] password) {
			return credentials(new PasswordCredentialsProvider(user, password));
		}

		/**
		 * Asked when a session is opened and the server wants to know who it is.
		 */
		public Builder credentials(IPasswordCredentialsProvider newCredentials) {
			credentials = newCredentials;
			return this;
		}

		/**
		 * Receives the telemetry of the connection and of the sessions. The {@link Telemetry#current()
		 * current} one by default.
		 */
		public Builder openTelemetry(OpenTelemetry newOpenTelemetry) {
			openTelemetry = newOpenTelemetry;
			return this;
		}

		/**
		 * Whether to send the trace context to the server, so that its spans are in the same trace. True by
		 * default. It has to be false for a CDO server that is not a {@code CDOServer} of the runtime, because
		 * such a server does not expect it and closes the connection.
		 */
		public Builder propagation(boolean newPropagation) {
			propagation = newPropagation;
			return this;
		}

		/**
		 * How long to wait for an answer of the server, in milliseconds. A commit reports its progress, so
		 * the time starts again while it is being worked on.
		 */
		public Builder signalTimeout(long milliseconds) {
			signalTimeout = milliseconds;
			return this;
		}

		/**
		 * Adds an initializer. The first one takes the place of those of the installed modules.
		 */
		public Builder initializer(CDOSessionInitializer initializer) {
			if (initializers == null) {
				initializers = new ArrayList<>();
			}
			initializers.add(Objects.requireNonNull(initializer, "initializer"));
			return this;
		}

		public CDOClient build() {
			return new CDOClient(this);
		}

	}

	@Override
	public OpenTelemetry getOpenTelemetry() {
		return openTelemetry;
	}

	// tag::open[]
	@Override
	public CDOSession openSession() {
		CDONet4jSessionConfiguration configuration = CDONet4jUtil.createNet4jSessionConfiguration();
		configuration.setConnector(connect());
		configuration.setRepositoryName(repository);
		if (credentials != null) {
			configuration.setCredentialsProvider(credentials);
		}
		if (signalTimeout > 0) {
			configuration.setSignalTimeout(signalTimeout);
		}
		CDONet4jSession session = open(configuration);
		try {
			for (CDOSessionInitializer initializer: initializers) {
				initializer.initialize(session);
			}
		} catch (RuntimeException | Error e) {
			session.close();
			throw e;
		}
		return session;
	}
	// end::open[]

	private CDONet4jSession open(CDONet4jSessionConfiguration configuration) {
		try {
			return configuration.openNet4jSession();
		} catch (SignalProtocolDeactivatedException e) {
			throw new NasdanikaException("The server has closed the connection: " + this
					+ (propagation ? ". If it is not a server of the runtime, turn propagation off" : ""), e);
		}
	}

	// tag::connect[]
	private synchronized IConnector connect() {
		if (closed) {
			throw new IllegalStateException("Closed: " + this);
		}
		if (container == null) {
			container = ContainerUtil.createInitializedContainer(); // <1>
			Net4jTelemetry.install(container, openTelemetry, propagation); // <2>
		}
		try {
			return Net4jUtil.getConnector(container, connection); // <3>
		} catch (RuntimeException e) {
			throw new NasdanikaException("Cannot connect to " + connection + ": " + e.getMessage(), e);
		}
	}
	// end::connect[]

	@Override
	public synchronized void close() {
		closed = true;
		if (container != null) {
			container.deactivate();
			container = null;
		}
	}

	@Override
	public String toString() {
		return connection + "/" + repository;
	}

}
