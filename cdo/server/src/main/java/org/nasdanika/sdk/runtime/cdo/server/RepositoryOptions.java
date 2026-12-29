package org.nasdanika.sdk.runtime.cdo.server;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.cdo.server.IRepository;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.net4j.util.container.IManagedContainer;

/**
 * What a repository can do. It is decided when the repository is started for the first time, because the
 * tables depend on it.
 *
 * @param audits Keeps the history: every revision of every object, and views at a time
 * @param branches Lets clients create branches. Needs the history
 * @param sqlQueries Lets clients read the tables with queries in SQL. Whoever may open a session may
 * then read everything, whatever a security manager says
 * @param packages Known to the repository from the beginning, rather than from the first commit that
 * needs them. A security manager cannot judge about a class that it does not know
 * @param properties More properties of the repository and of its mapping to tables, for the interfaces
 * {@code IRepository.Props} and {@code IMappingStrategy.Props}. They win over those above
 * @param evolution Folder for the records of changes of the tables, null to change nothing. When a
 * repository is opened with a package that is not the same any more, the tables follow it. Without it
 * the repository is not opened
 * @param customizer Called before the server is reachable
 */
// tag::options[]
public record RepositoryOptions(
		boolean audits,
		boolean branches,
		boolean sqlQueries,
		List<EPackage> packages,
		Map<String, String> properties,
		Path evolution,
		Customizer customizer) {

	public static final RepositoryOptions DEFAULT = new RepositoryOptions(
			true, true, false, List.of(), Map.of(), null, (_, _) -> {});
// end::options[]

	/**
	 * Adds what CDO offers and this module does not know, such as a security manager.
	 */
	// tag::customizer[]
	@FunctionalInterface
	public interface Customizer {

		void customize(IManagedContainer container, IRepository repository);

	}
	// end::customizer[]

	public RepositoryOptions {
		packages = List.copyOf(packages);
		properties = Map.copyOf(properties);
	}

	/** Objects without a past: fewer rows, and no views at a time, no branches. */
	public RepositoryOptions withoutHistory() {
		return new RepositoryOptions(false, false, sqlQueries, packages, properties, evolution, customizer);
	}

	public RepositoryOptions withSqlQueries() {
		return new RepositoryOptions(audits, branches, true, packages, properties, evolution, customizer);
	}

	public RepositoryOptions withPackages(EPackage... newPackages) {
		return new RepositoryOptions(audits, branches, sqlQueries, List.of(newPackages), properties, evolution, customizer);
	}

	public RepositoryOptions withProperty(String name, String value) {
		Map<String, String> newProperties = new HashMap<>(properties);
		newProperties.put(name, value);
		return new RepositoryOptions(audits, branches, sqlQueries, packages, newProperties, evolution, customizer);
	}

	/**
	 * Lets the tables follow the packages. The first thing that is written to the folder is a copy of the
	 * repository. All packages that are stored in the repository have to be known to the process.
	 */
	public RepositoryOptions withEvolution(Path folder) {
		return new RepositoryOptions(audits, branches, sqlQueries, packages, properties, folder, customizer);
	}

	public RepositoryOptions withCustomizer(Customizer newCustomizer) {
		return new RepositoryOptions(audits, branches, sqlQueries, packages, properties, evolution, newCustomizer);
	}

}
