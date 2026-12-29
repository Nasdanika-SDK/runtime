package org.nasdanika.sdk.runtime.cdo.client;

import org.eclipse.emf.cdo.session.CDOSession;

/**
 * Code to run while a session is open.
 *
 * @param <T> Result type
 * @param <E> Exception type
 */
// tag::body[]
@FunctionalInterface
public interface CDOSessionBody<T, E extends Throwable> {

	T run(CDOSession session) throws E;

}
// end::body[]
