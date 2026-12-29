package org.nasdanika.sdk.runtime.cdo.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;

import org.eclipse.emf.cdo.util.CDOURIUtil;
import org.eclipse.emf.cdo.util.CDOUtil;
import org.eclipse.emf.cdo.view.CDOViewSet;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.impl.URIHandlerImpl;
import org.nasdanika.sdk.runtime.common.NasdanikaException;
import org.nasdanika.sdk.runtime.common.NasdanikaResourceSet;
import org.nasdanika.sdk.runtime.common.services.ResourceSetContributor;

/**
 * A resource set for models that somebody else has written. It opens the resources of the repository
 * that a view of it shows, and nothing else: no files, no addresses, no other repositories.
 *
 * <p>
 * A model may refer to anything. CDO opens such a reference when it is read, and EMF even opens the
 * address of a package that it does not know. In a process that serves others, whoever may write a
 * model would choose what the process opens.
 */
public class IsolatedResourceSet extends NasdanikaResourceSet {

	/**
	 * Something outside of the repository was asked for.
	 */
	@SuppressWarnings("serial")
	public static class NotOpenedException extends NasdanikaException {

		public NotOpenedException(URI uri) {
			super(uri + " is outside of the repository and is not opened");
		}

	}

	/**
	 * With everything that the contributors on the module path add, such as formats.
	 */
	public static IsolatedResourceSet create() {
		IsolatedResourceSet resourceSet = new IsolatedResourceSet();
		ResourceSetContributor.configure(resourceSet);
		resourceSet.close();
		return resourceSet;
	}

	protected IsolatedResourceSet() {

	}

	/** After the contributors, because they may add handlers. */
	private void close() {
		getURIConverter().getURIHandlers().clear();
		getURIConverter().getURIHandlers().add(new NotOpenedHandler());
	}

	// tag::isolated[]
	@Override
	public Resource getResource(URI uri, boolean loadOnDemand) {
		Resource known = super.getResource(uri, false); // <1>
		if (known != null || !loadOnDemand) {
			return known;
		}
		if (!isInside(uri)) {
			throw new NotOpenedException(uri);
		}
		return super.getResource(uri, true);
	}

	private boolean isInside(URI uri) { // <2>
		CDOViewSet views = CDOUtil.getViewSet(this);
		return views != null && Stream.of(views.getViews())
				.map(view -> CDOURIUtil.createResourceURI(view, "/"))
				.anyMatch(root -> Objects.equals(root.scheme(), uri.scheme())
						&& Objects.equals(root.authority(), uri.authority()));
	}
	// end::isolated[]

	/** What does not go through resources, such as the address of an unknown package. */
	private static final class NotOpenedHandler extends URIHandlerImpl {

		@Override
		public boolean canHandle(URI uri) {
			return true;
		}

		@Override
		public InputStream createInputStream(URI uri, Map<?, ?> options) throws IOException {
			throw new IOException(new NotOpenedException(uri).getMessage());
		}

		@Override
		public OutputStream createOutputStream(URI uri, Map<?, ?> options) throws IOException {
			throw new IOException(new NotOpenedException(uri).getMessage());
		}

		@Override
		public void delete(URI uri, Map<?, ?> options) throws IOException {
			throw new IOException(new NotOpenedException(uri).getMessage());
		}

		@Override
		public boolean exists(URI uri, Map<?, ?> options) {
			return false;
		}

	}

}
