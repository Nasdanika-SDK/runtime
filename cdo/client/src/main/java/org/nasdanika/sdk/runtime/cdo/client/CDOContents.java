package org.nasdanika.sdk.runtime.cdo.client;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.eclipse.emf.cdo.CDOObject;
import org.eclipse.emf.cdo.CDOState;
import org.eclipse.emf.cdo.eresource.CDOResource;
import org.eclipse.emf.cdo.eresource.CDOResourceFolder;
import org.eclipse.emf.cdo.eresource.CDOResourceNode;
import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.cdo.view.CDOView;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;

/**
 * Takes models out of a repository, puts them in and deletes them as a whole, the way files are.
 * References that lead from one resource to another keep both of their ends.
 */
public final class CDOContents {

	private CDOContents() {

	}

	/**
	 * All resources of a repository, by path. Folders are not among them, and what is in the folders is.
	 */
	public static List<CDOResource> resources(CDOView view) {
		List<CDOResource> resources = new ArrayList<>();
		for (CDOResourceNode node: view.getElements()) {
			collect(node, resources);
		}
		resources.sort(Comparator.comparing(CDOResource::getPath));
		return resources;
	}

	private static void collect(CDOResourceNode node, Collection<? super CDOResource> resources) {
		switch (node) {
			case CDOResource resource -> resources.add(resource);
			case CDOResourceFolder folder -> folder.getNodes().forEach(child -> collect(child, resources));
			default -> { } // A text or a binary file
		}
	}

	/**
	 * Finds a resource, or creates it and the folders on the way to it.
	 *
	 * @throws IllegalArgumentException If a resource cannot have this path. CDO itself gives out a
	 * resource that is not in the repository then, and what is put into it is lost
	 */
	public static CDOResource getOrCreate(CDOTransaction transaction, String path) {
		if (!path.replace("/", "").isEmpty()) { // Not the root
			CDOResource resource = transaction.getOrCreateResource(path);
			if (resource.cdoState() != CDOState.TRANSIENT) { // It is for ? and #, and for C:/
				return resource;
			}
			transaction.getResourceSet().getResources().remove(resource);
		}
		throw new IllegalArgumentException("Not a path of a resource, such as /city/library: " + path);
	}

	/**
	 * Copies objects, with what they contain, so that the copies can be used after the view is closed
	 * and saved in any format. A reference to an object that is not copied becomes a proxy with the
	 * address of the object in the repository. {@link EcoreUtil#copyAll(Collection)} would keep some of
	 * them pointing to the objects of the view, and leave out those which have an opposite.
	 */
	// tag::copy[]
	@SuppressWarnings("serial")
	public static <T extends EObject> List<T> copy(Collection<? extends T> objects) {
		Map<Object, EObject> proxies = new HashMap<>();
		EcoreUtil.Copier copier = new EcoreUtil.Copier() {

			@Override
			public EObject get(Object original) { // <1>
				EObject copy = super.get(original);
				if (copy == null
						&& original instanceof CDOObject object
						&& object.cdoView() != null) {
					return proxies.computeIfAbsent(original, _ -> proxy(object));
				}
				return copy;
			}

		};
		List<T> copies = List.copyOf(copier.copyAll(objects));
		copier.copyReferences();
		return copies;
	}

	private static EObject proxy(EObject object) {
		EObject proxy = EcoreUtil.create(object.eClass());
		((InternalEObject) proxy).eSetProxyURI(EcoreUtil.getURI(object));
		return proxy;
	}
	// end::copy[]

	/**
	 * Replaces the contents of a resource. The objects are moved from the source. They are new objects
	 * for the repository, even if they came from it before: a reference with an opposite is connected to
	 * them, and one without, from another resource, would be left without its target, which makes the
	 * commit fail.
	 */
	// tag::replace[]
	public static void replace(CDOResource target, Resource source) {
		disconnect(target.getContents()); // <1>
		target.getContents().clear();
		target.getContents().addAll(source.getContents());
		connect(target.getContents()); // <2>
	}
	// end::replace[]

	/**
	 * Deletes a resource, or a folder with everything in it.
	 */
	public static void delete(CDOResourceNode node) {
		List<CDOResource> resources = new ArrayList<>();
		collect(node, resources);
		disconnect(resources.stream().flatMap(resource -> resource.getContents().stream()).toList());
		try {
			node.delete(null);
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

	/**
	 * What a model refers to and could not be found, after an attempt to find it.
	 *
	 * @return Addresses, in their order
	 */
	public static Set<String> unresolved(Resource resource) {
		EcoreUtil.resolveAll(resource);
		Set<String> addresses = new TreeSet<>();
		for (EObject proxy: EcoreUtil.ProxyCrossReferencer.find(resource).keySet()) {
			addresses.add(EcoreUtil.getURI(proxy).toString());
		}
		return addresses;
	}

	/** Removes the other end of the references that lead out of the objects. */
	private static void disconnect(Collection<? extends EObject> objects) {
		forEachReferenceOut(objects, EcoreUtil::remove);
	}

	/**
	 * Adds the other end of the references that lead out of the objects. When a model is loaded, such
	 * references only have the end that is in the file.
	 */
	private static void connect(Collection<? extends EObject> objects) {
		forEachReferenceOut(objects, (object, reference, target) -> {
			if (reference.isMany()) {
				@SuppressWarnings("unchecked")
				EList<EObject> targets = (EList<EObject>) object.eGet(reference);
				int index = targets.indexOf(target);
				targets.remove(index);
				targets.add(index, target);
			} else {
				object.eUnset(reference);
				object.eSet(reference, target);
			}
		});
	}

	@FunctionalInterface
	private interface ReferenceConsumer {

		void accept(EObject object, EReference reference, EObject target);

	}

	private static void forEachReferenceOut(Collection<? extends EObject> objects, ReferenceConsumer consumer) {
		for (Iterator<EObject> all = EcoreUtil.getAllContents(objects, false); all.hasNext();) {
			EObject object = all.next();
			for (EReference reference: object.eClass().getEAllReferences()) {
				if (reference.getEOpposite() != null
						&& !reference.isContainment()
						&& !reference.isContainer()
						&& reference.isChangeable()
						&& !reference.isDerived()
						&& object.eIsSet(reference)) {
					for (EObject target: targets(object, reference)) {
						if (!target.eIsProxy() && !EcoreUtil.isAncestor(objects, target)) {
							consumer.accept(object, reference, target);
						}
					}
				}
			}
		}
	}

	private static List<EObject> targets(EObject object, EReference reference) {
		Object value = object.eGet(reference);
		if (value instanceof Collection<?> collection) {
			return collection.stream().map(EObject.class::cast).toList(); // A copy, because the references change
		}
		return List.of((EObject) value);
	}

}
