package org.nasdanika.sdk.runtime.tests.work;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.FlowSupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;

/**
 * The demo project in many files, saved to {@code target/demo-project}, where the explorer can be
 * run over it.
 */
class WorkFilesTests {

	static final Path DIRECTORY = Path.of("target", "demo-project");

	static Work project;

	@BeforeAll
	static void save() throws IOException {
		if (Files.exists(DIRECTORY)) {
			try (Stream<Path> files = Files.walk(DIRECTORY)) {
				files.sorted(Comparator.reverseOrder()).forEach(path -> path.toFile().delete());
			}
		}
		project = DemoProject.generate();
		WorkFiles.save(project, DIRECTORY);
	}

	@Test
	void theFilesAreLaidOutAsTheBreakdown() throws IOException {
		try (Stream<Path> files = Files.walk(DIRECTORY)) {
			assertThat(files.filter(Files::isRegularFile).map(file -> DIRECTORY.relativize(file).toString().replace('\\', '/'))).containsExactlyInAnyOrder(
					"project.xmi",
					"kinds-of-work.xmi",
					"lifecycle-of-work.xmi",
					"architecture-to-delivery.xmi",
					"preliminary.xmi",
					"a-architecture-vision.xmi",
					"b-business-architecture/work.xmi",
					"b-business-architecture/claim-processes.xmi",
					"c-data-architecture.xmi",
					"c-application-architecture.xmi",
					"d-technology-architecture/work.xmi",
					"d-technology-architecture/hosting-options-compared.xmi",
					"e-opportunities-and-solutions/work.xmi",
					"e-opportunities-and-solutions/transition-architectures/work.xmi",
					"e-opportunities-and-solutions/transition-architectures/release-1-follow-a-claim.xmi",
					"e-opportunities-and-solutions/transition-architectures/release-2-report-a-claim.xmi",
					"delivery/work.xmi",
					"delivery/customer-identity.xmi",
					"delivery/claims-service.xmi",
					"delivery/claims-history.xmi",
					"delivery/portal.xmi");
		}
	}

	@Test
	void whatIsReadBackIsTheSameProject() {
		Work loaded = WorkFiles.load(DIRECTORY);
		assertThat(loaded.eResource().getResourceSet().getResources()).hasSize(1); // Parts are loaded when they are read
		assertThat(loaded.getAllWork()).hasSameSizeAs(project.getAllWork());
		assertThat(loaded.getEnd()).isEqualTo(project.getEnd());
		assertThat(WorkSupport.conflicts(loaded)).hasSize(1);
		assertThat(AccountingSupport.value(loaded, DemoProject.ACTUAL, loaded.getCurrency(), null))
				.isEqualByComparingTo(AccountingSupport.value(project, DemoProject.ACTUAL, project.getCurrency(), null));
	}

	/** The files of the project name the steps of the flow by their ids, in a file of its own. */
	@Test
	void theFlowIsInAFileThatOtherProjectsCanUse() {
		Work loaded = WorkFiles.load(DIRECTORY);
		Flow flow = (Flow) loaded.getDefinition();
		assertThat(flow.eResource().getURI().lastSegment()).isEqualTo("architecture-to-delivery.xmi");
		assertThat(FlowSupport.check(flow)).isEmpty();
		assertThat(loaded.getAllWork()).filteredOn(work -> work.getDefinition() != null).hasSize(31)
				.allSatisfy(work -> assertThat(EcoreUtil.isAncestor(flow, work.getDefinition())).as(work.getName()).isTrue());
		assertThat(FlowSupport.instantiate(flow).getAllWork()).hasSize(31);
	}

	/** What a team gets is one file, and the file leads to the rest. */
	@Test
	void aWorkPackageLoadedAloneKnowsItsProjectAndItsTeam() {
		ResourceSet resourceSet = WorkFiles.resourceSet();
		Work service = (Work) resourceSet.getResource(URI.createFileURI(
				DIRECTORY.resolve("delivery/claims-service.xmi").toAbsolutePath().toString()), true).getContents().getFirst();
		assertThat(resourceSet.getResources()).hasSize(1);
		assertThat(service.getWork()).hasSize(2);
		assertThat(((Work) service.getSubject().eContainer()).getName()).isEqualTo("Claims Portal");
		assertThat(WorkSupport.actors(service, "Responsible", DemoProject.AS_OF)).extracting(actor -> actor.getId()).containsExactly("integration");
		assertThat(service.getDependencies()).singleElement().satisfies(dependency ->
			assertThat(dependency.getPredecessor().getName()).isEqualTo("Handover to the delivery teams"));
	}

}
