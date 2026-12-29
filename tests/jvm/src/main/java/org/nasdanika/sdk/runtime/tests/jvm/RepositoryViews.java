package org.nasdanika.sdk.runtime.tests.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.eclipse.emf.cdo.CDOObject;
import org.eclipse.emf.cdo.CDOObjectReference;
import org.eclipse.emf.cdo.common.branch.CDOBranch;
import org.eclipse.emf.cdo.common.branch.CDOBranchPoint;
import org.eclipse.emf.cdo.common.commit.CDOChangeSetData;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.eclipse.emf.cdo.common.revision.CDORevisionKey;
import org.eclipse.emf.cdo.common.revision.delta.CDORevisionDelta;
import org.eclipse.emf.cdo.util.CDOUtil;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.net4j.util.collection.CloseableIterator;
import org.nasdanika.sdk.runtime.models.jvm.AccessLevel;
import org.nasdanika.sdk.runtime.models.jvm.Exports;
import org.nasdanika.sdk.runtime.models.jvm.JvmElement;
import org.nasdanika.sdk.runtime.models.jvm.JvmPackage;
import org.nasdanika.sdk.runtime.models.jvm.Member;
import org.nasdanika.sdk.runtime.models.jvm.Method;
import org.nasdanika.sdk.runtime.models.jvm.Module;
import org.nasdanika.sdk.runtime.models.jvm.Package;
import org.nasdanika.sdk.runtime.models.jvm.Type;
import org.nasdanika.sdk.runtime.models.jvm.TypeKind;
import org.nasdanika.sdk.runtime.widget.ItemList;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Text;
import org.nasdanika.sdk.runtime.widget.Widget;

/**
 * The views of a repository of modules in the explorer. The repository, its branches and its commits
 * say how much there is and how much has changed. A module is shown as the explorer of the running JVM
 * shows it, with what it exports, requires and provides, and with its history, and so is every package,
 * type and member. The views name no format, so each is also a page of Markdown.
 *
 * @param <C> The type of the context the views render into
 */
public final class RepositoryViews<C> {

	/** So many names of a list are shown, and then how many more there are. */
	private static final int NAMES = 60;

	/** So many referrers are looked at. Everything extends {@code Object}. */
	private static final int REFERRERS = 1000;

	/** So many of what a list has gained or lost in one revision. */
	private static final int LABELS = 12;

	private final Text<C> text;
	private final Section<C> section;
	private final ItemList<C> list;
	private final Table<C> table;
	private final JvmRepository repository;
	private final RepositoryVolume volume;
	private final History history;

	public RepositoryViews(Kinds<C> kinds, JvmRepository repository, RepositoryVolume volume) {
		text = kinds.require(Text.class);
		section = kinds.require(Section.class);
		list = kinds.require(ItemList.class);
		table = kinds.require(Table.class);
		this.repository = repository;
		this.volume = volume;
		history = new History(volume::view);
	}

	// tag::view[]
	public Widget<?, C> view(Place place) {
		return switch (place) {
			case Place.Repository() -> repository();
			case Place.Branch(CDOBranch branch) -> branch(branch);
			case Place.Branches(CDOBranch base) -> section("Branches of " + base.getName(),
					branches(List.of(base.getBranches())));
			case Place.Commits(CDOBranch branch) -> section("Commits to " + branch.getName(),
					commits(volume.commits(branch)));
			case Place.Commit(CDOCommitInfo commit) -> commit(commit);
			case Place.Changes changes -> changes(changes);
			case Place.Modules modules -> modules(modules);
			case Place.Element(JvmElement element) -> element(element);
		};
	}
	// end::view[]

	// --- The repository ---

