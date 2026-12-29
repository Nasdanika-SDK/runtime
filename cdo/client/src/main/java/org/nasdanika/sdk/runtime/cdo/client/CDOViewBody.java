package org.nasdanika.sdk.runtime.cdo.client;

import org.eclipse.emf.cdo.view.CDOView;

/**
 * Code to run in a view. The objects of a view are of use only while it is open, so what the body
 * returns is not an object of the view: a value, a text, or a copy.
 *
 * @param <T> Result type
 * @param <E> Exception type
 */
// tag::body[]
@FunctionalInterface
public non-sealed interface CDOViewBody<T, E extends Throwable> extends CDOBody<T, E> {

	T run(CDOView view) throws E;

}
// end::body[]
