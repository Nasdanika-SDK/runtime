package org.nasdanika.sdk.runtime.cdo.client;

import org.eclipse.emf.cdo.session.CDOSession;

/**
 * Prepares a session before anybody works with it: registers packages, or creates objects that have to
 * be in the repository if they are not. A service: the initializers of the installed modules run for
 * every new session unless a {@link CDOClient} is given others.
 */
// tag::initializer[]
@FunctionalInterface
public interface CDOSessionInitializer {

	void initialize(CDOSession session);

}
// end::initializer[]
