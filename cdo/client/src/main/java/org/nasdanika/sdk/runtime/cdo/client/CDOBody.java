package org.nasdanika.sdk.runtime.cdo.client;

/**
 * Code to run in a view or in a transaction that somebody else opens and closes. Which of the two it
 * needs is in its type: a {@link CDOViewBody} reads, and a {@link CDOTransactionBody} may write.
 *
 * @param <T> Result type
 * @param <E> Exception type
 */
// tag::body[]
public sealed interface CDOBody<T, E extends Throwable> permits CDOViewBody, CDOTransactionBody {

}
// end::body[]
