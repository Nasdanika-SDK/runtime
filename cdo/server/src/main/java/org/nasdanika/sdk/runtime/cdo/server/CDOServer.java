package org.nasdanika.sdk.runtime.cdo.server;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

import org.eclipse.emf.cdo.server.CDOServerUtil;
import org.eclipse.emf.cdo.server.IRepository;
import org.eclipse.emf.cdo.server.db.CDODBUtil;
import org.eclipse.emf.cdo.server.db.IDBStore;
import org.eclipse.emf.cdo.server.db.mapping.IMappingStrategy;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.net4j.Net4jUtil;
import org.eclipse.net4j.acceptor.IAcceptor;
import org.eclipse.net4j.tcp.ITCPAcceptor;
import org.eclipse.net4j.util.container.ContainerUtil;
import org.eclipse.net4j.util.container.IManagedContainer;
import org.eclipse.net4j.util.security.IAuthenticator;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.telemetry.Net4jTelemetry;
import org.nasdanika.sdk.runtime.common.Closeable;
import org.nasdanika.sdk.runtime.common.NasdanikaException;
import org.nasdanika.sdk.runtime.common.telemetry.Telemetry;

import io.opentelemetry.api.OpenTelemetry;

/**
 * A server with repositories. The process it runs in always reaches them, see {@link #client(String)},
 * and others do if it listens to an address.
 *
 * <pre>
 * try (CDOServer server = CDOServer.builder()
 *         .repository("library", database)
 *         .start()) {
 *     CDOClient client = server.client("library").build();
 *     ...
 * }
 * </pre>
 */
public final class CDOServer implements Closeable {

	private record RepositoryDefinition(Database database, RepositoryOptions options) {}

	private final IManagedContainer container;
	private final Map<String, IRepository> repositories = new LinkedHashMap<>();
	private final List<Database> databases;
	private final List<String> addresses = new ArrayList<>();
	private final OpenTelemetry openTelemetry;
	/** Names the way in from this process, which a JVM may have several of. */
	private final String name = UUID.randomUUID().toString();

	private CDOServer(Builder builder) {
		openTelemetry = builder.openTelemetry == null ? Telemetry.current() : builder.openTelemetry;
		databases = builder.definitions.values().stream().map(RepositoryDefinition::database).toList();
		container = ContainerUtil.createInitializedContainer();
		try {
			start(builder);
		} catch (RuntimeException | Error e) {
			close();
			throw e;
		}
	}

	// tag::start[]
	private void start(Builder builder) {
		Net4jTelemetry.install(container, openTelemetry); // <1>
		builder.definitions.forEach((repositoryName, definition) -> {
			IRepository repository = createRepository(repositoryName, definition);
			if (builder.users != null) {
				repository.getSessionManager().setAuthenticator(builder.users); // <2>
			}
			definition.options().customizer().customize(container, repository); // <3>
			repositories.put(repositoryName, repository);
		});
		Net4jUtil.getAcceptor(container, "jvm", name); // <4>
		for (String address: builder.addresses) {
			addresses.add(listen(address));
		}
	}
	// end::start[]

	// tag::repository[]
	private IRepository createRepository(String repositoryName, RepositoryDefinition definition) {
		RepositoryOptions options = definition.options();
		Map<String, String> properties = new HashMap<>();
		properties.put(IRepository.Props.OVERRIDE_UUID, repositoryName); // <1>
		properties.put(IRepository.Props.SUPPORTING_AUDITS, String.valueOf(options.audits()));
		properties.put(IRepository.Props.SUPPORTING_BRANCHES, String.valueOf(options.branches()));
		properties.put(IMappingStrategy.Props.QUALIFIED_NAMES, "true"); // <2>
		properties.put(IMappingStrategy.Props.FORCE_NAMES_WITH_ID, "true"); // <3>
		properties.put(IRepository.Props.ENSURE_REFERENTIAL_INTEGRITY, "true"); // <4>
		properties.put(IDBStore.Props.DISABLE_SQL_QUERY_HANDLER, // <5>
				String.valueOf(!options.sqlQueries()));
		properties.putAll(options.properties());

		IMappingStrategy mapping = CDODBUtil.createHorizontalMappingStrategy(
				options.audits(), options.branches());
		mapping.setProperties(new HashMap<>(properties));
		Database database = definition.database();
		IDBStore store = CDODBUtil.createStore(
				mapping,
				database.adapter(),
				database.adapter().createConnectionProvider(database.dataSource()),
				new HashMap<>(properties));
		Evolution.configure(store, options); // <6>

		IRepository repository = CDOServerUtil.createRepository(
				repositoryName, store, properties);
		repository.setInitialPackages(options.packages().toArray(EPackage[]::new));
		repository.addHandler(new CommitTelemetry()); // <7>
		CDOServerUtil.addRepository(container, repository); // <8>
		return repository;
	}
	// end::repository[]

