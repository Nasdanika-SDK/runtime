package org.nasdanika.sdk.runtime.tests.jvm;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.module.ModuleFinder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.eclipse.emf.cdo.common.branch.CDOBranch;
import org.eclipse.emf.cdo.common.branch.CDOBranchPoint;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.eclipse.emf.cdo.util.CDOUtil;
import org.eclipse.emf.cdo.view.CDOView;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.cdo.client.CDORealm;
import org.nasdanika.sdk.runtime.models.jvm.AccessLevel;
import org.nasdanika.sdk.runtime.models.jvm.JavaVirtualMachine;
import org.nasdanika.sdk.runtime.models.jvm.JvmFactory;
import org.nasdanika.sdk.runtime.models.jvm.Method;
import org.nasdanika.sdk.runtime.models.jvm.Module;
import org.nasdanika.sdk.runtime.models.jvm.Type;
import org.nasdanika.sdk.runtime.models.jvm.TypeKind;
import org.nasdanika.sdk.runtime.tests.jvm.ModuleScanner.Detail;

/**
 * What a repository records of one scan after another. The scans are of {@code java.sql} and what it
 * requires, with types, and a change is made by hand, so that the tests know what to expect.
 */
class JvmRepositoryTests {

	static final List<String> ROOTS = List.of("java.sql");

	static JavaVirtualMachine scan() {
		return ModuleScanner.of(ModuleFinder.ofSystem(), ROOTS, Detail.TYPES).scan();
	}

	static Module module(JavaVirtualMachine vm, String name) {
		return vm.getModules().stream().filter(module -> module.getName().equals(name)).findFirst().orElseThrow();
	}

	static Type type(JavaVirtualMachine vm, String module, String name) {
		return module(vm, module).getPackages().stream()
				.flatMap(element -> element.getTypes().stream())
				.filter(type -> type.getBinaryName().equals(name))
				.findFirst().orElseThrow();
	}

	static JavaVirtualMachine stored(CDOView view) {
		return (JavaVirtualMachine) view.getResource(JvmRepository.RESOURCE).getContents().getFirst();
	}

	/** Counts by walking through everything, which is what the statistics avoid. */
	static Map<String, Long> count(JvmRepository repository, CDOBranchPoint point) {
		CDOView view = repository.getSession().openView(point);
		Map<String, Long> ret = new HashMap<>();
		view.getResource(JvmRepository.RESOURCE).getAllContents().forEachRemaining(element -> ret.merge(element.eClass().getName(), 1L, Long::sum));
		view.close();
		return ret;
	}

	static Map<String, Long> objects(JvmRepository repository, CDOBranchPoint point) {
		Map<String, Long> ret = repository.getStatistics().objects(point);
		ret.remove("CDOResource");
		return ret;
	}

	@Test
	void onlyWhatIsDifferentIsWritten() {
		try (JvmRepository repository = JvmRepository.memory()) {
			CDOBranch main = repository.getMainBranch();
			CDOCommitInfo first = repository.put(scan(), main, "One").orElseThrow();
			assertThat(objects(repository, main.getHead())).isEqualTo(count(repository, main.getHead())).containsEntry("Module", 5L);

			// tag::nothing[]
			assertThat(repository.put(scan(), main, "The same again")).isEmpty();
			// end::nothing[]

			JavaVirtualMachine next = scan();
			type(next, "java.sql", "java.sql.Driver").setAccess(AccessLevel.PACKAGE);
			EcoreUtil.remove(type(next, "java.sql", "java.sql.Wrapper"));
			Type added = JvmFactory.eINSTANCE.createType();
			added.setName("Row");
			added.setBinaryName("java.sql.Row");
			added.setId("jvm:type/java.sql.Row");
			added.setKind(TypeKind.RECORD);
			module(next, "java.sql").getPackages().stream()
					.filter(element -> element.getName().equals("java.sql"))
					.forEach(element -> element.getTypes().add(added));
			next.getModules().forEach(module -> module.getPackages().forEach(element ->
					element.getTypes().forEach(type -> type.getInterfaces().removeIf(
							implemented -> implemented.eContainer() == null))));

			CDOCommitInfo second = repository.put(next, main, "Two").orElseThrow();

			Map<String, Statistics.Changes> changes = repository.getStatistics().changes(second);
			assertThat(changes.get("Package")).isEqualTo(new Statistics.Changes(0, 1, 0)); // Its list of types
			assertThat(changes.get("Type").added()).isEqualTo(1);
			assertThat(changes.get("Type").removed()).isEqualTo(1);
			assertThat(changes.get("Type").changed()).isBetween(2L, 40L); // Driver, and what implemented Wrapper
			assertThat(changes.keySet()).containsExactlyInAnyOrder("Package", "Type");

			// The past is still there
			CDOBranchPoint then = main.getPoint(first.getTimeStamp());
			assertThat(objects(repository, then)).isEqualTo(count(repository, then)).isEqualTo(count(repository, main.getHead()));
			CDOView view = repository.getSession().openView(then);
			assertThat(type(stored(view), "java.sql", "java.sql.Wrapper").getKind()).isEqualTo(TypeKind.INTERFACE);
			view.close();
		}
	}

