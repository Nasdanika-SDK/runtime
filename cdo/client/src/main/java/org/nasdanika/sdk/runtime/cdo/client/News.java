package org.nasdanika.sdk.runtime.cdo.client;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.eclipse.emf.cdo.CDOObject;
import org.eclipse.emf.cdo.common.id.CDOID;
import org.eclipse.emf.cdo.common.revision.CDORevision;
import org.eclipse.emf.cdo.common.revision.delta.CDOFeatureDelta;
import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.cdo.transaction.CDOUndoDetector;
import org.eclipse.emf.cdo.view.CDOViewInvalidationEvent;
import org.eclipse.net4j.util.event.IEvent;
import org.eclipse.net4j.util.event.IListener;

/**
 * What others have done to the objects of a transaction while it was in use.
 *
 * <p>
 * The repository refuses a commit if an object was changed after the revision that the transaction has
 * changed. That is not enough. When the news of the other commit arrives after a body has read an object
 * and before it changes it, the transaction goes on with the new revision, and the commit is accepted,
 * although what the body writes was made from the old one. And a change of an object that has just been
 * removed goes nowhere, without a failure.
 */
// tag::news[]
final class News implements IListener, CDOUndoDetector {

	private final Set<CDOID> changed = ConcurrentHashMap.newKeySet();
	private volatile CDOObject removed;

	static News of(CDOTransaction transaction) {
		News news = new News();
		transaction.addListener(news);
		transaction.options().setUndoDetector(news);
		return news;
	}

	@Override
	public void notifyEvent(IEvent event) { // <1>
		if (event instanceof CDOViewInvalidationEvent news) {
			news.getDirtyObjects().forEach(object -> changed.add(object.cdoID())); // <2>
			news.getDetachedObjects().stream().findAny().ifPresent(object -> removed = object);
		}
	}

	@Override
	public boolean detectUndo( // <3>
			CDOTransaction transaction,
			CDORevision clean, CDORevision current, CDOFeatureDelta delta) {
		return !changed.contains(clean.getID())
				&& ALL_FEATURES.detectUndo(transaction, clean, current, delta);
	}

	void check(CDOTransaction transaction) throws OvertakenException {
		if (removed != null) {
			throw new OvertakenException("Removed by somebody else: " + removed);
		}
		for (CDOID id: transaction.getDirtyObjects().keySet()) {
			if (changed.contains(id)) { // <4>
				throw new OvertakenException("Changed by somebody else: " + id);
			}
		}
	}
	// end::news[]

	static final class OvertakenException extends RuntimeException {

		private static final long serialVersionUID = 1L;

		OvertakenException(String message) {
			super(message);
		}

	}

// tag::news[]

}
// end::news[]
