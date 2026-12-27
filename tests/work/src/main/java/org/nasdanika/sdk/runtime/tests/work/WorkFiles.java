package org.nasdanika.sdk.runtime.tests.work;

import java.io.IOException;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;

/**
 * A project in many files, laid out as its work breakdown structure is:
 *
 * <pre>
 * project.xmi                               the project: calendar, commodities, actors
 * kinds-of-work.xmi                         the catalog of kinds that the project refers to
 * lifecycle-of-work.xmi                     the stages of work
 * b-business-architecture/work.xmi          a phase with a deliverable in a file of its own
 * b-business-architecture/claim-processes.xmi   the deliverable, with its tasks
 * delivery/work.xmi                         the delivery phase
 * delivery/claims-service.xmi               a work package, as it is handed to a team
 * </pre>
 *
 * Work that is made of work has a file, and work that is not is in the file of what it is a part
 * of. A file names the file of its container, so a work package that is loaded alone knows its
 * project, and references are by id, so a file can be edited by hand.
 */
public final class WorkFiles {

	public static final String PROJECT = "project.xmi";

	private WorkFiles() {
	}

	/** A resource set that reads and writes XMI and knows the models of a project, without service discovery. */
	public static ResourceSet resourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		// The package registers itself, and those it is built on, when it is initialized
		resourceSet.getPackageRegistry().put(CorePackage.eNS_URI, CorePackage.eINSTANCE);
		return resourceSet;
	}

	/** Loads the project in a directory. Its parts are loaded when they are read. */
	public static Work load(Path directory) {
		return (Work) resourceSet().getResource(uri(directory.resolve(PROJECT)), true).getContents().getFirst();
	}

	/** Saves a project that is in no resource yet, and the catalogs it refers to, in files under a directory. */
	public static void save(Work project, Path directory) throws IOException {
		ResourceSet resourceSet = resourceSet();
		Set<EObject> catalogs = new LinkedHashSet<>();
		for (EObject target: EcoreUtil.ExternalCrossReferencer.find(project).keySet()) {
			catalogs.add(EcoreUtil.getRootContainer(target));
		}
		place(resourceSet, project, directory, PROJECT);
		for (EObject catalog: catalogs) {
			place(resourceSet, catalog, directory, DemoProject.slug(((Named) catalog).getName()) + ".xmi");
		}
		for (AbstractWork part: project.getWork()) {
			work(resourceSet, part, directory, "");
		}
		// A reference by an id that is missing or shared would lead to the wrong element on loading
		List<String> problems = KeySupport.check(resourceSet);
		if (!problems.isEmpty()) {
			throw new IllegalArgumentException("Ids to fix before saving:\n" + String.join("\n", problems));
		}
		Map<Object, Object> options = Map.of(XMLResource.OPTION_ENCODING, "UTF-8", XMLResource.OPTION_LINE_WIDTH, 120);
		for (Resource resource: resourceSet.getResources()) {
			resource.save(options);
		}
	}

	private static void work(ResourceSet resourceSet, AbstractWork element, Path directory, String folder) {
		if (!(element instanceof Work work) || work.getWork().isEmpty()) {
			return; // In the file of what it is a part of
		}
		String path = folder + work.getId();
		boolean isFolder = work.getWork().stream().anyMatch(part -> part instanceof Work w && !w.getWork().isEmpty());
		place(resourceSet, work, directory, path + (isFolder ? "/work.xmi" : ".xmi"));
		for (AbstractWork part: work.getWork()) {
			work(resourceSet, part, directory, path + "/");
		}
	}

	/** Puts an element in a resource of its own, which keeps it in its container: containment is resolving. */
	private static void place(ResourceSet resourceSet, EObject element, Path directory, String path) {
		resourceSet.createResource(uri(directory.resolve(path))).getContents().add(element);
	}

	private static URI uri(Path path) {
		return URI.createFileURI(path.toAbsolutePath().normalize().toString());
	}

}