	private Widget<?, C> repository() {
		Map<String, Statistics.Total> total = repository.getStatistics().total();
		Statistics.Total sum = total.values().stream().reduce(new Statistics.Total(0, 0), Statistics.Total::plus);
		List<CDOBranch> branches = volume.branches();
		long commits = branches.stream().mapToLong(branch -> volume.commits(branch).size()).sum();
		List<String[]> facts = new ArrayList<>(List.of(
				new String[] { "Created", RepositoryVolume.time(volume.getSession().getRepositoryInfo().getCreationTime()) },
				new String[] { "Branches", number(branches.size()) },
				new String[] { "Commits", number(commits) },
				new String[] { "Objects", number(sum.objects()) },
				new String[] { "Revisions", number(sum.revisions()) }));
		long size = repository.getSize();
		facts.add(new String[] { "Database", size < 0 ? "In memory" : String.format(Locale.ROOT, "One file, %.1f MB", size / 1024.0 / 1024.0) });
		return section("Repository " + volume.getSession().getRepositoryInfo().getName(),
				table(facts, column("Property", row -> row[0], 1), column("Value", row -> row[1], 3)),
				section("Branches", branches(branches)),
				section("Objects", table(List.copyOf(total.entrySet()),
						column("Class", Map.Entry::getKey, 3),
						column("Objects", entry -> number(entry.getValue().objects()), 2),
						column("Revisions", entry -> number(entry.getValue().revisions()), 2))));
	}

	private Widget<?, C> branches(List<CDOBranch> branches) {
		return table(branches,
				column("Branch", CDOBranch::getName, 3),
				column("From", branch -> branch.isMainBranch() ? "" : branch.getBase().getBranch().getName(), 1),
				column("Commits", branch -> number(volume.commits(branch).size()), 1),
				column("Objects", branch -> number(sum(repository.getStatistics().objects(branch.getHead()))), 1),
				column("Last commit", branch -> volume.commits(branch).stream().findFirst().map(this::title).orElse(""), 4));
	}

	private Widget<?, C> branch(CDOBranch branch) {
		List<Widget<?, C>> body = new ArrayList<>();
		if (!branch.isMainBranch()) {
			CDOBranchPoint base = branch.getBase();
			body.add(text.text("Made from " + base.getBranch().getName() + " as it was at " + RepositoryVolume.time(base.getTimeStamp())));
		}
		Map<String, Long> objects = repository.getStatistics().objects(branch.getHead());
		body.add(section("Objects: " + number(sum(objects)), objects(objects)));
		body.add(section("Commits", commits(volume.commits(branch))));
		return section(branch.getPathName(), body);
	}

	private Widget<?, C> objects(Map<String, Long> objects) {
		return table(List.copyOf(objects.entrySet()),
				column("Class", Map.Entry::getKey, 1),
				column("Objects", entry -> number(entry.getValue()), 2));
	}

	private static long sum(Map<String, Long> objects) {
		return objects.values().stream().mapToLong(Long::longValue).sum();
	}

	private static Statistics.Changes sum(Collection<Statistics.Changes> changes) {
		return changes.stream().reduce(new Statistics.Changes(0, 0, 0), Statistics.Changes::plus);
	}

	// --- Commits ---

	private String title(CDOCommitInfo commit) {
		return RepositoryVolume.time(commit.getTimeStamp()) + (commit.getComment() == null ? "" : " " + commit.getComment());
	}

	private Widget<?, C> commits(List<CDOCommitInfo> commits) {
		Map<CDOCommitInfo, Statistics.Changes> changes = commits.stream().collect(Collectors.toMap(Function.identity(), commit -> sum(repository.getStatistics().changes(commit).values())));
		return table(commits,
				column("Time", commit -> RepositoryVolume.time(commit.getTimeStamp()), 4),
				column("Comment", commit -> Objects.requireNonNullElse(commit.getComment(), ""), 6),
				column("New", commit -> number(changes.get(commit).added()), 2),
				column("Changed", commit -> number(changes.get(commit).changed()), 2),
				column("Gone", commit -> number(changes.get(commit).removed()), 2));
	}

