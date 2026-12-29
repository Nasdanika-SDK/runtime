package org.nasdanika.sdk.runtime.cdo.server;

import org.eclipse.emf.cdo.server.IRepository;
import org.eclipse.emf.cdo.server.IStoreAccessor;
import org.eclipse.emf.cdo.server.ITransaction;
import org.eclipse.net4j.util.om.monitor.OMMonitor;
import org.nasdanika.sdk.runtime.cdo.client.telemetry.CDOTelemetry;

import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.common.AttributesBuilder;
import io.opentelemetry.api.trace.Span;

/**
 * Tells the span of the signal that commits which commit it has made, so that a revision leads to the
 * trace that made it. It has the current span because the server handles the signal on the thread that
 * commits.
 */
final class CommitTelemetry implements IRepository.WriteAccessHandler {

	@Override
	public void handleTransactionBeforeCommitting(
			ITransaction transaction, IStoreAccessor.CommitContext commit, OMMonitor monitor) {

	}

	// tag::commit[]
	@Override
	public void handleTransactionAfterCommitted(
			ITransaction transaction, IStoreAccessor.CommitContext commit, OMMonitor monitor) {
		AttributesBuilder attributes = Attributes.builder();
		CDOTelemetry.describe(transaction.getRepository(), attributes);
		Span.current().setAllAttributes(attributes
				.put(CDOTelemetry.BRANCH, commit.getBranchPoint().getBranch().getPathName())
				.put(CDOTelemetry.COMMIT_TIMESTAMP, commit.getBranchPoint().getTimeStamp())
				.put(CDOTelemetry.COMMIT_NEW, commit.getNewObjects().length)
				.put(CDOTelemetry.COMMIT_CHANGED, commit.getDirtyObjectDeltas().length)
				.put(CDOTelemetry.COMMIT_DETACHED, commit.getDetachedObjects().length)
				.build());
	}
	// end::commit[]

}
