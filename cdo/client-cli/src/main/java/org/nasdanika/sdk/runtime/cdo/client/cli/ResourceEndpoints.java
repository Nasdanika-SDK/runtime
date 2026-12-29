package org.nasdanika.sdk.runtime.cdo.client.cli;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.eclipse.emf.cdo.eresource.CDOResource;
import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.cdo.view.CDOView;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.nasdanika.sdk.runtime.cdo.client.CDOContents;
import org.nasdanika.sdk.runtime.cdo.client.IsolatedResourceSet;
import org.nasdanika.sdk.runtime.cdo.client.IsolatedResourceSet.NotOpenedException;
import org.nasdanika.sdk.runtime.volume.http.MediaTypes;
import org.nasdanika.sdk.runtime.volume.http.RealmHttpHandler.RefusedException;
import org.nasdanika.sdk.runtime.volume.http.RealmHttpHandler.Request;
import org.nasdanika.sdk.runtime.volume.http.RealmHttpHandler.Response;

/**
 * Resources of a repository over HTTP: {@code GET} takes one, {@code PUT} replaces it and
 * {@code DELETE} deletes it. The query {@code format=yml} selects the format by the extension that a file
 * in it would have, {@code xmi} by default. The root lists the resources.
 *
 * <p>
 * Requests come from somebody else, so only the formats that are named here are read. Another format
 * may do more than hold data: reading a Groovy resource runs it. For the same reason the view and the
 * transaction should have an {@link IsolatedResourceSet}, and a model that refers to something outside
 * of the repository is refused.
 */
public final class ResourceEndpoints {

	private static final String DEFAULT_FORMAT = "xmi";

	/** Formats that hold data and nothing else. */
	public static final Set<String> DATA_FORMATS = Set.of(DEFAULT_FORMAT, "json", "yml", "yaml");

	/** A body from somebody else does not make this process read its files. */
	private static final Map<String, Object> LOAD_OPTIONS = Map.of(
			XMLResource.OPTION_PARSER_FEATURES, Map.of("http://apache.org/xml/features/disallow-doctype-decl", true));

	private final Set<String> formats;

	public ResourceEndpoints() {
		this(DATA_FORMATS);
	}

	/**
	 * @param formats Extensions of files in the formats that may be asked for
	 */
	public ResourceEndpoints(Set<String> formats) {
		this.formats = Set.copyOf(formats);
	}

	public Response read(CDOView view, Request request) throws IOException {
		if (request.path().isEmpty()) {
			return list(view);
		}
		if (!view.hasResource(request.path())) {
			return Response.text(404, "There is no resource " + request.path());
		}
		Resource target = create(IsolatedResourceSet.create(), request);
		try {
			target.getContents().addAll(CDOContents.copy(view.getResource(request.path()).getContents()));
		} catch (NotOpenedException e) { // Somebody has put it there in another way
			throw new RefusedException(Response.text(409, e.getMessage()));
		}
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		target.save(out, null);
		return Response.of(200, MediaTypes.of("resource." + format(request)), out.toByteArray());
	}

	public Response write(CDOTransaction transaction, Request request) throws IOException {
		if (request.path().isEmpty()) {
			return Response.empty(405).withHeader("Allow", "GET, HEAD");
		}
		boolean exists = transaction.hasResource(request.path());
		return switch (request.method()) {
			case "PUT" -> {
				Resource source = load(transaction, request);
				try {
					CDOContents.replace(CDOContents.getOrCreate(transaction, request.path()), source);
				} catch (IllegalArgumentException e) {
					throw new RefusedException(Response.text(400, e.getMessage()));
				}
				yield Response.empty(exists ? 204 : 201);
			}
			case "DELETE" -> {
				if (exists) {
					CDOContents.delete(transaction.getResource(request.path()));
				}
				yield Response.empty(exists ? 204 : 404);
			}
			default -> Response.empty(405).withHeader("Allow", "GET, HEAD, PUT, DELETE");
		};
	}

	/** In the resource set of the transaction, so that references to other resources of the repository are found. */
	private Resource load(CDOTransaction transaction, Request request) {
		Resource source = create(transaction.getResourceSet(), request);
		try {
			source.load(new ByteArrayInputStream(request.body()), LOAD_OPTIONS);
		} catch (IOException | RuntimeException e) {
			throw new RefusedException(Response.text(400, String.valueOf(e.getMessage())));
		}
		Set<String> unresolved = CDOContents.unresolved(source);
		if (!unresolved.isEmpty()) {
			throw new RefusedException(Response.text(400, "Not in the repository: " + String.join(", ", unresolved)));
		}
		return source;
	}

	private static Response list(CDOView view) {
		StringBuilder html = new StringBuilder("<!DOCTYPE html>\n<html>\n<head>\n<meta charset=\"utf-8\">\n<title>Resources</title>\n</head>\n<body>\n<ul>\n");
		for (CDOResource resource: CDOContents.resources(view)) {
			String path = resource.getPath().substring(1);
			html.append("<li><a href=\"")
					.append(escape(encode(path)))
					.append("\">")
					.append(escape(path))
					.append("</a></li>\n");
		}
		return Response.of(200, "text/html; charset=utf-8", html.append("</ul>\n</body>\n</html>\n").toString());
	}

	/** Relative to the list, which is served with a slash at the end of its path. */
	private static String encode(String path) {
		try {
			return "." + new java.net.URI(null, null, "/" + path, null).getRawPath();
		} catch (URISyntaxException e) {
			throw new IllegalArgumentException(e);
		}
	}

	private static String escape(String text) {
		return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
	}

	private static String format(Request request) {
		if (request.query() != null) {
			for (String parameter: request.query().split("&")) {
				if (parameter.startsWith("format=")) {
					return parameter.substring("format=".length());
				}
			}
		}
		return DEFAULT_FORMAT;
	}

	private Resource create(ResourceSet resourceSet, Request request) {
		String format = format(request);
		if (!formats.contains(format)) {
			throw new RefusedException(Response.text(400, "The formats are " + String.join(", ", new TreeSet<>(formats))));
		}
		return resourceSet.createResource(URI.createURI("resource." + format));
	}

}