	private Widget<?, C> commit(CDOCommitInfo commit) {
		Map<String, Statistics.Changes> changes = repository.getStatistics().changes(commit);
		Map<String, Long> objects = repository.getStatistics().objects(commit.getBranch().getPoint(commit.getTimeStamp()));
		return section(title(commit),
				text.text("To " + commit.getBranch().getPathName() + (commit.getUserID() == null ? "" : ", by " + commit.getUserID())),
				section("What it did", table(List.copyOf(changes.entrySet()),
						column("Class", Map.Entry::getKey, 3),
						column("New", entry -> number(entry.getValue().added()), 2),
						column("Changed", entry -> number(entry.getValue().changed()), 2),
						column("Gone", entry -> number(entry.getValue().removed()), 2))),
				section("Objects after it: " + number(sum(objects)), objects(objects)));
	}

	// --- Changes ---

	private Widget<?, C> changes(Place.Changes changes) {
		CDOChangeSetData data = changes.data().get();
		Map<String, Integer> features = new TreeMap<>();
		for (CDORevisionKey key: data.getChangedObjects()) {
			if (key instanceof CDORevisionDelta delta) {
				delta.getFeatureDeltas().forEach(feature -> features.merge(
						delta.getEClass().getName() + "." + feature.getFeature().getName(),
						1, Integer::sum));
			}
		}
		Names before = names(changes.from());
		Names after = names(changes.to());
		return section("Changes", List.of(
				text.text(number(data.getNewObjects().size()) + " new, "
						+ number(data.getChangedObjects().size()) + " changed, "
						+ number(data.getDetachedObjects().size()) + " gone"),
				names("New modules", after.modules(), before.modules()),
				names("Modules that are gone", before.modules(), after.modules()),
				names("New public types", after.types(), before.types()),
				names("Public types that are gone", before.types(), after.types()),
				section("Features that are different", table(List.copyOf(features.entrySet()),
						column("Feature", Map.Entry::getKey, 3),
						column("Objects", entry -> number(entry.getValue()), 1)))));
	}

	/** The names of modules, and of the public types in the packages that they export to everybody. */
	private record Names(TreeSet<String> modules, TreeSet<String> types) {}

	private Names names(CDOBranchPoint point) {
		Names ret = new Names(new TreeSet<>(), new TreeSet<>());
		volume.modules(point).modules().forEach(module -> {
			ret.modules().add(module.getName());
			module.getExports().stream()
					.filter(exports -> exports.getTargetNames().isEmpty() && exports.getPackage() != null)
					.flatMap(exports -> exports.getPackage().getTypes().stream())
					.filter(type -> type.getAccess() == AccessLevel.PUBLIC && !type.isSynthetic())
					.forEach(type -> ret.types().add(type.getBinaryName()));
		});
		return ret;
	}

	private Widget<?, C> names(String title, TreeSet<String> names, TreeSet<String> others) {
		TreeSet<String> only = new TreeSet<>(names);
		only.removeAll(others);
		return section(title + ": " + number(only.size()), names(List.copyOf(only)));
	}

	// --- Modules ---

	private Widget<?, C> modules(Place.Modules modules) {
		List<Widget<?, C>> body = new ArrayList<>();
		Module module = modules.module();
		if (module != null) {
			body.add(summary(module));
			body.add(history(module));
			body.addAll(directives(module));
		}
		if (!modules.places().isEmpty()) {
			Widget<?, C> contents = table(List.copyOf(modules.places().entrySet()),
					column("Name", entry -> entry.getValue().places().isEmpty() ? entry.getKey() : "/" + entry.getKey(), 4),
					column("Modules", entry -> entry.getValue().places().isEmpty() ? "" : number(entry.getValue().modules().count()), 2),
					column("Requires", entry -> number(entry.getValue().modules().mapToInt(child -> child.getRequires().size()).sum()), 2),
					column("Provides", entry -> number(entry.getValue().modules().mapToInt(child -> child.getProvides().size()).sum()), 2),
					column("Types", entry -> number(entry.getValue().modules().mapToInt(RepositoryViews::types).sum()), 2));
			body.add(module == null ? contents : section("Under it", contents));
		}
		return section(modules.name().isEmpty() ? "Modules" : modules.name(), body);
	}

