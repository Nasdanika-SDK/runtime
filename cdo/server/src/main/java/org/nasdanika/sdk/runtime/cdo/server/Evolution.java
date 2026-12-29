package org.nasdanika.sdk.runtime.cdo.server;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;
import java.util.UUID;

import org.eclipse.emf.cdo.server.db.IDBStore;
import org.eclipse.emf.cdo.server.db.evolution.phased.Context;
import org.eclipse.emf.cdo.server.db.evolution.phased.DefaultChangeDetector;
import org.eclipse.emf.cdo.server.db.evolution.phased.DefaultRepositoryExporter;
import org.eclipse.emf.cdo.server.db.evolution.phased.FolderContextManager;
import org.eclipse.emf.cdo.server.db.evolution.phased.PhasedModelEvolutionSupport;
import org.eclipse.emf.cdo.server.internal.db.DBAnnotation;
import org.eclipse.emf.cdo.server.internal.db.DBStore;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EModelElement;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.nasdanika.sdk.runtime.common.NasdanikaException;

/**
 * Compares the packages that are stored in a repository to those of this process, before the repository
 * is opened. The tables follow the packages, or the repository stays closed.
 */
final class Evolution {

	/** Nothing is written there. Without a folder, CDO would create one in the current directory. */
	private static final File NOWHERE = new File(System.getProperty("java.io.tmpdir"), "cdo-evolution-" + UUID.randomUUID());

	private Evolution() {

	}

	// tag::evolution[]
	static void configure(IDBStore store, RepositoryOptions options) {
		ServiceLoader.load(EPackage.class).forEach(Evolution::register); // <1>
		options.packages().forEach(Evolution::register);

		PhasedModelEvolutionSupport evolution = new PhasedModelEvolutionSupport();
		evolution.setContextManager(new FolderContextManager());
		evolution.setChangeDetector(new ChangeDetector(options.evolution())); // <2>
		if (options.evolution() == null) {
			evolution.setRootFolder(NOWHERE);
		} else {
			evolution.setRootFolder(options.evolution().toFile());
			evolution.setRepositoryExporter(new DefaultRepositoryExporter()); // <3>
		}
		((DBStore) store).setModelEvolutionSupport(evolution);
	}
	// end::evolution[]

	/** CDO compares to what is in the global registry. */
	private static void register(EPackage ePackage) {
		EPackage.Registry.INSTANCE.putIfAbsent(ePackage.getNsURI(), ePackage);
	}

	/**
	 * Finds the packages with changes that the tables have to follow. Documentation and operations are not
	 * among them, or every new version of a model would be one. A package that this process does not know
	 * is left alone.
	 */
	private static final class ChangeDetector extends DefaultChangeDetector {

		private final Path folder;

		ChangeDetector(Path folder) {
			this.folder = folder;
		}

		@Override
		public void execute(Context context) throws Exception {
			super.execute(context);
			List<String> changed = context.getChangeInfos().keySet().stream().map(Context.Model::getID).sorted().toList();
			if (folder == null && !changed.isEmpty()) {
				throw new NasdanikaException("The repository " + context.getSupport().getStore().getRepository().getName()
						+ " was filled with another version of " + String.join(", ", changed)
						+ ". RepositoryOptions.withEvolution(), or --evolution on the command line, lets its tables follow");
			}
			List<String> unknown = context.getModels().values().stream()
					.filter(Context.Model::isRemoved)
					.map(Context.Model::getID)
					.sorted()
					.toList();
			if (!changed.isEmpty() && !unknown.isEmpty()) { // CDO would give up in the middle
				throw new NasdanikaException("The tables cannot follow the changes of " + String.join(", ", changed)
						+ ", because this process does not know " + String.join(", ", unknown));
			}
		}

		@Override
		protected Object getChangeInfo(Context.Model model) {
			EPackage newPackage = model.getNewPackage();
			return newPackage == null
					|| newPackage == model.getOldPackage()
					|| EcoreUtil.equals(structure(model.getOldPackage()), structure(newPackage)) ? null : Boolean.TRUE;
		}

		private static EPackage structure(EPackage ePackage) {
			EPackage copy = EcoreUtil.copy(ePackage);
			List<EModelElement> elements = new ArrayList<>();
			copy.eAllContents().forEachRemaining(content -> {
				if (content instanceof EModelElement element) {
					elements.add(element);
				}
			});
			for (EModelElement element: elements) {
				element.getEAnnotations().removeIf(annotation -> !DBAnnotation.SOURCE_URI.equals(annotation.getSource()));
				if (element instanceof EClass eClass) {
					eClass.getEOperations().clear();
				}
			}
			copy.getEAnnotations().clear();
			return copy;
		}

	}

}
