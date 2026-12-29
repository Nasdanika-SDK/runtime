package org.nasdanika.sdk.runtime.tests.jvm;

import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Stream;

import org.eclipse.emf.cdo.common.branch.CDOBranch;
import org.eclipse.emf.cdo.common.branch.CDOBranchPoint;
import org.eclipse.emf.cdo.common.commit.CDOChangeSetData;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.nasdanika.sdk.runtime.models.jvm.JvmElement;
import org.nasdanika.sdk.runtime.models.jvm.Module;

/**
 * What is at a path of a {@link RepositoryVolume}: the repository, something of it that is not in the
 * model, such as a branch or a commit, or an element of the model.
 */
public sealed interface Place {

	/** The repository itself. */
	record Repository() implements Place {}

	record Branch(CDOBranch branch) implements Place {}

	/** The branches that were made from a branch. */
	record Branches(CDOBranch base) implements Place {}

	/** The commits to a branch. */
	record Commits(CDOBranch branch) implements Place {}

	/** A commit, and under it the modules as they were when it was made. */
	record Commit(CDOCommitInfo commit) implements Place {}

	/** What is different between two points, loaded when it is asked for. */
	record Changes(CDOBranchPoint from, CDOBranchPoint to, Supplier<CDOChangeSetData> data)
			implements Place {}

	/**
	 * A segment of the names of modules, which can be a module too, as {@code java.sql} is, with
	 * {@code java.sql.rowset} below it.
	 *
	 * @param name The segments up to this one, empty for the root
	 * @param module Null if this is only a folder
	 * @param places Those below, by the next segment
	 */
	record Modules(String name, Module module, Map<String, Modules> places) implements Place {

		public Stream<Module> modules() {
			Stream<Module> below = places.values().stream().flatMap(Modules::modules);
			return module == null ? below : Stream.concat(Stream.of(module), below);
		}

	}

	/** A package, a type or a member. */
	record Element(JvmElement element) implements Place {}

}