	private static int types(Module module) {
		return module.getPackages().stream().mapToInt(element -> element.getTypes().size()).sum();
	}

	private Widget<?, C> summary(Module module) {
		String version = module.getVersion() == null ? "No version" : "Version " + module.getVersion();
		return text.text(version + module.getModifiers().stream().map(modifier -> ", " + modifier.getName().toLowerCase()).collect(Collectors.joining())
				+ ", " + number(module.getPackages().size()) + " packages, " + number(types(module)) + " types");
	}

	private List<Widget<?, C>> directives(Module module) {
		return List.of(
				listed("Exports", module.getExports().stream().map(RepositoryViews::exports)),
				listed("Requires", module.getRequires().stream()
						.map(requires -> requires.getModifiers().stream().map(modifier -> modifier.getName().toLowerCase() + " ").sorted().collect(Collectors.joining()) + requires.getName())),
				listed("Provides", module.getProvides().stream()
						.map(provides -> provides.getServiceName() + " with " + String.join(", ", provides.getProviderNames()))));
	}

	private static String exports(Exports exports) {
		return exports.getTargetNames().isEmpty() ? exports.getName() : exports.getName() + " to " + String.join(", ", exports.getTargetNames());
	}

	private Widget<?, C> listed(String title, Stream<String> items) {
		List<Widget<?, C>> texts = items.<Widget<?, C>>map(text::text).toList();
		return section(title, texts.isEmpty() ? text.text("None") : list.list(false, texts));
	}

	// --- Packages, types and members ---

	private Widget<?, C> element(JvmElement element) {
		List<Widget<?, C>> facts = new ArrayList<>();
		List<Widget<?, C>> contents = new ArrayList<>();
		switch (element) {
			case Package jvmPackage -> contents.add(table(sorted(jvmPackage.getTypes()),
					column("Type", Type::getName, 4),
					column("Kind", RepositoryViews::declaration, 4),
					column("Methods", type -> number(type.getMethods().size()), 1),
					column("Fields", type -> number(type.getFields().size()), 1)));
			case Type type -> {
				facts.add(text.text(declaration(type) + ", class file version " + type.getClassFileVersion()));
				if (type.getSuperType() != null) {
					facts.add(text.text("Extends " + type.getSuperType().getBinaryName()));
				}
				if (!type.getInterfaces().isEmpty()) {
					facts.add(text.text("Implements " + type.getInterfaces().stream().map(Type::getBinaryName).collect(Collectors.joining(", "))));
				}
				contents.add(referrers("Extended by", type, JvmPackage.Literals.TYPE__SUPER_TYPE));
				contents.add(referrers("Implemented by", type, JvmPackage.Literals.TYPE__INTERFACES));
				contents.add(members("Fields", type.getFields()));
				contents.add(members("Methods", type.getMethods()));
				contents.removeIf(Objects::isNull);
			}
			case Member member -> {
				facts.add(text.text(Labels.declaration(member)));
				if (member.getSignature() != null) {
					facts.add(text.text("Signature " + member.getSignature()));
				}
				if (member instanceof Method method && !method.getThrownTypeNames().isEmpty()) {
					facts.add(text.text("Throws " + String.join(", ", method.getThrownTypeNames())));
				}
			}
			default -> { }
		}
		facts.add(history(element));
		facts.addAll(contents);
		return section(Labels.full(element), facts);
	}

	private static <T extends JvmElement> List<T> sorted(List<T> elements) {
		return elements.stream().sorted((a, b) -> Labels.of(a).compareTo(Labels.of(b))).toList();
	}

	private static String declaration(Type type) {
		return (type.getAccess() == AccessLevel.PACKAGE ? "" : type.getAccess().getName().toLowerCase() + " ")
				+ (type.isSealed() ? "sealed " : "")
				+ (type.isAbstract() && type.getKind() == TypeKind.CLASS ? "abstract " : "")
				+ (type.isFinal() ? "final " : "")
				+ type.getKind().getName().toLowerCase();
	}