	private String listen(String address) {
		int schemeEnd = address.indexOf("://");
		if (schemeEnd < 1) {
			throw new IllegalArgumentException("Not an address to listen to, such as tcp://localhost:2036: " + address);
		}
		String type = address.substring(0, schemeEnd);
		String location = address.substring(schemeEnd + 3);
		IAcceptor acceptor = Net4jUtil.getAcceptor(container, type, location);
		if (acceptor instanceof ITCPAcceptor tcpAcceptor) {
			if (tcpAcceptor.getBoundPort() <= 0) {
				throw new NasdanikaException("Cannot listen to " + address + ". Is the port in use?");
			}
			return type + "://" + location.replaceFirst(":\\d+$", "") + ":" + tcpAcceptor.getBoundPort();
		}
		return address;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static final class Builder {

		private final Map<String, RepositoryDefinition> definitions = new LinkedHashMap<>();
		private final List<String> addresses = new ArrayList<>();
		private IAuthenticator users;
		private OpenTelemetry openTelemetry;

		private Builder() {

		}

		/**
		 * With history and branches and without queries in SQL.
		 */
		public Builder repository(String repositoryName, Database database) {
			return repository(repositoryName, database, RepositoryOptions.DEFAULT);
		}

		/**
		 * @param database Closed with the server
		 */
		public Builder repository(String repositoryName, Database database, RepositoryOptions options) {
			Objects.requireNonNull(database, "database");
			Objects.requireNonNull(options, "options");
			if (!repositoryName.matches("[\\w.-]+")) {
				throw new IllegalArgumentException("A name of a repository is of letters, digits, dots, dashes and underscores: " + repositoryName);
			}
			if (definitions.putIfAbsent(repositoryName, new RepositoryDefinition(database, options)) != null) {
				throw new IllegalArgumentException("There are two repositories " + repositoryName);
			}
			return this;
		}

		/**
		 * Lets other processes in. Without users, everybody who can reach the address may do everything.
		 *
		 * @param address Such as {@code tcp://localhost:2036}, for this computer only, {@code
		 * tcp://0.0.0.0:2036} for all, or {@code ssl://0.0.0.0:2036} for all and over TLS. Port 0 is any
		 * free one, see {@link CDOServer#getAddresses()}
		 */
		public Builder listen(String address) {
			addresses.add(Objects.requireNonNull(address, "address"));
			return this;
		}

		/**
		 * Asks everybody who opens a session for a name and a password, this process too.
		 */
		public Builder users(IAuthenticator newUsers) {
			users = newUsers;
			return this;
		}

		/**
		 * Receives the telemetry of the server. The {@link Telemetry#current() current} one by default.
		 */
		public Builder openTelemetry(OpenTelemetry newOpenTelemetry) {
			openTelemetry = newOpenTelemetry;
			return this;
		}

		public CDOServer start() {
			if (definitions.isEmpty()) {
				throw new IllegalStateException("A server without repositories");
			}
			return new CDOServer(this);
		}

	}

	/**
	 * What other processes connect to, with the ports that were bound.
	 */
	public List<String> getAddresses() {
		return List.copyOf(addresses);
	}

	/**
	 * A client for the process of the server, without a network between them.
	 */
	public CDOClient.Builder client(String repositoryName) {
		getRepository(repositoryName);
		return CDOClient.builder("jvm://" + name + "/" + repositoryName).openTelemetry(openTelemetry);
	}

	/**
	 * The repository as CDO's server sees it.
	 */
	public IRepository getRepository(String repositoryName) {
		IRepository repository = repositories.get(repositoryName);
		if (repository == null) {
			throw new IllegalArgumentException("There is no repository " + repositoryName + ", but " + repositories.keySet());
		}
		return repository;
	}

	@Override
	public void close() {
		container.deactivate();
		databases.forEach(Database::close);
	}

}