	@Test
	void anObjectHasAHistory() {
		try (JvmRepository repository = JvmRepository.memory(); RepositoryVolume volume = new RepositoryVolume(repository.getSession())) {
			CDOBranch main = repository.getMainBranch();
			repository.put(scan(), main, "One");
			JavaVirtualMachine next = scan();
			Type driver = type(next, "java.sql", "java.sql.Driver");
			driver.setAccess(AccessLevel.PACKAGE);
			driver.setSealed(true);
			driver.getInterfaces().add(type(next, "java.base", "java.lang.AutoCloseable"));
			CDOCommitInfo second = repository.put(next, main, "Two").orElseThrow();

			JavaVirtualMachine onBranch = scan();
			CDOBranch branch = repository.branch("proposal");
			CDOCommitInfo third = repository.put(onBranch, branch, "Back again").orElseThrow();

			Place.Element element = (Place.Element) volume.content("MAIN/Branches/proposal/Modules/java/sql/java.sql/Driver");
			List<History.Revision> revisions = new History(volume::view).of(CDOUtil.getCDOObject(element.element()));
			assertThat(revisions).extracting(History.Revision::version).containsExactly(1, 2, 1); // Again from one on the branch
			assertThat(revisions).extracting(revision -> revision.branch().getName()).containsExactly("proposal", "MAIN", "MAIN");
			assertThat(revisions).extracting(revision -> revision.commit().getTimeStamp()).startsWith(third.getTimeStamp(), second.getTimeStamp());
			assertThat(revisions.get(1).changes()).extracting(change -> change.feature().getName() + " " + change.removed() + " " + change.added())
					.containsExactlyInAnyOrder("access [PUBLIC] [PACKAGE]", "sealed [false] [true]", "interfaces [] [java.lang.AutoCloseable]");
			assertThat(revisions.get(2).changes()).isEmpty();
		}
	}

	@Test
	void whatPeopleHaveWrittenStays() {
		try (JvmRepository repository = JvmRepository.memory()) {
			CDOBranch main = repository.getMainBranch();
			repository.put(scan(), main, "One");
			// tag::documentation[]
			new CDORealm(repository.getSession()).inTransaction(transaction -> {
				type(stored(transaction), "java.sql", "java.sql.Driver").getUris().add("team:/databases"); // <1>
				return null;
			});

			assertThat(repository.put(scan(), main, "The same again")).isEmpty(); // <2>
			// end::documentation[]
			CDOView view = repository.getSession().openView();
			assertThat(type(stored(view), "java.sql", "java.sql.Driver").getUris()).containsExactly("team:/databases");
			view.close();
		}
	}

	@Test
	void aBranchCountsWhatItHasOfItsBase() {
		try (JvmRepository repository = JvmRepository.memory()) {
			CDOBranch main = repository.getMainBranch();
			repository.put(scan(), main, "One");
			CDOBranch branch = repository.branch("without xml");
			JavaVirtualMachine less = scan();
			Module xml = module(less, "java.xml");
			less.getModules().remove(xml);
			less.getLayers().getFirst().getModules().remove(xml);
			less.getModules().forEach(module -> {
				module.getReads().remove(xml);
				module.getRequires().stream().filter(requires -> requires.getModule() == xml).forEach(requires -> requires.setModule(null));
			});
			CDOCommitInfo commit = repository.put(less, branch, "No java.xml").orElseThrow();

			assertThat(objects(repository, branch.getHead())).isEqualTo(count(repository, branch.getHead())).containsEntry("Module", 4L);
			assertThat(objects(repository, main.getHead())).isEqualTo(count(repository, main.getHead())).containsEntry("Module", 5L);
			assertThat(repository.getStatistics().changes(commit).get("Module")).isEqualTo(new Statistics.Changes(0, 1, 1)); // java.sql no longer reads it
		}
	}

	@Test
	void aRepositoryIsAFileThatCanBeCopied(@TempDir Path directory) throws Exception {
		Path path = directory.resolve("jvm");
		try (JvmRepository repository = JvmRepository.open(path)) {
			repository.put(scan(), repository.getMainBranch(), "One");
		}
		long size = Files.size(JvmRepository.file(path));
		try (JvmRepository copy = JvmRepository.copy(path); JvmRepository original = JvmRepository.open(path)) { // Both at once
			assertThat(count(copy, copy.getMainBranch().getHead())).isEqualTo(count(original, original.getMainBranch().getHead()));
			assertThat(size).isLessThan(5_000_000);
		}
		assertThat(directory).isDirectoryNotContaining(file -> !file.getFileName().toString().startsWith("jvm."));
	}

	@Test
	void theMembersAreThoseOfTheClassFile() throws Exception {
		JavaVirtualMachine vm = ModuleScanner.of(ModuleFinder.ofSystem(), List.of("java.base"), Detail.MEMBERS).scan();
		Type string = type(vm, "java.base", "java.lang.String");
		assertThat(string.getMethods()).hasSize(String.class.getDeclaredMethods().length + String.class.getDeclaredConstructors().length + 1); // And <clinit>
		assertThat(string.getSuperType()).isSameAs(type(vm, "java.base", "java.lang.Object"));
		Method strip = string.getMethods().stream().filter(method -> method.getName().equals("strip")).findFirst().orElseThrow();
		assertThat(strip.getId()).isEqualTo("jvm:method/java.lang.String#strip()Ljava/lang/String;");
		assertThat(Labels.declaration(strip)).isEqualTo("public String strip()");
		assertThat(strip.getReturnType()).isSameAs(string);
		assertThat(type(vm, "java.base", "java.lang.Character").getFields().stream()
				.filter(field -> field.getName().equals("MAX_RADIX")).findFirst().map(Labels::declaration))
				.isEqualTo(Optional.of("public static final int MAX_RADIX = 36"));
		assertThat(type(vm, "java.base", "java.util.Map$Entry").getAccess()).isEqualTo(AccessLevel.PUBLIC);
		assertThat(type(vm, "java.base", "java.util.ImmutableCollections$AbstractImmutableList").getKind()).isEqualTo(TypeKind.CLASS);
	}

}
