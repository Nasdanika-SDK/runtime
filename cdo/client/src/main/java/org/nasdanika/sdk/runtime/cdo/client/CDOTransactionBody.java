package org.nasdanika.sdk.runtime.cdo.client;

import org.eclipse.emf.cdo.transaction.CDOTransaction;

/**
 * Code to run in a transaction. The body changes objects and does not commit: whoever runs it commits
 * when it returns, and does not when it throws. It may run again, in a new transaction, if somebody
 * else has changed the same objects, so it should have no other effects.
 *
 * @param <T> Result type
 * @param <E> Exception type
 */
// tag::body[]
@FunctionalInterface
public non-sealed interface CDOTransactionBody<T, E extends Throwable> extends CDOBody<T, E> {

	T run(CDOTransaction transaction) throws E;

}
// end::body[]