	private Widget<?, C> members(String title, List<? extends Member> members) {
		return members.isEmpty() ? null : section(title + ": " + members.size(),
				names(sorted(members).stream().filter(member -> !member.isSynthetic()).map(Labels::declaration).toList()));
	}

	/** Who refers to a type. The repository finds them, wherever they are, and nothing else is loaded. */
	private Widget<?, C> referrers(String title, Type type, EReference reference) {
		CDOObject target = CDOUtil.getCDOObject(type);
		List<String> sources = new ArrayList<>();
		CloseableIterator<CDOObjectReference> found = target.cdoView()
				.queryXRefsAsync(Set.of(target), reference);
		while (found.hasNext() && sources.size() <= REFERRERS) {
			sources.add(Labels.full(CDOUtil.getEObject(found.next().getSourceObject())));
		}
		found.close();
		if (sources.isEmpty()) {
			return null;
		}
		sources.sort(null);
		String count = sources.size() > REFERRERS ? "more than " + number(REFERRERS) : number(sources.size());
		return section(title + ": " + count, names(sources));
	}

	// --- History ---

	private Widget<?, C> history(JvmElement element) {
		List<History.Revision> revisions = history.of(CDOUtil.getCDOObject(element));
		return section("Revisions: " + revisions.size(), revisions.stream()
				.<Widget<?, C>>map(revision -> section(
						"Version " + revision.version() + " on " + revision.branch().getName() + ", " + title(revision.commit()),
						revision.changes().stream().map(RepositoryViews::change)))
				.toList());
	}

	private Widget<?, C> section(String title, Stream<String> items) {
		List<Widget<?, C>> texts = items.<Widget<?, C>>map(text::text).toList();
		return section(title, texts.isEmpty() ? List.of() : List.of(list.list(false, texts)));
	}

	private static String change(History.Change change) {
		String name = change.feature().getName();
		if (!change.feature().isMany()) {
			return name + ": " + change.removed().stream().findFirst().orElse("") + " -> " + change.added().stream().findFirst().orElse("");
		}
		if (change.added().isEmpty() && change.removed().isEmpty()) {
			return name + ": in another order";
		}
		return Stream.concat(
				some(change.added(), "+"),
				some(change.removed(), "-")).collect(Collectors.joining(", ", name + ": ", ""));
	}

	private static Stream<String> some(List<String> labels, String sign) {
		Stream<String> first = labels.stream().limit(LABELS).map(label -> sign + label);
		return labels.size() <= LABELS ? first : Stream.concat(first, Stream.of(sign + number(labels.size() - LABELS) + " more"));
	}

	// --- Widgets ---

	private Widget<?, C> names(List<String> names) {
		if (names.isEmpty()) {
			return text.text("None");
		}
		List<Widget<?, C>> items = new ArrayList<>(names.stream().limit(NAMES).<Widget<?, C>>map(text::text).toList());
		if (names.size() > NAMES) {
			items.add(text.text("and " + number(names.size() - NAMES) + " more"));
		}
		return list.list(false, items);
	}

	private <T> Table.Column<T, C> column(String header, Function<? super T, String> cell, int weight) {
		return new Table.Column<>(text.text(header), row -> text.text(cell.apply(row)), weight);
	}

	@SafeVarargs
	private <T> Widget<?, C> table(List<T> rows, Table.Column<T, C>... columns) {
		return table.table(List.of(columns), Table.Rows.of(rows));
	}

	@SafeVarargs
	private Widget<?, C> section(String title, Widget<?, C>... body) {
		return section(title, List.of(body));
	}

	private Widget<?, C> section(String title, List<Widget<?, C>> body) {
		return section.section(text.text(title), body);
	}

	private static String number(long value) {
		return String.format(Locale.ROOT, "%,d", value);
	}

}
