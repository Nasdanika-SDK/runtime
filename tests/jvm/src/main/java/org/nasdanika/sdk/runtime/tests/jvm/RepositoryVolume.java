package org.nasdanika.sdk.runtime.tests.jvm;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.NoSuchFileException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

import org.eclipse.emf.cdo.common.branch.CDOBranch;
import org.eclipse.emf.cdo.common.branch.CDOBranchPoint;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.emf.cdo.view.CDOView;
import org.nasdanika.sdk.runtime.common.Closeable;
import org.nasdanika.sdk.runtime.models.jvm.JavaVirtualMachine;
import org.nasdanika.sdk.runtime.models.jvm.JvmElement;
import org.nasdanika.sdk.runtime.models.jvm.Module;
import org.nasdanika.sdk.runtime.models.jvm.Package;
import org.nasdanika.sdk.runtime.models.jvm.Type;
import org.nasdanika.sdk.runtime.volume.GenericVolume;

/**
 * A repository of modules as a read-only generic volume. A branch has its commits, the modules as they
 * are now, and the branches that were made from it, and a commit has the modules as they were then:
 *
 * <pre>
 * MAIN/Modules/java/sql                                   a module, and the folder of java.sql.rowset
 * MAIN/Modules/java/sql/rowset/javax.sql.rowset           a package
 * MAIN/Modules/java/base/java.lang/String/strip()String   a method
 * MAIN/Commits/2026-12-29 17:44:17 JDK 17/java/base       a module at the time of a commit
 * MAIN/Commits/2026-12-29 17:44:41 JDK 25/Changes         what is different after a commit
 * MAIN/Branches/without services/Modules                  the modules on another branch
 * </pre>
 *
 * Modules are in folders by the segments of their names, as in a Maven repository. A segment has no
 * dots, and the name of a package usually has some, so they do not get in each other's way.
 *
 * <p>
 * Nothing is loaded before somebody looks at it: a place opens a view of its moment, and the view loads
 * an object when it is asked for one.
 */
public final class RepositoryVolume implements GenericVolume<Place>, Closeable {

	public static final String COMMITS = "Commits";
	public static final String MODULES = "Modules";
	public static final String BRANCHES = "Branches";
	public static final String CHANGES = "Changes";

	private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());

	private final CDOSession session;
	private final Map<CDOBranchPoint, CDOView> views = new HashMap<>();
	private final Map<CDOBranchPoint, Place.Modules> modules = new HashMap<>();

	public RepositoryVolume(CDOSession session) {
		this.session = session;
	}

	public CDOSession getSession() {
		return session;
	}

	/** A time as the labels of commits have it. */
	public static String time(long timeStamp) {
		return TIME.format(Instant.ofEpochMilli(timeStamp));
	}

	// tag::views[]
	/** The repository as it was, or is, at a point of a branch. */
	public CDOView view(CDOBranchPoint point) {
		return views.computeIfAbsent(point, session::openView); // <1>
	}

	/** The modules as they were, or are, at a point of a branch. */
	public Place.Modules modules(CDOBranchPoint point) {
		return modules.computeIfAbsent(point, _ -> {
			CDOView view = view(point);
			Map<String, Module> byName = new TreeMap<>();
			if (view.hasResource(JvmRepository.RESOURCE)) {
				JavaVirtualMachine vm = (JavaVirtualMachine)
						view.getResource(JvmRepository.RESOURCE).getContents().getFirst();
				vm.getModules().forEach(module -> byName.put(module.getName(), module)); // <2>
			}
			return places("", byName);
		});
	}
	// end::views[]

	private static Place.Modules places(String name, Map<String, Module> modules) {
		Map<String, Map<String, Module>> below = new TreeMap<>();
		int start = name.isEmpty() ? 0 : name.length() + 1;
		modules.forEach((moduleName, module) -> {
			if (moduleName.length() > name.length()) {
				int end = moduleName.indexOf('.', start);
				String segment = moduleName.substring(start, end < 0 ? moduleName.length() : end);
				below.computeIfAbsent(segment, _ -> new TreeMap<>()).put(moduleName, module);
			}
		});
		Map<String, Place.Modules> places = new LinkedHashMap<>();
		below.forEach((segment, inside) -> places.put(segment, places(name.isEmpty() ? segment : name + "." + segment, inside)));
		return new Place.Modules(name, modules.get(name), places);
	}

	/** The commits to a branch, the last one first. */
	public List<CDOCommitInfo> commits(CDOBranch branch) {
		List<CDOCommitInfo> ret = new ArrayList<>();
		session.getCommitInfoManager().getCommitInfos(branch, CDOBranchPoint.UNSPECIFIED_DATE, CDOBranchPoint.UNSPECIFIED_DATE, ret::add);
		ret.sort(Comparator.comparingLong(CDOCommitInfo::getTimeStamp).reversed());
		return ret;
	}

	/** All branches, each after the one that it was made from. */
	public List<CDOBranch> branches() {
		List<CDOBranch> ret = new ArrayList<>(List.of(session.getBranchManager().getMainBranch()));
		for (int i = 0; i < ret.size(); ++i) {
			ret.addAll(Arrays.asList(ret.get(i).getBranches()));
		}
		return ret;
	}

	// --- The tree ---

	// tag::children[]
	/** What is below a place, by label. */
	private Map<String, Place> children(Place place) {
		Map<String, Place> ret = new LinkedHashMap<>();
		switch (place) {
			case Place.Repository() -> {
				CDOBranch main = session.getBranchManager().getMainBranch();
				ret.put(main.getName(), new Place.Branch(main));
			}
			case Place.Branch(CDOBranch branch) -> {
				ret.put(MODULES, modules(branch.getHead()));
				ret.put(COMMITS, new Place.Commits(branch));
				if (!branch.isMainBranch()) {
					CDOBranchPoint base = branch.getBase();
					CDOBranchPoint head = branch.getPoint(session.getLastUpdateTime());
					ret.put(CHANGES, new Place.Changes(base, head,
							() -> session.compareRevisions(base, head))); // <1>
				}
				if (branch.getBranches().length > 0) {
					ret.put(BRANCHES, new Place.Branches(branch));
				}
			}
			case Place.Branches(CDOBranch base) -> {
				for (CDOBranch branch: base.getBranches()) {
					ret.put(segment(branch.getName()), new Place.Branch(branch));
				}
			}
			case Place.Commits(CDOBranch branch) ->
				commits(branch).forEach(commit -> ret.put(label(commit, ret), new Place.Commit(commit)));
			case Place.Commit(CDOCommitInfo commit) -> {
				CDOBranchPoint before = before(commit);
				if (before.getBranch() != null && !modules(before).places().isEmpty()) { // <2>
					ret.put(CHANGES, new Place.Changes(before, commit, () -> commit));
				}
				ret.putAll(modules(commit.getBranch().getPoint(commit.getTimeStamp())).places());
			}
			case Place.Modules modules -> {
				ret.putAll(modules.places());
				if (modules.module() != null) {
					elements(modules.module().getPackages(), ret);
				}
			}
			case Place.Element(Package element) -> elements(element.getTypes(), ret);
			case Place.Element(Type type) -> {
				elements(type.getFields(), ret);
				elements(type.getMethods(), ret);
			}
			case Place.Element _, Place.Changes _ -> { }
		}
		return ret;
	}
	// end::children[]

	/**
	 * The moment before a commit: of the branch, or of its base if the commit is the first on the branch.
	 * The main branch has a base without a branch.
	 */
	private CDOBranchPoint before(CDOCommitInfo commit) {
		CDOBranch branch = commit.getBranch();
		CDOBranchPoint base = branch.getBase();
		long before = commit.getTimeStamp() - 1;
		boolean earlier = before > (branch.isMainBranch() ? session.getRepositoryInfo().getCreationTime() : base.getTimeStamp());
		return earlier ? branch.getPoint(before) : base;
	}

	private static String label(CDOCommitInfo commit, Map<String, Place> siblings) {
		String time = time(commit.getTimeStamp());
		String label = segment(commit.getComment() == null ? time : time + " " + commit.getComment());
		return siblings.containsKey(label) ? segment(label + " (" + commit.getTimeStamp() + ")") : label;
	}

	private static void elements(List<? extends JvmElement> elements, Map<String, Place> children) {
		Map<String, Place> sorted = new TreeMap<>();
		elements.forEach(element -> sorted.put(segment(Labels.of(element)), new Place.Element(element)));
		sorted.forEach((label, place) -> {
			if (children.putIfAbsent(label, place) != null) { // A package that is called like a module next to it
				children.put(label + " (" + ((Place.Element) place).element().eClass().getName().toLowerCase() + ")", place);
			}
		});
	}

	/** A label as a segment of a path. */
	private static String segment(String label) {
		return label.replace('/', '-');
	}

	private Optional<Place> find(String path) {
		Place place = new Place.Repository();
		if (!".".equals(path)) {
			for (String segment: path.split("/")) {
				place = children(place).get(segment);
				if (place == null) {
					return Optional.empty();
				}
			}
		}
		return Optional.of(place);
	}

	/** Whether there is anything below, without finding out what. */
	private static boolean isFolder(Place place) {
		return switch (place) {
			case Place.Element(Package element) -> !element.getTypes().isEmpty();
			case Place.Element(Type type) -> !type.getFields().isEmpty() || !type.getMethods().isEmpty();
			case Place.Modules modules -> !modules.places().isEmpty() || modules.module() != null && !modules.module().getPackages().isEmpty();
			case Place.Element _, Place.Changes _ -> false;
			default -> true;
		};
	}

	private static Entry entry(String path, Place place) {
		return new Entry(path, isFolder(place) ? Entry.Kind.DIRECTORY : Entry.Kind.FILE, -1, null, null);
	}

	@Override
	public Optional<Entry> stat(String path) {
		return find(path).map(place -> entry(path, place));
	}

	@Override
	public List<Entry> list(String directory) throws IOException {
		Place place = find(directory).orElseThrow(() -> new NoSuchFileException(directory));
		String prefix = ".".equals(directory) ? "" : directory + "/";
		List<Entry> ret = new ArrayList<>();
		children(place).forEach((label, child) -> ret.add(entry(prefix + label, child)));
		return ret;
	}

	@Override
	public Place content(String path) {
		return find(path).orElseThrow(() -> new UncheckedIOException(new NoSuchFileException(path)));
	}

	@Override
	public boolean caseSensitive() {
		return true;
	}

	@Override
	public <T> Optional<T> capability(Class<T> type) {
		return Optional.empty();
	}

	@Override
	public void close() {
		views.values().forEach(CDOView::close);
		views.clear();
		modules.clear();
	}

}
